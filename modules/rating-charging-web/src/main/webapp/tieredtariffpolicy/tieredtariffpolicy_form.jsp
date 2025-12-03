<%@ include file="../init.jsp" %>
<jsp:include page="tieredTariffPolicy.js.jsp"></jsp:include>

<%
	String mode = request.getParameter("CMD");

    TieredTariffPolicy tieredTariffPolicy = null; 
    BankTypes bankType = null;
    long recordId = GetterUtil.getLong(request.getParameter("recId"));
    List<BankTypes> bankTypeList= BankTypesLocalServiceUtil.getActiveBanks();
    Map<String, String> serviceUnitTypeMap = ConfUtil.getInstance().getKeyValues("[ServiceUnitType]", "admin.conf");
    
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

	request.setAttribute("tieredTariffPolicy", tieredTariffPolicy);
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

	function onSuccessExecute(data)
	{
		var tieredTariffPolicyIndex = data.entity.TieredTariffPolicyIndex;
	    $("#tieredTariffPolicyIndex").val(tieredTariffPolicyIndex);
		jQuery("label[for='tieredTariffPolicy']").html($("#tieredTariffPolicyName").val());
		$("#tieredTariffPolicyName").attr('readonly','readonly');
        $("#add-button").removeAttr("disabled");
        oTableTieredTariff.draw(true);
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
<alepo-core:div class="card">
<form id="alepo-tieredtariffpolicy-fm" name="fm" action="<%=actionURL%>" method="POST">
	<input type="hidden" name="<portlet:namespace/>tieredTariffPolicyIndex" id="tieredTariffPolicyIndex" value="${tieredTariffPolicy.tieredTariffPolicyIndex}" />
		<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="TIEREDTARIFFPOLICY_TIME_BILLING_METAGROUPS"/></h4>
	
		<alepo-core:div class="row px-4">
		    <alepo-core:div class="col-md-6 pb-2" dependson="name">
		        <alepo-core:div class="row">
		            <label><alepo-core:message key="TIEREDTARIFFPOLICY_TIERED_TARRIF_NAME" dependson="name"/></label>
		        </alepo-core:div>
		        <alepo-core:div class="row">
		            <input id="tieredTariffPolicyName" type="text" maxlength="56" name="name" value="${tieredTariffPolicy.name}" class="required"/>
		        </alepo-core:div>
		    </alepo-core:div>
		    
		    <alepo-core:div class="col-md-6 pb-2" dependson="accumulation">
		        <alepo-core:div class="row">
		            <label><alepo-core:message key="TIEREDTARIFFPOLICY_NON_ACCUMULATED" dependson="accumulation"/></label>
		        </alepo-core:div>
		        <alepo-core:div class="row">
		            <alepo-core:select name="accumulation" class="chosen" onchange="hideShowAllowance()">
		                <option value="1" <c:out value="${tieredTariffPolicy.accumulation == 1  ? 'selected' : ''}" />>Session Based </option>									
		                <option value="0" <c:out value="${tieredTariffPolicy.accumulation == 0  ? 'selected' : ''}" />>Period Based</option>	
		            </alepo-core:select>
		        </alepo-core:div>
		    </alepo-core:div>
		    
		    <alepo-core:div class="col-md-6 pb-2" dependson="description">
		        <alepo-core:div class="row">
		            <label><alepo-core:message key="TIEREDTARIFFPOLICY_DESCRIPTION" dependson="description"/></label>
		        </alepo-core:div>
		        <alepo-core:div class="row">
		            <alepo-core:textarea name="description" maxlength="256" value="" class="required">${tieredTariffPolicy.description}</alepo-core:textarea>
		        </alepo-core:div>
		    </alepo-core:div>
		    
		    <alepo-core:div class="col-md-6 pb-2" dependson="serviceUnitType">
		        <alepo-core:div class="row">
		            <label><alepo-core:message key="TIEREDTARIFFPOLICY_SERVICEUNITTYPE" dependson="serviceUnitType"/></label>
		        </alepo-core:div>
		        <alepo-core:div class="row">
		            <c:set var="serviceUnitType" scope="request" value="${tieredTariffPolicy.serviceUnitType}"/>
		            <alepo-core:select name="serviceUnitType"  class="chosen serviceunittypeAdd" onchange="showBanks('serviceunittypeAdd', 'usageAccumulator')" >
		                <option value="">--Select--</option>
		                <c:forEach items="${serviceUnitTypeMap}" var="entryServiceUnitType">
		                    <option value="${entryServiceUnitType.key}" <c:out value="${serviceUnitType == entryServiceUnitType.key?'selected':''}" />>${entryServiceUnitType.value}</option>
		                </c:forEach>
		            </alepo-core:select>
		        </alepo-core:div>
		    </alepo-core:div>
		    
		    <alepo-core:div class="col-md-6 pb-2" dependson="serviceIdentifier">
		        <alepo-core:div class="row">
		            <label><alepo-core:message key="TIEREDTARIFFPOLICY_SERVICEIDETIFIER" dependson="serviceIdentifier"/></label>
		        </alepo-core:div>
		        <alepo-core:div class="row">
		            <input type="text" name="serviceIdentifier" maxlength="11" value="${tieredTariffPolicy.serviceIdentifier}" class="digits" maxlength="11" />
		        </alepo-core:div>
		    </alepo-core:div>
		    
		    <alepo-core:div class="col-md-6 pb-2" dependson="ratingGroupidentifier">
		        <alepo-core:div class="row">
		            <label><alepo-core:message key="TIEREDTARIFFPOLICY_RATINGIDENTIFIER" dependson="ratingGroupidentifier"/></label>
		        </alepo-core:div>
		        <alepo-core:div class="row">
		            <input type="text" name="ratingGroupidentifier"  maxlength="11"  value="${tieredTariffPolicy.ratingGroupidentifier}" class="digits" maxlength="11" />
		        </alepo-core:div>
		    </alepo-core:div>
		    
		     <alepo-core:div class="col-md-6 pb-2" dependson="usageAccumulator" id="usageAccumulatorDiv">
		        <alepo-core:div class="row">
		            <label><alepo-core:message key="TIEREDTARIFFPOLICY_USAGEACCUMULATOR" dependson="usageAccumulator"/></label>
		        </alepo-core:div>
		        <c:choose>
		            <c:when test="${recordId == 0}">
		                <alepo-core:div class="row">
		                    <select multiple="multiple" name="usageAccumulator" size="7" class="required usageAccumulator mulsel-ht-70"></select>
		                </alepo-core:div>
		            </c:when>
		            <c:otherwise>
		                <alepo-core:div class="row">
		                    <select multiple="multiple" name="usageAccumulator" id="usageAccumulator" size="7" class="required usageAccumulator mulsel-ht-70">	
		                        <% for (BankTypes obBankTypes : bankTypeList) {							
		                                if(tieredTariffPolicy.getServiceUnitType().contains("Volume")) {
		                                    if(obBankTypes.getServiceUnitType().contains("Volume") || obBankTypes.getServiceUnitType().equals("Money")) {
		                        %>
		                                        <option value="<%=obBankTypes.getBankTypeIndex()%>"><%=obBankTypes.getBankName()%></option>
		                        <%          } 
		                                } else {
		                                    if(obBankTypes.getServiceUnitType().equals(tieredTariffPolicy.getServiceUnitType()) || obBankTypes.getServiceUnitType().equals("Money")) {
		                        %>
		                                        <option value="<%=obBankTypes.getBankTypeIndex()%>"><%=obBankTypes.getBankName()%></option>
		                        <%          }	
		                                }
		                            }	%>								
		                    </select>
		                </alepo-core:div>
		            </c:otherwise>
		        </c:choose>	
		    </alepo-core:div>
		     
		    <alepo-core:div class="col-md-6 pb-2" style="display:none" dependson="isActive">
		        <alepo-core:div class="row pt-4">
		          	<c:choose>
		            	<c:when test="${recordId == 0}">
		                	    <input type="checkbox" name="isActive" class="" value="1" checked />
		            	</c:when>
		            	<c:otherwise>
		                    <input type="checkbox" id="isActive" class="" <%=(tieredTariffPolicy.getIsActive()==1)?"checked":"" %>  />
		                    <input type="hidden"	name="isActive" value="<%if(tieredTariffPolicy!=null){%><%=tieredTariffPolicy.getIsActive()%><%}else{%>0<%}%>" />		               
		            	</c:otherwise>
		        	</c:choose>
		        	 <label>
		            	<alepo-core:message key="IS_ACTIVE" dependson="isActive"/>
		            </label>
		        </alepo-core:div>
		    </alepo-core:div>
		    
		</alepo-core:div>
		
	
	<alepo-core:div class="actions alepo-card-footer mx-2">
		
	<%	if(recordId == 0L){ %>
		<alepo-core:submit id="save-button"  languageKey="SAVE" class="add-button" dependson="save-tieredtariffpolicy-button" onclick="setUsageAccumulatorvalue()" iconClass="fa-solid fa-floppy-disk btn-icon"/>
		<button type="button" id="reset-button" onclick="resetForm('alepo-tieredtariffpolicy-fm');"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
		</button>
	<%	} 
		else {%>
			<alepo-core:submit id="save-button"  languageKey="UPDATE" class="add-button" dependson="update-tieredtariffpolicy-button" onclick="setUsageAccumulatorvalue()" iconClass="fa-solid fa-floppy-disk btn-icon" />
		<%} %>
		<alepo-core:button class="cancel-button"  languageKey="CANCEL" onclick="navigateToListpage()" iconClass="fa-solid fa-xmark btn-outline-icon"/> 
	</alepo-core:div>
</form>
</alepo-core:div>


<alepo-core:div class="taglib-search-iterator">
	<alepo-core:div class="row">
		<alepo-core:div class="col-md-6 pb-2">
			<% if(recordId != 0L) { %>
                &nbsp;&nbsp;<label style="font-size:14px !important;"><alepo-core:message key="TIEREDTARIFFPOLICY_TIERED_TARRIF_NAME" />:&nbsp;<%=tieredTariffPolicy.getName()%></label>
            <% } else { %>
                &nbsp;&nbsp;<label style="font-size:14px !important;"><alepo-core:message key="TIEREDTARIFFPOLICY_TIERED_TARRIF_NAME" />:&nbsp;</label><label for="tieredTariffPolicy"></label>
            <% } %>
		</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>
	
	<alepo-core:div class="colapse-section">
		<jsp:include page="/tieredtariff/tieredtariff_list.jsp"></jsp:include>
	</alepo-core:div>
