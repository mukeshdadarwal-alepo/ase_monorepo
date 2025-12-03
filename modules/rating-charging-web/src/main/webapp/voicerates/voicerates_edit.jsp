<%@ include file="../init.jsp"%>
<%@ include file="../js/bankstoDeductSelect.jsp"%>

<%
    String zoneRateId = "";
    String numberPrefix = request.getParameter("recId");
    zoneRateId = GetterUtil.getString(request.getParameter("zonerateIndex"));
    String zoneRateName = "";
    ZoneRates zoneRates = null;
    ZoneRatesPK zoneRatesPk = null;
    ZoneRateNames zoneRateNames = null;
    String mode = request.getParameter("CMD");
    if (request.getParameter("zonerateId") != null)
    {	
        zoneRateNames = ZoneRateNamesLocalServiceUtil.getZoneRateNames(GetterUtil.getLong(zoneRateId));
        zoneRateName = zoneRateNames.getZoneRateName();
    }
    zoneRatesPk = new ZoneRatesPK();
    zoneRatesPk.setZoneRateID(GetterUtil.getLong(zoneRateId));
    zoneRatesPk.setNumberPrefix(numberPrefix);
    zoneRates = ZoneRatesLocalServiceUtil.getZoneRates(zoneRatesPk);
    
    PortletURL updateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    updateURL.setParameter("ENTITY", ZoneRates.class.getName());
    updateURL.setParameter("CMD", "updateVoiceRate");
    updateURL.setParameter("recId", numberPrefix);
    
    request.setAttribute("zoneRates", zoneRates);
    request.setAttribute("zoneRateName", zoneRateName);
    request.setAttribute("name", ZoneRateNamesLocalServiceUtil.getZoneRateNames(zoneRates.getZoneRateID()).getZoneRateName());
    request.setAttribute("currencySymbol", ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf").get("CurrencySymbol"));
    
    List<BankTypes> activeBankList = BankTypesLocalServiceUtil.getActiveBanks();
    request.setAttribute("activeBankList", activeBankList);
    Set zonerateBankSet = new HashSet(Arrays.asList(zoneRates.getDestinationBanks().split(",")));
    String[] destinationBanksArray = {};
    if (zoneRates != null)
    {
        destinationBanksArray = zoneRates.getDestinationBanks().split(",");
    }
    
%>
<script type="text/javascript">
	jQuery(document).ready(function() {
		 
		makeAjaxSubmit('alepo-zonerate-updatefm', true, true);
	});
	
	$('.cancel').click(function(){
		Liferay.Popup.close(this);
	});	
	
	function chkSelectedBanksEdit(){
		//var length = $('.banksToDeductEdit1').children('option').length;		
		if($(".banksToDeductEdit1").val() == null && $('.banksToDeductEdit1').children('option').length == 0){			
			$(".banksToDeductEdit1").empty().append('<option selected="selected" value="">None</option>');
		}else if($('.banksToDeductEdit1').children('option').length > 0){			
			$(".banksToDeductEdit1").find("option").each(function() {       		
       		($(this).find("option:selected").val() >0)        			
       			$(this).attr('selected', 'selected');       		 
   		});
		}
	}
	function onSuccessExecute(data) 
	{
		parent.oTableZoneRates.draw(true);
	    showSuccessAlert('', data.statusText);
	}
</script>
<div class="container-fluid">
   <form id="alepo-zonerate-updatefm" name="<portlet:namespace/>updatefm" action="<%=updateURL%>" method="POST">
	<input type="hidden" name="primaryCheckColumns" value="cugId,msisdnNumber">
    <div class="colapse-section">
            <div class="row px-4 taglib-search-iterator">
                    <alepo-core:div class="col-sm-6 pb-2">
                        <div class="row">
                            <label>
								<alepo-core:message key="ZONERATE_ZONE_RATE_NAME"  dependson="zoneRateID"/>
						    </label>
                            <input id="zoneRateIndexHiddenId" type="hidden" name="<portlet:namespace/>zoneRateID" class="" value="${zoneRates.zoneRateID}" />
                                <label id="zoneRateNameId" style="float: left">
									<c:choose>
										<c:when test="${zoneRateNames !=null }">
											<c:out value="${zoneRateName}"/>
										</c:when>
										<c:otherwise>
											<c:out value="${name}"/>
										</c:otherwise>
									</c:choose>
								</label>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="numberPrefix" class="col-sm-6 pb-2">
                        <div class="row">
                            <label>
								<alepo-core:message key="ZONERATE_NUMBER_PREFIX"  dependson="numberPrefix"/>
				            </label>
                        </div>
                        <div class="row">
                            <alepo-core:input name="numberPrefix" readonly="readonly" value="${zoneRates.numberPrefix}" class="" />
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="firstUnitSec" class="col-sm-6 pb-2">
                        <div class="row">
                            <label>
								<alepo-core:message key="ZONERATE_FIRST_UNIT_SEC" dependson="firstUnitSec"/>
							</label>
                        </div>
                        <div class="row">
                             <alepo-core:input name="firstUnitSec" value="${zoneRates.firstUnitSec}" class=" digits" />
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="nextUnitSec" class="col-sm-6 pb-2">
                        <div class="row">
                            <label>
								<alepo-core:message key="ZONERATE_NEXT_UNIT_SEC" />
                            </label>
                        </div>
                        <div class="row">
                            <alepo-core:input name="nextUnitSec" class=" digits" value="${zoneRates.nextUnitSec}" />
                        </div>
                    </alepo-core:div>
                     <alepo-core:div dependson="perMinFeeFirstUnit" class="col-sm-6 pb-2">
                        <div class="row">
                            <label>
								<alepo-core:message key="ZONERATE_PER_MIN_FEE_FIRST_UNIT" />
							</label>
                        </div>
                        <div class="input-group row mb-3 pr-4">
                              <div class="input-group-prepend">
                                <span class="input-group-text input-group-left"><c:out value="${currencySymbol}"/></span>
                              </div>
                               <alepo-core:input name="perMinFeeFirstUnit" value="<%=zoneRates.getPerMinFeeFirstUnit()%>" class="RegularExpression mx-0 prepend-left" expression="^\d*\.?([0-9]+)?$"  />
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="perMinFeeNextUnit" class="col-sm-6 pb-2">
                        <div class="row">
                            <label>
								<alepo-core:message key="ZONERATE_PER_MIN_FEE_NEXT_UNIT" />
							</label>
                        </div>
                        <div class="input-group row mb-3 pr-4">
                              <div class="input-group-prepend">
                                <span class="input-group-text input-group-left"><c:out value="${currencySymbol}"/></span>
                              </div>
                                <alepo-core:input name="perMinFeeNextUnit" class="RegularExpression mx-0 prepend-left" expression="^\d*\.?([0-9]+)?$" value="<%=zoneRates.getPerMinFeeNextUnit()%>" />
                        </div>
                    </alepo-core:div>
                     <alepo-core:div dependson="countryCode" class="col-sm-6 pb-2">
                        <div class="row">
                            <label>
								<alepo-core:message key="ZONERATE_COUNTRY_CODE" />
                            </label>
                        </div>
                        <div class="row">
                             <alepo-core:input name="countryCode" maxlength="2" value="${zoneRates.countryCode}" class=" number" />
                        </div>
                    </alepo-core:div>
                     <alepo-core:div dependson="area" class="col-sm-6 pb-2">
                        <div class="row">
                            <label>
								<alepo-core:message key="ZONERATE_AREA"/>
                            </label>
                        </div>
                        <div class="row">
                            <alepo-core:input name="area"  value="${zoneRates.area}" class="" />
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="connectFee" class="col-sm-6 pb-2">
                        <div class="row">
                            <label>
								<alepo-core:message key="ZONERATE_CONNECT_FEE" />
							</label>
                        </div>
                        <div class="input-group row mb-3 pr-4">
                              <div class="input-group-prepend">
                                <span class="input-group-text input-group-left"><c:out value="${currencySymbol}"/></span>
                              </div>
                                <alepo-core:input name="connectFee"  class="RegularExpression mx-0 prepend-left" expression="^\d*\.?([0-9]+)?$" value="<%=(zoneRates.getConnectFee())%>"/>
                        </div>
                    </alepo-core:div>
                     <alepo-core:div dependson="blockNumberPrefix" class="col-sm-6 pb-2">
                        <div class="row pt-4">
                            <alepo-core:check name="blockNumberPrefix" class="" value="true" checked="${zoneRates.blockNumberPrefix}" />   
                            <label>
								<alepo-core:message key="ZONERATE_BLOCK_NUMBER_PREFIX" />
							</label>
                        </div>
                    </alepo-core:div>
        	</div>
            <alepo-core:div class="row px-4 taglib-search-iterator" >
                <alepo-core:div  class="col-sm-4 pb-2" dependson="fieldList">
                        <div class="row">
                            <label >
							    <alepo-core:message key="RATEPLAN_BANKSTODEDUCT"/>
						    </label>
                        </div>
                        <div class="row">
                            <alepo-core:select id="fieldList" name="fieldList" size="8" class="mulsel-ht"  multiple="multiple">
						<%
						    for (BankTypes obBankTypes : activeBankList)
						        {
						            if (obBankTypes.getServiceUnitType().equals("Time") || obBankTypes.getServiceUnitType().equals("Money"))
						            {
						                if (!zonerateBankSet.contains(String.valueOf(obBankTypes.getBankTypeIndex())))
						                {
						%>
										<option value="<%=obBankTypes.getBankTypeIndex()%>"><%=obBankTypes.getBankName()%></option>
						<%
						    }
						            }
						        }
						%>
                    </alepo-core:select>
                        </div>
                    </alepo-core:div>
                     <alepo-core:div class="col-sm-2 pb-2">
                        <div class="row pt-4 actions">
                           <input type="hidden" name="defaultValue" id="defaultValue" />
                           <input type="hidden" name="dataTypes" id="dataTypes" />
                           <br/>
                           <button type="button" id="add-button" class="btn-add w-75" to="<portlet:namespace/>destinationBanks" from="<portlet:namespace/>fieldList">
                               <i class="fa-solid fa-plus btn-icon"></i><liferay-ui:message key="ADD_SELECTED" />
                           </button>
                        </div>
                        <div class="row pt-4 actions">
                            <button type="button" class="btn-remove delete-button w-85" to="<portlet:namespace/>destinationBanks" from="<portlet:namespace/>fieldList">
                                <i class="fa-solid fa-minus btn-icon"></i><liferay-ui:message key="REMOVE_DATA"/>
                            </button>
                        </div>
                    </alepo-core:div>
                     <alepo-core:div dependson="destinationBanks"  class="col-sm-4 pb-2">
                        <div class="row">
                            <label >
						        <alepo-core:message key="SELECTED_BANK"/>
					        </label>
                        </div>
                        <div class="row">
                             <alepo-core:select id="destinationBanks" name="destinationBanks" class="banksToDeductEdit1 mulsel-ht" size="8"  multiple="multiple">
						<%
						   
						        for (String bankIndex : destinationBanksArray)
						        {
						            
						            if (!StringUtils.isEmpty(bankIndex))
						            {
						                BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(new Long(bankIndex));
						%>
									<option selected value="<%=bankTypes.getBankTypeIndex()%>"><%=bankTypes.getBankName()%></option>
						<%
						    }
						        }
						%>
						</alepo-core:select>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div class="col-sm-2 pb-2">
                        <div class="row pt-3">
                            <img src="<%=ctxPath %>/images/Up.png" class="btn-up" to="<portlet:namespace/>destinationBanks"/> --%>
                            <i class="btn-up fa-regular fa-circle-up iconssize" to="<portlet:namespace/>destinationBanks"></i>
                        </div>
                        <div class="row pt-3">
                            <img src="<%=ctxPath %>/images/Down.png" class="btn-down" to="<portlet:namespace/>destinationBanks"/>			 --%>
                            <i class="btn-down fa-regular fa-circle-down iconssize" to="<portlet:namespace/>destinationBanks"></i>
                        </div>
                    </alepo-core:div>
            </alepo-core:div>
            <div class="actions alepo-card-footer pt-3 mr-0 pr-0">
                <alepo-core:submit id="save-button" languageKey="UPDATE" onclick="chkSelectedBanksEdit();" dependson="update-voicerates-button" iconClass="fa-solid fa-floppy-disk btn-icon"></alepo-core:submit>
                <button type="button" id="cancel-button" class="cancel-button" onclick="javascript:Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
                </button>
            </div>
    </div>
    </form>
</div>