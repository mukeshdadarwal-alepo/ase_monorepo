<%@ include file="../init.jsp"%>
<%@include file="../js/bankstoDeductSelect.jsp"%>
<%
    String zoneRateNameIndex = request.getParameter("recId");
    String zoneRateNameInd = request.getParameter("zoneRateNameIndex");
    String zoneRateName = "";
    String requestComingFrom=request.getParameter("mode");
    String voiceRateFromVname = request.getParameter("zonerateName");
    PortletURL createURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    createURL.setParameter("CMD", "addVoiceRate");
    createURL.setParameter("ENTITY", ZoneRates.class.getName());
    if(StringUtils.isNotBlank(requestComingFrom) && requestComingFrom.equals("VoiceRatenamePage"))
    {
        renderURL.setParameter("mvcPath", "/voiceratenames/voiceratenames_form.jsp");
        renderURL.setParameter("CMD","edit");
        renderURL.setParameter("recId",String.valueOf(ZoneRateNamesLocalServiceUtil.getByZoneRateName(voiceRateFromVname).getZoneRateID()));
    }
    ZoneRateNames zoneratenames = null;
    if (zoneRateNameIndex != null)
    {
        zoneratenames = ZoneRateNamesLocalServiceUtil.getZoneRateNames(Long.parseLong(zoneRateNameIndex));
        zoneRateName = zoneratenames.getZoneRateName();
    }
    else
    {
        zoneRateName = request.getParameter("zonerateName");
        if (zoneRateName != null)
        {
            zoneRateNameIndex = String.valueOf(ZoneRateNamesLocalServiceUtil.getByZoneRateName(zoneRateName).getZoneRateID());
        }
    }
    
    Map<String, String> currencySymbolMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    String currencySymbol = currencySymbolMap.get("CurrencySymbol");
    List<ZoneRateNames> zoneRateNamesList = ZoneRateNamesLocalServiceUtil.getZoneRateNameses(0,
            ZoneRateNamesLocalServiceUtil.getZoneRateNamesesCount());
    request.setAttribute("zoneRateName", zoneRateName);
    request.setAttribute("zoneRateNameIndex", zoneRateNameIndex);
    request.setAttribute("zoneRateNamesList", zoneRateNamesList);
    request.setAttribute("currencySymbol", currencySymbol);
    request.setAttribute("activeBankList", BankTypesLocalServiceUtil.getActiveBanks());
%>
			
<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit("alepo-zonerate-fm",true,false);
	});
	
	function chkSelectedBanksAdd(){
		$(".banksToDeductAdd").find("option").each(function() {
	    	$(this).attr('selected', 'selected');
	    });
	}
	function goToAddVoiceRatesPage(){
		location.href='<%=renderURL.toString()%>';
	}
	function onSuccessExecute(data) 
	{
		parent.oTableZoneRates.draw(true);
	}

    function resetBanks() {
        var destinationBanks = document.querySelector('select[name="<portlet:namespace/>destinationBanks"]');
        var fieldList = document.querySelector('select[name="<portlet:namespace/>fieldList"]');
        if (destinationBanks && fieldList) {
            while (destinationBanks.options.length > 0) {
                var option = destinationBanks.options[0];
                fieldList.appendChild(option);
            }
            sortSelectOptions(fieldList);
        }
    }

    function sortSelectOptions(selectElement) {
        var options = Array.from(selectElement.options);
        options.sort(function(a, b) {
            return a.text.localeCompare(b.text);
        });
        selectElement.innerHTML = '';
        options.forEach(function(option) {
            selectElement.appendChild(option);
        });
    }
</script>
<style>
    .h100{
        height:100px !important;
    }
