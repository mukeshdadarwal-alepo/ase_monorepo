<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"/>
<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page import="java.text.DateFormat"/>
<jsp:directive.page import="java.text.SimpleDateFormat"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.DateUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.alepo.product.ase.model.InventoryRepository"/>
<jsp:directive.page import="com.alepo.product.ase.service.InventoryRepositoryLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.InventoryType"/>
<jsp:directive.page import="com.alepo.product.ase.service.InventoryTypeLocalServiceUtil" />
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil" />
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>
<%@ include file="../init.jsp"%>
<%
	Map<String,String[]> result = new HashMap<String,String[]>();
	int resultCount = 0;
	int optionId3=0;
	PortletURL renderURL2 = renderResponse.createRenderURL();
			
	String recId = request.getParameter("recId");
	String strustAction="/ase/inventoryrepository_action";
	actionURL.setParameter("struts_action", strustAction);
	actionURL.setParameter("CMD", "updateInventoryItem");
	actionURL.setParameter("recId", recId);
	renderURL.setParameter("struts_action", strustAction);
	renderURL2.setParameter("struts_action", strustAction);
	InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(Long.parseLong(recId));
	actionURL.setParameter("ENTITY",InventoryRepository.class.getName());
	
	PortletURL actionInvURL = renderResponse.createActionURL();
    actionInvURL.setParameter("CMD", "inventoryview");
    actionInvURL.setParameter("struts_action", strustAction);
    
	request.setAttribute("inventoryRepository",inventoryRepository);
	request.setAttribute("states", SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "InventoryStatus"));
	request.setAttribute("inventoryType",InventoryTypeLocalServiceUtil.getInventoryType(Long.valueOf(inventoryRepository.getInventoryTypeIndex())));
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
%>
<script type="text/javascript">
jQuery(document).ready(function() {
	$(".invent").hide();
	makeAjaxSubmit("alepo-inventory-fm",false,false);	
});	
function cancelPage(){
	$("#search-list-panel").show();
	$("#content-panel").html("");
	$("#content-panel").hide();
	oTable.fnDraw(false);
}

