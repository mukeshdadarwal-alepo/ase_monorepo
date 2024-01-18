
<%@ include file="../init.jsp" %>
<%@include file="../bankcrdbview/banktypes.js.jsp" %>
<%
	
	String passId="";
	String passName="";
	String assetName="";
	String remainder= ParamUtil.getString(request, "remainder");
	String subscriberId=ParamUtil.getString(request, "subscriberId");
	String accumulatorType=ParamUtil.getString(request, "accumulatorType");
	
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
	
     <div class="card">
    <form id="alepo-dataadjust-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
        <div class="alepo-card-body">
            <div class="row px-4 taglib-search-iterator">
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <label><liferay-ui:message key="USER_ID" /></label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <b><%=subscriberId%></b>
                        <input type="hidden" name="<portlet:namespace/>subscriberId" value="<%=subscriberId %>" />
                    </alepo-core:div>
                </alepo-core:div>
                <% if(accumulatorType.equalsIgnoreCase("datapass")){%>
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <label><liferay-ui:message key="PASS_NAME" /></label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="hidden" name="passId" value="<%=passId %>" />
                        <b><%=passName %></b>	    
                    </alepo-core:div>
                </alepo-core:div>
                <%	}else{%>
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <label><liferay-ui:message key="ASSET_NAME" /></label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="hidden" name="accumulatorType" value="<%=accumulatorType%>" />
                        <b for="bankName"><%=assetName %></b>	    
                    </alepo-core:div>
                </alepo-core:div>
                <% }%>
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row"><label><liferay-ui:message key="TRANSACTION_TYPE"/></label></alepo-core:div>
                    <alepo-core:div class="row">
                        <b><liferay-ui:message key="CREDIT"/>&nbsp;&nbsp;<alepo-core:radio checked="checked" value="Credit" name="transactionType" ></alepo-core:radio>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                        <liferay-ui:message key="DEBIT"/>&nbsp;&nbsp;<alepo-core:radio value="Debit" name="transactionType" ></alepo-core:radio>
                        </b>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <label><liferay-ui:message key="TRANSACTION_VALUE"/>&nbsp;&nbsp;(GB:MB:KB)<font color="red">*</font></label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" class="required RegularExpression" expression="^[0-9:]*$"  value="00:00:00" id="volume" />
                        <input type="hidden" name="volume" value="0"/>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <textarea name="<portlet:namespace/>operationComment" class="required" maxlength="750"></textarea>
                    </alepo-core:div>
                </alepo-core:div>
            </div>
	    <br/>
	    <hr/>
	    <br/>
        </div>
	    <div class="actions alepo-card-footer p-3 mx-2">
		    <input id="update-button" class="update-button" type="submit" onclick="return onChangeBigUnitToSmallUnit()" value="<liferay-ui:message key="UPDATE" />" />
		    <input id="cancel-button" class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this);" />
	    </div>
    </form>
    </div>
</fieldset>