<%@ include file="../init.jsp"%>




<%	
	Log logger=LogFactoryUtil.getLog("customFields.jsp");
	String recId = (String) request.getParameter("recId");
	SubscriberDetailHistory userDetailsHistoryObject = null;
	DynamicQuery userDetailsHistoryObjectHistoryQuery = SubscriberDetailHistoryLocalServiceUtil.dynamicQuery().add(
	        PropertyFactoryUtil.forName("userIndex").eq(Long.parseLong(recId)));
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
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/custom.js"></script>
<link href="<%=ctxPath%>/html/css/custom.css?14" rel="stylesheet" type="text/css" />	
<div class="customtabs crudform">
<form id="customFields-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
<fieldset>
	<legend>
		<liferay-ui:message key="ADDITIONAL_INFORMATION" />
	</legend>
<div class="container-fluid">
	<div class="row taglib-search-iterator">
		<div class="col-md-6">
			<alepo-core:div class="row px-4 pb-2">
					<input type="hidden" name="<portlet:namespace/>userIndex" value="<%=recId%>" />
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO1"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo1" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo1()%>">
			</alepo-core:div>

			<!-- 
			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO2"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo2" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo2() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO3"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo3" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo3() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO4"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo4" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo4() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO5"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo5" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo5() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO6"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo6" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo6() %>">
			</alepo-core:div>
			-->

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO7"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo7" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo7() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO8"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo8" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo8() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO9"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo9" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo9() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO10"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo10" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo10() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO11"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo11" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo11() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO12"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo12" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo12() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO13"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo13" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo13() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO14"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo14" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo14() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO15"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo15" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo15() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO16"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo16" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo16() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO17"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo17" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo17() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO18"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo18" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo18() %>">
			</alepo-core:div>
		</div>
		<div class="col-md-6">
			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO19"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo19" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo19() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOMINFO20"/></label>
					<input type="text" readonly="readonly" name="<portlet:namespace/>customInfo20" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo20() %>">
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO21"/><%=getRequiredFont("customInfo21")%></label>
					<input type="text" name="<portlet:namespace/>customInfo21" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo21() %>" class="<%=getRequiredClass("customInfo21")%>" <%=getDisabled("customInfo21")%>  />
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO22"/><%=getRequiredFont("customInfo22")%></label>
					<input type="text" name="<portlet:namespace/>customInfo22" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo22() %>" class="<%=getRequiredClass("customInfo22")%>" <%=getDisabled("customInfo22")%>  />
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO23"/><%=getRequiredFont("customInfo23")%></label>
					<input type="text" name="<portlet:namespace/>customInfo23" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo23() %>" class="<%=getRequiredClass("customInfo23")%>" <%=getDisabled("customInfo16")%>  />
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO24"/><%=getRequiredFont("customInfo24")%></label>
					<input type="text" name="<portlet:namespace/>customInfo24" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo24() %>" class="<%=getRequiredClass("customInfo24")%>" <%=getDisabled("customInfo17")%>  />
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO25"/><%=getRequiredFont("customInfo25")%></label>
					<input type="text" name="<portlet:namespace/>customInfo25" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo25() %>" class="<%=getRequiredClass("customInfo25")%>" <%=getDisabled("customInfo18")%>  />
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO26"/><%=getRequiredFont("customInfo26")%></label>
					<input type="text" name="<portlet:namespace/>customInfo26" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo26() %>" class="<%=getRequiredClass("customInfo26")%>" <%=getDisabled("customInfo14")%>  />
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO27"/><%=getRequiredFont("customInfo27")%></label>
					<input type="text" name="<portlet:namespace/>customInfo27" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo27() %>" class="<%=getRequiredClass("customInfo27")%>" <%=getDisabled("customInfo27")%>  />
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO28"/><%=getRequiredFont("customInfo28")%></label>
					<input type="text" name="<portlet:namespace/>customInfo28" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo28() %>" class="<%=getRequiredClass("customInfo28")%>" <%=getDisabled("customInfo28")%>  />
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO29"/><%=getRequiredFont("customInfo29")%></label>
					<input type="text" name="<portlet:namespace/>customInfo29" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo29() %>" class="<%=getRequiredClass("customInfo29")%>" <%=getDisabled("customInfo17")%>  />
			</alepo-core:div>

			<alepo-core:div class="row px-4 pb-2">
					<label><liferay-ui:message key="360_CUSTOMFIELDS_CUSTOM_INFO30"/><%=getRequiredFont("customInfo30")%></label>
					<input type="text" name="<portlet:namespace/>customInfo30" value="<%=userDetailsHistoryObject.getEncryptedCustomInfo30() %>" class="<%=getRequiredClass("customInfo30")%>" <%=getDisabled("customInfo30")%>  />
			</alepo-core:div>

		</div>
	</div>
</div>
</fieldset>
</form>
</div>