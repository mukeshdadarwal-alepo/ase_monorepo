<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.alepo.product.ase.model.InventoryType"%>
<%@ include	file="../init.jsp"%>
<alepo-core:help name="userDocuments-guide"/>
<%
    
	String strutsPath = "/ase/userdocuments_action";
    actionURL2.setParameter("struts_action", strutsPath);
    actionURL2.setParameter("CMD", "delete");
	actionURL2.setParameter("ENTITY", UserDocuments.class.getName());
	
    actionURL.setParameter("struts_action", strutsPath);
    actionURL.setParameter("CMD", "delete");
	actionURL.setParameter("ENTITY", UserDocuments.class.getName());
	String checkBox1 = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
	
	String userIndex = request.getParameter("recId");
	
	ResourceURL downloadURL = renderResponse.createResourceURL();
	downloadURL.setParameter("struts_action", strutsPath);
	downloadURL.setParameter("CMD", "downloadFile");
	
	renderURL.setParameter("struts_action", strutsPath);
	renderURL.setParameter("CMD", "edit");
	renderURL.setParameter("ENTITY", UserDocuments.class.getName());
	renderURL.setWindowState(LiferayWindowState.POP_UP);
%>
<script type="text/javascript">
	var oTableInventoryType;
	var invTypeWindow;
	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bCsv = true;
		TableToolsInit.oFeatures.bXls = false;
		

		oTableInventoryType = jQuery('#alepo-userdocument-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var search = getSearchCriteria('searchInventoryRepository');				
				aoData.push( 
						{ "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",			"value": "userdocument.list"},	
						<% if(userIndex!=null && !userIndex.trim().equals("")){%>
						{ "name": "appFilter", 	"value": "table.parentuser.userIndex:<%=userIndex%>"},
						<% }%>
						{ "name": "searchColumns", 		"value": search['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": search['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": search['SEARCH_CONDITIONS']}
						);
				jQuery.getJSON( sSource, aoData, function (json) { 
					fnCallback(json)
				} );
				$.ajax( {
					"dataType": 'json',
					"type": "POST",
					"url": sSource,
					"data": aoData,
					"success": function (json) {
						if (json.iTotalDisplayRecords == 0){
							showSearch('#searchInventoryRepository','#alepo-userdocument-list');
						}
						else{
							hideSearch('#searchInventoryRepository','#alepo-userdocument-list');
						}
						fnCallback(json);
					}
				});
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"bFilter": true,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
								 {"sName" : "table.t1.documentIndex","bVisible": false, "bSortable": false, "aTargets": [0]},
								 {"sName" : "table.t1.userId","aTargets": [1],
										"fnRender": function ( oObj ) {
	          						 		return '<liferay-ui:message key="USERDOCUMENTS_USERID" /> : '+oObj.aData[1];
	         							}
									  },
								 {"sName" : "details",  "bSortable": false, 
										"fnRender": function ( oObj ) {											
											return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="details(this,'+oObj.aData[0]+')">';
										}, "sClass": "table_colapse","bSortable": false, "aTargets": [2]
								},
								{"sName" : "table.t1.documentType","aTargets": [3],
										"fnRender": function ( oObj ) {
	          						 		return  '<a href="#" onclick="return createRenderUrl(\''+oObj.aData[0]+'\')">'+oObj.aData[3]+'</a>';
	         						}
								},
								{"sName" : "table.t1.document","aTargets": [4],
										"fnRender": function ( oObj ) {
	          						 		return  '<a href="#" onclick="return createRenderUrl(\''+oObj.aData[0]+'\')">'+oObj.aData[4]+'</a>';
	         							}
								},								 
								{"sName" : "table.t1.verificationStatus","bVisible": true,"aTargets": [5]},
								{"sName" : "table.t1.verifiedBy","bVisible": true,"aTargets": [6],
								  "fnRender": function ( oObj ) {
          						 		if(oObj.aData[5]=="Verified"){
          						 			return oObj.aData[6];
          						 		}else{
          						 		  	return '';
          						 		}
         							}
								},
								{"sName" : "table.t1.verifiedBy link","bVisible": true,"aTargets": [7],
									  "fnRender": function ( oObj ) {
	          						 		return  '<a href="#" onclick="return downloadFile(\''+oObj.aData[0]+'\')">View Doc</a>';
	         							}  
								},
								{"sName" : "table.t1.subscriberindex","bVisible": false,"aTargets": [8]},
								{"sName" : "table.t1.description","bVisible": false,"aTargets": [9]},	
								{"sName" : "[d]table.t1.createdDate","bVisible": false,"aTargets": [10],
									"fnRender": function ( oObj ) {
		                				return toDateTimeFormat(oObj.aData[10]);
									}
								},
								{"sName" : "[d]table.t1.lastModifiedDate","bVisible": false,"aTargets": [11],
									"fnRender": function ( oObj ) {
		                				return toDateTimeFormat(oObj.aData[11]);
									}
								},
								{"sName" : "table.t1.createdBy","bVisible": false,"aTargets": [12]},
								{"sName" : "table.t1.lastUpdatedBy","bVisible": false,"aTargets": [13]},	
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [14],
									 "fnRender": function ( oObj ) {
          						 		return '<center>&nbsp;&nbsp;<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[0] + '"' + ' onClick="checkAllRev();" /></center>';
         							}
				                }	
				     		]
		}).rowGrouping({	
			iGroupingColumnIndex: 1,
			bExpandableGrouping:true
			});
			
			
			

	});
	function onSuccessExecute(data){		
		oTableInventoryType.fnDraw(true);	
		$('#reload-account-summary').click();		
	}
	
	
	function details(obj,documentIndex,description){
		var nTr = obj.parentNode.parentNode;
       if ( obj.src.match('minus') )
       {
           /* This row is already open - close it */
           obj.src = "/wintersky-theme/images/ase/plus.png";
           oTableInventoryType.fnClose( nTr );
           var aData = oTableInventoryType.fnGetData( nTr );
       }
       else
       {
           obj.src = "/wintersky-theme/images/ase/minus.png";
           var aData = oTableInventoryType.fnGetData( nTr );			
           oTableInventoryType.fnOpen( nTr, getTable(aData), 'details' );		   
       }
	
	}
	function createRenderUrl(documentId){
		modalPopup("<liferay-ui:message key='USERDOCUMENTS_UPDATE' />",'<%=renderURL%>&documentIndex='+documentId);
		return false;
	}
	
		
	function downloadFile(fileIndex){
		window.open('<%=downloadURL%>&documentIndex='+fileIndex)
		return false;
	}
	function getTable(aData){		 
		    var sOut = '<table cellpadding="5" cellspacing="0" border="0" style="padding-left:50px;">';
		    sOut += '<tr><td><liferay-ui:message key="USERDOCUMENTS_DESCRIPTION" />: </td><td>'+aData[9]+'</td></tr>';
		    sOut += '</table>';		     
		    return sOut;
	}
	
	
