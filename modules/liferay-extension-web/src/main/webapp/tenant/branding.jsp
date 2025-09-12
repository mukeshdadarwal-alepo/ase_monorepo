
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>
<%@ taglib uri="http://www.alepo.com/core" prefix="alepo-core" %>

<portlet:defineObjects />

<c:if test="${recordId != 0}">
    <h4 class="alepo-card-header generic-text-color mt-4">
        <alepo-core:message key="BRANDING"/>
    </h4>
    <div class="alepo-card-body border-bottom card-border-color">
        <div class="row px-4 taglib-search-iterator">
            <!-- Light Theme Logo Upload Section -->
            <alepo-core:div dependson="companyLogo" class="col-md-6 pb-2">
                <div class="row">
                    <alepo-core:span class="companyLogo">
                        <label class="field-label"><alepo-core:message key="LIGHT_THEME_LOGO"/></label>
                    </alepo-core:span>
                </div>
                <div class="row">
                    <div class="col-12 pr-8">
                        <!-- Upload Container -->
                        <div id="lightLogoUploadContainer" style="display: none;" class="card">
                            <div class="text-center">
                                <div class="mb-2">
                                    <i class="fa fa-cloud-upload fa-2x text-muted"></i>
                                </div>
                                <div class="mb-3">
                                    <h6 class="text-muted mb-1">Upload Light Theme Logo</h6>
                                    <p class="text-muted small mb-2">PNG format only, max 2MB</p>
                                    <button type="button" class="btn btn-outline-primary btn-sm" id="lightLogoSelectBtn" onclick="document.getElementById('lightLogoFileInput').click(); return false;">
                                        <i class="fa fa-upload"></i> Choose File
                                    </button>
                                </div>
                                <input type="file" id="lightLogoFileInput" style="display:none;" accept="image/png" />
                            </div>
                            <!-- Progress Bar -->
                            <div id="lightUploadProgress" class="progress mt-3" style="display:none;">
                                <div class="progress-bar progress-bar-striped progress-bar-animated" role="progressbar" style="width: 0%"></div>
                            </div>
                        </div>
                        
                        <!-- File Preview with Actions -->
                        <div id="lightLogoPreviewArea" style="display:none;" class="mt-2">
                            <div class="card">
                                <div class="card-body p-3">
                                    <div class="d-flex align-items-center">
                                        <div class="mr-3">
                                            <img id="lightLogoPreview" src="" alt="Light Logo" class="border rounded" style="height: 50px; width: auto; max-width: 120px; object-fit: contain;" />
                                        </div>
                                        <div class="flex-grow-1">
                                            <div id="lightLogoFileName" />
                                            <div id="lightLogoFileInfo" class="text-muted small">PNG Image</div>
                                        </div>
                                        <div class="d-flex flex-column">
                                            <button type="button" class="btn btn-sm btn-outline-danger" id="removeLightLogo" title="Remove Light Logo">
                                                <i class="fa fa-trash"></i>
                                            </button>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        
                        <!-- Messages -->
                        <div id="lightLogoMessage" class="mt-2"></div>
                    </div>
                </div>
            </alepo-core:div>
            
            <!-- Dark Theme Logo Upload Section -->
            <alepo-core:div dependson="companyLogo" class="col-md-6 pb-2">
                <div class="row">
                    <alepo-core:span class="companyLogo">
                        <label class="field-label"><alepo-core:message key="DARK_THEME_LOGO"/></label>
                    </alepo-core:span>
                </div>
                <div class="row">
                    <div class="col-12 pr-8">
                        <!-- Upload Container -->
                        <div id="darkLogoUploadContainer" style="display: none;" class="card">
                            <div class="text-center">
                                <div class="mb-2">
                                    <i class="fa fa-cloud-upload fa-2x text-muted"></i>
                                </div>
                                <div class="mb-3">
                                    <h6 class="text-muted mb-1">Upload Dark Theme Logo</h6>
                                    <p class="text-muted small mb-2">PNG format only, max 2MB</p>
                                    <button type="button" class="btn btn-outline-primary btn-sm" id="darkLogoSelectBtn" onclick="document.getElementById('darkLogoFileInput').click(); return false;">
                                        <i class="fa fa-upload"></i> Choose File
                                    </button>
                                </div>
                                <input type="file" id="darkLogoFileInput" style="display:none;" accept="image/png" />
                            </div>
                            <!-- Progress Bar -->
                            <div id="darkUploadProgress" class="progress mt-3" style="display:none;">
                                <div class="progress-bar progress-bar-striped progress-bar-animated" role="progressbar" style="width: 0%"></div>
                            </div>
                        </div>
                        
                        <!-- File Preview with Actions -->
                        <div id="darkLogoPreviewArea" style="display:none;" class="mt-2">
                            <div class="card">
                                <div class="card-body p-3">
                                    <div class="d-flex align-items-center">
                                        <div class="mr-3">
                                            <img id="darkLogoPreview" src="" alt="Dark Logo" class="border rounded" style="height: 50px; width: auto; max-width: 120px; object-fit: contain;" />
                                        </div>
                                        <div class="flex-grow-1">
                                            <div id="darkLogoFileName" />
                                            <div id="darkLogoFileInfo" class="text-muted small">PNG Image</div>
                                        </div>
                                        <div class="d-flex flex-column">
                                            <button type="button" class="btn btn-sm btn-outline-danger" id="removeDarkLogo" title="Remove Dark Logo">
                                                <i class="fa fa-trash"></i>
                                            </button>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        
                        <!-- Messages -->
                        <div id="darkLogoMessage" class="mt-2"></div>
                    </div>
                </div>
            </alepo-core:div>
        </div>
        
        <!-- Color Scheme Section -->
        <div class="row px-4 taglib-search-iterator">
            <alepo-core:div dependson="colorScheme" class="col-md-6 pb-2">
                <div class="row">
                    <alepo-core:span class="colorScheme">
                        <label class="field-label"><alepo-core:message key="COLOR_SCHEME"/></label>
                    </alepo-core:span>
                </div>
                <div class="row">
                    <div class="col-12">
                        <div class="input-group">
                            <textarea name="colorScheme" id="colorScheme" rows="6" class="form-control" 
                                placeholder="'color-name': {&#10;    '50': '#hexcode',&#10;    '100': '#hexcode',&#10;    ...&#10;    '950': '#hexcode'&#10;}" 
                                style="resize: vertical; min-height: 150px; font-family: monospace;"><%=request.getAttribute("colorScheme") != null ? request.getAttribute("colorScheme") : ""%></textarea>
                            <div class="input-group-append">
                                <button type="button" class="btn btn-outline-secondary" id="txtUploadBtn" title="Upload .txt file">
                                    <i class="fa fa-file-text"></i>
                                </button>
                            </div>
                        </div>
                        <div class="mt-2">
                            <small class="text-muted">
                                <i class="fa fa-info-circle"></i> 
                                Format: <code>'color-name': { '50': '#ffffff', '100': '#f5f5f5', ... '950': '#000000' }</code><br>
                                All shades (50, 100, 200, 300, 400, 500, 600, 700, 800, 900, 950) are required.
                            </small>
                        </div>
                        <input type="file" id="txtFileInput" style="display:none;" accept=".txt,text/plain" />
                        <span id="txtFileMessage" class="form-text"></span>
                    </div>
                </div>
            </alepo-core:div>
        </div>
    </div>
