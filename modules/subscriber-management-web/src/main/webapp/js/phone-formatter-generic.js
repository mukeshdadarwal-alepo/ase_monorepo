/**
 * Generic Phone Number Formatter
 * Supports multiple country formats based on tenant configuration
 */
(function($) {
    'use strict';

    /**
     * Get the country configuration for phone formatting
     */
    function getCountryConfig() {
        // Try to get country ISO code from various sources
        var countryISO = null;

        // Method 1: Check if ISO code is set as a global variable (preferred)
        if (typeof window.tenantCountryISO !== 'undefined' && window.tenantCountryISO) {
            countryISO = window.tenantCountryISO;
        }

        // Method 2: Check hidden input field with id="tenantCountryISO"
        if (!countryISO) {
            var $hiddenCountryISO = $('#tenantCountryISO');
            if ($hiddenCountryISO.length > 0) {
                countryISO = $hiddenCountryISO.val();
            }
        }

        // Method 3: Check meta tag for ISO code
        if (!countryISO) {
            var $metaCountryISO = $('meta[name="tenant-country-iso"]');
            if ($metaCountryISO.length > 0) {
                countryISO = $metaCountryISO.attr('content');
            }
        }

        // Method 4: Check if it's in a data attribute on the page
        if (!countryISO) {
            var $tenantData = $('#tenantData');
            if ($tenantData.length > 0) {
                countryISO = $tenantData.data('country-iso');
            }
        }

        // Debug logging
        if (typeof console !== 'undefined' && console.log) {
            console.log('Phone Formatter - Country ISO Code detected: ' + countryISO);
        }

        // Get configuration based on country ISO code
        if (typeof getPhoneFormatConfig === 'function') {
            var config = getPhoneFormatConfig(countryISO);
            if (typeof console !== 'undefined' && console.log) {
                console.log('Phone Formatter - Using format for: ' + (config ? config.countryName : 'Default (US)'));
            }
            return config;
        }

        // Default to US format if configuration not available
        return {
            countryCode: 'US',
            countryName: 'United States',
            format: '(XXX) XXX-XXXX',
            placeholder: '(555) 123-4567',
            length: 10,
            regex: /^\d{10}$/,
            formatFunction: function(value) {
                var cleaned = value.replace(/\D/g, '');
                cleaned = cleaned.substring(0, 10);
                if (cleaned.length === 0) {
                    return '';
                } else if (cleaned.length <= 3) {
                    return '(' + cleaned;
                } else if (cleaned.length <= 6) {
                    return '(' + cleaned.slice(0, 3) + ') ' + cleaned.slice(3);
                } else {
                    return '(' + cleaned.slice(0, 3) + ') ' + cleaned.slice(3, 6) + '-' + cleaned.slice(6, 10);
                }
            }
        };
    }

    /**
     * Format phone number based on country configuration
     */
    function formatPhoneNumber(value, config) {
        config = config || getCountryConfig();

        if (config && config.formatFunction) {
            return config.formatFunction(value);
        }

        // Default formatting (just clean digits)
        return value.replace(/\D/g, '');
    }

    /**
     * Get cursor position after formatting
     */
    function getCursorPosition(oldValue, newValue, oldPos) {
        // Count digits before cursor in old value
        const digitsBeforeCursor = oldValue.substring(0, oldPos).replace(/\D/g, '').length;

        // Find new cursor position
        let digitCount = 0;
        let newPos = 0;

        for (let i = 0; i < newValue.length; i++) {
            if (/\d/.test(newValue[i])) {
                digitCount++;
                if (digitCount > digitsBeforeCursor) {
                    break;
                }
            }
            newPos = i + 1;
        }

        return newPos;
    }

    /**
     * Validate phone number based on country configuration
     */
    function validatePhoneNumber(value, config) {
        config = config || getCountryConfig();
        var cleaned = value.replace(/\D/g, '');

        if (config) {
            if (config.length > 0) {
                // Specific length requirement
                return cleaned.length === config.length;
            } else if (config.regex) {
                // Use regex validation
                return config.regex.test(cleaned);
            }
        }

        // Default validation (at least 7 digits for most countries)
        return cleaned.length >= 7;
    }

    /**
     * Initialize phone formatter on an input field
     */
    function initPhoneFormatter(selector) {
        $(selector).each(function() {
            const $input = $(this);

            // Check if already initialized
            if ($input.data('phone-formatter-initialized')) {
                return;
            }

            // Mark as initialized
            $input.data('phone-formatter-initialized', true);

            // Get country configuration
            const config = getCountryConfig();

            // Add placeholder based on country
            if (config && config.placeholder) {
                $input.attr('placeholder', config.placeholder);
            } else {
                $input.attr('placeholder', 'Enter phone number');
            }

            // Store config for this input
            $input.data('phone-config', config);

            // Check if already wrapped
            if ($input.parent().hasClass('phone-input-wrapper')) {
                return;
            }

            // Store original name
            const originalName = $input.attr('name');

            // For search fields, don't change the name structure
            const isSearchField = $input.hasClass('search') || $input.closest('.search-field-group').length > 0;

            let $hiddenInput;
            if (!isSearchField) {
                // Normal behavior for non-search fields
                const hiddenInputId = originalName + '_unformatted';
                $hiddenInput = $('<input type="hidden" />');
                $hiddenInput.attr('name', originalName);
                $hiddenInput.attr('id', hiddenInputId);

                // Change the visible input's name to prevent it from being submitted
                $input.attr('name', originalName + '_display');
                $input.attr('data-original-name', originalName);
            } else {
                // For search fields, keep the original name and don't create hidden field
                $input.attr('data-original-name', originalName);
            }

            // Check if input is part of an input group
            const $inputGroup = $input.closest('.input-group');
            let $wrapper;

            if ($inputGroup.length > 0) {
                // If part of input group, don't wrap the input
                $wrapper = $inputGroup;
                $wrapper.addClass('phone-input-wrapper');
                $wrapper.css('position', 'relative');
            } else {
                // Normal wrapping for standalone inputs
                $wrapper = $input.wrap('<div class="phone-input-wrapper" style="position: relative;"></div>').parent();
            }

            // Add character counter element (initially hidden)
            const $counter = $('<span class="phone-char-counter"></span>');

            // Apply inline styles based on whether it's in an input group or not
            if ($inputGroup.length > 0) {
                // For input groups
                $counter.css({
                    'position': 'absolute',
                    'right': '3%',
                    'top': '30%',
                    'transform': 'translateY(-50%)',
                    'font-size': '12px',
                    'color': '#999',
                    'display': 'none',
                    'pointer-events': 'none',
                    'background': 'white',
                    'padding': '0 3px',
                    'z-index': '10'
                });
            } else {
                // For standalone inputs
                $counter.css({
                    'position': 'absolute',
                    'right': '9%',
                    'top': '48%',
                    'transform': 'translateY(-50%)',
                    'font-size': '12px',
                    'color': '#999',
                    'display': 'none',
                    'pointer-events': 'none',
                    'background': 'white',
                    'padding': '0 3px',
                    'z-index': '10'
                });
            }

            $wrapper.append($counter);
            if ($hiddenInput) {
                $wrapper.append($hiddenInput);
            }

            // Track if user has interacted with the field
            let hasUserInteracted = false;

            // Update counter
            function updateCounter() {
                const cleaned = $input.val().replace(/\D/g, '');
                const maxLength = config && config.length > 0 ? config.length : 10;

                // Only show counter if user has interacted
                if (hasUserInteracted) {
                    $counter.text(cleaned.length + '/' + maxLength);
                    $counter.show();

                    // Adjust position based on jQuery Validate error presence
                    const hasJQueryValidateError = $input.hasClass('error') ||
                                                  $input.attr('aria-invalid') === 'true' ||
                                                  $input.closest('.form-group').find('label.error').length > 0;

                    // For standalone inputs, adjust top position when error is shown
                    if (!$inputGroup.length) {
                        if (hasJQueryValidateError) {
                            $counter.css('top', '30%'); // Move up when error is shown
                        } else {
                            $counter.css('top', '48%'); // Normal position
                        }
                    }

                    // Update counter color based on validity
                    if (validatePhoneNumber($input.val(), config)) {
                        $counter.css('color', '#28a745'); // Green for valid
                    } else if (cleaned.length > 0) {
                        $counter.css('color', '#ffc107'); // Yellow for incomplete
                    } else {
                        $counter.css('color', '#999'); // Gray for empty
                    }
                } else {
                    $counter.hide();
                }
            }

            // Handle focus event
            $input.on('focus', function() {
                // Show placeholder but not validation until they type
                if (!hasUserInteracted && $input.val().length === 0) {
                    if (config && config.placeholder) {
                        $input.attr('placeholder', config.placeholder);
                    }
                }
            });

            // Handle blur event
            $input.on('blur', function() {
                // If field is empty, reset everything
                if ($input.val().length === 0) {
                    // Reset interaction state if empty
                    hasUserInteracted = false;

                    // Hide counter
                    $counter.hide();
                    $counter.text('0/' + (config && config.length > 0 ? config.length : 10));
                    $counter.css('color', '#999');

                    // Remove validation states
                    $wrapper.find('.validation-feedback').remove();
                    $wrapper.removeClass('has-validation');
                    $input.removeClass('is-valid is-invalid error');
                    $input.removeAttr('aria-invalid');

                    // Reset counter position to default
                    if (!$inputGroup.length) {
                        $counter.css('top', '48%');
                    }

                    // Reset hidden input
                    if ($hiddenInput) {
                        $hiddenInput.val('');
                    }
                } else if (!hasUserInteracted) {
                    // Hide counter if user hasn't interacted but field has value
                    $counter.hide();
                    $wrapper.find('.validation-feedback').remove();
                    $wrapper.removeClass('has-validation');
                    $input.removeClass('is-valid is-invalid');
                }
            });

            // Handle input event for real-time formatting
            $input.on('input', function(e) {
                // Mark that user has interacted
                hasUserInteracted = true;

                const oldValue = e.target.value;
                const cursorPos = e.target.selectionStart;

                // Get the raw digit count before formatting
                const oldDigitCount = oldValue.replace(/\D/g, '').length;

                // Format the value
                const newValue = formatPhoneNumber(oldValue, config);

                // Update input value
                e.target.value = newValue;

                // Update hidden input with unformatted value (digits only)
                const unformattedValue = newValue.replace(/\D/g, '');
                if ($hiddenInput) {
                    $hiddenInput.val(unformattedValue);
                } else if (isSearchField) {
                    // For search fields, store unformatted value in data attribute
                    $input.attr('data-unformatted', unformattedValue);
                }

                // Restore cursor position
                const newPos = getCursorPosition(oldValue, newValue, cursorPos);
                e.target.setSelectionRange(newPos, newPos);

                // Update counter
                updateCounter();

                // Check if we just reached the required length
                const requiredLength = config && config.length > 0 ? config.length : 10;
                const previousDigitCount = oldDigitCount > requiredLength ? requiredLength : oldDigitCount;

                // If we just reached the exact required length, force validation update with a small delay
                if (unformattedValue.length === requiredLength && previousDigitCount < requiredLength) {
                    // Use setTimeout to ensure DOM is updated and validation runs after formatting
                    setTimeout(function() {
                        updateValidationState();
                        // Trigger a change event to ensure jQuery Validate also updates
                        $input.trigger('change');
                    }, 10);
                } else {
                    // Normal validation update
                    updateValidationState();
                }
            });

            // Handle paste event
            $input.on('paste', function(e) {
                e.preventDefault();

                // Mark that user has interacted
                hasUserInteracted = true;

                const pastedText = (e.originalEvent.clipboardData || window.clipboardData).getData('text');
                const formatted = formatPhoneNumber(pastedText, config);
                $(this).val(formatted);

                // Update hidden input with unformatted value
                const unformattedValue = formatted.replace(/\D/g, '');
                if ($hiddenInput) {
                    $hiddenInput.val(unformattedValue);
                } else if (isSearchField) {
                    // For search fields, store unformatted value in data attribute
                    $input.attr('data-unformatted', unformattedValue);
                }

                // Update counter and validation immediately
                updateCounter();

                // Force immediate validation for pasted content
                setTimeout(function() {
                    updateValidationState();
                }, 10);
            });

            // Prevent non-numeric input
            $input.on('keypress', function(e) {
                // Allow backspace, delete, tab, escape, enter
                if ([8, 9, 27, 13, 46].indexOf(e.keyCode) !== -1 ||
                    // Allow Ctrl+A, Ctrl+C, Ctrl+V, Ctrl+X
                    (e.keyCode === 65 && e.ctrlKey) ||
                    (e.keyCode === 67 && e.ctrlKey) ||
                    (e.keyCode === 86 && e.ctrlKey) ||
                    (e.keyCode === 88 && e.ctrlKey)) {
                    return;
                }

                // Ensure that it is a number and stop the keypress
                if ((e.shiftKey || (e.keyCode < 48 || e.keyCode > 57)) && (e.keyCode < 96 || e.keyCode > 105)) {
                    e.preventDefault();
                }
            });

            // Additional keyup handler to catch when 10th digit is typed
            $input.on('keyup', function(e) {
                // Only check on number keys
                if ((e.keyCode >= 48 && e.keyCode <= 57) || (e.keyCode >= 96 && e.keyCode <= 105)) {
                    const unformattedValue = $input.val().replace(/\D/g, '');
                    const requiredLength = config && config.length > 0 ? config.length : 10;

                    // If we have exactly the required length, ensure validation shows
                    if (unformattedValue.length === requiredLength) {
                        setTimeout(function() {
                            updateValidationState();
                        }, 50);
                    }
                }
            });

            // Update validation state
            function updateValidationState() {
                // Only show validation if user has interacted
                if (!hasUserInteracted) {
                    $input.removeClass('is-valid is-invalid');
                    $wrapper.find('.validation-feedback').remove();
                    $wrapper.removeClass('has-validation');
                    return;
                }

                // Check if jQuery Validate is showing an error for this field
                const hasJQueryValidateError = $input.hasClass('error') ||
                                              $input.attr('aria-invalid') === 'true' ||
                                              $input.closest('.form-group').find('label.error').length > 0;

                // If jQuery Validate is showing an error, don't show inline validation
                if (hasJQueryValidateError) {
                    $wrapper.find('.validation-feedback').remove();
                    $wrapper.removeClass('has-validation');
                    return;
                }

                const isValid = validatePhoneNumber($input.val(), config);

                if ($input.val().length === 0) {
                    // Empty field - remove validation classes
                    $input.removeClass('is-valid is-invalid');
                    $wrapper.find('.validation-feedback').remove();
                    $wrapper.removeClass('has-validation');
                } else if (isValid) {
                    // Valid phone number
                    $input.removeClass('is-invalid').addClass('is-valid');
                    $wrapper.find('.validation-feedback').remove();

                    // Don't show inline success if jQuery Validate will handle it
                    if (!$input.hasClass('phoneTenant') || !hasJQueryValidateError) {
                        // Different positioning for input groups
                        const validationStyle = $inputGroup.length > 0
                            ? 'font-size: 12px; display: block; position: absolute; top: 60%; left: 0; margin-top: 2px;'
                            : 'font-size: 12px; display: block; position: absolute; top: 100%; left: 0; margin-top: 2px;';

                        // Country-specific success message
                        const successMsg = config && config.countryName
                            ? '✓ Valid ' + config.countryName + ' phone number'
                            : '✓ Valid phone number';

                        $wrapper.append('<span class="validation-feedback text-success" style="' + validationStyle + '">' + successMsg + '</span>');
                        $wrapper.addClass('has-validation');
                    }
                } else {
                    // Don't show inline error if jQuery Validate will handle it
                    if ($input.hasClass('phoneTenant')) {
                        // jQuery Validate will show the error, so just remove inline feedback
                        $input.removeClass('is-valid');
                        $wrapper.find('.validation-feedback').remove();
                        $wrapper.removeClass('has-validation');
                    } else {
                        // Show inline error for non-validated fields
                        $input.removeClass('is-valid').addClass('is-invalid');
                        $wrapper.find('.validation-feedback').remove();

                        // Different positioning for input groups
                        const validationStyle = $inputGroup.length > 0
                            ? 'font-size: 12px; display: block; position: absolute; top: 60%; left: 0; margin-top: 2px;'
                            : 'font-size: 12px; display: block; position: absolute; top: 100%; left: 0; margin-top: 2px;';

                        // Country-specific error message
                        let errorMsg = 'Invalid phone number format';
                        if (config) {
                            if (config.length > 0) {
                                errorMsg = 'Phone number must be ' + config.length + ' digits';
                            } else if (config.format) {
                                errorMsg = 'Format: ' + config.format;
                            }
                        }

                        $wrapper.append('<span class="validation-feedback text-danger" style="' + validationStyle + '">' + errorMsg + '</span>');
                        $wrapper.addClass('has-validation');
                    }
                }
            }

            // Format initial value if present (without showing validation)
            if ($input.val()) {
                const formattedValue = formatPhoneNumber($input.val(), config);
                $input.val(formattedValue);

                // Set hidden input with unformatted value
                const unformattedValue = formattedValue.replace(/\D/g, '');
                if ($hiddenInput) {
                    $hiddenInput.val(unformattedValue);
                } else if (isSearchField) {
                    // For search fields, store unformatted value in data attribute
                    $input.attr('data-unformatted', unformattedValue);
                }
            }

            // Handle form reset
            const $form = $input.closest('form');
            if ($form.length > 0) {
                // Listen for form reset events
                $form.on('reset', function() {
                    // Small delay to let the form reset complete
                    setTimeout(function() {
                        // Reset the input value
                        $input.val('');

                        // Reset hidden input
                        if ($hiddenInput) {
                            $hiddenInput.val('');
                        }

                        // Reset interaction state
                        hasUserInteracted = false;

                        // Remove all validation classes
                        $input.removeClass('is-valid is-invalid error');
                        $input.removeAttr('aria-invalid');

                        // Remove validation feedback
                        $wrapper.find('.validation-feedback').remove();
                        $wrapper.removeClass('has-validation');

                        // Hide and reset counter
                        $counter.hide();
                        $counter.text('0/' + (config && config.length > 0 ? config.length : 10));
                        $counter.css('color', '#999');

                        // Reset counter position to default
                        if (!$inputGroup.length) {
                            $counter.css('top', '48%');
                        }

                        // Remove any jQuery Validate error labels
                        $wrapper.find('label.error').remove();
                        $input.parent().find('label.error').remove();
                    }, 50);
                });
            }

            // Watch for jQuery Validate error changes to adjust counter position
            if (typeof $.validator !== 'undefined') {
                // Listen for validation events on the input
                $input.on('focusout.validate keyup.validate', function() {
                    // Small delay to let jQuery Validate update the DOM
                    setTimeout(function() {
                        updateCounter();
                    }, 50);
                });

                // Also watch the form's validate event
                if ($form.length && $form.data('validator')) {
                    const originalShowLabel = $form.data('validator').showLabel;
                    if (originalShowLabel) {
                        $form.data('validator').showLabel = function(element, message) {
                            const result = originalShowLabel.apply(this, arguments);
                            // Update counter position after validation label is shown
                            if (element === $input[0]) {
                                setTimeout(function() {
                                    updateCounter();
                                }, 50);
                            }
                            return result;
                        };
                    }
                }
            }
        });
    }

    // jQuery plugin
    $.fn.phoneFormatter = function() {
        return this.each(function() {
            initPhoneFormatter(this);
        });
    };

    // Auto-initialize on elements with class 'phone-format', 'phone-format-us', or 'phoneTenant'
    $(document).ready(function() {
        $('.phone-format, .phone-format-us, .phoneTenant').phoneFormatter();
    });

    /**
     * Get unformatted phone number (digits only)
     */
    function getUnformattedValue(value) {
        return value.replace(/\D/g, '');
    }

    // Export for global use
    window.PhoneFormatter = {
        format: formatPhoneNumber,
        validate: validatePhoneNumber,
        init: initPhoneFormatter,
        getUnformatted: getUnformattedValue,
        getCountryConfig: getCountryConfig
    };

    // jQuery Validate Integration for Tenant-Based Phone Validation
    $(document).ready(function() {
        if (typeof $.validator !== 'undefined') {

            // Create tenant-based phone validator
            $.validator.addMethod("phoneTenant", function(value, element) {
                // Allow empty values for non-required fields
                if (!value || value.trim() === '') {
                    // If field is not required, empty is valid
                    if (!$(element).hasClass('required') &&
                        $(element).attr('required') !== 'required' &&
                        $(element).prop('required') !== true) {
                        return true;
                    }
                }

                // If value is present, validate it
                if (value && value.trim() !== '') {
                    // Get tenant's country configuration
                    var config = getCountryConfig();

                    // Validate using country-specific rules
                    return validatePhoneNumber(value, config);
                }

                // Empty value for required field will be handled by required validator
                return true;

            }, function(params, element) {
                // Dynamic error message based on country
                var config = getCountryConfig();

                if (config && config.countryName) {
                    return "Please enter a valid " + config.countryName + " phone number";
                }

                return "Please enter a valid phone number";
            });

            // Auto-apply validation rules to phone fields
            setTimeout(function() {
                $('.phoneTenant, .phone-format').each(function() {
                    var $input = $(this);
                    var $form = $input.closest('form');

                    // Only add rules if form has validator initialized
                    if ($form.length > 0 && $form.data('validator')) {
                        // Check if field should be required - only if explicitly marked as required
                        var isRequired = $input.hasClass('required') ||
                                       $input.attr('required') === 'required' ||
                                       $input.prop('required') === true ||
                                       $input.attr('data-required') === 'true';

                        try {
                            // Only add phoneTenant validation, not required validation
                            var rules = {
                                phoneTenant: true
                            };

                            // Only add required rule if field is explicitly marked as required
                            if (isRequired) {
                                rules.required = true;
                            }

                            $input.rules('add', rules);
                        } catch(e) {
                            // Form validator might not be initialized yet
                            console.log('Could not add validation rule to', $input.attr('name'));
                        }
                    }
                });
            }, 500); // Small delay to ensure forms are initialized
        }
    });

})(jQuery);