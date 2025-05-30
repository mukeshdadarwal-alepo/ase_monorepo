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

    // Show loader before AJAX request
    $(document).ajaxStart(function() {
        $('#ajaxLoaderBackdrop').fadeIn(200);
    });

    // Hide loader after AJAX request completes
    $(document).ajaxStop(function() {
        $('#ajaxLoaderBackdrop').fadeOut(200);
    });

    // Override showSuccessAlert to hide loader after showing success
    var originalShowSuccessAlert = window.showSuccessAlert;
    window.showSuccessAlert = function(tableId, message) {
        $('#ajaxLoaderBackdrop').fadeOut(200); // Hide loader
        originalShowSuccessAlert(tableId, message); // Call original function
    };

    // Override showErrorAlert to hide loader after showing error
    var originalShowErrorAlert = window.showErrorAlert;
    window.showErrorAlert = function(tableId, message) {
        $('#ajaxLoaderBackdrop').fadeOut(200); // Hide loader
        originalShowErrorAlert(tableId, message); // Call original function
    };
	// Search Panel fields are aligned
	jQuery('.dt-button').removeClass('dt-button').addClass('btn btn-outline-primary btn-sm');

	jQuery('#search-list-panel .taglib-search-iterator tr').css('display','inline-flex');
	jQuery('#search-list-panel .taglib-search-iterator td').css('display','inline-flex');
	//
	jQuery('.aleposewrapper select').addClass('form-control');
	jQuery('.aleposewrapper input[type="text"]').addClass('form-control');
	jQuery('.aleposewrapper input[type="password"]').addClass('form-control');
	jQuery('.aleposewrapper input[type="number"]').addClass('form-control');
	jQuery('.aleposewrapper textarea').addClass('form-control');
	jQuery('.aleposewrapper .multiSelect').addClass('form-control');
	//
	jQuery('.aleposewrapper #add-button').addClass('btn').addClass('btn-primary');
	jQuery('.aleposewrapper .add-button').addClass('btn').addClass('btn-primary');
	jQuery('.aleposewrapper #save-button').addClass('btn').addClass('btn-primary');
	jQuery('.aleposewrapper .save-button').addClass('btn').addClass('btn-primary');
	jQuery('.aleposewrapper #edit-button').addClass('btn').addClass('btn-primary');
	jQuery('.aleposewrapper .edit-button').addClass('btn').addClass('btn-primary');
	jQuery('.aleposewrapper #update-button').addClass('btn').addClass('btn-primary');
	jQuery('.aleposewrapper .update-button').addClass('btn').addClass('btn-primary');
	jQuery('.aleposewrapper #reset-button').addClass('btn').addClass('btn-outline-secondary');
	jQuery('.aleposewrapper .reset-button').addClass('btn').addClass('btn-outline-secondary');
	jQuery('.aleposewrapper #cancel-button').addClass('btn').addClass('btn-outline-danger');
	jQuery('.aleposewrapper .cancel-button').addClass('btn').addClass('btn-outline-danger');
	jQuery('.aleposewrapper #hide-search').addClass('btn').addClass('btn-outline-secondary');
	jQuery('.aleposewrapper .hide-search').addClass('btn').addClass('btn-outline-secondary');
	jQuery('.aleposewrapper #search-button').addClass('btn').addClass('btn-primary');
	jQuery('.aleposewrapper .search-button').addClass('btn').addClass('btn-primary');
	jQuery('.aleposewrapper #delete-button').addClass('btn').addClass('btn-primary');
	jQuery('.aleposewrapper .delete-button').addClass('btn').addClass('btn-primary');
	jQuery('.aleposewrapper .export-button').addClass('btn').addClass('btn-primary');
	jQuery('.aleposewrapper .show-search').addClass('btn').removeClass('btn-primary');
	jQuery('.aleposewrapper #refresh-button').addClass('btn').addClass('btn-outline-secondary');
	jQuery('.aleposewrapper .refresh-button').addClass('btn').addClass('btn-outline-secondary');
	jQuery('.aleposewrapper #view-button').addClass('btn').addClass('btn-outline-secondary');
	jQuery('.aleposewrapper .view-button').addClass('btn').addClass('btn-outline-secondary');
	// Notification module css
	jQuery('.notificationwrapper select').addClass('form-control');
	jQuery('.notificationwrapper input[type="text"]').addClass('form-control');
	jQuery('.notificationwrapper input[type="password"]').addClass('form-control');
	jQuery('.notificationwrapper input[type="number"]').addClass('form-control');
	jQuery('.notificationwrapper textarea').addClass('form-control');
	jQuery('.notificationwrapper .multiSelect').addClass('form-control');
	//
	jQuery('.notificationwrapper #save-button').addClass('btn').addClass('btn-primary');
	jQuery('.notificationwrapper .save-button').addClass('btn').addClass('btn-primary');
	jQuery('.notificationwrapper #edit-button').addClass('btn').addClass('btn-primary');
	jQuery('.notificationwrapper .edit-button').addClass('btn').addClass('btn-primary');
	jQuery('.notificationwrapper #reset-button').addClass('btn').addClass('btn-outline-secondary');
	jQuery('.notificationwrapper .reset-button').addClass('btn').addClass('btn-outline-secondary');
	jQuery('.notificationwrapper #cancel-button').addClass('btn').addClass('btn-outline-secondary');
	jQuery('.notificationwrapper .cancel-button').addClass('btn').addClass('btn-outline-secondary');
	jQuery('.notificationwrapper #search-button').addClass('btn').addClass('btn-primary');
	jQuery('.notificationwrapper .search-button').addClass('btn').addClass('btn-primary');
	jQuery('.notificationwrapper #delete-button').addClass('btn').addClass('btn-primary');
	jQuery('.notificationwrapper .delete-button').addClass('btn').addClass('btn-primary');
	jQuery('.notificationwrapper #hide-search').addClass('btn').addClass('btn-outline-secondary');
	jQuery('.notificationwrapper .hide-search').addClass('btn').addClass('btn-outline-secondary');
	jQuery('.notificationwrapper .show-search').addClass('btn').removeClass('btn-outline-primary');


	//Generic Card classes
	jQuery('.aleposewrapper .alepo-card-footer').addClass('card-footer-padding d-flex flex-row-reverse row border-top');
	jQuery('.aleposewrapper .alepo-card-header').addClass('card-header card-header-padding border-bottom card-border-color');
	jQuery('.aleposewrapper .alepo-list-header').addClass('card-header list-header-padding border-bottom card-border-color');
	jQuery('.aleposewrapper .alepo-accordion-header').addClass('card-header card-header-padding bg-gray border-bottom card-border-color');
	jQuery('.aleposewrapper .alepo-card-body').addClass('card-body card-border-color');

	jQuery('.notificationwrapper .alepo-card-footer').addClass('d-flex flex-row-reverse row border-top pt-2');
	jQuery('.notificationwrapper .alepo-card-header').addClass('card-header card-header-padding bg-white border-bottom card-border-color');
	jQuery('.notificationwrapper .alepo-list-header').addClass('card-header list-header-padding bg-white border-bottom card-border-color');
	jQuery('.notificationwrapper .alepo-accordion-header').addClass('card-header card-header-padding bg-gray border-bottom card-border-color');
	jQuery('.notificationwrapper .alepo-card-body').addClass('card-body card-border-color');
	$('.portlet-announcements a.btn.btn-secondary').removeClass('btn-secondary').addClass('btn-primary');
	jQuery('.layout-content.portlet-layout').addClass('layout-bg');
	jQuery('#content').addClass('alp-bg');

    window.addEventListener('load', applyThemeOnLoad);
