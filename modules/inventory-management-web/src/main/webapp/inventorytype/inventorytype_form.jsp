<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import= "com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import= "com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="org.apache.axis.utils.StringUtils"/>
<jsp:directive.page import= "com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import= "com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "com.alepo.product.ase.service.InventoryTypeLocalServiceUtil"/>
<jsp:directive.page import= "com.alepo.product.ase.model.impl.InventoryTypeImpl"/>
<jsp:directive.page import= "com.alepo.product.ase.model.InventoryType"/>

<%
    Map<String, String> categories = ConfUtil.getConfiguration("admin", "", "InventoryCategories");
    Map<String, String> subcategories = ConfUtil.getConfiguration("admin", "", "InventorySubCategories");
	String isAutoAccept = ConfUtil.get("IsInventoryTypeAutoAccept");
    String recId = (String) request.getParameter("recId");
    InventoryType inventoryType = new InventoryTypeImpl();
    inventoryType.setTotalCapacity(1);
    inventoryType.setInventoryTypeIndex(0L);
	inventoryType.setIsAutoAccept(isAutoAccept.equals("1")?true:false);
    if (!StringUtils.isEmpty(recId))
    {
        try
        {
            inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(Long.parseLong(recId));
        }
        catch (Exception e)
        {
            recId = "";
        }
    }
    request.setAttribute("inventoryType", inventoryType);
    long recordId = GetterUtil.getLong(request.getParameter("recId"));
    String showSaleableTag=inventoryType.getIsSaleable()?"":"none";
    request.setAttribute("showSaleableTag", showSaleableTag);
%>
<portlet:actionURL var="updateURL">
    <portlet:param name="struts_action" value="/ase/inventorytype_action" />
    <portlet:param name="CMD" value="updateInventoryTypes" />
    <portlet:param name="ENTITY" value="com.alepo.product.ase.model.InventoryType" />
</portlet:actionURL>


<portlet:actionURL var="createURL">
    <portlet:param name="struts_action" value="/ase/inventorytype_action" />
    <portlet:param name="CMD" value="addInventoryTypes" />
    <portlet:param name="ENTITY" value="com.alepo.product.ase.model.InventoryType" />
    <portlet:param name="generatePrimaryKey" value="true" />
</portlet:actionURL>


<script type="text/javascript">
	var optionMap = new Array();	
	<%if (categories != null && subcategories != null)
            {
                Iterator<String> iter = categories.keySet().iterator();
                while (iter.hasNext())
                {
                    String key = iter.next();
                    String categoryName = categories.get(key).split(":")[0];
                    String subcategoriesNames = categories.get(key).split(":")[1];
                    String subcategoriesNamesArray[] = new String[0];
                    if (subcategoriesNames != null)
                    {
                        subcategoriesNamesArray = subcategoriesNames.split(",");
                    }%>
		    var optionArray = new Array();
		<%for (String subcatArray : subcategoriesNamesArray)
                    {
                        if (subcategories.containsKey(subcatArray))
                        {%>
					optionArray['<%=subcatArray%>'] = "<option value='<%=subcatArray%>'><%=subcategories.get(subcatArray)%></option>";//new Option('<%=subcategories.get(subcatArray)%>','<%=subcatArray%>');	
		<%}
                    }%>
			optionMap['<%=key%>'] = optionArray;
	<%}
            }%>
	jQuery(document).ready(function(){
		makeAjaxSubmit('alepo-inventoryType-fm', true, true);
		$(".inventoryMeta").hide();
		populateSubCategory($("#alepo-inventoryType-fm [name=<portlet:namespace/>category]").val());
		$("#alepo-inventoryType-fm [name=<portlet:namespace/>category]").change(function(){
			populateSubCategory($(this).val());
		});	
		$("#alepo-inventoryType-fm [name=<portlet:namespace/>subcategory]").val('<%=inventoryType.getSubcategory()%>');
		//
		$('#isSaleable').change(function(){
			if($(this).is(':checked')){
				$('.saleableTag').css('display','');
			}else{
				$('.saleableTag').css('display','none');
				$('#saleableTag').val('');
			}
		})
	});

	
	function populateSubCategory(value){
		$("#alepo-inventoryType-fm [name=<portlet:namespace/>subcategory] option").each(function() {
		    $(this).remove();
		});
		
		if(value!=""){
		
		var types = optionMap[""+value];				
			for (var i = 0; i < types.length; i++) {				
				$("#alepo-inventoryType-fm [name=<portlet:namespace/>subcategory]").append(types[i]);
			}			
		}
	}
