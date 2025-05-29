<%@ include file="../init.jsp"%>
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
		
		var serviceDetailTR = 
        "<div class='service-header mb-2'>" +
        "   <strong>[SERVICE_DETAIL]</strong>" +
        "</div>";
    
    var serviceOptionFees = 
        "<div class='fee-item mb-2'>" +
        "   <div class='row'>" +
        "       <div class='col-md-4'>[FEE_NAME]</div>" +
        "       <div class='col-md-8'>[CURRENCY_SYMBOL] [FEE_AMOUNT]</div>" +
        "   </div>" +
        "</div>";
									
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
		
		var tfServiceDetailTR = 
        "<div class='service-header mb-2'>" +
        "   <strong>[SERVICE_DETAIL]</strong>" +
        "   <input type='hidden' name='[TFSERVICE_INDEX_SERVICE_ROW]' value='[SERVICE_INDEX]'></input>" +
        "   <input type='hidden' value='[SERVICE_OPTION_INDEX]' name='[TFSERVICE_OPTION_INDEX_SERVICE_ROW]'></input>" +
        "</div>";

    var tfServiceOptionFees = 
        "<div class='fee-item mb-3'>" +
        "   <div class='row'>" +
        "       <div class='col-md-4'>[FEE_NAME]</div>" +
        "       <div class='col-md-8'>[CURRENCY_SYMBOL] [FEE_AMOUNT]</div>" +
        "   </div>" +
        "   <div class='row mt-2'>" +
        "       <div class='col-md-12'>" +
        "           <label class='mr-2'><liferay-ui:message key='WAIVE_OFF'/></label>" +
        "           <div class='input-group'>" +
        "               <input type='text' name='[TFWAIVE_FEE_AMOUNT_SERVICE_FEE_CHILD]' " +
        "                      class='waiverfeesAmount number form-control' " +
        "                      onchange='calcualateFeesToBePaid(this)'></input>" +
        "               <input type='hidden' value='[FEE_TYPE_INDEX]' name='[TFFEE_TYPE_INDEX_SERVICE_FEE_CHILD]'></input>" +
        "               <input type='hidden' value='[FEE_TYPE_GLCODE]' name='[TFFEE_GLCODE_SERVICE_FEE_CHILD]'></input>" +
        "           </div>" +
        "       </div>" +
        "   </div>" +
        "</div>";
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
        <alepo-core:div class="card-body">
            <alepo-core:div class="row mb-3" dependson="terminationMSG">
                <alepo-core:div class="col-12">
                    <label>
                        <liferay-ui:message key="YOU_HAVE_SUBSCRIBED_TO_A_CONTRATUAL_PLAN"/>&nbsp;"${contractName}"&nbsp;
                        <liferay-ui:message key="FROM"/>&nbsp;${contractFromDate}
                        <liferay-ui:message key="TO"/>&nbsp;${contractToDate}.
                        <br/>
                        <liferay-ui:message key="TERMINATION_REMAINING_MONTH"/>&nbsp;${remainingMonths}&nbsp;<liferay-ui:message key="MONTHS"/>!
                    </label>
                </alepo-core:div>
            </alepo-core:div>
            
            <alepo-core:div class="row mb-4" dependson="terminationMSG">
                <alepo-core:div class="col-12 ml-1">
                    <liferay-ui:message key="THE_EARLY_TERMINATION_FEE_TOBE_PAID"/>&nbsp;
                    <span>${currencySymbolTC}</span>
					<span class="feeToPaid" id="feesToBePaid">0</span>
                </alepo-core:div>
            </alepo-core:div>
            
            <alepo-core:div class="card mb-4">
                <alepo-core:div class="card-header">
                    <label><alepo-core:message key="CURRENT_CONTRACT_DETAILS" /></label>
                </alepo-core:div>
                <alepo-core:div class="card-body">
                    <alepo-core:div class="row">
                        <alepo-core:div id="terminateFeeListConfiguration" class="col-12">
                        </alepo-core:div>
                    </alepo-core:div>
                </alepo-core:div>
            </alepo-core:div>
            
            <alepo-core:div class="card mb-4">
                <alepo-core:div class="card-header">
                    <label><alepo-core:message key="REVISED_FEE_FOR_THE" />&nbsp;${subscriberPlanName}</label>
                </alepo-core:div>
                <alepo-core:div class="card-body">
                    <alepo-core:div class="row">
                        <alepo-core:div id="revisedServicesFeesListConfiguration" class="col-12">
                        </alepo-core:div>
                    </alepo-core:div>
                </alepo-core:div>
            </alepo-core:div>
            
            <alepo-core:div class="form-group">
                <label for="operationComment">
                    <liferay-ui:message key="COMMENTS" /><span class="text-danger">*</span>
                </label>
                <textarea id="operationComment" name="<portlet:namespace/>operationComment" 
                          maxchars="750" rows="5" class="form-control required width100"></textarea>
            </alepo-core:div>
        </alepo-core:div>
        
        <alepo-core:div class="actions alepo-card-footer mx-2">
			<button type="submit" class="save-button" id="terminateContractSubmitBTN"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SUBMIT"/>
			</button>
			<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
			</button>
	    </alepo-core:div>
    </form>
</alepo-core:div>