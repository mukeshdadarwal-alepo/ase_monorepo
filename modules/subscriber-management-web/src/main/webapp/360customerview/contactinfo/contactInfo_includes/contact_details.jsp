




<%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState" %>
<%
	PortletURL contactDetailsActionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	contactDetailsActionURL.setParameter("CMD", "updateContactDetails");
	contactDetailsActionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
	
	PortletURL openPup = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	openPup.setParameter("mvcPath", "/360customerview/contactinfo/updateUsers.jsp");
	openPup.setParameter("CMD", "OpenUpdatePopup"); 
	openPup.setParameter("formId", "contactdetails-fm");
	openPup.setParameter("operationComment", "operationComment3");
    SubscriberState currentState = subscriberOj.getState();
    openPup.setParameter("functionId", "contactdetails");
	
	openPup.setWindowState(LiferayWindowState.POP_UP);
%>
<script type="text/javascript">
      jQuery(
            function () {
            	// Define success callback for contact details update
            	window.onContactDetailsUpdateSuccess = function(data) {
            		// Close the updateUsers popup if it's open
            		if (window.updateUsersPopup && window.updateUsersPopup.closeUpdateUsersPopup) {
            			window.updateUsersPopup.closeUpdateUsersPopup();
            			window.updateUsersPopup = null;
            		}
            	};

            	makeAjaxSubmit('contactdetails-fm', false, true, onContactDetailsUpdateSuccess);
            }
      );
</script>

    <form id="contactdetails-fm" name="<portlet:namespace/>fm" action="<%= contactDetailsActionURL %>" method="POST" >
        <input type="hidden" name="<portlet:namespace/>subscriberIndex" value="<%=subscriberOj.getSubscriberIndex()%>" />
            <div class="taglib-search-iterator row px-4">
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row"><label for="email"><alepo-core:message key="EMAIL" /></label></alepo-core:div>
                    <alepo-core:div class="row">
                        <alepo-core:input type="text" class="email" maxchars="128" id="email" name="email" value="${subscriberDetailOj.email}">
                        </alepo-core:input>
                    </alepo-core:div>
					<alepo-core:div class="row"><label for="recoveryemail"><alepo-core:message key="RECOVERY_EMAIL" /></label></alepo-core:div>
                    <alepo-core:div class="row">
                        <alepo-core:input type="text" class="email" maxchars="128" id="recoveryemail" name="recoveryemail" value="${subscriberDetailOj.recoveryemail}">
                        </alepo-core:input>
                    </alepo-core:div>
                    <alepo-core:div class="row"><label for="mobile"><alepo-core:message key="CUSTOMER_DETAILS_MOBILE" /></label></alepo-core:div>
                    <alepo-core:div class="row">
                        <alepo-core:input type="text" class="phoneTenant phone-format" maxchars="14" id="mobile" name="mobile" value="${subscriberDetailOj.mobile}">
                        </alepo-core:input>
                    </alepo-core:div>
                    <alepo-core:div class="row"><label for="phoneHome"><alepo-core:message key="HOME_PSTN" /></label></alepo-core:div>
                    <alepo-core:div class="row">
                        <alepo-core:input type="text" class="phoneTenant phone-format" maxchars="14" id="phoneHome" name="phoneHome" value="${subscriberDetailOj.phoneHome}">
                        </alepo-core:input>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row"><label for="phoneWork"><alepo-core:message key="OFFICE_PSTN" /></label></alepo-core:div>
                    <alepo-core:div class="row">
                        <alepo-core:input type="text" class="phoneTenant phone-format" maxchars="14" id="phoneWork" name="phoneWork" value="${subscriberDetailOj.phoneWork}">
                        </alepo-core:input>
                    </alepo-core:div>
                    <alepo-core:div class="row"><label for="faxHome"><alepo-core:message  key="HOME_FAX" /></label></alepo-core:div>
                    <alepo-core:div class="row">
                        <alepo-core:input type="text" class="phoneTenant phone-format" maxchars="14" id="faxHome" name="faxHome" value="${subscriberDetailOj.faxHome}">
                        </alepo-core:input>
                    </alepo-core:div>
                    <alepo-core:div class="row"><label for="phoneFax"><alepo-core:message key="OFFICE_FAX" /></label></alepo-core:div>
                    <alepo-core:div class="row">
                        <alepo-core:input type="text" class="phoneTenant phone-format" maxchars="14" id="phoneFax" name="phoneFax" value="${subscriberDetailOj.phoneFax}">
                        </alepo-core:input>                                  
                    </alepo-core:div>
                </alepo-core:div>
            </div>
        <div class="actions alepo-card-footer mx-2">
            <br/>
            <br/>  
            <%if(currentState != SubscriberState.FINALIZED){%>    
                <button class="update-button" style="float: right;" type="button" onClick="validateAndPopup('contactdetails-fm','Update Contact Details', '<%=openPup.toString() %>',450,400);">
                    <i class="fa-solid fa-floppy-disk btn-icon"></i> 
                    <alepo-core:message key='UPDATE'/>
                </button>
             <%}%>      
            <input type="hidden" name="<portlet:namespace/>operationComment" id="operationComment3" />
        </div>
    </form>