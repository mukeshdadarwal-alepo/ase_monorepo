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
		document.getElementById('tierUnit').addEventListener('change', validateTierFields);
        document.querySelector('input[name="tier"]').addEventListener('keyup', validateTierFields);
	 	makeAjaxSubmit('alepo-tieredtariff-fm', false,true);
	 	resetfield();

	 	$('#alepo-tieredtariff-fm').on('submit', function(e) {
            if (!validateTierFields()) {
                e.preventDefault();
                e.stopImmediatePropagation();
                return false;
            }
        });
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
		if(data.statusCode == 0)
		{
			$(boundary).before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
		}else{
			$(boundary).before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
		}
		$('.response').fadeOut(3000);

        setTimeout(function() {
            parent.oTableTieredTariff.draw(true);
            $("#cancel-button").click();
        }, 3000);
	}

	function validateTierFields() {
        const tierUnit = document.getElementById('tierUnit').value;
        const tierValue = document.querySelector('input[name="tier"]').value;
        const errorDiv = document.getElementById('tier-error');

        if (!tierUnit || !tierValue.trim()) {
            errorDiv.style.display = 'block';
            return false;
        } else {
            errorDiv.style.display = 'none';
            return true;
        }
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
								<alepo-core:select name="tierUnit" id="tierUnit" class="w-100 mr-2 append-right" >
									<option value="">Select</option>
									<c:forEach items="${unitTypesMap}" var="entryunitTypes">
									<option value="${entryunitTypes.key}">${entryunitTypes.value}</option>
									</c:forEach>
								</alepo-core:select>
						</alepo-core:div>
							<input type="text" name="tier" value="${tier}" class="tier digits mr-3 prepend-left" size="9"/>
					</alepo-core:div>
					<alepo-core:div class="error-message" id="tier-error" style="display:none; color:#da1414 !important; font-weight: bold; margin:5px;">
                        This field is required.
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
					<alepo-core:select name="ratePlanIndex" class=" w-100 mr-4 required">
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
						
	<alepo-core:div class="actions alepo-card-footer mx-2">
	<%	if(recordId == 0L){ %>
		<alepo-core:submit id="save-button"  languageKey="SAVE" dependson="save-tieredtariff-button" iconClass="fa-solid fa-floppy-disk btn-icon" onclick="return validateTierFields();"/>
		<button type="button" id="reset-button" onclick="resetForm('alepo-tieredtariff-fm');">
          <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
        </button>
	<%	} 
	else {%>
		<alepo-core:submit id="save-button"  languageKey="UPDATE" dependson="update-tieredtariff-button" iconClass="fa-solid fa-floppy-disk btn-icon" onclick="return validateTierFields();"/>
	<%} %>
		<button type="button" id="cancel-button" onclick="Liferay.Popup.close(this);">
          <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
        </button>
	</alepo-core:div>
</form>
</alepo-core:div>
