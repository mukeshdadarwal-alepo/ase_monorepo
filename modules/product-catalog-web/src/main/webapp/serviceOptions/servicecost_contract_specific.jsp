

<%@include file="../init.jsp" %>


<%
	String serviceOptionIndex = request.getParameter("serviceOptionIndex");
	String serviceIndex = request.getParameter("serviceIndex");
	String serviceOptionName = request.getParameter("serviceOptionName");
	String recId = request.getParameter("recId");
	
	if(serviceOptionIndex == null){
		serviceOptionIndex = request.getParameter("recId");
	}
	
	PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	backURL.setParameter("mvcPath","/services/services_update360.jsp");
	backURL.setParameter("CMD", "update360");
	backURL.setWindowState(LiferayWindowState.NORMAL);
	backURL.setParameter("recId", String.valueOf(serviceIndex));

	List<Contract> contractList = ContractLocalServiceUtil.getContractsByServiceOptionPlan(new Long(serviceOptionIndex));
	Map<String, String> feesConfigurationMap = ConfUtil.getInstance().getKeyValues("[FeesConfiguration]", "admin.conf");
	String[] serviceOptionFeesArray = feesConfigurationMap.get("ServiceOptionsContractFees").split(",");
	List<String> feeList = Arrays.asList(serviceOptionFeesArray);
	List<FeesType> feeTypeListObj = FeesTypeLocalServiceUtil.getFeesTypes(0, FeesTypeLocalServiceUtil.getFeesTypesCount());
	List<FeesType> feeTypeList = new ArrayList<FeesType>();
	for(FeesType obj : feeTypeListObj)
	{
	    if(feeList.contains(obj.getName()))
	    {
	        feeTypeList.add(obj);
	    }
	}
	
	List<ServiceOptionContractFees> optionFeesList = ServiceOptionContractFeesLocalServiceUtil.findByServiceOption(new Long(serviceOptionIndex));
	Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
	String currencyName = currencySymbolMap.get("CurrencySymbol");
	
	boolean optionFeesListFlag = false;
	if(optionFeesList != null && !optionFeesList.isEmpty())
	{
	    optionFeesListFlag = true;
	}
	
	request.setAttribute("serviceOptionIndex", serviceOptionIndex);
	request.setAttribute("serviceOptionName", serviceOptionName);
%>
<style type="text/css">
	.feesFieldSet {
		padding: 5px;
		border: 1px solid #999999;
		margin-bottom:5px !important;
	}
</style>
<script src="${pageContext.request.contextPath}/js/service_helper.js?<%=new Date()%>"></script>
<input type="hidden" name="serviceOptionContractFeeJSON" id="serviceOptionContractFeeJSON" value="" />
<fieldset>
	<legend><label><alepo-core:message key="FEES"/></label></legend>
			<alepo-core:div class="taglib-search-iterator row px-4">
	
				<table class="taglib-search-iterator" style="width:70%">
					<tr>
						<th style="width:25px">&nbsp;</th>
						<th style="width:35px">&nbsp;</th>
						<th style="white-space:normal;width:320px;">
							<liferay-ui:message key="CONTRACT"/>
						</th>
						<th style="white-space:normal;width:320px;">
							<liferay-ui:message key="FEE_TYPE"/>
						</th>
						<th style="white-space:normal;">
							<liferay-ui:message key="AMOUNT"/>
						</th>
					</tr>
					<tr>
						<td colspan="5">
							<table>
								<tbody id="contractConfiguration">
								</tbody>
							</table>
						</td>
					</tr>
				</table>
				<br/>
			</alepo-core:div>
</fieldset>			
<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
<%	if(request.getParameter("mode") == null) { %>
		<alepo-core:submit id="contractfee-add" class="save-button" languageKey="SAVE"  iconClass="fa-solid fa-floppy-disk btn-icon" onclick="return validateOptionContractFee();" />
<%	} else {  %>		
		<alepo-core:submit id="contractfee-add" class="save-button" languageKey="UPDATE" iconClass="fa-solid fa-floppy-disk btn-icon" onclick="return validateOptionContractFee();" /> 
<%	}	%>	 
	<alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon"  onclick="Close()"/>
