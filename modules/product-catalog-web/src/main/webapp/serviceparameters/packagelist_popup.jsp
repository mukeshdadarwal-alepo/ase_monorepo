<%@ include file="../init.jsp" %>

<%
	Log logger = LogFactoryUtil.getLog("channelList_popup_jsp");

	PortletURL fetchPackage = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	fetchPackage.setParameter("CMD", "getAllPCOffers");

	String itemOffersTags = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PCTAGS", "itemOffers");

    logger.debug("loginuserid : "+sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEUSERID));
	
    String counter = request.getParameter("counter");
%>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/service_parameter.js"></script>
<script type="text/javascript">
	var oPcPackageTable;
	function setPackage(offerName)
	{
		offerName=decodeURIComponent(offerName);
		if(offerName != null)
		{
	        var parentWindow = Liferay.Util.getOpener();
            var packageInput = parentWindow.$('#packageName');
            packageInput.val(offerName);
            packageInput.attr('value', offerName);
            parentWindow.$('#outputDataId<%=counter%>').val(offerName);
			parentWindow.$('#packageListTR').removeClass('d-none').addClass('d-block');
		}
        closePopup('packagePopup');
	}

    function doSearchAndRenderList() {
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
                // Clear existing data before new search
                oPcPackageTable.fnClearTable(false); // false parameter prevents redraw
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

                    // Reset the table's info
                    oPcPackageTable.fnSettings().iTotalRecords = rowsData.length;
                    oPcPackageTable.fnSettings().iTotalDisplayRecords = rowsData.length;

                    // Add new data and redraw
                    if (rowsData.length > 0) {
                        oPcPackageTable.fnAddData(rowsData);
                    }
                    oPcPackageTable.fnDraw();
                    $("#pcPackageTable_filter").css("display", "none");
                } else {
                    $('.error').show();
                    // Clear table if there's an error
                    oPcPackageTable.fnClearTable();
                    oPcPackageTable.fnSettings().iTotalRecords = 0;
                    oPcPackageTable.fnSettings().iTotalDisplayRecords = 0;
                }
                $(ele).html(downloading);
            },
            error: function (data) {
                $('.error').show();
                $(ele).html(downloading);
                $("#save-button").attr("disabled", true);
                // Clear table on error
                oPcPackageTable.fnClearTable();
                oPcPackageTable.fnSettings().iTotalRecords = 0;
                oPcPackageTable.fnSettings().iTotalDisplayRecords = 0;
            }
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
<div class="card mx-1">
    <form id="pcPackage-list" method="post" autocomplete="off">
        <div class="alepo-list-header card-header list-header-padding border-bottom card-border-color">
            <div class="row">
                <div class="col-auto generic-text-color list-header-align">
                    <liferay-ui:message key="List"/>
                </div>
            </div>
        </div>
        <div class="alepo-list-body">
            <div class="table-responsive alptablewrapper">
				<table class="display" id="pcPackageTable">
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

        </div>
    </form>
</div>

<br>
<alepo-core:div class="actions alepo-card-footer mx-2 d-flex flex-row-reverse row border-top" id="packageList">
		<alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon"  onclick='closePopup("packagePopup");'/>
</alepo-core:div>	