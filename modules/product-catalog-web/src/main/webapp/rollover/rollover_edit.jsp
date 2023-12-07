<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil" />
<jsp:directive.page import="com.alepo.product.ase.service.CustomQueryLocalServiceUtil" />
<jsp:directive.page import="com.alepo.utils.SqlQueriesUtil" />
<jsp:include page="../js/banktypes.js.jsp"></jsp:include>
<%@include file="../init.jsp"%>

<%
	Map<String, String> bankCategoryMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "BankCategory");
	request.setAttribute("bankCategoryMap", bankCategoryMap);
	
	String queryString = SqlQueriesUtil.getInstance().getQuery("BANKTYPES.LIST");
	queryString=queryString.replace("SELECT_CLAUSE", "BANKTYPEINDEX,BANKNAME,BANKCATEGORY");
	queryString=queryString.replace("WHERE_CLAUSE", "ISACTIVE=1");
	List<Object> bankTypeList = CustomQueryLocalServiceUtil.queryResultSet(queryString, 100);
	Map<String, Map<String, String>> categoryBankTypeMap = new HashMap<String, Map<String, String>>();
	for(Object bankType : bankTypeList){
        Object[] bt = (Object[])bankType;
        String index = String.valueOf(bt[0]);
		String name = String.valueOf(bt[1]);
		String category = String.valueOf(bt[2]);
		Map<String, String> bankTypeMap = null;
		if(categoryBankTypeMap.containsKey(category)) {
			bankTypeMap = categoryBankTypeMap.get(category);
			if(!bankTypeMap.containsKey(index)) {
				bankTypeMap.put(index, name);
			}
		} else {
			bankTypeMap = new HashMap<String, String>();
			bankTypeMap.put(index, name);
		}
		categoryBankTypeMap.put(category, bankTypeMap);
    }
    request.setAttribute("categoryBankTypeMap", categoryBankTypeMap);
	
	actionURL.setParameter("ENTITY", "com.alepo.product.ase.model.RolloverPolicies");
	actionURL.setParameter("CMD", "updateRolloverPolicy");
	actionURL.setParameter("struts_action", "/ase/rollover_action");
	actionURL.setParameter("generatePrimaryKey", "true");
	actionURL.setParameter("rolloverPolicyIndex", request.getParameter("recId"));
	
	RolloverPolicies rolloverPolicies = RolloverPoliciesLocalServiceUtil.getRolloverPolicies(Long.valueOf(request.getParameter("recId")));
	long rpCategory = rolloverPolicies.getBankCategory();
	int rpAmountType = rolloverPolicies.getRolloverAmountType();
	long rpAmount = rolloverPolicies.getRolloverAmount();
	int rpCF = rolloverPolicies.getCarryForwardRolloverAmountInto();
	long rpBank = rolloverPolicies.getRolloverBank();
	long rpMaxBankLimit = rolloverPolicies.getMaxBankLimit();
	long rpValidFor = rolloverPolicies.getValidFor();
	request.setAttribute("rolloverPolicies",rolloverPolicies);
	
	PortletURL backURL = renderResponse.createRenderURL();
	backURL.setParameter("struts_action", "/ase/rollover_action");
	
