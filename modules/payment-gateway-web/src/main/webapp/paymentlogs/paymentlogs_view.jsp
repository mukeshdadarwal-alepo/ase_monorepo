<%@ include file="../init.jsp"%>
<%
	StringBuilder gatewayNames = new StringBuilder("=All");
	List<PaymentGatewayConfig> gateways = PaymentGatewayConfigLocalServiceUtil.getPaymentGatewayConfigs(0, PaymentGatewayConfigLocalServiceUtil.getPaymentGatewayConfigsCount());
	for(PaymentGatewayConfig gateway : gateways){
		gatewayNames.append(",");
		gatewayNames.append(gateway.getGatewayIndex());
		gatewayNames.append("=");
		gatewayNames.append(gateway.getGatewayName());
	}
	StringBuilder paymentStatusCodes = new StringBuilder();
	paymentStatusCodes.append("=All,");
	paymentStatusCodes.append("-1=Initiated,");
	paymentStatusCodes.append("0=Success,");
	paymentStatusCodes.append("3=Cancelled,");
	paymentStatusCodes.append("2=Failed,");
	paymentStatusCodes.append("1=Declined,");
	paymentStatusCodes.append("4=Processing,");
	paymentStatusCodes.append("5=Pending,");
	paymentStatusCodes.append("6=Post Processing Failed,");
	paymentStatusCodes.append("7=Manually Processed");
	PortletURL sysconfigURL = PortletURLFactoryUtil.create(request ,themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid() ,PortletRequest.RESOURCE_PHASE);
	sysconfigURL.setParameter("BLOCK_MODE","true");
	sysconfigURL.setParameter("sColumns","table.a.parameterName,table.a.parameterValue");
	sysconfigURL.setParameter("searchColumns","table.a.paymentLogIndex,");
	sysconfigURL.setParameter("searchConditions","eq,");
	sysconfigURL.setParameter("iDisplayStart","0");
	sysconfigURL.setParameter("iDisplayLength","1000");
	sysconfigURL.setParameter("iSortingCols","0");
	actionURL.setParameter("ENTITY",PaymentGatewayConfig.class.getName());		   
	actionURL.setParameter("CMD", "postAmount");
	actionURL2.setParameter("ENTITY",PaymentGatewayConfig.class.getName());		   
	actionURL2.setParameter("CMD", "retryProcess");
