<%@ include file="../init.jsp"%>
<%@page import="java.text.*" %>
<%@page import="com.liferay.portal.kernel.util.DateUtil"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil" %>
<%@page import="com.alepo.se.crm.inventory.enums.InventoryState"%>
<script type="text/javascript" src="<%=ctxPath%>/js/inventoryrepository.js?t=<%=new Date()%>"></script>

<%
    Map<String,String[]> result = new HashMap<String,String[]>();
    int resultCount = 0;
    int optionId3=0;

    String recId = request.getParameter("recId");
    actionURL.setParameter("CMD", "updateInventoryItem");
    actionURL.setParameter("recId", recId);
    InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(Long.parseLong(recId));
    InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(Long.valueOf(inventoryRepository.getInventoryTypeIndex()));
    Map<String, String> inventoryCategories = ConfUtil.getConfiguration("admin", "", "InventoryCategories");
    actionURL.setParameter("ENTITY",InventoryRepository.class.getName());

    PortletURL actionInvURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    actionInvURL.setParameter("CMD", "inventoryview");

    request.setAttribute("inventoryRepository",inventoryRepository);
    request.setAttribute("states", SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "InventoryStatus"));
    request.setAttribute("inventoryType", inventoryType);
    DateFormat df = new SimpleDateFormat(ConfUtil.get("admin.date.format"));
    String releaseDate="";
    String dateOfUse="";
    if(null!=inventoryRepository.getReleaseDate()){
        Date d1=inventoryRepository.getReleaseDate();
        releaseDate=DateUtil.getDate(d1, AjaxHelper.getAlepoDateFormat(), Locale.getDefault());
        request.setAttribute("releaseDate",releaseDate);
    }
    if(null!=inventoryRepository.getDateOfUse()){
        Date d2=inventoryRepository.getDateOfUse();
        dateOfUse=DateUtil.getDate(d2, AjaxHelper.getAlepoDateFormat(), Locale.getDefault());
        request.setAttribute("dateOfUse",dateOfUse);
    }

    String statusFrom  = InventoryRepositoryLocalServiceUtil.getInventoryStatus(inventoryRepository.getInventoryItem());
    String inventoryStateName = InventoryState.getInventoryStateName(inventoryRepository.getEsimStatus()).getFormattedName();
    String inventoryTypeCategory = inventoryCategories.get(Integer.toString(inventoryType.getCategory())).split(":")[0];
    request.setAttribute("inventoryTypeCategory", inventoryTypeCategory);
	String ServiceProviderName = (company.getWebId() != null ? company.getWebId() : "root") + "ISP";
%>
<script type="text/javascript">
    jQuery(document).ready(function() {
        $(".invent").hide();
        makeAjaxSubmit("alepo-inventory-fm",false,false);
        if(<%=!"eSIM".equals(inventoryTypeCategory)%>)
        {
        	$('.inventoryStatusFrom').addClass('mt-3');
        }
    });
    function cancelPage(){
        location.href='<%=renderURL.toString()%>'
    }

    function validateStatusTo(){
        var statusFrom = '<%=statusFrom%>';
        var statusTo = $("select[name=_inventoryrepository_WAR_inventorymanagement_status]").val();
        if(statusFrom == "Held" && statusTo == "0")
        {
            $("#releaseDate").val("");
        }
        return true;
    }
