



<style type="text/css">
.alepo-block{
padding-bottom:15px;
width:100%
}
.alepo-block h4{
	font-size:20px;
	font-weight:normal;
	color:#565656;
}

.alepo-block label{
font-weight: normal;
}


.alepo-block tr td:last-child {
	padding-left:4px;
}
#block2{
	margin-top:30px;
}

.header-style h4{	
	background-color: #efefef;
    color: #565656;
    font-size: 20px;
    font-weight: normal;
}

.header-style {	
	background-color: #efefef;   
}
</style>

<%
    long currentTime = System.currentTimeMillis();

    String provisioninglogspName = "provisioninglogs_WAR_provisioning";
    long provisioninglogsplidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, provisioninglogspName);
    PortletURL provisioninglogsURL = PortletURLFactoryUtil.create(request, provisioninglogspName, provisioninglogsplidVal, PortletRequest.RENDER_PHASE);
    provisioninglogsURL.setParameter("isFromCust360", "true");
    provisioninglogsURL.setParameter("mvcPath", "/provisioninglogs/provisioninglogs_view.jsp");
    provisioninglogsURL.setParameter("CMD", "view");
    provisioninglogsURL.setParameter("recId", recId);
    provisioninglogsURL.setParameter("userIndex", recId);
    provisioninglogsURL.setParameter("userId", subscriber.getSubscriberId());
    provisioninglogsURL.setWindowState(LiferayWindowState.POP_UP);

 %>

<!-- <alepo-core:div id="block6"  class="card customer360card offerreports">
	
	<div class="alepo-card-header generic-text-color">
		<h4>&nbsp;<liferay-ui:message key="CUSTOMER_INSIGHT"/></h4>
	</div>
	<div class="alepo-card-body">
		<div id="report_holder" style="width:100%;">	
		</div>
	</div>
</alepo-core:div> -->

<link href="<%=ctxPath %>/360customerview/css/custom.css?t=<%=currentTime %>" rel="stylesheet">
<alepo-core:div id="block7" dependson="provisioningStatus"  class="card customer360card offerreports">
	
	<div class="alepo-card-header rose-gradient-background  generic-text-color">
		<h4>&nbsp;<liferay-ui:message key="PROVISIONING_STATUS"/></h4>
		<div id="" class="onclick-Menu" >
			<a href="javascript: modalPopup('<liferay-ui:message key="PROVISIONING_STATUS" />', '<%=provisioninglogsURL.toString()%>',850,580);" >Details</a>
		</div>	
	</div>
	<div class="alepo-card-body">

		<alepo-core:div dependson="provisioningStatus">
			<alepo-core:div class="row nowrap" id="provisioningStatus_table" dependson="PreferredCurrency">
				<div id="provisioningStatus_header" class="col-lg-12 col-md-12 col-xs-12">
					<div class="row">
						<div  class="col-lg-6 col-md-6 col-xs-6">
							<liferay-ui:message key="OPERATION_NAME" />
						</div>
						<div  class="col-lg-6 col-md-6 col-xs-6">
							<liferay-ui:message key="STATUS" />
						</div>
					</div>
				</div>
			</alepo-core:div>
			<alepo-core:div class="row nowrap" id="provisioningStatus_body" dependson="PreferredCurrency">
				<%
				String query = "select errorCode, operationName from provisioninglogs where userIndex= "+recId+" order by dateOfProvisioning desc " ;
				List list = CustomQueryLocalServiceUtil.queryResultSet(query, 5);
				if(list.size()>0){
					for(Object obj: list){

						Object[] objArray = (Object[])obj;
						Integer errorCode = (Integer)objArray[0];
						String operationName = (String)objArray[1];
						%>
						<div class="col-lg-6 col-md-6 col-xs-6"><%=operationName %></div>

							<%if(errorCode==0 ){%>
								<div class="tooltip px-4"><img src="/o/wintersky-theme/images/messages/success.png"><span class="tooltiptext"><liferay-ui:message key="SUCCESS-PROVISIONING"/></span></div>
							<%}else if(errorCode == -1){%>
								<div class="tooltip px-4"><img src="/o/wintersky-theme/images/messages/alert.png"><span class="tooltiptext"><liferay-ui:message key="IN_PROGRESS"/></span></div>
							<%}else{%>
								<div class="tooltip px-4"><img src="/o/wintersky-theme/images/messages/error.png"><span class="tooltiptext"><liferay-ui:message key="FAILED-PROVISIONING"/></span></div>
							<%} %>
						<%
					 }
				}else{%>
				<div class="dataTables_empty px-9"><liferay-ui:message key="NO_DATA_AVAILABLE" /></div>
		<%}%>
			</alepo-core:div>
		</alepo-core:div>
	</div>
</alepo-core:div>
<style>
	#provisioningStatus_header{
    font-weight:600;
    color:var(--alepo-text-white) !important;
    background-color: var(--alepo-color400) !important;
    border:var(--alepo-color400) 1px solid !important;
	}
	#provisioningStatus_body{
		border:var(--alepo-color400) 1px solid !important;
	}

	#provisioningStatus_table{
        padding: 0px 0px !important;
    }

</style>
