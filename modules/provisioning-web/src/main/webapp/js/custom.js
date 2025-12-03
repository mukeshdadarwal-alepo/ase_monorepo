function updateCheckboxHidden(checkbox) {
	if ($(checkbox).is(":checked")) {
		$("[name=" + $(checkbox).attr('id') + "]").val(1);
	} else {
		$("[name=" + $(checkbox).attr('id') + "]").val(0);
	}
}
