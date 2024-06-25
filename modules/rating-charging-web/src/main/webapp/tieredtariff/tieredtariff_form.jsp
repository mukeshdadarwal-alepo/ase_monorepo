<%@ include file="../init.jsp"%>
<jsp:directive.page import="com.alepo.se.crm.rc.utils.DataConversionUtil" />
<jsp:directive.page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil" />

<%
	TieredTariff tieredTariff = null;
	TieredTariffPolicy tieredTariffpolicy = null;
	String serviceUnitType = "";
	String tieredTariffPolicyIndex = "";
	long recordId = GetterUtil.getLong(request.getParameter("recId"));
	tieredTariffPolicyIndex = request.getParameter("recordId");
	
    if (tieredTariffPolicyIndex != null && tieredTariffPolicyIndex != "-1")
    {
      	tieredTariffpolicy = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicy(new Long(tieredTariffPolicyIndex));
        serviceUnitType=tieredTariffpolicy.getServiceUnitType();
        if(serviceUnitType.equalsIgnoreCase("Uplink volume") || serviceUnitType.equalsIgnoreCase("Total volume") ||serviceUnitType.equalsIgnoreCase("Downlink volume")){
        	serviceUnitType="Volume";
        }
    }
    if(recordId == 0L)
    {
        actionURL.setParameter("CMD", "addTieredTariff");
		actionURL.setParameter("ENTITY", TieredTariff.class.getName());
		tieredTariff = TieredTariffLocalServiceUtil.createTieredTariff(recordId);
    }
    else
    {
        actionURL.setParameter("CMD", "updateTieredTariff");
        tieredTariff = TieredTariffLocalServiceUtil.getTieredTariff(recordId);
    }
    
    double tier = DataConversionUtil.getInstance().showQuota(tieredTariff.getTier(),tieredTariff.getTierUnit());
    List<RatePlan> ratePlanList = RatePlanLocalServiceUtil.getRatePlans(0,RatePlanLocalServiceUtil.getRatePlansCount());
    Map<String,String> unitTypesMap=ConfUtil.getInstance().getKeyValues("["+serviceUnitType+"]","admin.conf");
    String currencyName = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol");
    
    request.setAttribute("tieredTariff", tieredTariff);
    request.setAttribute("ratePlanList", ratePlanList);
    request.setAttribute("unitTypesMap", unitTypesMap);
    request.setAttribute("tieredTariffpolicy", tieredTariffpolicy);
    request.setAttribute("tier", (int)tier);
%>
<script type="text/javascript">
	var recId = <%=recordId%>
	jQuery(document).ready(function()
	{
		
	 	makeAjaxSubmit('alepo-tieredtariff-fm', false,true);
	 	resetfield();
	});
	
	function resetfield() 
	{
	    if (0 == recId) {
	        $(".tier").val("");
	        $(".fixedCharge").val("");
	        $(".bankForFixedCharge").val("");
	    }
	}
	
	function onSuccessExecute(data) 
	{
		var boundary=$('#alepo-tieredtariff-list');
		// if(data.statusCode == 0)
		// {
			// $(boundary).before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
		// }else{
			// $(boundary).before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
		// }
		$('.response').fadeOut(3000);
		parent.oTableTieredTariff.draw(true);
	    $("#cancel-button").click();
	}
