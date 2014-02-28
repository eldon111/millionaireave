function updateUserHeaderInfo() {

}

$(function () {
	$(".clickable.link").click(function () {
		window.location = $(this).find(".target-link").attr("href");
//		if ($(this).attr("id") != '') {
//			window.location = $(this).attr("id");
//		}
	});
});