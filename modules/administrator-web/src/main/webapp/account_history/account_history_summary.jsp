<jsp:directive.page import="org.json.JSONArray"/>
<jsp:directive.page import="org.json.JSONObject"/>
<%@ include file="../init.jsp" %>

<%
Log logger=LogFactoryUtil.getLog(ActionLog.class);

String recId = (String) request.getParameter("recId");
if(recId==null){
	recId = (String) request.getAttribute("recId");
}
OperationsHistory operationsHistory = null;
String summary = "";
String newSummary = "";
if(recId!= null){
	recId = (String) request.getParameter("recId");
	logger.info("recId : "+recId);
	operationsHistory = OperationsHistoryLocalServiceUtil.getOperationsHistory(GetterUtil.getLong(recId));
	summary = operationsHistory.getUpdateSummary();
	if(summary.contains("[Old Values: ") && summary.contains("[New Values: "))
	{
		summary = summary.replace("[New Values: {","");
		newSummary = summary.substring(0,summary.indexOf("}] [Old Values: {"));
		summary = summary.replace(newSummary,"");
		summary = summary.replace("}] [Old Values: {","");
		summary = summary.substring(0, summary.length() - 2);
	}
	if(summary.contains("[Old Values: "))
	{
		summary = summary.replace("[Old Values: {","");
		summary = summary.substring(0, summary.length() - 2);
	}
	else if(summary.contains("[New Values: "))
	{
		newSummary = summary.replace("[New Values: {","");
		newSummary = newSummary.substring(0, newSummary.length() - 3);
		summary = "";
	}
}

%>
<script type="text/javascript">
	jQuery(document).ready(function(){
		var newDetails = '<%=newSummary%>';
		var details = '<%=summary%>';
		if(newDetails != null && newDetails != "" && details != "")
		{
			var processedKeys = [];
			// Extract old and new values as arrays
			var oldValuesArray = extractKeyValuePairs(details);
			var newValuesArray = extractKeyValuePairs(newDetails);
			var oldWalletBalance = null;
			var newWalletBalance = null;
			for(var i=0; i<oldValuesArray.length; i++) {
				if(oldValuesArray[i].includes('MAINWALLETBALANCE')) {
					oldWalletBalance = oldValuesArray[i];
					break;
				}
			}
			for(var i=0; i<newValuesArray.length; i++) {
				if(newValuesArray[i].includes('MAINWALLETBALANCE')) {
					newWalletBalance = newValuesArray[i];
					break;
				}
			}
			if(oldWalletBalance && newWalletBalance) {
				$("#textSummary").append('<tr class="portlet-section-body results-row"><td style="height: 25px;">' 
				+ oldWalletBalance + '</td><td style="height: 25px;">' 
				+ newWalletBalance + '</td></tr>');
				processedKeys.push('MAINWALLETBALANCE');
			}
			// Find matching keys and display them together
			for(var i=0; i<oldValuesArray.length; i++) {
				var oldKey = oldValuesArray[i].split(/[:=]/)[0].trim();
				if(processedKeys.includes(oldKey) || oldKey === 'MAINWALLETBALANCE') {
					continue;
				}
				var foundMatch = false;
				for(var j=0; j<newValuesArray.length; j++) {
					var newKey = newValuesArray[j].split(/[:=]/)[0].trim();
					if(oldKey === newKey) {
						$("#textSummary").append('<tr class="portlet-section-body results-row"><td style="height: 25px;">' 
						+ oldValuesArray[i] + '</td><td style="height: 25px;">' 
						+ newValuesArray[j] + '</td></tr>');
						foundMatch = true;
						processedKeys.push(oldKey);
						break;
					}
				}
				if(!foundMatch) {
					$("#textSummary").append('<tr class="portlet-section-body results-row"><td style="height: 25px;">' 
					+ oldValuesArray[i] + '</td><td style="height: 25px;"></td></tr>');
					
					processedKeys.push(oldKey);
				}
			}
			for(var i=0; i<newValuesArray.length; i++) {
				var newKey = newValuesArray[i].split(/[:=]/)[0].trim();
				if(processedKeys.includes(newKey) || newKey === 'MAINWALLETBALANCE') {
					continue;
				}
				$("#textSummary").append('<tr class="portlet-section-body results-row"><td style="height: 25px;"></td><td style="height: 25px;">' 
				+ newValuesArray[i] + '</td></tr>');
				
				processedKeys.push(newKey);
			}
		}
		else if(newDetails != null && newDetails != "")
		{
			newDetails = extractKeyValuePairs(newDetails);
			for(var i=0; i< newDetails.length; i++)
			{
				if(newDetails[i] == undefined || newDetails[i] == null)
					newDetails[i] = "";
				$("#textSummary").append('<tr class="portlet-section-body results-row"><td style="height: 25px;">' + newDetails[i] + 
				'</td></tr>');
			}
		}
		else 
		{
			details = extractKeyValuePairs(details);
			for(var i=0; i< details.length; i++)
			{
				if(details[i] == undefined || details[i] == null)
					details[i] = "";
				$("#textSummary").append('<tr class="portlet-section-body results-row"><td style="height: 25px;">' + details[i] + 
				'</td></tr>');
			}
		}	
	});
		
	function extractKeyValuePairs(str) {
	    try {
	        return str.match(/\w+\s*[:=]\s*(?:\[[^\[\]]*?\]|\{[^\}]*?\}|[^,]+)/g) || []; 
	    } catch (error) {
	        console.error("Error parsing key-value pairs:", error);
	        return [];
	    }
	}
</script>
<div class="container-fluid">
	<div class="row px-1 taglib-search-iterator">
	<h4 class="px-2"><liferay-ui:message key="OPERATION_HISTORY_TEXT"/></h4>
	<br/>
		<div class="col-sm-12" <%=getDisplay("nasName")%>>
		<table class="taglib-search-iterator" width="90%" border="1"  id="textSummary" >
			<tr class="portlet-section-header results-header">
			<%if(summary != null && summary != "" && newSummary != null && newSummary != ""){%>
				<TH style="height: 25px;"><FONT FACE="Verdana,Arial,Serif,Tahoma" SIZE="1" CLASS="small"><B>Old Values</B></FONT></TH>
				<TH style="height: 25px;"><FONT FACE="Verdana,Arial,Serif,Tahoma" SIZE="1" CLASS="small"><B>New Values</B></FONT></TH>
			<%}else{%>
				<TH style="height: 25px;"><FONT FACE="Verdana,Arial,Serif,Tahoma" SIZE="1" CLASS="small"><B>Summary</B></FONT></TH>
			<%}%>
			</tr>
		</table>
		</div>
	</div>
	<br/>
	<br/>
	<div class="actions alepo-card-footer mr-0 pr-0">
		<button id="cancel-button" type="button" onClick="closePopup();"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
		</button>
	</div>
	</form>
</div>
