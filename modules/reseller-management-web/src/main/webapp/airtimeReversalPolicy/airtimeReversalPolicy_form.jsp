<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.model.AirTimeReversalPolicy"/>
<jsp:directive.include file="../init.jsp" />

<%
	actionURL.setParameter("struts_action", "/ase/airtimereversalpolicy_action");
	renderURL.setParameter("struts_action", "/ase/airtimereversalpolicy_action");
	renderURL.setParameter("recId", "replaceRecId");
	actionURL.setParameter("CMD", "addAirtimeReversalPolicy");
 	actionURL.setParameter("generatePrimaryKey", "true");
%>

<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('airtimeReversalPolicy-general-fm', false, true);
   initAll();
	});
 
 function checkFieldValue(){
      var returnVal = true;
			$('.manualCheck').remove();
      var reveresalTimeLimit=$("#reversaltimelimit");
      var reveresalTimeLimitValue = reveresalTimeLimit.val();
      var limitPerDay=$("#limitperday");
      var limitPerDayValue=limitPerDay.val();
      var limitPerMonth=$("#limitpermonth");
      var limitPerMonthValue=limitPerMonth.val();
      
			if(Number(reveresalTimeLimitValue) == 0 && $('#policyName').val()){
       $("#reversaltimeunit").after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Please enter the values in Reversal Time Limit</label>');
					returnVal = false;
	    		}
       if((Number(limitPerMonthValue)!=0 || Number(limitPerDayValue)!=0) && (Number(limitPerDayValue)>Number(limitPerMonthValue))){
        $(limitPerMonth).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Wrong limit configuration between Day & Month</label>');
					returnVal = false;
       }
          return returnVal;
   }
</script>


<form id="airtimeReversalPolicy-general-fm" name="fm" class="crudform" method="POST" onreset="resetAction()" action="<%=actionURL%>">
		<fieldset>
			<legend>
				<alepo-core:message key="AIRTIME_REVERSAL_POLICY" />
			</legend>
			<table class="taglib-search-iterator">
				<alepo-core:tr dependson="policyName">
					<alepo-core:td>
						<label for="policyName">
              <alepo-core:message key="AIRTIME_REVERSAL_POLICY_NAME" /><font color="red">*</font>
            </label>
					</alepo-core:td>
					<alepo-core:td>
						<alepo-core:input type="text" name="policyName" id="policyName" maxlength="255" class="required"/>	
					</alepo-core:td>
				</alepo-core:tr> 
        	<alepo-core:tr dependson="description">
		                    <alepo-core:td>
		                        <label for="description">
		                            <alepo-core:message key="AIRTIME_REVERSAL_POLICY_DESCRIPTION" dependson="description" />
          							  	</label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:textarea type="text" id="description" name="description" style="height: 48px;"/>
		                    </alepo-core:td>
		                </alepo-core:tr>
         <alepo-core:tr dependson="reversaltimelimit">
					<alepo-core:td align="right">
						<label for="reversaltimelimit">
                                           <liferay-ui:icon-help message="Time limit post which reversal will not be allowed after transaction" />
              <alepo-core:message key="AIRTIME_REVERSAL_TIME_LIMIT" /><font color="red">*</font>
            </label>
					</alepo-core:td>
					<alepo-core:td>
						<alepo-core:input type="number" name="reversaltimelimit" id="reversaltimelimit" min="0" value="0" class="required" style="width: 12%;"/>	
					
						<alepo-core:select name="reversaltimeunit" id="reversaltimeunit" style="width: 12.5%;">	
                <option value="0">Hour</option>
								<option value="1">Minute</option>
                                     </alepo-core:select>
					</alepo-core:td>
				</alepo-core:tr>  
        
        <alepo-core:tr dependson="limitperday">
					<alepo-core:td align="right">
						<label for="limitperday">
                                     <liferay-ui:icon-help message="0 or blank value would mean no limit is set"/>
              <alepo-core:message key="AIRTIME_REVERSAL_TIME_LIMIT_PERDAY"/>
            </label>
					</alepo-core:td>
					<alepo-core:td>
						<alepo-core:input type="number" name="limitperday" id="limitperday" min="0"/>	
					</alepo-core:td>
				</alepo-core:tr>              
    <alepo-core:tr dependson="limitpermonth">
					<alepo-core:td align="right">
						<label for="limitpermonth">
                                       <liferay-ui:icon-help message="0 or blank value would mean no limit is set"/>
              <alepo-core:message key="AIRTIME_REVERSAL_TIME_LIMIT_PERMONTH"/>
            </label>
					</alepo-core:td>
					<alepo-core:td>
						<alepo-core:input type="number" name="limitpermonth" id="limitpermonth" min="0"/>	
					</alepo-core:td>
				</alepo-core:tr>          
				</table>
	
	<div class="actions">
			<alepo-core:submit id="save-button" languageKey="SAVE" dependson="save" onclick="return checkFieldValue();"/>
			<input class="reset-button"	id="reset" type="reset" value="<liferay-ui:message key="RESET" />"> 
			<input class="cancel-button" id="cancel" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="location.href='<%=renderURL.toString()%>'">
		</div>
        
				</fieldset>
		
</form>