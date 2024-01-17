





<%
	PortletURL contactDetailsActionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	contactDetailsActionURL.setParameter("mvcPath", "/360customerview/view.jsp");
	contactDetailsActionURL.setParameter("CMD", "updateContactDetails");
	contactDetailsActionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
	
	PortletURL openPup = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	openPup.setParameter("mvcPath", "/360customerview/accountsummary/deleteUsers.jsp");
	openPup.setParameter("CMD", "OpenUpdatePopup"); 
	openPup.setParameter("formId", "contactdetails-fm");
	openPup.setParameter("operationComment", "operationComment2");
	
	openPup.setWindowState(LiferayWindowState.POP_UP);
%>
<script type="text/javascript">
      jQuery(
            function () {
            	makeAjaxSubmit('contactdetails-fm', false, true);	
            }
      );
</script>

<fieldset>
	<legend><alepo-core:message key="CONTACT_DETAILS"/></legend>
	
         <div class="card">
    <form id="contactdetails-fm" name="<portlet:namespace/>fm" action="<%= contactDetailsActionURL %>" method="POST" >
        <input type="hidden" name="<portlet:namespace/>subscriberIndex" value="<%=subscriberOj.getSubscriberIndex()%>" />
        <div class="alepo-card-body">
            <div class="taglib-search-iterator row px-4">
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <div class="row">
                            <alepo-core:div class="col-md-6 pb-2">
                                <alepo-core:div class="row"><label for="email"><alepo-core:message key="EMAIL" /></label></alepo-core:div>
                                <alepo-core:div class="row">
                                    <alepo-core:input type="text" class="email" maxchars="128" id="email" name="email" value="${subscriberDetailOj.email}"> 
                                    </alepo-core:input>
                                </alepo-core:div>   
                            </alepo-core:div>
                            <alepo-core:div class="col-md-6 pb-2">
                                <alepo-core:div class="row"><label for="mobile"><alepo-core:message key="CUSTOMER_DETAILS_MOBILE" /></label></alepo-core:div>
                                <alepo-core:div class="row">
                                    <alepo-core:input type="text" class="mobile" maxchars="14" id="mobile" name="mobile" value="${subscriberDetailOj.mobile}"> 
                                    </alepo-core:input>   
                                </alepo-core:div>
                            </alepo-core:div>
                            <alepo-core:div class="col-md-6 pb-2">
                                <alepo-core:div class="row"><label for="phoneHome"><alepo-core:message key="HOME_PSTN" /></label></alepo-core:div>
                                <alepo-core:div class="row">
                                    <alepo-core:input type="text" class="mobile" maxchars="14" id="phoneHome" name="phoneHome" value="${subscriberDetailOj.phoneHome}"> 
                                    </alepo-core:input>
                                </alepo-core:div>
                            </alepo-core:div>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <div class="row">
                            <alepo-core:div class="col-md-6 pb-2">
                                <alepo-core:div class="row"><label for="phoneWork"><alepo-core:message key="OFFICE_PSTN" /></label></alepo-core:div>
                                <alepo-core:div class="row">
                                    <alepo-core:input type="text" class="mobile" maxchars="14" id="phoneWork" name="phoneWork" value="${subscriberDetailOj.phoneWork}"> 
                                    </alepo-core:input>   
                                </alepo-core:div>
                            </alepo-core:div>
                            <alepo-core:div class="col-md-6 pb-2">
                                <alepo-core:div class="row"><label for="faxHome"><alepo-core:message  key="HOME_FAX" /></label></alepo-core:div>
                                <alepo-core:div class="row">
                                    <alepo-core:input type="text" class="mobile" maxchars="14" id="faxHome" name="faxHome" value="${subscriberDetailOj.faxHome}">    
                                    </alepo-core:input>                                
                                </alepo-core:div>
                            </alepo-core:div>  
                            <alepo-core:div class="col-md-6 pb-2">
                                <alepo-core:div class="row"><label for="phoneFax"><alepo-core:message key="OFFICE_FAX" /></label></alepo-core:div>
                                <alepo-core:div class="row">
                                    <alepo-core:input type="text" class="mobile" maxchars="14" id="phoneFax" name="phoneFax" value="${subscriberDetailOj.phoneFax}"> 
                                    </alepo-core:input>                                  
                                </alepo-core:div>
                            </alepo-core:div>
                        </div>
                    </alepo-core:div>
                </alepo-core:div>
            </div>
        </div>
        <div class="actions alepo-card-footer p-3 mx-2">
            <br/>
            <hr/>
            <br/>  
            <%if(currentState != SubscriberState.FINALIZED){%>    
                <input class="update-button" type="Button" onClick="validateAndPopup('contactdetails-fm','Update Contact Details', '<%=openPup.toString() %>');"  value="<alepo-core:message key='UPDATE'/>">    
             <%}%>      
            <input type="hidden" name="<portlet:namespace/>operationComment" id="operationComment2" />
        </div>
    </form>
</div>

</fieldset>