/**
 * Phone Format Configuration for different countries
 * This configuration uses ISO country codes (A2) for consistent identification
 */

var PhoneFormatsConfig = {
    // United States
    'US': {
        countryCode: 'US',
        countryName: 'United States',
        format: '(XXX) XXX-XXXX',
        placeholder: '(555) 123-4567',
        length: 10,
        regex: /^\d{10}$/,
        invalidPrefixes: ['000'],  // Invalid area codes
        formatFunction: function(value) {
            // Remove all non-digits
            var cleaned = value.replace(/\D/g, '');

            // Format as (XXX) XXX-XXXX
            if (cleaned.length <= 3) {
                return cleaned;
            } else if (cleaned.length <= 6) {
                return '(' + cleaned.slice(0, 3) + ') ' + cleaned.slice(3);
            } else {
                return '(' + cleaned.slice(0, 3) + ') ' + cleaned.slice(3, 6) + '-' + cleaned.slice(6, 10);
            }
        }
    },

    // Canada
    'CA': {
        countryCode: 'CA',
        countryName: 'Canada',
        format: '(XXX) XXX-XXXX',
        placeholder: '(416) 123-4567',
        length: 10,
        regex: /^\d{10}$/,
        invalidPrefixes: ['000'],  // Invalid area codes
        formatFunction: function(value) {
            // Same as US format
            var cleaned = value.replace(/\D/g, '');
            if (cleaned.length <= 3) {
                return cleaned;
            } else if (cleaned.length <= 6) {
                return '(' + cleaned.slice(0, 3) + ') ' + cleaned.slice(3);
            } else {
                return '(' + cleaned.slice(0, 3) + ') ' + cleaned.slice(3, 6) + '-' + cleaned.slice(6, 10);
            }
        }
    },

    // United Kingdom
    'GB': {
        countryCode: 'GB',
        countryName: 'United Kingdom',
        format: 'XXXX XXX XXXX',
        placeholder: '0207 123 4567',
        length: 11,
        regex: /^\d{11}$/,
        invalidPrefixes: ['0000'],  // Invalid prefixes (4 digits for UK)
        formatFunction: function(value) {
            var cleaned = value.replace(/\D/g, '');
            if (cleaned.length <= 4) {
                return cleaned;
            } else if (cleaned.length <= 7) {
                return cleaned.slice(0, 4) + ' ' + cleaned.slice(4);
            } else {
                return cleaned.slice(0, 4) + ' ' + cleaned.slice(4, 7) + ' ' + cleaned.slice(7, 11);
            }
        }
    },

    // India
    'IN': {
        countryCode: 'IN',
        countryName: 'India',
        format: 'XXXXX XXXXX',
        placeholder: '98765 43210',
        length: 10,
        regex: /^\d{10}$/,
        formatFunction: function(value) {
            var cleaned = value.replace(/\D/g, '');
            if (cleaned.length <= 5) {
                return cleaned;
            } else {
                return cleaned.slice(0, 5) + ' ' + cleaned.slice(5, 10);
            }
        }
    },

    // Australia
    'AU': {
        countryCode: 'AU',
        countryName: 'Australia',
        format: 'XXXX XXX XXX',
        placeholder: '0412 345 678',
        length: 10,
        regex: /^\d{10}$/,
        formatFunction: function(value) {
            var cleaned = value.replace(/\D/g, '');
            if (cleaned.length <= 4) {
                return cleaned;
            } else if (cleaned.length <= 7) {
                return cleaned.slice(0, 4) + ' ' + cleaned.slice(4);
            } else {
                return cleaned.slice(0, 4) + ' ' + cleaned.slice(4, 7) + ' ' + cleaned.slice(7, 10);
            }
        }
    },

    // Germany
    'DE': {
        countryCode: 'DE',
        countryName: 'Germany',
        format: 'XXX XXXXXXXX',
        placeholder: '030 12345678',
        length: 11,
        regex: /^\d{11}$/,
        formatFunction: function(value) {
            var cleaned = value.replace(/\D/g, '');
            if (cleaned.length <= 3) {
                return cleaned;
            } else {
                return cleaned.slice(0, 3) + ' ' + cleaned.slice(3, 11);
            }
        }
    },

    // France
    'FR': {
        countryCode: 'FR',
        countryName: 'France',
        format: 'XX XX XX XX XX',
        placeholder: '01 23 45 67 89',
        length: 10,
        regex: /^\d{10}$/,
        formatFunction: function(value) {
            var cleaned = value.replace(/\D/g, '');
            var formatted = '';
            for (var i = 0; i < cleaned.length && i < 10; i += 2) {
                if (formatted) formatted += ' ';
                formatted += cleaned.slice(i, Math.min(i + 2, cleaned.length));
            }
            return formatted;
        }
    },

    // Japan
    'JP': {
        countryCode: 'JP',
        countryName: 'Japan',
        format: 'XXX-XXXX-XXXX',
        placeholder: '090-1234-5678',
        length: 11,
        regex: /^\d{11}$/,
        formatFunction: function(value) {
            var cleaned = value.replace(/\D/g, '');
            if (cleaned.length <= 3) {
                return cleaned;
            } else if (cleaned.length <= 7) {
                return cleaned.slice(0, 3) + '-' + cleaned.slice(3);
            } else {
                return cleaned.slice(0, 3) + '-' + cleaned.slice(3, 7) + '-' + cleaned.slice(7, 11);
            }
        }
    },

    // Brazil
    'BR': {
        countryCode: 'BR',
        countryName: 'Brazil',
        format: '(XX) XXXXX-XXXX',
        placeholder: '(11) 98765-4321',
        length: 11,
        regex: /^\d{11}$/,
        invalidPrefixes: ['00'],  // Invalid area codes (2 digits for Brazil)
        formatFunction: function(value) {
            var cleaned = value.replace(/\D/g, '');
            if (cleaned.length <= 2) {
                return cleaned;
            } else if (cleaned.length <= 7) {
                return '(' + cleaned.slice(0, 2) + ') ' + cleaned.slice(2);
            } else {
                return '(' + cleaned.slice(0, 2) + ') ' + cleaned.slice(2, 7) + '-' + cleaned.slice(7, 11);
            }
        }
    },

    // Mexico
    'MX': {
        countryCode: 'MX',
        countryName: 'Mexico',
        format: 'XX-XXXX-XXXX',
        placeholder: '55-1234-5678',
        length: 10,
        regex: /^\d{10}$/,
        formatFunction: function(value) {
            var cleaned = value.replace(/\D/g, '');
            if (cleaned.length <= 2) {
                return cleaned;
            } else if (cleaned.length <= 6) {
                return cleaned.slice(0, 2) + '-' + cleaned.slice(2);
            } else {
                return cleaned.slice(0, 2) + '-' + cleaned.slice(2, 6) + '-' + cleaned.slice(6, 10);
            }
        }
    },

    // South Africa
    'ZA': {
        countryCode: 'ZA',
        countryName: 'South Africa',
        format: 'XXX XXX XXXX',
        placeholder: '082 123 4567',
        length: 10,
        regex: /^\d{10}$/,
        invalidPrefixes: ['000'],  // Invalid prefixes
        formatFunction: function(value) {
            var cleaned = value.replace(/\D/g, '');
            if (cleaned.length <= 3) {
                return cleaned;
            } else if (cleaned.length <= 6) {
                return cleaned.slice(0, 3) + ' ' + cleaned.slice(3);
            } else {
                return cleaned.slice(0, 3) + ' ' + cleaned.slice(3, 6) + ' ' + cleaned.slice(6, 10);
            }
        }
    },

    // China
    'CN': {
        countryCode: 'CN',
        countryName: 'China',
        format: 'XXX XXXX XXXX',
        placeholder: '138 1234 5678',
        length: 11,
        regex: /^\d{11}$/,
        formatFunction: function(value) {
            var cleaned = value.replace(/\D/g, '');
            if (cleaned.length <= 3) {
                return cleaned;
            } else if (cleaned.length <= 7) {
                return cleaned.slice(0, 3) + ' ' + cleaned.slice(3);
            } else {
                return cleaned.slice(0, 3) + ' ' + cleaned.slice(3, 7) + ' ' + cleaned.slice(7, 11);
            }
        }
    },

    // Spain
    'ES': {
        countryCode: 'ES',
        countryName: 'Spain',
        format: 'XXX XX XX XX',
        placeholder: '612 34 56 78',
        length: 9,
        regex: /^\d{9}$/,
        invalidPrefixes: ['000'],  // Invalid prefixes
        formatFunction: function(value) {
            var cleaned = value.replace(/\D/g, '');
            if (cleaned.length <= 3) {
                return cleaned;
            } else if (cleaned.length <= 5) {
                return cleaned.slice(0, 3) + ' ' + cleaned.slice(3);
            } else if (cleaned.length <= 7) {
                return cleaned.slice(0, 3) + ' ' + cleaned.slice(3, 5) + ' ' + cleaned.slice(5);
            } else {
                return cleaned.slice(0, 3) + ' ' + cleaned.slice(3, 5) + ' ' + cleaned.slice(5, 7) + ' ' + cleaned.slice(7, 9);
            }
        }
    },

    // Italy
    'IT': {
        countryCode: 'IT',
        countryName: 'Italy',
        format: 'XXX XXX XXXX',
        placeholder: '333 123 4567',
        length: 10,
        regex: /^\d{10}$/,
        formatFunction: function(value) {
            var cleaned = value.replace(/\D/g, '');
            if (cleaned.length <= 3) {
                return cleaned;
            } else if (cleaned.length <= 6) {
                return cleaned.slice(0, 3) + ' ' + cleaned.slice(3);
            } else {
                return cleaned.slice(0, 3) + ' ' + cleaned.slice(3, 6) + ' ' + cleaned.slice(6, 10);
            }
        }
    },

    // Russia
    'RU': {
        countryCode: 'RU',
        countryName: 'Russia',
        format: 'XXX XXX-XX-XX',
        placeholder: '915 123-45-67',
        length: 10,
        regex: /^\d{10}$/,
        formatFunction: function(value) {
            var cleaned = value.replace(/\D/g, '');
            if (cleaned.length <= 3) {
                return cleaned;
            } else if (cleaned.length <= 6) {
                return cleaned.slice(0, 3) + ' ' + cleaned.slice(3);
            } else if (cleaned.length <= 8) {
                return cleaned.slice(0, 3) + ' ' + cleaned.slice(3, 6) + '-' + cleaned.slice(6);
            } else {
                return cleaned.slice(0, 3) + ' ' + cleaned.slice(3, 6) + '-' + cleaned.slice(6, 8) + '-' + cleaned.slice(8, 10);
            }
        }
    }
};

/**
 * Get phone format configuration for a country
 * @param {string} countryCode - The ISO country code (2-letter like US, CA, GB)
 * @returns {object} Phone format configuration for the country
 */
function getPhoneFormatConfig(countryCode) {
    if (countryCode && PhoneFormatsConfig[countryCode]) {
        return PhoneFormatsConfig[countryCode];
    }
    // Default to US format if country not found or not configured
    return PhoneFormatsConfig['US'];
}

/**
 * To add more restrictions:
 * 1. Add to invalidPrefixes array: invalidPrefixes: ['000', '111', '999']
 * 2. Add customValidation function for complex rules
 * 3. Add invalidPatterns array for regex-based restrictions
 */

// Export for use in other files
if (typeof module !== 'undefined' && module.exports) {
    module.exports = { PhoneFormatsConfig, getPhoneFormatConfig };
}