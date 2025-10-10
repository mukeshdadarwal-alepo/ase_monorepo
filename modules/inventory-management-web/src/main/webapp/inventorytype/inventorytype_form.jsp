





<%@ include file="../init.jsp"%>




<%
    Map<String, String> categories = ConfUtil.getConfiguration("admin", "", "InventoryCategories");
    Map<String, String> subcategories = ConfUtil.getConfiguration("admin", "", "InventorySubCategories");
	String isAutoAccept = ConfUtil.get("IsInventoryTypeAutoAccept");
    String recId = (String) request.getParameter("recId");
    InventoryType inventoryType = InventoryTypeLocalServiceUtil.createInventoryType(0L);
    inventoryType.setTotalCapacity(1);
    inventoryType.setInventoryTypeIndex(0L);
	inventoryType.setIsAutoAccept(isAutoAccept.equals("1")?true:false);
    if (!StringUtils.isEmpty(recId))
    {
        try
        {
            inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(Long.parseLong(recId));
            request.setAttribute("inventoryType", inventoryType);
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
    actionURL.setParameter("ENTITY", InventoryType.class.getName());
    if(recordId == 0L)
    {
		actionURL.setParameter("CMD", "addInventoryTypes");
		actionURL.setParameter("generatePrimaryKey", "true");
	}
	else
	{
	    actionURL.setParameter("CMD", "updateInventoryTypes");
	}
%>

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
		let recordId = '<%=recordId%>';
		if (recordId != 0) {
			makeAjaxSubmit('alepo-inventoryType-fm', false, true);
		} else {
			makeAjaxSubmit('alepo-inventoryType-fm', true, true);
		}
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
	
	function navigateToListPage()
	{
		location.href='<%=renderURL.toString()%>'
	}
	
	function onSuccessExecute(data){
		oTableInventoryType.draw(true);
	}
</script>

<alepo-core:div class="card">
<form id="alepo-inventoryType-fm" name="fm" action="<%=actionURL%>" method="POST">
<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="INVENTORY_TYPE_INFORMATION"/></h4>
	<alepo-core:div class="alepo-card-body border-bottom card-border-color">
                    <alepo-core:div class="row px-4 taglib-search-iterator">
                        <alepo-core:div class="col-md-6 pb-2" dependson="inventoryTypeName">
                            <alepo-core:div class="row">
                                <label>
                                    <alepo-core:message key="INVENTORYTYPE_INVENTORY_TYPE_NAME" dependson="inventoryTypeName" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input type="text"  name="inventoryTypeName" value="${inventoryType.inventoryTypeName}" maxlength="32" />
                                <alepo-core:div id="inventoryTypeName"></alepo-core:div>
                            </alepo-core:div>
                        </alepo-core:div>
                        <alepo-core:div dependson="salesReport">
                        
                        </alepo-core:div>
                        
                        <alepo-core:div class="col-md-6 pb-2"  dependson="category">
                            <alepo-core:div class="row">
                                <label>
                                    <alepo-core:message key="INVENTORYTYPE_CATEGORY" dependson="category" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:select name="category" id="category" >
                                    <option value="">
                                        <alepo-core:message key="SELECT" />
                                    </option><% if (categories !=null) { String category_selected=inventoryType.getCategory() + ""; Iterator
                                    <String> iter = categories.keySet().iterator(); while (iter.hasNext()) { String key = iter.next(); String categoryName = categories.get(key).split(":")[0]; %>
                                        <option value="<%=key%>" <%=category_selected.equals(key) ? "selected=selected" : ""%>><%=categoryName%>
                                        </option><% } } %>
                                    </alepo-core:select>
                             </alepo-core:div>
                         </alepo-core:div>
                        
                        <alepo-core:div class="col-md-6 pb-2" dependson="description">
                           <alepo-core:div class="row">
                                <label>
                                    <alepo-core:message key="INVENTORYTYPE_DESCRIPTION" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:textarea name="description"  maxlength="50" value="${inventoryType.description}">${inventoryType.description}</alepo-core:textarea>
                            </alepo-core:div>
                      </alepo-core:div>
                      
                       <alepo-core:div class="col-md-6 pb-2" dependson="subcategory">
                                <alepo-core:div class="row">
                                    <label>
                                        <alepo-core:message key="INVENTORYTYPE_SUBCATEGORY" />
                                    </label>
                                </alepo-core:div>
                                <alepo-core:div class="row">
                                    <alepo-core:select name="subcategory" />
                                </alepo-core:div>
                       </alepo-core:div>
                      
                        <alepo-core:div class="col-md-6 pb-2" dependson="Period">
                            <alepo-core:div class="row">
                                <label>
                                    <alepo-core:message key="INVENTORYTYPE_QUARANTIME_PERIOD_DAYS" />
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input type="text" id="Period" name="quarantinePeriod" min="0" maxlength="11" value="${inventoryType.quarantinePeriod}" class="number" />
                            </alepo-core:div>
                        </alepo-core:div>
                        
                        <alepo-core:div class="col-md-6 pb-2" dependson="threshold">
                                <alepo-core:div class="row">
                                    <label>
                                        <alepo-core:message key="THRESHOLD" />
                                    </label>
                                </alepo-core:div>
                                <alepo-core:div class="row">
                                    <alepo-core:input type="text" name="threshold" min="0" maxlength="11" value="${inventoryType.threshold}" class="number" />
                                </alepo-core:div>
                        </alepo-core:div>
                        
                        
                        <alepo-core:div class="col-md-6 pb-2" dependson="totalCapacity" >
							<alepo-core:div class="row">
								<alepo-core:span class="totalCapacity">
									<label><alepo-core:message key="inventorytype_totalCapacity" dependson="INVENTORY_REPOSITORY_TOTALCAPACITY"/></label>
								</alepo-core:span>
							</alepo-core:div>
							<alepo-core:div class="row ">
								<alepo-core:input  id="totalCapacity" dependson="totalCapacity"  value="${inventoryType.totalCapacity}" name="totalCapacity" maxlength="2" max="10" min="1"/>
						  </alepo-core:div>
						</alepo-core:div>

                        <alepo-core:div class="col-md-6 pb-4 pt-4 mt-1" dependson="isSaleable" >
							<alepo-core:div class="row px-1">
							<alepo-core:check  id="isSaleable" dependson="isSaleable"  checked="${inventoryType.isSaleable eq true}" name="isSaleable" />
								<alepo-core:span class="isSaleable ml-2">
									<label><alepo-core:message key="isSaleable" dependson="isSaleable"/></label>
								</alepo-core:span>
								
							</alepo-core:div>
						</alepo-core:div>

                        <alepo-core:div class="col-md-6 pb-2"  dependson="cost">
                                <alepo-core:div class="row">
                                    <label>
                                        <alepo-core:message key="INVENTORY_COST" />
                                    </label>
                                </alepo-core:div>
                                <alepo-core:div class="row">
                                    <alepo-core:input type="text" name="cost" min="0" max="9999999999" value="${inventoryType.cost}" class="number" />
                                </alepo-core:div>
                            </alepo-core:div>
                            <alepo-core:div class="col-md-6 pb-2 saleableTag"  dependson="saleableTag" style="display:${showSaleableTag}" >
                                <alepo-core:div class="row">
                                    <label>
                                        <alepo-core:message key="SaleableTag" />
                                    </label>
                                </alepo-core:div>
                                <alepo-core:div class="row">
                                    <alepo-core:input type="text" id="saleableTag" name="saleableTag" value="${inventoryType.saleableTag}" maxlength="50"/>
                                </alepo-core:div>
                            </alepo-core:div>
							<%if(isShowable("isAutoAccept")){%>
							<alepo-core:div class="col-md-6 pb-4 pt-4 mt-1"  >
                                <alepo-core:div class="row px-1">
                                <alepo-core:check  id="isAutoAccept" dependson="isAutoAccept"  checked="${inventoryType.isAutoAccept eq true}" name="isAutoAccept" />
                                    <label class="ml-2">
                                        <alepo-core:message key="inventorytype_isAutoAccept" />
                                    </label>
                                    
                                </alepo-core:div>
                            </alepo-core:div>
							<%}else{%>							  
							    <input type="hidden" name="isAutoAccept" value="<%=isAutoAccept%>" />
							<%}%>
                    </alepo-core:div>
                    
                   <legend class="my-4">
                   		<label>
                   			<alepo-core:message key="INVENTORY_META_DATA_LABELS" />
                   		</label>
                   	</legend>
                                   
                      <alepo-core:div class="row px-4 taglib-search-iterator">
                                    <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel1">
                                        <alepo-core:div class="row">
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL1" />
                                            </label>
                                        </alepo-core:div>
                                        <alepo-core:div class="row">
                                            <alepo-core:input type="text" name="inputDataLabel1" maxlength="50" value="${inventoryType.inputDataLabel1}" />
                                        </alepo-core:div>
                                    </alepo-core:div>
                                    
                                    <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel6">
                                        <alepo-core:div class="row">
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL6" />
                                            </label>
                                        </alepo-core:div>
                                        <alepo-core:div class="row">
                                            <alepo-core:input type="text" name="inputDataLabel6" maxlength="50" value="${inventoryType.inputDataLabel6}" />
                                       </alepo-core:div>
                                    </alepo-core:div>
                                    
                                    <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel2">
                                        <alepo-core:div class="row">
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL2" />
                                            </label>
                                        </alepo-core:div>
                                        <alepo-core:div class="row">
                                            <alepo-core:input type="text" name="inputDataLabel2" maxlength="50" value="${inventoryType.inputDataLabel2}" />
                                        </alepo-core:div>
                                    </alepo-core:div>
                                    
                                     <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel7">
                                        <alepo-core:div class="row">
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL7" />
                                            </label>
                                        </alepo-core:div>
                                        <alepo-core:div class="row">
                                            <alepo-core:input type="text" name="inputDataLabel7" maxlength="50" value="${inventoryType.inputDataLabel7}" />
                                       	</alepo-core:div>
                                    </alepo-core:div>
                                    
                                   <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel3">
                                        <alepo-core:div class="row">
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL3" />
                                            </label>
                                        </alepo-core:div>
                                        <alepo-core:div class="row">
                                            <alepo-core:input type="text" name="inputDataLabel3" maxlength="50" value="${inventoryType.inputDataLabel3}" />
                                        </alepo-core:div>
                                   </alepo-core:div>
                                   
                                   <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel8">
                                        <alepo-core:div class="row">
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL8" />
                                            </label>
                                        </alepo-core:div>
                                        <alepo-core:div class="row">
                                            <alepo-core:input type="text" name="inputDataLabel8" maxlength="50" value="${inventoryType.inputDataLabel8}" />
                                        </alepo-core:div>
                                    </alepo-core:div>
                                   
                                    <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel4">
                                        <alepo-core:div class="row">
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL4" />
                                            </label>
                                       </alepo-core:div>
                                        <alepo-core:div class="row">
                                            <alepo-core:input type="text" name="inputDataLabel4" maxlength="50" value="${inventoryType.inputDataLabel4}" />
                                        </alepo-core:div>
                                    </alepo-core:div>
                                    
                                    <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel9">
                                        <alepo-core:div class="row">
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL9" />
                                            </label>
                                        </alepo-core:div>
                                        <alepo-core:div class="row">
                                            <alepo-core:input type="text" name="inputDataLabel9" maxlength="50" value="${inventoryType.inputDataLabel9}" />
                                        </alepo-core:div>
                                    </alepo-core:div>
                                    
                                    <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel5">
                                       <alepo-core:div class="row">
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL5" />
                                            </label>
                                       </alepo-core:div>
                                       <alepo-core:div class="row">
                                            <alepo-core:input type="text" name="inputDataLabel5" maxlength="50" value="${inventoryType.inputDataLabel5}" />
                                        </alepo-core:div>
                                    </alepo-core:div>

                                    <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel10">
                                        <alepo-core:div class="row">
                                            <label>
                                                <alepo-core:message key="INPUT_DATA_LABEL10" />
                                            </label>
                                        </alepo-core:div>
                                        <alepo-core:div class="row">
                                            <alepo-core:input type="text" name="inputDataLabel10" maxlength="50" value="${inventoryType.inputDataLabel10}" />
                                        </alepo-core:div>
                                    </alepo-core:div>
                       </alepo-core:div>
                               
                       <alepo-core:div class="row px-4 taglib-search-iterator">
                                    <alepo-core:div class="col-md-6 pb-2" id="moreInventory">
		                               <alepo-core:div class="row px-1">
		                                    <a href="#" onclick="jQuery('#moreInventory').css('display', 'none');jQuery('#moreInventoryLabel').css('display', '');jQuery('.inventoryMeta').show(); return false;">
		                                        <alepo-core:message key="MORE_INVENTORY_META_DATA_LABELS" />
		                                    </a>
		                                </alepo-core:div>
		                            </alepo-core:div>
                            		<alepo-core:div class="row px-3 pb-2" id="moreInventoryLabel" style="display: none;">
		                                    <a href="#" onclick="jQuery('#moreInventory').css('display', '');jQuery('#moreInventoryLabel').css('display', 'none');jQuery('.inventoryMeta').hide();;return false;">
		                                        <alepo-core:message key="HIDE_INVENTORY_META_DATA_LABELS" />
		                                    </a>
		                              </alepo-core:div>  
                       </alepo-core:div>
                               
                        <alepo-core:div class="inventoryMeta">
                                <alepo-core:div class="row px-4 taglib-search-iterator">
                                        
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel11">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL11" />
                                                    </label>
                                               	</alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel11" maxlength="50" value="${inventoryType.inputDataLabel11}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel21">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL21" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel21" maxlength="50" value="${inventoryType.inputDataLabel21}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel12">
                                              <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL12" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel12" maxlength="50" value="${inventoryType.inputDataLabel12}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel22">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL22" />
                                                    </label>
                                               	</alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel22" maxlength="50" value="${inventoryType.inputDataLabel22}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel13">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL13" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel13" maxlength="50" value="${inventoryType.inputDataLabel13}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel23">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL23" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel23" maxlength="50" value="${inventoryType.inputDataLabel23}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel14">
                                               <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL14" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel14" maxlength="50" value="${inventoryType.inputDataLabel14}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel24">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL24" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel24" maxlength="50" value="${inventoryType.inputDataLabel24}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel15">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL15" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel15" maxlength="50" value="${inventoryType.inputDataLabel15}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                             <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel25">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL25" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel25" maxlength="50" value="${inventoryType.inputDataLabel25}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel16">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL16" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel16" maxlength="50" value="${inventoryType.inputDataLabel16}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel26">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL26" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel26" maxlength="50" value="${inventoryType.inputDataLabel26}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel17">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL17" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel17" maxlength="50" value="${inventoryType.inputDataLabel17}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel27">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL27" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel27" maxlength="50" value="${inventoryType.inputDataLabel27}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel18">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL18" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel18" maxlength="50" value="${inventoryType.inputDataLabel18}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel28">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL28" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel28" maxlength="50" value="${inventoryType.inputDataLabel28}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel19">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL19" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel19" maxlength="50" value="${inventoryType.inputDataLabel19}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel29">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL29" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel29" maxlength="50" value="${inventoryType.inputDataLabel29}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                            <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel20">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL20" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel20" maxlength="50" value="${inventoryType.inputDataLabel20}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
                                            
                                             <alepo-core:div class="col-md-6 pb-2" dependson="inputDataLabel30">
                                                <alepo-core:div class="row">
                                                    <label>
                                                        <alepo-core:message key="INPUT_DATA_LABEL30" />
                                                    </label>
                                                </alepo-core:div>
                                                <alepo-core:div class="row">
                                                    <alepo-core:input type="text" name="inputDataLabel30" value="${inventoryType.inputDataLabel30}" />
                                                </alepo-core:div>
                                            </alepo-core:div>
								</alepo-core:div>  
                        </alepo-core:div>
                        
                    <alepo-core:div class="actions alepo-card-footer mx-2"><%if(recordId == 0L){ %>
                        <alepo-core:submit id="save-button" languageKey="Save" dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon"/>
                        <button name="reset-button" id="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i>
                          <liferay-ui:message key="RESET" />
                        </button><%}else{ %>
                        <alepo-core:submit id="save-button" languageKey="UPDATE" iconClass="fa-solid fa-floppy-disk btn-icon" dependson="update"/><%} %>
                        <alepo-core:button id="cancel-button" languageKey="CANCEL" dependson="cancel" iconClass="fa-solid fa-xmark btn-outline-icon" onclick="navigateToListPage()" />
                    </alepo-core:div>
                <input type="hidden" name="inventoryTypeIndex" value="${inventoryType.inventoryTypeIndex}" />
               </alepo-core:div> 
            </form>
            </alepo-core:div>