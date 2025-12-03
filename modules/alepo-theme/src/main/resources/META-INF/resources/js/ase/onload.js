jQuery(document).ready(function() {
	//This is code is added to set the primary color to today button on datePicker element
	$('.datePicker').on('click', function(event) {
		setTimeout(() => {
			$('[data-handler="today"]').removeClass('ui-priority-secondary').addClass('ui-priority-primary');	
		}, 0);
	});
});