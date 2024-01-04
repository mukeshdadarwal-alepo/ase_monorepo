<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.service.UserLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"/>
<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page import="java.text.DateFormat"/>
<jsp:directive.page import="java.text.SimpleDateFormat"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.DateUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.alepo.product.ase.model.InventoryRepository"/>
<jsp:directive.page import="com.alepo.product.ase.model.InventoryType"/>
<jsp:directive.page import="com.alepo.product.ase.service.InventoryTypeLocalServiceUtil"/>
<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page import= "com.alepo.product.ase.common.utils.LiferayExtensionHelper"/>

<%@include file="../init.jsp"%>
<script type="text/javascript" src="/inventory-management-5.2.3.1/html/js/inventoryrepository.js?t=<%=new Date()%>">
</script>

<%
    String mode = request.getParameter("CMD");
    Map<String, String[]> result = new HashMap<String, String[]>();
    int resultCount = 0;
	String struts_action="/ase/inventoryrepository_action";
    PortletURL renderURL2 = renderResponse.createRenderURL();
    actionURL.setParameter("struts_action", struts_action);
    actionURL.setParameter("CMD", "addInventoryItem");
    actionURL.setParameter("ENTITY", InventoryRepository.class.getName());
    
    PortletURL actionInvURL = renderResponse.createActionURL();
    actionInvURL.setParameter("CMD", "inventoryview");
    actionInvURL.setParameter("struts_action", struts_action);
    List<InventoryType> inventoryTypeList = InventoryTypeLocalServiceUtil.getInventoryTypes(0, InventoryTypeLocalServiceUtil.getInventoryTypesCount());
    request.setAttribute("inventoryTypeList",inventoryTypeList);
    request.setAttribute("states",SystemConfigurationsLocalServiceUtil.getConfiguration("admin","InventoryStatus"));
    String locationName=PropsUtil.get("ServiceProviderName");
    if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
	    Affiliates affiliate=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex());
	    locationName=affiliate.getAffiliateName();		
	}
%>


