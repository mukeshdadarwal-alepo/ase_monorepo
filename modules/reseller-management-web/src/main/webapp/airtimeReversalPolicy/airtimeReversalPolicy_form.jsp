


<jsp:directive.include file="../init.jsp" />

<%
	renderURL.setParameter("mvcPath", "/airtimeReversalPolicy/airtimeReversalPolicy_view.jsp");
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
 	function closeForm()
	{
		location.href='<%=renderURL.toString()%>';
	}
</script>


<alepo-core:div class="card">
    <form id="airtimeReversalPolicy-general-fm" name="fm" class="crudform" method="POST" onreset="resetAction()" action="<%=actionURL%>">
        <h4 class="alepo-card-header generic-text-color">
            <alepo-core:message key="AIRTIME_REVERSAL_POLICY" />
        </h4>
        <alepo-core:div class="alepo-card-body">
            <alepo-core:div class="taglib-search-iterator row px-4">
                <alepo-core:div dependson="policyName" class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <label for="policyName">
                            <alepo-core:message key="AIRTIME_REVERSAL_POLICY_NAME" /><font color="red">*</font>
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <alepo-core:input type="text" name="policyName" id="policyName" maxlength="255" class="required"/>	
                    </alepo-core:div>
                </alepo-core:div> 
                <alepo-core:div dependson="description" class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <label for="description">
                            <alepo-core:message key="AIRTIME_REVERSAL_POLICY_DESCRIPTION" dependson="description" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <alepo-core:textarea type="text" id="description" name="description"/>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div dependson="reversaltimelimit" class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <label for="reversaltimelimit">
                            <liferay-ui:icon-help message="Time limit post which reversal will not be allowed after transaction" />
                            <alepo-core:message key="AIRTIME_REVERSAL_TIME_LIMIT" /><font color="red">*</font>
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                    	<alepo-core:div class="col-md-6 pb-2 px-0">
                        <alepo-core:input type="number" name="reversaltimelimit" id="reversaltimelimit" min="0" value="0" class="required" />	
                        </alepo-core:div>
                        <alepo-core:div class="col-md-6 pb-2 px-4">
	                        <alepo-core:select name="reversaltimeunit" id="reversaltimeunit">	
	                            <option value="0">Hour</option>
	                            <option value="1">Minute</option>
	                        </alepo-core:select>
                        </alepo-core:div>
                    </alepo-core:div>
                </alepo-core:div>  
                <alepo-core:div dependson="limitperday" class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <label for="limitperday">
                            <liferay-ui:icon-help message="0 or blank value would mean no limit is set"/>
                            <alepo-core:message key="AIRTIME_REVERSAL_TIME_LIMIT_PERDAY"/>
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <alepo-core:input type="number" name="limitperday" id="limitperday" min="0"/>	
                    </alepo-core:div>
                </alepo-core:div>              
                <alepo-core:div dependson="limitpermonth" class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <label for="limitpermonth">
                            <liferay-ui:icon-help message="0 or blank value would mean no limit is set"/>
                            <alepo-core:message key="AIRTIME_REVERSAL_TIME_LIMIT_PERMONTH"/>
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <alepo-core:input type="number" name="limitpermonth" id="limitpermonth" min="0"/>	
                    </alepo-core:div>
                </alepo-core:div>          
            </alepo-core:div>
            <alepo-core:div class="actions alepo-card-footer p-3 mx-2">
                <alepo-core:submit id="save-button" languageKey="SAVE" dependson="save" onclick="return checkFieldValue();"/>
                <input class="reset-button"	id="reset" type="reset" value="<liferay-ui:message key="RESET" />"> 
                <input class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="closeForm()">
            </alepo-core:div>
        </alepo-core:div>
    </form>
</alepo-core:div>