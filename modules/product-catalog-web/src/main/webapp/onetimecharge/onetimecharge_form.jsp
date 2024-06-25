



<%@include file="../init.jsp"%>



<%

	Map<String, String> currencySymbolMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Constants");
	String currencySymbol = currencySymbolMap.get("CurrencySymbol");
	List<TaxTypes> taxTypes= TaxTypesLocalServiceUtil.getTaxTypeses(0,TaxTypesLocalServiceUtil.getTaxTypesesCount());
	request.setAttribute("discountsMap", SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "Discounts"));
	request.setAttribute("taxTypes",taxTypes );
	request.setAttribute("gLcodeMap", SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "GLCode"));

    actionURL.setParameter("mvcPath", "/onetimecharge/onetimecharge_form.jsp");
	actionURL.setParameter("CMD", "addChargePolicy");
	actionURL.setParameter("ENTITY", "com.alepo.se.crm.pc.model.ChargePolicy");
	actionURL.setParameter("generatePrimaryKey", "true");
	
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
	function onSuccessExecute(data){
		if(data.statusCode == 0)
				{
					$('#oTableOneTimeCharge-list').before('<span class="response portlet-msg-success"> '+ data.statusText +'</span>');
					oTableOneTimeCharge.draw(true);
				}
				else
				{
					$('#alepo-onetimecharge-fm').before('<span class="response portlet-msg-error"> '+ getResponseMessageWithCovertedCode(data) +' </span>');
					oTableOneTimeCharge.draw(true);
				}
	}
	
</script>

<alepo-core:div class="card">
   <form id="alepo-onetimecharge-fm" name="fm"  class="crudform" method="POST"  action="<%=actionURL%>">
      <h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="ONE_TIME_CHARGE_TITLE"/></h4> 
      <alepo-core:div class="alepo-card-body border-bottom card-border-color">         
        <alepo-core:div class="taglib-search-iterator row px-4" >
        	<alepo-core:div class="col-md-6 pb-2" dependson="chargePolicyName">
		           <alepo-core:div class="row">
		                <label for="chargePolicyName">
		                   <alepo-core:message key="chargepolicy_CHARGEPOLICYNAME" dependson="chargePolicyName" /><font color="red">*</font>
						</label>
		           </alepo-core:div>
		           <alepo-core:div class="row">
		               <alepo-core:input id="chargePolicyName"   name="chargePolicyName" maxlength="255" class="required"/>
		           </alepo-core:div>
		   </alepo-core:div>
		   
		   <alepo-core:div class="active col-md-6 pb-2 pt-1" dependson="active">
		            <alepo-core:div class="row">
		            	<alepo-core:check id="active" name="active" checked="true"  />
		                 <label><alepo-core:message key="ACTIVE" /></label>
		             </alepo-core:div>
		    </alepo-core:div>
		   
		   <alepo-core:div dependson="chargePolicyDescription" class="col-md-6 pb-2">
		           <alepo-core:div class="row">
		                <label>
		                     <alepo-core:message key="chargepolicy_CHARGEPOLICYDESCRIPTION" dependson="chargePolicyDescription" />
						</label>
		            </alepo-core:div>
		            <alepo-core:div class="row">
		                    <alepo-core:textarea id="chargePolicyDescription" name="chargePolicyDescription" />
		             </alepo-core:div>
		   </alepo-core:div>
		                
		    <alepo-core:div dependson="charge" class="col-md-6 pb-2">
		              <alepo-core:div class="row">
		                  <label>
		                       <alepo-core:message key="chargepolicy_CHARGE" /><font color="red">*</font>
		                  </label>
		              </alepo-core:div>
		              <div class="input-group row mb-3 pr-4">
                            <div class="input-group-prepend">
                              <span class="input-group-text input-group-left"><%=currencySymbol%></span>
                            </div>
                             <alepo-core:input id="charge" type="text" name="charge" class="number  mx-0 prepend-left required"/>
                      </div>
		    </alepo-core:div>
		    
		     <alepo-core:div dependson="GlCode" class="col-md-6 pb-2">
		              <alepo-core:div class="row">
		                <label>
		                      <alepo-core:message key="GL_CODE" />
		                 </label>
		              </alepo-core:div>
		              <alepo-core:div class="row">
		                   <alepo-core:select id="glcode" name="GlCode">
		                            <c:forEach items="${gLcodeMap}" var="glCodeEntry">
		                                <option value="${glCodeEntry.key}" <c:out value="${'515'==glCodeEntry.key?'selected':''}" />>${glCodeEntry.value}</option>
		                            </c:forEach>
		                   </alepo-core:select>
		            </alepo-core:div>
			</alepo-core:div>
			
			<alepo-core:div dependson="taxPolicy" class="col-md-6 pb-2">
		            <alepo-core:div class="row">
		                 <label >
		                      <alepo-core:message key="TAX_TYPE" dependson="taxPolicy"/>
		                  </label>
		            </alepo-core:div>
						 <alepo-core:div class="row">
		                    <alepo-core:select id="taxPolicy" name="taxPolicy">
									<option value=""></option>
		                            <c:forEach items="${taxTypes}" var="taxType">
		                                <option value="${taxType.taxTypeIndex}" >${taxType.name}</option>
		                            </c:forEach>
		                     </alepo-core:select>
		                 </alepo-core:div>
		      </alepo-core:div>
        </alepo-core:div>
		</alepo-core:div>		
        <div class="actions alepo-card-footer p-3 mx-2">
            <button type="submit" id="save-button" dependson="save">
              <i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="SAVE"/>
            </button>
            <button type="reset" class="reset-button">
              <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
            </button>
			<button type="button" class="cancel-button" id="cancel-button" onclick="back()">
              <i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key="CANCEL"/>
            </button>
        </div>
</form>
</alepo-core:div>