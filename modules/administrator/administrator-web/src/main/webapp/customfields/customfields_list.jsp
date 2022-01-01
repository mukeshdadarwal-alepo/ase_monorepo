<%@ include file="../init.jsp"%>
<%
    String strutsPath = "/ase/customfields_action";
    actionURL.setParameter("struts_action", strutsPath);
    actionURL.setParameter("CMD", "delete");
    actionURL.setParameter("ENTITY", CustomFieldsEntity.class.getName());
	String checkBox1 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";
    
	PortletURL editURL = renderResponse.createRenderURL();
    editURL.setParameter("struts_action",strutsPath);
    editURL.setParameter("CMD","form");
	editURL.setParameter("recId", "recIdValue");
    editURL.setParameter("ENTITY", CustomFieldsEntity.class.getName());
    editURL.setWindowState(LiferayWindowState.POP_UP);	
   
	ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
	resourceURL.setParameter("queryId", "customfields.list");
%>

<fieldset><legend><liferay-ui:message key="CUSTOMFIELDS_LIST" /></legend>
<script type="text/javascript">
function onSuccessExecute(data){
	oTableCustomFields.fnDraw(true);
}
	function addKey(popwin_name, editURL){ 
		editURL = editURL.replace("recIdValue", ""); 
		modalPopup(popwin_name, editURL);
	}

	function editURL(recordId)
	{
		var url='<%=editURL%>';
		url = url.replace("recIdValue", recordId);
		modalPopup('Update Custom Field',url);
	}
	

	var oTableCustomFields;
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bCopy = false;
  		TableToolsInit.oFeatures.bXls =  false;
		TableToolsInit.oFeatures.bPrint = false;
		oTableCustomFields = jQuery('#alepo-customfields-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": '<%=resourceURL%>',
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var ssearch = getSearchCriteria('searchCustomFields');
				$("#delete-button").css('display', 'none');
				aoData.push( 
						{ "name": "searchColumns", 		"value": ssearch['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": ssearch['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": ssearch['SEARCH_CONDITIONS']}
					);
					jQuery.getJSON( sSource, aoData, function (json) {
						fnCallback(json);
					} );
					$.ajax( {
					"dataType": 'json',
					"type": "POST",
					"url": sSource,
					"data": aoData,
					"success": function (json) {
						if (json.iTotalDisplayRecords == 0){
							showSearch('#searchCustomFields','#alepo-customfield-fm');
						}
						else{
							hideSearch('#searchCustomFields','#alepo-customfield-fm');
						}
						fnCallback(json);
					}
				});
				}
			,
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 2, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.customFieldsEntity.entityName", "bVisible": true, "bSortable": true , "aTargets": [0]},
								{"sName" : "table.customFieldsEntity.fieldName", "bVisible": false, "bSortable": true , "aTargets": [1]},								
								{"sName" : "fieldName", "bVisible": true, "bSortable": true , "aTargets": [2],
									"fnRender": function ( oObj ) {
										 return '<a href="javascript: ;;" onclick="editURL(\''+ oObj.aData[0] + ','+ oObj.aData[1] + '\');">' + oObj.aData[1] + '</a>';
              						}
								},
								{"sName" : "table.customFieldsEntity.fieldlabel", "bVisible": true, "bSortable": true , "aTargets": [3]},
								{"sName" : "table.customFieldsEntity.required", "bVisible": true, "bSortable": true , "aTargets": [4],
									"fnRender": function ( oObj ) {
										 if( oObj.aData[4] ==0){
											return "No";
										 }
										 return "Yes";
              						}
								},
								{"sName" : "table.customFieldsEntity.enabled", "bVisible": true, "bSortable": true , "aTargets": [5],
									"fnRender": function ( oObj ) {
										 if( oObj.aData[5] =="false"){
											return "No";
										 }
										 return "Yes";
              						}
								},
								{"sName" : "table.customFieldsEntity.fieldtype", "bVisible": true, "bSortable": true , "aTargets": [6],
									"fnRender": function ( oObj ) {
										 if( oObj.aData[6] =='text'){
											return "Text Field";
										 }else  if( oObj.aData[6] =='textarea'){
											return "TextArea";
										 }else  if( oObj.aData[6] =='select'){
											return "Dropdown";
										 }else  if( oObj.aData[6] =='date'){
											return "Date & Time";
										 }
										 return "Text Field";
             						}	
								}								
				     		]
		}).rowGrouping({
			iGroupingColumnIndex: 0,
			bExpandableGrouping:true			
		});;
	});
	
</script>
<form id="alepo-customfield-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
	<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchCustomFields','#alepo-customfield-fm');" />

	<table id="alepo-customfields-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="CUSTOMFIELDS_ENTITY" /></th>
				<th><liferay-ui:message key="CUSTOMFIELDS_FIELDNAME" /></th>
				<th><liferay-ui:message key="CUSTOMFIELDS_FIELDNAME" /></th>
				<th><liferay-ui:message key="CUSTOMFIELDS_FIELDLABEL" /></th>
				<th><liferay-ui:message key="CUSTOMFIELDS_ISREQUIRED" /></th>
				<th><liferay-ui:message key="CUSTOMFIELDS_ENABLED" /></th>
				<th><liferay-ui:message key="CUSTOMFIELDS_FIELDTYPE" /></th>				
			</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="3" class="dataTables_empty">
					Loading data from server
				</td>
			</tr>
		</tbody>
	</table>
</form>
</fieldset>
<br /><br />