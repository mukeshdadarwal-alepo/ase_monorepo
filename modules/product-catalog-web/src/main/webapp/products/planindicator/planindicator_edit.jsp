<%@ include file="../../init.jsp"%>
<%@ include file="../../resultMessage.jsp"%>
<%
final Log logger = AseInfoLogger.getLogger();

String mode=request.getParameter("CMD");
Map<String, String> result =  null;

boolean flag=false;
	
if (mode.equals("edit")|| mode.equals("360edit")){
	String[] rec = {(String) request.getAttribute("planrecId")};
	DynamicQuery dynamicQuery = PackageAdvisorLocalServiceUtil.dynamicQuery().add(
			PropertyFactoryUtil.forName("planID").eq(Integer.valueOf(rec[0])));
	List<PackageAdvisor> packageAdvisorList = (List) PackageAdvisorLocalServiceUtil.dynamicQuery(dynamicQuery);
	if (!packageAdvisorList.isEmpty()) {
	actionURL.setParameter("CMD", "edit");
		result =  new HashMap<String, String>();
		PackageAdvisor pkgAdvisor = packageAdvisorList.get(0);
		result.put("packageAdvisorID",String.valueOf(pkgAdvisor.getPackageAdvisorID()));
		result.put("minUsageIndicator",String.valueOf(pkgAdvisor.getMinUsageIndicator()));
		result.put("maxUsageIndicator",String.valueOf(pkgAdvisor.getMaxUsageIndicator()));
		result.put("planPeriod",String.valueOf(pkgAdvisor.getSuitablePlanPeriod()));
		result.put("usageIndicatorUnit",String.valueOf(pkgAdvisor.getUsageIndicatorUnit()));
		actionURL.setParameter("packageAdvisorID", ""+pkgAdvisor.getPackageAdvisorID());
		flag=true;
	}
	else{
		actionURL.setParameter("CMD", "process");
	}
}
else
{
	actionURL.setParameter("CMD", "process");
}
actionURL.setParameter("ENTITY", PackageAdvisor.class.getName());
actionURL.setParameter("generatePrimaryKey", String.valueOf(true));
renderURL.setParameter("mvcPath", "");
renderURL.setWindowState(LiferayWindowState.NORMAL);

PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
		themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
backURL.setParameter("mvcPath", "");

%>
<script type="text/javascript">

	function validateFields() {

		var minUsage = parseInt(document.getElementById("minUsageIndicator").value);
		var maxUsage = parseInt(document.getElementById("maxUsageIndicator").value);

		if (minUsage < 0 || maxUsage < 0) {
			alert('Please enter postive value');
			return false;
		}
		if (minUsage >= maxUsage) {
				alert('Maximum Usage should be greater than Minimum Usage');
				return false;
			}
			return true;
	}
	jQuery(document).ready(function() {
		$('#planID').val($("#planIndex").val());
		makeAjaxSubmit('planindicator_fm', false, true);
	});
</script>
	
<style type="text/css">
#alepo-planindicator-table td {
    padding: 7px;
}
</style>

<div id="content-panel">
<fieldset id="planIndicator"><legend> <liferay-ui:message
	key="PLAN_INDICATOR" /> </legend> <br />
<form id="planindicator_fm" name="<portlet:namespace/>fm"
	action="<%=actionURL%>" method="post">
