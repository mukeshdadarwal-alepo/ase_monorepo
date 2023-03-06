<%@ include file="../init.jsp" %>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import ="com.alepo.se.workflow.utils.UIHelper" />
<jsp:directive.page import ="com.alepo.se.administrator.conf.ConfUtil"/>
<jsp:directive.page import ="com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil"/>
<jsp:directive.page import ="com.alepo.se.crm.rc.model.BankTypes"/>
<jsp:include page="tieredTariffPolicy.js.jsp"></jsp:include>
<%
    String mode = request.getParameter("CMD");
	String strutsPath = "/ase/tieredtariffpolicy_action";
    actionURL.setParameter("struts_action", strutsPath);
    
    renderURL.setParameter("struts_action", strutsPath);
    PortletURL editURL = renderResponse.createRenderURL();
    
    editURL.setParameter("struts_action", strutsPath);
    editURL.setParameter("CMD", "edit");
    editURL.setParameter("recId", "recId_value");
    editURL.setParameter("ENTITY", TieredTariffPolicy.class.getName());
    
    TieredTariffPolicy tieredTariffPolicy = null; 
    BankTypes bankType = null;
    long recordId = GetterUtil.getLong(request.getParameter("recId"));
    List<BankTypes> bankTypeList= BankTypesLocalServiceUtil.getActiveBanks();
    Map<String, String> serviceUnitTypeMap = ConfUtil.getInstance().getKeyValues("[serviceunittype]", "admin.conf");
    
    if(recordId == 0L)
	{
		actionURL.setParameter("CMD", "addTieredTariffPolicy");
	    actionURL.setParameter("ENTITY", TieredTariffPolicy.class.getName());
		tieredTariffPolicy = TieredTariffPolicyLocalServiceUtil.createTieredTariffPolicy(recordId);
	}
	else
	{
	    actionURL.setParameter("CMD", "updateTieredTariffPolicy");
	    tieredTariffPolicy = TieredTariffPolicyLocalServiceUtil.getTieredTariffPolicy(recordId);
	}
    
    request.setAttribute("tieredTariffPolicy" , tieredTariffPolicy);
    request.setAttribute("recordId", recordId);
    request.setAttribute("bankTypeList", bankTypeList);
    request.setAttribute("serviceUnitTypeMap", serviceUnitTypeMap);
%>
<script type="text/javascript">
	var recordId = "<%=recordId%>";  
	jQuery(document).ready(function() 
	{
		if(recordId != 0)
		{
			$("#tieredTariffPolicyName").attr('readonly','readonly');
			var usageAccumulatorList = document.getElementById("usageAccumulator");
			var bankList = [];
			var tempList= "<%=tieredTariffPolicy.getUsageAccumulator()%>";
			bankList = tempList.split(',');
			for(var count = 0; count < bankList.length; count++) {
	            for(var i = 0; i < usageAccumulatorList.options.length; i++) {
	                if(usageAccumulatorList.options[i].value === bankList[count]) {
	                    usageAccumulatorList.options[i].selected = true;
	                }
	            }
	        }
		}
	 	$("#isActive").click(function () {
				if($("#isActive:checked").length==1){
					$("#isActive").val('1');
				}else{
					$("#isActive").val('0');
				}			
			});
		hideShowAllowance();
	 	makeAjaxSubmit('alepo-tieredtariffpolicy-fm', false,true);
	});

	function getEditUrl(a)
	{
	    var b = "<%=editURL%>";
	    b = b.replace("recId_value", a);
	    window.location = b;
	    return b;
	}

	function onSuccessExecute(a) 
	{
	    var b = a.entity;
	    if (null != a.entity.TieredTariffPolicyIndex) {
	        $("#tieredTariffPolicyIndex").val(a.entity.TieredTariffPolicyIndex);
	        $("#name").html(a.entity.Name);
	        $("#add-button").removeAttr("disabled");
	    }
	}

	function navigateToListpage() 
	{
	    location.href = "<%=renderURL.toString()%>";
	}
	
	function hideShowAllowance()
	{
		if($("#accumulation").val() == 1)
		{
			$("#usageAccumulatorDiv").hide();	
			$(".usageAccumulator").removeClass('required');
		}
		else
		{
			$("#usageAccumulatorDiv").show();
			$(".usageAccumulator").addClass('required');
		}		
	}
	
	function setUsageAccumulatorvalue()
	{	
		if($("#accumulation").val() == 1)
		{		
			$(".usageAccumulator").append('<option val="NULL" style="display:none;">NULL</option>');
			$(".usageAccumulator").val("NULL");
		}	
	}
