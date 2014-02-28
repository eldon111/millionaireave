package com.emathias.millionaireave

import grails.transaction.Transactional

@Transactional
class JobService extends BaseService implements TurnSensitive {

    private static final int TARGET_JOB_LISTINGS = 4;
    private static final int MAX_LISTING_VARIANCE = 1;
    private static final double REFRESH_CHANCE = 0.3;
    private static final int MAX_WEEKLY_HOURS = 80;
    private static final int MAX_JOBS = 5;
    private final Random random = new Random();

    List<Job> getJobs() {
        Job.findAllByUser(getUser())
    }

    int getJobIncome() {
        int total = 0;
        getJobs().each {
            total += it.getMonthlySalary();
        }
        return total;
    }

    int getJobHours() {
        int total = 0;
        getJobs().each {
            total += it.getHoursPerWeek();
        }
        return total;
    }

    List<String> getJobSummaries() {
        List<String> jobSummaries = new ArrayList<>();
        getJobs().each {
            jobSummaries.add(String.format("%s:\t%dhrs.\t%s",
                    it.getTitle(), it.getHoursPerWeek(), FormatUtils.currencyString(it.getMonthlySalary())));
        }
        return jobSummaries;
    }

    List<JobListing> getJobListings() {
        JobListing.findAllByUser(getUser())
    }

    private static Map generateRandomJobProperties() {
        [title:"title", monthlySalary:500, hoursPerWeek:40, jobSecurity:0.5f]
    }

    void addJob(Job job) {
        if (job.user) {
            job.save()
        }
    }

    void applyForJob(Job job) {
        JobListing jobListing = JobListing.findByJob job
        if (jobListing != null && !jobListing.getUser() == getUser()) {
            return
        }
        if (getJobHours() >= MAX_WEEKLY_HOURS) {
            return
        }
        if (getJobs().size() >= MAX_JOBS) {
            return
        }
        job.setUser(getUser())
        job.save()
        jobListing.delete()
    }

    private static void replaceRandomJobs(List<JobListing> jobListings) {
        jobListings.each {
            if (Math.random() < REFRESH_CHANCE) {
                it.properties = generateRandomJobProperties()
                //it.getJob().mapNewValues(generateRandomJobProperties());
            }
        }
    }

    private void ensureTargetJobCount(List<JobListing> jobListings) {
        int variance = random.nextInt(MAX_LISTING_VARIANCE) + 1;
        variance *= (random.nextBoolean() ? -1 : 1);
        int newTarget = TARGET_JOB_LISTINGS + variance;

        while (jobListings.size() != newTarget) {
            if (jobListings.size() < newTarget) {
                Job job = new Job(generateRandomJobProperties());
                jobListings.add(new JobListing(user:getUser(), job:job));
            } else {
                jobListings.remove(0);
            }
        }
    }

    /**
     * Randomly replaces some properties, and also may change the number of
     * properties available
     */
    void refreshJobListings() {
        List<JobListing> jobListings = getJobListings();
        replaceRandomJobs(jobListings);
        ensureTargetJobCount(jobListings);
        JobListing.saveAll(jobListings)
    }

    @Override
    void newTurn() {
        refreshJobListings();
    }
}
