package com.emathias.millionaireave

class JobController {

	def JobService jobService

    def index() {
		redirect(action: "list")
	}

	def list() {
		return ['jobs': jobService.heldJobs] //, 'rentersByProperty':rentersByProperty]
	}

	def show() {
		['job':jobService.getHeldJob(params.long('id'))]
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
