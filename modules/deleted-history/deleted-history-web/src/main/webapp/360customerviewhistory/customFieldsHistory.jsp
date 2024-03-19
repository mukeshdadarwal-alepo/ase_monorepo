<%@ include file="../init.jsp"%>

<%
    Log logger=LogFactoryUtil.getLog("customFields.jsp");
    String recId = (String) request.getParameter("recId");
    SubscriberDetailHistory userDetailsHistoryObject = null;
    DynamicQuery userDetailsHistoryObjectHistoryQuery = SubscriberDetailHistoryLocalServiceUtil.dynamicQuery().add(
            PropertyFactoryUtil.forName("primaryKey.userIndex").eq(Long.parseLong(recId)));
    List<SubscriberDetailHistory> userDetailsHistoryObjecthistoryList = (List)SubscriberDetailHistoryLocalServiceUtil.dynamicQuery(userDetailsHistoryObjectHistoryQuery);
    for (Object object : userDetailsHistoryObjecthistoryList) {
         userDetailsHistoryObject = (SubscriberDetailHistory) object;
    }
    
    logger.info("loading customFields page--------recId---------:::" +recId);
    
    actionURL.setParameter("mvcPath", "/ase/customerview_action");
    actionURL.setParameter("CMD", "updateCustomFields");
    actionURL.setParameter("ENTITY", SubscriberHistory.class.getName());
%>
<script type="text/javascript">    
    jQuery(document).ready(function() {        
        $('#customFields-fm').ajaxForm({
            dataType:'json',
            beforeSubmit: function(){
                $('.response').remove();
                if($('#customFields-fm').valid()){
                    return true;
                }
                return false;
            }, 
            success: function(data) {
                if(data.statusCode == 0) {
                    $('.customtabs').before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
                } else {
                    $(".customtabs").before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
                }
            }       
        });
    });
</script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/custom.js"></script>
<link href="<%=ctxPath%>/css/custom.css?14" rel="stylesheet" type="text/css" />

<div class="customtabs crudform">
	<div class="card">
		<form id="customFields-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
			<h4 class="alepo-card-header generic-text-color">
				<liferay-ui:message key="ADDITIONAL_INFORMATION" />
			</h4>
			<div class="alepo-card-body">
				<div class="row px-4">
					<div class="col-md-6 pb-2">
						<div class="row"><input type="hidden" name="<portlet:namespace/>userIndex" value="<%=recId%>" />
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO1")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO1"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo1" value="<%=userDetailsHistoryObject.getCustomInfo1()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO2")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO2"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo2" value="<%=userDetailsHistoryObject.getCustomInfo2()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO3")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO3"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo3" value="<%=userDetailsHistoryObject.getCustomInfo3()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO4")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO4"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo4" value="<%=userDetailsHistoryObject.getCustomInfo4()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO5")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO5"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo5" value="<%=userDetailsHistoryObject.getCustomInfo5()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO6")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO6"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo6" value="<%=userDetailsHistoryObject.getCustomInfo6()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO7")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO7"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo7" value="<%=userDetailsHistoryObject.getCustomInfo7()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO8")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO8"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo8" value="<%=userDetailsHistoryObject.getCustomInfo8()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO9")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO9"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo9" value="<%=userDetailsHistoryObject.getCustomInfo9()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO10")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO10"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo10" value="<%=userDetailsHistoryObject.getCustomInfo10()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO11")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO11"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo11" value="<%=userDetailsHistoryObject.getCustomInfo11()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO12")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO12"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo12" value="<%=userDetailsHistoryObject.getCustomInfo12()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO13")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO13"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo13" value="<%=userDetailsHistoryObject.getCustomInfo13()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO14")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO14"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo14" value="<%=userDetailsHistoryObject.getCustomInfo14()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO15")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO15"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo15" value="<%=userDetailsHistoryObject.getCustomInfo15()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO16")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO16"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo16" value="<%=userDetailsHistoryObject.getCustomInfo16()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO17")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO17"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo17" value="<%=userDetailsHistoryObject.getCustomInfo17()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO18")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO18"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo18" value="<%=userDetailsHistoryObject.getCustomInfo18()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO19")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO19"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo19" value="<%=userDetailsHistoryObject.getCustomInfo19()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO20")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO20"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo20" value="<%=userDetailsHistoryObject.getCustomInfo20()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO21")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO21"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo21" value="<%=userDetailsHistoryObject.getCustomInfo21()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO22")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO22"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo22" value="<%=userDetailsHistoryObject.getCustomInfo22()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO23")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO23"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo23" value="<%=userDetailsHistoryObject.getCustomInfo23()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO24")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO24"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo24" value="<%=userDetailsHistoryObject.getCustomInfo24()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO25")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO25"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo25" value="<%=userDetailsHistoryObject.getCustomInfo25()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO26")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO26"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo26" value="<%=userDetailsHistoryObject.getCustomInfo26()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO27")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO27"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo27" value="<%=userDetailsHistoryObject.getCustomInfo27()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO28")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO28"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo28" value="<%=userDetailsHistoryObject.getCustomInfo28()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO29")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO29"/></label>
							<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo29" value="<%=userDetailsHistoryObject.getCustomInfo29()%>">
						</div>
						<div class="row" <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO30")%>>
							<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO30"/></label>
							<input type="text" name="<portlet:namespace/>customInfo30" value="<%=userDetailsHistoryObject.getCustomInfo30()%>" class="<%=getRequiredClass("customInfo30")%>" <%=getDisabled("customInfo30")%> >
						</div>
						
					</div>
				</div>
			</div>
			<div class="actions alepo-card-footer p-3 mx-2">
				<!-- Action buttons or links -->
			</div>
		</form>
	</div>
	</div>