function validateStatusTo(){
	var statusFrom = '<%=statusFrom%>';
	var statusTo = $("select[name=_inventoryrepository_WAR_inventorymanagement5231_status]").val();	 
       if(statusFrom == "Held" && statusTo == "0")
	   {
		$("#releaseDate").val("");   
	   }
	   return true;
}
</script>
<style type="text/css">
select {
 min-width: 257px;
 max-width: 257px;
}
input[type=text] {
     width: 250px;
}
</style>
<form id="alepo-inventory-fm" name="
    <portlet:namespace/>fm" action="<%= actionURL %>" method="POST" onsubmit="validateStatusTo()">
    <input type="hidden" name="
        <portlet:namespace/>userIndex" value="${inventoryRepository.userIndex !=null?inventoryRepository.userIndex:'' }"/>
        <input type="hidden" name="inventoryRepositoryIndex" value="${inventoryRepository.inventoryRepositoryIndex }"/>
        <fieldset>
            <legend>
                <alepo-core:message key="INVENTORY_REPOSITORY_INFORMATION" />
            </legend>
            <table class="taglib-search-iterator" width="100%">
                <alepo-core:tr>
                    <alepo-core:td  width="15%">
                        <label>
                            <alepo-core:message key="INVENTORY_REPOSITORY_INVENTORY_ITEM" dependson="inventoryItem"/>
                        </label>
                    </td>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input name="inventoryItem" value="${inventoryRepository.inventoryItem}"	class=""/>
                </alepo-core:td>
                <alepo-core:td  width="15%">
                    <label>
                        <alepo-core:message key="INVENTORY_REPOSITORY_INVENTORY_TYPE_INDEX" />
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <b for="inventoryTypeIndex">
                        <c:out value="${inventoryType.inventoryTypeName}"/>
                    </b>
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td  width="15%">
                    <label>
                        <alepo-core:message key="INVENTORY_REPOSITORY_STATUS_FROM" />
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <c:out value="<%=statusFrom%>">
                    </c:out>
                </alepo-core:td>
                <alepo-core:td  width="15%">
                    <label>
                        <alepo-core:message key="INVENTORY_REPOSITORY_STATUS_TO" />
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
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
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td  width="15%">
                    <label>
                        <alepo-core:message key="INVENTORY_REPOSITORY_USER_INDEX"/>
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <b><%=inventoryRepository.getUserIndex()==0?"None":SubscriberLocalServiceUtil.getSubscriber(inventoryRepository.getUserIndex()).getSubscriberId()%>
                    </b>
                </alepo-core:td>
                <alepo-core:td  width="15%">
                    <label>
                        <alepo-core:message key="INVENTORY_REPOSITORY_QUARANTINE_PERIOD_DAYS" />
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input name="quarantinePeriod" value="${inventoryRepository.quarantinePeriod}"
									min="0"
									class=" number"
									max="2147483647"
									 />
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td  width="15%">
                    <label>
                        <alepo-core:message key="INVENTORY_REPOSITORY_RELEASEDATE" />
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input readonly="readonly"
									name="releaseDate" size="25"
									id="releaseDate" value="${releaseDate}"
									class=""
									 />
                </alepo-core:td>
                <alepo-core:td  width="15%">
                    <label>
                        <alepo-core:message key="INVENTORY_REPOSITORY_USEDATE" />
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input readonly="readonly"
									name="dateOfUse" size="25" id="dateOfUse"
									value="${dateOfUse}" class=""
									 />
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td  width="15%">
                    <label>
                        <alepo-core:message key="INVENTORY_REPOSITORY_BATCH_NUMBER" />
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input name="batchNumber" class="" value="${inventoryRepository.batchNumber}"/>
                </alepo-core:td>
                <alepo-core:td  width="15%">
                    <label>
                        <alepo-core:message key="INVENTORY_REPOSITORY_LOCATION" />
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input readonly="readonly" name="location" class="" value="${inventoryRepository.location}"/>
                </alepo-core:td>
            </alepo-core:tr>
            
            <alepo-core:tr>
                <alepo-core:td  width="15%">
                    <label>
                        <alepo-core:message key="INVENTORY_REPOSITORY_SERIAL_NO" />
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input name="serialNumber" class="" value="${inventoryRepository.serialNumber}"/>
                </alepo-core:td>
                <alepo-core:td  width="15%" dependson="cost">
						<label><alepo-core:message key="COST" /></label>
					</alepo-core:td>
					<alepo-core:td  width="35%" dependson="cost">
						<alepo-core:input name="cost" min="0" max="9999999999" class="number" value="${inventoryRepository.cost}"/>
					</alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr >
				<alepo-core:td  width="15%" dependson="totalCapacity">
					<label><alepo-core:message key="INVENTORY_REPOSITORY_TOTALCAPACITY" /></label>
				</alepo-core:td>
				<alepo-core:td  width="35%" dependson="totalCapacity">
					<span id="totalCapacity">${inventoryRepository.totalCapacity}</span>
				</alepo-core:td>
				<alepo-core:td  width="15%" dependson="availableCapacity">
					<label><alepo-core:message key="INVENTORY_REPOSITORY_AVAILABLECAPACITY" /></label>
				</alepo-core:td>
				<alepo-core:td  width="35%" dependson="availableCapacity">
					<span id="availableCapacity">${inventoryRepository.availableCapacity - inventoryRepository.reservedCapacity}</span>
				</alepo-core:td>
			</alepo-core:tr>
        </table>
        <table  width="100%" class="taglib-search-iterator">
            <alepo-core:tr>
                <alepo-core:td colspan="4">
                    <hr/>
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td colspan="4">
                    <legend >
                        <alepo-core:message key="PARAMETER_INFORMATION" />
                    </legend>
                </alepo-core:td>
            </alepo-core:tr>
        </table>
        <table  width="100%" class="taglib-search-iterator">
            <alepo-core:tr>
                <alepo-core:td  width="15%" dependson="inputData1">
                    <label for="inputData1">
                        <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_1"/>
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input name="inputData1"
									value="${inventoryRepository.inputData1!=null?inventoryRepository.inputData1:'' }"
									class=""
									 />
                </alepo-core:td>
                <alepo-core:td  width="15%" dependson="inputData2">
                    <label for="inputData2">
                        <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_2"/>
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input name="inputData2"
									value="${inventoryRepository.inputData2!=null?inventoryRepository.inputData2:'' }"
									class=""
									 />
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td  width="15%" dependson="inputData3">
                    <label for="inputData3">
                        <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_3"/>
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input name="inputData3"
									value="${inventoryRepository.inputData3!=null?inventoryRepository.inputData3:'' }"
									class=""
									 />
                </alepo-core:td>
                <alepo-core:td  width="15%" dependson="inputData4">
                    <label for="inputData4">
                        <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_4" />
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input name="inputData4"
									value="${inventoryRepository.inputData4!=null?inventoryRepository.inputData4:'' }"
									class=""
									 />
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td  width="15%" dependson="inputData5">
                    <label for="inputData5">
                        <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_5"/>
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input name="inputData5"
									value="${inventoryRepository.inputData5!=null?inventoryRepository.inputData5:'' }"
									class=""
									 />
                </alepo-core:td>
                <alepo-core:td  width="15%" dependson="inputData6">
                    <label for="inputData6">
                        <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_6" />
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input name="inputData6"
									value="${inventoryRepository.inputData6!=null?inventoryRepository.inputData6:'' }"
									class=""
									 />
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td  width="15%" dependson="inputData7">
                    <label for="inputData7">
                        <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_7"/>
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input name="inputData7"
									value="${inventoryRepository.inputData7!=null?inventoryRepository.inputData7:'' }"
									class=""
									 />
                </alepo-core:td>
                <alepo-core:td  width="15%" dependson="inputData8">
                    <label for="inputData8">
                        <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_8" />
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input name="inputData8"
									value="${inventoryRepository.inputData8!=null?inventoryRepository.inputData8:'' }"
									class=""
									 />
                </alepo-core:td>
            </alepo-core:tr>
            <alepo-core:tr>
                <alepo-core:td  width="15%" dependson="inputData9">
                    <label for="inputData9">
                        <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_9"/>
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input name="inputData9"
									value="${inventoryRepository.inputData9!=null?inventoryRepository.inputData9:'' }"
									class=""
									 />
                </alepo-core:td>
                <alepo-core:td  width="15%" dependson="inputData10">
                    <label for="inputData10">
                        <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_10" />
                    </label>
                </alepo-core:td>
                <alepo-core:td  width="35%">
                    <alepo-core:input name="inputData10"
									value="${inventoryRepository.inputData10!=null?inventoryRepository.inputData10:'' }"
									class=""
									 />
                </alepo-core:td>
            </alepo-core:tr>
        </table>
        <table width='100%'  class="taglib-search-iterator">
            <alepo-core:tr  id="moreInventory" class="header">
                <td colspan="4">
                    <a href="#" onclick="jQuery('#moreInventory').css('display', 'none');jQuery('#moreInventoryLabel').css('display', '');jQuery('.invent').show(); return false;">
                        <alepo-core:message key="SHOW_MORE_PARAMETER" />
                    </a>
                </td>
            </alepo-core:tr>
            <alepo-core:tr  id="moreInventoryLabel" style="display: none;" class="header">
                <td colspan="4">
                    <br/>
                    <hr/>
                    <a class="seperator" href="#" onclick="jQuery('#moreInventory').css('display', '');jQuery('#moreInventoryLabel').css('display', 'none');jQuery('.invent').hide();;return false;">
                        <alepo-core:message key="HIDE_MORE_PARAMETER" />
                    </a>
                </td>
            </alepo-core:tr>
        </table>
        <div class="invent">
            <table class="taglib-search-iterator" width="100%">
                <alepo-core:tr>
                    <alepo-core:td  width="15%" dependson="inputData11">
                        <label for="inputData11">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_11"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData11"
									value="${inventoryRepository.inputData11!=null?inventoryRepository.inputData11:'' }"
									class=""
									 />
                    </alepo-core:td>
                    <alepo-core:td  width="15%" dependson="inputData21">
                        <label for="inputData21">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_21"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData21"
									value="${inventoryRepository.inputData21!=null?inventoryRepository.inputData21:'' }"
									class=""
									 />
                    </alepo-core:td>
                </alepo-core:tr>
                <alepo-core:tr>
                    <alepo-core:td  width="15%" dependson="inputData12">
                        <label for="inputData12">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_12"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData12"
									value="${inventoryRepository.inputData12!=null?inventoryRepository.inputData12:'' }"
									class=""
									 />
                    </alepo-core:td>
                    <alepo-core:td  width="15%" dependson="inputData22">
                        <label for="inputData22">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_22"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData22"
									value="${inventoryRepository.inputData22!=null?inventoryRepository.inputData22:'' }"
									class=""
									 />
                    </alepo-core:td>
                </alepo-core:tr>
                <alepo-core:tr>
                    <alepo-core:td  width="15%" dependson="inputData13">
                        <label for="inputData13">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_13"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData13"
									value="${inventoryRepository.inputData13!=null?inventoryRepository.inputData13:'' }"
									class=""
									 />
                    </alepo-core:td>
                    <alepo-core:td  width="15%" dependson="inputData23">
                        <label for="inputData23">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_23"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData23"
									value="${inventoryRepository.inputData23!=null?inventoryRepository.inputData23:'' }"
									class=""
									 />
                    </alepo-core:td>
                </alepo-core:tr>
                <alepo-core:tr>
                    <alepo-core:td  width="15%" dependson="inputData14">
                        <label for="inputData14">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_14"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData14"
									value="${inventoryRepository.inputData14!=null?inventoryRepository.inputData14:'' }"
									class=""
									 />
                    </alepo-core:td>
                    <alepo-core:td  width="15%" dependson="inputData24">
                        <label for="inputData24">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_24"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData24"
									value="${inventoryRepository.inputData24!=null?inventoryRepository.inputData24:'' }"
									class=""
									 />
                    </alepo-core:td>
                </alepo-core:tr>
                <alepo-core:tr>
                    <alepo-core:td  width="15%" dependson="inputData15">
                        <label for="inputData15">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_15"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData15"
									value="${inventoryRepository.inputData15!=null?inventoryRepository.inputData15:'' }"
									class=""
									 />
                    </alepo-core:td>
                    <alepo-core:td  width="15%" dependson="inputData25">
                        <label for="inputData25">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_25"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData25"
									value="${inventoryRepository.inputData25!=null?inventoryRepository.inputData25:'' }"
									class=""
									 />
                    </alepo-core:td>
                </alepo-core:tr>
                <alepo-core:tr>
                    <alepo-core:td  width="15%" dependson="inputData16">
                        <label for="inputData16">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_16"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData16"
									value="${inventoryRepository.inputData16!=null?inventoryRepository.inputData16:'' }"
									class=""
									 />
                    </alepo-core:td>
                    <alepo-core:td  width="15%" dependson="inputData26">
                        <label for="inputData26">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_26"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData26"
									value="${inventoryRepository.inputData26!=null?inventoryRepository.inputData26:'' }"
									class=""
									 />
                    </alepo-core:td>
                </alepo-core:tr>
                <alepo-core:tr>
                    <alepo-core:td  width="15%" dependson="inputData17">
                        <label for="inputData17">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_17"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData17"
									value="${inventoryRepository.inputData17!=null?inventoryRepository.inputData17:'' }"
									class=""
									 />
                    </alepo-core:td>
                    <alepo-core:td  width="15%" dependson="inputData27">
                        <label for="inputData27">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_27"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData27"
									value="${inventoryRepository.inputData27!=null?inventoryRepository.inputData27:'' }"
									class=""
									 />
                    </alepo-core:td>
                </alepo-core:tr>
                <alepo-core:tr>
                    <alepo-core:td  width="15%" dependson="inputData18">
                        <label for="inputData18">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_18"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData18"
									value="${inventoryRepository.inputData18!=null?inventoryRepository.inputData18:'' }"
									class=""
									 />
                    </alepo-core:td>
                    <alepo-core:td  width="15%" dependson="inputData28">
                        <label for="inputData28">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_28"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData28"
									value="${inventoryRepository.inputData28!=null?inventoryRepository.inputData28:'' }"
									class=""
									 />
                    </alepo-core:td>
                </alepo-core:tr>
                <alepo-core:tr>
                    <alepo-core:td  width="15%" dependson="inputData19">
                        <label for="inputData19">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_19"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData19"
									value="${inventoryRepository.inputData19!=null?inventoryRepository.inputData19:'' }"
									class=""
									 />
                    </alepo-core:td>
                    <alepo-core:td  width="15%" dependson="inputData29">
                        <label for="inputData29">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_29"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData29"
									value="${inventoryRepository.inputData29!=null?inventoryRepository.inputData29:'' }"
									class=""
									 />
                    </alepo-core:td>
                </alepo-core:tr>
                <alepo-core:tr>
                    <alepo-core:td  width="15%" dependson="inputData20">
                        <label for="inputData20">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_20"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData20"
									value="${inventoryRepository.inputData20!=null?inventoryRepository.inputData20:'' }"
									class=""
									 />
                    </alepo-core:td>
                    <alepo-core:td  width="15%" dependson="inputData30">
                        <label for="inputData30">
                            <alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_30"/>
                        </label>
                    </alepo-core:td>
                    <alepo-core:td  width="35%">
                        <alepo-core:input name="inputData30"
									value="${inventoryRepository.inputData30!=null?inventoryRepository.inputData30:'' }"
									class=" fromDate search sqlDate"
									readonly="readonly"
									 />
                    </alepo-core:td>
                </alepo-core:tr>
            </table>
        </div>
        <hr/>
        <br/>
        <alepo-core:div class="actions">
            <c:if test="${(inventoryRepository.status !='1')}">
                <alepo-core:submit  id="update-button" languageKey="UPDATE" dependson="update"/>
            </c:if>
            <alepo-core:button  id="cancel-button"  onclick="cancelPage()" languageKey="CANCEL"/>
        </alepo-core:div>
    </fieldset>
</form>
<script type="text/javascript">
	jQuery(document).ready(function() {
		var defaultLabel= '<liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_1" />';
		var inventoryType='<%=inventoryRepository.getInventoryTypeIndex()%>';
		var url='<%=actionInvURL%>';
		onChangeInventoryType(inventoryType,defaultLabel,url,'update');
		$('#cost').val('<%=inventoryRepository.getCost()%>');
	});

</script>