document.addEventListener('DOMContentLoaded', function() {
    const checkSubmenuPosition = (submenu) => {
        if (!submenu) return;

        // Reset any previous positioning
        submenu.style.top = '0';

        // Force a reflow to get accurate measurements
        void submenu.offsetHeight;

        const rect = submenu.getBoundingClientRect();
        const viewportHeight = window.innerHeight;
        const parentRect = submenu.parentElement.getBoundingClientRect();

        // Start from the top of the parent
        let topPosition = 0;

        // If menu extends below viewport, adjust upward
        if (rect.bottom > viewportHeight) {
            // Calculate how far up we need to move
            topPosition = Math.max(
                -(rect.height - (viewportHeight - parentRect.top) + 20), // Don't go higher than needed
                -rect.height + 50 // Keep at least 50px visible
            );
        }

        submenu.style.top = `${topPosition}px`;
    };

    // Handle third-level dropdowns
    function setupDropdownListeners() {
        document.querySelectorAll('#navbar-wrapper .dropdown-menu .dropdown-menu .dropdown').forEach(dropdown => {
            dropdown.addEventListener('mouseenter', () => {
                const submenu = dropdown.querySelector('.dropdown-menu');
                if (submenu) {
                    setTimeout(() => checkSubmenuPosition(submenu), 0);
                }
            });
        });
    }

    // Initial setup
    setupDropdownListeners();

    // Handle window resize
    let resizeTimeout;
    window.addEventListener('resize', () => {
        clearTimeout(resizeTimeout);
        resizeTimeout = setTimeout(() => {
            document.querySelectorAll('#navbar-wrapper .dropdown-menu .dropdown-menu .dropdown:hover > .dropdown-menu').forEach(submenu => {
                checkSubmenuPosition(submenu);
            });
        }, 100);
    });

    // Observer for dynamic content changes
    const observer = new MutationObserver(() => {
        setupDropdownListeners();
    });

    const navbarWrapper = document.querySelector('#navbar-wrapper');
    if (navbarWrapper) {
        observer.observe(navbarWrapper, {
            childList: true,
            subtree: true
        });
    }
});

	// Date field class normalization
	jQuery('.fromDate, .fromDate_sql, .fromDateClass').removeClass('fromDate_sql fromDateClass').addClass('dateTime fromDate');
	jQuery('.toDate, .toDate_sql, .toDateClass').removeClass('toDate_sql toDateClass').addClass('dateTime toDate');
	jQuery('.Date').removeClass('Date').addClass('dateTime');
	jQuery('#toDate').addClass('dateTime toDate');
	jQuery('#fromDate').addClass('dateTime fromDate');

	// Check if globalTimeFormat is available in the context
	// This should be set by your template context contributor
	var hasTimeFormat = typeof globalTimeFormat !== 'undefined' && globalTimeFormat !== null && globalTimeFormat !== '';

	if (hasTimeFormat) {
		// DateTime picker implementation (Code 2) - with time support
		jQuery(".dateTime").datetimepicker({
			showButtonPanel: true,
			dateFormat: calendarDateFormat,
			buttonImageOnly: false,
			yearRange: "1900:2100",
			onSelect: function(selectedDate) {
				if (selectedDate != "") {
					const currentDate = new Date();
					const $this = jQuery(this);
					var hour = jQuery('.ui-datepicker .dateimepicker-hour :selected').val() || currentDate.getHours();
					var minutes = jQuery('.ui-datepicker .dateimepicker-minuts :selected').val() || currentDate.getMinutes();
					var seconds = jQuery('.ui-datepicker .dateimepicker-second :selected').val() || currentDate.getSeconds();

					var clickedElement = event.target;
					var dataHandlerValue = clickedElement.getAttribute('data-handler');

					if (dataHandlerValue && dataHandlerValue === 'today') {
						hour = currentDate.getHours();
						minutes = currentDate.getMinutes();
						seconds = currentDate.getSeconds();
					}

					var hourString = hour.toString().padStart(2, '0');
					var minString = minutes.toString().padStart(2, '0');
					var secondString = seconds.toString().padStart(2, '0');

					jQuery('.ui-datepicker .dateimepicker-hour').val(hourString);
					jQuery('.ui-datepicker .dateimepicker-minuts').val(minString);
					jQuery('.ui-datepicker .dateimepicker-second').val(secondString);
					var time = hourString + ":" + minString + ":" + secondString;
					var fullDateTime = selectedDate + " " + time;

					// Update input value using proper jQuery method
					$this.val(fullDateTime);
					$this.attr('value', fullDateTime);

					// Trigger change event to ensure value is registered
					$this.trigger('change');
				} else {
					jQuery(this).val("").attr('value', '');
				}

				// Focus and click handling
				jQuery(".dateTime").closest(".row").click();
				setTimeout(() => {
					jQuery(".dateTime").closest(".row").click();
				}, 10);
			},

			onClose: function(selectedDate, inst) {
				const $this = jQuery(this);
				const $row = $this.closest(".row");

				// Ensure datepicker closes and input loses focus
				setTimeout(() => {
					$this.datetimepicker('hide');  // Force close the datepicker
					$this.blur();                  // Remove focus from input
					$row.click();                  // Click on the row
					jQuery('body').click();        // Click outside to ensure closure
				}, 10);
			}
		});

		// DateTime picker specific "Go to Today" functionality
		var old_goToToday = $.datepicker._gotoToday;
		$.datepicker._gotoToday = function(id) {
			old_goToToday.call(this, id);
			this._selectDate(id);
			jQuery(jQuery(".dateTime").closest(".row")).focus();
		};

	} else {
		// Date picker implementation (Code 1) - date only, no time
		jQuery(".dateTime").datepicker({
			showButtonPanel: true,
			dateFormat: calendarDateFormat,
			changeMonth: true,
			changeYear: true,
			buttonImageOnly: false,
			yearRange: "1900:2100",
			closeText: "Clear", // Text for the "Close" button - we'll use it as "Clear"
			onSelect: function(selectedDate) {
				if (selectedDate != "") {
					const $this = jQuery(this);

					// Update input value using proper jQuery method
					$this.val(selectedDate);
					$this.attr('value', selectedDate);

					// Trigger change event to ensure value is registered
					$this.trigger('change');
				} else {
					jQuery(this).val("").attr('value', '');
				}

				// Focus and click handling
				jQuery(".dateTime").closest(".row").click();
				setTimeout(() => {
					jQuery(".dateTime").closest(".row").click();
				}, 10);
			},

			onClose: function(selectedDate, inst) {
				const $this = jQuery(this);
				const $row = $this.closest(".row");

				// Check if "Clear" button was clicked
				if (jQuery(this).datepicker('widget').find('.ui-datepicker-close').is(':focus')) {
					$this.val(''); // Clear the input field
					$this.attr('value', '');
					$this.trigger('change'); // Trigger change event
				}

				// Ensure datepicker closes and input loses focus
				setTimeout(() => {
					$this.datepicker('hide');    // Force close the datepicker
					$this.blur();                // Remove focus from input
					$row.click();                // Click on the row
					jQuery('body').click();      // Click outside to ensure closure
				}, 10);
			},

			// Enable "Today" button functionality
			beforeShow: function(input, inst) {
				// Add custom class to today button for styling if needed
				setTimeout(function() {
					jQuery('.ui-datepicker-current').addClass('ui-priority-secondary');

					// Style the Clear button
					jQuery('.ui-datepicker-close')
						.text('Clear')
						.addClass('ui-priority-secondary')
						.css('float', 'right');
				}, 1);
			}
		});

		// Date picker specific "Go to Today" functionality
		$.datepicker._gotoToday = function(id) {
			var target = $(id);
			var inst = this._getInst(target[0]);
			if (this._get(inst, 'gotoCurrent') && inst.currentDay) {
				inst.selectedDay = inst.currentDay;
				inst.drawMonth = inst.selectedMonth = inst.currentMonth;
				inst.drawYear = inst.selectedYear = inst.currentYear;
			} else {
				var date = new Date();
				inst.selectedDay = date.getDate();
				inst.drawMonth = inst.selectedMonth = date.getMonth();
				inst.drawYear = inst.selectedYear = date.getFullYear();
				this._setDateDatepicker(target, date);
				this._selectDate(id, this._getDateDatepicker(target));
			}
			this._notifyChange(inst);
			this._adjustDate(target);
		};
	}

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

	// Common date picker styling (applies to both implementations)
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
        var screen_width = $(document).width();
        if(screen_width >= defaults.lg){
            $(this).find('.dropdown').hover(function() {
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
          if (!$(this).next().hasClass('show')) {
            $(this).parents('.dropdown-menu').first().find('.show').removeClass("show");
          }
          var $subMenu = $(this).next(".dropdown-menu");
          $subMenu.toggleClass('show');

          $(this).parents('li.nav-item.dropdown.show').on('hidden.bs.dropdown', function(e) {
            $('.dropdown-submenu .show').removeClass("show");
          });

          return false;
        });
    };
})(jQuery);
$(function () {
    $('#main_navbar').bootnavbar();
})