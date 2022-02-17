<%@page import="com.alepo.product.factory.CMProcessingFactory"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.helpers.SVNHelper"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.alepo.product.ase.service.ConfFilePathLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ConfFilePath"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@page import="com.alepo.product.ase.service.ConfNodeLocalServiceUtil"%>

<%@ include file="../init.jsp"%>
<%
 	int recId = Integer.parseInt(request.getParameter("recId"));
	ConfFilePath record = ConfFilePathLocalServiceUtil.getConfFilePath(recId);	

 
	//added ajax specific code
	String strutsActionPath = "/ase/confmanage_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("CMD", "showconfig");
	actionURL.setParameter("recId",request.getParameter("recId"));
	actionURL.setParameter("nodeId",GetterUtil.getString(request.getParameter("nodeId")));	
	actionURL.setParameter("global",request.getParameter("global"));	
	actionURL.setParameter("nodeTypeId", GetterUtil.getString(request.getParameter("nodeTypeId")));	
	
	//added ajax specific code
	actionURL2.setParameter("struts_action", strutsActionPath);
	//actionURL.setParameter("CMD", "process");
	actionURL2.setParameter("CMD", "saveconfig");
	actionURL2.setParameter("recId",request.getParameter("recId"));
	actionURL2.setParameter("nodeId",request.getParameter("nodeId"));	
	
	boolean isMaster = true;
	if(request.getParameter("global")!=null && request.getParameter("global").equals("1") ){
		DynamicQuery query = DynamicQueryFactoryUtil.forClass(ConfNode.class).add(PropertyFactoryUtil.forName("nodeType").eq(record.getNodeType()));
		List ls = ConfNodeLocalServiceUtil.dynamicQuery(query);
		 if(ls.size() > 0){
		     isMaster = true;
		 }else{
		     isMaster = false;
		 }
	}
	
	PortletURL showsvnlogs = renderResponse.createRenderURL();
	showsvnlogs.setWindowState(LiferayWindowState.POP_UP);
	showsvnlogs.setParameter("CMD", "showsvnlogs");
	showsvnlogs.setParameter("struts_action", "/ase/nodetypes_action");
	showsvnlogs.setParameter("conffile",""+ record.getRecId());
	
 %>	
 

<div>
	<span class="portlet-title"><label><liferay-ui:message key="NODETYPES_CONF_FILE" /></label><%= record.getPathName()%></span>
	<p style="padding-top: 10px"><label><liferay-ui:message key="NODETYPES_FILE_PATH" /></label><%= record.getPath()%></p>
	<p style="padding-top: 10px;display:none" id="nodeInfo"></p>
</div>
<br />
<% if(isMaster){ %> 
<div id="customstatusdiv" style="display:none"></div>
<form id="node-fm" name="<portlet:namespace/>fm" action="<%= actionURL2 %>" method="POST">
<div style="background:#FFF;border:#ddd 1px solid"><textarea id="configfield" style="height:370px;width:660px;border:#666 1px solid" name="<portlet:namespace/>configFile"></textarea>
</div>
<br/><br/>
<label><liferay-ui:message key="NODETYPES_CHANGE_DESC" /><font color="red">*</font></label>

<textarea maxlength="250" style="height:40px;width:660px;border:#666 1px solid" name="<portlet:namespace/>comments" class="required"></textarea>

	<br/>	<br/>
	<input type="hidden" id="recid" name="<portlet:namespace/>recId" value="<%=record.getRecId() %>" />
	<% if(request.getParameter("global").equals("1")){ %>
	<input type="hidden" name="<portlet:namespace/>nodeTypeId" value="<%=request.getParameter("nodeTypeId") %>" />
	<input id="save-button" style="display:none" type="submit" onclick="loadContentsInTextArea()" value="Update On Cluster" />
	<% }else{ %>
	<input type="hidden" name="<portlet:namespace/>nodeId" value="<%=request.getParameter("nodeId") %>" />	
	<input id="save-button" type="submit" style="display:none" onclick="loadContentsInTextArea()"  value="Update On Node" />
	<% } %>
	<input type="hidden" name="<portlet:namespace/>global" value="<%=request.getParameter("global") %>" />
	<input id="reset-button" type="reset" value="Reload from Server" onClick="return loadLog()">		
	<% if(SVNHelper.getInstance().isSvnEnabled()){%>
	<input id="save-button" type="button" value="View Change Details" onClick="return showsvnlogs();">	
	<%} %>
	
</form>
<script>
function loadContentsInTextArea(){
		$('#configfield').val(editor.getValue());
		
}
function showsvnlogs(){
	popup('SVN logs for <%=record.getPathName()%>','<%=showsvnlogs%>');
}
var currentPage = 1;
var editor ;
	jQuery(document).ready(function(){		
		
		 editor = CodeMirror.fromTextArea(document.getElementById("configfield"), {
				lineNumbers: true,
				matchBrackets: true,
				mode: "<%=CMProcessingFactory.getInstance().getFileMode(record.getPath())%>"
				});  
		
		
		loadLog();
		$('#node-fm').ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){		
				if($('#node-fm').valid()){
					$('[type=submit]').hide();
					$.blockUI({ message: '<h3><img src="/wintersky-theme/javascript/ase/html/images/wait30trans.gif" /> Saving Configuration, Please Wait ...</h3>' });
					return true;
				}
				return false;
			}, 
		    success:  function(data) {		    	
				 $.unblockUI();	
				 
		    	if(data.statusCode == 0){	    			
		    		$("#customstatusdiv").html('<span class="response portlet-msg-success"> '+ data.statusText +' </span>').css('display','block').fadeOut(10000);
		    	}
		    	else{
		    		$("#customstatusdiv").before().html('<span class="response portlet-msg-error"> '+ data.statusText +' </span>').css('display','block').fadeOut(10000);
		    	}
		    	$("[name=<portlet:namespace/>comments]").val("");
		    	$('.response').fadeOut(10000);
		    	$('[type=submit]').show()
			},
			error: function(data)
			{
				 $.unblockUI();	
				$('[type=submit]').show();
				$("#customstatusdiv").html('<span class="response portlet-msg-error"> CM Server not responding, please verify services.  </span>').css('display','block').fadeOut(10000);
			}
		});		
	});	
	function loadLog(){	
		$('[type=submit]').hide();
		$('#nodeInfo').hide();		
		editor.setValue("Reloading File, Please Wait...");;	
		$.ajax({
			  type: "POST",
			  url: "<%=actionURL%>",
			  dataType: "json",
			  data:{"page":currentPage},
			  success:function(json){			
				if(json.statusCode === "1"){						
					editor.setValue(json.contents);;
					jQuery("#nodeInfo").val("Configuration File Loaded From :"+json.nodeInfo);
					$('[type=submit]').show();
					
				}else if(json.statusCode === "0"){					
					editor.setValue(json.statusMessage);;					
				}else{
					editor.setValue(json.statusMessage);
				}	
				
			  }
			
		});
	}	
</script>
<% }else{%>
	<br /></br >
	<h4><font color="red">No Node Added Under This Cluster, Please Add Some!!!</font></h4>
<% } %>