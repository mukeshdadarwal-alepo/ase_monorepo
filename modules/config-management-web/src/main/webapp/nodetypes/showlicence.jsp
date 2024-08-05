<%@ include file="../init.jsp"%>

<%
PortletURL nodeUrl = renderResponse.createRenderURL();
nodeUrl.setParameter("p_p_state","pop_up");
nodeUrl.setParameter("CMD", "nodeview");
nodeUrl.setParameter("mvcPath", "/nodetypes/nodeview.jsp");
nodeUrl.setParameter("nodeId",""+request.getParameter("nodeType"));

String strutsPath = "/ase/confmanage_action"; 
actionURL.setParameter("struts_action", strutsPath); 
actionURL.setParameter("CMD", "importlicence"); 
actionURL.setParameter("nodeType", request.getParameter("nodeType")); 
//actionURL.setParameter("ENTITY", ConfigurationNodes.class.getName());

String licenceInfo = CMProcessingFactory.getInstance().getLincenceInfo(GetterUtil.getLong(request.getParameter("nodeType")));

PortletURL licenceUrl = renderResponse.createRenderURL();
licenceUrl.setWindowState(LiferayWindowState.POP_UP);
licenceUrl.setParameter("CMD", "showlicence");
licenceUrl.setParameter("mvcPath", "/nodetypes/showlicence.jsp");
licenceUrl.setParameter("nodeType", request.getParameter("nodeType"));

%>
<script>
	jQuery(document).ready(function() {
		$('#importlicence_fm').ajaxForm({
		dataType:'json',
			beforeSubmit: function(){
				if($('#importlicence_fm').valid()){
					$.blockUI({ message: '<h3><img src="<%=ctxPath%>/images/wait30trans.gif" /> Processing...</h3>' }); 
					return true;
				}
				return false;
			}, 
		    success:    function(data) { 
		    	$.unblockUI();
			    if(isSucceeded(data.statusCode)){						
						$("#sessionstatusdiv").html("<span class='response portlet-msg-success'>"+data.statusText+"</span>").css("display","block").fadeOut(10000);	
						loadContents('<%=licenceUrl%>');	
						$('#importlicence_fm').resetForm();
									
				}else{
						$("#sessionstatusdiv").html("<span class='response portlet-msg-error'>"+data.statusText+"</span>").css("display","block").fadeOut(10000);
				}
			}
		})
		
		
});	
</script>
<input style="margin:0 0 5px" type="button" value="Back To Node View" onClick="return loadContents('<%=nodeUrl%>')" id="back-button" />
<form id="importlicence_fm" name="<portlet:namespace/>importlicence_fm" action="<%= actionURL %>" method="POST" enctype="multipart/form-data">
<fieldset>
	<legend><label><liferay-ui:message key="NODETYPES_IMPORT_LICENSE" /></label></legend>
	<table class="form-table-nostyle" width="66%" >
		<tr>
			<td ><label><liferay-ui:message key="NODETYPES_IMPORT_LICENSE" /></label> <font color="red">*</font></td>
			<td>
			<input type="file" name="<portlet:namespace/>dataFile" value="Upload" class=" dataInputFile required" style="display:none;" id="uploadFile"  size="35" />
		     <button type ="button" class="btn btn-primary chooseButton required" onclick="$('#uploadFile').click();" name="<portlet:namespace/>dataFile"><i class="fa-solid fa-file btn-icon"></i><liferay-ui:message key="CHOOSE_FILE" /></button>
             <span class="file-name pt-1" id="fileName"><liferay-ui:message key="NO_FILE_CHOSEN" /></span>
			</td>
		</tr>
	</table>
	<br/>
	<table class="form-table-nostyle" width="150">
		<tr>
			<td><button id="save-button" type="submit"><i class="fa-solid fa-file-import btn-icon"></i> <alepo-core:message key="IMPORT" />
			</button></td>
			<td><button id="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><alepo-core:message key="RESET" />
			</button>
			</td>
		</tr>
	</table>
</fieldset>

<fieldset>
	<legend><label><liferay-ui:message key="NODETYPES_LICENSE_INFO" /></label></legend>
	<table class="taglib-search-iterator">	
	<tbody>
		<%
		if(licenceInfo!=null){
		%>
			<%=licenceInfo %>	
		<% }else{%>
			<tr>
			<td>
			<font color="red">Error in reading license information.</font>
			</td></tr>
		<% } %>
		
	
	</tbody></table>
	
</fieldset>
</form>

<script>
jQuery(document).ready(function(){
	createAccordian();
});

</script>