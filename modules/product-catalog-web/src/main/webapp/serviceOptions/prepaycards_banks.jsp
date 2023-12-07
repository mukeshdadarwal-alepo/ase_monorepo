<%@page import="com.liferay.portal.SystemException"%>
<%@page import="com.alepo.product.ase.service.ServiceAllowanceLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ServiceAllowance"%>
<%@page import="com.alepo.product.ase.service.BankTypesLocalServiceUtil"%>

<%@page import="com.alepo.product.ase.model.ServiceOptions"%>
<%@page import="com.alepo.product.ase.service.ServiceOptionsLocalServiceUtil"%>
<jsp:directive.page import="com.alepo.product.ase.service.CustomQueryLocalServiceUtil" />
<jsp:directive.page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil" />
<jsp:directive.page import="com.alepo.utils.SqlQueriesUtil" />
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@include file="../init.jsp"%>
<jsp:include page="../js/banktypes.js.jsp"></jsp:include>

<%@page import="com.alepo.product.ase.model.BankTypes"%>
<%@page import="com.alepo.product.ase.model.RolloverPolicies"%>
<%
	List<Object> bankTypeList = null;
	List<ServiceAllowance> serviceOptionBanks=null;
	int rowcountvalue=0;
	List<String> serviceOpionBank=new ArrayList<String>();
	String serviceOptionIndex = request.getParameter("recId");
	List<Object> querysList=new ArrayList<Object>();
	
	if(serviceOptionIndex != null)
	{
	    try{
			String querys = SqlQueriesUtil.getInstance().getQuery("servicestransactions.list");
			querys= querys.replace("SELECT_CLAUSE", "SERVICEOPTIONINDEX,USERINDEX");
			String indexClause = "serviceOptionIndex="+serviceOptionIndex;
			querys = querys.replace("WHERE_CLAUSE", indexClause);
			querysList= CustomQueryLocalServiceUtil.queryResultSet(querys, 100);
			
   	   		serviceOptionBanks= ServiceAllowanceLocalServiceUtil.getServiceOptionBanks(Long.parseLong(serviceOptionIndex));
			request.setAttribute("serviceOptionBanks", serviceOptionBanks);
   	   		for(ServiceAllowance serviceBank: serviceOptionBanks)
   	   		{
   	   		     String banks=   serviceBank.getBankTypeIndex()+":"+ ((serviceBank.getIsUnlimited()) ? 1 : 0) +":"+ serviceBank.getCreditValue()+":"+serviceBank.getCreditLimit()+":"+serviceBank.getValidity() +":"+serviceBank.getRollOverRule()+":"+serviceBank.getRolloverpoliciesindex(); 
   	   		     serviceOpionBank.add(banks);
   	   		}
			rowcountvalue=serviceOptionBanks.size();
	    }catch(SystemException se ){
	        
	    }
	}
	
	%>
	<%
	DynamicQuery activeBankType = DynamicQueryFactoryUtil.forClass(BankTypes.class).add(PropertyFactoryUtil.forName("isActive").eq(GetterUtil.getInteger("1"))).add(PropertyFactoryUtil.forName("isExternalBank").ne(GetterUtil.getInteger("2")));
	bankTypeList = BankTypesLocalServiceUtil.dynamicQuery(activeBankType);
	
	Map<Long, Integer> bankTypeMap = new HashMap<Long, Integer>();
	for(Object bankType : bankTypeList) {
		BankTypes bankTypesObj = (BankTypes)bankType;
		bankTypeMap.put(bankTypesObj.getBankTypeIndex(), bankTypesObj.getBankCategory());
	}
	
	String queryString = SqlQueriesUtil.getInstance().getQuery("rolloverpolicies.list");
	queryString = queryString.replace("SELECT_CLAUSE", "bankcategory, rolloverpolicyindex, rolloverpolicyname");
	queryString = queryString.replace("WHERE_CLAUSE", "1=1");
	List<Object> rolloverpolicyList = CustomQueryLocalServiceUtil.queryResultSet(queryString, 100);
	Map<String, Map<String, String>> categoryRolloverPolicyMap = new HashMap<String, Map<String, String>>();
	for(Object rolloverPolicy : rolloverpolicyList){
        Object[] rp = (Object[])rolloverPolicy;
        String category = String.valueOf(rp[0]);
		String index = String.valueOf(rp[1]);
		String name = String.valueOf(rp[2]);
		Map<String, String> rolloverPolicyMap = null;
		if(categoryRolloverPolicyMap.containsKey(category)) {
			rolloverPolicyMap = categoryRolloverPolicyMap.get(category);
			if(!rolloverPolicyMap.containsKey(index)) {
				rolloverPolicyMap.put(index, name);
			}
		} else {
			rolloverPolicyMap = new HashMap<String, String>();
			rolloverPolicyMap.put(index, name);
		}
		categoryRolloverPolicyMap.put(category, rolloverPolicyMap);
    }
	request.setAttribute("categoryRolloverPolicyMap", categoryRolloverPolicyMap);
 
