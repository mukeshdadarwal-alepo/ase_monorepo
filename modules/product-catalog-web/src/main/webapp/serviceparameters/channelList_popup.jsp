<%@ include file="../init.jsp" %>
<%@page import="com.alepo.se.crm.subscriber.activity.processor.channel.ListChannelFacade"%>

<%
	final Log logger = LogFactoryUtil.getLog("channelList_popup_jsp");
	
	String packageName = request.getParameter("packageName");
	if(packageName == null)
		packageName = "";

    try {
        DelegateContext ctx = new DelegateContext();
	    ctx.setOperationCode("getPCChannelList");
	    ctx.setValue("offerName", packageName);
        ListChannelFacade facade=new ListChannelFacade(ctx.getOperationCode());
        List<Map<String, String>> mapObj  = facade.convertJSONOfferInChannelData(facade.listChannelByOffer(ctx));
        request.setAttribute("noOfOffers",mapObj.size());
        request.setAttribute("offerList",mapObj);
        }catch(Exception e){
            request.setAttribute("noOfOffers",0);	
            logger.error(e);        
        }   	 
%>
<script type="text/javascript">
	var opcchannels;
	jQuery(document).ready(function() {
		loadDataTable();
        $("#pcChannelTable_filter").css("display", "none");
	});

	function resetClicked () {
			$("#ITEM_NAME").val("");
			$("#pcChannelTable tbody").empty();
			$("#CONTENTLABELCHECK").val("eq");
			loadDataTable();
			$("#pcChannelTable_filter").hide();
	}

    function doSearch(dataTable, formId) {
        // Get the search term and condition
        var searchTerm = $("#ITEM_NAME").val().trim();
        var searchCondition = $("#CONTENTLABELCHECK").val();

        // Custom search function for DataTables
        $.fn.dataTable.ext.search.push(function(settings, data, dataIndex) {
            if (searchTerm === "") {
                return true; // Show all records when search is empty
            }

            // data[1] represents the ITEM_NAME column (index 1)
            var itemName = data[1];

            if (searchCondition === "eq") {
                // Exact match (case-insensitive)
                return itemName.toLowerCase() === searchTerm.toLowerCase();
            } else if (searchCondition === "like") {
                // Contains match (case-insensitive)
                return itemName.toLowerCase().indexOf(searchTerm.toLowerCase()) !== -1;
            }

            return false;
        });

        // Redraw the table to apply the search
        dataTable.fnDraw();

        // Remove the custom search function after drawing
        $.fn.dataTable.ext.search.pop();
    }

    function loadDataTable() {
        opcchannels = jQuery('#pcChannelTable').dataTable({
            "sPaginationType": "numbers",
            "bAutoWidth": false,
            "aaSorting": [[1, "asc"]], // Sort by ITEM_NAME column (index 1)
            "aoColumns": [
                { "bVisible": true }, // Image column
                { "bVisible": true }, // ITEM_NAME
                { "bVisible": true }, // Description
                { "bVisible": true }  // Tags
            ],
            "bSort": true,
            "bDestroy": true,
            "searching": true,  // Enable searching
            "dom": 'lrtip',
            'drawCallback': function(settings) {
                var api = this.api();
                loadInnerDatatableCss();
                $("#pcChannelTable_filter").css("display", "none");
            }
        });
        return opcchannels;
    }

    jQuery(document).ready(function() {
        opcchannels = loadDataTable();

        // Bind form submit event
        $("#searchpcChannels").submit(function(event) {
            event.preventDefault();
            doSearch(opcchannels, 'searchpcChannels');
        });

    });
</script>
<style>
select#CONTENTLABELCHECK
{
border-top-right-radius:0px;
border-top-bottom-radius:0px;
}
</style>

<div class="card mx-1">
<form id="searchpcChannels" class="searchForm">
    <div class="accordion" id="alepo-search-accordion-PCPackage-Acc-searchtab">
        <div class="card">
            <div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color collapsed" data-toggle="collapse"
                data-target="#collapse-PCPackage-Acc-searchtab" aria-expanded="false">
                <a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapse-PCPackage-Acc-searchtab"
                    aria-expanded="false">
                    <liferay-ui:message key="SEARCH" />
                </a>
            </div>
            <div id="collapse-PCPackage-Acc-searchtab" class="collapse" data-parent="#alepo-search-accordion-PCPackage-Acc-searchtab"
                style="">
                <div class="card-body">
                    <alepo-core:div class="taglib-search-iterator">
                        <alepo-core:div class="row px-4">
                            <alepo-core:div class="col-md-4 pb-2">
                                <label>
                                    <liferay-ui:message key="ITEM_NAME" />
                                </label>
                                <br />
                                <div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
                                    <div class="input-group-prepend">
                <select id="CONTENTLABELCHECK">
                    <option value="eq">Is</option>
                    <option value="like">Contains</option>
                </select>
                                    </div>
                                    <input class="search" type="text" size="20" name="ITEM_NAME" id="ITEM_NAME" searchCondition="CONTENTLABELCHECK">
                                </div>
                            </alepo-core:div>
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="alepo-card-footer">
                        <br />
                        <button class="search-button" type="submit">
                            <i class="fa-solid fa-magnifying-glass btn-icon"></i> <liferay-ui:message key="SEARCH"/>
	                    </button>
                        <button class="reset-button" type="button" onclick="resetClicked();">
                            <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key='RESET'/>
	                    </button>
                    </alepo-core:div>
                </div>
            </div>
        </div>
    </div>
</form>
</div>
<div class="card mx-1">
    <form id="pcChannelTable-list" method="post" autocomplete="off">
        <div class="alepo-list-header card-header list-header-padding border-bottom card-border-color">
            <div class="row">
                <div class="col-auto generic-text-color list-header-align">
                    List
                </div>
            </div>
        </div>
        <div class="alepo-list-body">
            <div id="pcChannelTable_wrapper" class="dataTables_wrapper no-footer">
                <div class="table-responsive alptablewrapper">
					<table class="display" id="pcChannelTable">
						<thead>
							<tr class="portlet-section-header results-header">
									<th><liferay-ui:message key="" /><br></th>
									<th><liferay-ui:message key="ITEM_NAME" /><br></th>
									<th><liferay-ui:message key="PCITEM_DESCRIPTION" /><br></th>
									<th><liferay-ui:message key="ITEM_TAGS" /><br></th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${offerList}" var="offerObject">
								<tr>
									<td><img style="width:30px;height:30px;" src="data:image/jpeg;base64,${offerObject.imageData}"/></td>
									<td>${offerObject.name}</td>
									<td>${offerObject.description}</td>
									<td>${offerObject.tags}</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
            </div>
        </div>
    </form>
</div>