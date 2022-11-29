/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 * 
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 * 
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

/*
 * This function gets loaded when all the HTML, not including the portlets, is
 * loaded.
 */
AUI().ready(function() {
});

/*
 * This function gets loaded after each and every portlet on the page.
 * 
 * portletId: the current portlet's id node: the Alloy Node object of the
 * current portlet
 */
Liferay.Portlet.ready(function(_portletId, _node) {
});

/*
 * This function gets loaded when everything, including the portlets, is on the
 * page.
 */
Liferay.on('allPortletsReady', function() {
	// Search Panel fields are aligned
	jQuery('.dt-button').removeClass('dt-button').addClass('btn btn-outline-primary btn-sm');
	
	jQuery('#search-list-panel .taglib-search-iterator tr').css('display','inline-flex');
	jQuery('#search-list-panel .taglib-search-iterator td').css('display','inline-flex');
	//
	jQuery('.aleposewrapper select').addClass('form-control');
	jQuery('.aleposewrapper input[type="text"]').addClass('form-control');
	jQuery('.aleposewrapper input[type="password"]').addClass('form-control');
	jQuery('.aleposewrapper textarea').addClass('form-control');
	jQuery('.aleposewrapper .multiSelect').addClass('form-control');
	//
	jQuery('.aleposewrapper #add-button').addClass('btn').addClass('btn-outline-primary').addClass('addbuttonimg');
	jQuery('.aleposewrapper .add-button').addClass('btn').addClass('btn-outline-primary').addClass('addbuttonimg');
	jQuery('.aleposewrapper #save-button').addClass('btn').addClass('btn-outline-primary').addClass('savebuttonimg');
	jQuery('.aleposewrapper .save-button').addClass('btn').addClass('btn-outline-primary').addClass('savebuttonimg');
	jQuery('.aleposewrapper #edit-button').addClass('btn').addClass('btn-outline-primary').addClass('editbuttonimg');
	jQuery('.aleposewrapper .edit-button').addClass('btn').addClass('btn-outline-primary').addClass('editbuttonimg');
	jQuery('.aleposewrapper #update-button').addClass('btn').addClass('btn-outline-primary').addClass('updatebuttonimg');
	jQuery('.aleposewrapper .update-button').addClass('btn').addClass('btn-outline-primary').addClass('updatebuttonimg');
	jQuery('.aleposewrapper #reset-button').addClass('btn').addClass('btn-outline-secondary').addClass('resetbuttonimg');
	jQuery('.aleposewrapper .reset-button').addClass('btn').addClass('btn-outline-secondary').addClass('resetbuttonimg');
	jQuery('.aleposewrapper #cancel-button').addClass('btn').addClass('btn-outline-danger').addClass('cancel-buttonimg');
	jQuery('.aleposewrapper .cancel-button').addClass('btn').addClass('btn-outline-danger').addClass('cancel-buttonimg');
	jQuery('.aleposewrapper #hide-search').addClass('btn').addClass('btn-outline-secondary').addClass('hide-searchbuttonimg');
	jQuery('.aleposewrapper .hide-search').addClass('btn').addClass('btn-outline-secondary').addClass('hide-searchbuttonimg');
	jQuery('.aleposewrapper #search-button').addClass('btn').addClass('btn-outline-primary').addClass('searchbuttonimg');
	jQuery('.aleposewrapper .search-button').addClass('btn').addClass('btn-outline-primary');
	jQuery('.aleposewrapper #delete-button').addClass('btn').addClass('btn-outline-danger');
	jQuery('.aleposewrapper .delete-button').addClass('btn').addClass('btn-outline-danger');
	jQuery('.aleposewrapper .import-button').addClass('btn').addClass('btn-outline-primary').addClass('import-exportbuttonimg');
	jQuery('.aleposewrapper #import-button').addClass('btn').addClass('btn-outline-primary').addClass('import-exportbuttonimg');
	jQuery('.aleposewrapper .export-button').addClass('btn').addClass('btn-outline-primary').addClass('import-exportbuttonimg');
	jQuery('.aleposewrapper #export-button').addClass('btn').addClass('btn-outline-primary').addClass('import-exportbuttonimg');
	jQuery('.aleposewrapper .show-search').addClass('btn').removeClass('btn-outline-primary').addClass('btn-outline-secondary');
	jQuery('.aleposewrapper #refresh-button').addClass('btn').addClass('btn-outline-secondary').addClass('resetbuttonimg');
	jQuery('.aleposewrapper .refresh-button').addClass('btn').addClass('btn-outline-secondary').addClass('resetbuttonimg');
	jQuery('.aleposewrapper #view-button').addClass('btn').addClass('btn-outline-secondary').addClass('view-buttonimg');
	jQuery('.aleposewrapper .view-button').addClass('btn').addClass('btn-outline-secondary').addClass('view-buttonimg');
	
	//
	jQuery('.aleposewrapper .crudform textarea').css("width", "200px");
	jQuery('.aleposewrapper .crudform input[type="text"]').css("width", "200px");
	jQuery('.aleposewrapper .crudform input[type="password"]').css("width", "200px");
	jQuery('.aleposewrapper .crudform select').css("width", "200px");
	//
	jQuery('.aleposewrapper .searchForm textarea').css("width", "200px");
	jQuery('.aleposewrapper .searchForm input[type="text"]').css("width", "200px");
	jQuery('.aleposewrapper .searchForm select').css("width", "200px");
	jQuery('.aleposewrapper .search-condition-select').css("width", "80px");
	// Notification module css
	jQuery('.notificationwrapper select').addClass('form-control');
	jQuery('.notificationwrapper input[type="text"]').addClass('form-control');
	jQuery('.notificationwrapper input[type="password"]').addClass('form-control');
	jQuery('.notificationwrapper textarea').addClass('form-control');
	jQuery('.notificationwrapper .multiSelect').addClass('form-control');
	//
	jQuery('.notificationwrapper #save-button').addClass('btn').addClass('btn-outline-primary').addClass('savebuttonimg');
	jQuery('.notificationwrapper .save-button').addClass('btn').addClass('btn-outline-primary').addClass('savebuttonimg');
	jQuery('.notificationwrapper #edit-button').addClass('btn').addClass('btn-outline-primary').addClass('editbuttonimg');
	jQuery('.notificationwrapper .edit-button').addClass('btn').addClass('btn-outline-primary').addClass('editbuttonimg');
	jQuery('.notificationwrapper #reset-button').addClass('btn').addClass('btn-outline-secondary').addClass('resetbuttonimg');
	jQuery('.notificationwrapper .reset-button').addClass('btn').addClass('btn-outline-secondary').addClass('resetbuttonimg');
	jQuery('.notificationwrapper #cancel-button').addClass('btn').addClass('btn-outline-danger').addClass('cancelbuttonimg');
	jQuery('.notificationwrapper .cancel-button').addClass('btn').addClass('btn-outline-danger').addClass('cancelbuttonimg');
	jQuery('.notificationwrapper #search-button').addClass('btn').addClass('btn-outline-primary');
	jQuery('.notificationwrapper .search-button').addClass('btn').addClass('btn-outline-primary');
	jQuery('.notificationwrapper #delete-button').addClass('btn').addClass('btn-outline-danger').addClass('deletebuttonimg');
	jQuery('.notificationwrapper .delete-button').addClass('btn').addClass('btn-outline-danger').addClass('deletebuttonimg');
	jQuery('.notificationwrapper #hide-search').addClass('btn').addClass('btn-outline-secondary').addClass('hide-searchbuttonimg');
	jQuery('.notificationwrapper .hide-search').addClass('btn').addClass('btn-outline-secondary').addClass('hide-searchbuttonimg');
	jQuery('.notificationwrapper .show-search').addClass('btn').removeClass('btn-outline-primary').addClass('btn-outline-secondary');
	
	jQuery('.notificationwrapper #event-fm .form-control').width(800)
	jQuery('.notificationwrapper #event-fm #eventtype').width(780)
	//
	jQuery('.fromDate, .fromDate_sql, .fromDateClass').removeClass('fromDate_sql fromDateClass').addClass('dateTime fromDate');
	jQuery('.toDate, .toDate_sql, .toDateClass').removeClass('toDate_sql toDateClass').addClass('dateTime toDate');
	jQuery('.Date').removeClass('Date').addClass('dateTime');
	jQuery('#toDate').addClass('dateTime toDate');
	jQuery('#fromDate').addClass('dateTime fromDate');
	jQuery(".dateTime").datetimepicker({
		showButtonPanel: true,
		//buttonImage: "/o/alepo-theme/images/ase/calendar.png",
		dateFormat: calendarDateFormat,
		buttonImageOnly: false,
		onSelect: function(selectedDate) {
			if (selectedDate != "") {
				var hour = jQuery(":selected", jQuery('.ui-datepicker .dateimepicker-hour')).val();
				var minuts = jQuery(":selected", jQuery('.ui-datepicker .dateimepicker-minuts')).val();
				var second = jQuery(":selected", jQuery('.ui-datepicker .dateimepicker-second')).val();
				var time = hour + ":" + minuts + ":" + second;
				jQuery(this).val(selectedDate + " " + time);
			} else {
				jQuery(this).val("");
			}
			jQuery(this).focus();
		}
	});
	//TODO : Today Functionality does not worked.
	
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
	
	//Date related 
	jQuery('.ui-datepicker-trigger').width(30).height(30);
	jQuery('.ui-datepicker-trigger').css('margin-top','5px');
});
//Here follows navbar related js function
(function($) {
    var defaults={
        sm : 540,
        md : 720,
        lg : 960,
        xl : 1140,
        navbar_expand: 'lg'
    };
    $.fn.bootnavbar = function() {
    	console.log('in custom js for navigation');
        var screen_width = $(document).width();
        console.log('evaluate condition ' + (screen_width >= defaults.lg));
        if(screen_width >= defaults.lg){
            $(this).find('.dropdown').hover(function() {
            	console.log('1 dropdown hover');
                $(this).addClass('show');
                $(this).find('.dropdown-menu').first().addClass('show').addClass('animated fadeIn').one('animationend oAnimationEnd mozAnimationEnd webkitAnimationEnd', function () {
                    $(this).removeClass('animated fadeIn');
                });
            }, function() {
                $(this).removeClass('show');
                $(this).find('.dropdown-menu').first().removeClass('show');
            });
        }

        $('.dropdown-menu a.dropdown-toggle').on('click', function(e) {
        	console.log('2 dropdown-menu dropdown-toggle');
          if (!$(this).next().hasClass('show')) {
            $(this).parents('.dropdown-menu').first().find('.show').removeClass("show");
          }
          var $subMenu = $(this).next(".dropdown-menu");
          $subMenu.toggleClass('show');

          $(this).parents('li.nav-item.dropdown.show').on('hidden.bs.dropdown', function(e) {
        	  console.log('3 dropdown-submenu .show');
            $('.dropdown-submenu .show').removeClass("show");
          });

          return false;
        });
    };
})(jQuery);
$(function () {
    $('#main_navbar').bootnavbar();
})