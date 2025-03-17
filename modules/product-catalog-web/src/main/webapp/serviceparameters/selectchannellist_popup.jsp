z<%@ include file="../init.jsp" %>
<%@page import="com.alepo.se.crm.subscriber.model.ServicesTransactions"%>
<%@page import="com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil"%>

<head>
	<meta http-equiv="X-UA-Compatible" content="IE=8">
</head>
<%
	Log logger = LogFactoryUtil.getLog("selectchannelList_popup_jsp");
	String packageName = request.getParameter("packageName");
	if(packageName == null)
		packageName = "";
	PortletURL fetchChannel = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	fetchChannel.setParameter("CMD", "getPCChannelList");

	Long userIndex = 0L;
	if(request.getParameter("userIndex")!=null){
		userIndex = Long.parseLong(request.getParameter("userIndex"));
	}
	
	String counter = request.getParameter("counter");
	String previousChannels = request.getParameter("previousChannel");
    previousChannels = (previousChannels == null || previousChannels.equals("null") || previousChannels.equals("undefined") || previousChannels.trim().isEmpty()) ? "" : previousChannels.trim();
	String serviceOptionIndex=request.getParameter("serviceOptionIndex");
	String tableName = (String)request.getAttribute("referenceTableName");
    logger.debug("loginuserid : "+sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEUSERID));
	List<String[]> feesColumnsInfo  = (List<String[]>)request.getAttribute("feesColumnsInfo");
	List<String> additionalFeesHeaderColumns  = (List<String>)request.getAttribute("additionalFeesHeaderColumns");
	List<String> additionalColumns  = (List<String>)request.getAttribute("additionalColumns");
	String decimalPlaces = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "currencyFormat");
	int Index=0;

	Long serviceOptionIndexx = Long.parseLong(serviceOptionIndex);

	List<ServicesTransactions> list = ServicesTransactionsLocalServiceUtil.getServicesTransactions(userIndex,
		serviceOptionIndexx.intValue(), 2);
	List<String> itemList = new ArrayList<String>();
	for (ServicesTransactions transactions : list) {
		itemList.add(transactions.getItem());
	}
	logger.info("Already Purchsed channel: "+itemList);
 	
	String tabsToDisplay = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PCTAGS", "PCItemCategoriesTabs");
	if(tabsToDisplay.length()>0)
	{
	    tabsToDisplay = "All,".concat(tabsToDisplay+",Others");
	}	       
	
%>
<script type="text/javascript">
var selectedChannelsPeriodFee = 0.0;
var selectedChannelsSetupFee = 0.0;
var selectedChannelsDepositFee = 0.0;
var ImagesMap = new Map(); 
var selectedData = [];
var feesArray=[];
let oTablepcChannels;

var tabsToDisplay = '<%=tabsToDisplay%>';

	function getTotalFeeAmount(amount, multiplier) {
        try {
            const numericAmount = parseFloat(amount || 0);
            const numericMultiplier = parseFloat(multiplier || 1);
            const result = numericAmount * numericMultiplier;
            return currencyFormater(result,'<%=decimalPlaces%>');
        } catch (e) {
            console.error("Error in getTotalFeeAmount:", e);
            return '0.00';
        }
    }

    function formatCurrency(amount, decimalPlaces) {
        try {
            const numAmount = parseFloat(amount);
            return isNaN(numAmount) ? "0.00" :  currencyFormater(numAmount,'<%=decimalPlaces%>');
        } catch (e) {
            console.error("Error formatting currency:", e);
            return "0.00";
        }
    }

	
function createFeesHTML(amt, identifier) {
    var numericAmount = parseFloat(amt.replace(/[^0-9.-]+/g, '') || 0).toFixed(2);
    return '<input type="hidden" id="'+identifier+'" value="'+numericAmount+'" data-raw-amount="'+numericAmount+'"/>'+amt;
}

function getRawFeeAmount(elementId) {
    var element = document.getElementById(elementId);
    if (!element) {
        console.warn("Fee element not found:", elementId);
        return 0;
    }
    var rawAmount = element.getAttribute('data-raw-amount') || element.value || '0';
    var numericAmount = parseFloat(rawAmount.replace(/[^0-9.-]+/g, '') || 0);
    return numericAmount;
}
	
	function setCalculatedFees() {
        try {
            const parentWindow = Liferay.Util.getOpener();
            if (!parentWindow) {
                console.error("Parent window not found");
                return;
            }

            try {
                // Format fees with decimal places
                const formatFee = (fee) => {
                    try {
                        const numericFee = parseFloat(fee || 0);
                        return   currencyFormater(numericFee,'<%=decimalPlaces%>');
                    } catch (e) {
                        return '0.00';
                    }
                };

                // Update fees using the parent jQuery directly
                const serviceOptionIndex = '<%=serviceOptionIndex%>';

                // Update period fees
                parentWindow.jQuery('.PeriodFees_' + serviceOptionIndex).html(formatFee(selectedChannelsPeriodFee));
                parentWindow.jQuery('.Actual_PeriodFee_' + serviceOptionIndex).val(selectedChannelsPeriodFee.toFixed(2));

                // Update setup fees
                parentWindow.jQuery('.SetupFees_' + serviceOptionIndex).html(formatFee(selectedChannelsSetupFee));
                parentWindow.jQuery('.Actual_SetupFee_' + serviceOptionIndex).val(selectedChannelsSetupFee.toFixed(2));

                // Update deposit fees
                parentWindow.jQuery('.DepositFees_' + serviceOptionIndex).html(formatFee(selectedChannelsDepositFee));
                parentWindow.jQuery('.Actual_DepositFee_' + serviceOptionIndex).val(selectedChannelsDepositFee.toFixed(2));


            } catch (e) {
                console.error("Error updating fee elements:", e);
                console.error(e.stack);
            }

        } catch (e) {
            console.error("Error in setCalculatedFees:", e);
            console.error(e.stack);
        }
    }

	
