<%@ include file="../../init.jsp"%>
<%
	String recId = (String) request.getParameter("recId");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
	String subscriberId = subscriber.getSubscriberId();

	PortletURL accumulatedUsageURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	accumulatedUsageURL.setParameter("mvcPath", "/360customerview/accountsummary/pcrfaccumulatedusage_view.jsp");
	accumulatedUsageURL.setParameter("CMD", "getAccumulatedUsage");
	accumulatedUsageURL.setParameter("callMethod", "getLimits");
	
	PortletURL sharedLimitUsageURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	sharedLimitUsageURL.setParameter("mvcPath", "/360customerview/accountsummary/pcrfaccumulatedusage_view.jsp");
	sharedLimitUsageURL.setParameter("CMD", "getSharedUsage");
	sharedLimitUsageURL.setParameter("callMethod", "getSharedLimits");
	
	PortletURL dataPassUsageURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	dataPassUsageURL.setParameter("mvcPath", "/360customerview/accountsummary/pcrfaccumulatedusage_view.jsp");
	dataPassUsageURL.setParameter("CMD", "getDatapasses");
	dataPassUsageURL.setParameter("callMethod", "getDatapass");
	
	PortletURL applicationDataPassUsageURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	applicationDataPassUsageURL.setParameter("mvcPath", "/360customerview/accountsummary/pcrfaccumulatedusage_view.jsp");
	applicationDataPassUsageURL.setParameter("CMD", "getDatapasses");
	applicationDataPassUsageURL.setParameter("callMethod", "getApplicationDatapass");
	
	PortletURL roamingDataPassUsageURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	roamingDataPassUsageURL.setParameter("mvcPath", "/360customerview/accountsummary/pcrfaccumulatedusage_view.jsp");
	roamingDataPassUsageURL.setParameter("CMD", "getDatapasses");
	roamingDataPassUsageURL.setParameter("callMethod", "getRoamingDatapass");
	
	PortletURL creditLineUsageURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	creditLineUsageURL.setParameter("mvcPath", "/360customerview/accountsummary/pcrfaccumulatedusage_view.jsp");
	creditLineUsageURL.setParameter("CMD", "getDatapasses");
	creditLineUsageURL.setParameter("callMethod", "getCreditLineData");
	
	PortletURL dataAdjustmentURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
		dataAdjustmentURL.setParameter("mvcPath", "/bankcrdb/dataadjustform.jsp");
    	dataAdjustmentURL.setParameter("CMD", "dataadjustform");
    	dataAdjustmentURL.setParameter("subscriberId", subscriberId);
    	dataAdjustmentURL.setParameter("accumulatorType", "accumulatorTypeValue");
    	dataAdjustmentURL.setParameter("passId", "passIdValue");
    	dataAdjustmentURL.setParameter("passName", "passNameValue");
    	dataAdjustmentURL.setParameter("remainder", "remainderValue");
    	dataAdjustmentURL.setWindowState(LiferayWindowState.POP_UP);
    
   	String dataByteConversion = SystemConfigurationsLocalServiceUtil.get("dataByteConversion", "1024");
%>	
	
<link href="<%=ctxPath%>/js/nvd3/nv.d3.css" rel="stylesheet" type="text/css">
<script src="<%=ctxPath%>/js/nvd3/d3.v3.min.js"></script>
<script src="<%=ctxPath%>/js/nvd3/nv.d3.js"></script>
<script src="<%=ctxPath%>/js/commonFunctions.js?date=<%=new Date() %>"></script>
<script src="<%=ctxPath%>/js/jsonLimitDataParsing.js?date=<%=new Date() %>"></script>
<script src="<%=ctxPath%>/js/jsonSharedDataParsing.js?date=<%=new Date() %>"></script>	
<script src="<%=ctxPath%>/js/jsonDatapassDataParsing.js?date=<%=new Date() %>"></script>
<link href="<%=ctxPath %>/360customerview/css/toggle-switch.css?t=<%=System.currentTimeMillis() %>" rel="stylesheet">