%>
<script src="${pageContext.request.contextPath}/html/js/service_helper.js?<%=new Date()%>"></script>

<script type="text/javascript">

	const bankTypeForCategory = [];
	
	function onChangeBankType(selectedClass, creditBank, creditLimitBank, bankValidity, rollOverRule, rolloverPolicy) 
	{
		verifyDataBankIsSelected();
		var selectedValue = "";
		var selectedText = "";
		var unitValue = [];
         
		selectedValue = $("."+selectedClass).val();
		selectedText = $("."+selectedClass+' :selected').text();
   
		$("#"+bankValidity).val("");
		if(selectedValue != 0) 
		{	
			unitValue = getCategoryUnitValue(selectedValue);		
			//$("label[for="+lblBankName+"]").html(unitValue[0]);
			$("#"+creditBank).val(unitValue[1]);
			$("#"+creditLimitBank).val(unitValue[1]);
			$("#"+rollOverRule).val(unitValue[1]);
			if(selectedText.indexOf('(External)') >= 0) {
				$("."+creditBank).attr("disabled", "disabled");
				$("#"+rollOverRule).attr("disabled", "disabled");
				$("#"+creditBank).attr("disabled", "disabled");
				$("#"+creditLimitBank).attr("disabled", "disabled");
				$("#"+bankValidity).attr("disabled", "disabled");
			} else {
				$("."+creditBank).attr("disabled", false);
				$("#"+rollOverRule).attr("disabled", false);
				$("#"+creditBank).attr("disabled", false);
				$("#"+creditLimitBank).attr("disabled", false);
				$("#"+bankValidity).attr("disabled", false);
			}
		}
		else {
			//$("label[for="+lblBankName+"]").html("");
			$("#"+rollOverRule).val("");
			$("#"+creditBank).val("");
			$("."+creditBank).removeAttr("checked");
			$("#"+creditLimitBank).val("");
		}	
		populateRPDropdownOnBankTypeChange(selectedClass, rolloverPolicy);
	}
	
	function populateRPDropdownOnBankTypeChange(selectedClass, rolloverPolicy) {
		var bankTypeIndex = document.getElementById(selectedClass).value;
		const bankCategoryArray = [];
		const categoryArray = [];
		<%
			for(Long bankIndex : bankTypeMap.keySet()) {
				Integer bankTypeIndex = bankTypeMap.get(bankIndex);
				%>bankCategoryArray[<%=bankIndex%>] = "<%=bankTypeIndex%>";<%
			}
			for(String category : categoryRolloverPolicyMap.keySet()) {
				%>var rolloverPolicyArray = [];<%
				Map<String, String> rolloverPolicyMap = categoryRolloverPolicyMap.get(category);
				for(String rolloverPolicyIndex : rolloverPolicyMap.keySet()) {
					String rolloverPolicyName = rolloverPolicyMap.get(rolloverPolicyIndex);
					%>rolloverPolicyArray[<%=rolloverPolicyIndex%>] = "<%=rolloverPolicyName%>";<%
				}
				%>categoryArray[<%=category%>] = rolloverPolicyArray;<%
			}
		%>
		var bankCategory = bankCategoryArray[bankTypeIndex];
		var rolloverPolicyArrays = categoryArray[bankCategory];
		var select = document.getElementById(rolloverPolicy);
		var i, L = select.options.length - 1;
		for(i = L; i >= 0; i--) {
			select.remove(i);
		}
		var edefault = document.createElement("option");
		edefault.textContent = "--NONE--";
		edefault.value = "0";
		select.appendChild(edefault);
		if(rolloverPolicyArrays != undefined) {
			rolloverPolicyArrays.forEach(populateRolloverPolicy, rolloverPolicy);
		}
	}
	
	function populateRolloverPolicy(value, index, array) {
		var select = document.getElementById(this.valueOf());
		var el = document.createElement("option");
		el.textContent = value;
		el.value = index;
		select.appendChild(el);
	}
	
	function populateRolloverPolicyIndexFromDB() {
		<%
			for(int itt=0; itt<serviceOpionBank.size(); itt++) {
				int htmlId = itt+1;
				%>populateRPDropdownOnBankTypeChange("bankType"+<%=htmlId%>,"rolloverpoliciesindex"+<%=htmlId%>);<%
				String rolloverPolictIndex = serviceOpionBank.get(itt).split(":")[6];
				%>document.getElementById("rolloverpoliciesindex"+<%=htmlId%>).value = <%=rolloverPolictIndex%>;<%
			}
		%>
	}
	
	function verifyDataBankIsSelected() {
		
		var bankType1 = $('#bankType1').val();
		var key1 = getCategoryKey(bankType1);
		
		var bankType2 = $('#bankType2').val();
		var key2 = getCategoryKey(bankType2);
		
		var bankType3 = $('#bankType3').val();
		var key3 = getCategoryKey(bankType3);
		
		var bankType4 = $('#bankType4').val();
		var key4 = getCategoryKey(bankType4);
		
		var bankType5 = $('#bankType5').val();
		var key5 = getCategoryKey(bankType5);
		
		var bankType6 = $('#bankType6').val();
		var key6 = getCategoryKey(bankType6);
	
	
		if (key1 == 3 || key2 == 3 || key3 == 3 || key4 == 3 || key5 == 3 || key6 == 3) {
			enableAutoTopUpCheckBox(true);
		} else {
			enableAutoTopUpCheckBox(false);
		}
	}

	function getCategoryUnitValue(selectedCategoryValue) 
	{
		var categoryKey = "";
		var categoryValue = "";
		
		var unitValueArray = [];
		categoryKey = getCategoryKey(selectedCategoryValue);
		categoryValue = getCategoryValue(categoryKey);
		unitValueArray = getBankTypeUnitAndValue(categoryValue);

		return unitValueArray;
	}
	
	function getBankTypeLabelIWithUnit(bankTypeIndex, bankTypeName) 
	{
		var bankTypeNameLabel = bankTypeName;
		var unitValueArray = "";
		if(bankTypeIndex != '0') 
		{
			unitValueArray = getCategoryUnitValue(bankTypeIndex)[0];
		}

		bankTypeNameLabel = bankTypeNameLabel + " " + unitValueArray;
		return bankTypeNameLabel;
	}
	
	function chkUnlimited(bankName,creditLimitBank, rolloverRule)
	{
		
		if($('input:checkbox[name='+bankName+']').is(':checked'))
		{
			$('#' + bankName).attr("disabled", "disabled");
			$('#' + rolloverRule).attr("disabled", "disabled"); 
			$('#' + bankName).val('');
			$('#' + rolloverRule).val('');
			$('#' +creditLimitBank).val('');
			
		}
		else
		{
			$('#' + bankName).attr('disabled',false);
			$('#' + bankName).val('');
			$('#' + rolloverRule).attr('disabled',false);
			$('#' + rolloverRule).val('');
			$('#' +creditLimitBank).val('');
			$('#' + creditLimitBank).attr('disabled',false);
			
		}		
	}
	
	function upDateServiceBnak() 
	{		
		var selectedValue = "";
		var creditValue = parseFloat("0");
		var creditLimit =  parseFloat("0");
		var categoryValue = "";
		var categoryKey = "";
		var bankArray = [];
		var bankValidity = "";
		var bankValidityValue = "";
		var unitValue = [];
		var chkUnlimited = "";
		var rollOverValue = "";
		var rollOverValueArray = [];
		var selectedText = "";
		
		for(var j = 1; j <=<%=rowcountvalue%>; j++) 
		{
			selectedValue = "";
			creditValue = parseFloat("0");
			creditLimit =  parseFloat("0");
			bankValidity = "";
			bankValidityValue = "";
			selectedText = "";
			
			var bankValue = $("#bank"+j).val();
			if(bankValue.length > 0) 
			{
				
				bankArray = bankValue.split(":");				
				selectedValue = bankArray[0];
				//code added to check credit value. if credit value is o the check box will be shown chekced.
				chkUnlimited = bankArray[1];
				
				if(bankArray.length > 1) 
				{
					creditValue = parseFloat(bankArray[2]);
					creditLimit = parseFloat(bankArray[3]);
				}
				if(bankArray.length > 3 ) 
				{
					bankValidity = bankArray[4];
					if(bankValidity != undefined)
					{
						bankValidityValue = convertSecondToDdHhMm(bankValidity);						
					}
					else
					{
						bankValidityValue = "";						
					}
				}
				rollOverValue = bankArray[5];
				if(!rollOverValue){
					rollOverValue = "[0]";  
				}
				
				rollOverValueArray = rollOverValue.split("[");		
				rollOverValue = rollOverValueArray[1];
				rollOverValueArray = rollOverValue.split("]");			
				$("#bankType"+j).val(selectedValue);
				//$("label[for=lblBankName"+j+"]").html("");
				$("#creditBank"+j).val("");
				$("#creditLimitBank"+j).val("");
				$("#bankValidity"+j).val("");
				if(bankArray.length > 1) 
				{
				  			 
					categoryKey = getCategoryKey(selectedValue);
					categoryValue = getCategoryValue(categoryKey);
					if (categoryKey == 3)
					{
						enableAutoTopUpCheckBox(true);
					}
					creditValue = convertSmallUnitToBigUnit(categoryValue, creditValue);
					if(rollOverValueArray[0].toLocaleLowerCase() == 'all'){
						rollOverValue =  rollOverValueArray[0];
					}else{
						rollOverValue =  convertSmallUnitToBigUnit(categoryValue, rollOverValueArray[0]);
					}
					
					unitValue = getCategoryUnitValue(selectedValue);
					//$("label[for=lblBankName"+j+"]").html(unitValue[0]);
					$("#creditBank"+j).val(creditValue);
					$("#rollOverRule"+j).val(rollOverValue);
					creditLimit = convertSmallUnitToBigUnit(categoryValue, creditLimit);
					$("#creditLimitBank"+j).val(creditLimit);
					$("#bankValidity"+j).val(bankValidityValue);
				}
				
				selectedText = $("#bankType"+j+':selected').text();	
				if(selectedText.indexOf('(External)') >= 0) {
					$(".creditBank"+j).attr("disabled", "disabled");
					$("#rollOverRule"+j).attr("disabled", "disabled");
					$("#creditBank"+j).attr("disabled", "disabled");
					$("#creditLimitBank"+j).attr("disabled", "disabled");
					$("#bankValidity"+j).attr("disabled", "disabled");
				} else {
					$(".creditBank"+j).attr("disabled", false);
					$("#rollOverRule"+j).attr("disabled", false);
					$("#creditBank"+j).attr("disabled", false);
					$("#creditLimitBank"+j).attr("disabled", false);
					$("#bankValidity"+j).attr("disabled", false);
				}
				
				if(chkUnlimited == 1)
				{
					$('input:checkbox[name=creditBank'+j+']').attr('checked', true);
					$('#creditBank'+j).attr("disabled", "disabled"); 
					$('#creditBank'+j).val('');
					$("#creditLimitBank"+j).val("");
					$('#rollOverRule'+j).attr("disabled", "disabled"); 
					$('#rollOverRule'+j).val('');
					$('#creditLimitBank'+j).attr("disabled", "disabled");
				}
			}
		}		
	}
	
	// Load Drop down with Label and Unit in Option Label
	jQuery(document).ready(function()
	{
		var bankTypeNewLabel = "";
		upDateServiceBnak();
		
		for(var i = 1; i <=6; i++) 
		{			
			$("#bankType"+i+">option").each(function() 
			{
				bankTypeNewLabel = "";
				bankTypeNewLabel = getBankTypeLabelIWithUnit($(this).val(), $(this).text())
				$(this).text(bankTypeNewLabel);
			});
		}
		if(<%=rowcountvalue%> > 6){
			for(var i = 7; i <=<%=rowcountvalue%>; i++) 
		{			
			$("#bankType"+i+">option").each(function() 
			{
				bankTypeNewLabel = "";
				bankTypeNewLabel = getBankTypeLabelIWithUnit($(this).val(), $(this).text())
				$(this).text(bankTypeNewLabel);
			});
		}
		}
		populateRolloverPolicyIndexFromDB();
		if(<%=querysList.size()%>>0){
			if(<%=rowcountvalue%> >= 6){
			for(var i = 1; i <=<%=rowcountvalue%>; i++) {
				$('#bankType'+i).attr("disabled", true);
				$(".creditBank"+i).attr('disabled', true);
				$('#creditBank'+i).attr('readonly', true);
				$('#creditLimitBank'+i).attr("readonly", true);
				$('#bankValidity'+i).attr("readonly", true);
				$('#rolloverpoliciesindex'+i).attr("disabled", true);
				}
			}
			else {
				for(var i = 1; i <=6; i++) {
				$('#bankType'+i).attr("disabled", true);
				$(".creditBank"+i).attr('disabled', true);
				$('#creditBank'+i).attr('readonly', true);
				$('#creditLimitBank'+i).attr("readonly", true);
				$('#bankValidity'+i).attr("readonly", true);
				$('#rolloverpoliciesindex'+i).attr("disabled", true);
				}
			}
		}
	});
	
	
	function addNewRow(){
		if(<%=querysList.size()%> == 0){
		var currentRow=$("#tableBankOperations tr").length;		
		var rowTemplate = "<tr>"
							+"<td><select id='bankType"+currentRow+"' onchange=onChangeBankType('bankType"+currentRow+"','creditBank"+currentRow+"','creditLimitBank"+currentRow+"','bankValidity"+currentRow+"','rollOverRule"+currentRow+"','rolloverpoliciesindex"+currentRow+"'); class='bankType"+currentRow+" noRepeatValue' style='width: 150px;'><option value='0' selected='selected'></option>"+"<% BankTypes bankTypesObj1 = null;for(Object obj : bankTypeList) { String bankName = "";bankTypesObj1 = (BankTypes)obj;if(bankTypesObj1.getIsExternalBank() == 1) {bankName = bankTypesObj1.getBankName() + " (External)";} else {bankName = bankTypesObj1.getBankName();}%><option value='"+"<%=bankTypesObj1.getBankTypeIndex() %>'><%=bankName %></option>"+"<% 	} %></select></td>"
							+"<td align='center'><input type='checkbox' name='creditBank"+currentRow+"' onclick=chkUnlimited('creditBank"+currentRow+"','creditLimitBank"+currentRow+"','rollOverRule"+currentRow+"'); class='creditBank"+currentRow+"' /></td>"
							+"<td><input type='text' size='5' style='width: 100px;' class='numberandcolon'  id='creditBank"+currentRow+"' name='creditBank"+currentRow+"'/></td>"
							+"<td id='creditLimitBankTd"+currentRow+"'><input type='text' size='5'  style='width: 100px;'class='numberandcolon' maxchars='15' id='creditLimitBank"+currentRow+"' name='creditLimitBank"+currentRow+"'/></td>"
							+"<td><input type='text' size='5' style='width: 100px;' class='numberandcolon' maxchars='10' id='bankValidity"+currentRow+"' name='bankValidity"+currentRow+"'/></td>"
							+"<td><input type='hidden' style='width: 100px;' size='10' class='numberStringandcolon' maxchars='250'  id='rollOverRule"+currentRow+"' name='rollOverRule"+currentRow+"' value='0'/><select style='width: 107px;' id='rolloverpoliciesindex"+currentRow+"' name='rolloverpoliciesindex"+currentRow+"'><option value='0'>--NONE--</option></select> </td>"
							+"<td><input type='hidden' name='bank"+currentRow+"' class='bank"+currentRow+"'id='bank"+currentRow+"'/></td>"
							+"<td><img src='/wintersky-theme/images/ase/plus.png' onclick='addNewRow()'></td>"
							+"<td><img src='/wintersky-theme/images/ase/minus.png' onclick='deleteNewRow(this)'></td>"
							+"</tr>";
							
							
		$('#tableBankOperations').append(rowTemplate);		
				$("#bankType"+currentRow+">option").each(function() 
				{
					bankTypeNewLabel = "";
					bankTypeNewLabel = getBankTypeLabelIWithUnit($(this).val(), $(this).text())
					$(this).text(bankTypeNewLabel);
				});
			}
		currentRow++;			
		}
			
	function deleteNewRow(row){
			var currentRows=$("#tableBankOperations tr").length;			
			if((currentRows-1 > <%=rowcountvalue%>) || <%=querysList.size()%>==0){
			var d = row.parentNode.parentNode.rowIndex;
			document.getElementById('tableBankOperations').deleteRow(d);
		
		}
	}
		
	function can_not_deleteNewRow(){
		alert("You cannot remove this, because this is default setting");
				
		}
  
