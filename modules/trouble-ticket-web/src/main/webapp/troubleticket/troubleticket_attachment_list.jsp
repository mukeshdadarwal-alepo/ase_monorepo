<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.alepo.product.ase.model.InventoryType"%>
<%@page import="com.alepo.product.ase.common.utils.LiferayExtensionHelper"%>
<%@ include	file="../init.jsp"%>
<%
    String strutsPath = "/ase/troubleticket_action";
    actionURL.setParameter("struts_action", strutsPath);
    actionURL.setParameter("CMD", "deleteAttachment");
	actionURL.setParameter("ENTITY", TicketAttachments.class.getName());
	String checkBox1 = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
	String ticketIndex = request.getParameter("recId");
	
	ResourceURL downloadURL = renderResponse.createResourceURL();
	downloadURL.setParameter("struts_action", strutsPath);
	downloadURL.setParameter("CMD", "downloadFile");
	
	ResourceURL queryURL = renderResponse.createResourceURL();
	queryURL.setParameter("struts_action", strutsPath);
	queryURL.setParameter("queryId", "ticket.attachments");
	queryURL.setParameter("appFilter", "table.ticketattachments.ticketIndex:" + ParamUtil.getString(request, "recId"));
	queryURL.setParameter("BLOCK_MODE", "true");
	
	renderURL.setParameter("struts_action", strutsPath);
	renderURL.setParameter("CMD", "edit");
	renderURL.setParameter("ENTITY", UserDocuments.class.getName());
	renderURL.setWindowState(LiferayWindowState.POP_UP);
	
	boolean isAffiliateloggedIn = LiferayExtensionHelper.getLoggedInAffiliateIndex()>0?true:false;
	 
	
%>

<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%><script type="text/javascript">
	var oTableAttachments;
	function viewAttachments(){
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bCsv = true;
		TableToolsInit.oFeatures.bXls = false;
		oTableAttachments = jQuery('#alepo-attachments-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"bRetrieve":true,
			"sAjaxSource": '<%=queryURL%>',
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				aoData.push();
				jQuery.getJSON( sSource, aoData, function (json) {
					$('.delete-button').css('display', 'none'); 
					fnCallback(json)
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"bFilter": true,
			"aaSorting": [[ 2, "desc" ]],
			"aoColumnDefs": [
								{"sName" : "details" ,"bVisible": true,  "bSortable": false, 
									"fnRender": function ( oObj ) {											
										return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="attachmentDetails(this)">';
									}, "sClass": "table_colapse", "aTargets": [0]
								},
								{"sName" : "table.ticketattachments.attachmentIndex","bVisible": false, "bSortable": false, "aTargets": [1]},
								{"sName" : "[d]table.ticketattachments.createdDate","bVisible": true,"aTargets": [2],
									"fnRender": function ( oObj ) {
										return toDateTimeFormat(oObj.aData[2]);
									}
								},
								{"sName" : "table.ticketattachments.description","bVisible": false,"aTargets": [3]},	
								{"sName" : "table.ticketattachments.filename","bVisible": true,"aTargets": [4]},
								{"sName" : "table.ticketattachments.contentLength","bVisible": true,"aTargets": [5],
									  "fnRender": function ( oObj ) {
  						 				return  (oObj.aData[5]/1024).toFixed(2);
 									}  
 								},
								{"sName" : "table.ticketattachments.createdby","bVisible": true,"aTargets": [6]},
								{"sName" : "action","bVisible": true,"aTargets": [7], "bSortable": false,
									  "fnRender": function ( oObj ) {
	          						 		return  '<a href="#" onclick="return downloadFile(\''+oObj.aData[1]+'\')"><liferay-ui:message key="DOWNLOAD" /></a>';
	         							}  
								 },
								 {"sName" : "checkBox","bVisible": true , "bSortable": false, "aTargets": [8],
									 "fnRender": function ( oObj ) {
          						 		return '<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[1] + '"' + ' onClick="checkAllRev();" />';
         							}
				                }	
				     		]
		});
	}

	function attachmentDetails(obj){
		var nTr = obj.parentNode.parentNode;
       if ( obj.src.match('minus') )
       {
           /* This row is already open - close it */
           obj.src = "/wintersky-theme/images/ase/plus.png";
           oTableAttachments.fnClose( nTr );
       }
       else
       {
           obj.src = "/wintersky-theme/images/ase/minus.png";
           var aData = oTableAttachments.fnGetData( nTr );	
           var sOut = '<table cellpadding="5" cellspacing="0" border="0" style="padding-left:50px;">';
   	    	sOut += '<tr><td><liferay-ui:message key="DESCRIPTION" />: </td><td>'+aData[3]+'</td></tr>';
   	    	sOut += '</table>';			
           oTableAttachments.fnOpen( nTr, sOut, 'details' );		   
       }
	}
		
	function downloadFile(fileIndex){
		window.open('<%=downloadURL%>&attachmentIndex='+fileIndex);
		return false;
	}
</script>
<style>
.response {
	font-size: 12px;
}
</style>
<form id="alepo-troubleticketattachment-list">
<fieldset>
	<legend>
		<liferay-ui:message key="TICKET_ATTACHMENT" />
	</legend>
		<div class="actions">
			<%
			long troubleTicketPlidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticket_WAR_troubleticket5231");
			%>
			<input class="add-button" type="Button" value="<liferay-ui:message key="ADD_ATTACHMENTS"/>" onclick="addAttachments('<%=troubleTicketPlidVal%>')" />
			<%if(!isAffiliateloggedIn){%>
			<input class="delete-button" type="Button" value="<liferay-ui:message key="DELETE_ATTACHMENTS"/>" onClick="javascript: confirmAndDeleteMultiple('<%=actionURL.toString()%>',oTableAttachments)" />
			<%}%>
		</div>
		<br/>
		<table id="alepo-attachments-table" class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th></th>
				<th><liferay-ui:message key="TICKET_ATTACHMENT_INDEX" /></th>
				<th><liferay-ui:message key="TT_CREATE_DATE" /></th>
				<th><liferay-ui:message key="DESCRIPTION" /></th>
				<th><liferay-ui:message key="FILE_NAME" /></th>
				<th><liferay-ui:message key="FILE_SIZE" /></th>								
				<th><liferay-ui:message key="TT_CREATED_BY" /></th>	
				<th><liferay-ui:message key="ACTION" /></th>					
				<th><liferay-ui:message key="SELECT_ALL" /><br/><%=checkBox1%></th>				
			</tr>
		</thead>
		<tbody>
			<tr>
				<td colspan="9" class="dataTables_empty">
					Loading data from server
				</td>
			</tr>
		</tbody>
	</table>
</fieldset>	
</form>