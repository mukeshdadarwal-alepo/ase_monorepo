<%@ include file="../init.jsp"%>
<%@page import="org.apache.commons.lang.time.DateUtils"%>
<%
	String subscriberIndexdTC = (String) request.getParameter("subscriberIndex");
	Subscriber subscriberTC = SubscriberLocalServiceUtil.getSubscriber(new Long(subscriberIndexdTC));
	
	Contract contractObj = ContractLocalServiceUtil.getContract(subscriberTC.getContractIndex());
	String contractName = contractObj.getName();
	
	String contractFromString = AjaxHelper.formatDate(subscriberTC.getPurchaseContractDate());
	
	Date contractToDate = DateUtils.addMonths(subscriberTC.getPurchaseContractDate(), contractObj.getTenure());
	String contractToString = AjaxHelper.formatDate(DateUtils.addMonths(subscriberTC.getPurchaseContractDate(), contractObj.getTenure()));
	
	long remainingMonths = AjaxHelper.getDateDifferenceBetweenMonths(new Date(), contractToDate);
	
	Map<String, String> currencySymbolMapTC = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
	String currencySymbolTC = currencySymbolMapTC.get("CurrencySymbol");
	
	PortletURL terminateContractURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	terminateContractURL.setParameter("subscriberId", subscriberTC.getSubscriberId());
	terminateContractURL.setParameter("CMD", "terminateContract");
	
	
	PortletURL terminateContractFeesListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	terminateContractFeesListURL.setParameter("CMD", "getTerminateContractFeesList");
	terminateContractFeesListURL.setParameter("subscriberId", subscriberTC.getSubscriberId());
	terminateContractFeesListURL.setParameter("contractIndex", String.valueOf(subscriberTC.getContractIndex()));
	
	PortletURL revisedServicesFeesListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	revisedServicesFeesListURL.setParameter("CMD", "getRevisedServicesFeesList");
	revisedServicesFeesListURL.setParameter("subscriberId", subscriberTC.getSubscriberId());
	
	double feesToBePaid = 0d;
	
	request.setAttribute("currencySymbolTC", currencySymbolTC);
	request.setAttribute("contractName", contractName);
	request.setAttribute("contractFromDate", contractFromString);
	request.setAttribute("contractToDate", contractToDate);
	request.setAttribute("remainingMonths", remainingMonths);
	request.setAttribute("feesToBePaid", feesToBePaid);
	request.setAttribute("subscriberPlanName", subscriberTC.getProductName());
%>