function calculateFees(channelName) {
    try {
        var index = feesArray.findIndex(elem => elem.name === channelName);
        if (index !== -1) {
            // Convert values to numbers and add to running totals
            selectedChannelsPeriodFee += parseFloat(feesArray[index].periodFees || 0);
            selectedChannelsSetupFee += parseFloat(feesArray[index].setupFees || 0);
            selectedChannelsDepositFee += parseFloat(feesArray[index].depositFees || 0);

        }
    } catch (e) {
        console.error("Error calculating fees for", channelName, e);
    }
}
	
function setMultipleChannels() {
    try {
        localStorage.setItem("previousFees", JSON.stringify(feesArray));

        // Reset fees
        selectedChannelsPeriodFee = 0.0;
        selectedChannelsSetupFee = 0.0;
        selectedChannelsDepositFee = 0.0;

        let channelList = null;
        const previousChannels = '<%=previousChannels %>';

        // If no channels are selected in this session but we had previous selections, keep them
        if (selectedData.length === 0 && previousChannels && previousChannels.trim() !== '') {
            channelList = previousChannels;
            
            // Recalculate fees based on previous selection
            const prevChannelArray = previousChannels.split(',').filter(ch => ch.trim() !== '');
            for (let i = 0; i < prevChannelArray.length; i++) {
                calculateFees(prevChannelArray[i]);
            }
        } else if (selectedData.length > 0) {
            // Calculate total fees for newly selected channels
            for (let i = 0; i < selectedData.length; i++) {
                calculateFees(selectedData[i]);
                channelList = channelList ? channelList + "," + selectedData[i] : selectedData[i];
            }
        }

        const parentWindow = Liferay.Util.getOpener();
        if (!parentWindow) {
            console.error("Parent window not available");
            return;
        }

        try {
            // Update channel list in parent window
            if (channelList) {
                parentWindow.jQuery('#outputDataId<%=counter%>').val(channelList);
            } else {
                parentWindow.jQuery('#outputDataId<%=counter%>').val('');
            }

            // Update fees
            setCalculatedFees();

            // Close popup
            try {
                if (typeof closePopup === 'function') {
                    closePopup("listsPopup");
                } else {
                    parentWindow.jQuery('.cancel-button').click();
                }
            } catch (closeError) {
                console.error("Error closing popup:", closeError);
            }
        } catch (e) {
            console.error("Error updating parent window:", e);
            console.error(e.stack);
        }
    } catch (e) {
        console.error("Error in setMultipleChannels:", e);
        console.error(e.stack);
    }
}