</script>
<fieldset class="ui-accordion-header" style="padding-bottom: 5px">
	<legend>
		<liferay-ui:message key="SERVICE_ALLOWANCES" /></legend>
	<table id="tableBankOperations" width="80%">
		<tr>
			<td style="font-weight: bold">
				<liferay-ui:message key="BANK_NAME" />
			</td>
			<td style="font-weight: bold;white-space:normal" >
				<liferay-ui:message key="UNLIMITED" />
				<liferay-ui:icon-help message="Make an allowance unlimited" />
			</td>
			
			<td style="font-weight: bold; white-space: normal ">
				<liferay-ui:message key="VALUE_TO_CREDIT" />
			</td>
			<td id="creditLimitBankColumn" style="font-weight: bold; white-space: normal">
				<liferay-ui:message key="BANK_CREDIT_LIMIT" />
			</td>
			<td style="font-weight: bold; width: 100px; white-space: normal">
				<liferay-ui:message key="BANK_VALIDITY" />
			</td >
			<td style="font-weight: bold; width: 100px; white-space: normal">
				<liferay-ui:message key="ROLLOVER_POLICY" />
			</td >
		</tr>
		<tr>
			<td>
				<select id="bankType1"	onchange="onChangeBankType('bankType1', 'creditBank1', 'creditLimitBank1', 'bankValidity1', 'rollOverRule1', 'rolloverpoliciesindex1');"
					class="bankType1 noRepeatValue" style="width: 150px;">
					<option value="0" selected="selected"></option>
				<%	String bankName = "";
					BankTypes bankTypesObj = null;
					for(Object obj : bankTypeList) {
						bankName = "";
						bankTypesObj = (BankTypes)obj;
						if(bankTypesObj.getIsExternalBank() == 1) {
					    	bankName = bankTypesObj.getBankName() + " (External)";
						} else {
							bankName = bankTypesObj.getBankName();
						}
				%>
						<option value="<%=bankTypesObj.getBankTypeIndex() %>"><%=bankName %></option>
				<%	} %>
				</select>
			</td>
			<td align="center">
				<input type="checkbox" name="creditBank1" onclick="chkUnlimited('creditBank1','creditLimitBank1','rollOverRule1');" class="creditBank1"/>
			</td>
			<td>
				<input type="text" style="width: 100px;" class="numberandcolon"   size="5" id="creditBank1" name="creditBank1"/>
			</td>
			<td id="creditLimitBankTd1">
				<input type="text" style="width: 100px;" size="5" class="numberandcolon" maxchars="15" id="creditLimitBank1" name="creditLimitBank1"/>
			</td>
			<td>
				<input type="text" style="width: 100px;" size="5" class="numberandcolon" maxchars="10" id="bankValidity1" name="bankValidity1"/>
			</td>
			<td>
				<input type="hidden" style="width: 100px;" size="10" class="numberStringandcolon" maxchars="250"  id="rollOverRule1" name="rollOverRule1" value="0"/>
				<select style="width: 107px;" id="rolloverpoliciesindex1" name="rolloverpoliciesindex1">
					<option value="0">--NONE--</option>
				</select> 
			</td>
			<td>
				 <input type="hidden" name="bank1" class="bank1"
					id="bank1" value="<%=serviceOpionBank.size() >=1 ? serviceOpionBank.get(0) :""%>" />
			</td>
		</tr>
		<tr>
			<td>
				<select id="bankType2" onchange="onChangeBankType('bankType2', 'creditBank2', 'creditLimitBank2', 'bankValidity2', 'rollOverRule2', 'rolloverpoliciesindex2');"
					class="bankType2 noRepeatValue" style="width: 150px;">
					<option value="0" selected="selected"></option>
				<%	bankTypesObj = null;
					for(Object obj : bankTypeList) {
						bankName = "";
						bankTypesObj = (BankTypes)obj;
						if(bankTypesObj.getIsExternalBank() == 1) {
							bankName = bankTypesObj.getBankName() + " (External)";
						} else {
						    bankName = bankTypesObj.getBankName();
						}
				%>
						<option value="<%=bankTypesObj.getBankTypeIndex() %>"><%=bankName %></option>
				<%	} %>
				</select>
			</td>
			<td align="center">
				<input type="checkbox" name="creditBank2"
					onclick="chkUnlimited('creditBank2','creditLimitBank2','rollOverRule2')"  class="creditBank2" />
			</td>
			<td>
				<input type="text" style="width: 100px;" size="5" class="numberandcolon"  id="creditBank2"  name="creditBank2"/>
			</td>
			<td id="creditLimitBankTd2">
				<input type="text" style="width: 100px;" size="5" class="numberandcolon" maxchars="15" id="creditLimitBank2" name="creditBank2"/>
			</td>
			<td>
				<input type="text" style="width: 100px;" size="5" class="numberandcolon" maxchars="10" id="bankValidity2" name="bankValidity2"/>
			</td>
			<td>
				<input type="hidden" style="width: 100px;" size="10" class="numberStringandcolon" maxchars="250"  id="rollOverRule2" name="rollOverRule2" value="0"/>
				<select style="width: 107px;" id="rolloverpoliciesindex2" name="rolloverpoliciesindex2">
					<option value="0">--NONE--</option>
				</select> 
			</td>
			<td>
				<input type="hidden" name="bank2" class="bank2"
					id="bank2" value="<%=serviceOpionBank.size() >=2 ? serviceOpionBank.get(1) :""%>" /> 
			</td>
		</tr>
		<tr>
			<td>
				<select id="bankType3" onchange="onChangeBankType('bankType3', 'creditBank3', 'creditLimitBank3', 'bankValidity3', 'rollOverRule3','rolloverpoliciesindex3');"
					class="bankType3 noRepeatValue" style="width: 150px;">
					<option value="0" selected="selected"></option>
				<%	bankTypesObj = null;
					for(Object obj : bankTypeList) {
						bankName = "";
						bankTypesObj = (BankTypes)obj;
						if(bankTypesObj.getIsExternalBank() == 1) {
							bankName = bankTypesObj.getBankName() + " (External)";
						} else {
						    bankName = bankTypesObj.getBankName();
						}
				%>
						<option value="<%=bankTypesObj.getBankTypeIndex() %>"><%=bankName %></option>
				<%	} %>
				</select>
			</td>
			<td align="center">
				<input type="checkbox" name="creditBank3"
					onclick="chkUnlimited('creditBank3','creditLimitBank3','rollOverRule3')"  class="creditBank3"  />
			</td>
			<td>
				<input type="text" style="width: 100px;" size="5" class="numberandcolon"  id="creditBank3" name="creditBank3" />
			</td>
			<td id="creditLimitBankTd3">
				<input type="text" style="width: 100px;" size="5" class="numberandcolon" maxchars="15" id="creditLimitBank3" name="creditLimitBank3" />
			</td>
			<td>
				<input type="text" style="width: 100px;" size="5" class="numberandcolon" maxchars="10" id="bankValidity3" name="bankValidity3"/>
			</td>
			<td>
				<input type="hidden" style="width: 100px;" size="10" class="numberStringandcolon" maxchars="250"  id="rollOverRule3" name="rollOverRule3" value="0"/>
				<select style="width: 107px;" id="rolloverpoliciesindex3" name="rolloverpoliciesindex3">
					<option value="0">--NONE--</option>
				</select> 
			</td>
			<td>
				 <input type="hidden" name="bank3" class="bank3"
					id="bank3" value="<%=serviceOpionBank.size()>=3 ? serviceOpionBank.get(2) :""%>" /> 
			</td>
		</tr>
		<tr>
			<td>
				<select id="bankType4" onchange="onChangeBankType('bankType4', 'creditBank4', 'creditLimitBank4', 'bankValidity4', 'rollOverRule4','rolloverpoliciesindex4');"
					class="bankType4 noRepeatValue" style="width: 150px;">
					<option value="0" selected="selected"></option>
				<%	bankTypesObj = null;
					for(Object obj : bankTypeList) {
						bankName = "";
						bankTypesObj = (BankTypes)obj;
						if(bankTypesObj.getIsExternalBank() == 1) {
							bankName = bankTypesObj.getBankName() + " (External)";
						} else {
						    bankName = bankTypesObj.getBankName();
						}
				%>
						<option value="<%=bankTypesObj.getBankTypeIndex() %>"><%=bankName %></option>
				<%	} %>
				</select>
			</td>
			<td align="center">
				<input type="checkbox" name="creditBank4"
					onclick="chkUnlimited('creditBank4','creditLimitBank4','rollOverRule4')" class="creditBank4" />
			</td>
			<td>
				<input type="text" style="width: 100px;" size="5" class="numberandcolon"  id="creditBank4"  name="creditBank4"/>
			</td>
			<td id="creditLimitBankTd4">
				<input type="text" style="width: 100px;" size="5" class="numberandcolon" maxchars="15" id="creditLimitBank4" name="creditLimitBank4" />
			</td>
			<td>
				<input type="text" style="width: 100px;" size="5" class="numberandcolon" maxchars="10" id="bankValidity4" name="bankValidity4"/>
			</td>
			<td>
				<input type="hidden" style="width: 100px;" size="10" class="numberStringandcolon" maxchars="250"  id="rollOverRule4" name="rollOverRule4" value="0"/>
				<select style="width: 107px;" id="rolloverpoliciesindex4" name="rolloverpoliciesindex4">
					<option value="0">--NONE--</option>
				</select> 
			</td>
			<td>
				 <input type="hidden" name="bank4" class="bank4"
					id="bank4" value="<%=serviceOpionBank.size() >= 4 ? serviceOpionBank.get(3) :""%>" />
			</td>
		</tr>
	 <tr>
			<td>
				<select id="bankType5" onchange="onChangeBankType('bankType5', 'creditBank5', 'creditLimitBank5', 'bankValidity5', 'rollOverRule5','rolloverpoliciesindex5');"
					class="bankType5 noRepeatValue" style="width: 150px;">
					<option value="0" selected="selected"></option>
				<%	bankTypesObj = null;
					for(Object obj : bankTypeList) {
						bankName = "";
						bankTypesObj = (BankTypes)obj;
						if(bankTypesObj.getIsExternalBank() == 1) {
							bankName = bankTypesObj.getBankName() + " (External)";
						} else {
						    bankName = bankTypesObj.getBankName();
						}   
				%>
						<option value="<%=bankTypesObj.getBankTypeIndex() %>"><%=bankName %></option>
				<%	} %>
				</select>
			</td>
			<td align="center">
				<input type="checkbox" name="creditBank5" onclick="chkUnlimited('creditBank5','creditLimitBank5','rollOverRule5')" class="creditBank5" />
			</td>
			<td>
				<input type="text" size="5" style="width: 100px;" class="numberandcolon"  id="creditBank5" name="creditBank5" />
			</td>
			<td id="creditLimitBankTd5">
				<input type="text" size="5" style="width: 100px;" class="numberandcolon" maxchars="15" id="creditLimitBank5"  name="creditLimitBank5"/>
			</td>
			<td>
				<input type="text" size="5" style="width: 100px;" class="numberandcolon" maxchars="10" id="bankValidity5" name="bankValidity5"/>
			</td>	
			<td>
				<input type="hidden" style="width: 100px;" size="10" class="numberStringandcolon" maxchars="250"  id="rollOverRule5" name="rollOverRule5" value="0"/>
				<select style="width: 107px;" id="rolloverpoliciesindex5" name="rolloverpoliciesindex5">
					<option value="0">--NONE--</option>
				</select> 
			</td>
			<td>
				 <input type="hidden" name="bank5" class="bank5"
					id="bank5" value="<%=serviceOpionBank.size() >= 5 ? serviceOpionBank.get(4) :""%>" />
			</td>	
		</tr>
		 <tr>
			<td>
				<select id="bankType6" onchange="onChangeBankType('bankType6', 'creditBank6', 'creditLimitBank6', 'bankValidity6','rollOverRule6','rolloverpoliciesindex6');"
					class="bankType6 noRepeatValue" style="width: 150px;">
					<option value="0" selected="selected"></option>
				<%	bankTypesObj = null;
					for(Object obj : bankTypeList) {
						bankName = "";
						bankTypesObj = (BankTypes)obj;
						if(bankTypesObj.getIsExternalBank() == 1) {
							bankName = bankTypesObj.getBankName() + " (External)";
						} else {
						    bankName = bankTypesObj.getBankName();
						}
				%>
						<option value="<%=bankTypesObj.getBankTypeIndex() %>"><%=bankName %></option>
				<% 	} %>
				</select>
			</td>
			<td align="center">
				<input type="checkbox" name="creditBank6" onclick="chkUnlimited('creditBank6','creditLimitBank6', 'rollOverRule6')" class="creditBank6" />
			</td>
			<td>
				<input type="text" size="5" style="width: 100px;" class="numberandcolon"  id="creditBank6" name="creditBank6"/>
			</td>
			<td id="creditLimitBankTd6">
				<input type="text" size="5"  style="width: 100px;"class="numberandcolon" maxchars="15" id="creditLimitBank6" name="creditLimitBank6"/>
			</td>
			<td>
				<input type="text" size="5" style="width: 100px;" class="numberandcolon" maxchars="10" id="bankValidity6" name="bankValidity6"/>
			</td>
			<td>
				<input type="hidden" style="width: 100px;" size="10" class="numberStringandcolon" maxchars="250"  id="rollOverRule6" name="rollOverRule6" value="0"/>
				<select style="width: 107px;" id="rolloverpoliciesindex6" name="rolloverpoliciesindex6">
					<option value="0">--NONE--</option>
				</select> 
			</td>
			<td>
				 <input type="hidden" name="bank6" class="bank6"
					id="bank6" value="<%=serviceOpionBank.size() >= 6 ? serviceOpionBank.get(5) :""%>" />
			</td>
			<td>
			<img src="/wintersky-theme/images/ase/plus.png" onclick="addNewRow()"></td>
			<td>
			<img src="/wintersky-theme/images/ase/minus.png" onclick="can_not_deleteNewRow();">
			</td>
		</tr>	
