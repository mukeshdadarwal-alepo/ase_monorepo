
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
            <!-- Logo Upload Section -->
            <alepo-core:div dependson="companyLogo" class="col-md-6 pb-2">
                <div class="row">
                    <alepo-core:span class="companyLogo">
                        <label class="field-label"><alepo-core:message key="COMPANY_LOGO"/></label>
                    </alepo-core:span>
                </div>
                <div class="row">
                    <div class="col-12">
                        <!-- Upload Container -->
                        <div id="logoUploadContainer" style="display: none;">
                            <div class="border border-2 border-dashed border-secondary rounded p-3 text-center">
                                <div class="mb-2">
                                    <i class="fa fa-cloud-upload fa-2x text-muted"></i>
                                </div>
                                <div class="mb-3">
                                    <h6 class="text-muted mb-1">Upload Company Logo</h6>
                                    <p class="text-muted small mb-2">PNG format only, max 2MB</p>
                                    <button type="button" class="btn btn-outline-primary btn-sm" id="logoSelectBtn" onclick="document.getElementById('logoFileInput').click(); return false;">
                                        <i class="fa fa-upload"></i> Choose File
                                    </button>
                                </div>

                                <input type="file" id="logoFileInput" style="display:none;" accept="image/png" />
                            </div>
                            <!-- Progress Bar -->
                            <div id="uploadProgress" class="progress mt-3" style="display:none;">
                                <div class="progress-bar progress-bar-striped progress-bar-animated" role="progressbar" style="width: 0%"></div>
                            </div>
                        </div>
                        
                        <!-- File Preview with Actions -->
                        <div id="logoPreviewArea" style="display:none;" class="mt-2">
                            <div class="card">
                                <div class="card-body p-3">
                                    <div class="d-flex align-items-center">
                                        <div class="mr-3">
                                            <img id="logoPreview" src="" alt="Logo" class="border rounded" style="height: 50px; width: auto; max-width: 120px; object-fit: contain;" />
                                        </div>
                                        <div class="flex-grow-1">
                                            <div id="logoFileName" class="text-dark font-weight-bold"/>
                                            <div id="logoFileInfo" class="text-muted small">PNG Image</div>
                                        </div>
                                        <div class="d-flex flex-column">
                                            <button type="button" class="btn btn-sm btn-outline-danger" id="removeLogo" title="Remove Logo">
                                                <i class="fa fa-trash"></i>
                                            </button>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        
                        <!-- Messages -->
                        <div id="logoMessage" class="mt-2"></div>
                    </div>
                </div>
            </alepo-core:div>
            
            <!-- Color Scheme Section -->
            <alepo-core:div dependson="colorScheme" class="col-md-6 pb-2">
                <div class="row">
                    <alepo-core:span class="colorScheme">
                        <label class="field-label"><alepo-core:message key="COLOR_SCHEME"/></label>
                    </alepo-core:span>
                </div>
                <div class="row">
                    <div class="col-12">
                        <div class="input-group">
                            <textarea name="colorScheme" id="colorScheme" rows="4" class="form-control" 
                                placeholder="Enter your color scheme values here...&#10;&#10;Examples:&#10;Primary: #007bff&#10;Secondary: #6c757d&#10;Success: #28a745&#10;Danger: #dc3545&#10;Warning: #ffc107&#10;Info: #17a2b8" 
                                style="resize: vertical; min-height: 100px;"><%=request.getAttribute("colorScheme") != null ? request.getAttribute("colorScheme") : ""%></textarea>
                            <div class="input-group-append">
                                <button type="button" class="btn btn-outline-secondary" id="txtUploadBtn" title="Upload .txt file">
                                    <i class="fa fa-file-text"></i>
                                </button>
                            </div>
                        </div>
                        <div class="mt-2">
                            <small class="text-muted">
                                <i class="fa fa-info-circle"></i> 
                                You can upload a .txt file or type your color scheme directly. Use hex codes (e.g., #007bff) for best compatibility.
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
        
        // File input change handler
        $('#logoFileInput').on('change', function(e) {
            if (this.files && this.files.length > 0) {
                var file = this.files[0];
                console.log('File selected:', file.name);
                console.log('File size:', file.size);
                console.log('File type:', file.type);
                
                // File selected, process it
                
                // Process the file
                handleLogoFile(file);
            } else {
                console.log('No file selected');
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
        

        
        // Remove logo button
        $('#removeLogo').on('click', function(e) {
            e.preventDefault();
            removeLogoHandler();
        });
        
        // Enable drag and drop
        var uploadContainer = document.getElementById('logoUploadContainer');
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
                    var file = e.dataTransfer.files[0];
                    console.log('File dropped:', file.name);
                    
                    // Process dropped file
                    
                    // Process the file
                    handleLogoFile(file);
                }
            });
        }
    });
    
    function handleLogoFile(file) {
        console.log('Processing file:', file.name, file.type, file.size);
        clearMessages();
        
        // Validate file type
        if (!file.type.match('image/png') && !file.name.toLowerCase().endsWith('.png')) {
            showMessage('error', 'Only PNG files are allowed.');
            return;
        }
        
        // Validate file size (2MB)
        if (file.size > 2 * 1024 * 1024) {
            showMessage('error', 'File size must be less than 2MB.');
            return;
        }
        
        // Read and validate image
        var reader = new FileReader();
        reader.onload = function(e) {
            console.log('File read successfully, dataUrl length:', e.target.result.length);
            var img = new Image();
            img.onload = function() {
                console.log('Image loaded successfully, dimensions:', this.width + 'x' + this.height);
                
                // Validate dimensions
                if (this.width < 100 || this.height < 100) {
                    showMessage('error', 'Logo must be at least 100x100 pixels.');
                    return;
                }
                
                if (this.width > 1024 || this.height > 1024) {
                    showMessage('error', 'Logo must not exceed 1024x1024 pixels.');
                    return;
                }
                
                console.log('Image validation passed, proceeding to upload');
                // Upload the file
                uploadLogo(e.target.result, file);
            };
            
            img.onerror = function() {
                showMessage('error', 'Invalid image file.');
            };
            
            img.src = e.target.result;
        };
        
        reader.readAsDataURL(file);
    }
    
    function uploadLogo(dataUrl, file) {
        console.log('Uploading to server...');
        console.log('DataUrl length:', dataUrl ? dataUrl.length : 0);
        console.log('File:', file ? file.name : 'null');
        showProgress();
        updateProgress(30);
        
        var namespace = '<portlet:namespace/>';
        var formData = {};
        formData[namespace + 'CMD'] = 'uploadLogo';
        formData[namespace + 'ENTITY'] = 'com.liferay.portal.kernel.model.Company';
        formData[namespace + 'companyId'] = '${recordId}';
        formData[namespace + 'logoData'] = dataUrl;
        formData[namespace + 'logoFileName'] = 'logo-light.png';
        formData[namespace + 'logoFileType'] = file.type;
        
        updateProgress(60);
        
        $.ajax({
            url: logoUploadURL || '${actionURL}',
            type: 'POST',
            data: formData,
            dataType: 'json',
            success: function(response) {
                console.log('Upload response:', response);
                console.log('Original dataUrl length sent to server:', dataUrl.length);
                console.log('Original dataUrl starts with:', dataUrl.substring(0, 50));
                updateProgress(100);
                
                setTimeout(function() {
                    hideProgress();
                    
                    if (response && (response.status === 0 || response.statusCode === 0 || response.statusCode === "0")) {
                        console.log('Upload successful, showing preview');
                        console.log('DataUrl length:', dataUrl ? dataUrl.length : 0);
                        console.log('File:', file ? file.name : 'null');
                        
                        // Show success message first
                        showMessage('success', 'Logo uploaded successfully');
                        
                        // Delay the preview to ensure proper timing
                        setTimeout(function() {
                            // Use the original dataUrl that was successfully uploaded
                            // instead of relying on server response which might be corrupted
                            console.log('Using original dataUrl for preview (length:', dataUrl.length, ')');
                            showPreview(dataUrl, file);
                            
                            // Force a check after a delay to ensure visibility
                            setTimeout(function() {
                                console.log('Checking preview visibility after upload...');
                                console.log('Preview area visible:', $('#logoPreviewArea').is(':visible'));
                                console.log('Upload container visible:', $('#logoUploadContainer').is(':visible'));
                                console.log('Preview image src:', $('#logoPreview').attr('src'));
                                
                                // If preview is still not visible, force it
                                if ($('#logoPreviewArea').is(':hidden')) {
                                    console.warn('Preview still hidden, forcing display');
                                    $('#logoPreviewArea').show().css('display', 'block');
                                    $('#logoUploadContainer').hide().css('display', 'none');
                                }
                            }, 500);
                        }, 100);
                    } else {
                        showMessage('error', response.statusText || 'Upload failed');
                    }
                }, 500);
            },
            error: function(xhr, status, error) {
                console.error('Upload failed:', error);
                hideProgress();
                showMessage('error', 'Upload failed: ' + error);
            }
        });
    }
    
    function showPreview(dataUrl, file) {
        console.log('Showing preview, dataUrl length:', dataUrl ? dataUrl.length : 0);
        console.log('File:', file ? file.name : 'null');
        
        // Ensure upload container is completely hidden
        $('#logoUploadContainer').hide().css('display', 'none').addClass('d-none');
        console.log('Upload container hidden');
        
        // Ensure preview area is visible
        $('#logoPreviewArea').show().css('display', 'block').removeClass('d-none');
        console.log('Preview area shown');
        
        // Set the image source with error handling
        var previewImg = $('#logoPreview');
        if (previewImg.length && dataUrl) {
            console.log('Setting preview image with dataUrl length:', dataUrl.length);
            console.log('DataUrl starts with:', dataUrl.substring(0, 30));
            
            // Validate data URL format
            if (dataUrl.startsWith('data:image/')) {
                console.log('Valid data URL format detected');
            } else if (dataUrl.startsWith('data:')) {
                console.warn('Data URL format may be invalid:', dataUrl.substring(0, 50));
            } else {
                console.log('Regular URL format detected');
            }
            
            // Remove any existing event handlers
            previewImg.off('load error');
            
            // Add load and error handlers
            previewImg.on('load', function() {
                console.log('Logo image loaded successfully');
                // Ensure preview area is still visible after image loads
                $('#logoPreviewArea').show().css('display', 'block');
                $('#logoUploadContainer').hide().css('display', 'none');
            }).on('error', function(e) {
                console.error('Failed to load logo image. Error details:', e);
                console.error('Attempted to load:', dataUrl.substring(0, 100));
                showMessage('error', 'Failed to load logo preview - invalid image data');
                // Fallback to upload interface
                showUploadInterface();
            });
            
            // Set the src with a small delay to ensure DOM is ready
            setTimeout(function() {
                // Test if the data URL is valid by creating a test image
                var testImg = new Image();
                testImg.onload = function() {
                    console.log('Test image loaded successfully, setting preview image');
                    previewImg.attr('src', dataUrl);
                };
                testImg.onerror = function() {
                    console.error('Test image failed to load, data URL may be corrupted');
                    console.error('Data URL length:', dataUrl.length);
                    console.error('Data URL ends with:', dataUrl.substring(dataUrl.length - 20));
                    showMessage('error', 'Invalid image data - corrupted or incomplete');
                    showUploadInterface();
                };
                testImg.src = dataUrl;
                console.log('Testing data URL integrity...');
            }, 50);
            
            // Log the URL type for debugging
            if (dataUrl.startsWith('data:')) {
                console.log('Preview image src set to data URL:', dataUrl.substring(0, 50) + '...');
            } else {
                console.log('Preview image src set to URL:', dataUrl);
            }
        } else {
            console.warn('Preview image or dataUrl not available');
            console.warn('previewImg.length:', previewImg.length);
            console.warn('dataUrl:', dataUrl);
            showMessage('error', 'No image data available');
            showUploadInterface();
            return;
        }
        
        // Update file info
        if (file) {
            $('#logoFileName').text(file.name);
            var fileSize = (file.size / 1024).toFixed(1) + ' KB';
            $('#logoFileInfo').text('PNG Image • ' + fileSize);
            console.log('File info updated:', file.name, fileSize);
        } else {
            // For existing logos
            $('#logoFileName').text('logo-light.png');
            $('#logoFileInfo').text('PNG Image');
            console.log('Using default file info');
        }
        
        // Force a re-render and ensure proper visibility
        setTimeout(function() {
            $('#logoPreviewArea').hide().show();
            $('#logoUploadContainer').hide();
            console.log('Forced re-render complete');
            
            // Double-check visibility after re-render
            if ($('#logoPreviewArea').is(':hidden')) {
                console.warn('Preview still hidden after re-render, forcing display');
                $('#logoPreviewArea').show().css('display', 'block');
            }
            if ($('#logoUploadContainer').is(':visible')) {
                console.warn('Upload container still visible after re-render, forcing hide');
                $('#logoUploadContainer').hide().css('display', 'none');
            }
        }, 100);
        
        console.log('Preview display complete');
        console.log('Final state - Preview visible:', $('#logoPreviewArea').is(':visible'));
        console.log('Final state - Upload hidden:', $('#logoUploadContainer').is(':hidden'));
    }
    
    function resetLogoUpload() {
        console.log('Resetting logo upload to initial state');
        
        // Clear any preview image src to free memory
        $('#logoPreview').attr('src', '');
        $('#logoFileName').text('');
        $('#logoFileInfo').text('');
        
        // Show upload interface with "Choose File" button
        showUploadInterface();
        
        // Clear messages
        clearMessages();
        
        console.log('Reset complete - Choose File should be visible');
    }
    
    function removeLogoHandler() {
        if (!confirm('Are you sure you want to remove the logo?')) {
            return;
        }
        
        console.log('Removing logo...');
        showMessage('info', 'Removing logo...');
        
        // Set a flag to prevent checkExistingLogo from running after removal
        window.logoJustRemoved = true;
        
        var namespace = '<portlet:namespace/>';
        var formData = {};
        formData[namespace + 'CMD'] = 'removeLogo';
        formData[namespace + 'companyId'] = '${recordId}';
        
        console.log('Sending remove request to:', logoRemoveURL || '${actionURL}');
        
        $.ajax({
            url: logoRemoveURL || '${actionURL}',
            type: 'POST',
            data: formData,
            dataType: 'json',
            success: function(response) {
                console.log('Remove response:', response);
                
                if (response && (response.status === 0 || response.statusCode === 0 || response.statusCode === "0")) {
                    console.log('Logo removed successfully, showing choose file interface');
                    
                    // Clear preview image to free memory
                    $('#logoPreview').attr('src', '');
                    $('#logoFileName').text('');
                    $('#logoFileInfo').text('');
                    
                    // Show upload interface with Choose File button
                    showUploadInterface();
                    
                    showMessage('success', 'Logo removed successfully');
                    
                    // Clear the removal flag
                    window.logoJustRemoved = false;
                    
                    // Double-check visibility after a delay
                    setTimeout(function() {
                        if ($('#logoUploadContainer').is(':hidden')) {
                            console.warn('Upload container still hidden after remove, forcing display');
                            $('#logoUploadContainer').show().css('display', 'block');
                        }
                    }, 500);
                } else {
                    console.error('Remove failed:', response);
                    showMessage('error', response.statusText || 'Failed to remove logo');
                }
            },
            error: function(xhr, status, error) {
                console.error('Remove error:', status, error);
                console.error('Response:', xhr.responseText);
                showMessage('error', 'Failed to remove logo: ' + error);
            }
        });
    }
    
    function handleTxtFile(file) {
        if (!file.type.match('text/plain') && !file.name.endsWith('.txt')) {
            showTxtMessage('error', 'Please select a valid .txt file.');
            return;
        }
        
        var reader = new FileReader();
        reader.onload = function(e) {
            $('#colorScheme').val(e.target.result);
            showTxtMessage('success', 'File content loaded');
        };
        reader.readAsText(file);
    }
    
    function showProgress() {
        $('#uploadProgress').show();
    }
    
    function updateProgress(percent) {
        $('#uploadProgress .progress-bar').css('width', percent + '%');
    }
    
    function hideProgress() {
        setTimeout(function() {
            $('#uploadProgress').hide();
            $('#uploadProgress .progress-bar').css('width', '0%');
        }, 300);
    }
    
    function showMessage(type, message) {
        var alertClass = 'alert-info';
        var iconClass = 'fa-info-circle';
        
        if (type === 'error') {
            alertClass = 'alert-danger';
            iconClass = 'fa-exclamation-triangle';
        } else if (type === 'success') {
            alertClass = 'alert-success';
            iconClass = 'fa-check-circle';
        }
        
        $('#logoMessage').html(
            '<div class="alert ' + alertClass + ' py-1 px-2 mb-0" style="font-size: 0.875rem;">' +
            '<i class="fa ' + iconClass + ' mr-1"></i>' + message + 
            '</div>'
        );
        
        if (type !== 'info') {
            setTimeout(clearMessages, 5000);
        }
    }
    
    function clearMessages() {
        $('#logoMessage').empty();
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
    
    // Check for existing logo
    function checkExistingLogo() {
        // Skip check if logo was just removed
        if (window.logoJustRemoved) {
            console.log('Logo was just removed, skipping existing logo check');
            window.logoJustRemoved = false;
            showUploadInterface();
            return;
        }
        
        if (!logoCheckURL) {
            console.log('No check URL available, showing upload interface');
            showUploadInterface();
            return;
        }
        
        console.log('Checking for existing logo...');
        
        var namespace = '<portlet:namespace/>';
        var formData = {};
        formData[namespace + 'CMD'] = 'checkLogo';
        formData[namespace + 'companyId'] = '${recordId}';
        
        $.ajax({
            url: logoCheckURL,
            type: 'POST',
            data: formData,
            dataType: 'json',
            success: function(response) {
                console.log('Check logo response:', response);
                
                if (response && response.entity && response.entity.hasLogo && response.entity.logoUrl) {
                    console.log('Existing logo found, showing preview');
                    
                    // For existing logos, we need to create a proper data URL or use the URL directly
                    var logoUrl = response.entity.logoUrl;
                    console.log('Logo URL from server:', logoUrl);
                    
                    // If it's already a data URL, use it directly
                    if (logoUrl.startsWith('data:')) {
                        console.log('Using data URL for existing logo');
                        showPreview(logoUrl, null);
                    } else {
                        // For regular URLs, we need to convert to data URL or handle differently
                        console.log('Using regular URL for existing logo');
                        // For now, let's show the preview with the URL and handle it in showPreview
                        showPreview(logoUrl, null);
                    }
                } else {
                    console.log('No existing logo found, showing upload interface');
                    showUploadInterface();
                }
            },
            error: function(xhr, status, error) {
                console.log('Could not check for existing logo, showing upload interface:', error);
                showUploadInterface();
            }
        });
    }
    
    function showUploadInterface() {
        console.log('Showing upload interface with Choose File button');
        
        // Hide preview area completely
        $('#logoPreviewArea').hide().css('display', 'none').addClass('d-none');
        
        // Show upload container with Choose File button
        $('#logoUploadContainer').show().css('display', 'block').removeClass('d-none');
        
        // Reset file input
        $('#logoFileInput').val('');
        
        // Force visibility
        setTimeout(function() {
            if ($('#logoUploadContainer').is(':hidden')) {
                console.warn('Upload container still hidden, forcing display');
                $('#logoUploadContainer').show().css('display', 'block');
            }
            if ($('#logoPreviewArea').is(':visible')) {
                console.warn('Preview still visible, forcing hide');
                $('#logoPreviewArea').hide().css('display', 'none');
            }
        }, 100);
        
        console.log('Upload interface state - Container visible:', $('#logoUploadContainer').is(':visible'));
        console.log('Upload interface state - Preview hidden:', $('#logoPreviewArea').is(':hidden'));
    }
    
    // Check for existing logo on load (only if not just removed)
    if (!window.logoJustRemoved) {
        checkExistingLogo();
    }
})();
</script>