</script>
<alepo-core:div class="card">
<div class="card">
        <form id="alepo-inventory-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST" onsubmit="validateStatusTo()">
            <input type="hidden" name="<portlet:namespace/>userIndex" value="${inventoryRepository.userIndex !=null?inventoryRepository.userIndex:'' }"/>
            <input type="hidden" name="inventoryRepositoryIndex" value="${inventoryRepository.inventoryRepositoryIndex }"/>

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
                        <alepo-core:div class="row pb-2">
                            <alepo-core:input name="inventoryItem" maxlength="50"  value="${inventoryRepository.inventoryItem}" class="" />
                        </alepo-core:div>


                        <alepo-core:div class="row pt-2">
                            <label>
                                <alepo-core:message key="INVENTORY_REPOSITORY_STATUS_TO" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row px-1">
                            <c:choose>
                                <c:when test="${inventoryRepository.status==0}">
                                    <alepo-core:select name="status" class="">
                                        <c:forEach items="${states}" var="statesEntry">
                                            <c:if test="${(statesEntry.key =='0')  || (statesEntry.key =='2') ||(statesEntry.key=='3')}">
                                                <option value="${statesEntry.key}"
                                                        <c:out value="${statesEntry.key == '0' ?'selected':''}"/>>${statesEntry.value}
                                                </option>
                                            </c:if>
                                        </c:forEach>
                                    </alepo-core:select>
                                </c:when>
                                <c:when test="${inventoryRepository.status==2}">
                                    <alepo-core:select name="status" class="">
                                        <c:forEach items="${states}" var="statesEntry">
                                            <c:if test="${(statesEntry.key =='0')  || (statesEntry.key =='2')}">
                                                <option value="${statesEntry.key}"
                                                        <c:out value="${statesEntry.key =='2'?'selected':''}"/>>${statesEntry.value}
                                                </option>
                                            </c:if>
                                        </c:forEach>
                                    </alepo-core:select>
                                </c:when>
                                <c:when test="${inventoryRepository.status==3}">
                                    <alepo-core:select name="status" class="">
                                        <c:forEach items="${states}" var="statesEntry">
                                            <c:if test="${(statesEntry.key =='0')  || (statesEntry.key =='2')||(statesEntry.key=='3')}">
                                                <option value="${statesEntry.key}"
                                                        <c:out value="${statesEntry.key =='3'?'selected':''}"/>>${statesEntry.value}
                                                </option>
                                            </c:if>
                                        </c:forEach>
                                    </alepo-core:select>
                                </c:when>
                                <c:when test="${inventoryRepository.status==9}">
                                    <alepo-core:select name="status" class="">
                                        <c:forEach items="${states}" var="statesEntry">
                                            <c:if test="${(statesEntry.key =='0') || (statesEntry.key =='2')  || (statesEntry.key =='3')||(statesEntry.key=='9')}">
                                                <option value="${statesEntry.key}"
                                                    <c:out value="${statesEntry.key =='9'?'selected':''}"/>>${statesEntry.value}
                                                </option>
                                            </c:if>
                                        </c:forEach>
                                    </alepo-core:select>
                                </c:when>
                                <c:otherwise>
                                    <c:set var="message" scope="request" value="Status of Allocated inventory cannot be changed. To change the status,first  release the inventory."/>
                                    <c:out value="${message}"/>
                                </c:otherwise>
                            </c:choose>
                        </alepo-core:div>


                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pt-3 pl-0" >
                        <alepo-core:div class="row pt-2 mt-1">
					        <alepo-core:div class="col-3">
						        <label><liferay-ui:message key="INVENTORY_REPOSITORY_INVENTORY_TYPE_INDEX" /></label>
					        </alepo-core:div>
					        <alepo-core:div class="col-9">
                                <c:out value="${inventoryType.inventoryTypeName}"/>
					        </alepo-core:div>
				        </alepo-core:div>

                        <alepo-core:div class="row inventoryStatusFrom pt-2">
					        <alepo-core:div class="col-3">
						        <label><liferay-ui:message key="INVENTORY_REPOSITORY_STATUS_FROM" /></label>
					        </alepo-core:div>
					        <alepo-core:div class="col-9">
                                <%=statusFrom%>
					        </alepo-core:div>
				        </alepo-core:div>
                        
                        <c:if test="${inventoryTypeCategory eq 'eSIM'}">
                            <alepo-core:div class="row pt-3">
					            <alepo-core:div class="col-3">
						            <label><liferay-ui:message key="ESIM_INVENTORY_REPOSITORY_STATUS_FROM" /></label>
					            </alepo-core:div>
					            <alepo-core:div class="col-9">
                                    <%=inventoryStateName%>
					            </alepo-core:div>
				            </alepo-core:div>
                        </c:if>
                    </alepo-core:div>
                    
                    <alepo-core:div class="col-md-6 pb-2">
                        <alepo-core:div class="row mt-2" >
                            <label>
                                <alepo-core:message key="COST" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row" >
                            <alepo-core:input name="cost" min="0" max="9999999999" class="number"  value="${inventoryRepository.cost}" />
                        </alepo-core:div>
                        <alepo-core:div class="row pt-2 mt-2">
                            <label>
                                <alepo-core:message key="INVENTORY_REPOSITORY_LOCATION" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input readonly="readonly" name="location" value="${inventoryRepository.location}" />
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2">

                        <alepo-core:div class="row mt-2">
                            <label>
                                <alepo-core:message key="INVENTORY_REPOSITORY_RELEASEDATE" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input readonly="readonly"
                                              name="releaseDate" size="25"
                                              id="releaseDate" value="${releaseDate}"
                                              class=""
                            />
                        </alepo-core:div>
                        <alepo-core:div class="row mt-3">
                            <label>
                                <alepo-core:message key="INVENTORY_REPOSITORY_USEDATE" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input readonly="readonly"
                                              name="dateOfUse" size="25" id="dateOfUse"
                                              value="${dateOfUse}" class=""
                            />
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2">
                        <alepo-core:div class="row mt-2" >
                            <label>
                                <alepo-core:message key="INVENTORY_REPOSITORY_BATCH_NUMBER" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row" >
                            <alepo-core:input name="batchNumber" maxlength="32" class="" value="${inventoryRepository.batchNumber}"/>
                        </alepo-core:div>
                        <alepo-core:div class="row pt-1 mt-2" >
                            <label>
                                <alepo-core:message key="INVENTORY_REPOSITORY_SERIAL_NO" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row" dependson="serailNumber">
                            <alepo-core:input name="serialNumber" maxlength="32" class="" value="${inventoryRepository.serialNumber}" />
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2">
                        <alepo-core:div class="row mt-2">
                            <label>
                                <alepo-core:message key="INVENTORY_REPOSITORY_QUARANTINE_PERIOD_DAYS" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input name="quarantinePeriod" value="${inventoryRepository.quarantinePeriod}"  maxlength="11" min="0" class="number" />
                        </alepo-core:div>
                        <alepo-core:div class="row pt-4 mt-3">
                            <div class="col-md-4 px-0"><label >
                                <alepo-core:message key="INVENTORY_REPOSITORY_USER_INDEX" />
                            </label></div>
                            <div class="col-md-6"><b><%=inventoryRepository.getUserIndex()==0?"None":SubscriberLocalServiceUtil.getSubscriber(inventoryRepository.getUserIndex()).getSubscriberId()%>
                            </b></div>
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2 mt-2">
                        <alepo-core:div class="row" >
                            <alepo-core:div class="col-md-4 d-flex px-0" dependson="totalCapacity">
                                <label>
                                    <alepo-core:message key="INVENTORY_REPOSITORY_TOTALCAPACITY" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="col-md-6">
                                <input type="hidden" name="totalCapacity" id="totalCapacity" />
                                <span class="totalCapacity ml-4">${inventoryRepository.totalCapacity}</span>
                            </alepo-core:div>

                        </alepo-core:div>
                    </alepo-core:div>

                    <alepo-core:div class="col-md-6 pb-2 mt-2">
                        <alepo-core:div class="row px-0" >

                            <alepo-core:div class="col-md-4 d-flex px-0" dependson="availableCapacity">
                                <label>
                                    <alepo-core:message key="INVENTORY_REPOSITORY_AVAILABLECAPACITY" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="col-md-6">
                                <input type="hidden" name="availableCapacity" id="availableCapacity" />
                                <span class="availableCapacity ml-4">${inventoryRepository.availableCapacity - inventoryRepository.reservedCapacity}</span>
                            </alepo-core:div>
                        </alepo-core:div>
                    </alepo-core:div>

                </div>
                <div class="row px-2 taglib-search-iterator">
                    <alepo-core:div class="col-md-6 pb-2">
                        <alepo-core:div class="row px-3 pb-1">
                            <label>
                                <alepo-core:message key="PARAMETER_INFORMATION" />
                            </label>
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
                            <alepo-core:input name="inputData1" maxlength="50" maxchars="50" class="" value="${inventoryRepository.inputData1!=null?inventoryRepository.inputData1:'' }"/>
                        </alepo-core:div>

                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="inputData1">

                        <alepo-core:div class="row">
                            <label for="inputData2">
                                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_2" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input name="inputData2" maxlength="50" class="" value="${inventoryRepository.inputData2!=null?inventoryRepository.inputData2:'' }" />
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="inputData3">
                        <alepo-core:div class="row">
                            <label for="inputData3">
                                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_3" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input name="inputData3" maxlength="50" maxchars="50" class=" "  value="${inventoryRepository.inputData3!=null?inventoryRepository.inputData3:'' }"/>
                        </alepo-core:div>

                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="inputData3">
                        <alepo-core:div class="row">
                            <label for="inputData4">
                                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_4" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input name="inputData4" maxlength="50" value="${inventoryRepository.inputData4!=null?inventoryRepository.inputData4:'' }" />
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="inputData5">
                        <alepo-core:div class="row">
                            <label for="inputData5">
                                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_5" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input name="inputData5" maxlength="50" maxchars="50" class="" value="${inventoryRepository.inputData5!=null?inventoryRepository.inputData5:'' }" />
                        </alepo-core:div>

                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="inputData5">
                        <alepo-core:div class="row">
                            <label for="inputData6">
                                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_6" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input name="inputData6" value="${inventoryRepository.inputData6!=null?inventoryRepository.inputData6:'' }" maxlength="50" />
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="inputData7">
                        <alepo-core:div class="row">
                            <label for="inputData7">
                                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_7" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input name="inputData7" maxlength="50" maxchars="50" class=""  value="${inventoryRepository.inputData7!=null?inventoryRepository.inputData7:'' }"/>
                        </alepo-core:div>

                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="inputData7">
                        <alepo-core:div class="row">
                            <label for="inputData8">
                                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_8" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input name="inputData8"  value="${inventoryRepository.inputData8!=null?inventoryRepository.inputData8:'' }" maxlength="50" />
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="inputData9">
                        <alepo-core:div class="row">
                            <label for="inputData9">
                                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_9" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input name="inputData9" maxlength="50" maxchars="50" class=""  value="${inventoryRepository.inputData9!=null?inventoryRepository.inputData9:'' }"/>
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2" dependson="inputData9">
                        <alepo-core:div class="row">
                            <label for="inputData10">
                                <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_10" />
                            </label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <alepo-core:input name="inputData10"  value="${inventoryRepository.inputData10!=null?inventoryRepository.inputData10:'' }" maxlength="50" />
                        </alepo-core:div>
                    </alepo-core:div>


                </div>
                <div class="row px-4 taglib-search-iterator">
                    <alepo-core:div class="col-md-6 pb-2" id="moreInventory">
                        <alepo-core:div class="row px-1">
                            <a href="#" onclick="jQuery('#moreInventory').css('display', 'none');jQuery('#moreInventoryLabel').css('display', '');jQuery('.invent').show(); return false;">
                                <alepo-core:message key="SHOW_MORE_PARAMETER" />
                            </a>
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="row px-3 pb-1" id="moreInventoryLabel" style="display: none;">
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
                                <alepo-core:input name="inputData11" maxlength="50"  value="${inventoryRepository.inputData11!=null?inventoryRepository.inputData11:'' }"/>
                            </alepo-core:div>

                        </alepo-core:div>
                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData11">
                            <alepo-core:div class="row">
                                <label for="inputData21">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_21" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData21" maxlength="50"  value="${inventoryRepository.inputData21!=null?inventoryRepository.inputData21:'' }"/>
                            </alepo-core:div>
                        </alepo-core:div>

                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData12">
                            <alepo-core:div class="row">
                                <label for="inputData12">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_12" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData12" maxlength="50"  value="${inventoryRepository.inputData12!=null?inventoryRepository.inputData12:'' }" />
                            </alepo-core:div>
                        </alepo-core:div>

                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData12">
                            <alepo-core:div class="row">
                                <label for="inputData22">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_22" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData22" maxlength="50"  value="${inventoryRepository.inputData22!=null?inventoryRepository.inputData22:'' }" />
                            </alepo-core:div>
                        </alepo-core:div>




                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData13">
                            <alepo-core:div class="row">
                                <label for="inputData13">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_13" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData13" maxlength="50" value="${inventoryRepository.inputData13!=null?inventoryRepository.inputData13:'' }" />
                            </alepo-core:div>
                        </alepo-core:div>


                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData13">
                            <alepo-core:div class="row">
                                <label for="inputData23">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_23" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData23" maxlength="50"  value="${inventoryRepository.inputData23!=null?inventoryRepository.inputData23:'' }" />
                            </alepo-core:div>
                        </alepo-core:div>






                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData14">
                            <alepo-core:div class="row">
                                <label for="inputData14">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_14" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData14" maxlength="50"  value="${inventoryRepository.inputData14!=null?inventoryRepository.inputData14:'' }" />
                            </alepo-core:div>

                        </alepo-core:div>


                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData14">

                            <alepo-core:div class="row">
                                <label for="inputData24">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_24" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData24" maxlength="50" value="${inventoryRepository.inputData24!=null?inventoryRepository.inputData24:'' }"  />
                            </alepo-core:div>
                        </alepo-core:div>





                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData15">
                            <alepo-core:div class="row">
                                <label for="inputData15">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_15" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData15" maxlength="50" value="${inventoryRepository.inputData15!=null?inventoryRepository.inputData15:'' }" />
                            </alepo-core:div>

                        </alepo-core:div>



                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData15">

                            <alepo-core:div class="row">
                                <label for="inputData25">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_25" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData25" maxlength="50"  value="${inventoryRepository.inputData25!=null?inventoryRepository.inputData25:'' }" />
                            </alepo-core:div>
                        </alepo-core:div>



                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData16">
                            <alepo-core:div class="row">
                                <label for="inputData16">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_16" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData16" maxlength="50" value="${inventoryRepository.inputData16!=null?inventoryRepository.inputData16:'' }"/>
                            </alepo-core:div>

                        </alepo-core:div>


                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData16">

                            <alepo-core:div class="row">
                                <label for="inputData26">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_26" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData26" maxlength="50" value="${inventoryRepository.inputData26!=null?inventoryRepository.inputData26:'' }" />
                            </alepo-core:div>
                        </alepo-core:div>



                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData17">
                            <alepo-core:div class="row">
                                <label for="inputData17">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_17" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData17" maxlength="50" value="${inventoryRepository.inputData17!=null?inventoryRepository.inputData17:'' }" />
                            </alepo-core:div>

                        </alepo-core:div>


                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData17">

                            <alepo-core:div class="row">
                                <label for="inputData27">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_27" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData27" maxlength="50" value="${inventoryRepository.inputData27!=null?inventoryRepository.inputData27:'' }" />
                            </alepo-core:div>
                        </alepo-core:div>



                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData18">
                            <alepo-core:div class="row">
                                <label for="inputData18">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_18" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData18" maxlength="50" value="${inventoryRepository.inputData18!=null?inventoryRepository.inputData18:'' }" />
                            </alepo-core:div>

                        </alepo-core:div>




                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData18">

                            <alepo-core:div class="row">
                                <label for="inputData28">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_28" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData28" maxlength="50" value="${inventoryRepository.inputData28!=null?inventoryRepository.inputData28:'' }" />
                            </alepo-core:div>
                        </alepo-core:div>



                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData19">
                            <alepo-core:div class="row">
                                <label for="inputData19">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_19" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData19" maxlength="50" value="${inventoryRepository.inputData19!=null?inventoryRepository.inputData19:'' }" />
                            </alepo-core:div>

                        </alepo-core:div>


                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData19">

                            <alepo-core:div class="row">
                                <label for="inputData29">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_29" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData29" maxlength="50" value="${inventoryRepository.inputData29!=null?inventoryRepository.inputData29:'' }" />
                            </alepo-core:div>
                        </alepo-core:div>



                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData20">
                            <alepo-core:div class="row">
                                <label for="inputData20">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_20" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData20" maxlength="50" value="${inventoryRepository.inputData20!=null?inventoryRepository.inputData20:'' }" />
                            </alepo-core:div>

                        </alepo-core:div>


                        <alepo-core:div class="col-md-6 pb-2" dependson="inputData20">

                            <alepo-core:div class="row">
                                <label for="inputData30">
                                    <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_30" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="inputData30" maxlength="50" maxchars="50" class="fromDate search sqlDate notPastDate"  value="${inventoryRepository.inputData30!=null?inventoryRepository.inputData30:'' }" readonly="readonly"  />
                            </alepo-core:div>
                        </alepo-core:div>



                    </div>
                    <hr />
                    <br />

                </div>


                <alepo-core:div class="actions alepo-card-footer mx-2">
                    <c:if test="${(inventoryRepository.status !='1')}">
                        <alepo-core:submit  id="update-button" languageKey="UPDATE"  iconClass="fa-solid fa-floppy-disk btn-icon" dependson="update"/>
                    </c:if>

                    <alepo-core:button id="cancel-button" iconClass="fa-solid fa-xmark btn-outline-icon" onclick="cancelPage()" languageKey="CANCEL" />
                </alepo-core:div>
            </div>

        </form>
    </div>
</alepo-core:div>

<script type="text/javascript">
  jQuery(document).ready(function() {
  		var defaultLabel= '<liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_1" />';
  		var inventoryType='<%=inventoryRepository.getInventoryTypeIndex()%>';
  		var url='<%=actionInvURL%>';
  		onChangeInventoryType(inventoryType,defaultLabel,url,'update');
  		$('#cost').val('<%=inventoryRepository.getCost()%>');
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
        $("[name=_inventoryrepository_WAR_inventorymanagement_location]").val('<%=ServiceProviderName%>');
    }
</script>