<%@ include file="../init.jsp" %>

<%
	Log logger = LogFactoryUtil.getLog("channelList_popup_jsp");

	PortletURL fetchPackage = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	fetchPackage.setParameter("CMD", "getAllPCOffers");

	String itemOffersTags = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PCTAGS", "itemOffers");

    logger.debug("loginuserid : "+sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEUSERID));
    
%>
<style>
.table-striped tbody tr:nth-of-type(odd) td {
    border-left-width: 0rem !important;
    border-right-width: 0rem !important;
    border-top-width: 0rem !important;
}

.table-striped tbody tr:nth-of-type(even) td {
    border-left-width: 0rem !important;
    border-right-width: 0rem !important;
    border-top-width: 0rem !important;
}
table.dataTable thead th, table.dataTable thead td
{
padding-top:0px !important;
padding-bottom:7px !important;
}

</style>
<script type="text/javascript">
	var oPcPackageTable;
	function setPackage(offerName)
	{
		offerName=decodeURIComponent(offerName)
		if(offerName != null)
		{
			jQuery('#alepo-serviceparameters-fm #packageName').val(offerName);
			showchannelList();
		}
		$('#packageList .cancel-button').click();
	}
	
	function doSearch() {
		$('.error').hide();
		var ele = '#packageMessage';
		var name = $('input[name="name"]').val();
		var tagsName = $('input[name="tags"]').val();
		var category = $('input[name="category"]').val();
	
		$.ajax({
			type: "POST",
			dataType: "json",
			url: '<%=fetchPackage%>',
			data: {
				"name": name,
				"tags": tagsName,
				"category": category
			},
			beforeSend: function () {
				downloading = $(ele).html();
				$(ele).html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
			},
			success: function (json) {
				oPcPackageTable.fnClearTable();
				if (json.statusCode == "0") {
					var rowsData = [];
					$.each(json.additional.rowMap, function (i, obj) {
						var description = '';
							if(obj.description != null && !obj.description.includes('null'))
								description = obj.description;
							var category = '';
							if(obj.category != null && !obj.category.includes('null'))
								category = obj.category;
						var rowData = [
							'<a href="javascript:;;" onClick="javascript:setPackage(\'' + obj.name + '\');">' + obj.name + '</a>',
							description,
							category,
							obj.tags
						];
	
						rowsData.push(rowData); 
					});
	
					oPcPackageTable.fnAddData(rowsData);
					oPcPackageTable.fnDraw();
					oPcPackageTable.fnSettings().iTotalRecords = 0;
					oPcPackageTable.fnSettings().iTotalDisplayRecords = 0;
					$('#pcPackageTable tbody tr').addClass('dynamicrow');
				} else {
					oPcPackageTable.fnClearTable();
					$('.error').show();
					$("#save-button").attr("disabled", true);
					oPcPackageTable.fnSettings().iTotalRecords = 0;
					oPcPackageTable.fnSettings().iTotalDisplayRecords = 0;
				}
				$(ele).html(downloading);
			},
			error: function (data) {
				oPcPackageTable.fnClearTable();
				$('.error').show();
				$(ele).html(downloading);
				$("#save-button").attr("disabled", true);
				oPcPackageTable.fnSettings().iTotalRecords = 0;
				oPcPackageTable.fnSettings().iTotalDisplayRecords = 0;
			},
		});
	}
	
	jQuery(document).ready(function () {
		listAllPackages();
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*', showTooltip: true });
		var pcPackageTableAlign = document.getElementsByClassName("ui-dialog")[1];
	});
	
	function listAllPackages() {
		$('.error').hide();
		var ele1 = '#packageMessage';
		$.ajax({
			type: "POST",
			dataType: "json",
			url: '<%=fetchPackage%>',
			data: {
				"tags": '<%=itemOffersTags%>'
			},
			beforeSend: function () {
				downloading = $(ele1).html();
				$(ele1).html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
			},
			success: function (json) {
				if (json.statusCode == "0") {
					var rowsData = [];
	
					$.each(json.additional.rowMap, function (i, obj) {
						var description = '';
							if(obj.description != null && !obj.description.includes('null'))
								description = obj.description;
							var category = '';
							if(obj.category != null && !obj.category.includes('null'))
								category = obj.category;
						var rowData = [
							'<a href="javascript:;;" onClick="javascript:setPackage(\'' + encodeURIComponent(obj.name) + '\');">' + obj.name + '</a>',
							description,
							category,
							obj.tags
						];
	
						rowsData.push(rowData);
					});
	
					oPcPackageTable = $('#pcPackageTable').dataTable({
						"sPaginationType": "numbers",
						"bAutoWidth": false,
						"aaSorting": [[0, "asc"]],
						"aoColumns": [
							{ "bVisible": true },  
							{ "bVisible": true },
							{ "bVisible": true },
							{ "bVisible": true }
						],
						"bSort": true,
						"bDestroy": true,
						'drawCallback': function(settings) {
                                        var api = this.api();
                                        loadInnerDatatableCss();
                                    }
					});
	
					oPcPackageTable.fnAddData(rowsData);
					oPcPackageTable.fnDraw();
					$("#pcPackageTable_filter").css("display", "none");
				} else {
					$('.error').show();
				}
				$(ele1).html(downloading);
			},
			error: function (data) {
				$('.error').show();
				$(ele1).html(downloading);
				$("#save-button").attr("disabled", true);
			},
		});
	}

</script>

<input type="hidden" id ="index" name="indexData">
		<jsp:include page="/serviceparameters/packagelist_search.jsp" />		
<div class="table-responsive alptablewrapper">
    <table class="table table-striped table-bordered table-hover" id="pcPackageTable">
        <thead>
            <tr>
                <th><liferay-ui:message key="PACKAGE_NAME" /></th>
                <th><liferay-ui:message key="OFFER_DESCRIPTION" /></th>
                <th><liferay-ui:message key="OFFER_CATEGORY" /></th>
                <th><liferay-ui:message key="ITEM_TAGS" /></th>
            </tr>
        </thead>
        <tbody>

        </tbody>
    </table>
</div>

<br>
<alepo-core:div class="actions alepo-card-footer p-3 mx-2 d-flex flex-row-reverse row border-top pt-2" id="packageList">
		<alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon"  onclick="Liferay.Popup.close(this);"/>
</alepo-core:div>	