<% for(int i=7;i<=rowcountvalue;i++){
	%>	 <tr>
			<td>
				<select id="bankType<%=i%>" onchange="onChangeBankType('bankType<%=i%>', 'creditBank<%=i%>', 'creditLimitBank<%=i%>', 'bankValidity<%=i%>','rollOverRule<%=i%>','rolloverpoliciesindex<%=i%>');"
					class="bankType<%=i%> noRepeatValue" style="width: 150px;">
					<option value="0" selected="selected"></option>
				<%	bankTypesObj = null;
					for(Object obj : bankTypeList) {
						bankName = "";
						bankTypesObj = (BankTypes)obj;
						if(bankTypesObj.getIsExternalBank() == 1) {
							bankName = bankTypesObj.getBankName() + " (External)";
						} else {
						    bankName = bankTypesObj.getBankName();
						}
				%>
						<option value="<%=bankTypesObj.getBankTypeIndex() %>"><%=bankName %></option>
				<% 	} %>
				</select>
			</td>
			<td align="center">
				<input type="checkbox" name="creditBank<%=i%>" onclick="chkUnlimited('creditBank<%=i%>','creditLimitBank<%=i%>', 'rollOverRule<%=i%>')" class="creditBank<%=i%>" />
			</td>
			<td>
				<input type="text" size="5" style="width: 100px;" class="numberandcolon"  id="creditBank<%=i%>" name="creditBank<%=i%>"/>
			</td>
			<td id="creditLimitBankTd<%=i%>">
				<input type="text" size="5"  style="width: 100px;"class="numberandcolon" maxchars="15" id="creditLimitBank<%=i%>" name="creditLimitBank<%=i%>"/>
			</td>
			<td>
				<input type="text" size="5" style="width: 100px;" class="numberandcolon" maxchars="10" id="bankValidity<%=i%>" name="bankValidity<%=i%>"/>
			</td>
			<td>
				<input type="hidden" style="width: 100px;" size="10" class="numberStringandcolon" maxchars="250"  id="rollOverRule<%=i%>" name="rollOverRule<%=i%>" value="0"/>
				<select style="width: 107px;" id="rolloverpoliciesindex<%=i%>" name="rolloverpoliciesindex<%=i%>">
					<option value="0">--NONE--</option>
				</select> 
			</td>
			<td>
				 <input type="hidden" name="bank<%=i%>" class="bank<%=i%>"
					id="bank<%=i%>" value="<%=serviceOpionBank.size() >= i ? serviceOpionBank.get(i-1) :""%>" />
			</td>
			<td>
			<img src="/wintersky-theme/images/ase/plus.png" onclick="addNewRow()"></td>
			<td>
			<img src="/wintersky-theme/images/ase/minus.png" onclick="deleteNewRow(this);">
			</td>
		</tr>	
<% };%>		
	</table>
</fieldset>
	