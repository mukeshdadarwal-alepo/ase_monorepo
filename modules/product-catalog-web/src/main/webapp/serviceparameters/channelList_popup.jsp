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

    function doSearch(table, formId) {
	
		var itemName = $("#ITEM_NAME").val();
		var searchCondition = $("#CONTENTLABELCHECK").val();
		if (itemName !== undefined && itemName !== null &&  itemName !== "") 
		{
			if (searchCondition == "eq") 
			{
				table.fnFilter("^" + itemName + "$", 1, true, false, false, false);
			} 
			else 
			{
				table.fnFilter(itemName, 1, false, false, false, false);
			}
			if(table.fnSettings().fnRecordsDisplay() == 0)
			{
				$("#pcChannelTable tbody").html('<tr class = "odd"><td valign="top" colspan="4" class="dataTables_empty">No Data matching search criteria</td></tr>');
			}
		}
		else
		{
			loadDataTable();
		}
		}
	$("#searchpcChannels").submit(function(event) {
			event.preventDefault();
			doSearch(opcchannels, 'searchpcChannels');
	});

	function resetClicked () {
			$("#ITEM_NAME").val("");
			$("#pcChannelTable tbody").empty();
			$("#CONTENTLABELCHECK").val("eq");
			loadDataTable();
	}

    function loadDataTable() {
        opcchannels = jQuery('#pcChannelTable').dataTable({
            "sPaginationType": "numbers",
				"bAutoWidth": false,
            "aaSorting": [[0, "asc"]],
            "aoColumns": [{ "bVisible": true },{ "bVisible": true },{ "bVisible": true },{ "bVisible": true }],
            "bSort": true,
            "bDestroy": true,
            'drawCallback': function(settings) {
                var api = this.api();
                loadInnerDatatableCss();
            }
        });
	}
</script>
<style>
select#CONTENTLABELCHECK
{
border-top-right-radius:0px;
border-top-bottom-radius:0px;
}
</style>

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