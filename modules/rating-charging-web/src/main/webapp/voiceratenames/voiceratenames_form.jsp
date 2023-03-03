<jsp:directive.page isELIgnored="false"/>
<%@include file="../init.jsp"%>
<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>

<jsp:directive.page import="com.alepo.product.ase.service.ZoneRateNamesLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.impl.ZoneRateNamesImpl"/>
<jsp:directive.page import="com.alepo.product.ase.model.ZoneRateNames"/>

<%
    String strutsPath = "/ase/voiceratenames_action";
    String mode = GetterUtil.getString(request.getParameter("mode"));
    long recId = GetterUtil.getLong(request.getParameter("recId"));
    ZoneRateNames zoneRateNames = ZoneRateNamesLocalServiceUtil.createZoneRateNames(null);
    zoneRateNames.setZoneRateID(0L);
    PortletURL createURL = null;
    createURL = renderResponse.createActionURL();
    createURL.setParameter("ENTITY", ZoneRateNames.class.getName());
    createURL.setParameter("struts_action", "/ase/voiceratenames_action");
    renderURL.setParameter("struts_action", "/ase/voicerates_action");
    if (recId == 0L)
    {
        createURL.setParameter("CMD", "addVoiceRateName");
    }
    if (recId != 0L)
    {
        zoneRateNames = ZoneRateNamesLocalServiceUtil.getZoneRateNames(recId);
        createURL.setParameter("CMD", "updateVoiceRateName");
    }
    request.setAttribute("zoneRateNames", zoneRateNames);
    request.setAttribute("recId", recId);
%>

<% if("fromRatePlan".equals(mode)) { %>
	<div style="height:550px;width:1000px;">
<% } %>
<fieldset>
	<legend>
		<alepo-core:message key="ZONERATENAMES_ZONE_RATE_NAME" />
	</legend>
	<form id="alepo-zoneratenames-fm" name="<portlet:namespace/>fm" action="<%=createURL%>" method="POST">
		<table class="taglib-search-iterator" width="90%">
			<input type="hidden" name="<portlet:namespace/>zoneRateID" value="${zoneRateNames.zoneRateID}"/>
			<alepo-core:tr valign="top">
				<alepo-core:td>
					<table class="taglib-search-iterator">
						<alepo-core:tr dependson="zoneRateName">
							<alepo-core:td>
								<label><alepo-core:message key="ZONERATENAMES_ZONE_RATE_NAME" dependson="zoneRateName"/></label>
							</alepo-core:td>
							<alepo-core:td style="display: inline-block; margin-right: 72em;">
								<alepo-core:input size="39" name="zoneRateName" value="${zoneRateNames.zoneRateName }" maxlength="20" class=""/>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="zoneRateDescription">
							<alepo-core:td>
								<label><alepo-core:message key="ZONERATENAMES_ZONE_RATE_DESCRIPTION" /></label>
							</alepo-core:td>
							<alepo-core:td style="display: inline-block; margin-right: 72em;">
								<alepo-core:textarea name="zoneRateDescription" style="height: 48px;" maxchars="255" class="">${zoneRateNames.zoneRateDescription}</alepo-core:textarea>
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<hr/>
		<br/>
		<alepo-core:div class="actions">
			<c:if test="${recId == 0}">
				<alepo-core:submit id="save-button" languageKey="SAVE" dependson="save-voiceratenames-button"></alepo-core:submit>
				<alepo-core:button  id="reset-button" type="reset" class="reset-button" languageKey="RESET" onClick="resetForm(\"alepo-zoneratenames-fm\")"/>
			</c:if>
			<c:if test="${recId != 0}">
				<alepo-core:submit id="update-button" languageKey="UPDATE" class="voiceRateUpdate" dependson="update-voiceratenames-button"/>
				<input id="close" class="cancel-button" type="button" value="<alepo-core:message key="CANCEL" />" onClick="Liferay.Popup.close(this);" style="display:none;">
			</c:if>
			<alepo-core:button id="cancel-button" class="cancel-button voiceRateback" languageKey="CANCEL" onClick="goToAddVoiceRatesPage()"/>
		</alepo-core:div>
	</form>
</fieldset>
<fieldset>
	<legend><alepo-core:message key="ZONERATE_ZONE_RATELIST"/></legend>
	<alepo-core:div>
		<input type="hidden" id="zoneRateIdAdded" value="${zoneRateNames.zoneRateName}" />
		<jsp:include page="../voicerates/voiceratenames_voicerates_list.jsp"></jsp:include>
	</alepo-core:div>
</fieldset>
<script type="text/javascript">
	jQuery(document).ready(function() {
		var recId = "${recId}";
		var mode='<%=mode%>';
		
		if(recId != 0 && (mode == "fromRatePlan")){
			$('.voiceRateUpdate').hide();
			$('#close').hide();
			$("#add-voicerate").hide();
			$(".voiceRateback").hide();
		}
		if (recId != 0 ) {
			$("#zoneRateName").attr('readonly','readonly');
			makeAjaxSubmit('alepo-zoneratenames-fm', false, true);
		} else {
			makeAjaxSubmit('alepo-zoneratenames-fm', true, true);
			$("#add-voicerate").attr('disabled','disabled');	
		}		
	});
	
	function onSuccessExecute(data){
		$("#zoneRateIdAdded").val(data.entity.ZoneRateName);
		$("#add-voicerate").removeAttr('disabled');
		
	}
	
	function goToAddVoiceRatesPage(){
		location.href='<%=renderURL.toString()%>';
	}
</script>
<% if("fromRatePlan".equals(mode)) { %>
	</div>
<% } %>