<script type="text/javascript">
	function createDataAdjustLink(accumulatorName,dataPassId,passName,remainder)
	{
		var url='<%=dataAdjustmentURL%>';
		url=url.replace('accumulatorTypeValue',accumulatorName);
		url=url.replace('passIdValue',dataPassId);
		url=url.replace('passNameValue',passName);
		url=url.replace('remainderValue',remainder);
		modalPopup('<liferay-ui:message key="POST_BANK_CR_DB" />', url,'350','450');
		return url;
	}
	var monthChart;
	var dailyChart;
	var activePassChart;
	var deActivePassChart;
	var sharedUsageChart;
	var modifiedAccumulatedJSON = {};
	
	jQuery(document).ready(function() {
		$(".graph").hide();

		 
	
		loadCharts();
		$('.ActiveTableView').click(function(){
			$(this).next().slideToggle('fast');
			$("#ActivepassSVGTableDiv tbody").empty();
		      $("#InActivepassSVGTableDiv tbody").empty();	 
			loadCharts();
		});
		
		$('.InActiveTableView').next().slideToggle('fast');
		$('.ActiveTableView').next().slideToggle('fast');
	
		$('.InActiveTableView').click(function(){
			$(this).next().slideToggle('fast');
	       	$("#ActivepassSVGTableDiv tbody").empty();
			$("#InActivepassSVGTableDiv tbody").empty();
			loadCharts();
	    });
		
		/*$("input:checkbox:not(:checked)").each(function() {
			var column = "table ." + $(this).attr("name");
			$(column).hide();
		});*/
		$('.DataGB').hide();
		$("input:checkbox").click(function(){
			/*if($(this).is(':checked'))
			{
				$('.DataGB').hide();
				$('.DataMB').show();
			}
			else
			{
				$('.DataMB').hide();
			}*/
			$('.DataGB').toggle();
			$('.DataMB').toggle();
		});
	});
	function loadCharts()
	{
		$("#activemonthlyTable tbody").empty();
		$("#expiremonthlyTable tbody").empty();	
		getAccumulatedUsageJSON();
		loadDataPassCharts();
		loadSharedUsageCharts();
	}
	
	function loadDataPassCharts()
	{
		getUserDataPassJSON('<%=dataPassUsageURL%>','passSVG','passSVGDataDiv','passSVGChart','deactivepassSVG','deactivepassSVGDataDiv','deactivepassSVGChart','Global Datapass');
		getUserDataPassJSON('<%=applicationDataPassUsageURL%>','applicationPassSVG','applicationPassSVGDiv','applicationPassSVGChart','applicationDeactivepassSVG','applicationDeactivepassSVGDataDiv','applicationDeactivepassSVGChart','Application Datapass');
		getUserDataPassJSON('<%=roamingDataPassUsageURL%>','roamingPassSVG','roamingPassSVGDataDiv','roamingPassSVGChart','roamingDeactivepassSVG','roamingDeactivepassSVGDataDiv','roamingDeactivepassSVGChart','Roaming Datapass');
		getUserDataPassJSON('<%=creditLineUsageURL%>','creditLineSVG','creditLineSVGDataDiv','creditLineSVGChart','deactiveCreditLineSVG','deactiveCreditLineSVGDataDiv','deactiveCreditLineSVGChart','Credit Line','creditLine');
	}
	
	function getAccumulatedUsageJSON()
	{
		modifiedAccumulatedJSON = {};
		var subscriberId = "<%=subscriberId%>";
		$.ajax({
			type: "POST",
			dataType: "json",
			url: '<%=accumulatedUsageURL%>',
			data: {"subscriberId":subscriberId},
			success: function(json)
			{
				if(json.statusCode == "0")
				{
					if(typeof json.additional.operationSuccess !== 'undefined')
					{
						var operationSuccessJSON = json.additional.operationSuccess;
						var jsonObj = $.parseJSON(operationSuccessJSON);
						modifiedAccumulatedJSON = parseJSONObject($.parseJSON(jsonObj.accumulatedUsage));
						loadLimitChart(modifiedAccumulatedJSON);
					}
				}
				else
				{
					//loadLimitChart(modifiedAccumulatedJSON);
				}
				//loadLimitChart(json);
			},
			error: function(data)
			{
				//$.unblockUI();
			}
		});
	}
	
	function loadSharedUsageCharts()
	{
		var modifiedSharedUsageJSON = {};
		var subscriberId = "<%=subscriberId%>";
		$.ajax({
			type: "POST",
			dataType: "json",
			//url: '/subscriber-management-5.2.3.1/js/Data.json',
			url: '<%=sharedLimitUsageURL%>',
			data: {"subscriberId":subscriberId},
			success: function(json)
			{
				if(json.statusCode == "0")
				{
					if(typeof json.additional.operationSuccess !== 'undefined')
					{
						var operationSuccessJSON = json.additional.operationSuccess;
						var jsonObj = $.parseJSON(operationSuccessJSON);
						modifiedSharedUsageJSON = parseSharedJSONObject($.parseJSON(jsonObj.sharedLimitUsage));
						loadSharedDetailChart(modifiedSharedUsageJSON);
					}
				}
				else
				{
					//loadSharedDetailChart(modifiedSharedUsageJSON);
				}
				//loadSharedDetailChart(json);
			},
			error: function(data)
			{
				//$.unblockUI();
			}
		});
	}
	
	function getUserDataPassJSON(dataPassUsageURL,passSVG,passSVGDataDiv,passSVGChart,deactivepassSVG,deactivepassSVGDataDiv,deactivepassSVGChart,title,types)
	{
		modifiedAccumulatedJSON = {};
		var subscriberId = "<%=subscriberId%>";
		$.ajax({
			type: "POST",
			dataType: "json",
			url: dataPassUsageURL,
			data: {"subscriberId":subscriberId},
			success: function(json)
			{
				if(json.statusCode == "0")
				{
					if(typeof json.additional.operationSuccess !== 'undefined')
					{
						
						var operationSuccessJSON = json.additional.operationSuccess;
						var jsonObj = $.parseJSON(operationSuccessJSON);
						modifiedAccumulatedJSON = parseDataPassJSONObject($.parseJSON(jsonObj.datapass));
						loadPassChart(modifiedAccumulatedJSON,passSVG,passSVGDataDiv,passSVGChart,deactivepassSVG,deactivepassSVGDataDiv,deactivepassSVGChart,title,types);
					}
				}
				else
				{
					//loadPassChart(modifiedAccumulatedJSON,passSVG,passSVGDataDiv,passSVGChart,deactivepassSVG,deactivepassSVGDataDiv,deactivepassSVGChart);
				}
			},
			error: function(data)
			{
			}
		});
	}
	function loadLimitChart(modifiedAccumulatedJSON)
	{
		var firstMonthProperty = {};
		if(!isJSONEmpty(modifiedAccumulatedJSON)) 
		{
			if(typeof modifiedAccumulatedJSON.monthly !== 'undefined' && !isJSONEmpty(modifiedAccumulatedJSON.monthly))
			{
				var monthlyJSON = modifiedAccumulatedJSON.monthly[0].data;
				for(var key in monthlyJSON) {
					if(monthlyJSON.hasOwnProperty(key)) {
						firstMonthProperty = monthlyJSON[key];
						break;
					}
				}
				initMonthlyChart(firstMonthProperty);
			}
		}
	}
	
	function loadSharedDetailChart(sharedJSON)
	{
		var firstMonthProperty = {};
		if(!isJSONEmpty(sharedJSON)) 
		{
			if(typeof sharedJSON.monthly !== 'undefined' && !isJSONEmpty(sharedJSON.monthly))
			{
				var monthlyJSON = sharedJSON.monthly[0].data;
				for(var key in monthlyJSON) {
					if(monthlyJSON.hasOwnProperty(key)) {
						firstMonthProperty = monthlyJSON[key];
						break;
					}
				}
				initSharedChart(firstMonthProperty);
			}
			else
			{
				initSharedChart(firstMonthProperty);
			}
		} 
		else
		{
			$("#subscriberSharedUsageDiv").hide();
		}
	}
	
	function loadPassChart(modifiedAccumulatedJSON, passSVG, passSVGDataDiv, passSVGChart, deactivepassSVG, deactivepassSVGDataDiv, deactivepassSVGChart,title,types)
	{
		var firstDatapassProperty = {};
		if(!isJSONEmpty(modifiedAccumulatedJSON)) 
		{
			if(typeof modifiedAccumulatedJSON.passes !== 'undefined' && !isJSONEmpty(modifiedAccumulatedJSON.passes))
			{
				var record = modifiedAccumulatedJSON.passes.records;
				var passJSON = modifiedAccumulatedJSON.passes.data;
				for(var key in passJSON) {
					if(passJSON.hasOwnProperty(key)) {
						firstDatapassProperty = passJSON[key];
						break;
					}
				}
				updatePassDivSize(record, passSVG);
				if(types != undefined)
				{
					initPaintPassChart(firstDatapassProperty, passSVGChart, 'Active Credit Line',1,passSVGDataDiv,title,'ActivepassSVGTableDiv',types);
				}
				else
				{
					initPaintPassChart(firstDatapassProperty, passSVGChart, 'Active Data Pass',1,passSVGDataDiv,title,'ActivepassSVGTableDiv');
				}	
			}
			if(typeof modifiedAccumulatedJSON.deactivepasses !== 'undefined' && !isJSONEmpty(modifiedAccumulatedJSON.deactivepasses))
			{
				var record = modifiedAccumulatedJSON.deactivepasses.records;
				var passJSON = modifiedAccumulatedJSON.deactivepasses.data;
				for(var key in passJSON) {
					if(passJSON.hasOwnProperty(key)) {
						firstDatapassProperty = passJSON[key];
						break;
					}
				}
				updatePassDivSize(record, deactivepassSVG);
				if(types != undefined)
				{
					initPaintPassChart(firstDatapassProperty, deactivepassSVGChart, 'Expired & De-activated Credit Line',0,deactivepassSVGDataDiv,title,'InActivepassSVGTableDiv',types);
				}
				else
				{
					initPaintPassChart(firstDatapassProperty, deactivepassSVGChart, 'Expired & De-activated Datapass',0,deactivepassSVGDataDiv,title,'InActivepassSVGTableDiv');
				}
			}
		} 
	}

	function updatePassDivSize(record, svgId)
	{
		var defaultSize = parseInt("110");
		var totalRecord = parseInt(record);
		var updatedSize = defaultSize + (totalRecord * 22);
		$("#"+svgId).css("height", updatedSize);
		$("#"+svgId).parent().css("height", updatedSize+50);
		
	}
       var cyclicFairUsage={};
	function details(imgObject,parentNode,label){
		var img = imgObject.src;
		var jsonArray=cyclicFairUsage[label];
		var  usedMB = document.getElementById('DataType').checked?"none":"";
		var  usedGB = document.getElementById('DataType').checked?"":"none";
		var  RemainingGB = document.getElementById('DataType').checked?"":"none";
		var  RemainingMB = document.getElementById('DataType').checked?"none":"";
		var  FUPCapGB = document.getElementById('DataType').checked?"":"none";
              var  FUPCapMB = document.getElementById('DataType').checked?"none":""; 	
		if (img.indexOf('plus.png')!=-1) {
            		imgObject.src  = '/o/wintersky-theme/images/ase/minus.png';
			var innerRows=""
			for(var i = 0; i < jsonArray.length; i++) {
    			    var obj = jsonArray[i];
			    var trClass= (i!=0&&i%2==0)?'odd':'even';
			    if(i==0){
				trClass='odd';
			    } 
			    var UsedInGB=getByteToGB(obj.Usage) | 0;
			    var UsedInMB=getByteToMB(obj.Usage); 
			    var FUPCap=(obj.Limits[0].FUPCap);
			    var Remaining=(FUPCap-obj.Usage);
			    var RemainingInGB=getByteToGB(Remaining) | 0;
			    var RemainingInMB=getByteToMB(Remaining) 		
			    var ThrottleSpeed=obj.Limits[0].ThrottleSpeed;	
			    var FUPCapInGB=getByteToGB(FUPCap) | 0;
			    var FUPCapInMB=getByteToMB(FUPCap) 
			 	
			    var year = obj.EndsOn.substring(0,4);
			    var month =obj.EndsOn.substring(4,6);
			    var day =  obj.EndsOn.substring(6,8);
			    var time = obj.EndsOn.substring(8,17);
			    var expiryDate= year+'/'+month+'/'+day+time;	
			    innerRows=innerRows+"<tr class="+trClass+"><td></td><td></td><td>"+obj.Days+"</td><td class=\"DataGB\" style=\"display:"+usedGB+"\" >" + UsedInGB + "</td><td class=\"DataMB\" style=\"display:"+usedMB+"\">"  + UsedInMB + "</td><td class=\"DataGB\" style=\"display:"+RemainingGB+"\">" +  RemainingInGB + "</td><td class=\"DataMB\" style=\"display:"+RemainingMB+"\">" +  RemainingInMB +"</td><td class=\"DataGB\" style=\"display:"+FUPCapGB+"\">" +  FUPCapInGB + "</td><td class=\"DataMB\" style=\"display:"+FUPCapMB+"\">" +  FUPCapInMB +"</td><td>"+ThrottleSpeed+"</td><td>"+toDateTimeFormat(expiryDate)+"</td></tr>"
	    
			}
			var innerTable="<div class=\"dataTables_wrapper\" id=\"innerTable\"><table class=\"display\"><thead><tr class=\"portlet-section-header results-header\"><th></th><th></th><th>Cycle (Days)</th><th class=\"DataGB\" style=\"display:"+usedGB+"\">Used (GB)</th><th class=\"DataMB\" style=\"display:"+usedMB+"\" >Used (MB)</th><th class=\"DataGB \" style=\"display:"+RemainingGB+"\" >Remaining (GB)</th><th class=\"DataMB\" style=\"display:"+RemainingMB+"\">Remaining (MB)</th><th class=\"DataGB \" style=\"display:"+FUPCapGB+"\" >Allocated Quota (GB)</th><th class=\"DataMB\" style=\"display:"+FUPCapMB+"\">Allocated Quota (MB)</th><th>Throttle Speed</th><th>Valid Till</th></tr></thead><tbody>"+innerRows +"</tbody></table></div>";
			$('<tr><td class="details" colspan="10">'+innerTable+'</td></tr>').insertAfter(parentNode);
			
        	}else {
           		imgObject.src = '/o/wintersky-theme/images/ase/plus.png';
			$(parentNode).next().remove();        	
		}
	}
	
	function addDataToTable(json, datapassTableId, datapassdiv ,title,divtype,isActive) {
		var tableMap = {};
		var expiryMap= [];
		var activitedOnMap={};
		var usedByteMap= [];
		var availableByteMap= [];
		var passIdMap={};
		var i = 0;
		json.forEach(function(coloumn) {
			var coloumn_name = coloumn["key"];
			coloumn["values"].forEach(function(row) {
				var label = row["label"];
				var value = row["value"];
				var expiryDate = row["expiryDate"];
				var availableByte = row["availableByte"];
				var usedByte = row["usedByte"];
				if (isNaN(value)) value = "Unlimited";
				if( tableMap[label] == undefined ) tableMap[label] = {};
				tableMap[ label ][ coloumn_name ] = value;
				cyclicFairUsage[label]=row["cyclicFairUsage"];
				passIdMap[label]=row["passId"]?row["passId"]:"";		
				expiryMap[i] = expiryDate;
				activitedOnMap[label]=row["activatedOn"];
				usedByteMap[i] = usedByte;
				availableByteMap[i] = availableByte;
				i++;
				$("#"+datapassdiv).show();
			});
		});
		var trClass = 'odd';
		i = 0;
		var  usedMB = document.getElementById('DataType').checked?"none":"";
		var  usedGB = document.getElementById('DataType').checked?"":"none";
		var  RemainingGB = document.getElementById('DataType').checked?"":"none";
		var  RemainingMB = document.getElementById('DataType').checked?"none":"";
		for (var label in tableMap) {
		  if (tableMap.hasOwnProperty(label)) {
			  var usedInMB = "0"; 
			  var UsedInGB = "0";
			  var usedName = "Used";
			  if(title == 'Shared Data Usage')
			  {
				usedName= "Self Used";
				usedInMB = "Self["+getGBToMB(tableMap[label][usedName] )+"] Other Members["+ getGBToMB(tableMap[label]["Used by other members"] )+"]";
				UsedInGB = "Self["+tableMap[label][usedName] +"] Other Members["+ tableMap[label]["Used by other members"]+"]";
			  }
			  else
			  {
				usedInMB = getByteToMB(usedByteMap[i]);
				UsedInGB = tableMap[label][usedName];
			  }
			var link = createAdjustLink(passIdMap,label,isActive,availableByteMap[i],title);
			var cycleUsages = cyclicFairUsage[label];
			if(cycleUsages && cycleUsages!='' && divtype!='InActivepassSVGTableDiv'){
				var extenableLink = '<img class="expand" src="/o/wintersky-theme/images/ase/plus.png" onclick="details(this,this.parentNode.parentNode,\''+ label+'\');">';
				$( "<tr class='" + trClass + "'><td class='button'>"+extenableLink +"</td><td>" + title + "</td><td>"+ label+ "</td><td>"+ toDateTimeFormat(activitedOnMap[label])+ "</td><td class=\"DataGB\" style=\"display:"+usedGB+"\" >" + UsedInGB + "</td><td class=\"DataMB\" style=\"display:"+usedMB+"\">"  + usedInMB + "</td><td class=\"DataGB\" style=\"display:"+RemainingGB+"\">" +  tableMap[label]["Remaining"] + "</td><td class=\"DataMB\" style=\"display:"+RemainingMB+"\">" +  getByteToMB(availableByteMap[i]) + "</td><td>" + toDateTimeFormat(expiryMap[i]) + "</td><td>"+link+"</td></tr>" )
					.appendTo( "#"+divtype+" tbody" );

			}else{
				if(isActive===1){
					$( "<tr class='" + trClass + "'><td class='button'></td><td>" + title + "</td><td>"+ label+ "</td><td>"+ toDateTimeFormat(activitedOnMap[label])+ "</td><td class=\"DataGB\" style=\"display:"+usedGB+"\" >" + UsedInGB + "</td><td class=\"DataMB\" style=\"display:"+usedMB+"\">"  + usedInMB + "</td><td class=\"DataGB\" style=\"display:"+RemainingGB+"\">" +  tableMap[label]["Remaining"] + "</td><td class=\"DataMB\" style=\"display:"+RemainingMB+"\">" +  getByteToMB(availableByteMap[i]) + "</td><td>" + toDateTimeFormat(expiryMap[i]) + "</td><td>"+link+"</td></tr>" )
						.appendTo( "#"+divtype+" tbody" );
				}else{
					$( "<tr class='" + trClass + "'><td class='button'></td><td>" + title + "</td><td>"+ label+ "</td><td>"+ toDateTimeFormat(activitedOnMap[label])+ "</td><td class=\"DataGB\" style=\"display:"+usedGB+"\" >" + UsedInGB + "</td><td class=\"DataMB\" style=\"display:"+usedMB+"\">"  + usedInMB + "</td><td class=\"DataGB\" style=\"display:"+RemainingGB+"\">" +  tableMap[label]["Remaining"] + "</td><td class=\"DataMB\" style=\"display:"+RemainingMB+"\">" +  getByteToMB(availableByteMap[i]) + "</td><td>" + toDateTimeFormat(expiryMap[i]) + "</td></tr>" )
						.appendTo( "#"+divtype+" tbody" );
				}
			}
			if(trClass == 'odd') {
				trClass = 'even';
			} else {
				trClass = 'odd';
			}
			i++;
		  }
		}
	}
	
	function createAdjustLink(json,label,isActive,remainder,title){
		if(remainder==='Unlimited'){
			return "";
		}else if(title==='Monthly Usage'){
			if('<%=isShowable("monthlyChartDoubleClick")%>' === 'true'){
				return "<a href=\"javascript:;\" onclick=\"createDataAdjustLink('monthly','','"+label+"','"+remainder+"') \" >Adjust</a>"
			}else{
			  return "";	
			} 
		}else if(title==='Global Datapass'){
			var passId=json[label];
			if('<%=isShowable("DatapassChartDoubleClick")%>' === 'true'){
				return "<a href=\"javascript:;\" onclick=\"createDataAdjustLink('datapass','"+ passId +"','"+ label +"','"+remainder+"') \" >Adjust</a>"
			}else{
			  return "";	
			} 
		 }else{
			return "";
		}
	}
	function initPaintPassChart(json, datapassChartId, yAxisLabel,isActive,passSVGDataDiv,title,divtype, types)
	{		
		var datapassTableId = datapassChartId.replace('Chart','Table');
		addDataToTable(json, datapassTableId,passSVGDataDiv,title,divtype,isActive);
		nv.addGraph(function() {
			var activePassChart = nv.models.multiBarHorizontalChart()
				.x(function(d) { return d.label; })
				.y(function(d) {
					
					if(!isNaN(d.value)) {
						return d.value;
					}
					else
					{
						return ' ';
					}
				})
				.margin({top: 30, right: 100, bottom: 50, left: 400})
				.showControls(false)
				.stacked(true)
				.showLegend(false);
				
			activePassChart.yAxis.tickFormat(d3.format(',.4f'));
			activePassChart.yAxis.axisLabel(yAxisLabel);
			activePassChart.barColor(["#8cf441","#8cf441","#8cf441"]);
			
			d3.select("#"+datapassChartId+" svg")
				.datum(json)
				.call(activePassChart);
			
			d3.selectAll("#"+datapassChartId+" .nv-bar text")
			.style("stroke-width", 1)
			.style({"font-size":"15px","z-index":"999999999"})
			.style("text-anchor", "start")
			.attr("x",25)
			.attr("y",19)
			.text(function(d) { if(isNaN(d.value)){return "Unlimited";}});
			
			d3.selectAll("#"+datapassChartId+" .nv-bar")
			.on("dblclick", function(d) {
				if(isActive==1 && types == undefined){
					if('<%=isShowable("DatapassChartDoubleClick")%>' === 'true'){
						createDataAdjustLink('datapass',d.passId,d.label,d.remainder);	
					}
				}else{
					alert('Can not make data adjustment against expired passes');
				}
			});
			nv.utils.windowResize(activePassChart.update);
			return activePassChart;
		});
	}
	
	function initMonthlyChart(json)
	{
		var datapassTableId = 'monthlyTable';
		var datapassdivName = 'monthly';
		addDataToTable(json, datapassTableId,datapassdivName,'Monthly Usage','ActivepassSVGTableDiv',1);
		json.forEach(function(coloumn) {
			var coloumn_name = coloumn["key"];
			coloumn["values"].forEach(function(row) {
				var label = row["label"];
				var value = row["value"];
				if (isNaN(value)){ row["value"] = 0;}
			});
		});
		nv.addGraph(function() {
			var monthChart = nv.models.multiBarHorizontalChart()
				.x(function(d) { return d.label; })
				.y(function(d) { 
					if(!isNaN(d.value)) {
						return d.value;
					}
				})
				.margin({top: 30, right: 100, bottom: 50, left: 400})
				.showControls(false)
				.duration(1000)
				.stacked(true)
				.showLegend(false);
				
			monthChart.yAxis.tickFormat(d3.format(',.4f'));
			monthChart.yAxis.axisLabel('Monthly Data Usage');
			monthChart.barColor(["#8cf441","#8cf441","#8cf441"]);
			d3.select('#monthlyChart svg')
				.datum(json)
				.call(monthChart);
			d3.selectAll("#monthlyChart .nv-bar text")
			.style("stroke-width", 1)
			.style({"font-size":"10px","z-index":"999999999"})
			.style("text-anchor", "middle")
			.attr("x",25)
			.attr("y",19);
			
			d3.selectAll("#monthlyChart .nv-bar")
			.on("dblclick", function(d) {
				if('<%=isShowable("monthlyChartDoubleClick")%>' === 'true'){
					createDataAdjustLink('monthly','',d.label,d.remainder);
				}
			});
			nv.utils.windowResize(monthChart.update);
			return monthChart;
		});
	}
	
	function initSharedChart(json)
	{
		var datapassTableId = 'SharedTable';
		var subscriberSharedUsageDiv= 'subscriberSharedUsageDiv';
		addDataToTable(json, datapassTableId,subscriberSharedUsageDiv,'Shared Data Usage','ActivepassSVGTableDiv');
		json.forEach(function(coloumn) {
			var coloumn_name = coloumn["key"];
			coloumn["values"].forEach(function(row) {
				var label = row["label"];
				var value = row["value"];
				if (isNaN(value)){ row["value"] = 0;}
			});
		});
		nv.addGraph(function() {
			var sharedUsageChart = nv.models.multiBarHorizontalChart()
				.x(function(d) { return d.label; })
				.y(function(d) { if(!isNaN(d.value)) {
						return d.value;
					} })
				.margin({top: 30, right: 100, bottom: 50, left: 400})
				.showControls(false)
				.duration(1000)
				.stacked(true)
				.showLegend(true);
				
			sharedUsageChart.yAxis.tickFormat(d3.format(',.4f'));
			sharedUsageChart.yAxis.axisLabel('Monthly Family Data Usage');
			d3.select('#subscriberSharedUsageChart svg')
				.datum(json)
				.call(sharedUsageChart);
			
			sharedUsageChart.dispatch.on('stateChange', function(e) { 
				setTimeout(function(){
					d3.selectAll("#subscriberSharedUsageChart .nv-bar text")
						.style("stroke-width", 1)
						.style({"font-size":"10px","z-index":"999999999"})
						.style("text-anchor", "middle")
						.attr("x",25)
						.attr("y",19);
				}, 500);
			});
			sharedUsageChart.state.dispatch.on('change', function(state){
				setTimeout(function(){
					d3.selectAll("#subscriberSharedUsageChart .nv-bar text")
						.style("stroke-width", 1)
						.style({"font-size":"10px","z-index":"999999999"})
						.style("text-anchor", "middle")
						.attr("x",25)
						.attr("y",19);
				}, 500);
			});
			
			d3.selectAll("#subscriberSharedUsageChart .nv-bar text")
				.style("stroke-width", 1)
				.style({"font-size":"10px","z-index":"999999999"})
				.style("text-anchor", "middle")
				.attr("x",25)
				.attr("y",19);
				
			d3.selectAll("#subscriberSharedUsageChart .nv-series").style("cursor", "default");
			
			sharedUsageChart.legend.dispatch.on('legendClick', function(e) { 
				sharedUsageChart.legend.updateState(false);
			});
			
			sharedUsageChart.legend.dispatch.on('legendDblclick', function(e) { 
				sharedUsageChart.legend.updateState(false);
			});
			
			nv.utils.windowResize(sharedUsageChart.update);
			return sharedUsageChart;
		});
	}
	