</c:if>

<script type="text/javascript">
(function() {
    // Only run if editing existing record
    if ("${recordId}" === "0" || !"${recordId}") {
        return;
    }
    
    console.log('Initializing logo upload for company: ${recordId}');
    
    var logoUploadURL = "${logoUploadURL}";
    var logoRemoveURL = "${logoRemoveURL}";
    var logoCheckURL = "${logoCheckURL}";
    
    // Initialize when DOM is ready
    jQuery(document).ready(function() {
        
        // Light logo file input change handler
        $('#lightLogoFileInput').on('change', function(e) {
            if (this.files && this.files.length > 0) {
                handleLogoFile(this.files[0], 'light');
            }
        });
        
        // Dark logo file input change handler
        $('#darkLogoFileInput').on('change', function(e) {
            if (this.files && this.files.length > 0) {
                handleLogoFile(this.files[0], 'dark');
            }
        });
        
        // Text file upload button
        $('#txtUploadBtn').on('click', function(e) {
            e.preventDefault();
            $('#txtFileInput').click();
        });
        
        // Text file handler
        $('#txtFileInput').on('change', function(e) {
            if (this.files && this.files.length > 0) {
                handleTxtFile(this.files[0]);
            }
        });
        
        // Remove logo buttons
        $('#removeLightLogo').on('click', function(e) {
            e.preventDefault();
            removeLogoHandler('light');
        });
        
        $('#removeDarkLogo').on('click', function(e) {
            e.preventDefault();
            removeLogoHandler('dark');
        });
        
        // Add validation for colorScheme textarea
        var validateTimer;
        $('#colorScheme').on('input change blur', function() {
            var textarea = $(this);
            var content = textarea.val();
            
            // Clear previous timer
            clearTimeout(validateTimer);
            
            // Debounce validation for input event
            validateTimer = setTimeout(function() {
                var validation = validateColorScheme(content);
                
                if (content.trim() === '') {
                    // Empty is allowed, clear any error states
                    $('#txtFileMessage').empty().removeClass('text-danger text-success');
                    textarea.data('validation-status', 'valid');
                } else if (validation.valid) {
                    showTxtMessage('success', 'Valid color scheme format');
                    textarea.data('validation-status', 'valid');
                } else {
                    showTxtMessage('error', validation.message);
                    textarea.data('validation-status', 'invalid');
                }
            }, 500); // Wait 500ms after user stops typing
        });
        
        // Enable drag and drop for both containers
        setupDragAndDrop('lightLogoUploadContainer', 'light');
        setupDragAndDrop('darkLogoUploadContainer', 'dark');
        
        // Check for existing logos on page load
        checkExistingLogos();
        
        // Add form submission validation by intercepting form submit events
        // Hook into the save button click event
        $('#save-button, #update-button').on('click', function(e) {
            var content = $('#colorScheme').val();
            if (content && content.trim() !== '') {
                var validation = validateColorScheme(content);
                if (!validation.valid) {
                    e.preventDefault();
                    e.stopPropagation();
                    e.stopImmediatePropagation();
                    
                    $('#colorScheme').focus();
                    showTxtMessage('error', validation.message);
                    
                    // Scroll to the colorScheme field
                    $('html, body').animate({
                        scrollTop: $('#colorScheme').offset().top - 100
                    }, 500);
                    
                    return false;
                }
            }
            return true;
        });
        
        // Also hook into form submit event as a backup
        $('#alepo-tenant-fm').on('submit', function(e) {
            var content = $('#colorScheme').val();
            if (content && content.trim() !== '') {
                var validation = validateColorScheme(content);
                if (!validation.valid) {
                    e.preventDefault();
                    e.stopPropagation();
                    
                    $('#colorScheme').focus();
                    showTxtMessage('error', validation.message);
                    
                    // Scroll to the colorScheme field
                    $('html, body').animate({
                        scrollTop: $('#colorScheme').offset().top - 100
                    }, 500);
                    
                    return false;
                }
            }
        });
        
        // Override jQuery validation if present
        if ($.fn.valid) {
            var originalValid = $.fn.valid;
            $.fn.valid = function() {
                var isValid = originalValid.apply(this, arguments);
                
                // Check colorScheme validation
                if (isValid && $(this).attr('id') === 'alepo-tenant-fm') {
                    var content = $('#colorScheme').val();
                    if (content && content.trim() !== '') {
                        var validation = validateColorScheme(content);
                        if (!validation.valid) {
                            $('#colorScheme').focus();
                            showTxtMessage('error', validation.message);
                            
                            // Scroll to the colorScheme field
                            $('html, body').animate({
                                scrollTop: $('#colorScheme').offset().top - 100
                            }, 500);
                            
                            return false;
                        }
                    }
                }
                
                return isValid;
            };
        }
    });
    
    function setupDragAndDrop(containerId, theme) {
        var uploadContainer = document.getElementById(containerId);
        if (uploadContainer) {
            uploadContainer.addEventListener('dragover', function(e) {
                e.preventDefault();
                e.stopPropagation();
                this.style.backgroundColor = '#f8f9fa';
                this.style.borderColor = '#007bff';
            });
            
            uploadContainer.addEventListener('dragleave', function(e) {
                e.preventDefault();
                e.stopPropagation();
                this.style.backgroundColor = '';
                this.style.borderColor = '';
            });
            
            uploadContainer.addEventListener('drop', function(e) {
                e.preventDefault();
                e.stopPropagation();
                this.style.backgroundColor = '';
                this.style.borderColor = '';
                
                if (e.dataTransfer.files && e.dataTransfer.files.length > 0) {
                    handleLogoFile(e.dataTransfer.files[0], theme);
                }
            });
        }
    }
    
    function handleLogoFile(file, theme) {
        console.log('Processing ' + theme + ' theme file:', file.name, file.type, file.size);
        clearMessages(theme);
        
        // Validate file type
        if (!file.type.match('image/png') && !file.name.toLowerCase().endsWith('.png')) {
            showMessage('error', 'Only PNG files are allowed.', theme);
            return;
        }
        
        // Validate file size (2MB)
        if (file.size > 2 * 1024 * 1024) {
            showMessage('error', 'File size must be less than 2MB.', theme);
            return;
        }
        
        // Read and validate image
        var reader = new FileReader();
        reader.onload = function(e) {
            var img = new Image();
            img.onload = function() {
                // Validate dimensions
                if (this.width < 100 || this.height < 100) {
                    showMessage('error', 'Logo must be at least 100x100 pixels.', theme);
                    return;
                }
                
                if (this.width > 1024 || this.height > 1024) {
                    showMessage('error', 'Logo must not exceed 1024x1024 pixels.', theme);
                    return;
                }
                
                // Upload the file
                uploadLogo(e.target.result, file, theme);
            };
            
            img.onerror = function() {
                showMessage('error', 'Invalid image file.', theme);
            };
            
            img.src = e.target.result;
        };
        
        reader.readAsDataURL(file);
    }
    
    function uploadLogo(dataUrl, file, theme) {
        console.log('Uploading ' + theme + ' theme logo to server...');
        showProgress(theme);
        updateProgress(30, theme);
        
        var namespace = '<portlet:namespace/>';
        var formData = {};
        formData[namespace + 'CMD'] = 'uploadLogo';
        formData[namespace + 'ENTITY'] = 'com.liferay.portal.kernel.model.Company';
        formData[namespace + 'companyId'] = '${recordId}';
        formData[namespace + 'logoData'] = dataUrl;
        formData[namespace + 'logoFileName'] = 'logo-' + theme + '.png';
        formData[namespace + 'logoFileType'] = file.type;
        
        updateProgress(60, theme);
        
        $.ajax({
            url: logoUploadURL || '${actionURL}',
            type: 'POST',
            data: formData,
            dataType: 'json',
            success: function(response) {
                console.log(theme + ' theme upload response:', response);
                updateProgress(100, theme);
                
                setTimeout(function() {
                    hideProgress(theme);
                    
                    if (response && (response.status === 0 || response.statusCode === 0 || response.statusCode === "0")) {
                        showMessage('success', theme + ' theme logo uploaded successfully', theme);
                        
                        setTimeout(function() {
                            showPreview(dataUrl, file, theme);
                        }, 100);
                    } else {
                        showMessage('error', response.statusText || 'Upload failed', theme);
                    }
                }, 500);
            },
            error: function(xhr, status, error) {
                console.error(theme + ' theme upload failed:', error);
                hideProgress(theme);
                showMessage('error', 'Upload failed: ' + error, theme);
            }
        });
    }
    
    function showPreview(dataUrl, file, theme) {
        console.log('Showing ' + theme + ' theme preview');
        
        // Validate dataUrl before proceeding
        if (!dataUrl || dataUrl.trim() === '' || dataUrl === 'undefined' || dataUrl === 'null') {
            console.warn('Invalid dataUrl provided for ' + theme + ' theme preview:', dataUrl);
            showUploadInterface(theme);
            return;
        }
        
        // Hide upload container
        $('#' + theme + 'LogoUploadContainer').hide().css('display', 'none').addClass('d-none');
        
        // Show preview area
        $('#' + theme + 'LogoPreviewArea').show().css('display', 'block').removeClass('d-none');
        
        // Set the image source
        var previewImg = $('#' + theme + 'LogoPreview');
        if (previewImg.length) {
            previewImg.off('load error');
            
            previewImg.on('load', function() {
                console.log(theme + ' theme logo image loaded successfully');
                $('#' + theme + 'LogoPreviewArea').show().css('display', 'block');
                $('#' + theme + 'LogoUploadContainer').hide().css('display', 'none');
            }).on('error', function(e) {
                console.error('Failed to load ' + theme + ' theme logo image:', e);
                // Silently fall back to upload interface instead of showing error message
                showUploadInterface(theme);
            });
            
            previewImg.attr('src', dataUrl);
        }
        
        // Update file info
        if (file) {
            $('#' + theme + 'LogoFileName').text(file.name);
            var fileSize = (file.size / 1024).toFixed(1) + ' KB';
            $('#' + theme + 'LogoFileInfo').text('PNG Image ' + fileSize);
        } else {
            $('#' + theme + 'LogoFileName').text('logo-' + theme + '.png');
            $('#' + theme + 'LogoFileInfo').text('PNG Image');
        }
    }
    
    function resetLogoUpload(theme) {
        console.log('Resetting ' + theme + ' theme logo upload');
        
        $('#' + theme + 'LogoPreview').attr('src', '');
        $('#' + theme + 'LogoFileName').text('');
        $('#' + theme + 'LogoFileInfo').text('');
        
        showUploadInterface(theme);
        clearMessages(theme);
    }
    
    function removeLogoHandler(theme) {
        if (!confirm('Are you sure you want to remove the ' + theme + ' theme logo?')) {
            return;
        }
        
        console.log('Removing ' + theme + ' theme logo...');
        showMessage('info', 'Removing ' + theme + ' theme logo...', theme);
        
        var namespace = '<portlet:namespace/>';
        var formData = {};
        formData[namespace + 'CMD'] = 'removeLogo';
        formData[namespace + 'companyId'] = '${recordId}';
        formData[namespace + 'logoFileName'] = 'logo-' + theme + '.png';
        
        $.ajax({
            url: logoRemoveURL || '${actionURL}',
            type: 'POST',
            data: formData,
            dataType: 'json',
            success: function(response) {
                console.log(theme + ' theme remove response:', response);
                
                if (response && (response.status === 0 || response.statusCode === 0 || response.statusCode === "0")) {
                    // First hide the preview area to prevent image loading errors
                    showUploadInterface(theme);
                    
                    // Then clear the image data
                    setTimeout(function() {
                        $('#' + theme + 'LogoPreview').attr('src', '');
                        $('#' + theme + 'LogoFileName').text('');
                        $('#' + theme + 'LogoFileInfo').text('');
                    }, 100);
                    
                    showMessage('success', theme + ' theme logo removed successfully', theme);
                } else {
                    showMessage('error', response.statusText || 'Failed to remove logo', theme);
                }
            },
            error: function(xhr, status, error) {
                console.error(theme + ' theme remove error:', error);
                showMessage('error', 'Failed to remove logo: ' + error, theme);
            }
        });
    }
    
    function validateColorScheme(content) {
        // Remove leading/trailing whitespace
        content = content.trim();
        
        if (!content) {
            return { valid: true, message: '' }; // Empty is allowed
        }
        
        // Pattern to match color scheme format like 'mariner': { '50': '#hexcolor', ... }
        // This regex checks for the overall structure
        var colorSchemePattern = /^'[a-z-]+'\s*:\s*\{[\s\S]*\}$/;
        
        // Pattern to match individual color entries like '50': '#edfaff'
        var colorEntryPattern = /^\s*'(\d{2,3}|950)'\s*:\s*'#[0-9a-fA-F]{6}'\s*,?\s*$/;
        
        // Check if it matches the basic structure
        if (!colorSchemePattern.test(content)) {
            return { 
                valid: false, 
                message: 'Invalid format. Expected format: \'color-name\': { \'50\': \'#hexcolor\', ... }'
            };
        }
        
        // Extract the color name and the object content
        var nameMatch = content.match(/^'([a-z-]+)'\s*:\s*\{([\s\S]*)\}$/);
        if (!nameMatch) {
            return { 
                valid: false, 
                message: 'Invalid color scheme structure'
            };
        }
        
        var colorName = nameMatch[1];
        var colorObject = nameMatch[2].trim();
        
        // Split the object content into individual lines
        var lines = colorObject.split('\n').filter(function(line) { 
            return line.trim() !== ''; 
        });
        
        // Validate each line
        var validShades = ['50', '100', '200', '300', '400', '500', '600', '700', '800', '900', '950'];
        var foundShades = [];
        
        for (var i = 0; i < lines.length; i++) {
            var line = lines[i].trim();
            
            // Remove trailing comma if present
            if (line.endsWith(',')) {
                line = line.slice(0, -1);
            }
            
            // Check if line matches the pattern
            if (!colorEntryPattern.test(line + ',')) {
                return { 
                    valid: false, 
                    message: 'Invalid entry at line ' + (i + 1) + ': ' + line + '. Expected format: \'shade\': \'#hexcolor\''
                };
            }
            
            // Extract shade number
            var shadeMatch = line.match(/'(\d{2,3}|950)'/);
            if (shadeMatch) {
                var shade = shadeMatch[1];
                if (validShades.indexOf(shade) === -1) {
                    return { 
                        valid: false, 
                        message: 'Invalid shade value: ' + shade + '. Valid shades are: ' + validShades.join(', ')
                    };
                }
                foundShades.push(shade);
            }
        }
        
        // Check if all required shades are present
        var missingShades = validShades.filter(function(shade) {
            return foundShades.indexOf(shade) === -1;
        });
        
        if (missingShades.length > 0) {
            return { 
                valid: false, 
                message: 'Missing color shades: ' + missingShades.join(', ')
            };
        }
        
        return { valid: true, message: '' };
    }
    
    function handleTxtFile(file) {
        if (!file.type.match('text/plain') && !file.name.endsWith('.txt')) {
            showTxtMessage('error', 'Please select a valid .txt file.');
            return;
        }
        
        var reader = new FileReader();
        reader.onload = function(e) {
            var content = e.target.result;
            var validation = validateColorScheme(content);
            
            if (validation.valid) {
                $('#colorScheme').val(content).data('validation-status', 'valid');
                showTxtMessage('success', 'File content loaded and validated successfully');
            } else {
                showTxtMessage('error', validation.message);
                $('#colorScheme').data('validation-status', 'invalid');
            }
        };
        reader.readAsText(file);
    }
    
    function showProgress(theme) {
        $('#' + theme + 'UploadProgress').show();
    }
    
    function updateProgress(percent, theme) {
        $('#' + theme + 'UploadProgress .progress-bar').css('width', percent + '%');
    }
    
    function hideProgress(theme) {
        setTimeout(function() {
            $('#' + theme + 'UploadProgress').hide();
            $('#' + theme + 'UploadProgress .progress-bar').css('width', '0%');
        }, 300);
    }
    
    function showMessage(type, message, theme) {
        var alertClass = 'alert-info';
        var iconClass = 'fa-info-circle';
        
        if (type === 'error') {
            alertClass = 'alert-danger';
            iconClass = 'fa-exclamation-triangle';
        } else if (type === 'success') {
            alertClass = 'alert-success';
            iconClass = 'fa-check-circle';
        }
        
        $('#' + theme + 'LogoMessage').html(
            '<div class="alert ' + alertClass + ' py-1 px-2 mb-0" style="font-size: 0.875rem;">' +
            '<i class="fa ' + iconClass + ' mr-1"></i>' + message + 
            '</div>'
        );
        
        if (type !== 'info') {
            setTimeout(function() { clearMessages(theme); }, 5000);
        }
    }
    
    function clearMessages(theme) {
        $('#' + theme + 'LogoMessage').empty();
    }
    
    function showTxtMessage(type, message) {
        var textClass = type === 'error' ? 'text-danger' : 'text-success';
        var iconClass = type === 'error' ? 'fa-exclamation-triangle' : 'fa-check-circle';
        
        $('#txtFileMessage')
            .removeClass('text-danger text-success')
            .addClass(textClass)
            .html('<i class="fa ' + iconClass + ' mr-1"></i>' + message);
        
        setTimeout(function() {
            $('#txtFileMessage').empty().removeClass('text-danger text-success');
        }, 5000);
    }
    
    function checkExistingLogos() {
        checkExistingLogo('light');
        checkExistingLogo('dark');
    }
    
    function checkExistingLogo(theme) {
        if (!logoCheckURL) {
            showUploadInterface(theme);
            return;
        }
        
        console.log('Checking for existing ' + theme + ' theme logo...');
        
        var namespace = '<portlet:namespace/>';
        var formData = {};
        formData[namespace + 'CMD'] = 'checkLogo';
        formData[namespace + 'companyId'] = '${recordId}';
        formData[namespace + 'logoFileName'] = 'logo-' + theme + '.png';
        
        $.ajax({
            url: logoCheckURL,
            type: 'POST',
            data: formData,
            dataType: 'json',
            success: function(response) {
                console.log(theme + ' theme check logo response:', response);
                
                if (response && response.entity && response.entity.hasLogo && response.entity.logoUrl && 
                    response.entity.logoUrl.trim() !== '' && response.entity.logoUrl !== 'undefined' && response.entity.logoUrl !== 'null') {
                    console.log('Existing ' + theme + ' theme logo found, showing preview');
                    showPreview(response.entity.logoUrl, null, theme);
                } else {
                    console.log('No existing ' + theme + ' theme logo found, showing upload interface');
                    showUploadInterface(theme);
                }
            },
            error: function(xhr, status, error) {
                console.log('Could not check for existing ' + theme + ' theme logo, showing upload interface:', error);
                showUploadInterface(theme);
            }
        });
    }
    
    function showUploadInterface(theme) {
        console.log('Showing ' + theme + ' theme upload interface');
        
        $('#' + theme + 'LogoPreviewArea').hide().css('display', 'none').addClass('d-none');
        $('#' + theme + 'LogoUploadContainer').show().css('display', 'block').removeClass('d-none');
        $('#' + theme + 'LogoFileInput').val('');
    }
})();
</script>