<%@page import="org.apache.commons.lang.StringUtils"%>
<jsp:directive.page isELIgnored="false"/>

<jsp:directive.page import="javax.portlet.PortletURL"/>
<jsp:directive.page import="com.alepo.product.ase.model.ZoneRates"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.BankTypesLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.BankTypes"/>
<jsp:directive.page import="com.alepo.product.ase.model.ZoneRateNames"/>
<jsp:directive.page import="com.alepo.product.ase.service.ZoneRateNamesLocalServiceUtil"/>
<%@ include file="../init.jsp"%>
<%@include file="../js/bankstoDeductSelect.jsp"%>
<%
    String zoneRateNameIndex = request.getParameter("recId");
    String zoneRateNameInd = request.getParameter("zoneRateNameIndex");
    String zoneRateName = "";
    String requestComingFrom=request.getParameter("mode");
    String voiceRateFromVname = request.getParameter("zonerateName");
    PortletURL createURL = renderResponse.createActionURL();
    createURL.setParameter("CMD", "addVoiceRate");
    createURL.setParameter("struts_action", "/ase/voicerates_action");
    createURL.setParameter("ENTITY", ZoneRates.class.getName());
    if(StringUtils.isNotBlank(requestComingFrom) && requestComingFrom.equals("VoiceRatenamePage"))
    {
        renderURL.setParameter("struts_action", "/ase/voiceratenames_action");
        renderURL.setParameter("CMD","edit");
        renderURL.setParameter("recId",String.valueOf(ZoneRateNamesLocalServiceUtil.getByZoneRateName(voiceRateFromVname).getZoneRateID()));
    }
    else
    {
        renderURL.setParameter("struts_action", "/ase/voicerates_action");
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

</script>
<form id="alepo-zonerate-fm" name="<portlet:namespace/>fm" action="<%=createURL%>" method="POST">
   <fieldset>
    <legend>
            <alepo-core:message key="ZONERATE_ZONE_RATES" />
    </legend>
    <table class="taglib-search-iterator" width="100%">
        <alepo-core:tr valign="top">
            <alepo-core:td width="7%">
               <table class="taglib-search-iterator">
                  <alepo-core:tr >
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="ZONERATE_ZONE_RATE_NAME" dependson="zoneRateID" />
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <c:if test="${zoneRateName != null}">
                           <input id="zoneRateIndexHiddenId" type="hidden" name="<portlet:namespace/>zoneRateID" maxlength="20" class="" value="${zoneRateNameIndex}" />
                        </c:if>
                        <c:choose>
                           <c:when test="${zoneRateName!= null}">
                              <label id="zoneRateNameId" style="float: left">${zoneRateName}</label>
                           </c:when>
                           <c:otherwise>
                              <alepo-core:select id="zoneRateID"  name="zoneRateID" style="width: 159px;" class="">
                                 <c:forEach items="${zoneRateNamesList}" var="zoneRateNamesObj">
                                    <option value="${zoneRateNamesObj.zoneRateID}">${zoneRateNamesObj.zoneRateName}</option>
                                 </c:forEach>
                              </alepo-core:select>
                           </c:otherwise>
                        </c:choose>
                     </alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr dependson="numberPrefix">
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="ZONERATE_NUMBER_PREFIX"  dependson="numberPrefix"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <alepo-core:input  name="numberPrefix" style="width: 150px" maxlength="50"/>
                     </alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr dependson="connectFee">
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="ZONERATE_CONNECT_FEE"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <alepo-core:input class="RegularExpression" expression="^\d*\.?([0-9]+)?$" style="width: 150px" name="connectFee"/>
                        ${currencySymbol}
                     </alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr dependson="firstUnitSec">
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="ZONERATE_FIRST_UNIT_SEC" dependson="firstUnitSec"/> 
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <alepo-core:input name="firstUnitSec" style="width: 150px" maxlength="18"class="digits"/>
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
                        <alepo-core:input name="perMinFeeFirstUnit"  class="RegularExpression" expression="^\d*\.?([0-9]+)?$" style="width: 150px" maxlength="18" />
                        ${currencySymbol}
                     </alepo-core:td>
                </alepo-core:tr> 
			</table>
            </alepo-core:td>
            <alepo-core:td valign="top" width="40%">
               <table class="taglib-search-iterator">
                  <alepo-core:tr dependson="countryCode">
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="ZONERATE_COUNTRY_CODE"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <alepo-core:input name="countryCode" maxlength="2" class=" number" style="width: 150px"/>
                     </alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr dependson="area">
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="ZONERATE_AREA"/>
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <alepo-core:input  name="area" style="width: 150px" maxlength="52"class="" />
                     </alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr dependon="nextUnitSec">
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="ZONERATE_NEXT_UNIT_SEC" /> 
                        </label>
                     </alepo-core:td>
                     <alepo-core:td>
                        <input type="text" name="nextUnitSec" style="width: 150px" maxlength="18"class=" digits"/>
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
                        <alepo-core:input type="text" name="perMinFeeNextUnit" class="RegularExpression" expression="^\d*\.?([0-9]+)?$" style="width: 150px"/>
                        ${currencySymbol} 
                     </alepo-core:td>
                  </alepo-core:tr>
                  <alepo-core:tr  dependson="blockNumberPrefix">
                     <alepo-core:td>
                        <label>
                           <alepo-core:message key="ZONERATE_BLOCK_NUMBER_PREFIX"/>
                        </label>
                     </alepo-core:td>
					 <alepo-core:td>
                       <alepo-core:check name="blockNumberPrefix" class=""  value="true" checked=""/>
                     </alepo-core:td>
                </alepo-core:tr>
               </table>
            </alepo-core:td>
        </alepo-core:tr>
		<alepo-core:tr>
	    <alepo-core:td dependson="fieldList" colspan="2">  
	        <table>
				<alepo-core:tr>
					<alepo-core:td width="5%">
					</alepo-core:td>
					<alepo-core:td>
						<label style="float: left">
							<alepo-core:message key="RATEPLAN_BANKSTODEDUCT"/>
						</label>
						<br>
						<alepo-core:select id="fieldList" name="fieldList" size="8" style="width: 280px; height: 120px;" multiple="multiple">
						<c:forEach items="${activeBankList}" var="bankType">
	                     <c:if test="${bankType.serviceUnitType=='Time'|| bankType.serviceUnitType =='Money' }">
	                        <option value="${bankType.bankTypeIndex}">${bankType.bankName}</option>
	                     </c:if>
						</c:forEach>
						</alepo-core:select>
	                </alepo-core:td>
					<alepo-core:td>
					   <input type="hidden" name="defaultValue" id="defaultValue"/><input type="hidden" name="dataTypes" id="dataTypes"/><br/>
					   <input type="button" id="add-button" value="<liferay-ui:message key="ADD_SELECTED" />&nbsp;&gt;&gt;" class="btn-add" to="<portlet:namespace/>destinationBanks" from="<portlet:namespace/>fieldList" style="width: 100px;"><br/><br/>
					   <input type="button" value="&lt;&lt;&nbsp;<liferay-ui:message key="REMOVE_DATA"/>" class="btn-remove delete-button" to="<portlet:namespace/>destinationBanks" from="<portlet:namespace/>fieldList" style="width: 100px;">
	               </alepo-core:td>
				   <alepo-core:td>
					   <label style="float: left">
						  <alepo-core:message key="SELECTED_BANK"/>
					   </label>
						<br>
						<alepo-core:select id="destinationBanks" name="destinationBanks" class="banksToDeductAdd" size="8" style="width: 280px; height: 120px;" multiple="multiple"/>
	               </alepo-core:td>
				   <alepo-core:td>
						<img src="<%=ctxPath%>/html/images/Up.png" class="btn-up" to="<portlet:namespace/>destinationBanks"/>
					   <br/>
					   <br/>
					   <img src="<%=ctxPath%>/html/images/Down.png" class="btn-down" to="<portlet:namespace/>destinationBanks"/>
	               </alepo-core:td>
				</alepo-core:tr>
			</table>			
	    </alepo-core:td>
	</alepo-core:tr>
    </table>
      <br />
      <hr />	
      <br />
      <div class="actions">
         <alepo-core:submit  id="save-button" languageKey="SAVE" onclick="chkSelectedBanksAdd();" dependson="save-voicerates-button"/>
         <alepo-core:button  id="reset-button" type="reset" class="reset-button" languageKey="RESET" onClick="resetForm(\"alepo-zonerate-fm\")"/>
         <alepo-core:button id="cancel-button" class="cancel-button" languageKey="CANCEL" onClick="goToAddVoiceRatesPage()"/>
      </div>
   </fieldset>
</form>