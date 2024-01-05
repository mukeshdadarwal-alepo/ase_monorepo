




















<%@page import="com.alepo.se.crm.subscriber.activity.processor.*"%>
<%
long productIndex = 0;
productIndex = usersHistoryObject.getPlanIndex();


Log loggerNew=LogFactoryUtil.getLog("serviceDetailsHistory.jsp");
String customNumField5=null, customNumField4=null;
float volumeQuotoInMB, usageQuotaInMB;
if(!(String.valueOf(usersHistoryObject.getCustomNumField5())).isEmpty())
{	
	long custNum5=usersHistoryObject.getCustomNumField5();
	loggerNew.info("getCustomNumField5: " + custNum5);
	usageQuotaInMB= custNum5/(1024*1024);
	customNumField5=new java.text.DecimalFormat("#").format(usageQuotaInMB);
}
else
{
    customNumField5="0";
}
if(!(String.valueOf(usersHistoryObject.getCustomNumField4())).isEmpty())
{	
	long custNum4=usersHistoryObject.getCustomNumField4();
	loggerNew.info("getCustomNumField4: " + custNum4);
	volumeQuotoInMB= custNum4/(1024*1024);
	customNumField4=new java.text.DecimalFormat("#").format(volumeQuotoInMB);
}
else
{
    customNumField4="0";
}

String balanceTriggerThresholdsDn = usersHistoryObject.getBalanceTriggerThresholdsDn();

%>

<alepo-core:div  id="block4" class="card customer360card content-tab">
	<alepo-core:div class="alepo-card-header generic-text-color">
			<h4><liferay-ui:message key="SERVICE_DETAILS" /></h4>	
			
	</alepo-core:div>
	<alepo-core:div class="alepo-card-body">
		<alepo-core:div>
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6"><label class="pull-text-right"><liferay-ui:message key="PRODUCT" /></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6 ">  
                    <%
                        String productName = PlanLocalServiceUtil.getPlan(productIndex).getPlanName();
                    %>
					<%=productName%> 
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6"><label class="pull-text-right"><liferay-ui:message key="REMAINING_VOLUME" /></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
							<%=customNumField5 %> MB
					</div>			
				</alepo-core:div>	

				<alepo-core:div class="row nowrap" >
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="MAX_VOLUME_ALLOWED" /></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6 ">  
						<%=customNumField4 %> MB
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="Notification_1" /></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%=UserNotificationUpdate.getInstance().isNotificationEnabled(balanceTriggerThresholdsDn) ? "Enabled" : "Disabled" %>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="row nowrap" >
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="Notification_2" /></label></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%=UserNotificationUpdate.getInstance().isNotification2Enabled(balanceTriggerThresholdsDn) ? "Enabled" : "Disabled" %>
					</div>
				</alepo-core:div>
				<!-- 	<%//@include file="/360customerviewhistory/accountsummaryhistory/accountsummaryhistory_includes/usersServicesHistory.jsp"%>  -->
		</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>