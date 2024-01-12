<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%	
	Log logger=LogFactoryUtil.getLog("customFields.jsp");
	String recId = (String) request.getParameter("recId");
	SubscriberDetailHistory userDetailsHistoryObject = null;
	DynamicQuery userDetailsHistoryObjectHistoryQuery = DynamicQueryFactoryUtil.forClass(SubscriberDetailHistory.class).add(
	        PropertyFactoryUtil.forName("primaryKey.userIndex").eq(Long.parseLong(recId)));
	List<SubscriberDetailHistory> userDetailsHistoryObjecthistoryList = (List)SubscriberDetailHistoryLocalServiceUtil.dynamicQuery(userDetailsHistoryObjectHistoryQuery);
	for (Object object : userDetailsHistoryObjecthistoryList) {
	     userDetailsHistoryObject = (SubscriberDetailHistory) object;
	}
	
	logger.info("loading customFields page--------recId---------:::" +recId);
	
	actionURL.setParameter("struts_action", "/ase/customerview_action");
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
				if(data.statusCode == 0)
	    			{
						$('.customtabs').before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
					}
					else
					{
						$(".customtabs").before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
					}
			}		
	});
	});
</script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/custom.js"></script>
<link href="<%=ctxPath%>/html/css/custom.css?14" rel="stylesheet" type="text/css" />	
<div class="customtabs crudform">
<form id="customFields-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
<fieldset>
	<legend>
		<liferay-ui:message key="ADDITIONAL_INFORMATION" />
	</legend>
		<table class="taglib-search-iterator" width="100%">		
			<tr>
				<td>
					<table>
					<tr><td colspan="2"><input type="hidden" name="<portlet:namespace/>userIndex" value="<%=recId%>" /></td></tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO1")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO1"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo1" value="<%=userDetailsHistoryObject.getCustomInfo1()%>"></td>
					</tr>
			<!--		<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO2")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO2"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo2" value="<%=userDetailsHistoryObject.getCustomInfo2() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO3")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO3"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo3" value="<%=userDetailsHistoryObject.getCustomInfo3() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO4")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO4"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo4" value="<%=userDetailsHistoryObject.getCustomInfo4() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO5")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO5"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo5" value="<%=userDetailsHistoryObject.getCustomInfo5() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO6")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO6"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo6" value="<%=userDetailsHistoryObject.getCustomInfo6() %>"></td>
					</tr>
			 -->					
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO7")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO7"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo7" value="<%=userDetailsHistoryObject.getCustomInfo7() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO8")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO8"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo8" value="<%=userDetailsHistoryObject.getCustomInfo8() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO9")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO9"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo9" value="<%=userDetailsHistoryObject.getCustomInfo9() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO10")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO10"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo10" value="<%=userDetailsHistoryObject.getCustomInfo10() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO11")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO11"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo11" value="<%=userDetailsHistoryObject.getCustomInfo11() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO12")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO12"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo12" value="<%=userDetailsHistoryObject.getCustomInfo12() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO13")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO13"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo13" value="<%=userDetailsHistoryObject.getCustomInfo13() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO14")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO14"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo14" value="<%=userDetailsHistoryObject.getCustomInfo14() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO15")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO15"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo15" value="<%=userDetailsHistoryObject.getCustomInfo15() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO16")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO16"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo16" value="<%=userDetailsHistoryObject.getCustomInfo16() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO17")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO17"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo17" value="<%=userDetailsHistoryObject.getCustomInfo17() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO18")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO18"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo18" value="<%=userDetailsHistoryObject.getCustomInfo18() %>"></td>
					</tr>
					</table>
				</td>
				<td>
					<table>					
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO19")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO19"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo19" value="<%=userDetailsHistoryObject.getCustomInfo19() %>"></td>
					</tr>
					<tr <%=getDisplay("360_CUSTOMFIELDS_CUSTOMINFO20")%>>
						<td width="40%"><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO20"/></label></td>
						<td width="60%"><input  style="width: 200px" type="text" readonly="readonly" name="<portlet:namespace/>customInfo20" value="<%=userDetailsHistoryObject.getCustomInfo20() %>"></td>
					</tr>
					<tr <%=getDisplay("customInfo21")%>>
						<td><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO21"/> <%=getRequiredFont("customInfo21")%></label></td>
						<td><input style="width: 200px" type="text" name="<portlet:namespace/>customInfo21" value="<%=userDetailsHistoryObject.getCustomInfo21() %>" class="<%=getRequiredClass("customInfo21")%>"  <%=getDisabled("customInfo21")%>  /></td>
					</tr>
					<tr <%=getDisplay("customInfo22")%>>
						<td><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO22"/> <%=getRequiredFont("customInfo22")%></label></td>
						<td><input style="width: 200px" type="text" name="<portlet:namespace/>customInfo22" value="<%=userDetailsHistoryObject.getCustomInfo22() %>" class="<%=getRequiredClass("customInfo22")%>"  <%=getDisabled("customInfo22")%>  /></td>
					</tr>
					<tr <%=getDisplay("customInfo23")%>>
						<td><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO23"/> <%=getRequiredFont("customInfo23")%></label></td>
						<td><input style="width: 200px" type="text" name="<portlet:namespace/>customInfo23" value="<%=userDetailsHistoryObject.getCustomInfo23() %>" class="<%=getRequiredClass("customInfo23")%>"  <%=getDisabled("customInfo16")%>  /></td>
					</tr>
					
					<tr <%=getDisplay("customInfo24")%>>
						<td><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO24"/> <%=getRequiredFont("customInfo24")%></label></td>
						<td><input style="width: 200px" type="text" name="<portlet:namespace/>customInfo24" value="<%=userDetailsHistoryObject.getCustomInfo24() %>" class="<%=getRequiredClass("customInfo24")%>"  <%=getDisabled("customInfo17")%>  /></td>
					</tr>
					<tr <%=getDisplay("customInfo25")%>>
						<td><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO25"/> <%=getRequiredFont("customInfo25")%></label></td>
						<td><input style="width: 200px" type="text" name="<portlet:namespace/>customInfo25" value="<%=userDetailsHistoryObject.getCustomInfo25() %>" class="<%=getRequiredClass("customInfo25")%>"  <%=getDisabled("customInfo18")%>  /></td>
					</tr>
					<tr <%=getDisplay("customInfo26")%>>
						<td><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO26"/> <%=getRequiredFont("customInfo26")%></label></td>
						<td><input style="width: 200px" type="text" name="<portlet:namespace/>customInfo26" value="<%=userDetailsHistoryObject.getCustomInfo26() %>" class="<%=getRequiredClass("customInfo26")%>"  <%=getDisabled("customInfo14")%>  /></td>
					</tr>
					<tr <%=getDisplay("customInfo27")%>>
						<td><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO27"/> <%=getRequiredFont("customInfo27")%></label></td>
						<td><input style="width: 200px" type="text" name="<portlet:namespace/>customInfo27" value="<%=userDetailsHistoryObject.getCustomInfo27() %>" class="<%=getRequiredClass("customInfo27")%>"  <%=getDisabled("customInfo27")%>  /></td>
					</tr>
					<tr <%=getDisplay("customInfo28")%>>
						<td><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO28"/> <%=getRequiredFont("customInfo28")%></label></td>
						<td><input style="width: 200px" type="text" name="<portlet:namespace/>customInfo28" value="<%=userDetailsHistoryObject.getCustomInfo28() %>" class="<%=getRequiredClass("customInfo28")%>"  <%=getDisabled("customInfo28")%>  /></td>
					</tr>
					
					<tr <%=getDisplay("customInfo29")%>>
						<td><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO29"/> <%=getRequiredFont("customInfo29")%></label></td>
						<td><input style="width: 200px" type="text" name="<portlet:namespace/>customInfo29" value="<%=userDetailsHistoryObject.getCustomInfo29() %>" class="<%=getRequiredClass("customInfo29")%>"  <%=getDisabled("customInfo17")%>  /></td>
					</tr>
					<tr <%=getDisplay("customInfo30")%>>
						<td><label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO30"/> <%=getRequiredFont("customInfo30")%></label></td>
						<td><input style="width: 200px" type="text" name="<portlet:namespace/>customInfo30" value="<%=userDetailsHistoryObject.getCustomInfo30() %>" class="<%=getRequiredClass("customInfo30")%>"  <%=getDisabled("customInfo30")%>  /></td>
					</tr>
					</table>
				</td>
			</tr>
		</table>
	</fieldset>
</form>
</div>