</script>

<form id="alepo-tieredtariffpolicy-fm" name="fm" action="<%=actionURL%>" method="POST">
	<input type="hidden" name="tieredTariffPolicyIndex" value="${tieredTariffPolicy.tieredTariffPolicyIndex}" />
	<fieldset>
		<legend>
			<alepo-core:message key="TIEREDTARIFFPOLICY_TIME_BILLING_METAGROUPS" />
		</legend>
		<table class="taglib-search-iterator" width="90%">
			<alepo-core:tr valign="top">
				<alepo-core:td>
					<table class="taglib-search-iterator">
						<alepo-core:tr dependson="name"> 
							<alepo-core:td>
								<label><alepo-core:message key="TIEREDTARIFFPOLICY_TIERED_TARRIF_NAME" dependson="name"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<input id="tieredTariffPolicyName" type="text" maxlength="56" name="name" value="${tieredTariffPolicy.name}" class="required"/>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="description">
							<alepo-core:td>
								<label><alepo-core:message key="TIEREDTARIFFPOLICY_DESCRIPTION" dependson="description"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:textarea name="description" style="height: 60px;" maxlength="256" value="" class="required">${tieredTariffPolicy.description}</alepo-core:textarea>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="serviceIdentifier">
							<alepo-core:td>
								<label><alepo-core:message key="TIEREDTARIFFPOLICY_SERVICEIDETIFIER" dependson="serviceIdentifier"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<input type="text" name="serviceIdentifier" maxlength="11" value="${tieredTariffPolicy.serviceIdentifier}" class="digits" maxlength="11" />
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="ratingGroupidentifier">
							<alepo-core:td>
								<label><alepo-core:message key="TIEREDTARIFFPOLICY_RATINGIDENTIFIER" dependson="ratingGroupidentifier"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<input type="text" name="ratingGroupidentifier"  maxlength="11"  value="${tieredTariffPolicy.ratingGroupidentifier}" class="digits" maxlength="11" />
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
				<alepo-core:td>
					<table class="taglib-search-iterator">
					 <alepo-core:tr dependson="accumulation">
							<alepo-core:td>
								<label><alepo-core:message key="TIEREDTARIFFPOLICY_NON_ACCUMULATED" dependson="accumulation"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:select name="accumulation" class="chosen" onchange="hideShowAllowance()">
									<option value="1" <c:out value="${tieredTariffPolicy.accumulation == 1  ? 'selected' : ''}" />>Session Based </option>									
									<option value="0" <c:out value="${tieredTariffPolicy.accumulation == 0  ? 'selected' : ''}" />>Period Based</option>	
								</alepo-core:select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="serviceUnitType">
							<alepo-core:td>
								<label><alepo-core:message key="TIEREDTARIFFPOLICY_SERVICEUNITTYPE" dependson="serviceUnitType"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<c:set var="serviceUnitType" scope="request" value="${tieredTariffPolicy.serviceUnitType}"/>
								<alepo-core:select name="serviceUnitType"  class="chosen serviceunittypeAdd" onchange="showBanks('serviceunittypeAdd', 'usageAccumulator')" >
									<option value="">--Select--</option>
									<c:forEach items="${serviceUnitTypeMap}" var="entryServiceUnitType">
									<option value="${entryServiceUnitType.key}" <c:out value="${serviceUnitType == entryServiceUnitType.key?'selected':''}" />>${entryServiceUnitType.value}</option>
									</c:forEach>
								</alepo-core:select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="usageAccumulator" id="usageAccumulatorDiv">
							<alepo-core:td>
								<label><alepo-core:message key="TIEREDTARIFFPOLICY_USAGEACCUMULATOR" dependson="usageAccumulator"/></label>
							</alepo-core:td>
							<c:choose>
								<c:when test="${recordId == 0}">
									<alepo-core:td>
										<select multiple="multiple" name="usageAccumulator"   size="7" class=" required usageAccumulator" ></select>
									</alepo-core:td>
								</c:when>
								<c:otherwise>
								<alepo-core:td>
									<select multiple="multiple" name="usageAccumulator"  id="usageAccumulator" size="7" class=" required usageAccumulator">	
									<%	for (BankTypes obBankTypes : bankTypeList)
							            {							
							            	if(tieredTariffPolicy.getServiceUnitType().contains("Volume")) 
							            	{
							             		if(obBankTypes.getServiceUnitType().contains("Volume") || obBankTypes.getServiceUnitType().equals("Money"))
							             		{
									%>
													<option  value="<%=obBankTypes.getBankTypeIndex()%>"><%=obBankTypes.getBankName()%></option>
									<%			} 
							             	} else {
												if(obBankTypes.getServiceUnitType().equals(tieredTariffPolicy.getServiceUnitType()) || obBankTypes.getServiceUnitType().equals("Money")){
									%>
													<option value="<%=obBankTypes.getBankTypeIndex()%>"><%=obBankTypes.getBankName()%></option>
									<%			}	
											}
							         	}	%>								
									</select>
								</alepo-core:td>
								</c:otherwise>
							</c:choose>	
						</alepo-core:tr>
						<alepo-core:tr style="display:none" dependson="isActive">
							<alepo-core:td width="30%">
								<label><alepo-core:message key="IS_ACTIVE"  dependson="isActive"/></label>
							</alepo-core:td>
							<c:choose>
								<c:when test="${recordId == 0}">
									<alepo-core:td>
										<input type="checkbox" name="isActive" class="" value="1" checked />
									</alepo-core:td>
								</c:when>
								<c:otherwise>
									<alepo-core:td>
										<input type="checkbox" id="isActive" class=""  <%=(tieredTariffPolicy.getIsActive()==1)?"checked":"" %>  />
										<input type="hidden"	name="isActive" value="<%if(tieredTariffPolicy!=null){%><%=tieredTariffPolicy.getIsActive()%><%}else{%>0<%}%>" />
									</alepo-core:td>
								</c:otherwise>
							</c:choose>
						</alepo-core:tr>	
					</table>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
	</fieldset>
	<br />
	<hr>
	<br />
	<div class="actions">
		
	<%	if(recordId == 0L){ %>
			<alepo-core:submit id="save-button"  languageKey="SAVE" class="add-button" dependson="save-tieredtariffpolicy-button" onclick="setUsageAccumulatorvalue()"/>
			<input id="reset-button" type="button" value="<liferay-ui:message key="RESET" />"  onclick="resetForm('alepo-tieredtariffpolicy-fm');" />
	<%	} 
		else {%>
			<alepo-core:submit id="save-button"  languageKey="UPDATE" class="add-button" dependson="update-tieredtariffpolicy-button" onclick="setUsageAccumulatorvalue()"/>
		<%} %>
		<alepo-core:button class="cancel-button"  languageKey="CANCEL" onclick="navigateToListpage()"/> 
	</div>
</form>
<br />
<fieldset>
	<legend>
		<liferay-ui:message key="TIEREDTARIFF_TIEREDTARIFFLIST" />
	</legend>
	<div class="colapse-section">
		<jsp:include page="../tieredtariff/tieredtariff_list.jsp"></jsp:include>
	</div>
</fieldset>