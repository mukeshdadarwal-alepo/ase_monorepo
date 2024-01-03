<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.model.AirTimeReversalPolicy"/>
<jsp:directive.page import="com.alepo.product.ase.service.AirTimeReversalPolicyLocalServiceUtil"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil" />

<%
  actionURL.setParameter("ENTITY", "com.alepo.product.ase.model.AirTimeReversalPolicy");
	actionURL.setParameter("struts_action", "/ase/airtimereversalpolicy_action");
	renderURL.setParameter("struts_action", "/ase/airtimereversalpolicy_action");
	renderURL.setParameter("recId", "replaceRecId");
	actionURL.setParameter("CMD", "updateAirtimeReversalPolicy");
 	actionURL.setParameter("airtimereversalpolicyindex",request.getParameter("recId"));
 	PortletURL backURL = renderResponse.createRenderURL();
	backURL.setParameter("struts_action", "/ase/airtimereversalpolicy_action");
  
  AirTimeReversalPolicy airTimeReversalPolicy = AirTimeReversalPolicyLocalServiceUtil.getAirTimeReversalPolicy(Long.valueOf(request.getParameter("recId")));
  Map<String,String> timeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Time");
  timeMap.remove("2");
	long affiliateIndex=GetterUtil.getLong((String) request.getParameter("affiliateIndex"), 0);
	String requestType=GetterUtil.getString((String) request.getParameter("requestType"), "updateDefault");
	boolean isOverride = "Override".equalsIgnoreCase(requestType);
	if(isOverride)
	{
		actionURL.setParameter("CMD", "overrideAirtimeReversalPolicy");
 	  airTimeReversalPolicy.setAirtimeReversalPolicyIndex(0l);
		airTimeReversalPolicy.setAffiliateIndex(affiliateIndex);
	}else{
		actionURL.setParameter("CMD", "updateOverriddenAirtimeReversalPolicy");
	 	  airTimeReversalPolicy.setAirtimeReversalPolicyIndex(0l);
			airTimeReversalPolicy.setAffiliateIndex(affiliateIndex);
	}
	request.setAttribute("airTimeReversalPolicy", airTimeReversalPolicy);  
  request.setAttribute("timeUnitMap", timeMap);
%>

<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('airtime-ReversalPolicy-general-fm', false, true);
		initAll();
	});
 
 	function back(){
		location.href='<%=backURL.toString()%>';
	}

	function onSuccessExecute(data){
		<% if(isOverride || "update".equalsIgnoreCase(requestType)){%>
		var url = Liferay.PortletURL.createRenderURL();
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "affiliates_WAR_resellermanagement5231")%>');
		url.setPortletId('affiliates_WAR_resellermanagement5231');
		url.setParameter("struts_action","/ase/affiliates_view");
		url.setParameter("CMD","form");
		url.setParameter("recId",<%=affiliateIndex%>);
		url.setPortletMode("view");
		url.setWindowState("normal");
		window.location = url.toString();
		<%}else{%>
		location.reload();
		<%}%>
	}
   function checkFieldValue(){
      var returnVal = true;
			$('.manualCheck').remove();
      var reveresalTimeLimit=$("#reversaltimelimit");
      var reveresalTimeLimitValue = reveresalTimeLimit.val();
      var limitPerDay=$("#limitperday");
      var limitPerDayValue=limitPerDay.val();
      var limitPerMonth=$("#limitpermonth");
      var limitPerMonthValue=limitPerMonth.val();
      
			if(Number(reveresalTimeLimitValue) == 0){
        $(reveresalTimeLimit).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Please enter the values in Reversal Time Limit</label>');
					returnVal = false;
	    		}
       if((Number(limitPerMonthValue)!=0 || Number(limitPerDayValue)!=0) && (Number(limitPerDayValue)>Number(limitPerMonthValue))){
        $(limitPerMonth).after('<label generated="true" class="error manualCheck" style="display: inline;"><br>Wrong limit configuration between Day & Month</label>');
					returnVal = false;
       }
          return returnVal;
   }
</script>


<form id="airtime-ReversalPolicy-general-fm" name="updatefm" class="crudform" method="POST" onreset="resetAction()" action="<%=actionURL%>">
	<!-- Required Hidden Fields -->
	<input type="hidden" name="affiliateIndex" value="${airTimeReversalPolicy.affiliateIndex}" />
		<fieldset>
			<legend>
				<alepo-core:message key="AIRTIME_REVERSAL_POLICY" />
			</legend>
			<table class="taglib-search-iterator">
				<alepo-core:tr dependson="policyname">
					<alepo-core:td>
						<label for="policyname">
                                    
              <alepo-core:message key="AIRTIME_REVERSAL_POLICY_NAME" /><font color="red">*</font>
            </label>
					</alepo-core:td>
					<alepo-core:td>
						<alepo-core:input type="text" name="policyname" id="policyname" maxlength="255" value="${airTimeReversalPolicy.policyName}" class="required"/>	
					</alepo-core:td>
				</alepo-core:tr> 
        	<alepo-core:tr dependson="description">
		                    <alepo-core:td>
		                        <label for="description">
		                            <alepo-core:message key="AIRTIME_REVERSAL_POLICY_DESCRIPTION" dependson="description" />
          							  	</label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:textarea type="text" id="description" name="description" style="height: 48px;">${airTimeReversalPolicy.description}
                                                    </alepo-core:textarea>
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
						<alepo-core:input type="number" name="reversaltimelimit" id="reversaltimelimit" min="0" value="${airTimeReversalPolicy.reversalTimeLimit}"  style="width: 12%;" class="required"/>	
						<alepo-core:select name="reversaltimeunit" id="reversaltimeunit" style="width: 12.5%;">	
                <c:forEach items="${timeUnitMap}" var="timeUnitEntry">
                  <option value="${timeUnitEntry.key}" 
                    <c:out value="${timeUnitEntry.key==airTimeReversalPolicy.reversalTimeUnit?'selected':''}" />>${timeUnitEntry.value}</option>
                </c:forEach>
                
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
						<alepo-core:input type="number" value="${airTimeReversalPolicy.limitPerDay}" name="limitperday" id="limitperday" min="0"/>	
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
						<alepo-core:input type="number" value="${airTimeReversalPolicy.limitPerMonth}" name="limitpermonth" id="limitpermonth" min="0"/>	
					</alepo-core:td>
				</alepo-core:tr>          
				</table>
	
	<div class="actions">
			<%if(isOverride){%>
			<alepo-core:submit id="update-button" languageKey="Override" dependson="save" onclick="return checkFieldValue();"/>
			<%}else{%>
			<alepo-core:submit id="update-button" languageKey="UPDATE" dependson="save" onclick="return checkFieldValue();"/>
			<%}%>
			<input class="reset-button"	id="reset" type="reset" value="<liferay-ui:message key="RESET" />"> 
			<input class="cancel-button" id="cancel" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="back()">
		</div>
        
				</fieldset>
		
</form>