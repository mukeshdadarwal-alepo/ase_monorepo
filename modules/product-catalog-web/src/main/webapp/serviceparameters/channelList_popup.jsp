<%@ include file="../init.jsp" %>
<%@page import="com.alepo.se.crm.subscriber.activity.processor.channel.ListChannelFacade"%>

<%
	final Log logger = LogFactoryUtil.getLog("channelList_popup_jsp");
	
	String packageName = request.getParameter("packageName");
	if(packageName == null)
		packageName = "";

	try{
	    DelegateContext ctx=new DelegateContext();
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

	function loadDataTable()
	{
			opcchannels=jQuery('#pcChannelTable').dataTable({
				"sPaginationType": "full_numbers",
				"bAutoWidth": false,
				"aoColumns": [{ "bSortable": false },{ "bSortable": false }],
				"bDestroy" :true
			});
			$("#pcChannelTable_filter").css("display","none");	
			$("#pcChannelTable_paginate").css("padding-bottom","50px");
			$("#pcChannelTable").css("width","500px");
	}
</script>
<input type="hidden" id ="index" name="indexData">
<fieldset style="overflow:auto;height:500px">            
 <form id="searchpcChannels">
    <table class="taglib-search-iterator">
        <tr>
            <td>
                <label><liferay-ui:message key="ITEM_NAME" /></label><br/>
                <select id="CONTENTLABELCHECK">
                    <option value="eq">Is</option>
                    <option value="like">Contains</option>
                </select>
                <input class="search" type="text" maxlength="50" name="ITEM_NAME"  id="ITEM_NAME"  size="18" searchCondition="CONTENTLABELCHECK"/>
            </td>
        </tr>
    </table>
    <br>
    <hr>
    <br>
	<button id="search-button" class="search-button" type="submit" onclick="doSearch(opcchannels,'searchpcChannels');">
		<i class="fa-solid fa-magnifying-glass btn-icon"></i><liferay-ui:message key="SEARCH" />
	</button>
	<button class="reset-button" type="button" onClick="resetClicked();">
		<i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET" />
	</button>
</form>
<table class="display" id="pcChannelTable" >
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

<br>								
</fieldset>