console.log('Hello i am onload js');
jQuery(document).ready(function() {
	console.log('Hello i am onload js in ready');
	console.log(' onload globalDateFormat:',globalDateFormat,' globalTimeFormat:',globalTimeFormat,'globalServerDateTime :',globalServerDateTime );
	jQuery('.aleposewrapper select').addClass('form-control');
	jQuery('.aleposewrapper input[type="text"]').addClass('form-control');
	jQuery('.aleposewrapper textarea').addClass('form-control');
	jQuery('.aleposewrapper .multiSelect').addClass('form-control');
	jQuery('.aleposewrapper button').addClass('btn').addClass('btn-secondary');
	jQuery('.aleposewrapper input[type="button"]').addClass('btn').addClass('btn-secondary');
	jQuery('.aleposewrapper input[type="submit"]').addClass('btn').addClass('btn-secondary');
	jQuery('.aleposewrapper input[type="reset"]').addClass('btn').addClass('btn-secondary');
	
	jQuery('.fromDate, .fromDate_sql, .fromDateClass').removeClass('fromDate_sql fromDateClass').addClass('dateTime fromDate');
	jQuery('.toDate, .toDate_sql, .toDateClass').removeClass('toDate_sql toDateClass').addClass('dateTime toDate');
	jQuery('.Date').removeClass('Date').addClass('dateTime');
	jQuery('#toDate').addClass('dateTime toDate');
	jQuery('#fromDate').addClass('dateTime fromDate');
	jQuery(".dateTime").datetimepicker({
		showButtonPanel: true,
		showOn: "both",
		buttonImage: "/o/wintersky-theme/images/ase/calendar.png",
		dateFormat: "MM dd, yy",
		buttonImageOnly: true,
		onSelect: function(selectedDate) {
			if (selectedDate != "") {
				var hour = jQuery(":selected", jQuery('.ui-datepicker .dateimepicker-hour')).val();
				var minuts = jQuery(":selected", jQuery('.ui-datepicker .dateimepicker-minuts')).val();
				var second = jQuery(":selected", jQuery('.ui-datepicker .dateimepicker-second')).val();
				var time = hour + ":" + minuts + ":" + second;
				jQuery(this).val(getSearchDateFormat().format(new Date(selectedDate + " " + time)));
			} else {
				jQuery(this).val("");
			}
			jQuery(this).focus();
		}
	});
	
	var formid = "#" + jQuery('form').attr('id');
	
	jQuery.validator.addMethod("toDate", function(value, element) {
		formid = jQuery(element).get(0).form;
		var isSearchForm = jQuery(formid).hasClass('searchForm');
		if (!isSearchForm) {
			return true;
		}
		jQuery(".dateError").remove();
		var fromDate = jQuery(element).parent().find(".fromDate").val();
		if(fromDate == undefined) {
			fromDate = jQuery(element).parent().parent().find(".fromDate").val();
		}
		var toDate = value;
		var flag = true;
		if (Date.parse(fromDate) >= Date.parse(toDate) && (fromDate != "" && toDate != "")) {
			flag = false;
			jQuery(element).parent().append('<b htmlfor="toDate" generated="true" class="error dateError" style="display: inline;">End Date should be after Start Date</b>');
		} else {
			jQuery(".dateError").remove();
		}
		return flag;
	}, "");
	
	jQuery.validator.addMethod("fromDate", function(value, element) {
		formid = jQuery(element).get(0).form;
		var isSearchForm = jQuery(formid).hasClass('searchForm');
		if (!isSearchForm) {
			return true;
		}
		jQuery(".dateError").remove();
		var fromDate = value;
		var toDate = jQuery(element).parent().find(".toDate").val();
		if(toDate == undefined) {
			toDate = jQuery(element).parent().parent().find(".toDate").val();
		}
		var flag = true;
		if (Date.parse(fromDate) >= Date.parse(toDate) && (fromDate != "" && toDate != "")) {
			flag = false;
			jQuery(element).parent().append('<b htmlfor="toDate" generated="true" class="error dateError" style="display: inline;">Start Date should be before End Date</b>');
		} else {
			jQuery(".dateError").remove();
		}
		return flag;
	}, "");
	
	jQuery(formid).validate();
	jQuery("#fm").validate();
	jQuery("#fm_popup").validate();
	jQuery('form').attr('autocomplete', 'off');
	
	jQuery('legend.colapsable').each(function() {
		if (jQuery(this).hasClass("expand")) {
			jQuery(this).parent('fieldset').children('.colapse-section').show();
		}
		if (jQuery(this).hasClass("colapse")) {
			jQuery(this).parent('fieldset').children('.colapse-section').hide();
		}
	});
	
	jQuery('legend.colapsable').click(function() {
		jQuery(this).parent('fieldset').children('.colapse-section').toggle();
		if (jQuery(this).hasClass("expand")) {
			jQuery(this).removeClass("expand");
			jQuery(this).addClass("colapse");
		} else if (jQuery(this).hasClass("colapse")) {
			jQuery(this).removeClass("colapse");
			jQuery(this).addClass("expand");
		}
	});
	
	// Loop for each select element on the page.
	jQuery("select.sort").each(function() {
		// Keep track of the selected option.
		var selectedValue = jQuery(this).val();
		// Sort all the options by text. I could easily sort these by val.
		jQuery(this).html(jQuery("option", jQuery(this)).sort(function(a, b) {
			return a.text == b.text ? 0 : a.text < b.text ? -1 : 1
		}));
		// Select one option.
		jQuery(this).val(selectedValue);
	});
});