<div id="alepo-planindicator-table" class="row px-4">
	<div class="col-md-6 pb-2">
		<div colspan="2" class="row"><label><liferay-ui:message
			key="PLAN_INDICATOR_RANGE_MSG" /></label></div>
	</div>
	<div class="col-md-6 pb-2">
		<% 
		String usageIndicatorUnit="GB";
		if(flag){
		String minUsageIndicator=result.get("minUsageIndicator");
		String pkgId=result.get("packageAdvisorID");
		
		%>
		<input type="hidden" name="packageAdvisorID" value=<%=pkgId %> />
		<input type="hidden" name="<portlet:namespace/>usageIndicatorUnit" value=<%=usageIndicatorUnit %> />
		<div width="80px" class="row"><liferay-ui:message
			key="PLAN_INDICATOR_MIN_USAGE" /><%=getRequiredFont("minUsageIndicator")%></label></div>
		<div align="left" class="row"><input type="text" class="<%=getRequiredClass("minUsageIndicator")%> number" <%=getDisabled("minUsageIndicator")%>
			name="<portlet:namespace/>minUsageIndicator"
			maxlength="50" size="10" value=<%=String.format("%.2f",Double.parseDouble(minUsageIndicator))%> id="minUsageIndicator" /> <% }else{%>
		<input type='hidden' id='planID' name='planID' value="0" />
		<input type="hidden" name="<portlet:namespace/>usageIndicatorUnit" value=<%=usageIndicatorUnit %> />
		<div width="80px" class="row"><liferay-ui:message
			key="PLAN_INDICATOR_MIN_USAGE" /><%=getRequiredFont("minUsageIndicator")%></label></div>
		<div align="left" class="row"><input type="text" size="10"
			name="<portlet:namespace/>minUsageIndicator" class="<%=getRequiredClass("minUsageIndicator")%> number" <%=getDisabled("minUsageIndicator")%>
			maxlength="50" id="minUsageIndicator" /> <%} %>
		<label  id="usageIndicatorUnit"><%=usageIndicatorUnit%></label>
		</div>

	</div>
	<div class="col-md-6 pb-2">
		<% if(flag){
		String maxUsageIndicator=result.get("maxUsageIndicator");
		%>
		<div width="80px" class="row"><liferay-ui:message
			key="PLAN_INDICATOR_MAX_USAGE" /><%=getRequiredFont("maxUsageIndicator")%></label></div>
		<div align="left" class="row"><input type="text"
			name="<portlet:namespace/>maxUsageIndicator" class="<%=getRequiredClass("maxUsageIndicator")%> number" <%=getDisabled("maxUsageIndicator")%>
			maxlength="50" size="10" value=<%=String.format("%.2f",Double.parseDouble(maxUsageIndicator))%> id="maxUsageIndicator" />
			<label  id="usageIndicatorUnit"><%=usageIndicatorUnit%></label>
			</div>
		<% }else{%>
		<div width="80px" class="row"><liferay-ui:message
			key="PLAN_INDICATOR_MAX_USAGE" /><%=getRequiredFont("maxUsageIndicator")%></label></div>
		<div align="left" class="row"><input type="text"
			name="<portlet:namespace/>maxUsageIndicator" class="<%=getRequiredClass("maxUsageIndicator")%> number" <%=getDisabled("maxUsageIndicator")%>
			maxlength="50" size="10" id="maxUsageIndicator" />
			<label  id="usageIndicatorUnit"><%=usageIndicatorUnit%></label>
		<%} %>
		</div>
	</div>
	<div class="col-md-6 pb-2">
		<div width="80px" class="row"><label><liferay-ui:message
			key="PLAN_INDICATOR_IN_PERIOD_MSG" /> <%=getRequiredFont("suitablePlanPeriod")%></label>
			</div><div  align="left" class="row">
			<select name="<portlet:namespace/>suitablePlanPeriod" id="suitablePlanPeriod" class="<%=getRequiredClass("suitablePlanPeriod")%>" <%=getDisabled("suitablePlanPeriod")%>>
				<% 
				String[] planPeriodList = ConfUtil.getInstance().getKeyValue("[PackageAdvisor]","planPeriod","admin.conf").split(",");
				String planPeriodSet="";
				if(flag) 
				{
					planPeriodSet=result.get("planPeriod");
					
						//logger.debug("-----planPeriodSet---"+planPeriodSet);
				}
				%>
					<%for(String planPeriod:planPeriodList) 
				{
					String[] periodIndicator=planPeriod.split("=");
					
					if(!StringUtils.isEmpty(planPeriodSet) && planPeriodSet.equals(periodIndicator[0])){
				%>
					<option value="<%=periodIndicator[0]%>" selected="selected"><%=periodIndicator[1]%></option>
					<% }else{%>
					<option value="<%=periodIndicator[0]%>"><%=periodIndicator[1]%></option>
					<%} }%>
				</select>
		</div>
	</div>
</div>
<div class="actions">

<%if(flag){ %> 
<%if(isShowable("update")){%>
	<button id="update-button" type="submit" onclick="return validateFields();"><i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="UPDATE" />
	</button>
<%} %>
<%}else{ %>
<%if(isShowable("save")){%>
<input class="save-button"
	type="submit" value="<liferay-ui:message key="SAVE" />"
	onclick="return validateFields();" /> <%} %> 
<%} %>
	<input class="reset-button"
	type="reset" value="<liferay-ui:message key="RESET" />"> 
	<input class="cancel-button" class="cancel" type="button"
	value="<liferay-ui:message key="CANCEL" />"
	onClick="location.href='<%=backURL.toString()%>'" /> 
</div>
</form>
</fieldset>
</div>