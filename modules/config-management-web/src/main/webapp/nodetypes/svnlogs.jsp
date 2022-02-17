<%@page import="javax.portlet.ActionRequest"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.helpers.SVNHelper"%>
<%@page import="com.alepo.product.ase.service.ConfFilePathLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfFilePath"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page
	import="com.alepo.product.ase.service.ConfNodeTypeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNodeType"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@ include file="../init.jsp"%>


<%
	long time = System.currentTimeMillis();
 	int recId = Integer.parseInt(request.getParameter("conffile"));
	ConfFilePath record = ConfFilePathLocalServiceUtil.getConfFilePath(recId);	

		//actionURL.setParameter("CMD", "process");
	PortletURL actionURL3 =renderResponse.createActionURL();
	actionURL3.setParameter("struts_action", "/ase/confmanage_action"); 
	actionURL3.setParameter("CMD", "getsvnfile"); 
	actionURL3.setParameter("ENTITY", ConfNode.class.getName());
	actionURL3.setParameter("filePathId",""+record.getRecId());
	
	List<Map<String,String>> historyData = SVNHelper.getInstance().getFileHistory(record);
 %>
 <script>
	jQuery(document).ready(function() {
		oTableImportTemplates = jQuery('#versioninfo-table').dataTable({
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]],
			"iDisplayLength": 10,
			"sPaginationType": "full_numbers",
			"sDom": 'flCrRtip'
		});
		
		$( "#dialog<%=time %>" ).dialog({
            autoOpen: false,
            show: "blind",
            hide: "explode",
            height:600,
            width:700,
            resizable:false,
            modal: true            
            
        });
	});
</script>
<div id="loadstatus"></div>
<div style="width:800px">
<fieldset>
	<legend><liferay-ui:message key="NODETYPES_SVN_HISTORY" /> <%=record.getPathName() %></legend>
 <table
		id="versioninfo-table"
		class="display">
		<thead>
			<tr class="portlet-section-header results-header">
				<th><liferay-ui:message key="NODETYPES_REV" /></th>
				<th><liferay-ui:message key="NODETYPES_AUTHOR" /></th>
				<th><liferay-ui:message key="NODETYPES_MESSAGE" /></th>
				<th><liferay-ui:message key="NODETYPES_DATE" /></th>
				<th><liferay-ui:message key="NODETYPES_VIEW" /></th>
				<th><liferay-ui:message key="NODETYPES_LOAD_CONSOLE" /></th>
			</tr>
		</thead>
		<tbody>
			
			<% for(Map<String,String>data : historyData){ %>
			<tr>
					<td><%=GetterUtil.getString(data.get("revision")) %></td>	
					<td><%=GetterUtil.getString(data.get("author")) %></td>	
					<td><%=GetterUtil.getString(data.get("message")) %></td>	
					<td><%=GetterUtil.getString(data.get("date")) %></td>					
					<td><a href="#" onclick="return showFileData('<%=GetterUtil.getString(data.get("revision")) %>','<%=record.getRecId()%>')"><liferay-ui:message key="NODETYPES_VIEW_CONTENTS" /></a></td>	
					<td><a href="#" onclick="return loadFileData('<%=GetterUtil.getString(data.get("revision")) %>','<%=record.getRecId()%>')"><liferay-ui:message key="NODETYPES_LOAD_TO_CONSOLE" /></a></td>	
				</tr>	
				<%} %>
			
		</tbody>
	</table>
	</fieldset>
	</div>
	
	<script>
		function showFileData(revision, fileId){
			getFileData(revision, fileId,false);
			return false;
		}
		function loadFileData(revision, fileId){
			getFileData(revision, fileId,true);
			return false;
		}
		function getFileData(revision, fileId, loadInConsole){
			$.post('<%=actionURL3%>',{"revision":revision},function(pdata){
				var data = $.parseJSON(pdata);
				if(data.contents !=null){
					if(!loadInConsole){
						$("#nfcontents<%=time %>").val((data.contents));
						$( "#dialog<%=time %>" ).dialog( "open" );			
					}else{
						editor.setValue(data.contents);
						$("#loadstatus").before().html('<span class="response portlet-msg-success"> (Revision :'+revision+') contents loaded into console. close dialog to update content on node/file</span>').css('display','block').fadeOut(10000);
					}
					}else{
						alert("Error while fetching contents ");
				}
			});
		}
		function closeDialog(elem){
			$( "#dialog<%=time%>" ).dialog( "close" );
		}
	</script>
	
<div id="dialog<%=time %>" title="SVN Contents">	
    <textarea id="nfcontents<%=time %>" style="height:510px;width:680px;" readonly="readonly"></textarea>
   <p style="text-align:right;width:680px;padding-top:10px;"> <input type="button" onclick="return closeDialog(this)" value="Close" id="cancel-button" /></p>
</div>