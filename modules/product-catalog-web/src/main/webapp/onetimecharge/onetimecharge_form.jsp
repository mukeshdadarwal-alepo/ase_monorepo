<jsp:directive.page isELIgnored="false"/>

<jsp:directive.page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil" />
<jsp:directive.page import="java.util.Set" />
<%@include file="../init.jsp"%>



<%

	Map<String, String> currencySymbolMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Constants");
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	List<TaxTypes> taxTypes= TaxTypesLocalServiceUtil.getTaxTypeses(0,TaxTypesLocalServiceUtil.getTaxTypesesCount());
	request.setAttribute("discountsMap", SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Discounts"));
	request.setAttribute("taxTypes",taxTypes );
	request.setAttribute("gLcodeMap", SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "GLCode"));

    actionURL.setParameter("struts_action", "/ase/onetimecharge_action");
	actionURL.setParameter("CMD", "addChargePolicy");
	actionURL.setParameter("ENTITY", "com.alepo.product.ase.model.ChargePolicy");
	actionURL.setParameter("generatePrimaryKey", "true");

%>


<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-onetimecharge-fm', false, true);
	});
	function onSuccessExecute(data){
		if(data.statusCode == 0)
				{
					$('#alepo-onetimecharge-fm').find('#cancel-button').click();
					$('#oTableOneTimeCharge-list').before('<span class="response portlet-msg-success"> '+ data.statusText +'</span>');
					oTableOneTimeCharge.fnDraw(true);
				}
				else
				{
					$('#alepo-onetimecharge-fm').before('<span class="response portlet-msg-error"> '+ getResponseMessageWithCovertedCode(data) +' </span>');
					$('#alepo-onetimecharge-fm').find('#cancel-button').click();
					oTableOneTimeCharge.fnDraw(true);
				}
	}
	


	

 	
	
</script>

<form id="alepo-onetimecharge-fm" name="fm"  class="crudform" method="POST"  action="<%=actionURL%>">
    <fieldset>
        <legend>
            <alepo-core:message key="ONE_TIME_CHARGE_TITLE" />
        </legend>
        <table class="taglib-search-iterator" width="100%">
        	<tr valign="top">
				<alepo-core:td width="50%">
					<table class="taglib-search-iterator">
		                <alepo-core:tr dependson="chargePolicyName">
		                    <alepo-core:td>
		                        <label for="chargePolicyName">
		                            <alepo-core:message key="chargepolicy_CHARGEPOLICYNAME" dependson="chargePolicyName" /><font color="red">*</font>
								</label>
		                   
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:input id="chargePolicyName"   name="chargePolicyName" maxlength="255" class="required"/>
		                    </alepo-core:td>
		                </alepo-core:tr>
		                 <alepo-core:tr dependson="chargePolicyDescription" >
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="chargepolicy_CHARGEPOLICYDESCRIPTION" dependson="chargePolicyDescription" />
								</label>
		                    
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:textarea id="chargePolicyDescription" name="chargePolicyDescription" style="height: 48px;" />
		                    </alepo-core:td>
		                </alepo-core:tr>
		                <alepo-core:tr class="active" dependson="active">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="ACTIVE" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td align="left">
		                        <alepo-core:check id="active" name="active" checked="true"  />
		                    </alepo-core:td>
		                </alepo-core:tr>
		                <alepo-core:tr dependson="charge">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="chargepolicy_CHARGE" /><font color="red">*</font>
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:input id="charge" type="text" name="charge" class="number required"/><%=currencySymbol%>
		                    </alepo-core:td>
		                </alepo-core:tr>
		               <alepo-core:tr dependson="GlCode">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="GL_CODE" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:select id="glcode" name="GlCode">
		                            <c:forEach items="${gLcodeMap}" var="glCodeEntry">
		                                <option value="${glCodeEntry.key}" <c:out value="${'515'==glCodeEntry.key?'selected':''}" />>${glCodeEntry.value}</option>
		                            </c:forEach>
		                        </alepo-core:select>
		                    </alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="taxPolicy">
		                    <alepo-core:td >
		                        <label >
		                            <alepo-core:message key="TAX_TYPE" dependson="taxTypes"/>
		                        </label>
		                    </alepo-core:td>
							<alepo-core:td>
		                        <alepo-core:select id="taxPolicy" name="taxPolicy">
									<option value=""></option>
		                            <c:forEach items="${taxTypes}" var="taxType">
		                                <option value="${taxType.taxTypeIndex}" >${taxType.name}</option>
		                            </c:forEach>
		                        </alepo-core:select>
		                    </alepo-core:td>
		                </alepo-core:tr>
            		</table>
				</alepo-core:td>
				<td width="50%">
					<table>
					</table>
				<td>
			</tr>
			
        </table>
	<br><hr><br>
				
        <div class="actions">
            <alepo-core:submit id="save-button" languageKey="SAVE" dependson="save" />
            <input class="reset-button"	type="reset" value="<liferay-ui:message key="RESET" />"> 
			<alepo-core:button class="cancel-button" id="cancel-button" languageKey="CANCEL" onClick="oTableOneTimeCharge_cancelPage()"/>
        </div>
    </fieldset>
</form>