












<%@ include file="../init.jsp" %>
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
	String previousChannels=request.getParameter("previousChannel");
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

var tabsToDisplay = '<%=tabsToDisplay%>';

	function getTotalFeeAmount(amount,multiplier)
	{
		var amt = parseFloat(amount) * parseFloat(multiplier);		
		return currencyFormater(amt,'<%=decimalPlaces%>');
	}			
	
	function createFeesHTML(amt,identifier){
	  return '<input type="hidden" id="'+identifier+'" value="'+amt+'"/>'+amt;
	}
	
	function calculateFees(channelName)
	{
		var index = feesArray.findIndex(elem => elem.name === channelName);
		selectedChannelsPeriodFee += parseFloat(feesArray[index].periodFees?feesArray[index].periodFees:0);
		selectedChannelsSetupFee += parseFloat(feesArray[index].setupFees?feesArray[index].setupFees:0);
		selectedChannelsDepositFee += parseFloat(feesArray[index].depositFees?feesArray[index].depositFees:0);
	}
	
	function setCalculatedFees()
	{		
		jQuery('#service-renderer .PeriodFees_<%=serviceOptionIndex%>').html(currencyFormater(selectedChannelsPeriodFee,'<%=decimalPlaces%>'));
		jQuery('#service-renderer .SetupFees_<%=serviceOptionIndex%>').html(currencyFormater(selectedChannelsSetupFee,'<%=decimalPlaces%>'));
		jQuery('#service-renderer .DepositFees_<%=serviceOptionIndex%>').html(currencyFormater(selectedChannelsDepositFee,'<%=decimalPlaces%>'));
		jQuery('#service-renderer .Actual_PeriodFee_<%=serviceOptionIndex%>').attr('value',currencyFormater(selectedChannelsPeriodFee,'<%=decimalPlaces%>'));
		jQuery('#service-renderer .Actual_SetupFee_<%=serviceOptionIndex%>').attr('value',currencyFormater(selectedChannelsSetupFee,'<%=decimalPlaces%>'));
		jQuery('#service-renderer .Actual_DepositFee_<%=serviceOptionIndex%>').attr('value',currencyFormater(selectedChannelsDepositFee,'<%=decimalPlaces%>'));
	}

	}
	
	function setMultipleChannels()
	{
		localStorage.setItem("previousFees", JSON.stringify(feesArray));
		selectedChannelsPeriodFee=selectedChannelsSetupFee=selectedChannelsDepositFee=0.0;
		var channelList = null;
		for (i=0; i< selectedData.length; i++)
		{
			calculateFees(selectedData[i]);
			if(channelList == null)
				channelList = selectedData[i];
			else
				channelList = channelList + "," + selectedData[i];
		}
		jQuery('#service-renderer #outputDataId<%=counter%>' ).val(channelList);
		if(channelList != null){
			jQuery('#outputDataId<%=counter%>').val(channelList);
		}
		else{
			jQuery('#outputDataId<%=counter%>').val('');
		}
		setCalculatedFees();
		$('#channelList .cancel-button').click();
		$('#selectChannelsActions .cancel-button').click();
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
 		loadChannelImages();
 		$('#listContainer').html(getTable());   
			loadDataTable(); 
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
        var searchColumnsChild = '';
        var searchValuesChild = '';
        var searchConditionsChild = '';
        //code to start data Table

        TableToolsInit.sSwfPath = swfPath;
        TableToolsInit.oFeatures.bPrint = false;
        TableToolsInit.oFeatures.bCopy = false;
        TableToolsInit.oFeatures.bXls = false;
        oTablepcChannels = jQuery('#pcChannelTable').dataTable({			
            "bProcessing": true,
            "bServerSide": true,
            "sAjaxSource": serverProcessingPath,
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
							if (json.iTotalDisplayRecords == 0){
								showSearch('#searchpcChannels','#alepo-list');
							}
							else{
								hideSearch('#searchpcChannels','#alepo-list');
							}					
                    fnCallback(json);
                });
            },
            "sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
            "aaSorting": [[0, "asc"]],
            "aoColumnDefs": [{
                "sName": "image",
				"bVisible": true,
                "bSortable": false,                
                "aTargets": [<%=Index%>],
				"fnRender": function(oObj) {
				  return ImagesMap.get(row[1]);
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
				"fnRender": function(oObj) {					
				  var amount= getTotalFeeAmount(row[<%=Index%>],'<%=feesColumnsInfo.get(0)[1]%>');
				  var chan1 = row[1].replaceAll(' ','');
				  return createFeesHTML(amount,"PeriodFee_"+chan1);
                }				
            },<%}
            if(!("1".equals(feesColumnsInfo.get(1)[0])))
            {%> {
                 "sName": "table."+'<%=feesColumnsInfo.get(1)[0]%>',
                 "bVisible": true,
                "bSortable": false,
                "aTargets": [<%=++Index%>],
				"fnRender": function(oObj) {
				  var amount =getTotalFeeAmount(row[<%=Index%>],'<%=feesColumnsInfo.get(1)[1]%>');
				  var chan2 = row[1].replaceAll(' ','');
				  return createFeesHTML(amount,"SetupFee_"+chan2);
                }				
            },<%} 
            if(!("1".equals(feesColumnsInfo.get(2)[0])))
            {%> {
                 "sName": "table."+'<%=feesColumnsInfo.get(2)[0]%>',
                 "bVisible": true,
                "bSortable": false,
                "aTargets": [<%=++Index%>] ,
				"fnRender": function(oObj) {
				  var amount =getTotalFeeAmount(row[<%=Index%>],'<%=feesColumnsInfo.get(2)[1]%>');
				  var chan3 = row[1].replaceAll(' ','');
				  return createFeesHTML(amount,"DepositFee_"+chan3);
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
                "fnRender": function(oObj) {
					var isSelected = '';
					if(channels.includes(row[1]) || selectedData.includes(row[1]))
					{
						isSelected ='checked';
					}
					channelsName=row[1].replaceAll(' ','').toLowerCase();
					var checkBoxHtml ="";
					var itemList = "<%=itemList%>";
					if(itemList.includes(row[1])){
						checkBoxHtml = '<td><input type="checkbox" name="selectChannel" id="channelsName_'+channelsName+'" value="'+row[1]+'" '+isSelected+' onclick="selectedChannelPopups()" disabled=disabled/></td>';
					}
					else{
						checkBoxHtml = '<td><input type="checkbox" name="selectChannel" id="channelsName_'+channelsName+'" value="'+row[1]+'" '+isSelected+' onclick="selectedChannelPopups()"/></td>';
					}
					setTimeout(function () {
						var itemsOnPage = document.querySelectorAll("[name=selectChannel]");
						for (var i = 0; i < itemsOnPage.length; i++) {
						if (!itemsOnPage[i].checked) {
						$("[name=allChannel]").attr('checked',false);
						 break;
						}
						else{
							$("[name=allChannel]").attr('checked',true);	
						}
						}
						},200);

					return checkBoxHtml;
                }
            }]
        });
        // code end to populate dataTable
        setTimeout(function () {
  		  preSelectedChannelsList();
  		},500);

    }
	
		function loadChannelImages(){		    
				var ele='#itemMessage';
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
						$.each(json.additional.rowMap, function (i,obj){
							ImagesMap.set(obj.name, '<img style="width:30px;height:30px;" src="data:image/jpeg;base64,'+obj.imageData+'"/>');
						});
						if(json.additional.rowMap.length == 0)
						{							
						}						
					}
					else
					{			
						
					}  
					$(ele).html(downloading);
					oTablepcChannels.draw(true);
				},
				error: function(data)
				{				  
				},				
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
					oTablepcChannels.draw(true);                      
				}			
		}

		function selectedChannelPopups(){
			var previousFeesArray = JSON.parse(localStorage.getItem("previousFees"));
			selectedChannelCount = 0 ;
			var items = $("[name=selectChannel]");
			var selectedChannelName = null;
			var addChannel = "";
			var preChannelSelected = '<%=previousChannels %>';
			if(channels != undefined)
			{
			var preChannelSelected =channels;
			var temp = '';
			if(preChannelSelected !=''){
				temp = preChannelSelected.split(",");
			}
							
			for(i=0; i<temp.length;i++){
				var prechannelName=temp[i];
					if(!selectedData.includes(prechannelName)){
						selectedData.push(prechannelName);

					
					feesArray.push({
						"name": prechannelName,
						"periodFees":document.getElementById("PeriodFee_"+prechannelName)?document.getElementById("PeriodFee_"+prechannelName).value:0,
						"setupFees":document.getElementById("SetupFee_"+prechannelName)?document.getElementById("SetupFee_"+prechannelName).value:0,
						"depositFees":document.getElementById("DepositFee_"+prechannelName)?document.getElementById("DepositFee_"+prechannelName).value:0

					})
				}	
			}
			}
			for (i=0; i< items.length; i++)
			{
				if(items[i].checked)
				{
					selectedChannelName=items[i].value;
					if(selectedData.length<=0){
						selectedData.push(selectedChannelName);
					}else{
						if(selectedData.includes(selectedChannelName)){}
						else{
							selectedData.push(selectedChannelName);
						}
					}
					var sChannelId = selectedChannelName.replaceAll(' ','');
					if(feesArray.length == 0){
						feesArray.push({
							"name":selectedChannelName,
							"periodFees":document.getElementById("PeriodFee_"+sChannelId)?document.getElementById("PeriodFee_"+sChannelId).value:0,
							"setupFees": document.getElementById("SetupFee_"+sChannelId)?document.getElementById("SetupFee_"+sChannelId).value:0,
							"depositFees":document.getElementById("DepositFee_"+sChannelId)?document.getElementById("DepositFee_"+sChannelId).value:0
						})
					}else{
						if(feesArray.some(ele => ele.name === selectedChannelName)){
							//do nothing same channel appear
						}
						else{
							feesArray.push({
								"name":selectedChannelName,
								"periodFees":document.getElementById("PeriodFee_"+sChannelId)?document.getElementById("PeriodFee_"+sChannelId).value:0,
								"setupFees": document.getElementById("SetupFee_"+sChannelId)?document.getElementById("SetupFee_"+sChannelId).value:0,
								"depositFees":document.getElementById("DepositFee_"+sChannelId)?document.getElementById("DepositFee_"+sChannelId).value:0
							});
						}
					}
				}
				if(!items[i].checked && selectedData.includes(items[i].value)){
					for(j=0;j<=selectedData.length;j++){
						if(items[i].value == selectedData[j]){
							selectedData.splice(j,1);
						}	
					}
				}
			}
			
			for(i=0;i<selectedData.length;i++){
				selectedChannelCount=selectedData.length;
				channelId = selectedData[i].replaceAll(' ','').toLowerCase();
				addChannel=addChannel.concat('<td class="channelIcon" id="channelIcon_'+channelId+'">'+selectedData[i]+'<span onclick="deselectChannel('+"'"+selectedData[i]+"'"+')" style="cursor:pointer">&nbsp;&nbsp;&nbsp;x</span></td>');
				$("#count").html('<span style="font-weight:600"><liferay-ui:message key="selected_channels" />('+selectedChannelCount+')</span>');
				var sPopup = "#sChannelsPopups";
				$(sPopup).html(addChannel);
			}
			if(selectedData.length == 0){
				$(".channelIcon").css('display', 'none');
			}
			$("#count").html('<span style="font-weight:600"><liferay-ui:message key="selected_channels" />&nbsp;('+selectedChannelCount+')</span>');
			var rowsInTable = document.querySelectorAll("#pcChannelTable tbody tr");
			var numberOfRows = rowsInTable.length;
			var deselectChannelCount;
			for(i=0; i< items.length; i++)
			{
				if(!items[i].checked){
					deselectChannelCount = true;
					break;
				}
			}
			if(channels)
			{
			 var channelsArray = channels.split(',');
			 var filteredChannels = [];
			for(var i=0 ; i<channelsArray.length; i++)
		    {
				if(selectedData.includes(channelsArray[i]))
				{
					filteredChannels.push(channelsArray[i]);
				}
			}
			channels = filteredChannels.join(',');
		    }
			if(selectedChannelCount >= numberOfRows && !deselectChannelCount)
			{

				$("[name=allChannel]").attr('checked',true);
			}else{
				$("[name=allChannel]").attr('checked',false);
			}
		}

		function deselectChannel(channelId){
			var rmChannelIcon = channelId.replaceAll(' ','').toLowerCase();
			$("#channelIcon_"+rmChannelIcon).css('display','none');
			var rmChanneId ="channelsName_"+rmChannelIcon;
			if(document.getElementById(rmChanneId)){
				var removeChannelId = document.getElementById(rmChanneId).checked = false;
			}			
			for(i=0;i<selectedData.length;i++){
				if(selectedData[i] == channelId){
					selectedData.splice(i,1);
				}
			}
			if(channels != undefined)
			{
			  channels=channels.split(",");
			for(var i=0 ; i< channels.length ; i++)
			{
			  if(channels[i] == channelId)
			  {
				channels.splice(i, 1);
			  }
			}
			 channels=channels.join(",");
		    }

			selectedChannelPopups();
		}

		function preSelectedChannelsList(){
			var previousFeesArray = JSON.parse(localStorage.getItem("previousFees"));
			selectedChannelCount = 0 ;
			var items = '<%=previousChannels %>';
			var preChannels = items.split(',');
			var selectedChannelName = null;
			var addChannel = "";
			
			for (i=0; i< preChannels.length; i++)
			{
				if(preChannels[i] !=''){
					selectedChannelCount++;
					selectedChannelName=preChannels[i];
					var channelId = selectedChannelName.replaceAll(' ','').toLowerCase();
					addChannel=addChannel.concat('<td class="channelIcon" id="channelName_'+channelId+'">'+selectedChannelName+'<span onclick="deselectChannel('+"'"+selectedChannelName+"'"+')" style="cursor:pointer">&nbsp;&nbsp;&nbsp;x</span></td>');
					feesArray.push({
						"name":previousFeesArray[i].name,
						"periodFees":previousFeesArray[i].periodFees,
						"setupFees":previousFeesArray[i].setupFees ,
						"depositFees":previousFeesArray[i].depositFees
					})
				}
			}
			$("#count").html('<span style="font-weight:600"><liferay-ui:message key="selected_channels"/>'+' ('+selectedChannelCount+')</span>');
			var sPopup = "#sChannelsPopups";
			$(sPopup).html(addChannel);	
			var listofitems = $("[name=selectChannel]");
			for ( var i=0; i< listofitems .length; i++)
			{
				if(!listofitems[i].checked)
				{
					$("[name=allChannel]").attr('checked',false);
					break;	
				}
				else
				{
				   $("[name=allChannel]").attr('checked',true);
				}
			}
		}

		function resetData(oTablepcChannels,searchpcChannels)
		{
			doReset(oTablepcChannels,'searchpcChannels');
			setDefaultCategory();
			selectedData=[];
			feesArray=[];
		}

   function loadSpecificCategoryChannels(category)
   {
	   $("li").removeClass("current");
	   $("#specificCategory").attr("value",category);
	   
	   var categoryIndex = (tabsToDisplay.split(",")).indexOf(category);
	   
	   if(categoryIndex > -1)
	   {
		   $("#tab-"+categoryIndex).attr("class","current");
	   }
	   $("[name=allChannel]").attr('checked',false);
	   oTablepcChannels.draw(true);   
   }
   
   function setDefaultCategory()
   {
       if(tabsToDisplay.length>0)
       {
          $("li").removeClass("current");
          $("#tab-0").attr("class","current");
          $("#specificCategory").attr("value","All");  
       }
	   oTablepcChannels.draw(true);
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
	background: #6495ED;
	border-radius: 8px;
	display: inline-block;
	line-height: 27px;
    padding-left: 10px;
    padding-right: 10px;
	margin-right: 5px;
}
</style>