%>
<script type="text/javascript">

	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-rollover-fm', false, true);
		initAll();
	});
	
	function initAll() {
		populateBankCategoryDropdown();
		showHideFields();
		populateAsPerDB();
	}
	
	function showHideFields() {
		$(".rolloveramount").hide();
		$("#rolloveramountcustom").click(function () {
			$(".rolloveramount").show();
		});
		$("#rolloveramountentire").click(function () {
			$(".rolloveramount").hide();
			if(document.getElementById("customamountunits").innerHTML == "GB:MB:KB" ||
			document.getElementById("customamountunits").innerHTML == "DD:HH:MM") {
				document.getElementById("rolloveramount").value = "00:00:00";
			} else {
				document.getElementById("rolloveramount").value = "0";
			}
		});		
		
		$(".rolloverbank").hide();
		$(".maxbanklimit").hide();
		$(".validfor").hide();
		$(".startvalidityonrenewal").hide();
		$(".startvalidityonexpiry").hide();		
		$("#otherbankinstance").click(function () {
			$(".rolloverbank").show();
			$(".maxbanklimit").show();
			$(".validfor").show();
		});
		$("#samebankinstance").click(function () {
			$(".rolloverbank").hide();
			$(".maxbanklimit").hide();
			$(".validfor").hide();
			document.getElementById("maxbanklimit").value = "0";
			document.getElementById("validfor").value = "00:00:00";
		});
	}
	
	function populateBankCategoryDropdown() {
		var select = document.getElementById("bankcategory");
		var bankCategorySelectLength = select.length;
		if(bankCategorySelectLength == 0) {
			<%
				for(String key : bankCategoryMap.keySet()) {
					String value = bankCategoryMap.get(key);
					%>
					var el = document.createElement("option");
					el.textContent = "<%=value%>" + " " + getBankTypeUnitAndValue("<%=value%>")[0];
					el.value = "<%=key%>";
					select.appendChild(el);
					<%
				}
			%>
		}
		document.getElementById("bankcategory").value = "3"; 
		updateUnitsAsPerBankCategory();
		determineRolloverBankValue();
	}
	
	function updateUnitsAsPerBankCategory() {
		var bankCatForUnits = document.getElementById("bankcategory");
		var optionselected = bankCatForUnits.options[bankCatForUnits.selectedIndex].text;
		optionselected = optionselected.replace(")","");
		optionselected = optionselected.split("(");
		var unit = "";
		if(optionselected.length == 2) { unit = optionselected[1]; }
		document.getElementById("customamountunits").innerHTML = unit;
		document.getElementById("maxbanklimitunits").innerHTML = unit;
		if(unit == "GB:MB:KB" || unit == "DD:HH:MM") {
			document.getElementById("rolloveramount").value='00:00:00';
			document.getElementById("maxbanklimit").value='00:00:00';
		} else {
			document.getElementById("rolloveramount").value='0';
			document.getElementById("maxbanklimit").value='0';
		}
	}
	
	function determineRolloverBankValue() {
		var bankCategory = document.getElementById("bankcategory");
		var bankCategoryValue = bankCategory.options[bankCategory.selectedIndex].value;
		var select = document.getElementById("rolloverbank");
		const categoryArray = [];
		<%
			for(String category : categoryBankTypeMap.keySet()) {
				%>var bankTypeArray = [];<%
				Map<String, String> bankTypeMaps = categoryBankTypeMap.get(category);
				for(String bankIndex : bankTypeMaps.keySet()) {
					String bankName = bankTypeMaps.get(bankIndex);
					%>bankTypeArray[<%=bankIndex%>] = "<%=bankName%>";<%
				}
				%>categoryArray[<%=category%>] = bankTypeArray;
				<%
			}
		%>
		var bankTypeArrays = categoryArray[bankCategoryValue];
		
		var select = document.getElementById("rolloverbank");
		var i, L = select.options.length - 1;
		for(i = L; i >= 0; i--) {
			select.remove(i);
		}	
		bankTypeArrays.forEach(populateRolloverBank);
	}
	
	function populateRolloverBank(value, index, array) {
		var select = document.getElementById("rolloverbank");
		var el = document.createElement("option");
		el.textContent = value;
		el.value = index;
		select.appendChild(el);
	}
	
	function updateUnitsAndPopulateRolloverBank() {
		updateUnitsAsPerBankCategory();
		determineRolloverBankValue();
	}
	
	function populateAsPerDB() {
		document.getElementById("bankcategory").value = <%=rpCategory%>
		updateUnitsAsPerBankCategory();
		if(<%=rpAmountType%> == 0) {
			document.getElementById("rolloveramountentire").checked = true;
			document.getElementById("rolloveramountcustom").checked = false;
			$(".rolloveramount").hide();
		} else {
			document.getElementById("rolloveramountentire").checked = false;
			document.getElementById("rolloveramountcustom").checked = true;
			$(".rolloveramount").show();
			document.getElementById("rolloveramount").value = dataToHumanReadable(<%=rpAmount%>);
		}
		
		if(<%=rpCF%> == 0) {
			document.getElementById("samebankinstance").checked = true;
			document.getElementById("otherbankinstance").checked = false;
			$(".rolloverbank").hide();
			$(".maxbanklimit").hide();
			$(".validfor").hide();
		} else {
			document.getElementById("samebankinstance").checked = false;
			document.getElementById("otherbankinstance").checked = true;
			$(".rolloverbank").show();
			$(".maxbanklimit").show();
			$(".validfor").show();
		}
		determineRolloverBankValue();
		document.getElementById("rolloverbank").value = <%=rpBank%>;
		document.getElementById("maxbanklimit").value = dataToHumanReadable(<%=rpMaxBankLimit%>);
		document.getElementById("validfor").value = convertSecondToDdHhMm(<%=rpValidFor%>);
	}
	
	
	function dataToHumanReadable(data) {
		if(document.getElementById("customamountunits").innerHTML == "GB:MB:KB") {
			return convertByteToGbMbKb(data);
		} else if(document.getElementById("customamountunits").innerHTML == "DD:HH:MM") {
			return convertSecondToDdHhMm(data);
		} else {
			return data;
		}
	}
	
	function transformData(){
		if(document.getElementById("customamountunits").innerHTML == "GB:MB:KB") {
			var amountKb = convertGbMbKbToByte(document.getElementById("rolloveramount").value);
			document.getElementById("rolloveramount").value = amountKb;
			var limitKb = convertGbMbKbToByte(document.getElementById("maxbanklimit").value);
			document.getElementById("maxbanklimit").value = limitKb;
		} else if(document.getElementById("customamountunits").innerHTML == "DD:HH:MM") {
			var amountsec = convertDdHhMmToSecond(document.getElementById("rolloveramount").value);
			document.getElementById("rolloveramount").value = amountsec;
			var limitsec = convertDdHhMmToSecond(document.getElementById("maxbanklimit").value);
			document.getElementById("maxbanklimit").value = limitsec;
		}
		var validsec = convertDdHhMmToSecond(document.getElementById("validfor").value);
		document.getElementById("validfor").value = validsec;
	}

	function back(){
		location.href='<%=backURL.toString()%>';
	}
	
	function onSuccessExecute(data){
		location.reload();
	}
	
