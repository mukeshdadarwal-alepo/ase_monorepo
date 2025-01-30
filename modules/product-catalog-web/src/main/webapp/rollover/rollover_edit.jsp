<%@include file="../init.jsp"%>

<%
	bankCategoryMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "BankCategory");
	request.setAttribute("bankCategoryMap", bankCategoryMap);
	
	String queryString = SqlQueriesUtil.getInstance().getQuery("BANKTYPES.LIST");
	queryString=queryString.replace("SELECT_CLAUSE", "BANKTYPEINDEX,BANKNAME,BANKCATEGORY");
	queryString=queryString.replace("WHERE_CLAUSE", "ISACTIVE=1");
	List<Object> bankTypeLists = CustomQueryLocalServiceUtil.queryResultSet(queryString, 100);
	Map<String, Map<String, String>> categoryBankTypeMap = new HashMap<String, Map<String, String>>();
	for(Object bankType : bankTypeLists){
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
	
	actionURL.setParameter("mvcPath", "/rollover/rollover_edit.jsp");
	actionURL.setParameter("CMD", "updateRolloverPolicy");
	actionURL.setParameter("ENTITY", "com.alepo.se.crm.pc.model.RolloverPolicies");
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
	
	PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	backURL.setParameter("mvcPath", "/rollover/rollover_view.jsp");
	
%>
<script type="text/javascript">

	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-rollover-fm', false, true);
		initAll();
	});

	function handleBankCategoryInputGroups() {
		const bankCategory = $('#bankcategory');

		function toggleInputGroups() {
			const selectedText = bankCategory.find('option:selected').text();
			const isSMSorMMS = selectedText.includes('SMS') || selectedText.includes('MMS');

			if (isSMSorMMS) {
				$('#maxbanklimit').closest('.input-group').removeClass('input-group');
				$('#maxbanklimit').siblings('.input-group-prepend').hide();

				$('#rolloveramount').closest('.input-group').removeClass('input-group');
				$('#rolloveramount').siblings('.input-group-prepend').hide();

				$('#maxbanklimit, #rolloveramount')
						.removeAttr('style')
						.removeClass('prepend-left');
			} else {
				$('#maxbanklimit').closest('.row').addClass('input-group');
				$('#maxbanklimit').siblings('.input-group-prepend').show();

				$('#rolloveramount').closest('.row').addClass('input-group');
				$('#rolloveramount').siblings('.input-group-prepend').show();

				$('#maxbanklimit, #rolloveramount')
						.css({
							'border-radius': '',
							'width': ''
						})
						.addClass('prepend-left');
			}
		}
		toggleInputGroups();
		bankCategory.on('change', toggleInputGroups);
	}

	$(document).ready(function() {
		handleBankCategoryInputGroups();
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
        $(".carryforwardacrosscycles").hide();
		$(".validfor").hide();
		$(".startvalidityonrenewal").hide();
		$(".startvalidityonexpiry").hide();		
		$("#otherbankinstance").click(function () {
			$(".rolloverbank").show();
			$(".maxbanklimit").show();
            $(".carryforwardacrosscycles").show();
			$(".validfor").show();
		});
		$("#samebankinstance").click(function () {
			$(".rolloverbank").hide();
			$(".maxbanklimit").hide();
			$(".carryforwardacrosscycles").hide();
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
		if(bankTypeArrays !== undefined)
		{
			bankTypeArrays.forEach(populateRolloverBank);
		}	}
	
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
			$(".carryforwardacrosscycles").hide();
			$(".validfor").hide();
		} else {
			document.getElementById("samebankinstance").checked = false;
			document.getElementById("otherbankinstance").checked = true;
			$(".rolloverbank").show();
			$(".maxbanklimit").show();
			$(".carryforwardacrosscycles").show();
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

	function carryforwardacrosscyclesUpdate() {
		var checkbox = document.getElementById("carryforwardacrosscycles");
		var hiddenInput = document.getElementById("hiddencarryforwardacrosscycles");
		hiddenInput.value = checkbox.checked ? "true" : "false";
	}

	function onSuccessExecute(data){
		oTableRolloverPolicy.draw(true);
	}
	
</script>

<alepo-core:div class="card">
   <form id="alepo-rollover-fm" name="updatefm"   class="crudform" method="POST" onSubmit="transformData()" action="<%=actionURL%>">
   <h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="ROLLOVER_POLICY_TITLE"/></h4> 
      <alepo-core:div class="alepo-card-body border-bottom card-border-color">  
				<alepo-core:div class="taglib-search-iterator row px-4">
		                <alepo-core:div dependson="oneTimeChargeName" class="col-md-6 pb-2">
		                    <alepo-core:div class="row">
		                        <label for="rolloverpolicyname">
		                            <alepo-core:message key="rolloverpolicies_rolloverpolicyname" dependson="rolloverpolicyname" /><font color="red">*</font></label>
		                        </label>
		                    </alepo-core:div>
		                    <alepo-core:div class="row">
		                        <alepo-core:input id="rolloverpolicyname"   name="rolloverpolicyname" maxlength="255" value="${rolloverPolicies.rolloverPolicyName}" class="required"/>
		                    </alepo-core:div>
		                </alepo-core:div>
						
		                 <alepo-core:div dependson="description" class="col-md-6 pb-2">
		                    <alepo-core:div class="row">
		                        <label>
		                            <alepo-core:message key="rolloverpolicies_description" dependson="description" /></label>
		                        </label>
		                    </alepo-core:div>
		                    <alepo-core:div class="row">
		                        <alepo-core:textarea id="description" name="description">${rolloverPolicies.description}</alepo-core:textarea>
		                    </alepo-core:div>
		                </alepo-core:div>
						
						<alepo-core:div dependson="bankcategory" class="col-md-6 pb-2">
		                    <alepo-core:div class="row">
		                        <label for="bankcategory">
									<alepo-core:message key="rolloverpolicies_bankcategory" dependson="bankcategory" />
								</label>
		                    </alepo-core:div>
		                    <alepo-core:div class="row">
								<alepo-core:select id="bankcategory" name="bankcategory" onchange="updateUnitsAndPopulateRolloverBank()">
		                        </alepo-core:select>
		                    </alepo-core:div>
		                </alepo-core:div>
					
						<alepo-core:div class="col-md-6 pb-2 pt-4" dependson="carryforwardacrosscycles">
							<alepo-core:div class="row" dependson="carryforwardacrosscycles">
								<alepo-core:div>
										<input type="checkbox" id="carryforwardacrosscycles" class="carryforwardacrosscycles" <%=(rolloverPolicies.isCarryForwardAcrossCycles()== true)?"checked":"" %> onclick="carryforwardacrosscyclesUpdate()" />
										<input type="hidden" name="_rollover_WAR_productcatalog_carryforwardacrosscycles" id="hiddencarryforwardacrosscycles" value="<%= rolloverPolicies.isCarryForwardAcrossCycles() ? "true" : "false" %>" />
								</alepo-core:div>
								<label class="carryforwardacrosscycles">
									<alepo-core:message key="Accumulate_Rollover_Data_Across_Billing_Cycles" />
								</label>
							</alepo-core:div>
						</alepo-core:div>

						<alepo-core:div dependson="rolloverbank" class="rolloverbank col-md-6 pb-2">
							<alepo-core:div class="row">
								<label for="rolloverbank">
									<alepo-core:message key="rolloverpolicies_rolloverbank" dependson="rolloverbank" /><font color="red">*</font>
								</label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:select id="rolloverbank" name="rolloverbank">
								</alepo-core:select>
							</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div dependson="maxbanklimit" class="maxbanklimit col-md-6 pb-2">
							<alepo-core:div class="row">
								<label for="maxbanklimit">
									<liferay-ui:icon-help message="Enter maximum cumulative amount allowed in rollover bank. 0 value would mean no limit has been set" />
									<alepo-core:message key="rolloverpolicies_maxbanklimit" dependson="maxbanklimit" />
								</label>
							</alepo-core:div>
							<alepo-core:div class="input-group row px-1">
                              <alepo-core:div class="input-group-prepend">
                                <span class="input-group-text input-group-left"><div class="px-1" id="maxbanklimitunits">GB:MB:KB</div></span>
                              </alepo-core:div>
                              <alepo-core:input id="maxbanklimit"   name="maxbanklimit" maxlength="255"  class="pl-1 mr-3 prepend-left numberandcolon" value="00:00:00"/>
                        	</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div dependson="validfor" class="validfor col-md-6 pb-2">
							<alepo-core:div class="row">
								<label for="validfor">
									<liferay-ui:icon-help message="In case rollover bank validity is greater than service validity, then the service validity is considered, else bank validity set here is considered" />
									<alepo-core:message key="rolloverpolicies_validfor" dependson="validfor" /><font color="red">*</font>
								</label>
							</alepo-core:div>
							<alepo-core:div class="input-group row px-1">
                              <alepo-core:div class="input-group-prepend">
                                <span class="input-group-text input-group-left"><div class="px-1">DD:HH:MM</div></span>
                              </alepo-core:div>
                              <alepo-core:input id="validfor"   name="validfor" maxlength="255" class="pl-1 mr-3 prepend-left required numberandcolon" value="00:00:00"/>
                        	</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div dependson="rolloveramountentire" class="col-md-6 pb-2">
		                    <alepo-core:div class="row pt-2">
		                        <label for="rolloveramountentire">
									<liferay-ui:icon-help message="Selecting 100 Percent option will rollover all remaining balance of the customer. On selecting custom, enter numeric values for Wallet, SMS and Events Types of Banks and colon separated values such as (GB:MB:KB) or (DD:HH:MM)  for Data and Voice Banks respectively." />
		                            <alepo-core:message key="rolloverpolicies_rolloveramounttype" dependson="rolloveramountentire" />
								</label>
		                    </alepo-core:div>
		                    <alepo-core:div class="row pt-1">
								<input type="radio" name="<portlet:namespace/>rolloveramounttype" id="rolloveramountentire" class="rolloveramountentireRadio mr-2" dependson="rolloveramountentire" value="0" />
								<alepo-core:message key="rollover_amounttype_entire" dependson="rolloveramountentire"/>
		                    </alepo-core:div>
		                    <alepo-core:div class="row pt-2" dependson="rolloveramountcustom">
								<input type="radio" name="<portlet:namespace/>rolloveramounttype" id="rolloveramountcustom" class="rolloveramountcustomRadio mr-2"  value="1" dependson=rolloveramountcustom/>										
								<alepo-core:message key="rollover_custom_amount" dependson="rolloveramountcustom"/><font color="red">*</font>
								<div class="rolloveramount col-md-12 px-2" >
									<div class="input-group row px-1 pr-3">
				                              <div class="input-group-prepend">
				                                <span class="input-group-text input-group-left"><div id="customamountunits" class="px-1">GB:MB:KB</div></span>
				                              </div>
				                             <alepo-core:input id="rolloveramount" name="rolloveramount" value="00:00:00" class="pl-1 mr-3 prepend-left numberandcolon"/>
				                        </div>
								</div>
		                    </alepo-core:div>
		                </alepo-core:div>
						
						<alepo-core:div dependson="samebankinstance" class="col-md-6 pb-2">
		                    <alepo-core:div class="row pt-2">
		                        <label for="samebankinstance">
									<liferay-ui:icon-help message="Select 'same bank instance' option to merge the leftover balance into same bank. Select 'other bank account' option to transfer leftover balance to some other bank" />
		                            <alepo-core:message key="rolloverpolicies_carryforwardrolloveramountinto" dependson="samebankinstance" />
								</label>
		                    </alepo-core:div>
		                    <alepo-core:div class="row pt-1">
		                        <input type="radio" name="<portlet:namespace/>carryforwardrolloveramountinto" id="samebankinstance" class="samebankinstanceRadio mr-2" dependson="samebankinstance" value="0" />
								<alepo-core:message key="rollover_samebankinstance" dependson="samebankinstance"/>
		                    </alepo-core:div>
		                    <alepo-core:div class="row pt-2" dependson="otherbankinstance" >
		                        <input type="radio" name="<portlet:namespace/>carryforwardrolloveramountinto" id="otherbankinstance" class="otherbankinstanceRadio mr-2"  dependson="otherbankinstance" value="1" />
								<alepo-core:message key="rollover_otherbankinstance" dependson="otherbankinstance"/>
		                    </alepo-core:div>
		                </alepo-core:div>
            		</alepo-core:div>
				
		</alepo-core:div>	 
		<div class="actions alepo-card-footer mx-2">
			<alepo-core:submit id="update-button" languageKey="UPDATE" dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon" />
            <button type="reset" id="reset-button">
                <i class="fa fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
            </button>
			<alepo-core:button  id="cancel-button" class="cancel"  languageKey="CANCEL"  onClick="back()" iconClass="fa-solid fa-xmark btn-outline-icon" /> 
        </div>
</form>
</alepo-core:div>