<input type="hidden" id ="index" name="indexData">
<div id="search-list-panel">
	<fieldset >
		
	
        <form id="searchpcChannels" class="searchForm" >
		<div class="taglib-search-iterator row px-4">
	<div class="col-md-6 pb-2">
		<div class="row">
			<label><liferay-ui:message key="ITEM_NAME" /></label><br/>
			<select id="CONTENTLABELCHECK"  style="min-width: 72px">
				<option value="eq">Is</option>				
				<option value="like">Contains</option>
			</select>
			<input class="search"  type="text" maxlength="50" name="table.CONTENTLABEL" size="18" searchCondition="CONTENTLABELCHECK"/>
		</div>	
		<div class="row">
			<label><liferay-ui:message key="CONTENTRATE_PERIOD_FEE" /></label><br/>
			<select id="PeriodFeeFrom"  style="display:none;">
					 <option value="ge">greaterThan</option>
			</select>
			<input type="text" placeholder="From" class="positiveNumber" id="PeriodFeeFromInput" pattern="[0-9]*(\.[0-9]+)?" oninput="this.value = this.value.replace(/[^0-9.]/g, '');">
			<input type="text" placeholder="From" class="search" name="table.<%=feesColumnsInfo.get(0)[0]%>" searchcondition="PeriodFeeFrom" style="display:none;">
			<select id="PeriodFeeTo"  style="display:none;">
					 <option value="le">less than</option>
			</select>
			<input type="text" placeholder="To" class="positiveNumber" id="PeriodFeeToInput" pattern="[0-9]*(\.[0-9]+)?" oninput="this.value = this.value.replace(/[^0-9.]/g, '');">
			<input type="text" placeholder="To" id="PeriodFeeInput" class="search" name="table.<%=feesColumnsInfo.get(0)[0]%>" searchcondition="PeriodFeeTo" style="display:none;">
		</div>	
		</div>
		</div>
		<br>
		<hr>
		<br>
		<input id="search-button" class="search-button" type="submit" value="Search" onclick="validateSearchForm();return false;">
		<input class="reset-button" type="button" value="Reset" onclick="resetData(oTablepcChannels,'searchpcChannels');preSelectedChannelsList();">
		<input class="hide-search" type="button" value="Hide Filters" onclick="hideSearch('#searchpcChannels','#alepo-list');">
     </form>
	</fieldset>
	
	<form id="alepo-list" name="<portlet:namespace/>fm" method="post">
	<br>	
	<div  class="actions">
		<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchpcChannels','#alepo-list');" />	
	</div>		
	<br>
	<fieldset>		
		<div id="itemMessage" ></div>
		<div id="channelContainer">
			<div style="margin-bottom: 10px;">
				<label id="count" style="margin-bottom: 10px;"></label>
			</div>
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
   
		<div id="listContainer">
		</div>
		<br>
		<div id="selectChannelsActions" class="actions">	
			<alepo-core:button class="add-button" languageKey="ADD" iconClass="fa-solid fa-plus btn-icon"  onclick="setMultipleChannels();"/>
			<alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon"  onclick="Liferay.Popup.close(this);"/>
		</div>		
		<br>
	</fieldset>
</form> 
</div>