</script>


    <!-- Monthly Accumulator -->
    <input type="hidden" value="<%=dataByteConversion%>" id="dataByteConversionMultiplier"/>
    <alepo-core:div class="accordion" id="alepo-search-accordion">
		<alepo-core:div class="card">
			<alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse"  aria-expanded="true">
					<a class="accordion-toggle generic-text-color" data-toggle="collapse" href="#collapseOne">
						<liferay-ui:message key="ACTIVE_AVAILABLE_DATAPASS"/>
					</a>
			</alepo-core:div>	
			<alepo-core:div id="collapseOne" class="collapse show" data-parent="#alepo-search-accordion">
					<alepo-core:div class="card-body">
									<%-- <div id="shoHideTable" class="shoHideGraphTable">
					<liferay-ui:message key="Tabular View"/>
			</div> --%>
					<!--<input type="checkbox" id="DataMB" name="DataMB"  > Used (MB)
						<input type="checkbox"  id="DataMB" name="DataMB" > Remaining (MB) 
						<input type="checkbox"  id="DataGB" name="DataGB" checked="checked" > Used (GB)
						<input type="checkbox" id="DataGB" name="DataGB" checked="checked" > Remaining (GB)-->
					
					<div class="row px-3 ml-2">MB<label class="mr-1 ml-1 switch">
						<input type="checkbox" name="DataType" id="DataType">
						<div class="slider round"></div>
					</label>GB</div>
				
						<div class="alepo-card-body card-body card-border-color">
				            <div id="activemonthlyTable_wrapper" class="dataTables_wrapper no-footer">
				                <div class="alptablewrapper" id="ActivepassSVGTableDiv">
				                    <table id="activemonthlyTable" class="display dataTable no-footer" aria-describedby="activemonthlyTable_info">
				                        <thead>
				                            <tr class="portlet-section-header results-header">
				                               <th></th>
												<th >Type</th>
												<th >Pass Name</th>
												<th >Purchase On</th>
												<th class="DataGB">Used (GB)</th>
												<th class="DataMB">Used (MB)</th>
												<th class="DataGB">Remaining (GB)</th>
												<th class="DataMB">Remaining (MB)</th>
												<th >Valid Till</th>
												<th></th>                
				                            </tr>
				                        </thead>
				                        <tbody></tbody>
				                    </table>
				                </div>
				            </div>
				         </div>
		
					
					
					
				<!-- <div id="shoHideGraph" class="shoHideGraphTable ActiveTableView"><liferay-ui:message key="Graphical View"/></div>
				<div class="ActiveMain">
					
					<div  id="passSVGDataDiv" class="graph">
						<h2>
							<liferay-ui:message key="ACTIVE_GLOBAL_DATAPASS"/>
						</h2>
							<div id="passSVGChart">
								<svg id="passSVG"></svg>
							</div>
							
					</div>
					<div  id="applicationPassSVGDiv" class="graph">
						<h2>
							<liferay-ui:message key="ACTIVE_APPLICATION_DATAPASS"/>
						</h2>
							<div id="applicationPassSVGChart">
								<svg id="applicationPassSVG"></svg>
							</div>
					</div>
					<div  id="roamingPassSVGDataDiv" class="graph">
						<h2>
							<liferay-ui:message key="ACTIVE_ROAMING_DATAPASS"/>
						</h2>
							<div id="roamingPassSVGChart">
								<svg id="roamingPassSVG"></svg>
							</div>
					</div>
					<div  id="creditLineSVGDataDiv" class="graph">
						<h2>
							<liferay-ui:message key="ACTIVE_CREDITLINE_DATA"/>
						</h2>
							<div id="creditLineSVGChart">
								<svg id="creditLineSVG"></svg>
							</div>
					</div>
					<div  id="monthly" class="graph">
						<h2>
							<liferay-ui:message key="SUBSCRIBER_DATA_USAGE"/>
						</h2>			
							<div id="monthlyChart"  class="default">
								<svg ></svg>
							</div>
					</div>
					<div  id="subscriberSharedUsageDiv" class="graph">
						<h2>
							<liferay-ui:message key="SUBSCRIBER_SHARED_USAGE"/>
						</h2>
							<div id="subscriberSharedUsageChart">
								<svg></svg>
							</div>
					</div>
				</div> -->
					</alepo-core:div>
				</alepo-core:div>		
		</alepo-core:div>	
	</alepo-core:div>



   <alepo-core:div class="accordion" id="alepo-search-accordion">
		<alepo-core:div class="card">
			<alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse"  aria-expanded="true">
					<a class="accordion-toggle generic-text-color" data-toggle="collapse" href="#collapseTwo">
						<liferay-ui:message key="INACTIVE_EXPIRED_DATAPASSES"/>
					</a>
			</alepo-core:div>	
			<alepo-core:div id="collapseTwo" class="collapse show" data-parent="#alepo-search-accordion">
					<alepo-core:div class="card-body">
						<div class="alepo-card-body card-body card-border-color">
							<%-- <div id="shoHideTable" class="shoHideGraphTable">
							<liferay-ui:message key="Tabular View"/></div> --%>
				            <div id="activemonthlyTable_wrapper" class="dataTables_wrapper no-footer">
				                <div class="alptablewrapper" id="InActivepassSVGTableDiv">
				                    <table id="expiremonthlyTable" class="display dataTable no-footer" aria-describedby="activemonthlyTable_info">
				                        <thead>
				                            <tr class="portlet-section-header results-header">
				                               <th></th>
												<th >Type</th>
												<th >Pass Name</th>
												<th >Purchase On</th>	
												<th class="DataGB">Used (GB)</th>
												<th class="DataMB">Used (MB)</th>
												<th class="DataGB">Remaining (GB)</th>
												<th class="DataMB">Remaining (MB)</th>
												<th >Valid Till</th>
												<th></th>            
				                            </tr>
				                        </thead>
				                        <tbody></tbody>
				                    </table>
				                </div>
				            </div>
				         </div>
					
					</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>

		<!--<div id="shoHideGraph" class="shoHideGraphTable InActiveTableView"><liferay-ui:message key="Graphical View"/></div>-->
		<!-- <div class="InActiveMain">
			<div  id="deactivepassSVGDataDiv" class="graph">
				<h2>
					<liferay-ui:message key="EXPIRED_INACTIVE_GLOBAL_DATAPASS"/>
				</h2>
					<div id="deactivepassSVGChart">
						<svg id="deactivepassSVG"></svg>
					</div>
			</div>
			<div  id="applicationDeactivepassSVGDataDiv" class="graph">
				<h2>
					<liferay-ui:message key="EXPIRED_INACTIVE_APPLICATION_DATAPASS"/>
				</h2>
					<div id="applicationDeactivepassSVGChart">
						<svg id="applicationDeactivepassSVG"></svg>
					</div>
			</div>
			<div  id="roamingDeactivepassSVGDataDiv" class="graph">
				<h2>
					<liferay-ui:message key="EXPIRED_INACTIVE_ROAMING_DATAPASS"/>
				</h2>
					<div id="roamingDeactivepassSVGChart">
						<svg id="roamingDeactivepassSVG"></svg>
					</div>
			</div>
			<div  id="deactiveCreditLineSVGDataDiv" class="graph">
				<h2>
					<liferay-ui:message key="EXPIRED_INACTIVE_CREDITLINE_DATA"/>
				</h2>
					<div id="deactiveCreditLineSVGChart">
						<svg id="deactiveCreditLineSVG"></svg>
					</div>
			</div>
		</div>
    </div>-->