<form id="alepo-inventory-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<fieldset>
		<legend>
			<alepo-core:message key="INVENTORY_REPOSITORY_INFORMATION" />
		</legend>		
		<table class="taglib-search-iterator" width="100%">			
				<alepo-core:tr>
					<alepo-core:td  width="15%">
						<label><alepo-core:message key="INVENTORY_REPOSITORY_INVENTORY_ITEM"  dependson="inventoryItem"/></label>
					</alepo-core:td>
					<alepo-core:td  width="35%">
						<alepo-core:input name="inventoryItem" maxlength="50" class="" />
					</alepo-core:td>
					<alepo-core:td  width="15%">
						<label><alepo-core:message
							key="INVENTORY_REPOSITORY_INVENTORY_TYPE_INDEX" dependson="inventoryTypeIndex" />
							</label>
					</alepo-core:td>
					<alepo-core:td  width="35%">
						<alepo-core:select  name="inventoryTypeIndex" class="inventoryTypeIndex">
							<c:forEach items="${inventoryTypeList}" var="inventoryType">
								<option value="${inventoryType.inventoryTypeIndex}">${inventoryType.inventoryTypeName}</option>
							</c:forEach>
						</alepo-core:select>
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr dependson="status">
					<alepo-core:td  width="15%">
						<label><alepo-core:message key="INVENTORY_REPOSITORY_STATUS_TO" /></label></alepo-core:td>
					<alepo-core:td  width="35%">
						<alepo-core:select name="status" class="">
							<c:forEach items="${states}" var="statesEntry">
							<c:if test="${(statesEntry.key =='0')  || (statesEntry.key =='2') ||(statesEntry.key=='3')}">
									<option value="${statesEntry.key}">${statesEntry.value}</option>
								</c:if>	
							</c:forEach>
						</alepo-core:select>
					</alepo-core:td>
					<alepo-core:td  width="15%">
						<label><alepo-core:message
							key="INVENTORY_REPOSITORY_QUARANTINE_PERIOD_DAYS" /></label></alepo-core:td>
					<alepo-core:td  width="35%">
						<alepo-core:input  name="quarantinePeriod" maxlength="11"  min="0"  class="number"/>
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr >
					<alepo-core:td  width="15%">
						<label><alepo-core:message key="INVENTORY_REPOSITORY_USER_INDEX" /></label>
					</alepo-core:td>
					<alepo-core:td  width="35%">
						<b>None</b>
					</alepo-core:td>
					<alepo-core:td  width="15%">
						<label><alepo-core:message key="INVENTORY_REPOSITORY_LOCATION" /></label>
					</alepo-core:td>
					<alepo-core:td  width="55%">
						<alepo-core:input  readonly="readonly" name="location"  value='<%=locationName%>' />
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr >
					<alepo-core:td  width="15%" dependson="batchNumber">
						<label><alepo-core:message key="INVENTORY_REPOSITORY_BATCH_NUMBER" /></label>
					</alepo-core:td>
					<alepo-core:td  width="35%" dependson="batchNumber">
						<alepo-core:input name="batchNumber" maxlength="32" class=""/>
					</alepo-core:td>
					<alepo-core:td  width="15%" dependson="serailNumber">
						<label><alepo-core:message key="INVENTORY_REPOSITORY_SERIAL_NO" /></label>
					</alepo-core:td>
					<alepo-core:td  width="35%" dependson="serailNumber">
						<alepo-core:input name="serialNumber" maxlength="32" class=""/>
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr >
					<alepo-core:td  width="15%" dependson="cost">
						<label><alepo-core:message key="COST" /></label>
					</alepo-core:td>
					<alepo-core:td  width="35%" dependson="cost">
						<alepo-core:input name="cost" min="0" max="9999999999"  class="number" value=""/>
					</alepo-core:td>
					<alepo-core:td  width="15%">
						&nbsp;
					</alepo-core:td>
					<alepo-core:td  width="35%">
						&nbsp;
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr >
					<alepo-core:td  width="15%" dependson="totalCapacity">
						<label><alepo-core:message key="INVENTORY_REPOSITORY_TOTALCAPACITY" /></label>
					</alepo-core:td>
					<alepo-core:td  width="35%" dependson="totalCapacity">
						<input type="hidden" name="totalCapacity" id="totalCapacity"/>
						<span class="totalCapacity"></span>
					</alepo-core:td>
					<alepo-core:td  width="15%" dependson="availableCapacity">
						<label><alepo-core:message key="INVENTORY_REPOSITORY_AVAILABLECAPACITY" /></label>
					</alepo-core:td>
					<alepo-core:td  width="35%" dependson="availableCapacity">
						<input type="hidden" name="availableCapacity" id="availableCapacity"/>
						<span class="availableCapacity"></span>
					</alepo-core:td>
				</alepo-core:tr>
			</table>
			<table  width="100%" class="taglib-search-iterator">
				<alepo-core:tr> <alepo-core:td colspan="4"> <hr/> </alepo-core:td></alepo-core:tr>
				<alepo-core:tr> <alepo-core:td colspan="4"> <legend ><alepo-core:message key="PARAMETER_INFORMATION" /></legend></alepo-core:td></alepo-core:tr>
			</table>
			<table width="100%" class="taglib-search-iterator" >
				<alepo-core:tr dependson="inputData1">
					<alepo-core:td  width="15%">
						<label for="inputData1"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_1" /></label></alepo-core:td>
					<alepo-core:td  width="35%">
						<alepo-core:input  name="inputData1" maxlength="50" maxchars="50" class="" />
					</alepo-core:td>
					<alepo-core:td  width="15%">
						<label for="inputData2"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_2" /></label></alepo-core:td>
					<alepo-core:td  width="35%">
						<alepo-core:input  name="inputData2" maxlength="50" class="" />
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr dependson="inputData3">
					<alepo-core:td  width="15%">
						<label for="inputData3"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_3" /></label></alepo-core:td>
					<alepo-core:td  width="35%">
						<alepo-core:input  name="inputData3" maxlength="50" maxchars="50" class=" "/>
					</alepo-core:td>
					<alepo-core:td  width="15%">
						<label for="inputData4"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_4" /></label></alepo-core:td>
					<alepo-core:td  width="35%">
						<alepo-core:input  name="inputData4" maxlength="50" />
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr dependson="inputData5">
					<alepo-core:td  width="15%">
						<label for="inputData5"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_5" /></label></alepo-core:td>
					<alepo-core:td  width="35%">
						<alepo-core:input  name="inputData5" maxlength="50" maxchars="50" class="" />
					</alepo-core:td>
					<alepo-core:td  width="15%">
						<label for="inputData6"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_6" /></label></alepo-core:td>
					<alepo-core:td  width="35%">
						<alepo-core:input  name="inputData6" maxlength="50"  />
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr dependson="inputData7">
					<alepo-core:td  width="15%">
						<label for="inputData7"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_7" /></label></alepo-core:td>
					<alepo-core:td  width="35%">
						<alepo-core:input  name="inputData7" maxlength="50" maxchars="50" class=""/>
					</alepo-core:td>
					<alepo-core:td  width="15%">
						<label for="inputData8"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_8" /></label></alepo-core:td>
					<alepo-core:td  width="35%">
						<alepo-core:input  name="inputData8" maxlength="50" />
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr dependson="inputData9">
					<alepo-core:td  width="15%">
						<label for="inputData9"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_9" /></label></alepo-core:td>
					<alepo-core:td  width="35%">
						<alepo-core:input  name="inputData9" maxlength="50" maxchars="50" class="" />
					</alepo-core:td>
					<alepo-core:td  width="15%">
						<label for="inputData10"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_10" /></label></alepo-core:td>
					<alepo-core:td  width="35%">
						<alepo-core:input  name="inputData10" maxlength="50" />
					</alepo-core:td>
				</alepo-core:tr>
			</table>
			<table width="100%"  class="taglib-search-iterator">
					<alepo-core:tr id="moreInventory" class="header">
					<alepo-core:td colspan="4">
						<a href="#" onclick="jQuery('#moreInventory').css('display', 'none');jQuery('#moreInventoryLabel').css('display', '');jQuery('.invent').show(); return false;"><alepo-core:message key="SHOW_MORE_PARAMETER" /></a>
					</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr id="moreInventoryLabel" style="display: none;" class="header">
					<alepo-core:td colspan="4">
						<br/>
						<hr/><a class="seperator" href="#" onclick="jQuery('#moreInventory').css('display', '');jQuery('#moreInventoryLabel').css('display', 'none');jQuery('.invent').hide();;return false;"><alepo-core:message key="HIDE_MORE_PARAMETER" /></a>				
					</alepo-core:td>
					</alepo-core:tr>
			</table>
				<div class="invent">
					<table class="taglib-search-iterator" width="100%">
					<alepo-core:tr dependson="inputData11">	
						<alepo-core:td  width="15%">
							<label for="inputData11"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_11"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData11" maxlength="50"  value=""/>
						</alepo-core:td>
						<alepo-core:td  width="15%">
							<label for="inputData21"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_21"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData21" maxlength="50"  value=""/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="inputData12">	
						<alepo-core:td  width="15%">
							<label for="inputData12"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_12"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData12" maxlength="50"  value=""/>
						</alepo-core:td>
						<alepo-core:td  width="15%">
							<label for="inputData22"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_22"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData22" maxlength="50"  value=""/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="inputData13">	
						<alepo-core:td  width="15%">
							<label for="inputData13"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_13"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData13" maxlength="50"  value=""/>
						</alepo-core:td>
						<alepo-core:td  width="15%">
							<label for="inputData23"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_23"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData23" maxlength="50"  value=""/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="inputData14">	
						<alepo-core:td  width="15%">
							<label for="inputData14" ><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_14"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData14" maxlength="50"  value=""/>
						</alepo-core:td>
						<alepo-core:td  width="15%">
							<label for="inputData24"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_24"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData24" maxlength="50"  value=""/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="inputData15">	
						<alepo-core:td  width="15%">
							<label for="inputData15"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_15"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData15" maxlength="50"  value=""/>
						</alepo-core:td>
						<alepo-core:td  width="15%">
							<label for="inputData25"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_25"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData25" maxlength="50"  value=""/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="inputData16">	
						<alepo-core:td  width="15%">
							<label for="inputData16"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_16"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData16" maxlength="50"  value=""/>
						</alepo-core:td>
						<alepo-core:td  width="15%">
							<label for="inputData26"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_26"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData26" maxlength="50"  value=""/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="inputData17">	
						<alepo-core:td  width="15%">
							<label for="inputData17"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_17"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData17" maxlength="50"  value=""/>
						</alepo-core:td>
						<alepo-core:td  width="15%">
							<label for="inputData27"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_27"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData27" maxlength="50"  value=""/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="inputData18">	
						<alepo-core:td  width="15%">
							<label for="inputData18"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_18"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData18" maxlength="50"  value=""/>
						</alepo-core:td>
						<alepo-core:td  width="15%">
							<label for="inputData28"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_28"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData28" maxlength="50"  value=""/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="inputData19">	
						<alepo-core:td  width="15%">
							<label for="inputData19"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_19"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData19" maxlength="50"  value=""/>
						</alepo-core:td>
						<alepo-core:td  width="15%">
							<label for="inputData29"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_29"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData29" maxlength="50"  value=""/>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr dependson="inputData20">	
						<alepo-core:td  width="15%">
							<label for="inputData20"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_20"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData20" maxlength="50"  value=""/>
						</alepo-core:td>
						<alepo-core:td  width="15%">
							<label for="inputData30"><alepo-core:message key="INVENTORY_REPOSITORY_INPUT_DATA_30"/></label>
						</alepo-core:td>
						<alepo-core:td  width="35%">
							<alepo-core:input  name="inputData30" maxlength="50" maxchars="50" class="fromDate search sqlDate notPastDate" readonly="readonly" value=""/>
						</alepo-core:td>
					</alepo-core:tr>
				</table>
				</div>
			<hr/>
			<br/>
		
	<alepo-core:div class="actions"> 
			<alepo-core:submit  id="save-button" languageKey="SAVE" dependson="save"/>
			<alepo-core:button id="reset-button"  languageKey="RESET"/>
			<alepo-core:button id="cancel-button"  onclick="cancelPage()" languageKey="CANCEL"/>
	</alepo-core:div>
	</fieldset>
</form>


<script type="text/javascript">

jQuery(document).ready(function() {
		$(".invent").hide();
		makeAjaxSubmit("alepo-inventory-fm",false,true);
		
		var inventoryType=$(".inventoryTypeIndex").val();
		var defaultLabel='<liferay-ui:message key="INVENTORY_REPOSITORY_INPUT_DATA_1" />';
		var url='<%=actionInvURL%>';
		onChangeInventoryType(inventoryType,defaultLabel,url,'add');
		$('#inventoryTypeIndex').change(function(){
				onChangeInventoryType($(this).val(),defaultLabel,url,'add');			
		});
	});
	$("#reset-button").click(function(){
		resetInventoryForm();
	});

	function cancelPage(){
		$("#search-list-panel").show();
		$("#content-panel").html("");
		$("#content-panel").hide();
		oTable.fnDraw(false);
	}
	function onSuccessExecute(){
		resetInventoryForm();
	}
	function resetInventoryForm(){
		 resetForm('alepo-inventory-fm');
		$("[name=_inventoryrepository_WAR_inventorymanagement5231_location]").val('<%=locationName%>');
	}
	
</script>