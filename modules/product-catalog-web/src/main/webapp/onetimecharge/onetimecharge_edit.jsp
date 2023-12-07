<jsp:directive.page isELIgnored="false"/>

<jsp:directive.page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil" />
<jsp:directive.page import="java.util.Set" />
<%@include file="../init.jsp"%>

<%
	
	actionURL.setParameter("ENTITY", "com.alepo.product.ase.model.ChargePolicy");
	actionURL.setParameter("CMD", "updateChargePolicy");
	actionURL.setParameter("struts_action", "/ase/onetimecharge_action");
	actionURL.setParameter("generatePrimaryKey", "true");
	actionURL.setParameter("chargePolicyIndex", request.getParameter("recId"));
	
	Map<String, String> currencySymbolMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Constants");
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	
	request.setAttribute("taxTypes",TaxTypesLocalServiceUtil.getTaxTypeses(0,TaxTypesLocalServiceUtil.getTaxTypesesCount()) );
	
	request.setAttribute("discountsMap", SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Discounts"));
	request.setAttribute("gLcodeMap", SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "GLCode"));
	
	ChargePolicy oneTimeCharge = ChargePolicyLocalServiceUtil.getChargePolicy(Long.valueOf(request.getParameter("recId")));
	request.setAttribute("oneTimeCharge",oneTimeCharge);
	
	PortletURL backURL = renderResponse.createRenderURL();
	backURL.setParameter("struts_action", "/ase/onetimecharge_action");
	
%>
<script type="text/javascript">
	function back(){
		location.href='<%=backURL.toString()%>';
	}
	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-onetimecharge-fm', false, true);
	});

	var active = "0";

	
</script>

<form id="alepo-onetimecharge-fm" name="updatefm"   class="crudform" method="POST" action="<%=actionURL%>">
    <fieldset>
        <legend>
            <alepo-core:message key="ONE_TIME_CHARGE" />
        </legend>
        <table class="taglib-search-iterator" width="100%">
        	<tr valign="top">
				<alepo-core:td width="50%">
					<table class="taglib-search-iterator">
		                <alepo-core:tr dependson="oneTimeChargeName">
		                    <alepo-core:td>
		                        <label for="chargePolicyName">
		                            <alepo-core:message key="chargepolicy_CHARGEPOLICYNAME" dependson="chargePolicyName" /><font color="red">*</font></label>
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:input id="chargePolicyName"   name="chargePolicyName" maxlength="255" value="${oneTimeCharge.chargePolicyName}" class="required"/>
		                    </alepo-core:td>
		                </alepo-core:tr>
		                 <alepo-core:tr dependson="chargePolicyDescription" >
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="chargepolicy_CHARGEPOLICYDESCRIPTION" dependson="chargePolicyDescription" /></label>
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:textarea id="chargePolicyDescription" name="chargePolicyDescription" style="height: 48px;" >${oneTimeCharge.chargePolicyDescription}</alepo-core:textarea>
		                    </alepo-core:td>
		                </alepo-core:tr>
						<alepo-core:tr class="active" dependson="active">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="ACTIVE" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td align="left">
		                        <alepo-core:check id="active" name="active" checked="${oneTimeCharge.active}" />
		                    </alepo-core:td>
		                </alepo-core:tr>
		                <alepo-core:tr dependson="charge">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="chargepolicy_CHARGE" /><font color="red">*</font></label>
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:input id="charge" type="text" class="number required" name="charge" value="${oneTimeCharge.charge}" /><%=currencySymbol%>
		                    </alepo-core:td>
		                </alepo-core:tr>
		                <alepo-core:tr dependson="GlCode">
		                    <alepo-core:td>
		                        <label>
		                            <alepo-core:message key="GL_CODE" />
		                        </label>
		                    </alepo-core:td>
		                    <alepo-core:td>
		                        <alepo-core:select id="glcode" name="glcode">
		                            <c:forEach items="${gLcodeMap}" var="glCodeEntry">
		                                <option value="${glCodeEntry.key}" <c:out value="${glCodeEntry.key==oneTimeCharge.glcode?'selected':''}" />>${glCodeEntry.value}</option>
		                            </c:forEach>
		                        </alepo-core:select>
		                    </alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="taxPolicy">
		                    <alepo-core:td>
		                        <label >
		                            <alepo-core:message key="TAX_TYPE" dependson="taxPolicy" />
		                        </label>
		                    </alepo-core:td>
							<alepo-core:td>
		                        <alepo-core:select id="taxPolicy" name="taxPolicy">
									<option value=""></option>
		                            <c:forEach items="${taxTypes}" var="taxType">
		                                <option value="${taxType.taxTypeIndex}" <c:out value="${taxType.taxTypeIndex==oneTimeCharge.taxPolicy?'selected':''}" />>${taxType.name}</option>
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
            <alepo-core:submit id="update-button" languageKey="UPDATE" dependson="save" />
            <input id="reset-button"	type="reset" value="<liferay-ui:message key="RESET" />"> 
			<alepo-core:button  id="cancel-button" class="cancel"  languageKey="CANCEL"  onClick="back()" /> 
        </div>
    </fieldset>
</form>