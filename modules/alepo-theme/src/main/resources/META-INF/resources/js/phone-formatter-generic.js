/**
 * Generic Phone Number Formatter
 * Supports multiple country formats based on tenant configuration
 */
(function($) {
    'use strict';

    /**
     * Get country configuration for phone formatting
     */
    function getCountryConfig() {
        var countryISO = null;

        // Check global variable
        if (typeof window.tenantCountryISO !== 'undefined' && window.tenantCountryISO) {
            countryISO = window.tenantCountryISO;
        }

        // Check hidden input field
        if (!countryISO) {
            var $hiddenCountryISO = $('#tenantCountryISO');
            if ($hiddenCountryISO.length > 0) {
                countryISO = $hiddenCountryISO.val();
            }
        }

        // Check meta tag
        if (!countryISO) {
            var $metaCountryISO = $('meta[name="tenant-country-iso"]');
            if ($metaCountryISO.length > 0) {
                countryISO = $metaCountryISO.attr('content');
            }
        }

        // Check data attribute
        if (!countryISO) {
            var $tenantData = $('#tenantData');
            if ($tenantData.length > 0) {
                countryISO = $tenantData.data('country-iso');
            }
        }

        // Get configuration based on country ISO code
        if (typeof getPhoneFormatConfig === 'function') {
            var config = getPhoneFormatConfig(countryISO);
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
     * Check if phone number has invalid prefix
     */
    function hasInvalidPrefix(value, config) {
        config = config || getCountryConfig();
        var cleaned = value.replace(/\D/g, '');

        // Check if config has invalidPrefixes defined
        if (config && config.invalidPrefixes && config.invalidPrefixes.length > 0) {
            for (var i = 0; i < config.invalidPrefixes.length; i++) {
                var prefix = config.invalidPrefixes[i];
                if (cleaned.startsWith(prefix)) {
                    return prefix;  // Return the actual invalid prefix found
                }
            }
        }

        return null;  // No invalid prefix found
    }

    /**
     * Check if phone number matches invalid patterns
     */
    function hasInvalidPattern(value, config) {
        config = config || getCountryConfig();
        var cleaned = value.replace(/\D/g, '');

        // Check if config has invalidPatterns defined
        if (config && config.invalidPatterns && config.invalidPatterns.length > 0) {
            for (var i = 0; i < config.invalidPatterns.length; i++) {
                var patternObj = config.invalidPatterns[i];
                if (patternObj.pattern && patternObj.pattern.test(cleaned)) {
                    return { invalid: true, message: patternObj.message };
                }
            }
        }

        return { invalid: false };
    }

    /**
     * Run custom validation if defined
     */
    function runCustomValidation(value, config) {
        config = config || getCountryConfig();
        var cleaned = value.replace(/\D/g, '');

        // Check if config has customValidation function
        if (config && typeof config.customValidation === 'function') {
            return config.customValidation(cleaned);
        }

        return { valid: true };
    }

    /**
     * Validate phone number
     */
    function validatePhoneNumber(value, config) {
        config = config || getCountryConfig();
        var cleaned = value.replace(/\D/g, '');

        // Check invalid prefixes
        var invalidPrefix = hasInvalidPrefix(value, config);
        if (invalidPrefix) {
            var message = "Phone numbers starting with '" + invalidPrefix + "' are not allowed";
            return { valid: false, message: message };
        }

        // Check invalid patterns
        var patternCheck = hasInvalidPattern(value, config);
        if (patternCheck.invalid) {
            return { valid: false, message: patternCheck.message };
        }

        // Run custom validation
        var customCheck = runCustomValidation(value, config);
        if (customCheck.valid === false) {
            return { valid: false, message: customCheck.message };
        }

        // Check length and format
        if (config) {
            if (config.length > 0) {
                if (cleaned.length !== config.length) {
                    return { valid: false };
                }
            } else if (config.regex) {
                if (!config.regex.test(cleaned)) {
                    return { valid: false };
                }
            }
        } else {
            // Default validation (at least 7 digits for most countries)
            if (cleaned.length < 7) {
                return { valid: false };
            }
        }

        // All validations passed
        return { valid: true };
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

            // Counter element removed - no longer needed
            if ($hiddenInput) {
                $wrapper.append($hiddenInput);
            }

            // Track if user has interacted with the field
            let hasUserInteracted = false;

            // Counter function removed - no longer needed
            function updateCounter() {
                // Function kept for compatibility but does nothing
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

                    // Counter removed - no action needed

                    // Remove any error states
                    $input.removeClass('error');
                    $input.removeAttr('aria-invalid');

                    // Counter removed - no action needed

                    // Reset hidden input
                    if ($hiddenInput) {
                        $hiddenInput.val('');
                    }
                } else if (!hasUserInteracted) {
                    // No validation needed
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
                let newValue = formatPhoneNumber(oldValue, config);

                // For search fields, skip validation - allow partial and any prefix
                if (!isSearchField) {
                    // Check for invalid prefix and prevent it in real-time (only for non-search fields)
                    var invalidPrefix = hasInvalidPrefix(newValue, config);
                    if (invalidPrefix) {
                        // Clear the input or keep the last valid state
                        newValue = '';
                    }
                }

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

                // Force validation when reaching required length
                if (unformattedValue.length === requiredLength && previousDigitCount < requiredLength) {
                    setTimeout(function() {
                        updateValidationState();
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
                let formatted = formatPhoneNumber(pastedText, config);

                // For search fields, skip validation - allow any prefix
                if (!isSearchField) {
                    // Check for invalid prefix and prevent paste if invalid (only for non-search fields)
                    var invalidPrefix = hasInvalidPrefix(formatted, config);
                    if (invalidPrefix) {
                        // Don't paste invalid numbers
                        formatted = '';
                    }
                }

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

                // Block non-numeric keys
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

                    // Validate when required length reached
                    if (unformattedValue.length === requiredLength) {
                        setTimeout(function() {
                            updateValidationState();
                        }, 50);
                    }
                }
            });

            // Update validation state - simplified to not add any classes
            function updateValidationState() {
                // Function kept for compatibility but no longer adds validation classes
                // All validation feedback and classes have been removed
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

            // Watch for programmatic value changes (for search form submissions/resets)
            // This handles cases where the value is set via JavaScript or server-side
            if (isSearchField) {
                // Periodically check if value changed and reformat
                // This handles cases where values are set programmatically after page load
                setInterval(function() {
                    var currentValue = $input[0].value; // Use native property, not jQuery
                    if (currentValue) {
                        var unformatted = currentValue.replace(/\D/g, '');
                        var formatted = formatPhoneNumber(currentValue, config);

                        // Only update if formatting changed
                        if (formatted !== currentValue && unformatted.length > 0) {
                            $input[0].value = formatted;
                            $input.attr('data-unformatted', unformatted);
                        }
                    }
                }, 500); // Check every 500ms for programmatic changes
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

                        // Remove error classes
                        $input.removeClass('error');
                        $input.removeAttr('aria-invalid');

                        // Counter removed - no action needed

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

    // Auto-initialize phone formatter
    $(document).ready(function() {
        $('.phone-format, .phone-format-us, .phoneTenant').phoneFormatter();
    });

    /**
     * Get unformatted phone number (digits only)
     */
    function getUnformattedValue(value) {
        return value.replace(/\D/g, '');
    }

    /**
     * Reformat all phone fields
     */
    function reformatAll() {
        $('.phone-format, .phone-format-us, .phoneTenant').each(function() {
            var $field = $(this);
            var value = $field.val();
            if (value) {
                var config = getCountryConfig();
                var formatted = formatPhoneNumber(value, config);
                $field.val(formatted);

                // Update hidden field or data attribute
                var unformatted = formatted.replace(/\D/g, '');
                var hiddenFieldName = $field.attr('data-original-name');
                if (hiddenFieldName) {
                    $('input[name="' + hiddenFieldName + '"]').val(unformatted);
                }
                $field.attr('data-unformatted', unformatted);
            }
        });
    }

    // Export for global use
    window.PhoneFormatter = {
        format: formatPhoneNumber,
        validate: validatePhoneNumber,
        hasInvalidPrefix: hasInvalidPrefix,
        hasInvalidPattern: hasInvalidPattern,
        runCustomValidation: runCustomValidation,
        init: initPhoneFormatter,
        getUnformatted: getUnformattedValue,
        getCountryConfig: getCountryConfig,
        reformatAll: reformatAll  // New method for manual reformatting
    };

    /**
     * Phone number restrictions are enforced from phone-formats-config.js
     * Search fields are exempt from validation to allow partial searches
     */

    // jQuery Validate Integration
    $(document).ready(function() {
        if (typeof $.validator !== 'undefined') {

            // Phone validator
            $.validator.addMethod("phoneTenant", function(value, element) {
                // Allow empty for non-required fields
                if (!value || value.trim() === '') {
                    if (!$(element).hasClass('required') &&
                        $(element).attr('required') !== 'required' &&
                        $(element).prop('required') !== true) {
                        return true;
                    }
                }

                // Validate if value present
                if (value && value.trim() !== '') {
                    var config = getCountryConfig();
                    var validationResult = validatePhoneNumber(value, config);

                    if (!validationResult.valid) {
                        $(element).data('phone-validation-error', validationResult.message || null);
                        return false;
                    }

                    // Clear any previous error
                    $(element).removeData('phone-validation-error');
                    return true;
                }

                // Empty value for required field will be handled by required validator
                return true;

            }, function(params, element) {
                // Dynamic error message based on validation result
                var config = getCountryConfig();
                var customError = $(element).data('phone-validation-error');

                // If there's a custom error message from validation, use it
                if (customError) {
                    return customError;
                }

                // Default error message based on country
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

                    // Check if this is a search field
                    var isSearchField = $input.hasClass('search') ||
                                       $input.closest('.search-field-group').length > 0 ||
                                       $input.closest('[class*="search"]').length > 0;

                    // Skip validation for search fields - they need to allow partial input
                    if (isSearchField) {
                        return; // Don't add validation to search fields
                    }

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
                        }
                    }
                });
            }, 500); // Delay for form initialization
        }
    });

})(jQuery);