</script>
<alepo-core:div class="container-fluid">
<form id="alepo-tieredtariff-fm" name="fm" action="<%=actionURL%>" method="POST" >
	<input type="hidden" name="tieredTariffIndex" value="${tieredTariff.tieredTariffIndex}" />
		
		
		<alepo-core:div class="row px-4">
			<alepo-core:div class="col-md-6 pb-2" dependson="tieredTariffPolicyIndex">
				<alepo-core:div class="row pt-4">
					<label><alepo-core:message key="TIEREDTARIFF_TIERED_TARIFF_POLICY_INDEX" dependson="tieredTariffPolicyIndex"/></label>
					<input class="tieredTariffPolicyIndex" type="hidden" name="tieredTariffPolicyIndex" value="${tieredTariffpolicy.tieredTariffPolicyIndex}" class="required"/>
					<label class="name" name="name"><b>&nbsp;&nbsp;:&nbsp;&nbsp;&nbsp;&nbsp;${tieredTariffpolicy.name}</b></label>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
		
		
		<alepo-core:div class="row px-4">
			<alepo-core:div class="col-sm-12 pb-2" dependson="tier">
				<alepo-core:div class="row">
						<label><alepo-core:message key="TIEREDTARIFF_AFTER" dependson="tier"/></label>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:div class="row input-group">
						<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">
							<c:set var="tierUnit" scope="request" value="${tieredTariff.tierUnit}"/>
								<alepo-core:select name="tierUnit" id="tierUnit" class="w-100" >
									<option value="">--Select--</option>
									<c:forEach items="${unitTypesMap}" var="entryunitTypes">
									<option value="${entryunitTypes.key}" <c:out value="${tierUnit == entryunitTypes.key?'selected':''}" />>${entryunitTypes.value}</option>
									</c:forEach>
								</alepo-core:select>
						</alepo-core:div>
							<input type="text" name="tier" value="${tier}" class="tier digits mr-3 required" size="9"/>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="row px-4">
			<alepo-core:div class="col-md-6 pb-2" dependson="ratePlanIndex">
				<alepo-core:div class="row">
					<label><alepo-core:message key="TIEREDTARIFF_RATE_PLAN" dependson="ratePlanIndex"/></label>
				</alepo-core:div>
				<alepo-core:div class="row">
					<c:set var="ratePlanIndex" scope="request" value="${tieredTariff.ratePlanIndex}"/>
					<alepo-core:select name="ratePlanIndex" class="required">
						<c:forEach items="${ratePlanList}" var="ratePlanobj">
							<option value="${ratePlanobj.ratePlanIndex}" <c:out value="${ratePlanIndex == ratePlanobj.ratePlanIndex?'selected':''}" />>${ratePlanobj.name}</option>
						</c:forEach>
					</alepo-core:select>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="row px-4">
			<alepo-core:div class="col-md-6 pb-2" dependson="fixedCharge">
				<alepo-core:div class="row">
					<label><alepo-core:message key="TIEREDTARIFF_FIXED_CHARGE" dependson="fixedCharge"/></label>
				</alepo-core:div>
				<div class="input-group row mb-3">
                      <div class="input-group-prepend">
                        <span class="input-group-text input-group-left"><%=currencyName%></span>
                      </div>
                       <input type="text" maxlength="9" name="fixedCharge" value="${tieredTariff.fixedCharge}" class="fixedCharge mx-0 prepend-left number" size="9" />
                </div>
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="row px-4">
			<alepo-core:div class="col-md-6 pb-2" dependson="bankForFixedCharge">
				<alepo-core:div class="row">
					<label><alepo-core:message key="TIEREDTARIFF_BANK_FOR_FIXED_CHARGE" dependson="bankForFixedCharge"/></label>
				</alepo-core:div>
				<div class="input-group row mb-3">
                      <div class="input-group-prepend">
                        <span class="input-group-text input-group-left"><%=currencyName%></span>
                      </div>
                       <input type="text" maxlength="9" name="bankForFixedCharge" value="${tieredTariff.bankForFixedCharge}" class="bankForFixedCharge  mx-0 prepend-left digits" size="9" />
                </div>
			</alepo-core:div>
		</alepo-core:div>
						
	<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
	<%	if(recordId == 0L){ %>
		<button type="submit" id="save-button" dependson="save-tieredtariff-button">
          <i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="SAVE"/>
        </button>
		<button type="button" id="reset-button" onclick="resetForm('alepo-tieredtariff-fm');">
          <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
        </button>
	<%	} 
	else {%>
		<button type="submit" id="save-button" dependson="update-tieredtariff-button">
          <i class="fa-solid fa-pencil btn-icon"></i> <alepo-core:message key="UPDATE"/>
        </button>
	<%} %>
		<button type="button" id="cancel-button" onclick="Liferay.Popup.close(this);">
          <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
        </button>
	</alepo-core:div>
</form>
</alepo-core:div>