<script type="text/javascript">

	jQuery(document).ready(function() {
		getTerminateContractFeesList();
		getRevisedServicesFeesList();
		makeAjaxSubmit('alepo-terminateContract-fm', true, true);
	});

	function refreshAfterAutoRenewPage()
	{
		$('#reload-account-summary').click();
	}
	
	function onSuccessExecute(data)	
	{
		showSuccessAlert('alepo-terminateContract-fm',data.statusText , 10000);
		refreshAfterAutoRenewPage();
		$("#terminateContractSubmitBTN").hide();
	}
	
	function getTerminateContractFeesList()
	{
		var subscriberId = "<%=subscriberTC.getSubscriberId()%>";
		$.ajax({
			type: "POST",
			dataType: "json",
			url: '<%=terminateContractFeesListURL%>',
			data: {"subscriberId":subscriberId},
			success: function(json)
			{
				var statusCode = json.statusCode;
				if(statusCode == 0)
				{
					if(typeof json.additional.rowMap !== 'undefined')
					{
						var rowMap = json.additional.rowMap;
						loadTerminateContractFees(rowMap);
					}
				}
				else
				{	
					if(statusCode === 100000103)
					{
						$("#terminateContractSubmitBTN").show();
					}
					else
					{
						$("#terminateContractSubmitBTN").hide();
					}
					
				}
			},
			error: function(data)
			{
				//$.unblockUI();
			}
		});
	}
	
	function getRevisedServicesFeesList()
	{
		var subscriberId = "<%=subscriberTC.getSubscriberId()%>";
		$.ajax({
			type: "POST",
			dataType: "json",
			url: '<%=revisedServicesFeesListURL%>',
			data: {"subscriberId":subscriberId},
			success: function(json)
			{
				if(json.statusCode == "0")
				{
					if(typeof json.additional.rowMap !== 'undefined')
					{
						var revisedServicesRowMap = json.additional.rowMap;
						loadRevisedServicesFees(revisedServicesRowMap);
					}
				}
				else
				{
					$("#terminateContractSubmitBTN").hide();
				}
			},
			error: function(data)
			{
				//$.unblockUI();
			}
		});
	}
	
	function loadRevisedServicesFees(revisedServicesRowMap)
	{
		var currencySymbolTC = '<%=currencySymbolTC%>';
		
		var serviceDetailTR = "<tr> " +
								"	<td colspan='4'> " +
								"		<label style='text-align:left;'>[SERVICE_DETAIL]</label> " +
								"	</td> " +
							  "	</tr>";
		
		var serviceOptionFees = "<tr> " +
								"	<td>&nbsp;</td> " +
								"	<td style='text-align:right;margin-right:50px;'>[FEE_NAME]</td> " +
								"	<td>[CURRENCY_SYMBOL] &nbsp;[FEE_AMOUNT]</td> " +
								"	<td> " +
								"		<alepo-core:div> " +
								"			&nbsp; " +
								"		</alepo-core:div> " +
								"	</td> " +
								"</tr>";
									
		var tempServiceName = "";
		
		for(var j = 0; j < revisedServicesRowMap.length; j++)
		{
			var updatedtfServiceDetailTR = serviceDetailTR;
			var updatedtfServiceOptionFees = serviceOptionFees;
			
			var serviceName = revisedServicesRowMap[j].serviceName;
			var feeName = revisedServicesRowMap[j].feetypename;
			var feeAmount = parseFloat(revisedServicesRowMap[j].feeamount).toFixed(4);

			if(tempServiceName !== revisedServicesRowMap[j].serviceName)
			{
				updatedtfServiceDetailTR = updatedtfServiceDetailTR.replace('[SERVICE_DETAIL]', serviceName);
				$("#revisedServicesFeesListConfiguration").append(updatedtfServiceDetailTR);
				
				updatedtfServiceOptionFees = updatedtfServiceOptionFees.replace('[FEE_NAME]', feeName);
				updatedtfServiceOptionFees = updatedtfServiceOptionFees.replace('[CURRENCY_SYMBOL]', currencySymbolTC);
				updatedtfServiceOptionFees = updatedtfServiceOptionFees.replace('[FEE_AMOUNT]', feeAmount);
				
				$("#revisedServicesFeesListConfiguration").append(updatedtfServiceOptionFees);
			}
			else
			{
				updatedtfServiceOptionFees = updatedtfServiceOptionFees.replace('[FEE_NAME]', feeName);
				updatedtfServiceOptionFees = updatedtfServiceOptionFees.replace('[CURRENCY_SYMBOL]', currencySymbolTC);
				updatedtfServiceOptionFees = updatedtfServiceOptionFees.replace('[FEE_AMOUNT]', feeAmount);
				
				$("#revisedServicesFeesListConfiguration").append(updatedtfServiceOptionFees);
			}
			tempServiceName = revisedServicesRowMap[j].serviceName;
		}
		
	}
	
	function calcualateFeesToBePaid(element)
	{
		var feesToBePaid = parseFloat($("#terminateFeesToBePaid").val());
		var items = document.getElementsByClassName("waiverfeesAmount");
		
		for (var i = 0; i < items.length; i++)
		{
			var item = items[i];
			var waiverAmount = $(item).val();
			if(waiverAmount !== "" && waiverAmount !== 'NaN')
			{
				feesToBePaid = feesToBePaid - waiverAmount;
			}
		}
		
		if(feesToBePaid < 0)
		{
			alert("Negative Termination Fee not allowed.");
		}
		else if(feesToBePaid === 0)
		{
			$("#feesToBePaid").html("0");		
		}
		else
		{
			$("#feesToBePaid").html(feesToBePaid);
		}
	}
	
	function validateTerminationFees()
	{
		var tempfeesToBePaid = $("#terminateFeesToBePaid").val();
		var items = document.getElementsByClassName("waiverfeesAmount");
		var feesToBePaid = parseFloat($("#terminateFeesToBePaid").val());
		
		for (var i = 0; i < items.length; i++)
		{
			var item = items[i];
			var waiverAmount = $(item).val();
			if(waiverAmount !== "" && waiverAmount !== 'NaN')
			{
				feesToBePaid = feesToBePaid - waiverAmount;
			}
		}
		if(feesToBePaid < 0)
		{
			alert("Negative Termination Fee not allowed.");
		}
		else
		{
			$("#feesToBePaid").html(feesToBePaid);
			$("#terminateFeesToBePaid").val(feesToBePaid);
			return true;
		}
		return false;
	}
	
	function loadTerminateContractFees(rowMap)
	{
		var currencySymbolTC = '<%=currencySymbolTC%>';
		var remainingMonths = parseInt('<%=remainingMonths%>');
		
		var tfServiceDetailTR = "<tr> " +
								"	<td colspan='4'> " +
								"		<label style='text-align:left;'>[SERVICE_DETAIL]</label> " +
								"		<input type='hidden' name='[TFSERVICE_INDEX_SERVICE_ROW]' value='[SERVICE_INDEX]'></input> " +
								"		<input type='hidden' value='[SERVICE_OPTION_INDEX]' name='[TFSERVICE_OPTION_INDEX_SERVICE_ROW]'></input> " +
								"	</td> " +
							  "	</tr>";

		var tfServiceOptionFees = "<tr> " +
								"	<td>&nbsp;</td> " +
								"	<td style='text-align:right;margin-right:50px;'>[FEE_NAME]</td> " +
								"	<td>[CURRENCY_SYMBOL] &nbsp;[FEE_AMOUNT]</td> " +
								"	<td> " +
								"		<alepo-core:div> " +
								"			<liferay-ui:message key='WAIVE_OFF'/> " +
								"			<input type='text' name='[TFWAIVE_FEE_AMOUNT_SERVICE_FEE_CHILD]' class='waiverfeesAmount number' onchange='calcualateFeesToBePaid(this)'></input> " +
								"			<input type='hidden' value='[FEE_TYPE_INDEX]' name='[TFFEE_TYPE_INDEX_SERVICE_FEE_CHILD]'></input> " +
								"			<input type='hidden' value='[FEE_TYPE_GLCODE]' name='[TFFEE_GLCODE_SERVICE_FEE_CHILD]'></input> " +
								"		</alepo-core:div> " +
								"	</td> " +
								"</tr>";
		var tfRowCount = parseInt('0');
		var tfFeeRowCount = parseInt('0');
		var totalTerminateFee = parseFloat('0.0');
		var children = parseInt('0');
		var tempServiceName = "";
		for(var i = 0; i < rowMap.length; i++)
		{
			children = parseInt($("#terminateFeeListConfiguration").children().length) + 1;
			var tfupdatedtfServiceDetailTR = tfServiceDetailTR;
			var tfupdatedtfServiceOptionFees = tfServiceOptionFees;
			var tfserviceName = rowMap[i].serviceName;
			var tfserviceIndex = rowMap[i].serviceindex;
			var tfserviceOptionIndex = rowMap[i].ServiceOptionIndex;
			var tffeeName = rowMap[i].feetypename;
			var tffeeAmount = parseFloat(rowMap[i].feeamount).toFixed(4);
			var tffeeTypeIndex = rowMap[i].feetypeindex;
			var tffeeTypeGLCode = rowMap[i].glCode;
			var tfserviceFeeChild = "";
			
			if(tffeeTypeGLCode === '535')
			{
				tffeeAmount = parseFloat(tffeeAmount * remainingMonths).toFixed(4);
			}
			totalTerminateFee = (parseFloat(totalTerminateFee) + parseFloat(tffeeAmount)).toFixed(4);
			
			if(tempServiceName !== rowMap[i].serviceName)
			{
				tfRowCount++;
				tfFeeRowCount = 1;
				tfupdatedtfServiceDetailTR = tfupdatedtfServiceDetailTR.replace('[SERVICE_DETAIL]', tfserviceName);
				tfupdatedtfServiceDetailTR = tfupdatedtfServiceDetailTR.replace('[SERVICE_INDEX]', tfserviceIndex);
				tfupdatedtfServiceDetailTR = tfupdatedtfServiceDetailTR.replace('[SERVICE_OPTION_INDEX]', tfserviceOptionIndex);
				tfupdatedtfServiceDetailTR = tfupdatedtfServiceDetailTR.replace('[TFSERVICE_INDEX_SERVICE_ROW]', 'tfServiceIndex-'+tfRowCount);
				tfupdatedtfServiceDetailTR = tfupdatedtfServiceDetailTR.replace('[TFSERVICE_OPTION_INDEX_SERVICE_ROW]', 'tfServiceOptionIndex-'+tfRowCount);
				tfupdatedtfServiceDetailTR = tfupdatedtfServiceDetailTR.replace('[SERVICE_ROW]', tfRowCount);
				tfupdatedtfServiceDetailTR = tfupdatedtfServiceDetailTR.replace('[SERVICE_ROW]', tfRowCount);
				$("#terminateFeeListConfiguration").append(tfupdatedtfServiceDetailTR);
				
				tfserviceFeeChild = tfRowCount + "-" + tfFeeRowCount;
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[FEE_NAME]', tffeeName);
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[CURRENCY_SYMBOL]', currencySymbolTC);
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[FEE_AMOUNT]', tffeeAmount);
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[FEE_TYPE_INDEX]', tffeeTypeIndex);
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[FEE_TYPE_GLCODE]', tffeeTypeGLCode);
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[TFWAIVE_FEE_AMOUNT_SERVICE_FEE_CHILD]', 'tfWaiveFeeAmount-'+tfserviceFeeChild);
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[TFFEE_TYPE_INDEX_SERVICE_FEE_CHILD]', 'tfFeeTypeIndex-'+tfserviceFeeChild);
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[TFFEE_GLCODE_SERVICE_FEE_CHILD]', 'tfFeeGLCode-'+tfserviceFeeChild);
				
				$("#terminateFeeListConfiguration").append(tfupdatedtfServiceOptionFees);
			}
			else
			{
				tfFeeRowCount++;
				tfserviceFeeChild = tfRowCount + "-" + tfFeeRowCount;
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[FEE_NAME]', tffeeName);
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[CURRENCY_SYMBOL]', currencySymbolTC);
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[FEE_AMOUNT]', tffeeAmount);
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[FEE_TYPE_INDEX]', tffeeTypeIndex);
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[FEE_TYPE_GLCODE]', tffeeTypeGLCode);
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[TFWAIVE_FEE_AMOUNT_SERVICE_FEE_CHILD]', 'tfWaiveFeeAmount-'+tfserviceFeeChild);
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[TFFEE_TYPE_INDEX_SERVICE_FEE_CHILD]', 'tfFeeTypeIndex-'+tfserviceFeeChild);
				tfupdatedtfServiceOptionFees = tfupdatedtfServiceOptionFees.replace('[TFFEE_GLCODE_SERVICE_FEE_CHILD]', 'tfFeeGLCode-'+tfserviceFeeChild);
				
				$("#terminateFeeListConfiguration").append(tfupdatedtfServiceOptionFees);
			}
			
			tempServiceName = rowMap[i].serviceName;
		}
		$("#feesToBePaid").html(totalTerminateFee);
		$("#terminateFeesToBePaid").val(totalTerminateFee);
	}
