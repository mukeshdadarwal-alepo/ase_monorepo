/**
 * Phone Number Formatter for USA format (XXX) XXX-XXXX
 * Provides real-time formatting, validation, and input masking
 */
(function($) {
    'use strict';

    /**
     * Format phone number to (XXX) XXX-XXXX format
     */
    function formatPhoneNumber(value) {
        // Remove all non-digit characters
        const cleaned = value.replace(/\D/g, '');

        // Limit to 10 digits
        const limited = cleaned.substring(0, 10);

        // Apply formatting
        if (limited.length === 0) {
            return '';
        } else if (limited.length <= 3) {
            return '(' + limited;
        } else if (limited.length <= 6) {
            return '(' + limited.substring(0, 3) + ') ' + limited.substring(3);
        } else {
            return '(' + limited.substring(0, 3) + ') ' + limited.substring(3, 6) + '-' + limited.substring(6);
        }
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
     * Validate phone number (must be exactly 10 digits)
     */
    function validatePhoneNumber(value) {
        const cleaned = value.replace(/\D/g, '');
        return cleaned.length === 10;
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

            // Add placeholder
            $input.attr('placeholder', '(XXX) XXX-XXXX');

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
                // The search will use the unformatted value directly
                $input.attr('data-original-name', originalName);
            }

            // Check if input is part of an input group
            const $inputGroup = $input.closest('.input-group');
            let $wrapper;

            if ($inputGroup.length > 0) {
                // If part of input group, don't wrap the input, use the input group as wrapper
                $wrapper = $inputGroup;
                $wrapper.addClass('phone-input-wrapper');
                $wrapper.css('position', 'relative');
            } else {
                // Normal wrapping for standalone inputs
                $wrapper = $input.wrap('<div class="phone-input-wrapper" style="position: relative;"></div>').parent();
            }

            // Add character counter element (initially hidden)
            // Different positioning for input groups vs standalone inputs
            const $counter = $('<span class="phone-char-counter"></span>');

            // Apply inline styles based on whether it's in an input group or not
            if ($inputGroup.length > 0) {
                // For input groups: right: 3%, top: 32%
                $counter.css({
                    'position': 'absolute',
                    'right': '3%',
                    'top': '32%',
                    'transform': 'translateY(-50%)',
                    'font-size': '12px',
                    'color': '#999',
                    'display': 'none',
                    'pointer-events': 'none',
                    'padding': '0 3px',
                    'z-index': '10'
                });
            } else {
                // For standalone inputs: right: 9%
                $counter.css({
                    'position': 'absolute',
                    'right': '9%',
                    'top': '48%',
                    'transform': 'translateY(-50%)',
                    'font-size': '12px',
                    'color': '#999',
                    'display': 'none',
                    'pointer-events': 'none',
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

                // Only show counter if user has interacted
                if (hasUserInteracted) {
                    $counter.text(cleaned.length + '/10');
                    $counter.show();

                    // Update counter color based on validity
                    if (cleaned.length === 10) {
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
                    $input.attr('placeholder', '(XXX) XXX-XXXX');
                }
            });

            // Handle blur event
            $input.on('blur', function() {
                // Hide counter if field is empty and user hasn't typed
                if (!hasUserInteracted || $input.val().length === 0) {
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

                // Format the value
                const newValue = formatPhoneNumber(oldValue);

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

                // Update validation state
                updateValidationState();
            });

            // Handle paste event
            $input.on('paste', function(e) {
                e.preventDefault();

                // Mark that user has interacted
                hasUserInteracted = true;

                const pastedText = (e.originalEvent.clipboardData || window.clipboardData).getData('text');
                const formatted = formatPhoneNumber(pastedText);
                $(this).val(formatted);

                // Update hidden input with unformatted value
                const unformattedValue = formatted.replace(/\D/g, '');
                if ($hiddenInput) {
                    $hiddenInput.val(unformattedValue);
                } else if (isSearchField) {
                    // For search fields, store unformatted value in data attribute
                    $input.attr('data-unformatted', unformattedValue);
                }

                updateCounter();
                updateValidationState();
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

            // Update validation state
            function updateValidationState() {
                // Only show validation if user has interacted
                if (!hasUserInteracted) {
                    $input.removeClass('is-valid is-invalid');
                    $wrapper.find('.validation-feedback').remove();
                    $wrapper.removeClass('has-validation');
                    return;
                }

                const isValid = validatePhoneNumber($input.val());

                if ($input.val().length === 0) {
                    // Empty field - remove validation classes
                    $input.removeClass('is-valid is-invalid');
                    $wrapper.find('.validation-feedback').remove();
                    $wrapper.removeClass('has-validation');
                } else if (isValid) {
                    // Valid phone number
                    $input.removeClass('is-invalid').addClass('is-valid');
                    $wrapper.find('.validation-feedback').remove();

                    // Different positioning for input groups
                    const validationStyle = $inputGroup.length > 0
                        ? 'font-size: 12px; display: block; position: absolute; top: 60%; left: 0; margin-top: 2px;'
                        : 'font-size: 12px; display: block; position: absolute; top: 100%; left: 0; margin-top: 2px;';

                    $wrapper.append('<span class="validation-feedback text-success" style="' + validationStyle + '">✓ Valid phone number</span>');
                    $wrapper.addClass('has-validation');
                } else {
                    // Invalid phone number
                    $input.removeClass('is-valid').addClass('is-invalid');
                    $wrapper.find('.validation-feedback').remove();

                    // Different positioning for input groups
                    const validationStyle = $inputGroup.length > 0
                        ? 'font-size: 12px; display: block; position: absolute; top: 60%; left: 0; margin-top: 2px;'
                        : 'font-size: 12px; display: block; position: absolute; top: 100%; left: 0; margin-top: 2px;';

                    $wrapper.append('<span class="validation-feedback text-danger" style="' + validationStyle + '">Phone number must be 10 digits</span>');
                    $wrapper.addClass('has-validation');
                }
            }

            // Format initial value if present (without showing validation)
            if ($input.val()) {
                const formattedValue = formatPhoneNumber($input.val());
                $input.val(formattedValue);

                // Set hidden input with unformatted value
                const unformattedValue = formattedValue.replace(/\D/g, '');
                if ($hiddenInput) {
                    $hiddenInput.val(unformattedValue);
                } else if (isSearchField) {
                    // For search fields, store unformatted value in data attribute
                    $input.attr('data-unformatted', unformattedValue);
                }

                // Don't show counter or validation for pre-filled values
            }
        });
    }

    // jQuery plugin
    $.fn.phoneFormatter = function() {
        return this.each(function() {
            initPhoneFormatter(this);
        });
    };

    // Auto-initialize on elements with class 'phone-format-us'
    $(document).ready(function() {
        $('.phone-format-us').phoneFormatter();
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
        getUnformatted: getUnformattedValue
    };

})(jQuery);