</script>

<form id="alepo-rollover-fm" name="updatefm"   class="crudform" method="POST" onSubmit="transformData()" action="<%=actionURL%>">
    <fieldset>
        <legend>
            <alepo-core:message key="ROLLOVER_POLICY_TITLE" />
        </legend>
        <table class="taglib-search-iterator" width="100%">
        	<tr valign="top">
				<alepo-core:td width="50%">
					<table class="taglib-search-iterator">
		                <alepo-core:tr dependson="oneTimeChargeName">
		                    <alepo-core:td>
		                        <label for="rolloverpolicyname">
		                            <alepo-core:message key="rolloverpolicies_rolloverpolicyname" dependson="rolloverpolicyname" /><font color="red">*</font></label>
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:input id="rolloverpolicyname"   name="rolloverpolicyname" maxlength="255" value="${rolloverPolicies.rolloverPolicyName}" class="required"/>
		                    </alepo-core:td>
		                </alepo-core:tr>
						
		                 <alepo-core:tr dependson="description" >
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="rolloverpolicies_description" dependson="description" /></label>
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:textarea id="description" name="description" style="height: 48px;" >${rolloverPolicies.description}</alepo-core:textarea>
		                    </alepo-core:td>
		                </alepo-core:tr>
						
						<alepo-core:tr dependson="bankcategory">
		                    <alepo-core:td>
		                        <label for="bankcategory">
									<alepo-core:message key="rolloverpolicies_bankcategory" dependson="bankcategory" />
								</label>
		                    </alepo-core:td>
		                    <alepo-core:td>
								<alepo-core:select id="bankcategory" name="bankcategory" onchange="updateUnitsAndPopulateRolloverBank()">
		                        </alepo-core:select>
		                    </alepo-core:td>
		                </alepo-core:tr>
						
						<alepo-core:tr dependson="rolloveramountentire">
		                    <alepo-core:td>
		                        <label for="rolloveramountentire">
									<liferay-ui:icon-help message="Selecting 100 Percent option will rollover all remaining balance of the customer. On selecting custom, enter numeric values for Wallet, SMS and Events Types of Banks and colon separated values such as (GB:MB:KB) or (DD:HH:MM)  for Data and Voice Banks respectively." />
		                            <alepo-core:message key="rolloverpolicies_rolloveramounttype" dependson="rolloveramountentire" />
								</label>
		                    </alepo-core:td>
		                    <alepo-core:td>
								<input type="radio" name="<portlet:namespace/>rolloveramounttype" id="rolloveramountentire" class="rolloveramountentireRadio" dependson="rolloveramountentire" value="0" />
								<alepo-core:message key="rollover_amounttype_entire" dependson="rolloveramountentire"/>
		                    </alepo-core:td>
		                </alepo-core:tr>
						
						<alepo-core:tr dependson="rolloveramountcustom">
		                    <alepo-core:td>
		                    </alepo-core:td>
		                    <alepo-core:td>
								<input type="radio" name="<portlet:namespace/>rolloveramounttype" id="rolloveramountcustom" class="rolloveramountcustomRadio"  value="1" dependson=rolloveramountcustom/>										
								<alepo-core:message key="rollover_custom_amount" dependson="rolloveramountcustom"/><font color="red">*</font>
								<div class="rolloveramount" style="display: inline">
									<alepo-core:input id="rolloveramount" name="rolloveramount" value="00:00:00" style="width:100px;" class="numberandcolon"/>
									<div style="display:inline" id="customamountunits"></div>
								</div>
		                    </alepo-core:td>
		                </alepo-core:tr>
						
						<alepo-core:tr dependson="samebankinstance">
		                    <alepo-core:td>
		                        <label for="samebankinstance">
									<liferay-ui:icon-help message="Select 'same bank instance' option to merge the leftover balance into same bank. Select 'other bank account' option to transfer leftover balance to some other bank" />
		                            <alepo-core:message key="rolloverpolicies_carryforwardrolloveramountinto" dependson="samebankinstance" />
								</label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <input type="radio" name="<portlet:namespace/>carryforwardrolloveramountinto" id="samebankinstance" class="samebankinstanceRadio" dependson="samebankinstance" value="0" />
								<alepo-core:message key="rollover_samebankinstance" dependson="samebankinstance"/>
		                    </alepo-core:td>
		                </alepo-core:tr>
						
						<alepo-core:tr dependson="otherbankinstance">
							<alepo-core:td>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <input type="radio" name="<portlet:namespace/>carryforwardrolloveramountinto" id="otherbankinstance" class="otherbankinstanceRadio"  dependson="otherbankinstance" value="1" />
								<alepo-core:message key="rollover_otherbankinstance" dependson="otherbankinstance"/>
		                    </alepo-core:td>
		                </alepo-core:tr>
						
						<alepo-core:tr dependson="rolloverbank" class="rolloverbank">
							<alepo-core:td>
								<label for="rolloverbank">
									<alepo-core:message key="rolloverpolicies_rolloverbank" dependson="rolloverbank" /><font color="red">*</font>
								</label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:select id="rolloverbank" name="rolloverbank">
								</alepo-core:select>
							</alepo-core:td>
						</alepo-core:tr>
						
						<alepo-core:tr dependson="maxbanklimit" class="maxbanklimit">
							<alepo-core:td>
								<label for="maxbanklimit">
									<liferay-ui:icon-help message="Enter maximum cumulative amount allowed in rollover bank. 0 value would mean no limit has been set" />
									<alepo-core:message key="rolloverpolicies_maxbanklimit" dependson="maxbanklimit" />
								</label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:input id="maxbanklimit"   name="maxbanklimit" maxlength="255"  class="numberandcolon" value="00:00:00"/>
								<div style="display:inline" id="maxbanklimitunits">GB:MB:KB</div>
							</alepo-core:td>
						</alepo-core:tr>
						
						<alepo-core:tr dependson="validfor" class="validfor">
							<alepo-core:td>
								<label for="validfor">
									<liferay-ui:icon-help message="In case rollover bank validity is greater than service validity, then the service validity is considered, else bank validity set here is considered" />
									<alepo-core:message key="rolloverpolicies_validfor" dependson="validfor" /><font color="red">*</font>
								</label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:input id="validfor"   name="validfor" maxlength="255" class="required numberandcolon" value="00:00:00"/>
								DD:HH:MM
							</alepo-core:td>
						</alepo-core:tr>
            		</table>
				</alepo-core:td>
				<td width="50%">
					<table>
					</table>
				<td>
			</tr>
        </table>
		<br><hr><br>		 
		<div class="actions">
            <alepo-core:submit id="update-button" languageKey="UPDATE" dependson="save" />
            <input id="reset-button"	type="reset" value="<liferay-ui:message key="RESET" />"> 
			<alepo-core:button  id="cancel-button" class="cancel"  languageKey="CANCEL"  onClick="back()" /> 
        </div>
    </fieldset>
</form>