// modify the selectedChannelPopups function to handle empty selectedData properly
function selectedChannelPopups() {
    try {
        var previousFeesArray = JSON.parse(localStorage.getItem("previousFees")) || [];
        selectedChannelCount = 0;
        var items = $("[name=selectChannel]");
        var selectedChannelName = null;
        var addChannel = "";
        var preChannelSelected = '<%=previousChannels %>';

        // Initialize selectedData with previous channels if it's empty
        if (selectedData.length === 0 && preChannelSelected && preChannelSelected.trim() !== '') {
            var temp = preChannelSelected.split(",").filter(Boolean);
            selectedData = [...temp];

            // Populate feesArray with previous data if available
            for (var i = 0; i < temp.length; i++) {
                var prechannelName = temp[i];
                if (!feesArray.some(item => item.name === prechannelName)) {
                    feesArray.push({
                        "name": prechannelName,
                        "periodFees": 0,
                        "setupFees": 0,
                        "depositFees": 0
                    });
                }
            }
        }

        // Process current selections
        for (var i = 0; i < items.length; i++) {
            if (items[i].checked) {
                selectedChannelName = items[i].value;
                if (!selectedData.includes(selectedChannelName)) {
                    selectedData.push(selectedChannelName);

                    var sChannelId = selectedChannelName.replace(/[^a-zA-Z0-9]/g, '');
                    var periodFee = getFeeValue(selectedChannelName, 'Period');
                    var setupFee = getFeeValue(selectedChannelName, 'Setup');
                    var depositFee = getFeeValue(selectedChannelName, 'Deposit');

                    if (!feesArray.some(ele => ele.name === selectedChannelName)) {
                        feesArray.push({
                            "name": selectedChannelName,
                            "periodFees": periodFee,
                            "setupFees": setupFee,
                            "depositFees": depositFee
                        });
                    }
                }
            }
            if (!items[i].checked && selectedData.includes(items[i].value)) {
                const index = selectedData.indexOf(items[i].value);
                if (index > -1) {
                    selectedData.splice(index, 1);
                }
            }
        }

        // Update UI with selected channels
        if (selectedData.length > 0) {
            for (var i = 0; i < selectedData.length; i++) {
                selectedChannelCount++;
                var channelId = selectedData[i].replace(/[^a-zA-Z0-9]/g, '').toLowerCase();
                addChannel += '<td class="channelIcon" id="channelIcon_' + channelId + '">' +
                    selectedData[i] + '<span onclick="deselectChannel(\'' + selectedData[i] + '\')" ' +
                    'style="cursor:pointer">&nbsp;&nbsp;&nbsp;x</span></td>';
            }
            $("#sChannelsPopups").html(addChannel);
            $("#count").html('<span style="font-weight:600"><liferay-ui:message key="selected_channels" />&nbsp;(' + selectedChannelCount + ')</span>');
        } else {
            $("#sChannelsPopups").empty();
            $(".channelIcon").css('display', 'none');
            $("#count").html('<span style="font-weight:600"><liferay-ui:message key="selected_channels" />&nbsp;(0)</span>');
        }

        updateAllChannelCheckboxState();
    } catch (error) {
        console.error("Error in selectedChannelPopups:", error);
    }
}

	function setAllChannels()
	{
		var purchasedChannel = '<%=itemList%>';
		var items = $("[name=selectChannel]");
		var allItem = $("[name=allChannel]");
		for (i=0; i< items.length; i++)
		{
			if(allItem[0].checked){
				if(!purchasedChannel.includes(items[i].defaultValue)){
					items[i].checked = true;
				}
				else{
					items[i].checked = false;
				}
			}	
			else{
				items[i].checked = false;
			}	
		}
		selectedChannelPopups();
	}
	
	var tableName = '<%=tableName%>';
	var tableQuery = "select 1 from "+tableName+" where 1=1";
	var initialTableQuery = "select 1 from "+tableName+" where 1=1";
	var appFilter = '';
	var channels ='<%=previousChannels %>';	
	
	jQuery(document).ready(function() 
	{
 		createAndAddTabs();
        loadChannelImages().then(function() {

            loadDataTable();

            setTimeout(function() {
                if (oTablepcChannels) {
                    oTablepcChannels.fnDraw();
                }
            }, 500);
        });
 		$('#listContainer').html(getTable());
			loadInnerDatatableCss();
			$('select[name="pcChannelTable_length"]').change(function() {
				setTimeout(function() {
					var items = $("[name=selectChannel]");
					for ( var i=0; i< items.length; i++)
		            {
						if(!items[i].checked)
						{
							$("[name=allChannel]").attr('checked',false);
							break;	
						}
						else
						{
							$("[name=allChannel]").attr('checked',true);
						}
		            }

				}, 500);
			});    

				
		$("#PeriodFeeFromInput").change(function(){
			var multiplier = parseFloat('<%=feesColumnsInfo.get(0)[1]%>');
			var from = parseFloat($("#PeriodFeeFromInput").val());				
			$("[searchcondition=PeriodFeeFrom]").val(from/multiplier);
		});	
		$("#PeriodFeeToInput").change(function(){
			var multiplier = parseFloat('<%=feesColumnsInfo.get(0)[1]%>');				
			var to = parseFloat($("#PeriodFeeToInput").val());				
			$("[searchcondition=PeriodFeeTo]").val(to/multiplier);
		});	
   
		resetData(oTablepcChannels,searchpcChannels);
		
		$('.error').hide();
		var channels ='<%=previousChannels %>';
		 $.ajax({
				type: "POST",
				dataType: "json",
				url: '<%=fetchChannel%>',
				data: {"offerName" : '<%=packageName %>'},
				beforeSend: function(){
					downloading = $(ele).html();
					$(ele).html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
				},
				success: function(json)
				{
					if(json.statusCode == "0")
					{
						$('.dynamicrow').remove();
						$.each(json.additional.rowMap, function (i,obj){                
							var tbl = ('#pcChannelTable');
							var description = '';
							if(obj.description != null && !obj.description.includes('null'))
								description = obj.description;
							var channelisSelected = "";
							if(channels.includes(obj.name))
								channelisSelected = '<td><input type="checkbox" name="selectChannel"  value="'+obj.name+'" checked/></td>';	
							else
								channelisSelected = '<td><input type="checkbox" name="selectChannel"  value="'+obj.name+'" /></td>';
							var $row = '';
							if(i % 2 != 0)
							{
								$row = $('<tr class ="odd dynamicrow">'+
								'<td><img style="width:30px;height:30px;" src="data:image/jpeg;base64,'+obj.imageData+'"/></td>'+
								'<td>'+obj.name+'</td>'+
								'<td>'+description+'</td>'+		
								'<td>'+obj.tags+'</td>'+
								channelisSelected+
								'</tr>');  
							}
							else
							{
								$row = $('<tr class ="even dynamicrow">'+
								'<td><img style="width:30px;height:30px;" src="data:image/jpeg;base64,'+obj.imageData+'"/></td>'+
								'<td>'+obj.name+'</td>'+
								'<td>'+description+'</td>'+	
								'<td>'+obj.tags+'</td>'+
								channelisSelected+
								'</tr>');  
							}			
							$('table> tbody:last').append($row);
						});
						if(json.additional.rowMap.length == 0)  
						{
							$('.dynamicrow').remove();
							$('.error').show();
						}
						
					}
					else
					{
						$('.error').show();
					}
					$(ele).html(downloading);
				},
				error: function(data)
				{
					$('.dynamicrow').remove();
					$(ele).html(downloading);
					$('.error').show();
				},
				
			});
		 });
	 
 	function createAndAddTabs()
 	{
 		var addTabs = "";
   		if(tabsToDisplay.length>0)
   		{	
   			const tabsToDisplayList = tabsToDisplay.split(","); 
   			addTabs = addTabs.concat('<ul id="tabsList" class="tabs ui-tabs">');
   			for (var i=0; i<tabsToDisplayList.length; i++)
   			{
   				var tabName = tabsToDisplayList[i];
 				addTabs = addTabs.concat('<li id="tab-'+i+'"><a href="javascript:loadSpecificCategoryChannels('+"'"+tabName+"');"+'">'+tabName+"</a></li>");
 			}
			addTabs = addTabs.concat('</ul>');

  			$("#tabDiv").html(addTabs);
  			
  			$("#tab-0").attr("class","current");
  			$("#specificCategory").attr("value","All");
  		}
   	}

	function getTable() {
        var str = "";
        str = str + "<table id='pcChannelTable' class='display' >";
        str = str + "<thead>";
        str = str + "	<tr class='portlet-section-header results-header'>";
        str = str + "<th>";
        str = str + "";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="ITEM_NAME" />";
        str = str + "</th>";
        <%if(!("1".equals(feesColumnsInfo.get(0)[0])))
        {%>
        str = str + "<th>";
        str = str + "<liferay-ui:message key="CONTENTRATE_PERIOD_FEE" />";
        str = str + "</th>";
        <%}
        if(!("1".equals(feesColumnsInfo.get(1)[0])))
        {%>
        str = str + "<th>";
        str = str + "<liferay-ui:message key="CONTENTRATE_SETUP_FEE" />";
        str = str + "</th>";
        <%}
        if(!("1".equals(feesColumnsInfo.get(2)[0])))
        {%>
        str = str + "<th>";
        str = str + "<liferay-ui:message key="CONTENTRATE_DEPOSIT_FEE" />";
        str = str + "</th>";
        <%}
        for(int i=0; i<additionalFeesHeaderColumns.size(); i++)
        {
            if (!("1".equals(feesColumnsInfo.get(3+i)[0])))
            {%>
		str = str + "<th>";
        str = str + "<liferay-ui:message key="<%=additionalFeesHeaderColumns.get(i)%>" />";
        str = str + "</th>";	
		<%}
        }%>
        str = str + "<th>";
        str = str + "<liferay-ui:message key="PCITEM_DESCRIPTION" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="ITEM_TAGS" />";
        str = str + "</th>";
		<%for(String column : additionalColumns){%>
		str = str + "<th>";
        str = str + "<liferay-ui:message key="<%=column%>" />";
        str = str + "</th>";	
		<%}%>
        str = str + "<th>";
        str = str + "<input type='checkbox' name='allChannel' onclick='setAllChannels()'/>";
        str = str + "</th>";        
        str = str + "</tr>";
        str = str + "</thead>";
        str = str + "<tbody>";
        str = str + "<tr class='odd'>";
        str = str + "<td colspan='14' class='dataTables_empty' >Loading data from server</td>";
        str = str + "</tr>";
        str = str + "</tbody>";
        str = str + "</table>";
        return str;
    }

	function loadDataTable() {
         oTablepcChannels = jQuery('#pcChannelTable').dataTable({
            "bProcessing": true,
            "bServerSide": true,
            "sAjaxSource": '<%=cleanResourceURL.toString() %>',
            "fnServerData": function(sSource, aoData, fnCallback) {
                        
            var categoryToLoad = $("#specificCategory").val();
            
            if (categoryToLoad!="All")
            {
                var filterCondition = "";
                
                if(categoryToLoad=="Others")
                {
                	filterCondition += "Category is NULL or LTRIM(RTRIM(Category)) = ''";
                }
                else
                {
                	filterCondition += 'Category like "%' + categoryToLoad + '%"';
                }
                
                tableQuery = initialTableQuery + ' AND (' + filterCondition + ')';    
            }
            else
            {
                tableQuery = initialTableQuery;
            }
            
            var ssearch = getSearchCriteria('searchpcChannels');
   
                aoData.push({
                    "name": "processorType",
                    "value": '<%=SQLTableAjaxProcessor.class.getName()%>'
                }, {
                    "name": "queryId",
                    "value": tableQuery
                }, {
                    "name": "appFilter",
                    "value": appFilter
                },
				{ "name": "searchColumns",
				"value": ssearch['SEARCH_COLUMNS']},
				{ "name": "searchValues", 
				"value": ssearch['SEARCH_VALUES']},
				{ "name": "searchConditions",
				"value": ssearch['SEARCH_CONDITIONS']}
				);
                jQuery.getJSON(sSource, aoData, function(json) {
                    fnCallback(json);
                });
            },
            "sPaginationType": "numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
            "aaSorting": [[0, "asc"]],
            "aoColumnDefs": [{
                "sName": "image",
				"bVisible": true,
                "bSortable": false,
                "aTargets": [<%=Index%>],
				"mRender": function(data, type, row) {
                        try {
                            var channelName = row[1]; // Get channel name from second column
                            var imageHtml = ImagesMap.get(channelName);
                            if (!imageHtml) {
                                return '<img style="width:30px;height:30px;" src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAB4AAAAeCAYAAAA7MK6iAAAABmJLR0QA/wD/AP+gvaeTAAAAp0lEQVRIie2U0QqAIAxFz///aHsLn6RH65xOUhFBL4XunuYNxjbGBkJIKTFbSilnc977hznnwznX7FJKcM5rPOyFEMAYAwCUUiCEAAAopaCUQgjhZroTGmNACIFt28AYQ0oJxhistQCAfd9xHAecc8UupdTscZqu676LMV7O2jVqrQEAxhiM4/gVWhP/Bf8dwomttRcl1tpL+SiMMdj3/SG8B1rr7uhZzPQEGn8qTZF3c6YAAAAASUVORK5CYII="/>'; // Placeholder image
                            }
                            return imageHtml;
                        } catch (error) {
                            console.error("Error rendering image for " + row[1], error);
                            return '';
                        }
                    }
            },{
                "sName": "table.CONTENTLABEL",
				"bVisible": true,
                "bSortable": false,                
                "aTargets": [<%=++Index%>]				
            },<%if(!("1".equals(feesColumnsInfo.get(0)[0])))
            {%>{
                   "sName": "table."+'<%=feesColumnsInfo.get(0)[0]%>',
                   "bVisible": true,
                   "bSortable": false,
                   "aTargets": [<%=++Index%>],
                   "mRender": function(data, type, row) {
                       var amount = getTotalFeeAmount(row[<%=Index%>],'<%=feesColumnsInfo.get(0)[1]%>');
                       var chan1 = row[1].replace(/[^a-zA-Z0-9]/g, ''); // Remove special characters
                       return '<span>' + amount + '</span><input type="hidden" id="PeriodFee_' + chan1 +
                              '" class="fee-input period-fee" data-channel="' + row[1] +
                              '" value="' + parseFloat(amount.replace(/[^0-9.-]+/g, '')) + '"/>';
                   }
               },<%}
            if(!("1".equals(feesColumnsInfo.get(1)[0])))
            {%> {
                    "sName": "table."+'<%=feesColumnsInfo.get(1)[0]%>',
                    "bVisible": true,
                    "bSortable": false,
                    "aTargets": [<%=++Index%>],
                    "mRender": function(data, type, row) {
                        var amount = getTotalFeeAmount(row[<%=Index%>],'<%=feesColumnsInfo.get(1)[1]%>');
                        var chan2 = row[1].replace(/[^a-zA-Z0-9]/g, ''); // Remove special characters
                        return '<span>' + amount + '</span><input type="hidden" id="SetupFee_' + chan2 +
                               '" class="fee-input setup-fee" data-channel="' + row[1] +
                               '" value="' + parseFloat(amount.replace(/[^0-9.-]+/g, '')) + '"/>';
                    }
                },<%}
            if(!("1".equals(feesColumnsInfo.get(2)[0])))
            {%> {
                    "sName": "table."+'<%=feesColumnsInfo.get(2)[0]%>',
                    "bVisible": true,
                    "bSortable": false,
                    "aTargets": [<%=++Index%>],
                    "mRender": function(data, type, row) {
                        var amount = getTotalFeeAmount(row[<%=Index%>],'<%=feesColumnsInfo.get(2)[1]%>');
                        var chan3 = row[1].replace(/[^a-zA-Z0-9]/g, ''); // Remove special characters
                        return '<span>' + amount + '</span><input type="hidden" id="DepositFee_' + chan3 +
                               '" class="fee-input deposit-fee" data-channel="' + row[1] +
                               '" value="' + parseFloat(amount.replace(/[^0-9.-]+/g, '')) + '"/>';
                    }
                },
			<%}
            for (int i=3; i<feesColumnsInfo.size();i++)
            {
                if(!("1".equals(feesColumnsInfo.get(i)[0])))
                {%>
			{
                 "sName": "table."+'<%=feesColumnsInfo.get(i)[0]%>',
                 "bVisible": true,
                "bSortable": false,
                "aTargets": [<%=++Index%>] ,
				"fnRender": function(oObj) {
				  var amount =getTotalFeeAmount(row[<%=Index%>],'<%=feesColumnsInfo.get(i)[1]%>');
				  return amount;
                }					
            }, 			
			<%}
                }%>
			{
                "sName": "table.DESCRIPTION",
                 "bVisible": true,
                "bSortable": false,
                "aTargets": [<%=++Index%>]
            }, {  
                "sName": "table.CATEGORY",
                 "bVisible": true,
                "bSortable": false,
                "aTargets": [<%=++Index%>]
            },
		<%for(String column : additionalColumns){%>
			{
                "sName": "table."+'<%=column%>',
                 "bVisible": true,
                "bSortable": false,
                "aTargets": [<%=++Index%>]
            },
		<%}%>
			{
                "sName": "checkbox",
                 "bVisible": true,
                "bSortable": false,
                "aTargets": [<%=++Index%>],
                "mRender": function(data, type, row) {
                    var channelName = row[1]; 
                    var channelsName = channelName.replaceAll(' ', '').toLowerCase();
                    var isSelected = '';

                    if (channels.includes(channelName) || selectedData.includes(channelName)) {
                        isSelected = 'checked';
                    }

                    var itemList = "<%=itemList%>";
                    var checkBoxHtml = '';

                    if (itemList.includes(channelName)) {
                        checkBoxHtml = '<input type="checkbox" name="selectChannel" ' +
                            'id="channelsName_' + channelsName + '" ' +
                            'value="' + channelName + '" ' +
                            isSelected + ' ' +
                            'onclick="selectedChannelPopups()" ' +
                            'disabled="disabled"/>';
                    } else {
                        checkBoxHtml = '<input type="checkbox" name="selectChannel" ' +
                            'id="channelsName_' + channelsName + '" ' +
                            'value="' + channelName + '" ' +
                            isSelected + ' ' +
                            'onclick="selectedChannelPopups()"/>';
                    }

                    setTimeout(function() {
                        var itemsOnPage = document.querySelectorAll("[name=selectChannel]");
                        var allChecked = true;
                        for (var i = 0; i < itemsOnPage.length; i++) {
                            if (!itemsOnPage[i].checked) {
                                allChecked = false;
                                break;
                            }
                        }
                        $("[name=allChannel]").prop('checked', allChecked);
                    }, 200);

                    return checkBoxHtml;
                }
            }
        ],
        "fnDrawCallback": function() {
                      loadInnerDatatableCss();
                      $("[name=selectChannel]").off('change').on('change', function() {
                          selectedChannelPopups();
                      });
                  }
        });
        setTimeout(function () {
  		  preSelectedChannelsList();
  		},500);

    }

		function loadChannelImages() {
            return $.ajax({
                type: "POST",
                dataType: "json",
                url: '<%=fetchChannel%>',
                data: {"offerName" : '<%=packageName %>'},
                beforeSend: function() {
                    $('#itemMessage').html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
                },
                success: function(json) {
                    if (json.statusCode == "0") {
                        ImagesMap.clear();
                        $.each(json.additional.rowMap, function (i, obj) {
                            if (obj && obj.name && obj.imageData) {
                                // Verify base64 data
                                if (!obj.imageData.startsWith("data:image")) {
                                    ImagesMap.set(obj.name, '<img style="width:30px;height:30px;" src="data:image/jpeg;base64,' + obj.imageData + '"/>');
                                } else {
                                    ImagesMap.set(obj.name, '<img style="width:30px;height:30px;" src="' + obj.imageData + '"/>');
                                }
                            }
                        });
                    }
                    $('#itemMessage').html('');
                }
            });
        }

		function validateSearchForm(){
			$('[htmlfor="PeriodFeeInput"]').remove();	
				var to = parseFloat($("#PeriodFeeToInput").val());
				var  from = parseFloat($("#PeriodFeeFromInput").val());					
				if(to < 0 || from < 0)
				{
					$("#PeriodFeeInput").after('<b htmlfor="PeriodFeeInput" generated="true" class="error" style="display: inline;">Please enter numeric positive value</b>');
				}
				else
				{
					setDefaultCategory();
					oTablepcChannels.fnDraw();
				}			
		}

        function getFeeValue(channelName, feeType) {
            var channelId = channelName.replace(/[^a-zA-Z0-9]/g, '');
            var element = document.getElementById(feeType + 'Fee_' + channelId);
            if (element) {
                return parseFloat(element.value || 0);
            }
            return 0;
        }

		function selectedChannelPopups() {
            var previousFeesArray = JSON.parse(localStorage.getItem("previousFees"));
            selectedChannelCount = 0;
            var items = $("[name=selectChannel]");
            var selectedChannelName = null;
            var addChannel = "";
            var preChannelSelected = '<%=previousChannels %>';

            if(channels != undefined) {
                var preChannelSelected = channels;
                var temp = preChannelSelected ? preChannelSelected.split(",") : [];

                for(i=0; i<temp.length; i++) {
                    var prechannelName = temp[i];
                    if(prechannelName && !selectedData.includes(prechannelName)) {
                        selectedData.push(prechannelName);

                        feesArray.push({
                            "name": prechannelName,
                            "periodFees": document.getElementById("PeriodFee_"+prechannelName) ?
                                document.getElementById("PeriodFee_"+prechannelName).value : 0,
                            "setupFees": document.getElementById("SetupFee_"+prechannelName) ?
                                document.getElementById("SetupFee_"+prechannelName).value : 0,
                            "depositFees": document.getElementById("DepositFee_"+prechannelName) ?
                                document.getElementById("DepositFee_"+prechannelName).value : 0
                        });
                    }
                }
            }

            // Process current selections
            for (i=0; i< items.length; i++) {
                if(items[i].checked) {
                    selectedChannelName = items[i].value;
                    if(!selectedData.includes(selectedChannelName)) {
                        selectedData.push(selectedChannelName);

                        var sChannelId = selectedChannelName.replaceAll(' ','');
                        var periodFee = getFeeValue(selectedChannelName, 'Period');
                        var setupFee = getFeeValue(selectedChannelName, 'Setup');
                        var depositFee = getFeeValue(selectedChannelName, 'Deposit');

                        if(!feesArray.some(ele => ele.name === selectedChannelName)) {
                            var periodFeeElem = document.getElementById("PeriodFee_"+sChannelId);
                            var setupFeeElem = document.getElementById("SetupFee_"+sChannelId);
                            var depositFeeElem = document.getElementById("DepositFee_"+sChannelId);

                                feesArray.push({
                                    "name": selectedChannelName,
                                    "periodFees": periodFee,
                                    "setupFees": setupFee,
                                    "depositFees": depositFee
                                });
                        }
                    }
                }
                if(!items[i].checked && selectedData.includes(items[i].value)) {
                    const index = selectedData.indexOf(items[i].value);
                    if(index > -1) {
                        selectedData.splice(index, 1);
                    }
                }
            }

            if(selectedData.length > 0) {
                for(i=0; i<selectedData.length; i++) {
                    selectedChannelCount = selectedData.length;
                    channelId = selectedData[i].replaceAll(' ','').toLowerCase();
                    addChannel += '<td class="channelIcon" id="channelIcon_'+channelId+'">'+
                        selectedData[i]+'<span onclick="deselectChannel(\''+selectedData[i]+'\')" '+
                        'style="cursor:pointer">&nbsp;&nbsp;&nbsp;x</span></td>';
                }
                $("#sChannelsPopups").html(addChannel);
                $("#count").html('<span style="font-weight:600"><liferay-ui:message key="selected_channels" />&nbsp;('+selectedChannelCount+')</span>');
            } else {
                $("#sChannelsPopups").empty();
                $(".channelIcon").css('display', 'none');
                $("#count").html('<span style="font-weight:600"><liferay-ui:message key="selected_channels" />&nbsp;(0)</span>');
            }

            if(channels) {
                var channelsArray = channels.split(',');
                var filteredChannels = channelsArray.filter(channel =>
                    channel && selectedData.includes(channel));
                channels = filteredChannels.join(',');
            }

            var rowsInTable = document.querySelectorAll("#pcChannelTable tbody tr");
            var numberOfRows = rowsInTable.length;
            var hasUncheckedBoxes = Array.from(items).some(item => !item.checked);

            $("[name=allChannel]").prop('checked',
                selectedChannelCount >= numberOfRows && !hasUncheckedBoxes);
        }

		function deselectChannel(channelId) {
		    var rmChannelIcon = channelId.replaceAll(' ', '').toLowerCase();
		    var iconElement = document.getElementById("channelIcon_" + rmChannelIcon);
		    if (iconElement) {
		        iconElement.style.display = 'none';
		    }
		    
		    var rmChanneId = "channelsName_" + rmChannelIcon;
		    var checkboxElement = document.getElementById(rmChanneId);
		    if (checkboxElement) {
		        checkboxElement.checked = false;
		    }
		    
		    for (var i = 0; i < selectedData.length; i++) {
		        if (selectedData[i] == channelId) {
		            selectedData.splice(i, 1);
		            break;
		        }
		    }
		    
		    if (channels !== undefined) {
		        channels = channels.split(",");
		        for (var i = 0; i < channels.length; i++) {
		            if (channels[i] == channelId) {
		                channels.splice(i, 1);
		                break;
		            }
		        }
		        channels = channels.join(",");
		    }
		    
		    selectedChannelPopups();
		}

            function preSelectedChannelsList() {
                try {
                    var previousFeesArray = localStorage.getItem("previousFees");
                    if (previousFeesArray) {
                        previousFeesArray = JSON.parse(previousFeesArray);
                    } else {
                        previousFeesArray = [];
                    }

                    selectedChannelCount = 0;
                    var items = '<%=previousChannels %>';
                    var preChannels = items ? items.split(',').filter(Boolean) : [];
                    var addChannel = "";

                    preChannels.forEach(function(selectedChannelName, i) {
                        if (selectedChannelName) {
                            selectedChannelCount++;
                            var channelId = selectedChannelName.replaceAll(' ', '').toLowerCase();
                            addChannel += '<td class="channelIcon" id="channelName_' + channelId + '">' +
                                selectedChannelName +
                                '<span onclick="deselectChannel(\'' + selectedChannelName + '\')" style="cursor:pointer">&nbsp;&nbsp;&nbsp;x</span></td>';

                            if (previousFeesArray[i]) {
                                feesArray.push({
                                    name: previousFeesArray[i].name,
                                    periodFees: previousFeesArray[i].periodFees,
                                    setupFees: previousFeesArray[i].setupFees,
                                    depositFees: previousFeesArray[i].depositFees
                                });
                            }
                        }
                    });

                    $("#count").html('<span style="font-weight:600"><liferay-ui:message key="selected_channels"/>' +
                        ' (' + selectedChannelCount + ')</span>');
                    $("#sChannelsPopups").html(addChannel);

                    updateAllChannelCheckboxState();
                } catch (error) {
                    console.error("Error in preSelectedChannelsList:", error);
                }
            }

            // Add helper function to update all channel checkbox state
            function updateAllChannelCheckboxState() {
                var listofitems = $("[name=selectChannel]");
                var allChecked = true;

                listofitems.each(function() {
                    if (!this.checked) {
                        allChecked = false;
                        return false;
                    }
                });

                $("[name=allChannel]").prop('checked', allChecked);
            }

            function resetData(oTablepcChannels, searchFormId) {
                try {
                    $('#' + searchFormId)[0].reset();

                    // Clear custom input fields that might not be part of the form
                    $('#PeriodFeeFromInput').val('');
                    $('#PeriodFeeToInput').val('');

                    $('[searchcondition="PeriodFeeFrom"]').val('');
                    $('[searchcondition="PeriodFeeTo"]').val('');

                    $('#CONTENTLABELCHECK').val('eq');

                    // Reset the datatable
                    if (oTablepcChannels) {
                        oTablepcChannels.fnFilter('');

                        var columns = oTablepcChannels.fnSettings().aoColumns;
                        for (var i = 0; i < columns.length; i++) {
                            oTablepcChannels.fnFilter('', i);
                        }

                        setDefaultCategory();

                        selectedData = [];
                        feesArray = [];

                        // Clear selected channels display
                        $("#sChannelsPopups").empty();
                        $("#count").html('<span style="font-weight:600"><liferay-ui:message key="selected_channels" /> (0)</span>');

                        $("[name=allChannel]").prop('checked', false);

                        $("[name=selectChannel]").prop('checked', false);

                        oTablepcChannels.fnDraw();
                    }

                    $('.error').hide();
                    $('[htmlfor="PeriodFeeInput"]').remove();

                } catch (error) {
                    console.error("Error in resetData:", error);
                }
            }

    $('.reset-button').on('click', function(e) {
        e.preventDefault();
        resetData(oTablepcChannels, 'searchpcChannels');
    });

   function loadSpecificCategoryChannels(category) {
       try {
           $("li").removeClass("current");
           $("#specificCategory").val(category);

           var categoryIndex = (tabsToDisplay.split(",")).indexOf(category);

           if(categoryIndex > -1) {
               $("#tab-"+categoryIndex).addClass("current");
           }

           $("[name=allChannel]").prop('checked', false);
            oTablepcChannels.fnDraw();
       } catch (error) {
           console.error("Error in loadSpecificCategoryChannels:", error);
       }
   }

   function setDefaultCategory() {
       try {
           if(tabsToDisplay && tabsToDisplay.length > 0) {
               $("li").removeClass("current");
               $("#tab-0").addClass("current");
               $("#specificCategory").val("All");
           }
        oTablepcChannels.fnDraw();
       } catch (error) {
           console.error("Error in setDefaultCategory:", error);
       }
   }
   
