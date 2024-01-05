







<%@page import="com.alepo.se.crm.pc.model.*"%>
<%@page import="com.alepo.se.crm.pc.service.*"%>
<%
	String userId = usersHistoryObject.getUserId();
	
%>
<%
		Map<String, String> objMap1 = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
		String currencySymbol = objMap1.get("CurrencySymbol");
		
		
		// max debt 
		BillingPolicy accTypesObject =  BillingPolicyLocalServiceUtil.getBillingPolicy(Long.valueOf(usersHistoryObject.getBillingPolicyIndex()));
		long maxDebt = accTypesObject.getMaxPaymentDebt();
		
	 // code to get userbalance
	 String formatter = "%.2f";
       
        PortletURL databaseInfoURL = renderResponse.createRenderURL();
        databaseInfoURL.setParameter("struts_action", "/history/extendexpirydatehistoryaction");
        databaseInfoURL.setParameter("CMD", "databaseshow"); 
        databaseInfoURL.setWindowState(LiferayWindowState.POP_UP);
        databaseInfoURL.setParameter("recId", recId);
    	
%>


<alepo-core:div  id="block2" class="card customer360card content-tab">
	<alepo-core:div class="alepo-card-header generic-text-color">
			<h4><liferay-ui:message key="ADDITIONAL_INFORMATION"/></h4>	
			
	</alepo-core:div>
	<alepo-core:div class="alepo-card-body">
		<alepo-core:div>
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6"><label class="pull-text-right"><liferay-ui:message key="STC_ID"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6 ">  
                    <%=userDetailsHistoryObject.getEncryptedCustomInfo2() %>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6"><label class="pull-text-right"><liferay-ui:message key="ICMS_NUMBER"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
							<%=usersHistoryObject.getCustomField10()%>
					</div>			
				</alepo-core:div>	

				<alepo-core:div class="row nowrap" >
					<div class="col-lg-6 col-md-6 col-xs-6 "<label class="pull-text-right"><liferay-ui:message key="DSL_SUBSCRIBER_NO"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6 ">  
						<%=userDetailsHistoryObject.getEncryptedCustomInfo4() %>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="CUSTOMER_DETAILS_CALLERID"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%=usersHistoryObject.getCustomField6()%>
					</div>
				</alepo-core:div>
				
				<!--<alepo-core:div class="row nowrap" >
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="DATABASE_INFO"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<a href="#" onClick="modalPopup('Database Info', '<%=databaseInfoURL.toString()%>');  return false;">(<liferay-ui:message key="Show" />)</a>
					</div>
				</alepo-core:div>-->
		</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>