%>
<div id="content-panel">
<alepo-datatable:datatable tableIdentifier="obatchpaymentlogs"
	datatableColumns="	
		checkbox,	
		table.WebPaymentLogs.paymentLogIndex,
		table.PaymentGatewayConfig.gatewayName,
		table.Users.userId,
		table.WebPaymentLogs.txn_ref,
		table.WebPaymentLogs.amount,
		table.WebPaymentLogs.userIpAddress,
		table.WebPaymentLogs.paymentStatus,
		[d]table.WebPaymentLogs.paymentDate,	
		[d]table.WebPaymentLogs.lastProcessingDate,	
		table.WebPaymentLogs.retryCount,			
		table.WebPaymentLogs.paymentGatewayCode,	
		table.WebPaymentLogs.paymentGatewayMessage,		
		table.WebPaymentLogs.postAmountStatusCode,	
		table.WebPaymentLogs.postAmountMessage,
		table.WebPaymentLogs.failureReason,
		table.PaymentGatewayConfig.retryProcessingEnabled,
		actions,
		details"	
	searchColumns="
		table.PaymentGatewayConfig.gatewayIndex,
		table.Users.userId,
		table.WebPaymentLogs.paymentStatus,
		table.WebPaymentLogs.txn_ref,
		table.WebPaymentLogs.postAmountStatusCode,
		[d]table.WebPaymentLogs.paymentDate
		"
	dataColumnToAddDefaultDateSearch="table.WebPaymentLogs.paymentDate"	
	languageKeyPrefix="PAYMENT_GATEWAY"
	addUpdateWithPopup="false"
	aaSorting="[[ 8, 'desc' ]]"	
	hiddenColumnsIndex="1,6,9,10,12,14,16"
	entityClass="<%=WebPaymentLogs.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	defaultDate="0"
	queryId="webpaymentlogs.list"
	showUpdateLink = "false"
	usePostMethod="true"				
	addVisible="false">	
	<searchColumnValues columnName="table.PaymentGatewayConfig.gatewayIndex">
		[multiselect]<%=gatewayNames %>
	</searchColumnValues>	
	<searchColumnValues columnName="table.WebPaymentLogs.paymentStatus">
		[multiselect]<%=paymentStatusCodes %>
	</searchColumnValues>
	<searchColumnValues columnName="table.WebPaymentLogs.postAmountStatusCode">
		=All,0=Success,1=Failed
	</searchColumnValues>
	<searchColumnCriterias columnName="table.WebPaymentLogs.postAmountStatusCode">
		[hidden]eq=Equals,ne=Equals
	</searchColumnCriterias>
	<fnrender columnIndex="7">
		if(row['paymentStatus'] == 0) {
			return "Success";	
		}else if(row['paymentStatus'] == 1) {
			return "Declined";	
		}else if(row['paymentStatus'] == 2) {
			return "Failed";	
		}else if(row['paymentStatus'] == 3) {
			return "Cancelled";	
		}else if(row['paymentStatus'] == 4) {
			return "Processing";	
		}else if(row['paymentStatus'] == 5) {
			return "Pending";	
		}else if(row['paymentStatus'] == 6) {
			return "Post Processing Failed";	
		}else if(row['paymentStatus'] == 7) {
			return "Manually Processed";	
		}
		return "Initiated";
	</fnrender>
	<fnrender columnIndex="13">
		if(row['postAmountStatusCode'] == "0") {
			return "Success";	
		}
		return row['postAmountStatusCode'];
	</fnrender>
	<fnrender columnIndex="17">
	    var urlData = '';
	    if(row['retryProcessingEnabled'] == '1' && (row['paymentStatus'] =='Pending' || row['paymentStatus'] =='Initiated')) {
	        urlData +=  '<span><a href="#" onclick="retryPaymentQuery(this,'+row['paymentLogIndex']+');return false;">Retry Now</a></span>';    
	    }
	    if(urlData !== ''){
	        urlData += ' / ';
	    }
	    if(row['paymentStatus'] =='Initiated' || row['paymentStatus'] =='Post Processing Failed' || row['paymentStatus'] =='Pending') {
	        urlData +=  '<span><a href="#" onclick="postAmountManually(this,'+row['paymentLogIndex']+');return false;">Process Manually</a></span>';    
	    }
	    return urlData;
	</fnrender>
	
</alepo-datatable:datatable>
</div>
<script>
$(document).ready(function() {
		// Add event listener for opening and closing details
		$('#obatchpaymentlogs-table tbody').on('click', 'td.dt-control', function() {
			var tr = $(this).closest('tr');
			var row = obatchpaymentlogs.row(tr);
			if (row.child.isShown()) {
				// This row is already open - close it
				row.child.hide();
				tr.removeClass('shown');
			} else {
				// Open this row
				row.child(getTable(row.data())).show();
				tr.addClass('shown');
			}
		});
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		$("[name='table.WebPaymentLogs.postAmountStatusCode']").change(function(){
			if($("option:selected",this).text() == 'Success'){
				$("#WEBPAYMENTLOGS_POSTAMOUNTSTATUSCODE").val("eq");	
			}else{
				$("#WEBPAYMENTLOGS_POSTAMOUNTSTATUSCODE").val("ne");	
			}			
		});
	});