</script>


<form id="alepo-userdocument-list">
<fieldset>
	<legend>
		<liferay-ui:message key="USERDOCUMENTS_LIST" />
	</legend>
	<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchInventoryRepository','#alepo-userdocument-list');" />
	<alepo-core:span dependson="deletecheckbox">
	<input   class="delete-button" type="Button" style="display: none;"	value="<liferay-ui:message key="USERDOCUMENTS_DELETE"/>" onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL2.toString()%>', oTableInventoryType,'','','json');" />	 
	</alepo-core:span>		
	<br/><br/>
		<table id="alepo-userdocument-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="USERDOCUMENTS_INDEX" /></th>
				<th><liferay-ui:message key="USERDOCUMENTS_USERID" /></th>				
				<th></th>
				<th><liferay-ui:message key="USERDOCUMENTS_DOCUMENTTYPE" /></th>
				<th><liferay-ui:message key="USERDOCUMENTS_DOCUMENT" /></th>
				<th><liferay-ui:message key="USERDOCUMENTS_VERIFICATIONSTATUS" /></th>
				<th><liferay-ui:message key="USERDOCUMENTS_VERIFIEDBY" /></th>
				<th><liferay-ui:message key="USERDOCUMENTS_ACTIONLINK" /></th>								
				<th><liferay-ui:message key="USERDOCUMENTS_USERINDEX" /></th>	
				<th><liferay-ui:message key="USERDOCUMENTS_DESCRIPTION" /></th>					
				<th><liferay-ui:message key="USERDOCUMENTS_CREATEDDATE" /></th>				
				<th><liferay-ui:message key="USERDOCUMENTS_MODIFIEDDATE" /></th>				
				<th><liferay-ui:message key="USERDOCUMENTS_CREATEDBY" /></th>				
				<th><liferay-ui:message key="USERDOCUMENTS_MODIFIEDBY" /></th>					
				<th><center><liferay-ui:message key="SELECT_ALL" /><br/><%=checkBox1%></center></th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="7" class="dataTables_empty">
					Loading data from server
				</td>
			</tr>
		</tbody>
	</table>
</fieldset>	
</form>
