



<%@include file="../init.jsp"%>

<%
	
	actionURL.setParameter("ENTITY", ChargePolicy.class.getName());
	actionURL.setParameter("CMD", "updateChargePolicy");
	actionURL.setParameter("mvcPath", "/onetimecharge/onetimecharge_edit.jsp");
	actionURL.setParameter("generatePrimaryKey", "true");
	actionURL.setParameter("chargePolicyIndex", request.getParameter("recId"));
	
	Map<String, String> currencySymbolMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Constants");
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	
	request.setAttribute("taxTypes",TaxTypesLocalServiceUtil.getTaxTypeses(0,TaxTypesLocalServiceUtil.getTaxTypesesCount()) );
	
	request.setAttribute("discountsMap", SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Discounts"));
	request.setAttribute("gLcodeMap", SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "GLCode"));
	
	ChargePolicy oneTimeCharge = ChargePolicyLocalServiceUtil.getChargePolicy(Long.valueOf(request.getParameter("recId")));
	request.setAttribute("oneTimeCharge",oneTimeCharge);
	
	PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	backURL.setParameter("mvcPath", "/onetimecharge/onetimecharge_list.jsp");
	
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

<alepo-core:div class="card">
<form id="alepo-onetimecharge-fm" name="updatefm"   class="crudform" method="POST" action="<%=actionURL%>">
      <h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="ONE_TIME_CHARGE"/></h4> 
	  <alepo-core:div class="alepo-card-body border-bottom card-border-color">    
        	<alepo-core:div class="taglib-search-iterator row px-4">
		                <alepo-core:div dependson="oneTimeChargeName" class="col-md-6 pb-2">
		                    <alepo-core:div class="row">
		                        <label for="chargePolicyName">
		                            <alepo-core:message key="chargepolicy_CHARGEPOLICYNAME" dependson="chargePolicyName" /><font color="red">*</font></label>
		                        </label>
		                    </alepo-core:div>
		                    <alepo-core:div class="row">
		                        <alepo-core:input id="chargePolicyName"   name="chargePolicyName" maxlength="255" value="${oneTimeCharge.chargePolicyName}" class="required"/>
		                    </alepo-core:div>
		                </alepo-core:div>
		                
		                <alepo-core:div class="active col-md-6 pb-2 pt-1" dependson="active">
		                    <alepo-core:div class="row">
		                    	<alepo-core:check id="active" name="active" checked="${oneTimeCharge.active}" />
		                        <label><alepo-core:message key="ACTIVE" /></label>
		                    </alepo-core:div>
		                </alepo-core:div>
		                
		                 <alepo-core:div dependson="chargePolicyDescription" class="col-md-6 pb-2">
		                    <alepo-core:div class="row">
		                        <label>
		                            <alepo-core:message key="chargepolicy_CHARGEPOLICYDESCRIPTION" dependson="chargePolicyDescription" /></label>
		                        </label>
		                    </alepo-core:div>
		                    <alepo-core:div class="row">
		                        <alepo-core:textarea id="chargePolicyDescription" name="chargePolicyDescription" >${oneTimeCharge.chargePolicyDescription}</alepo-core:textarea>
		                    </alepo-core:div>
		                </alepo-core:div>
		                
		                <alepo-core:div dependson="charge" class="col-md-6 pb-2">
		                    <alepo-core:div class="row">
		                        <label>
		                            <alepo-core:message key="chargepolicy_CHARGE" /><font color="red">*</font></label>
		                        </label>
		                    </alepo-core:div>
		                    <div class="input-group row mb-3 pr-4">
                                    <div class="input-group-prepend">
                                      <span class="input-group-text input-group-left"><%=currencySymbol%></span>
                                    </div>
                                     <alepo-core:input id="charge" type="text" class="number mx-0 prepend-left required" name="charge" value="${oneTimeCharge.charge}" />
                             </div>
		                </alepo-core:div>
		                
		                <alepo-core:div dependson="GlCode" class="col-md-6 pb-2">
		                    <alepo-core:div class="row">
		                        <label>
		                            <alepo-core:message key="GL_CODE" />
		                        </label>
		                    </alepo-core:div>
		                    <alepo-core:div class="row">
		                        <alepo-core:select id="glcode" name="glcode">
		                            <c:forEach items="${gLcodeMap}" var="glCodeEntry">
		                                <option value="${glCodeEntry.key}" <c:out value="${glCodeEntry.key==oneTimeCharge.glcode?'selected':''}" />>${glCodeEntry.value}</option>
		                            </c:forEach>
		                        </alepo-core:select>
		                    </alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div dependson="taxPolicy" class="col-md-6 pb-2">
		                    <alepo-core:div class="row">
		                        <label >
		                            <alepo-core:message key="TAX_TYPE" dependson="taxPolicy" />
		                        </label>
		                    </alepo-core:div>
							<alepo-core:div class="row">
		                        <alepo-core:select id="taxPolicy" name="taxPolicy">
									<option value=""></option>
		                            <c:forEach items="${taxTypes}" var="taxType">
		                                <option value="${taxType.taxTypeIndex}" <c:out value="${taxType.taxTypeIndex==oneTimeCharge.taxPolicy?'selected':''}" />>${taxType.name}</option>
		                            </c:forEach>
		                        </alepo-core:select>
		                    </alepo-core:div>
		                </alepo-core:div>
			</alepo-core:div>
			</alepo-core:div>
		<div class="actions alepo-card-footer p-3 mx-2">
            <button type="submit" id="update-button" dependson="save">
              <i class="fa-solid fa-pencil btn-icon"></i> <alepo-core:message key="UPDATE"/>
            </button>
            <button type="reset" id="reset-button">
              <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
            </button>
			<button type="button" class="cancel-button" id="cancel-button" onclick="back()">
              <i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key="CANCEL"/>
            </button>
        </div>
</form>
</alepo-core:div>