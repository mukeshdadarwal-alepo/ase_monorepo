
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="javax.portlet.PortletURL"/>

<jsp:directive.page import="com.alepo.product.ase.model.SubscriberDetail"/>
<%
	PortletURL contactDetailsActionURL = renderResponse.createActionURL();
	contactDetailsActionURL.setParameter("struts_action", "/ase/customerview_action");
	contactDetailsActionURL.setParameter("CMD", "updateContactDetails");
	contactDetailsActionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
	
	PortletURL openPup = renderResponse.createRenderURL();
	openPup.setParameter("struts_action", "/ase/customerdetailsdelete_action");
	openPup.setParameter("CMD", "OpenUpdatePopup"); 
	openPup.setParameter("formId", "contactdetails-fm");
	openPup.setParameter("operationComment", "operationComment2");
	
	openPup.setWindowState(LiferayWindowState.EXCLUSIVE);
%>
<script type="text/javascript">
      jQuery(
            function () {
            	makeAjaxSubmit('contactdetails-fm', false, true);	
            }
      );
</script>
<style type="text/css">
#contactdetails-fm input[type=text]{
	width: 200px;
}
#contactdetails-fm select{
	width: 200px;
}
</style>
<fieldset>
	<legend><alepo-core:message key="CONTACT_DETAILS"/></legend>
	<form id="contactdetails-fm" name="<portlet:namespace/>fm" action="<%= contactDetailsActionURL %>" method="POST" >
		<input type="hidden" name="<portlet:namespace/>subscriberIndex" value="<%=subscriberOj.getSubscriberIndex()%>" />
		<table class="taglib-search-iterator" width="100%">
			<alepo-core:tr width="100%">
				<alepo-core:td width="50%">
					<table>
						<alepo-core:tr>
							<alepo-core:td width="50%"><label for="email"><alepo-core:message key="EMAIL" /></label></alepo-core:td>
							<alepo-core:td width="50%">
								<alepo-core:input type="text" class="email" maxchars="128" id="email" name="email" value="${subscriberDetailOj.email}"> 
								</alepo-core:input>
							</alepo-core:td>	
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td><label for="mobile"><alepo-core:message key="CUSTOMER_DETAILS_MOBILE" /></label></alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" class="mobile" maxchars="14" id="mobile" name="mobile" value="${subscriberDetailOj.mobile}"> 
								</alepo-core:input>	
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td><label for="phoneHome"><alepo-core:message key="HOME_PSTN" /></label></alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" class="mobile" maxchars="14" id="phoneHome" name="phoneHome" value="${subscriberDetailOj.phoneHome}"> 
								</alepo-core:input>
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
				<alepo-core:td width="50%">
					<table>
						<alepo-core:tr>
							<alepo-core:td><label for="phoneWork"><alepo-core:message key="OFFICE_PSTN" /></label></alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" class="mobile" maxchars="14" id="phoneWork" name="phoneWork" value="${subscriberDetailOj.phoneWork}"> 
								</alepo-core:input>	
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td><label for="faxHome"><alepo-core:message  key="HOME_FAX" /></label></alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" class="mobile" maxchars="14" id="faxHome" name="faxHome" value="${subscriberDetailOj.faxHome}">	
								</alepo-core:input>								
							</alepo-core:td>
						</alepo-core:tr>	
						<alepo-core:tr>
							<alepo-core:td><label for="phoneFax"><alepo-core:message key="OFFICE_FAX" /></label></alepo-core:td>
							<alepo-core:td>
								<alepo-core:input type="text" class="mobile" maxchars="14" id="phoneFax" name="phoneFax" value="${subscriberDetailOj.phoneFax}"> 
								</alepo-core:input>									
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
			</alepo-core:tr>

		</table>
		<br/>
		<hr/>
		<br/>	
		<%if(currentState != SubscriberState.FINALIZED){%>	
			<input class="update-button" type="Button" onClick="validateAndPopup('contactdetails-fm','Update Contact Details', '<%=openPup.toString() %>');"  value="<alepo-core:message key='UPDATE'/>">	
		 <%}%>		
		<input type="hidden" name="<portlet:namespace/>operationComment" id="operationComment2" />		
	</form>
</fieldset>