</script>


<form id="alepo-inventoryType-fm" name="fm" action="${param.CMD == 'form' ? createURL : updateURL }" method="POST">
    <fieldset>
        <legend>
            <alepo-core:message key="INVENTORY_TYPE_INFORMATION" />
        </legend>
        <table  width="100%" class="taglib-search-iterator">
            <alepo-core:tr valign="top">
                <alepo-core:td width="40%">
                    <table class="taglib-search-iterator">
                        <alepo-core:tr dependson="inventoryTypeName">
                            <alepo-core:td width="50%">
                                <label>
                                    <alepo-core:message key="INVENTORYTYPE_INVENTORY_TYPE_NAME" dependson="inventoryTypeName" />
                                </label>
                            </alepo-core:td>
                            <alepo-core:td width="50%">
                                <alepo-core:input type="text"  name="inventoryTypeName" value="${inventoryType.inventoryTypeName}" maxlength="32" />
                                <alepo-core:div id="inventoryTypeName"></alepo-core:div>
                            </alepo-core:td>
                        </alepo-core:tr>
                        
                        <alepo-core:div dependson="salesReport">
                        
                        </alepo-core:div>
                        
                        <alepo-core:tr dependson="description">
                            <alepo-core:td>
                                <label>
                                    <alepo-core:message key="INVENTORYTYPE_DESCRIPTION" />
                                </label>
                            </alepo-core:td>
                            <alepo-core:td>
                                <alepo-core:textarea name="description"  maxlength="50" value="${inventoryType.description}">${inventoryType.description}</alepo-core:textarea>
                            </alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr dependson="Period">
                            <alepo-core:td>
                                <label>
                                    <alepo-core:message key="INVENTORYTYPE_QUARANTIME_PERIOD_DAYS" />
                                </label>
                            </alepo-core:td>
                            <alepo-core:td>
                                <alepo-core:input type="text" id="Period" name="quarantinePeriod" min="0" maxlength="11" value="${inventoryType.quarantinePeriod}" class="number" />
                            </alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr dependson="isSaleable" >
							<alepo-core:td>
								<alepo-core:span class="isSaleable">
									<label><alepo-core:message key="isSaleable" dependson="isSaleable"/></label>&nbsp;&nbsp;
								</alepo-core:span>
							</alepo-core:td>
							<alepo-core:td style="display: inline-block; margin-right: 4em;">
								<alepo-core:check  id="isSaleable" dependson="isSaleable"  checked="${inventoryType.isSaleable eq true}" name="isSaleable" />
						  </alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="totalCapacity" >
							<alepo-core:td>
								<alepo-core:span class="totalCapacity">
									<label><alepo-core:message key="inventorytype_totalCapacity" dependson="INVENTORY_REPOSITORY_TOTALCAPACITY"/></label>&nbsp;&nbsp;
								</alepo-core:span>
							</alepo-core:td>
							<alepo-core:td style="display: inline-block; margin-right: 4em;">
								<alepo-core:input  id="totalCapacity" dependson="totalCapacity"  value="${inventoryType.totalCapacity}" name="totalCapacity" maxlength="2" max="10" min="1"/>
						  </alepo-core:td>
						</alepo-core:tr>
                    </table>
                </alepo-core:td>
                <alepo-core:td width="40%">
                    <table class="taglib-search-iterator">
                        <alepo-core:tr dependson="category">
                            <alepo-core:td width="40%">
                                <label>
                                    <alepo-core:message key="INVENTORYTYPE_CATEGORY" dependson="category" />
                                </label>
                            </alepo-core:td>
                            <alepo-core:td width="40%">
                                <alepo-core:select name="category" id="category" >
                                    <option value="">
                                        <alepo-core:message key="SELECT" />
                                    </option><% if (categories !=null) { String category_selected=inventoryType.getCategory() + ""; Iterator
                                    <String> iter = categories.keySet().iterator(); while (iter.hasNext()) { String key = iter.next(); String categoryName = categories.get(key).split(":")[0]; %>
                                        <option value="<%=key%>" <%=category_selected.equals(key) ? "selected=selected" : ""%>><%=categoryName%>
                                        </option><% } } %>
                                    </alepo-core:select>
                                </alepo-core:td>
                            </alepo-core:tr>
                            <alepo-core:tr dependson="subcategory">
                                <alepo-core:td>
                                    <label>
                                        <alepo-core:message key="INVENTORYTYPE_SUBCATEGORY" />
                                    </label>
                                </alepo-core:td>
                                <alepo-core:td>
                                    <alepo-core:select name="subcategory" />
                                </alepo-core:td>
                            </alepo-core:tr>
                            <alepo-core:tr dependson="threshold">
                                <alepo-core:td>
                                    <label>
                                        <alepo-core:message key="THRESHOLD" />
                                    </label>
                                </alepo-core:td>
                                <alepo-core:td>
                                    <alepo-core:input type="text" name="threshold" min="0" maxlength="11" value="${inventoryType.threshold}" class="number" />
                                </alepo-core:td>
                            </alepo-core:tr>
                            <alepo-core:tr dependson="cost">
                                <alepo-core:td>
                                    <label>
                                        <alepo-core:message key="INVENTORY_COST" />
                                    </label>
                                </alepo-core:td>
                                <alepo-core:td>
                                    <alepo-core:input type="text" name="cost" min="0" max="9999999999" value="${inventoryType.cost}" class="number" />
                                </alepo-core:td>
                            </alepo-core:tr>
                            <alepo-core:tr dependson="saleableTag" style="display:${showSaleableTag}" class="saleableTag">
                                <alepo-core:td>
                                    <label>
                                        <alepo-core:message key="SaleableTag" />
                                    </label>
                                </alepo-core:td>
                                <alepo-core:td>
                                    <alepo-core:input type="text" name="saleableTag" value="${inventoryType.saleableTag}" maxlength="50"/>
                                </alepo-core:td>
                            </alepo-core:tr>
							<%if(isShowable("isAutoAccept")){%>
							<alepo-core:tr >
                                <alepo-core:td>
                                    <label>
                                        <alepo-core:message key="inventorytype_isAutoAccept" />
                                    </label>
                                </alepo-core:td>
                                <alepo-core:td>                                    
										<alepo-core:check  id="isAutoAccept" dependson="isAutoAccept"  checked="${inventoryType.isAutoAccept eq true}" name="isAutoAccept" />										
                                </alepo-core:td>
                            </alepo-core:tr>
							<%}else{%>							  
							    <input type="hidden" name="isAutoAccept" value="<%=isAutoAccept%>" />
							<%}%>
                        </table>
                    </alepo-core:td>
                    <alepo-core:td width="20%"></alepo-core:td>
                </alepo-core:tr>
                <alepo-core:tr>
                    <alepo-core:td colspan="4">
                            <hr>
                                <b>
                                    <alepo-core:message key="INVENTORY_META_DATA_LABELS" />
                                </b>
                                 <br>
                            </alepo-core:td>
                        </alepo-core:tr>
                        <alepo-core:tr valign="top">
                            <alepo-core:td width="40%">
                                <table width="100%" class="taglib-search-iterator">
                                    <alepo-core:tr dependson="inputDataLabel1">
                                        <alepo-core:td width="50%">
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL1" />
                                            </label>
                                        </alepo-core:td>
                                        <alepo-core:td width="50%">
                                            <alepo-core:input type="text" name="inputDataLabel1" maxlength="50" value="${inventoryType.inputDataLabel1}" />
                                        </alepo-core:td>
                                    </alepo-core:tr>
                                    <alepo-core:tr dependson="inputDataLabel2">
                                        <alepo-core:td>
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL2" />
                                            </label>
                                        </alepo-core:td>
                                        <alepo-core:td>
                                            <alepo-core:input type="text" name="inputDataLabel2" maxlength="50" value="${inventoryType.inputDataLabel2}" />
                                        </alepo-core:td>
                                    </alepo-core:tr>
                                    <alepo-core:tr dependson="inputDataLabel3">
                                        <alepo-core:td>
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL3" />
                                            </label>
                                        </alepo-core:td>
                                        <alepo-core:td>
                                            <alepo-core:input type="text" name="inputDataLabel3" maxlength="50" value="${inventoryType.inputDataLabel3}" />
                                        </alepo-core:td>
                                    </alepo-core:tr>
                                    <alepo-core:tr dependson="inputDataLabel4">
                                        <alepo-core:td>
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL4" />
                                            </label>
                                        </alepo-core:td>
                                        <alepo-core:td>
                                            <alepo-core:input type="text" name="inputDataLabel4" maxlength="50" value="${inventoryType.inputDataLabel4}" />
                                        </alepo-core:td>
                                    </alepo-core:tr>
                                    <alepo-core:tr dependson="inputDataLabel5">
                                        <alepo-core:td>
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL5" />
                                            </label>
                                        </alepo-core:td>
                                        <alepo-core:td>
                                            <alepo-core:input type="text" name="inputDataLabel5" maxlength="50" value="${inventoryType.inputDataLabel5}" />
                                        </alepo-core:td>
                                    </alepo-core:tr>
                                </table>
                            </alepo-core:td>
                            <alepo-core:td width="40%">
                                <table width="100%" class="taglib-search-iterator">
                                    <alepo-core:tr dependson="inputDataLabel6">
                                        <alepo-core:td width="50%">
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL6" />
                                            </label>
                                        </alepo-core:td>
                                        <alepo-core:td width="50%">
                                            <alepo-core:input type="text" name="inputDataLabel6" maxlength="50" value="${inventoryType.inputDataLabel6}" />
                                        </alepo-core:td>
                                    </alepo-core:tr>
                                    <alepo-core:tr dependson="inputDataLabel7">
                                        <alepo-core:td>
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL7" />
                                            </label>
                                        </alepo-core:td>
                                        <alepo-core:td>
                                            <alepo-core:input type="text" name="inputDataLabel7" maxlength="50" value="${inventoryType.inputDataLabel7}" />
                                        </alepo-core:td>
                                    </alepo-core:tr>
                                    <alepo-core:tr dependson="inputDataLabel8">
                                        <alepo-core:td>
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL8" />
                                            </label>
                                        </alepo-core:td>
                                        <alepo-core:td>
                                            <alepo-core:input type="text" name="inputDataLabel8" maxlength="50" value="${inventoryType.inputDataLabel8}" />
                                        </alepo-core:td>
                                    </alepo-core:tr>
                                    <alepo-core:tr dependson="inputDataLabel9">
                                        <alepo-core:td>
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL9" />
                                            </label>
                                        </alepo-core:td>
                                        <alepo-core:td>
                                            <alepo-core:input type="text" name="inputDataLabel9" maxlength="50" value="${inventoryType.inputDataLabel9}" />
                                        </alepo-core:td>
                                    </alepo-core:tr>
                                    <alepo-core:tr dependson="inputDataLabel10">
                                        <alepo-core:td>
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL10" />
                                            </label>
                                        </alepo-core:td>
                                        <alepo-core:td>
                                            <alepo-core:input type="text" name="inputDataLabel10" maxlength="50" value="${inventoryType.inputDataLabel10}" />
                                        </alepo-core:td>
                                    </alepo-core:tr>
                                </table>
                            </alepo-core:td>
                            <alepo-core:td width="20%"></alepo-core:td>
                        </alepo-core:tr>
                        <table width='100%' class='taglib-search-iterator'>
                            <alepo-core:tr id="moreInventory" class="header">
                                <alepo-core:td colspan="4">
                                    <a href="#" onclick="jQuery('#moreInventory').css('display', 'none');jQuery('#moreInventoryLabel').css('display', '');jQuery('.inventoryMeta').show(); return false;">
                                        <alepo-core:message key="MORE_INVENTORY_META_DATA_LABELS" />
                                    </a>
                                </alepo-core:td>
                            </alepo-core:tr>
                            <alepo-core:tr id="moreInventoryLabel" style="display: none;" class="header">
                                <alepo-core:td colspan="4">
                                    <br/>
                                    <hr/>
                                    <a class="seperator" href="#" onclick="jQuery('#moreInventory').css('display', '');jQuery('#moreInventoryLabel').css('display', 'none');jQuery('.inventoryMeta').hide();;return false;">
                                        <alepo-core:message key="HIDE_INVENTORY_META_DATA_LABELS" />
                                    </a>
                                </alepo-core:td>
                            </alepo-core:tr>
                        </table>
                        <alepo-core:div class="inventoryMeta">
                            <table width="100%" class="taglib-search-iterator">
                                <alepo-core:tr valign="top">
                                    <alepo-core:td width="40%">
                                        <table width="100%" class="taglib-search-iterator">
                                            <alepo-core:tr dependson="inputDataLabel11">
                                                <alepo-core:td width="50%">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL11" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td width="50%">
                                                    <alepo-core:input type="text" name="inputDataLabel11" maxlength="50" value="${inventoryType.inputDataLabel11}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel12">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL12" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel12" maxlength="50" value="${inventoryType.inputDataLabel12}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel13">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL13" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel13" maxlength="50" value="${inventoryType.inputDataLabel13}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel14">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL14" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel14" maxlength="50" value="${inventoryType.inputDataLabel14}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel15">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL15" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel15" maxlength="50" value="${inventoryType.inputDataLabel15}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel16">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL16" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel16" maxlength="50" value="${inventoryType.inputDataLabel16}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel17">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL17" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel17" maxlength="50" value="${inventoryType.inputDataLabel17}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel18">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL18" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel18" maxlength="50" value="${inventoryType.inputDataLabel18}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel19">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL19" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel19" maxlength="50" value="${inventoryType.inputDataLabel19}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel20">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL20" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel20" maxlength="50" value="${inventoryType.inputDataLabel20}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                        </table>
                                    </alepo-core:td>
                                    <alepo-core:td width="40%">
                                        <table width="100%" class="taglib-search-iterator">
                                            <alepo-core:tr dependson="inputDataLabel21">
                                                <alepo-core:td width="50%">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL21" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td width="50%">
                                                    <alepo-core:input type="text" name="inputDataLabel21" maxlength="50" value="${inventoryType.inputDataLabel21}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel22">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL22" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel22" maxlength="50" value="${inventoryType.inputDataLabel22}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel23">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL23" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel23" maxlength="50" value="${inventoryType.inputDataLabel23}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel24">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL24" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel24" maxlength="50" value="${inventoryType.inputDataLabel24}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel25">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL25" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel25" maxlength="50" value="${inventoryType.inputDataLabel25}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel26">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL26" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel26" maxlength="50" value="${inventoryType.inputDataLabel26}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel27">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL27" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel27" maxlength="50" value="${inventoryType.inputDataLabel27}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel28">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL28" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel28" maxlength="50" value="${inventoryType.inputDataLabel28}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel29">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL29" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel29" maxlength="50" value="${inventoryType.inputDataLabel29}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                            <alepo-core:tr dependson="inputDataLabel30">
                                                <alepo-core:td>
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL30" />
                                                    </label>
                                                </alepo-core:td>
                                                <alepo-core:td>
                                                    <alepo-core:input type="text" name="inputDataLabel30" value="${inventoryType.inputDataLabel30}" />
                                                </alepo-core:td>
                                            </alepo-core:tr>
                                        </table>
                                    </alepo-core:td>
                                    <alepo-core:td width="20%"></alepo-core:td>
                                </alepo-core:tr>
                            </table>
                        </alepo-core:div>
                        <br/>
                        <hr/>
                    </table>
                    <alepo-core:div class="actions"><%if(recordId == 0L){ %>
                        <alepo-core:submit id="save-button" languageKey="Save" dependson="save"/>
                        <input name="reset-button" id="reset-button" type="reset" /><%}else{ %>
                        <alepo-core:submit id="save-button" languageKey="UPDATE" dependson="update"/><%} %>
                        <alepo-core:button id="cancel-button" languageKey="CANCEL" dependson="cancel" onclick="oTableInventoryType_cancelPage()" />
                    </alepo-core:div>
                </fieldset>
                <input type="hidden" name="inventoryTypeIndex" value="${inventoryType.inventoryTypeIndex}" />
            </form>