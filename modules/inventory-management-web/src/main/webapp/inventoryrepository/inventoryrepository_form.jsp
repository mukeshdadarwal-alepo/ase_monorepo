<%@include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil" %>
<%@page import="com.alepo.se.crm.reseller.model.Affiliates" %>
<script type="text/javascript" src="<%=ctxPath%>/js/inventoryrepository.js?t=<%=new Date()%>">
</script>

<%
    Log logger=LogFactoryUtil.getLog("inventoryrepository_form.jsp");
    actionURL.setParameter("CMD", "addInventoryItem");
    actionURL.setParameter("ENTITY", InventoryRepository.class.getName());
    
    PortletURL actionInvURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    actionInvURL.setParameter("CMD", "inventoryview");
    List<InventoryType> inventoryTypeList = InventoryTypeLocalServiceUtil.getInventoryTypes(0, InventoryTypeLocalServiceUtil.getInventoryTypesCount());
    request.setAttribute("inventoryTypeList",inventoryTypeList);
    request.setAttribute("states",SystemConfigurationsLocalServiceUtil.getConfiguration("admin","InventoryStatus"));
    String locationName;
	String webId = company.getWebId();
	if (webId != null) {
	    StringBuilder builder = new StringBuilder();
	    int dotIndex = webId.indexOf('.');
	    if (dotIndex > 0) {
	        builder.append(webId, 0, dotIndex);
	    } else {
	        builder.append(webId);
	    }
	    builder.append("ISP");
	    locationName = builder.toString();
	} else {
		locationName = "rootISP";
	}
    if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
	    Affiliates affiliate=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex());
	    locationName=affiliate.getAffiliateName();		
	}
%>