</script>

	
         

<alepo-core:div class="container-fluid">
    <form id="alepo-terminateContract-fm" name="<portlet:namespace/>fm" action="<%=terminateContractURL%>" method="POST">
	    <input type='hidden' value='0' name='terminateFeesToBePaid' id="terminateFeesToBePaid" />
            <alepo-core:div class="generic-text-color alepo-card-header">
                <h4><alepo-core:message key="CURRENT_CONTRACT_DETAILS" /></h4>
            </alepo-core:div>
	    	<alepo-core:div class="taglib-search-iterator row px-4">
		    	<alepo-core:div class="col-md-12 pb-2">
					    <alepo-core:div class="row" dependson="terminationMSG" >
						    <br/>
						    <label>
							    <liferay-ui:message key="YOU_HAVE_SUBSCRIBED_TO_A_CONTRATUAL_PLAN"/>&nbsp;"${contractName}"&nbsp;
							    <liferay-ui:message key="FROM"/>&nbsp;${contractFromDate}
							    <liferay-ui:message key="TO"/>&nbsp;${contractToDate}.
							    <br/>
							    <liferay-ui:message key="TERMINATION_REMAINING_MONTH"/>&nbsp;${remainingMonths}&nbsp;<liferay-ui:message key="MONTHS"/>!
						    </label>
					    </alepo-core:div>
		    	</alepo-core:div>
		    	<alepo-core:div class="col-md-12 pb-2">
					    <alepo-core:div class="row" dependson="terminationMSG" >
						    <liferay-ui:message key="THE_EARLY_TERMINATION_FEE_TOBE_PAID"/>&nbsp;
						    <span class="feeToPaid" id="feesToBePaid">${currencySymbolTC}&nbsp;</span>
						    <span class="feeToPaid" id="feesToBePaid">0</span>
					    </alepo-core:div>
			    </alepo-core:div>
		    
		    <br/>
		    <fieldset class="ui-accordion-header" style="padding-bottom: 5px">
			<legend><label><alepo-core:message key="CURRENT_CONTRACT_DETAILS" /></label></legend>
			<alepo-core:div class="row">
				<alepo-core:div class="col-md-12 pb-2">
					<alepo-core:div id="terminateFeeListConfiguration">
				</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
			</fieldset>
		    <br/>
		    <fieldset class="ui-accordion-header" style="padding-bottom: 5px">
			<legend><label><alepo-core:message key="REVISED_FEE_FOR_THE" />&nbsp;${subscriberPlanName}</label></legend>
			<alepo-core:div class="row">
				<alepo-core:div class="col-md-12 pb-2">
					<alepo-core:div id="revisedServicesFeesListConfiguration">
				</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		    		    
		    <alepo-core:div class="row px-4">
			    <alepo-core:div class="col-md-12 pb-2">
				    <alepo-core:div class="row">
					    <label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
				    </alepo-core:div>
				    <alepo-core:div class="row">	
					    <textarea id="operationComment" name="<portlet:namespace/>operationComment" maxchars="750" cols="100" rows="5" class="required"></textarea>
				    </alepo-core:div>
			    </alepo-core:div>
		    </alepo-core:div>
		    </fieldset>
		  </alepo-core:div>  
	    <alepo-core:div class="actions alepo-card-footer p-3 mx-2">
		    <input type="submit" class="save-button" id="terminateContractSubmitBTN" value="<liferay-ui:message key="SUBMIT"/>" /> 
		    <input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);" />
	    </alepo-core:div>
    </form>
</alepo-core:div>