function getTable(row){	
		var paymentLogIndex = row['paymentLogIndex'];
		// fetch payment parameteres...
		var data = {'queryId':'requestParameters.list','searchValues':paymentLogIndex};
		var requestParams =[];
		$.ajax({
			url:  '<%=sysconfigURL%>',
			type: 'POST', 
			dataType: 'json',
			data: data,
			async: false,
			beforeSend: function(){
				return true;
			}, 
			success: function(data) {
				requestParams =  data.aaData;				
			},
			error: function(error, data){
			}
		});
		var responseParams = [];
		var data1 = {'queryId':'responseParameters.list','searchValues':paymentLogIndex};
		$.ajax({
			url:  '<%=sysconfigURL%>',
			type: 'POST', 
			dataType: 'json',
			data: data1,
			async: false,
			beforeSend: function(){
				return true;
			}, 
			success: function(data) {
				responseParams =  data.aaData;				
			},
			error: function(error, data){
			}
		});
		var sOut = '';
		sOut += "<table class='taglib-search-iterator' width='100%'>";
		sOut += "<tr>";
		if(requestParams.length >0){
			sOut += "<td width='50%' valign='top'>";	
		sOut += "<fieldset><legend><liferay-ui:message key='PAYMENT_GATEWAY_REQUEST_PARAM' /></legend>";
		sOut += "<table style=\"table-layout:fixed;\" class='taglib-search-iterator' width='100%'>";
			for(var i = 0; i < requestParams.length; i = i+1){
				sOut += "<tr>";
				sOut += "<td style='word-wrap: break-word; width: 50px;vertical-align:top' width='5%'><label>"+requestParams[i][0]+"</td><td style='word-wrap: break-word;vertical-align:top; width: 100px'>" + requestParams[i][1] + "</td>";			
				sOut += "</tr>";	
			}
		sOut += "</table>";
		sOut += "</fieldset></td>";
		}
		if(responseParams.length >0){
		sOut += "<td valign='top'>";
		sOut += "<fieldset><legend><liferay-ui:message key='PAYMENT_GATEWAY_RESPONSE_PARAM' /></legend>";
		sOut += "<table style=\"table-layout:fixed;\" class='taglib-search-iterator' width='100%'>";
			for(var i = 0; i < responseParams.length; i = i+1){
				sOut += "<tr>";
				sOut += "<td style='word-wrap: break-word; width: 50px;vertical-align:top' width='5%'><label>"+responseParams[i][0]+"</td><td style='word-wrap: break-word;vertical-align:top; width: 100px'>" + responseParams[i][1] + "</td>";			
				sOut += "</tr>";	
			}	
		sOut += "</table>";
		sOut += "</fieldset>";
		sOut += "</td>";
		}
		sOut += "</tr>";		
		sOut += "</table>";
		return sOut;
	}
	function retryPaymentQuery(obj, paymentLogIndex){
		var url = '<%=actionURL2%>&paymentLogIndex='+paymentLogIndex;
		submitAjaxActionGateway(obj,url,'obatchpaymentlogs-list');
	}
	function postAmountManually(obj, paymentLogIndex){
		var url = '<%=actionURL%>&paymentLogIndex='+paymentLogIndex;
		submitAjaxActionGateway(obj,url,'obatchpaymentlogs-list');
	}
	function submitAjaxActionGateway(obj,actionURL,formId){
		$(obj).hide();		
		$(obj).parent().append($("<span class=\"processing\">&nbsp;</span>"));
		$('.response').remove();
		$.ajax( {
			"dataType": 'json',
			"type": "POST",
			"url": actionURL,
			"data": {},			
		    success:    function(data) {				
		    	if(data.statusCode == 0)
		    	{
		    		$('#' + formId).parent('<filedset>').before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
		    		$(obj).show();
					$(".processing",$(obj).parent()).remove();
					obatchpaymentlogs.draw(false);
				}
				else
				{
					$('#' + formId).parent('<filedset>').before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
					$(obj).show();
					$(".processing",$(obj).parent()).remove();
				}	    	
			},
			error: function(data)
			{
				$('#' + formId).parent('<filedset>').before('<span class="response portlet-msg-error"> Unkown Error </span>');
				$(obj).show();
					$(".processing",$(obj).parent()).remove();			
			}
		});
	}
	
</script>