<alepo-core:div class="card">
  <div class="card">
    <form id="alepo-inventory-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
      <h4 class="alepo-card-header generic-text-color">
        <alepo-core:message key="INVENTORY_REPOSITORY_INFORMATION" />
      </h4>
      <div class="alepo-card-body">
        <div class="row px-4 taglib-search-iterator">
          <alepo-core:div class="col-md-6 pb-2">
            <alepo-core:div class="row">
              <label>
                <alepo-core:message key="INVENTORY_REPOSITORY_INVENTORY_ITEM" dependson="inventoryItem" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row">
              <alepo-core:input name="inventoryItem" maxlength="50" class="" />
            </alepo-core:div>
            <alepo-core:div class="row">
              <label>
                <alepo-core:message key="INVENTORY_REPOSITORY_INVENTORY_TYPE_INDEX" dependson="inventoryTypeIndex" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row">
              <alepo-core:select name="inventoryTypeIndex" class="inventoryTypeIndex">
                <c:forEach items="${inventoryTypeList}" var="inventoryType">
                  <option value="${inventoryType.inventoryTypeIndex}">${inventoryType.inventoryTypeName}</option>
                </c:forEach>
              </alepo-core:select>
            </alepo-core:div>
          </alepo-core:div>
          <alepo-core:div class="col-md-6 pb-2" dependson="status">
            <alepo-core:div class="row">
              <label>
                <alepo-core:message key="INVENTORY_REPOSITORY_STATUS_TO" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row">
              <alepo-core:select name="status" class="">
                <c:forEach items="${states}" var="statesEntry">
                  <c:if test="${(statesEntry.key =='0')  || (statesEntry.key =='2') ||(statesEntry.key=='3')}">
                    <option value="${statesEntry.key}">${statesEntry.value}</option>
                  </c:if>
                </c:forEach>
              </alepo-core:select>
            </alepo-core:div>
            <alepo-core:div class="row">
              <label>
                <alepo-core:message key="INVENTORY_REPOSITORY_QUARANTINE_PERIOD_DAYS" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row">
              <alepo-core:input name="quarantinePeriod" maxlength="11" min="0" class="number" />
            </alepo-core:div>
          </alepo-core:div>
          <alepo-core:div class="col-md-6 pb-2">
           <alepo-core:div class="row" dependson="cost">
              <label>
                <alepo-core:message key="COST" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row" dependson="cost">
              <alepo-core:input name="cost" min="0" max="9999999999" class="number" value="" />
            </alepo-core:div>
            <alepo-core:div class="row pt-2">
              <label>
                <alepo-core:message key="INVENTORY_REPOSITORY_LOCATION" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row">
              <alepo-core:input readonly="readonly" name="location" value='<%=locationName%>' />
            </alepo-core:div>
          </alepo-core:div>
          <alepo-core:div class="col-md-6 pb-2">
            <alepo-core:div class="row" dependson="batchNumber">
              <label>
                <alepo-core:message key="INVENTORY_REPOSITORY_BATCH_NUMBER" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row" dependson="batchNumber">
              <alepo-core:input name="batchNumber" maxlength="32" class="" />
            </alepo-core:div>
            <alepo-core:div class="row" dependson="serailNumber">
              <label>
                <alepo-core:message key="INVENTORY_REPOSITORY_SERIAL_NO" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row" dependson="serailNumber">
              <alepo-core:input name="serialNumber" maxlength="32" class="" />
            </alepo-core:div>
          </alepo-core:div>
          <alepo-core:div class="col-md-6 pb-2">
            
             <alepo-core:div class="row py-2 align-items-center">
              <label class="mr-2">
                <alepo-core:message key="INVENTORY_REPOSITORY_USER_INDEX" />
              </label>
              <b>None</b>
            </alepo-core:div>
            <alepo-core:div class="row">
              &nbsp;
            </alepo-core:div>
            <alepo-core:div class="row">
              &nbsp;
            </alepo-core:div>
          </alepo-core:div>
          <alepo-core:div class="col-md-6 pb-2">
            <alepo-core:div class="row" >
                <alepo-core:div class="col-md-6 d-flex" dependson="totalCapacity">
                    <label>
                        <alepo-core:message key="INVENTORY_REPOSITORY_TOTALCAPACITY" />
                    </label>
                    <input type="hidden" name="totalCapacity" id="totalCapacity" />
                    <span class="totalCapacity ml-4"></span>
                </alepo-core:div>
                <alepo-core:div class="col-md-6 d-flex" dependson="availableCapacity">
                   <label>
                        <alepo-core:message key="INVENTORY_REPOSITORY_AVAILABLECAPACITY" />
                    </label>
                <input type="hidden" name="availableCapacity" id="availableCapacity" />
                <span class="availableCapacity ml-4"></span>
                </alepo-core:div>
            </alepo-core:div>
          </alepo-core:div>

        </div>
        <div class="row px-2 taglib-search-iterator">
          <alepo-core:div class="col-md-6 pb-2">
            <alepo-core:div class="row">
             <legend>
                <alepo-core:message key="PARAMETER_INFORMATION" />
              </legend>
              <hr />
            </alepo-core:div>
          </alepo-core:div>
        </div>
        <div class="row px-4 taglib-search-iterator">
          <alepo-core:div class="col-md-6 pb-2" dependson="inputData1">
            <alepo-core:div class="row">
              <label for="inputData1">
                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_1" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row">
              <alepo-core:input name="inputData1" maxlength="50" maxchars="50" class="" />
            </alepo-core:div>
            
          </alepo-core:div>
          <alepo-core:div class="col-md-6 pb-2" dependson="inputData1">
           
            <alepo-core:div class="row">
              <label for="inputData2">
                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_2" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row">
              <alepo-core:input name="inputData2" maxlength="50" class="" />
            </alepo-core:div>
          </alepo-core:div>
           <alepo-core:div class="col-md-6 pb-2" dependson="inputData3">
            <alepo-core:div class="row">
              <label for="inputData3">
                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_3" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row">
              <alepo-core:input name="inputData3" maxlength="50" maxchars="50" class=" " />
            </alepo-core:div>
            
          </alepo-core:div>
          <alepo-core:div class="col-md-6 pb-2" dependson="inputData3">
            <alepo-core:div class="row">
              <label for="inputData4">
                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_4" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row">
              <alepo-core:input name="inputData4" maxlength="50" />
            </alepo-core:div>
          </alepo-core:div>
          <alepo-core:div class="col-md-6 pb-2" dependson="inputData5">
            <alepo-core:div class="row">
              <label for="inputData5">
                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_5" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row">
              <alepo-core:input name="inputData5" maxlength="50" maxchars="50" class="" />
            </alepo-core:div>
            
          </alepo-core:div>
          <alepo-core:div class="col-md-6 pb-2" dependson="inputData5">
            <alepo-core:div class="row">
              <label for="inputData6">
                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_6" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row">
              <alepo-core:input name="inputData6" maxlength="50" />
            </alepo-core:div>
          </alepo-core:div>
          <alepo-core:div class="col-md-6 pb-2" dependson="inputData7">
            <alepo-core:div class="row">
              <label for="inputData7">
                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_7" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row">
              <alepo-core:input name="inputData7" maxlength="50" maxchars="50" class="" />
            </alepo-core:div>
            
          </alepo-core:div>
          <alepo-core:div class="col-md-6 pb-2" dependson="inputData7">
           <alepo-core:div class="row">
              <label for="inputData8">
                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_8" />
              </label>
            </alepo-core:div>
            <alepo-core:div class="row">
              <alepo-core:input name="inputData8" maxlength="50" />
            </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2" dependson="inputData9">
                <alepo-core:div class="row">
                <label for="inputData9">
                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_9" />
                </label>
                </alepo-core:div>
                <alepo-core:div class="row">
                <alepo-core:input name="inputData9" maxlength="50" maxchars="50" class="" />
                </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2" dependson="inputData9">
                <alepo-core:div class="row">
                <label for="inputData10">
                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_10" />
                </label>
                </alepo-core:div>
                <alepo-core:div class="row">
                <alepo-core:input name="inputData10" maxlength="50" />
                </alepo-core:div>
            </alepo-core:div>
          

        </div>
        <div class="row px-4 taglib-search-iterator">
          <alepo-core:div class="col-md-6 pb-2" id="moreInventory">
            <alepo-core:div class="row">
              <a href="#" onclick="jQuery('#moreInventory').css('display', 'none');jQuery('#moreInventoryLabel').css('display', '');jQuery('.invent').show(); return false;">
                <alepo-core:message key="SHOW_MORE_PARAMETER" />
              </a>
            </alepo-core:div>
          </alepo-core:div>
          <alepo-core:div class="row" id="moreInventoryLabel" style="display: none;">
           <a href="#" onclick="jQuery('#moreInventory').css('display', '');jQuery('#moreInventoryLabel').css('display', 'none');jQuery('.invent').hide();;return false;">
                <alepo-core:message key="HIDE_MORE_PARAMETER" />
              </a>
          </alepo-core:div>
        </div>
        <div class="invent">
          <div class="row px-4 taglib-search-iterator">
            <alepo-core:div class="col-md-6 pb-2" dependson="inputData11">
              <alepo-core:div class="row">
                <label for="inputData11">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_11" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData11" maxlength="50" value="" />
              </alepo-core:div>
             
            </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2" dependson="inputData11">
             <alepo-core:div class="row">
                <label for="inputData21">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_21" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData21" maxlength="50" value="" />
              </alepo-core:div>
            </alepo-core:div>

            <alepo-core:div class="col-md-6 pb-2" dependson="inputData12">
              <alepo-core:div class="row">
                <label for="inputData12">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_12" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData12" maxlength="50" value="" />
              </alepo-core:div>
            </alepo-core:div>

            <alepo-core:div class="col-md-6 pb-2" dependson="inputData12">
                <alepo-core:div class="row">
                <label for="inputData22">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_22" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData22" maxlength="50" value="" />
              </alepo-core:div>
            </alepo-core:div>




            <alepo-core:div class="col-md-6 pb-2" dependson="inputData13">
              <alepo-core:div class="row">
                <label for="inputData13">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_13" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData13" maxlength="50" value="" />
              </alepo-core:div>
            </alepo-core:div>


             <alepo-core:div class="col-md-6 pb-2" dependson="inputData13">
               <alepo-core:div class="row">
                <label for="inputData23">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_23" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData23" maxlength="50" value="" />
              </alepo-core:div>
            </alepo-core:div>






            <alepo-core:div class="col-md-6 pb-2" dependson="inputData14">
              <alepo-core:div class="row">
                <label for="inputData14">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_14" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData14" maxlength="50" value="" />
              </alepo-core:div>
              
            </alepo-core:div>

            
            <alepo-core:div class="col-md-6 pb-2" dependson="inputData14">
             
              <alepo-core:div class="row">
                <label for="inputData24">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_24" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData24" maxlength="50" value="" />
              </alepo-core:div>
            </alepo-core:div>





            <alepo-core:div class="col-md-6 pb-2" dependson="inputData15">
              <alepo-core:div class="row">
                <label for="inputData15">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_15" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData15" maxlength="50" value="" />
              </alepo-core:div>
             
            </alepo-core:div>



            <alepo-core:div class="col-md-6 pb-2" dependson="inputData15">
              
              <alepo-core:div class="row">
                <label for="inputData25">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_25" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData25" maxlength="50" value="" />
              </alepo-core:div>
            </alepo-core:div>



            <alepo-core:div class="col-md-6 pb-2" dependson="inputData16">
              <alepo-core:div class="row">
                <label for="inputData16">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_16" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData16" maxlength="50" value="" />
              </alepo-core:div>
             
            </alepo-core:div>


              <alepo-core:div class="col-md-6 pb-2" dependson="inputData16">
              
              <alepo-core:div class="row">
                <label for="inputData26">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_26" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData26" maxlength="50" value="" />
              </alepo-core:div>
            </alepo-core:div>



            <alepo-core:div class="col-md-6 pb-2" dependson="inputData17">
              <alepo-core:div class="row">
                <label for="inputData17">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_17" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData17" maxlength="50" value="" />
              </alepo-core:div>
             
            </alepo-core:div>


            <alepo-core:div class="col-md-6 pb-2" dependson="inputData17">
              
              <alepo-core:div class="row">
                <label for="inputData27">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_27" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData27" maxlength="50" value="" />
              </alepo-core:div>
            </alepo-core:div>



            <alepo-core:div class="col-md-6 pb-2" dependson="inputData18">
              <alepo-core:div class="row">
                <label for="inputData18">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_18" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData18" maxlength="50" value="" />
              </alepo-core:div>
             
            </alepo-core:div>




            <alepo-core:div class="col-md-6 pb-2" dependson="inputData18">
              
              <alepo-core:div class="row">
                <label for="inputData28">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_28" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData28" maxlength="50" value="" />
              </alepo-core:div>
            </alepo-core:div>



            <alepo-core:div class="col-md-6 pb-2" dependson="inputData19">
              <alepo-core:div class="row">
                <label for="inputData19">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_19" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData19" maxlength="50" value="" />
              </alepo-core:div>
             
            </alepo-core:div>


            <alepo-core:div class="col-md-6 pb-2" dependson="inputData19">
              
              <alepo-core:div class="row">
                <label for="inputData29">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_29" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData29" maxlength="50" value="" />
              </alepo-core:div>
            </alepo-core:div>



            <alepo-core:div class="col-md-6 pb-2" dependson="inputData20">
              <alepo-core:div class="row">
                <label for="inputData20">
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_20" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData20" maxlength="50" value="" />
              </alepo-core:div>
             
            </alepo-core:div>


             <alepo-core:div class="col-md-6 pb-2" dependson="inputData20">
            
              <alepo-core:div class="row">
                <label for="inputData30"> 
                  <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_30" />
                </label>
              </alepo-core:div>
              <alepo-core:div class="row">
                <alepo-core:input name="inputData30" maxlength="50" maxchars="50" class="fromDate search sqlDate notPastDate" readonly="readonly" value="" />
              </alepo-core:div>
            </alepo-core:div>



          </div> 
          <hr />
          <br />
 
        </div>
                      <alepo-core:div class="actions alepo-card-footer mx-2">
                <alepo-core:submit id="save-button" languageKey="SAVE" dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon" />
                <alepo-core:button id="reset-button" languageKey="RESET" iconClass="fa-solid fa-arrows-rotate btn-outline-icon" />
                <alepo-core:button id="cancel-button" onclick="cancelPage()" iconClass="fa-solid fa-xmark btn-outline-icon" languageKey="CANCEL" />
              </alepo-core:div>
        
    </form>
  </div>
</alepo-core:div>

<script type="text/javascript">
  jQuery(document).ready(function() {
    $(".invent").hide();
    makeAjaxSubmit("alepo-inventory-fm", false, true);

    var inventoryType = $(".inventoryTypeIndex").val();
    var defaultLabel = '<liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_1" />';
    var url = '<%=actionInvURL%>';
    onChangeInventoryType(inventoryType, defaultLabel, url, 'add');
    $('#inventoryTypeIndex').change(function() {
      onChangeInventoryType($(this).val(), defaultLabel, url, 'add');
    });
  });
  $("#reset-button").click(function() {
    resetInventoryForm();
  });

  function cancelPage() {

    location.href = '<%=renderURL.toString()%>'
  }

  function onSuccessExecute() {
    resetInventoryForm();
  }

  function resetInventoryForm() {
    resetForm('alepo-inventory-fm');
    $("[name=_inventoryrepository_WAR_inventorymanagement_location]").val('<%=PropsUtil.get("ServiceProviderName")%>');
  }
</script>