package com.emathias.millionaireave

class JobController {

	def JobService jobService

    def index() {
		redirect(action: "list")
	}

	def list() {
		return ['jobs': jobService.heldJobs] //, 'rentersByProperty':rentersByProperty]
	}

	def available() {
		//TODO: remove after testing
		jobService.refreshJobListings()

		[listings: jobService.jobListings]
	}

	def apply() {
		jobService.applyForJob(params.long("id"))
		redirect(action: "list")
	}
}