</script>
<style>
input[type="number"]{
	background-repeat: no-repeat;
    border: 1px solid;
    border-color: #BFBFBF #DEDEDE #DEDEDE #BFBFBF;
    font: 1em Arial,Helvetica,Verdana,sans-serif;
    padding: 3px 3px;
}

#selectChannelsActions{
	padding-top:20px;
}

.channelIcon{
	height:27px;
	border:0px;
	color: white;
	background: var(--alepo-color500);
	border-radius: 8px;
	display: inline-block;
	line-height: 27px;
    padding-left: 10px;
    padding-right: 10px;
	margin-right: 5px;
    margin-bottom: 5px;
    margin-top: 5px;
}

.categoryTabs {
    width: 100%;
}

.tabs {
    list-style: none;
    padding: 0;
    margin: 0;
    display: flex;  /* Makes items display horizontally */
    flex-wrap: wrap; /* Allows wrapping on smaller screens */
}

.tabs li {
    margin: 0;
    padding: 0;
}

.tabs li a {
    display: block;
    padding: 10px 20px;
    text-decoration: none;
    color: var(--alepo-color1000) !important;
    border: 1px solid transparent;
    margin-bottom: -1px;
    transition: all 0.3s ease;
}

.tabs li.current a {
    border-bottom: 2px solid var(--alepo-color500);
    border-radius: 4px 4px 0 0;
}
</style>

