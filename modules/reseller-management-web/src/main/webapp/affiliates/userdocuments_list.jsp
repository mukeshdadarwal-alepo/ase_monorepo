




<%@ include	file="../init.jsp"%>

<%
    
    actionURL2.setParameter("CMD", "delete");
	actionURL2.setParameter("ENTITY", UserDocuments.class.getName());
	
    actionURL.setParameter("CMD", "delete");
	actionURL.setParameter("ENTITY", UserDocuments.class.getName());
	String checkBox1 = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
	
	String userIndex = request.getParameter("recId");
	
	ResourceURL downloadURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	downloadURL.setParameter("mvcPath", ""); //TODO :Check and add for mvcPath
	downloadURL.setParameter("CMD", "downloadFile");
	
	renderURL.setParameter("mvcPath", "/affiliates/userdocuments_edit.jsp");
	renderURL.setParameter("CMD", "edit");
	renderURL.setParameter("ENTITY", UserDocuments.class.getName());
	renderURL.setWindowState(LiferayWindowState.POP_UP);
%>
<script type="text/javascript">
	var oTableAffiliateDocument;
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
		

		oTableAffiliateDocument = jQuery('#alepo-userdocument-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var search = getSearchCriteria('searchAffiliateDocument');				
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
							showSearch('#searchAffiliateDocument','#alepo-userdocument-list');
						}
						else{
							hideSearch('#searchAffiliateDocument','#alepo-userdocument-list');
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
	          						 		return '<liferay-ui:message key="AFFILIATE_NAME" /> : '+row[1];
	         							}
									  },
								 {"sName" : "details",  "bSortable": false, 
										"fnRender": function ( oObj ) {											
											return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="details(this,'+row[0]+')">';
										}, "sClass": "table_colapse","bSortable": false, "aTargets": [2]
								},
								{"sName" : "table.t1.documentType","aTargets": [3],
										"fnRender": function ( oObj ) {
	          						 		return  '<a href="#" onclick="return createRenderUrl(\''+row[0]+'\')">'+row[3]+'</a>';
	         						}
								},
								{"sName" : "table.t1.document","aTargets": [4],
										"fnRender": function ( oObj ) {
	          						 		return  '<a href="#" onclick="return createRenderUrl(\''+row[0]+'\')">'+row[4]+'</a>';
	         							}
								},								 
								{"sName" : "table.t1.verificationStatus","bVisible": true,"aTargets": [5]},
								{"sName" : "table.t1.verifiedBy","bVisible": true,"aTargets": [6],
								  "fnRender": function ( oObj ) {
          						 		if(row[5]=="Verified"){
          						 			return row[6];
          						 		}else{
          						 		  	return '';
          						 		}
         							}
								},
								{"sName" : "table.t1.verifiedBy link","bVisible": true,"aTargets": [7],
									  "fnRender": function ( oObj ) {
	          						 		return  '<a href="#" onclick="return downloadFile(\''+row[0]+'\')">Download Doc</a>';
	         							}  
								},
								{"sName" : "table.t1.subscriberindex","bVisible": false,"aTargets": [8]},
								{"sName" : "table.t1.description","bVisible": false,"aTargets": [9]},	
								{"sName" : "[d]table.t1.createdDate","bVisible": false,"aTargets": [10],
									"fnRender": function ( oObj ) {
		                				return toDateTimeFormat(row[10]);
									}
								},
								{"sName" : "[d]table.t1.lastModifiedDate","bVisible": false,"aTargets": [11],
									"fnRender": function ( oObj ) {
		                				return toDateTimeFormat(row[11]);
									}
								},
								{"sName" : "table.t1.createdBy","bVisible": false,"aTargets": [12]},
								{"sName" : "table.t1.lastUpdatedBy","bVisible": false,"aTargets": [13]},	
								{"sName" : "checkBox" , "bSortable": false, "aTargets": [14],
									 "fnRender": function ( oObj ) {
          						 		return '<center>&nbsp;&nbsp;<input type="checkbox" name="deleteItem"' +  ' value="'+ row[0] + '"' + ' onClick="checkAllRev();" /></center>';
         							}
				                }	
				     		]
		}).rowGrouping({	
			iGroupingColumnIndex: 1,
			bExpandableGrouping:true
			});
			
			
			

	});
	function onSuccessExecute(data){		
		oTableAffiliateDocument.draw(true);	
		$('#reload-account-summary').click();		
	}
	
	
	function details(obj,documentIndex,description){
		var nTr = obj.parentNode.parentNode;
       if ( obj.src.match('minus') )
       {
           /* This row is already open - close it */
           obj.src = "/wintersky-theme/images/ase/plus.png";
           oTableAffiliateDocument.fnClose( nTr );
           var aData = oTableAffiliateDocument.fnGetData( nTr );
       }
       else
       {
           obj.src = "/wintersky-theme/images/ase/minus.png";
           var aData = oTableAffiliateDocument.fnGetData( nTr );			
           oTableAffiliateDocument.fnOpen( nTr, getTable(aData), 'details' );		   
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



         <div class="card">
<form id="alepo-userdocument-list">
<div class="alepo-card-header generic-text-color">
		<liferay-ui:message key="USERDOCUMENTS_LIST" />
	</div>
<div class="alepo-card-body">
	<input class="search-button" type="button" value="<liferay-ui:message key="SHOW_FILTERS"/>" onClick="toggleSearch('#searchAffiliateDocument','#alepo-userdocument-list');" />
	<alepo-core:span dependson="deletecheckbox">
	<input   class="delete-button" type="Button" style="display: none;"	value="<liferay-ui:message key="USERDOCUMENTS_DELETE"/>" onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL2.toString()%>', oTableAffiliateDocument,'','','json');" />	 
	</alepo-core:span>		
	<br/><br/>
		<div id="alepo-userdocument-table" class="display row px-4">
		<div class="col-md-6 pb-2 portlet-section-header results-header">
				<div class="row"><liferay-ui:message key="USERDOCUMENTS_INDEX" /></div>
				<div class="row"><liferay-ui:message key="USERDOCUMENTS_USERID" /></div>				
				<div class="row"></div>
				<div class="row"><liferay-ui:message key="USERDOCUMENTS_DOCUMENTTYPE" /></div>
				<div class="row"><liferay-ui:message key="USERDOCUMENTS_DOCUMENT" /></div>
				<div class="row"><liferay-ui:message key="USERDOCUMENTS_VERIFICATIONSTATUS" /></div>
				<div class="row"><liferay-ui:message key="USERDOCUMENTS_VERIFIEDBY" /></div>
				<div class="row"><liferay-ui:message key="USERDOCUMENTS_ACTIONLINK" /></div>								
				<div class="row"><liferay-ui:message key="USERDOCUMENTS_USERINDEX" /></div>	
				<div class="row"><liferay-ui:message key="USERDOCUMENTS_DESCRIPTION" /></div>					
				<div class="row"><liferay-ui:message key="USERDOCUMENTS_CREATEDDATE" /></div>				
				<div class="row"><liferay-ui:message key="USERDOCUMENTS_MODIFIEDDATE" /></div>				
				<div class="row"><liferay-ui:message key="USERDOCUMENTS_CREATEDBY" /></div>				
				<div class="row"><liferay-ui:message key="USERDOCUMENTS_MODIFIEDBY" /></div>					
				<div class="row"><center><liferay-ui:message key="SELECT_ALL" /><br/><%=checkBox1%></center></div>
		</div>
		<div class="col-md-6 pb-2">
				<div colspan="7" class="dataTables_empty row">
					Loading data from server
				</div>
		</div>
	</div>
</div>
<div class="actions alepo-card-footer p-3 mx-2"></div>
</form>
</div>