</alepo-core:div>
<script type="text/javascript">
	function Close()
	{
		location.href="<%=backURL.toString()%>";
	}
	
	jQuery(document).ready(function()
	{
		var optionFeesListFlag = '<%=optionFeesListFlag%>';
		if(optionFeesListFlag === 'true')
		{
			var contractCounter = parseInt('0'); 
			var feeTypeCounter = parseInt('0');
		<%
			long tempContractIndex = 0;
			long contractIndex, feeTypeIndex;
			double feeAmount;
			for(ServiceOptionContractFees feesObj : optionFeesList) 
			{
			    contractIndex = feesObj.getContractIndex();
	    	    feeTypeIndex = feesObj.getFeeTypeIndex();
	    	    feeAmount = feesObj.getFeeAmount();
	    	    if(tempContractIndex == contractIndex)
		    	{
		%>
					var buttonID = "#buttonAddNewFee-"+contractCounter+"-"+feeTypeCounter;
					var buttomElement = $(buttonID);
					var feeTypeIndex = '<%=feeTypeIndex%>';
					var feeAmount = '<%=feeAmount%>';
					addNewFeesRow(buttomElement, feeTypeIndex, feeAmount);
					feeTypeCounter++;
		<%		}
	    	    else
	    	    {
	   	%>
				   	var contractIndex = '<%=contractIndex%>';
					var feeTypeIndex = '<%=feeTypeIndex%>';
					var feeAmount = '<%=feeAmount%>';
					var tempContractIndex = '<%=tempContractIndex%>';
					if(tempContractIndex !== contractIndex)
					{
						feeTypeCounter = parseInt('0');
						feeTypeCounter++;
					}
					contractCounter++;
					addNewContract(this, contractIndex, feeTypeIndex, feeAmount);
	   	<%
	   				tempContractIndex = contractIndex;
	    	    } 
			}
		%>
		}
		else
		{
			addNewContract();	
		}
	});
	
	function onSuccessExecute(data)	
	{
		$(".save-button").hide();
		$(".update-button").hide();
	}
	
	function addNewContract(element, contractIndex, feeTypeIndex, feeAmount)
	{
		var children = parseInt($("#contractConfiguration").children().length) + 1;
		
		$("#contractConfiguration").
		append("<tr style='padding: 5px;' id='contractTR-" + children + "' class='serviceOptionContractFee'>" +
				"	<td valign='top'>" +
				"		<i class='fa-solid fa-circle-plus' id='buttonAddContract-" + children + "' name='addNewRow' onclick='addNewContract(this)'></i>"+
				"	</td>" +
				"	<td valign='top'>" +
				"       <i class='fa-solid fa-circle-minus' id='buttonRemoveContract-" + children + "' name='removerow' onclick='removeContractRow(this)'></i>"+
				"	</td>" +
				"	<td valign='top'>" +
				"		<select id='contract-" + children + "' class='contractType noRepeatContract form-control' style='width: 300px;'>" +
				"		</select>" +
				"	</td>" +
				"	<td valign='top' style='padding-top:0px;'>" +
				"		<table class='feesAmountTableData'>" +
				"			<tbody id='feesAmountTable-" + children + "-1'>" +
				"				<tr id='feeAmountTR-" + children + "-1' class='feesAmountTRData'>" +
				"					<td>" +
				"						<select id='feeType-" + children + "-1' class='feeType form-control' style='width: 300px;' >" +
				"						</select>" +
				"					</td>" +
                "                    <td>" +
                "                       <div class='input-group'>" +
                "                           <div class='input-group-prepend'>" +
                "                           <span class='input-group-text input-group-left'><span class='currencyName'></span></span>" +
                "                           </div>" +
                "                           <input type='text' value='0' id='feeAmount-" + children + "-1' class='feeAmount mx-0 prepend-left number form-control' style='width: 300px;'/>" +
                "                       </div>" +
                "                   </td>" +
				"					<td>" +
				"                       <i class='fa-solid fa-square-plus' id='buttonAddNewFee-" + children + "-1' name='addFeesRow' onclick='addNewFeesRow(this)'></i>"+
				"					</td>" +
				"					<td>" +
				"                       <i class='fa-solid fa-square-minus' id='buttonRemoveFee-" + children + "-1' name='removeFeesRow' onclick='removeNewFeesRow(this)'></i>"+
				"					</td>" +
				"				</tr>" +
				"			</tbody>" +
				"		</table>" +
				"	</td>" +
				"</tr>");
		var elementId = "#contract-" + children;
		$(elementId).append($("<option></option>").attr("value", "0"));
		<% if(contractList != null) {
			for(Contract obj : contractList) { %>
				var tempContractIndex = '<%=obj.getContractIndex()%>';
				if(contractIndex === tempContractIndex)
					$(elementId).append($("<option selected='selected'></option>").attr("value", '<%=obj.getContractIndex()%>').text('<%=obj.getName()%>'));
				else
					$(elementId).append($("<option></option>").attr("value", '<%=obj.getContractIndex()%>').text('<%=obj.getName()%>'));
		<% 	} } %>
		
		elementId = "#feeType-" + children + "-1";
		$(elementId).append($("<option></option>").attr("value", "0"));
		<% for(FeesType objFee : feeTypeList) { %>
				var tempFeesTypeIndex = '<%=objFee.getFeeTypeIndex()%>';
				
				if(tempFeesTypeIndex === feeTypeIndex)
					$(elementId).append($("<option selected='selected'></option>").attr("value", '<%=objFee.getFeeTypeIndex()%>').text('<%=objFee.getName()%>'));
				else
					$(elementId).append($("<option></option>").attr("value", '<%=objFee.getFeeTypeIndex()%>').text('<%=objFee.getName()%>'));
		<% } %>
		var buttonid = "#feeAmount-" + children + "-1";
		$(buttonid).val(feeAmount);
		var hidePreviousContractRemoveId = "buttonRemoveContract-" + (children - 1);
		$("#"+hidePreviousContractRemoveId).hide();
		selectCurrency();
	}
	
	function addNewFeesRow(element, feeTypeIndex, feeAmount)
	{
		var elementId = $(element).attr('id');
		var tableNo = elementId.split('-');
		var amountTable = tableNo[1];
		var feeAmountChildren = parseInt($("#feesAmountTable-"+amountTable+"-1").children().length) + 1;
		
		$("#feesAmountTable-"+amountTable+"-1").
		append("<tr id='feeAmountTR-" + amountTable + "-" + feeAmountChildren + "' class='feesAmountTRData'>" +
				"	<td>" +
				"		<select id='feeType-" + amountTable + "-" + feeAmountChildren + "' class='feeType form-control' style='width: 300px;' >" +
				"		</select>" +
				"	</td>" +
                "   <td>" +
                "     <div class='input-group'>" +
                "       <div class='input-group-prepend'>" +
                "         <span class='input-group-text input-group-left'><span class='currencyName'></span></span>" +
                "       </div>" +
                "       <input type='text' value='0' id='feeAmount-" + amountTable + "-" + feeAmountChildren + "' class='feeAmount mx-0 prepend-left number form-control' style='width: 300px;'/>" +
                "     </div>" +
                "   </td>" +
				"	<td>" +
				"       <i class='fa-solid fa-square-plus' id='buttonAddNewFee-" + amountTable + "-" + feeAmountChildren + "' name='addFeesRow' onclick='addNewFeesRow(this)'></i>"+
				"	</td>" +
				"	<td>" +
				"       <i class='fa-solid fa-square-minus' id='buttonRemoveFee-" + amountTable + "-" + feeAmountChildren + "' name='removeFeesRow' onclick='removeNewFeesRow(this)'></i>"+
				"	</td>" +
				"</tr>");
		var elementId = "#feeType-" + amountTable + "-" + feeAmountChildren;
		$(elementId).append($("<option></option>").attr("value", "0"));
		<% for(FeesType objFee : feeTypeList) { %>
				var tempFeesTypeIndex = '<%=objFee.getFeeTypeIndex()%>';
				
				if(tempFeesTypeIndex === feeTypeIndex)
					$(elementId).append($("<option selected='selected'></option>").attr("value", '<%=objFee.getFeeTypeIndex()%>').text('<%=objFee.getName()%>'));
				else
					$(elementId).append($("<option></option>").attr("value", '<%=objFee.getFeeTypeIndex()%>').text('<%=objFee.getName()%>'));
		<% } %>
		var buttonid = "#feeAmount-" + amountTable + "-" + feeAmountChildren;
		$(buttonid).val(feeAmount);
		var hidePreviousFeeRemoveId = "buttonRemoveFee-" + amountTable + "-" + (feeAmountChildren - 1);
		$("#"+hidePreviousFeeRemoveId).hide();
		selectCurrency();
	}
	
	function removeContractRow(element)
	{
		var contractChild = parseInt($("#contractConfiguration").children().length);
		if(contractChild == 1) 
		{
			alert("You can not remove this, because this is default setting.");
		}
		else
		{
			var elementId = $(element).attr('id');
			var tableNo = elementId.split('-');
			var contractTable = tableNo[1];
			var contractTRId = "contractTR-" + contractTable;
			var showPreviousContractRemoveId = "buttonRemoveContract-" + (contractTable - 1);
			$("#"+showPreviousContractRemoveId).show();
			$("#"+contractTRId).remove();
		}
	}
	
	function removeNewFeesRow(element)
	{
		var elementId = $(element).attr('id');
		var tableNo = elementId.split('-');
		var amountTable = tableNo[1];
		var feeRow = tableNo[2];
		var feeTRId = "feeAmountTR-" + amountTable + "-" + feeRow;
		
		var feesAmountTableChild =  parseInt($("#feesAmountTable-"+amountTable+"-1").children().length);
		if(feesAmountTableChild == 1)
		{
			alert("If you want to delete this, Please remove contract.");
		}
		else
		{
			var showPreviousFeeRemoveId = "buttonRemoveFee-" + amountTable + "-" + (feeRow - 1);
			$("#"+showPreviousFeeRemoveId).show();
			$("#"+feeTRId).remove();
		}
	}
	
	function validateOptionContractFee()
	{
		if(validateUniqueContract())
		{
			var items = document.getElementsByClassName("serviceOptionContractFee");
			var serviceContractJSON = {};
			serviceContractJSON = {"serviceOptionIndex": <%=serviceOptionIndex %>};
			serviceContractJSON["totalContract"]= items.length;
			var contractDataArray = [];
			for (var i = 0; i < items.length; i++)
			{
				var item = items[i];
				var contractDropDownVal = $(item).find(".contractType").val();
				if(contractDropDownVal  !== "" && typeof contractDropDownVal !== 'undefined')
				{
					contractDataArray.push(getContractJSON(item));
				}
			}
			serviceContractJSON["data"]= contractDataArray;
			$("#serviceOptionContractFeeJSON").val(JSON.stringify(serviceContractJSON));
			return true;
		}
		else
		{
			return false;
		}
	}
	
	function validateUniqueContract()
	{
		var flag = true;
		var selector = document.getElementsByClassName("noRepeatContract");
		var currentVal = [];
		var result = [];
		for(var j = 0; j < selector.length; j++)
		{
			currentVal.push($(selector[j]).val());
			var contractName = $(selector[j]).find(":selected").text();
			var trElement = $(selector[j]).parents("tr:first");
			var contractTypeElement = $(trElement).find(".contractType");
			var feeElement = $(trElement).find(".feeType");
			var currentFeeVal = [];
			var feeResult = [];
			if(contractName === "")
			{
				alert("Please select Cotract Type or Remove Contract Type configuration.");
				$(contractTypeElement).focus();
				flag = false;
				break;
			}
			for(var f = 0; f < feeElement.length; f++)
			{
				var feeElementVal = $(feeElement[f]).val();
				if(feeElementVal === '0')
				{
					alert("Please select Fee Type or Remove Fee Type configuration for '" + contractName + "' contract.");
					$(feeElement[f]).focus();
					flag = false;
					break;
				}
				else
				{
					currentFeeVal.push(feeElementVal);
				}
			}
			if(flag == false)
			{
				break;
			}
			$.each(currentFeeVal, function(i, e) {
				if ($.inArray(e, feeResult) == -1) feeResult.push(e);
			});
			if(feeResult.length != currentFeeVal.length)
			{
				alert("Configure Unique fee type for '" + contractName + "' contract.");
				flag = false;
				break;
			}
		}
		if(flag)
		{
			$.each(currentVal, function(i, e) {
				if ($.inArray(e, result) == -1) result.push(e);
			});
			if(result.length != currentVal.length)
			{
				alert("Duplicate entry for contract.");
				flag = false;
			}
		}
		return flag;
	}
	
	function getContractJSON(htmlelement)
	{
		var contractJSON = {};
		var contractDropDown = $(htmlelement).find(".contractType");
		contractJSON = {"contractName": $(contractDropDown).find('option:selected').text()};
		contractJSON["contractIndex"] = $(contractDropDown).val();
		var contractFeeDataArray = [];
		var feeItems = $(htmlelement).find(".feesAmountTRData");
		for(var j = 0; j < feeItems.length; j++)
		{
			var feeItem = feeItems[j];
			var feeTypeDropDownVal = $(feeItem).find(".feeType").val();
			if(feeTypeDropDownVal  !== "" && typeof feeTypeDropDownVal !== 'undefined')
			{
				contractFeeDataArray.push(getContractFeeJSON(feeItem));
			}
		}
		contractJSON["fees"]= contractFeeDataArray;
		return contractJSON;
	}
	
	function getContractFeeJSON(feeElement)
	{
		var feeType = $(feeElement).find(".feeType");
		var feeAmount = $(feeElement).find(".feeAmount");
		var feeJSON = {"feeTypeName" : $(feeType).find('option:selected').text()};
		feeJSON["feeTypeIndex"] = $(feeType).val();
		feeJSON["feeAmount"] = $(feeAmount).val();
		return feeJSON;
	}
</script>