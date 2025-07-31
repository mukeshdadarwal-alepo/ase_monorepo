

<%@ include file="../../init.jsp" %>

<%

actionURL.setParameter("CMD", "changePersonnelDetails");
actionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
String formId=request.getParameter("formId");
String functionId=request.getParameter("functionId");
String operationComment=request.getParameter("operationComment");
%>

<script>
	
		$(document).ready(function() {
			$("#u1").click(function(){
				if($('#updateusers-fm').valid()){
					// Store the comment value in parent window
					parent.window.jQuery("#<%=operationComment%>").val($("#operationComment").val());

					// Store reference to this popup in parent window
					parent.window.updateUsersPopup = window;

					// Make onErrorExecute and success callbacks available in this window context for AJAX callbacks
					if (parent.window.onErrorExecute && !window.onErrorExecute) {
						window.onErrorExecute = parent.window.onErrorExecute;
					}

					// Also copy onSuccessExecute if it exists
					if (parent.window.onSuccessExecute && !window.onSuccessExecute) {
						window.onSuccessExecute = parent.window.onSuccessExecute;
					}

					// Copy ALL success callbacks from parent window to this popup window
					var successCallbacks = [
						'onAddressUpdateSuccess',
						'onPersonnelUpdateSuccess',
						'onContactDetailsUpdateSuccess',
						'onCustomUsersUpdateSuccess',
						'onCustomFieldsUpdateSuccess'
					];

					successCallbacks.forEach(function(callbackName) {
						if (parent.window[callbackName] && !window[callbackName]) {
							window[callbackName] = parent.window[callbackName];
						}
					});

					// Submit the parent form but don't close this popup yet
					// The popup will be closed by parent window after successful submission
					parent.window.jQuery('#<%=formId%>').submit();

					// Disable the update button to prevent multiple submissions
					$("#u1").prop('disabled', true);
				}
			});

			// Function to be called from parent window to close this popup
			window.closeUpdateUsersPopup = function() {
				$('[name=popup-close]').click();
			};

			// Function to re-enable the update button if there's an error
			window.enableUpdateButton = function() {
				$("#u1").prop('disabled', false);
			};

			// Monitor parent window for success alerts
			var checkInterval = setInterval(function() {
				try {
					// Check if there's a success alert in the parent window
					var successAlert = parent.window.jQuery('.alert-success:visible');
					if (successAlert.length > 0) {
						console.log('Success alert detected in parent, closing popup');
						clearInterval(checkInterval);
						// Wait a bit for user to see the message
						setTimeout(function() {
							$('[name=popup-close]').click();
						}, 1000);
					}
				} catch (e) {
					console.error('Error checking for success:', e);
				}
			}, 500); // Check every 500ms

			// Stop checking after 30 seconds to prevent memory leak
			setTimeout(function() {
				clearInterval(checkInterval);
			}, 30000);
	    });
		
	
</script>
<alepo-core:div class="container">
<form id="updateusers-fm" action="<%= actionURL %>"  method="POST">
	<br/>
	<alepo-core:div class="row px-4 taglib-search-iterator">
		<alepo-core:div class="col-md-6 pb-2">
			<alepo-core:div class="row">
				<label>
					<liferay-ui:message key="Comments" />
					<font color="red">*</font>
				</label>
			</alepo-core:div>
			
			<alepo-core:div class="row">	
				<textarea id="operationComment" name="<portlet:namespace/>operationComment" maxlength="750"
										cols="100" rows="5" class="required"></textarea></td>
			</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>

	<alepo-core:div class="actions alepo-card-footer mx-2">
		<button id="u1" type="button" class="save-button">
			<i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="UPDATE"/>
		</button>
		
		<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" name="popup-close">
			<i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
		</button>		
	</alepo-core:div>
</form>	
</alepo-core:div>