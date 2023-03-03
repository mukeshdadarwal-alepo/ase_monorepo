<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>
<jsp:directive.page import="com.alepo.utils.UIHelper"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.BankTypesLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.BankTypes"/>
<jsp:directive.page import="com.alepo.product.ase.model.ZoneRates"/>
<jsp:directive.page import="com.alepo.product.ase.model.ZoneRateNames"/>
<jsp:directive.page import="com.alepo.product.ase.service.ZoneRatesLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.ZoneRateNamesLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.persistence.ZoneRatesPK"/>

<%@ include file="../init.jsp"%>
<%@ include file="../js/bankstoDeductSelect.jsp"%>


<%
    String zoneRateId = "";
    String numberPrefix = request.getParameter("recId");
    zoneRateId = GetterUtil.getString(request.getParameter("zonerateIndex"));
    String zoneRateIndex = "";
    String zoneRateName = "";
    ZoneRates zoneRates = null;
    ZoneRatesPK zoneRatesPk = null;
    ZoneRateNames zoneRateNames = null;
    String mode = request.getParameter("CMD");
    PortletURL renderURL2 = renderResponse.createRenderURL();
    if (request.getParameter("zonerateId") != null)
    {	
        zoneRateNames = ZoneRateNamesLocalServiceUtil.getZoneRateNames(GetterUtil.getLong(zoneRateId));
        zoneRateName = zoneRateNames.getZoneRateName();
    }
    zoneRateIndex = request.getParameter("zonerateIndex");
    zoneRatesPk = new ZoneRatesPK();
    zoneRatesPk.setZoneRateID(GetterUtil.getLong(zoneRateId));
    zoneRatesPk.setNumberPrefix(numberPrefix);
    zoneRates = ZoneRatesLocalServiceUtil.getZoneRates(zoneRatesPk);
    
    PortletURL updateURL = renderResponse.createActionURL();
    updateURL.setParameter("ENTITY", ZoneRates.class.getName());
    updateURL.setParameter("CMD", "updateVoiceRate");
    updateURL.setParameter("recId", numberPrefix);
    updateURL.setParameter("struts_action", "/ase/voicerates_action");
    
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
</script>
<form id="alepo-zonerate-updatefm" name="<portlet:namespace/>updatefm" action="<%=updateURL%>" method="POST" style="width: 750px">
    <fieldset>
        <legend>
            <big><alepo-core:message key="ZONERATE_ZONE_RATES" /> </big>
        </legend>
        <table class="taglib-search-iterator" width="90%">
            <alepo-core:tr valign="top">
                <alepo-core:td>
                    <table class="taglib-search-iterator">
                        <alepo-core:tr>
                            <alepo-core:td>
                                <label>
									<alepo-core:message key="ZONERATE_ZONE_RATE_NAME"  dependson="zoneRateID"/>
						    	</label>
                            </alepo-core:td>
                            <alepo-core:td>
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
                            </alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr dependson="numberPrefix">
                            <alepo-core:td>
                                <label>
									<alepo-core:message key="ZONERATE_NUMBER_PREFIX"  dependson="numberPrefix"/>
				            	</label>
                            </alepo-core:td>
                            <alepo-core:td>
                                <alepo-core:input name="numberPrefix" readonly="readonly" value="${zoneRates.numberPrefix}" class="" style="width: 50px" />
                            </alepo-core:td>
                        </alepo-core:tr>
                        
                        <alepo-core:tr dependon="connectFee">
                            <alepo-core:td>
                                <label>
									<alepo-core:message key="ZONERATE_CONNECT_FEE" />
								</label>
                            </alepo-core:td>
                            <alepo-core:td>
                                <alepo-core:input name="connectFee" style="width: 50px" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" value="<%=(zoneRates.getConnectFee())%>"/>
                                <c:out value="${currencySymbol}" />
                            </alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr dependson="firstUnitSec">
                            <alepo-core:td>
                                <label>
									<alepo-core:message key="ZONERATE_FIRST_UNIT_SEC" dependson="firstUnitSec"/>
								</label>
                            </alepo-core:td>
                            <alepo-core:td>
                                <alepo-core:input name="firstUnitSec" value="${zoneRates.firstUnitSec}" class=" digits" style="width: 50px" />
                                <alepo-core:message key="ZONERATE_SECONDS" />
                            </alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr dependson="perMinFeeFirstUnit">
                            <alepo-core:td>
                                <label>
									<alepo-core:message key="ZONERATE_PER_MIN_FEE_FIRST_UNIT" />
								</label>
                            </alepo-core:td>
                            <alepo-core:td>
                                <alepo-core:input name="perMinFeeFirstUnit" value="<%=zoneRates.getPerMinFeeFirstUnit()%>" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" style="width: 50px" />
                                <c:out value="${currencySymbol}"/>
                            </alepo-core:td>
                        </alepo-core:tr>
                    </table>
                </alepo-core:td>
                <alepo-core:td valign="bottom">
                    <table class="taglib-search-iterator">
                        <alepo-core:tr dependson="countryCode">
                            <alepo-core:td>
                                <label>
									<alepo-core:message key="ZONERATE_COUNTRY_CODE" /></label>
                            </alepo-core:td>
                            <alepo-core:td>
                                <alepo-core:input name="countryCode" maxlength="2" value="${zoneRates.countryCode}" class=" number" style="width: 50px" />
                            </alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr dependson="area">
                            <alepo-core:td>
                                <label>
									<alepo-core:message key="ZONERATE_AREA"/></label>
                            </alepo-core:td>
                            <alepo-core:td>
                                <alepo-core:input name="area" style="width: 50px" value="${zoneRates.area}" class="" />
                            </alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr dependson="nextUnitSec">
                            <alepo-core:td>
                                <label>
									<alepo-core:message key="ZONERATE_NEXT_UNIT_SEC" /></label>
                            </alepo-core:td>
                            <alepo-core:td>
                                <alepo-core:input name="nextUnitSec" class=" digits" style="width: 50px" value="${zoneRates.nextUnitSec}" />
                                <alepo-core:message key="ZONERATE_SECONDS" />
                            </alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr dependson="perMinFeeNextUnit">
                            <alepo-core:td>
                                <label>
									<alepo-core:message key="ZONERATE_PER_MIN_FEE_NEXT_UNIT" />
								</label>
                            </alepo-core:td>
                            <alepo-core:td>
                                <alepo-core:input name="perMinFeeNextUnit" style="width: 50px" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" value="<%=zoneRates.getPerMinFeeNextUnit()%>" />
                                <c:out value="${currencySymbol}" />
                            </alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr dependson="blockNumberPrefix">
                            <alepo-core:td>
                                <label>
									<alepo-core:message key="ZONERATE_BLOCK_NUMBER_PREFIX" />
								</label>
                            </alepo-core:td>
							<alepo-core:td>
                                <alepo-core:check name="blockNumberPrefix" class="" value="true" checked="${zoneRates.blockNumberPrefix}" />
                            </alepo-core:td>
                        </alepo-core:tr>
                    </table>
                </alepo-core:td>
            </alepo-core:tr>
        </table>
		<br/>
        <table>
            <alepo-core:tr>
                <alepo-core:td dependson="fieldList"><label style="float: left"><alepo-core:message key="RATEPLAN_BANKSTODEDUCT"/>
					</label>
                    <br>
                    <alepo-core:select id="fieldList" name="fieldList" size="8" style="width: 280px;" multiple="multiple">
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
                </alepo-core:td>
                <alepo-core:td width="20%" align="center"><input type="hidden" name="defaultValue" id="defaultValue" /><input type="hidden" name="dataTypes" id="dataTypes" /><br/>
                   <input type="button" id="add-button" value="<liferay-ui:message key="ADD_SELECTED" />&nbsp;&gt;&gt;" class="btn-add" to="<portlet:namespace/>destinationBanks" from="<portlet:namespace/>fieldList" style="width: 100px;"><br/><br/>
                  <input type="button" value="&lt;&lt;&nbsp;<liferay-ui:message key="REMOVE_DATA"/>" class="btn-remove delete-button" to="<portlet:namespace/>destinationBanks" from="<portlet:namespace/>fieldList" style="width: 100px;"></alepo-core:td>
                <alepo-core:td dependson="destinationBanks"><label style="float: left"><alepo-core:message key="SELECTED_BANK"/></label>
                    <br>
                    <alepo-core:select id="destinationBanks" name="destinationBanks" class="banksToDeductEdit1" size="8" style="width: 280px;" multiple="multiple">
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
                </alepo-core:td>
                <alepo-core:td align="center" width="5%">
                    <img src="<%=ctxPath%>/html/images/Up.png" class="btn-up" to="<portlet:namespace/>destinationBanks" />
                    <br/>
                    <br/>
                    <img src="<%=ctxPath%>/html/images/Down.png" class="btn-down" to="<portlet:namespace/>destinationBanks" />
                </alepo-core:td>
            </alepo-core:tr>
        </table>
        <br />
        <hr />
        <br />
        <div class="actions">
            <alepo-core:submit id="save-button" languageKey="UPDATE" onclick="chkSelectedBanksEdit();" dependson="update-voicerates-button"></alepo-core:submit>
            <input id="cancel-button" class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL"/>" onClick="javascript:Liferay.Popup.close(this);">
        </div>
    </fieldset>
</form>