</style>
<div class="card">	
       <form id="alepo-zonerate-fm" name="<portlet:namespace/>fm" action="<%=createURL%>" method="POST">
        <h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="ZONERATE_ZONE_RATES" /></h4>
            <div class="alepo-card-body border-bottom card-border-color">
                <div class="row px-4 taglib-search-iterator">
                   <alepo-core:div class="col-md-6 pb-2">
                        <div class="row">
                            <label>
                                <alepo-core:message key="ZONERATE_ZONE_RATE_NAME" dependson="zoneRateID" />
                            </label>
                            <c:if test="${zoneRateName != null}">
                                <input id="zoneRateIndexHiddenId" type="hidden" name="<portlet:namespace/>zoneRateID" maxlength="20" class="" value="${zoneRateNameIndex}" />
                            </c:if>
                            <c:choose>
                            <c:when test="${zoneRateName!= null}">
                                <label id="zoneRateNameId"> : ${zoneRateName}</label>
                            </c:when>
                            <c:otherwise>
                                <alepo-core:select id="zoneRateID"  name="zoneRateID" class="">
                                    <c:forEach items="${zoneRateNamesList}" var="zoneRateNamesObj">
                                        <option value="${zoneRateNamesObj.zoneRateID}">${zoneRateNamesObj.zoneRateName}</option>
                                    </c:forEach>
                                </alepo-core:select>
                            </c:otherwise>
                            </c:choose>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="numberPrefix" class="col-md-6 pb-2">
                        <div class="row">
                            <label>
                                <alepo-core:message key="ZONERATE_NUMBER_PREFIX"  dependson="numberPrefix"/>
                            </label>
                        </div>
                        <div class="row">
                            <alepo-core:input  name="numberPrefix"  maxlength="50"/>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="firstUnitSec" class="col-md-6 pb-2">
                        <div class="row">
                            <label>
                                <alepo-core:message key="ZONERATE_FIRST_UNIT_SEC" dependson="firstUnitSec"/> 
                            </label>
                        </div>
                        <div class="row">
                            <alepo-core:input name="firstUnitSec"  maxlength="18"class="digits"/>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="nextUnitSec" class="col-md-6 pb-2">
                        <div class="row">
                            <label>
                                <alepo-core:message key="ZONERATE_NEXT_UNIT_SEC" /> 
                            </label>
                        </div>
                        <div class="row">
                            <input type="text" name="nextUnitSec" maxlength="18"class=" digits"/>
                        </div>
                    </alepo-core:div>
                     <alepo-core:div dependson="perMinFeeFirstUnit" class="col-md-6 pb-2">
                        <div class="row">
                            <label>
                                <alepo-core:message key="ZONERATE_PER_MIN_FEE_FIRST_UNIT" />
                            </label>
                        </div>
                        <div class="input-group row mb-3 pr-4">
                              <div class="input-group-prepend">
                                <span class="input-group-text input-group-left">${currencySymbol}</span>
                              </div>
                               <alepo-core:input name="perMinFeeFirstUnit"  class="RegularExpression mx-0 prepend-left" expression="^\d*\.?([0-9]+)?$" maxlength="18" />
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="perMinFeeNextUnit" class="col-md-6 pb-2">
                        <div class="row">
                            <label>
                                <alepo-core:message key="ZONERATE_PER_MIN_FEE_NEXT_UNIT" />
                            </label>
                        </div>
                        <div class="input-group row mb-3 pr-4">
                              <div class="input-group-prepend">
                                <span class="input-group-text input-group-left">${currencySymbol}</span>
                              </div>
                              <alepo-core:input type="text" name="perMinFeeNextUnit" class="RegularExpression mx-0 prepend-left" expression="^\d*\.?([0-9]+)?$" />
                        </div>
                    </alepo-core:div>
                     <alepo-core:div dependson="countryCode" class="col-md-6 pb-2">
                        <div class="row">
                            <label>
                                <alepo-core:message key="ZONERATE_COUNTRY_CODE"/>
                            </label>
                        </div>
                        <div class="row">
                            <alepo-core:input name="countryCode" maxlength="2" class=" number" />
                        </div>
                    </alepo-core:div>
                     <alepo-core:div dependson="area" class="col-md-6 pb-2">
                        <div class="row">
                            <label>
                                <alepo-core:message key="ZONERATE_AREA"/>
                            </label>
                        </div>
                        <div class="row">
                            <alepo-core:input  name="area" maxlength="52"class="" />
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="connectFee" class="col-md-6 pb-2">
                        <div class="row">
                            <label>
                                <alepo-core:message key="ZONERATE_CONNECT_FEE"/>
                            </label>
                        </div>
                        <div class="input-group row mb-3 pr-4">
                              <div class="input-group-prepend">
                                <span class="input-group-text input-group-left">${currencySymbol}</span>
                              </div>
                                <alepo-core:input class="RegularExpression mx-0 prepend-left" expression="^\d*\.?([0-9]+)?$" name="connectFee"/>
                        </div>
                    </alepo-core:div>
                     <alepo-core:div dependson="blockNumberPrefix" class="col-md-6 pb-2">
                        <div class="row pt-4">
                            <alepo-core:check name="blockNumberPrefix" class=""  value="true" checked=""/>
                            <label>
                                <alepo-core:message key="ZONERATE_BLOCK_NUMBER_PREFIX"/>
                            </label>
                        </div>
                    </alepo-core:div>
                </div>
                <alepo-core:div class="row px-4 taglib-search-iterator">
                    <alepo-core:div  class="col-md-4 pb-2" dependson="fieldList">
                        <div class="row">
                            <label >
							    <alepo-core:message key="RATEPLAN_BANKSTODEDUCT"/>
						    </label>
                        </div>
                        <div class="row">
                            <alepo-core:select id="fieldList" name="fieldList" size="8"  multiple="multiple" class="mulsel-ht h100">
                            <c:forEach items="${activeBankList}" var="bankType">
                            <c:if test="${bankType.serviceUnitType=='Time'|| bankType.serviceUnitType =='Money' }">
                                <option value="${bankType.bankTypeIndex}">${bankType.bankName}</option>
                            </c:if>
                            </c:forEach>
                            </alepo-core:select>
                        </div>
                    </alepo-core:div>
                     <alepo-core:div class="col-md-2 pb-2">
                        <div class="row pt-4">
                            <input type="hidden" name="defaultValue" id="defaultValue"/><input type="hidden" name="dataTypes" id="dataTypes"/><br/>
                            <button type="button" id="add-button" class="btn-add w-50" to="<portlet:namespace/>destinationBanks" from="<portlet:namespace/>fieldList"><i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key="ADD_SELECTED" />
                            </button>
                        </div>
                        <div class="row pt-4">
                            <button type="button" class="btn-remove delete-button w-50 d-flex" style="align-items:center;" to="<portlet:namespace/>destinationBanks" from="<portlet:namespace/>fieldList"><i class="fa-solid fa-minus pr-1 btn-icon"></i> <liferay-ui:message key="REMOVE_DATA"/>
                            </button>
                        </div>
                    </alepo-core:div>
                     <alepo-core:div dependson="destinationBanks"  class="col-md-4 pb-2">
                        <div class="row">
                            <label >
						        <alepo-core:message key="SELECTED_BANK"/>
					        </label>
                        </div>
                        <div class="row">
                            <alepo-core:select id="destinationBanks" name="destinationBanks" class="banksToDeductAdd mulsel-ht h100" size="8"  multiple="multiple">
                            </alepo-core:select>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-2 pb-2 pt-4">
                        <div class="row pt-3">
                            <img src="<%=ctxPath%>/images/Up.png" class="btn-up" to="<portlet:namespace/>destinationBanks"/>
                        </div>
                        <div class="row pt-3">
                            <img src="<%=ctxPath%>/images/Down.png" class="btn-down" to="<portlet:namespace/>destinationBanks"/>
                        </div>
                    </alepo-core:div>
                </alepo-core:div>
            </div>
            <div class="actions alepo-card-footer mx-2">
                <alepo-core:submit  id="save-button" languageKey="SAVE" onclick="chkSelectedBanksAdd();" dependson="save-voicerates-button" iconClass="fa-solid fa-floppy-disk btn-icon"/>
                <alepo-core:button  id="reset-button" type="reset" class="reset-button" languageKey="RESET" iconClass="fa-solid fa-arrows-rotate btn-outline-icon" onClick="resetForm(\"alepo-zonerate-fm\"); resetBanks();"/>
                <alepo-core:button id="cancel-button" class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onClick="goToAddVoiceRatesPage()"/>
            </div>
        </form>
</div>