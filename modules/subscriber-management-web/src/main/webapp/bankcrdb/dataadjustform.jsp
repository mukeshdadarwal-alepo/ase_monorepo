<jsp:directive.page isELIgnored="false"/>
<%@ include file="../init.jsp" %>
<%@include file="../bankcrdbview/banktypes.js.jsp" %>
<%
	
	String passId="";
	String passName="";
	String assetName="";
	String remainder= ParamUtil.getString(request, "remainder");
	String subscriberId=ParamUtil.getString(request, "subscriberId");
	String accumulatorType=ParamUtil.getString(request, "accumulatorType");
	actionURL.setParameter("struts_action", "/ase/bankcrdb_action");
	if(accumulatorType.equalsIgnoreCase("datapass")){
	    passId=ParamUtil.getString(request, "passId");
	    passName=ParamUtil.getString(request, "passName");
	    actionURL.setParameter("CMD", "adjustDataPass");
	}else{
	    assetName=ParamUtil.getString(request, "passName");
	    
	    actionURL.setParameter("CMD", "adjustDataAllowance");    
	}
%>
<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-dataadjust-fm', false, true);
		
		$('#cancel-button').click(function(){
			window.parent.location.reload();
			loadCharts();
			Liferay.Popup.close(this);
		});
	});
	function onSuccessExecute(data){
		//$('#cancel-button').click();
		console.log('reloading .......');
		loadCharts();
		$('.update-button').hide();
		$('#reload-account-summary').click();
	}
	function onChangeBigUnitToSmallUnit() {
		var bankCategory = '3';
		var categoryValue = getCategoryValue(bankCategory);
		var changeValue = $('#volume').val();
		var convertedChangeValue = convertBigUnitToSmallUnit(categoryValue, changeValue);
		$('.portlet-msg-error').remove();
		if(convertedChangeValue==0){
			var message='<span class="response portlet-msg-error">Zero volume can not be adjusted.</span>'
			$('#alepo-dataadjust-fm').before(message);
			return false;
		}
		var remainder = parseInt('<%=remainder%>');
		console.log('remainder : ',remainder);
		if($('input[name=transactionType]:checked').val()=="Debit" && remainder<convertedChangeValue){
			var message='<span class="response portlet-msg-error">Can not debit more than remainder [ '+convertSmallUnitToBigUnit(categoryValue,remainder)+' (GB:MB:KB) ]</span>'
			$('#alepo-dataadjust-fm').before(message);
			return false;
		}
		$('[name=volume]').val(parseFloat(convertedChangeValue));
		return true;
	}
	
	$('#volume').change(function(){
		onChangeBigUnitToSmallUnit();
	});
	
</script>

<style>
td b {
	margin-bottom: 5px;
	display: block;
	white-space: nowrap; 
}
</style>

<fieldset>
	<legend>
		<liferay-ui:message key="DATA_ADJUSTMENT"/> 
	</legend>
	<form id="alepo-dataadjust-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		
		<table class="taglib-search-iterator" width="90%">
			<alepo-core:tr>
				<alepo-core:td>
					<label><liferay-ui:message key="USER_ID" /></label>
				</alepo-core:td>
				<alepo-core:td>
					<b><%=subscriberId%></b>
					<input type="hidden" name="<portlet:namespace/>subscriberId" value="<%=subscriberId %>" />
				</alepo-core:td>
			</alepo-core:tr>
			<% if(accumulatorType.equalsIgnoreCase("datapass")){%>
			<alepo-core:tr>
				<alepo-core:td>
					<label><liferay-ui:message key="PASS_NAME" /></label>
				</alepo-core:td>
				<alepo-core:td>
				    <input type="hidden" name="passId" value="<%=passId %>" />
				    <b><%=passName %></b>	    
				</alepo-core:td>
			</alepo-core:tr>
			<%	}else{%>
			<alepo-core:tr>
				<alepo-core:td>
					<label><liferay-ui:message key="ASSET_NAME" /></label>
				</alepo-core:td>
				<alepo-core:td>
					<input type="hidden" name="accumulatorType" value="<%=accumulatorType%>" />
					<b for="bankName"><%=assetName %></b>	    
				</alepo-core:td>
			</alepo-core:tr>
		    <% }%>
			<alepo-core:tr>
				<alepo-core:td><label><liferay-ui:message key="TRANSACTION_TYPE"/></label></alepo-core:td>
				<alepo-core:td>
					<b><liferay-ui:message key="CREDIT"/>&nbsp;&nbsp;<alepo-core:radio checked="checked" value="Credit" name="transactionType" ></alepo-core:radio>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
					<liferay-ui:message key="DEBIT"/>&nbsp;&nbsp;<alepo-core:radio value="Debit" name="transactionType" ></alepo-core:radio>
					</b>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td>
					<label><liferay-ui:message key="TRANSACTION_VALUE"/>&nbsp;&nbsp;(GB:MB:KB)<font color="red">*</font></label>
				</alepo-core:td>
				<alepo-core:td>
					<input type="text" class="required RegularExpression" expression="^[0-9:]*$"  value="00:00:00" id="volume" />
					<input type="hidden" name="volume" value="0"/>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr>
				<alepo-core:td>
					<label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
				</alepo-core:td>
				<alepo-core:td>
					<textarea name="<portlet:namespace/>operationComment" class="required" maxlength="750"></textarea>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<input id="update-button" class="update-button" type="submit" onclick="return onChangeBigUnitToSmallUnit()" value="<liferay-ui:message key="UPDATE" />" />
			<input id="cancel-button" class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this);" />
		</div>
	</form>
</fieldset>