<%
    
renderURL.setParameter("mvcPath", "/inventorysale/search_result.jsp");
renderURL.setParameter("CMD", "view");
renderURL.setWindowState(LiferayWindowState.POP_UP);
%>
<script type="text/javascript">
    var affiliateName='<%=affiliateName%>';
    $(document).ready(function() {
        $('[data-toggle="tooltip"]').tooltip();
    	var res=$('#searchresult');
        $('#search-button').click(function() {
            var serialNumber=$('#serialNumber').val();
            var tagName=$('#searchTags').val();
            var inventoryType = $('#inventoryTypeID').val();
            var url = '<%=renderURL%>';
            if(serialNumber==''){
                if (tagName ==='' && inventoryType === '')
                {
                    $('.alepotag').css("display","block");
                    $('.alepopanel').css("display","block");
                }
                $('#searchresult').css("display","none");

            }else{
                $('#searchresult').css("display", "block");
                $('.alepotag').addClass('pl-3');
                var $button = $(this);
                var $icon = $button.find('i');
                var originalIconClass = $icon.attr('class');
                $.ajax({
                    type: "GET",
                    url: url,
                    //async:   false,
                    dataType: 'html',
                    data: {'serialNumber':serialNumber,"affiliateName":affiliateName},
                    beforeSend: function()
                    {
                        $button.prop('disabled', true);
                        $icon.attr('class', 'spin-icon fa fa-spinner fa-spin mr-1');
                    },
                    success: function(data)
                    {
                        res.html(data);
                    },
                    error: function(data)
                    {
                        res.html('Error occurred!');
                    },
                    complete: function()
                    {
                        $button.prop('disabled', false);
                        $icon.attr('class', originalIconClass);
                    }
                });
            }
            $('#inventory-sales-fm').attr('method', 'POST');
            tagName = tagName.toUpperCase();
            inventoryType = inventoryType.toUpperCase();
            if(tagName!='' && inventoryType!='')
            {
                $('.alepotag').css("display","none");
                $('.alepopanel').css("display","none");
                var selector = 'div[name="'+inventoryType+'"]';
                var matching_divs = $(selector);
                matching_divs.each(function() {
                    var $item = $(this);
                    var $parentTag = $item.closest('.alepotag');
                    if ($parentTag.length > 0 && $parentTag.attr('name') && $parentTag.attr('name').toUpperCase() === tagName) {
                        $item.css("display", "block");
                        $parentTag.css("display", "block");
                    }
                });
            }
            else if(tagName!='' && inventoryType==='')
            {
                $('.alepotag').css("display","none");
                $('.alepopanel').css("display","block");
                $('.alepotag[name="'+tagName+'"]').css("display","block");
            }
            else if(tagName==='' && inventoryType!='')
            {
                $('.alepotag').css("display","none");
                $('.alepopanel').css("display","none");
                var selector = 'div[name="'+inventoryType+'"]';
                $(selector).css("display","block");
                $(selector).closest('.alepotag').css("display","block");
            }
        });
    });
</script>
<script type="text/javascript">

    $(document).ready(function () {
        //$('#searchresult').css('display','none');	
        $('.reset-button').click(function(){
            $('#searchresult').empty().css("display","none");
            $('#serialNumber').val("");
            $('#searchTags').val("");
            $('#inventoryTypeID').val("");
            $('.alepotag').css("display","block");
            $('.alepopanel').css("display","block");
        });
    });
</script>
<%
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"dispatchorder_WAR_inventorymanagement");
	String pName = "dispatchorder_WAR_inventorymanagement";
	PortletURL returnRenderURL1 = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.RENDER_PHASE);
	returnRenderURL1.setParameter("mvcPath", "/dispatchorder/dispatchorder_list.jsp");
    returnRenderURL1.setParameter("CMD", "view");
%>
    <div id="search-list-panel">
        <div class="accordion" id="alepo-search-accordion-searchtab">
            <div class="card">
                <div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color" data-toggle="collapse" data-target="#collapse-searchtab" aria-expanded="true">
                    <a class="accordion-toggle generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapse-searchtab" aria-expanded="true">Search Inventory</a>
                </div>
                <div id="collapse-searchtab" class="collapse show" data-parent="#alepo-search-accordion-searchtab">
                    <div class="card-body">
                        <div class="form-group">
                            <div class="row px-4">
                                <div class="col-md-4">
                                    <label for="table.a.subscriberId"><liferay-ui:message key="SERIAL_NUMBER" /></label>
                                    <br>
                                    <div class="form-group search-field-group input-group ">
                                        <input type="text" value="" id="serialNumber" data-toggle="tooltip" data-placement="top" title="Search by serial number for a specific inventory item. This filter works independently of the other two filters."/>
                                    </div>
                                </div>
                                <div class="col-md-4">
                                    <label for="table.a.SubscriptionIdentifier"><liferay-ui:message key="TAGS" /></label>
                                    <br>
                                    <input type="text" list="tags" name="tags" id="searchTags">
                                    <datalist id="tags">
								<%
									for(String tag:allSalableTags)
									{
								%>
										<option value="<%=tag%>">
								<%}%>
								</datalist>
                                </div>
                                <div class="col-md-4">
                                    <label for="table.a.SubscriptionType"><liferay-ui:message key="INVENTORY_TYPE" /></label>
                                    <br>
                                    <input type="text" list="inventoryType" name="inventoryTypes" id="inventoryTypeID">
                                    <datalist id="inventoryType">
								<%
									for(InventoryType inventoryType:inventoryTypeList)
									{
								%>
										<option value="<%=inventoryType.getInventoryTypeName()%>">
								<%}%>
								</datalist>
                                </div>
                            </div>
                            <br>
                            <br>
                            <div class="actions alepo-card-footer px-3 d-flex flex-row-reverse row border-top">
                                <button class="search-btn" type="button" id="search-button">
                                  <i class="fa-solid fa-magnifying-glass btn-icon"></i>
                                 <liferay-ui:message key="SEARCH"/>
                                </button>

                                <button class="reset-button" type="button">
                                  <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i>
                                 <liferay-ui:message key="RESET"/>
                                </button>
                            </div>
						    <div id="searchresult">
						 	</div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    