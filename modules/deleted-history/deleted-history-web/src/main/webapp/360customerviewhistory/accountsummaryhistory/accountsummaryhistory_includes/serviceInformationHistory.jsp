







<%
	PortletURL renderURL7 = renderResponse.createRenderURL();
	renderURL7.setParameter("struts_action", "/history/extendexpirydatehistoryaction");
	renderURL7.setParameter("CMD", "subscriptionrack"); 
	renderURL7.setWindowState(LiferayWindowState.POP_UP);
	renderURL7.setParameter("recId", recId);
%>



<alepo-core:div  id="block5" class="card customer360card content-tab">
	<alepo-core:div class="alepo-card-header generic-text-color">
			<h4><liferay-ui:message key="SERVICE_PARAMETER_LIST"/></h4> 	
			
	</alepo-core:div>
	<alepo-core:div class="alepo-card-body">
		<alepo-core:div>
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6"><label class="pull-text-right"><liferay-ui:message key="STATIC_IP_ADDRESS"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6 ">  
							<%=userDetailsHistoryObject.getEncryptedCustomInfo20() %>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6"><label class="pull-text-right"><liferay-ui:message key="GROUPS_ALLOWED_ACCESS_TYPE"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
							<%=usersHistoryObject.getCustomField9()%>
					</div>			
				</alepo-core:div>	

				<alepo-core:div class="row nowrap" >
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="MAXIMUM_SIMULTANEOUS_SESSION_CALLS"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6 ">  
						<%=usersHistoryObject.getCustomField8()%>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="MAX_FAIL_ALLOW"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%=usersHistoryObject.getCustomNumField1()%>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="row nowrap" >
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="SKIP_PASSWORD_CHECK"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%=userDetailsHistoryObject.getEncryptedCustomInfo25() %>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="row nowrap" >
					<div class="col-lg-6 col-md-6 col-xs-6 "><label><liferay-ui:message key="NOTES"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<textarea name="<portlet:namespace/>comments" readonly="readonly" ><%=userDetailsHistoryObject.getComments()%></textarea>
					</div>
				</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>