<input type="hidden" id ="index" name="indexData">
<div id="search-list-panel">
	<div class="card">
      <div class="alepo-list-search alepo-card-header card-header collapsed card-header-padding border-bottom card-border-color" data-toggle="collapse" data-target="#collapse-search-panel" aria-expanded="true">
        <a class="accordion-toggle generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapse-search-panel"><liferay-ui:message key="SEARCH"/></a>
      </div>

      <div id="collapse-search-panel" class="collapse show" data-parent="#search-accordion">
        <div class="card-body">
          <input type="hidden" id="index" name="indexData">
          <form id="searchpcChannels" class="searchForm" novalidate="novalidate" autocomplete="off">
            <div class="form-group">
              <div class="row px-4">
                <!-- Item Name Field -->
                <div class="col-md-4">
                  <label for="contentLabel"><liferay-ui:message key="ITEM_NAME" /></label>
                  <br>
                  <div class="form-group search-field-group input-group">
                    <div class="input-group-prepend">
                      <select class="search-condition-select form-control" id="CONTENTLABELCHECK">
                        <option value="eq">Is</option>
                        <option value="like">Contains</option>
                      </select>
                    </div>
                    <input class="search form-control" type="text" maxlength="50" name="table.CONTENTLABEL" searchCondition="CONTENTLABELCHECK">
                  </div>
                </div>

                <!-- Period Fee Range Fields -->
                <div class="col-md-8">
                  <label><liferay-ui:message key="CONTENTRATE_PERIOD_FEE" /></label>
                  <br>
                  <div class="row">
                    <div class="col-md-6">
                      <div class="form-group search-field-group input-group">
                        <select id="PeriodFeeFrom" style="display:none;">
                          <option value="ge">Greater Than Equals</option>
                        </select>
                        <input type="text" placeholder="From"
                               class="form-control positiveNumber"
                               id="PeriodFeeFromInput"
                               pattern="[0-9]*(\.[0-9]+)?"
                               oninput="this.value = this.value.replace(/[^0-9.]/g, '')">
                        <input type="text" placeholder="From"
                               class="search form-control"
                               name="table.<%=feesColumnsInfo.get(0)[0]%>"
                               searchcondition="PeriodFeeFrom"
                               style="display:none;">
                      </div>
                    </div>
                    <div class="col-md-6">
                      <div class="form-group search-field-group input-group">
                        <select id="PeriodFeeTo" style="display:none;">
                          <option value="le">Less Than Equals</option>
                        </select>
                        <input type="text" placeholder="To"
                               class="form-control positiveNumber"
                               id="PeriodFeeToInput"
                               pattern="[0-9]*(\.[0-9]+)?"
                               oninput="this.value = this.value.replace(/[^0-9.]/g, '')">
                        <input type="text" placeholder="To"
                               id="PeriodFeeInput"
                               class="search form-control"
                               name="table.<%=feesColumnsInfo.get(0)[0]%>"
                               searchcondition="PeriodFeeTo"
                               style="display:none;">
                      </div>
                    </div>
                  </div>
                </div>
              </div>

              <!-- Footer with Buttons -->
              <div class="alepo-card-footer px-3 pt-3 card-footer-padding d-flex flex-row-reverse row border-top">
                <button type="submit" id="search-button" class="search-button btn btn-primary" onclick="validateSearchForm();return false;">
                  <i class="fa-solid fa-magnifying-glass btn-icon"></i> <liferay-ui:message key="SEARCH"/>
                </button>
                <button type="button" class="reset-button btn btn-outline-secondary" onclick="resetData(oTablepcChannels,'searchpcChannels');preSelectedChannelsList();">
                  <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET"/>
                </button>
              </div>
            </div>
          </form>
        </div>
      </div>
    </div>
    <div class="card mx-1">
    <form id="alepo-list" name="<portlet:namespace/>fm" method="post">
    <div class="alepo-list-header">
        <div class="col-auto generic-text-color list-header-align">
            <label id="count"></label><div id="itemMessage" ></div>
        </div>
    </div>
    <div class="alepo-list-body pb-5">
        <div id="channelContainer">
            <table id="sChannelsPopupstTable">
                <tr id="sChannelsPopups">

                </tr>
            </table>
        </div>

        <div class="categoryTabs">
            <input type="hidden" id="specificCategory"/>
            <div id="tabDiv">
            </div>
        </div>

        <div id="listContainer" class="alptablewrapper">
        </div>
        <div id="selectChannelsActions" class="actions">
            <alepo-core:button id="add-select-channel" class="add-button  float-right" languageKey="ADD" iconClass="fa-solid fa-plus btn-icon"  onclick="setMultipleChannels();"/>
            <alepo-core:button id="close-channel" class="cancel-button  float-right" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon"  onclick='closePopup("listsPopup");'/>
        </div>
	</div>
</div>
</form>
</div>