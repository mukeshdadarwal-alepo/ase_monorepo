<%@page import="com.alepo.product.ase.service.LogPathLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.LogPath"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.intf.CMConstants"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.alepo.product.ase.model.TraceConfigurations"%>
<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>
<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.theme.PortletDisplay"%>
<%@page import="java.lang.String"%>
<%
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest); 
	httpRequest = PortalUtil.getOriginalServletRequest(httpRequest);
	PortletDisplay portletDislay = themeDisplay.getPortletDisplay();
	String portletId = portletDislay.getId();

	long plid1 = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), portletId);
 	long recId = GetterUtil.getLong(request.getParameter("recId"));
	LogPath record = LogPathLocalServiceUtil.getLogPath(recId);	
/* 	int nodeId = Integer.parseInt(request.getParameter("nodeId"));
	ConfNode node = ConfNodeLocalServiceUtil.getConfNode(nodeId);	
 */
 	String filePath = GetterUtil.getString(request.getParameter("filePath"));
 	String isFromtraceLog = GetterUtil.getString(request.getParameter("IsTraceLog"));
 	String isGlobal = GetterUtil.getString(request.getParameter("global"));
 	String dir=request.getParameter("directoryname");
 	//out.print("value of global is"+isGlobal);
 	String filename = filePath.substring(filePath.indexOf("/")+1);
	//added ajax specific code
	String strutsActionPath = "/ase/confmanage_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("CMD", "showlogs");
	actionURL.setParameter("recId",request.getParameter("recId"));
	actionURL.setParameter("nodeId",request.getParameter("nodeId"));	
	actionURL.setParameter("filePath", filePath);
	
	PortletURL showlogs = renderResponse.createRenderURL();
	showlogs.setWindowState(LiferayWindowState.EXCLUSIVE);	
	showlogs.setParameter("CMD", "showlogfolder");	
	showlogs.setParameter("nodeId", request.getParameter("nodeId"));	
	showlogs.setParameter("recId",""+recId);
	
	PortletURL showFile = renderResponse.createRenderURL();
	/*if(request.getParameter("global").equals("1")){
		showFile.setWindowState(LiferayWindowState.POP_UP);
	}
	else{
		showFile.setWindowState(LiferayWindowState.EXCLUSIVE);	
	}*/
	showFile.setWindowState(LiferayWindowState.EXCLUSIVE);	
	showFile.setParameter("CMD", "showlog");	
	showFile.setParameter("nodeId", request.getParameter("nodeId"));	
	showFile.setParameter("recId",""+recId);
	showFile.setParameter("directoryname",""+dir);
	showFile.setParameter("global", request.getParameter("global"));
	
	//showFile.setParameter("isFromtraceLog",GetterUtil.getString(request.getParameter("IsTraceLog"));
	

	PortletURL viewtraceLogs = PortletURLFactoryUtil.create(httpRequest ,portletId, plid1 ,PortletRequest.RENDER_PHASE);
	//viewtraceLogs.setParameter("CMD", "traceLogs");
	viewtraceLogs.setParameter("CMD", "showTracelogs");
	viewtraceLogs.setParameter("recId",""+recId);
	viewtraceLogs.setParameter("p_p_state","exclusive");
	viewtraceLogs.setWindowState(LiferayWindowState.EXCLUSIVE);	
	viewtraceLogs.setParameter("ENTITY", TraceConfigurations.class.getName());
	viewtraceLogs.setParameter("nodeId", request.getParameter("nodeId"));
	viewtraceLogs.setParameter("nodeType", request.getParameter("nodeId"));
	
	//out.print(request.getParameter("global"));
	if (!(StringUtils.isBlank(isFromtraceLog)) && Integer.parseInt(isFromtraceLog)==1) {
		viewtraceLogs.setParameter("traceInstace", request.getParameter("directoryname"));
	}	
	viewtraceLogs.setParameter("global",isGlobal);
	
 %>	
<div style="float:left">
	<span class="portlet-title"><label><liferay-ui:message key="NODETYPES_LOG" /></label><%= record.getPathName()%></span>
	<p style="padding-top: 10px"><label><liferay-ui:message key="NODETYPES_FILE_NAME" /></label><%= filename%></p>
</div>
<%if (request.getParameter("global").equals("1")){%>
		<div></div>
<% } else if (!(StringUtils.isBlank(isFromtraceLog)) && Integer.parseInt(isFromtraceLog)==1 ) { %>
<div style="float:right">
	<input type="button" id="back-button" onclick="return loadContents('<%=viewtraceLogs%>')" value="Back"/>
</div>
<%  } else { %>
<div style="float:right">
	<input type="button" id="back-button" onclick="return loadContents('<%=showlogs%>')" value="Back To Log Folder"/>
</div>

<% } %>  
<div style="clear:both"></div>
<br />
<div id="customstatusdiv" style="display:none"></div>

<div style="float:left;padding:6px;">	
	<input type="text" name="searchterm" /> 
	<input type="button" id="searchBut" value="Search"/>
	<input type="button" id="resetBut" value="Reset"/>
	<input type="button" id="refreshBut" value="Refresh"   onclick="return loadContents('<%=showFile%>&IsTraceLog=1&filePath=<%=filePath%>')" />

</div>
<div style="float:right;padding:6px;">		
	
	<input type="button"  id="add-button" class="toppage" value="First Page"/ >
	<input type="button" id="previous-button"  class="prevpage"  value="Previous" />
	<input type="button" id="next-button" class="nextpage" value="Next" />
	
</div>
<div style="clear:both"></div>

<div id="logfilecontents" style="height:500px;overflow:auto;border:#666 1px solid"></div>

<script>
var currentPage = 0;
var bytesperpage = <%=CMConstants.BYTES_PER_PAGE%>;
	jQuery(document).ready(function(){
		jQuery(".prevpage").click(function(){		
			currentPage = currentPage + (bytesperpage*2);	
			if(currentPage < 0) currentPage = 0;				
			loadLog();			
			return false;
		});			
		jQuery(".nextpage").click(function(){
			loadLog();
			return false;
		});	
		jQuery(".toppage").click(function(){			
			currentPage =0;
			jQuery(".prevpage").hide();
			jQuery(".nextpage").hide();
			jQuery(".toppage").hide();
			loadLog();
			return false;
		});	
		
		jQuery("#resetBut").click(function(){
			jQuery("input[name=searchterm]").val("");
			 var bodyText = jQuery("#logfilecontents").html();
			bodyText = resetHighlight(bodyText);
			jQuery("#logfilecontents").html(bodyText);
		});
		jQuery("#searchBut").click(function(){
				var searchText = jQuery("input[name=searchterm]").val();
				if(searchText ==="")return false;
				
				  var bodyText = jQuery("#logfilecontents").html();				 
				  bodyText = doHighlight(bodyText, searchText);				 
				  jQuery("#logfilecontents").html(bodyText);
		});
		jQuery(".prevpage").hide();
		jQuery(".nextpage").hide();
		jQuery(".toppage").hide();
		loadLog();
	});	
	function loadLog(){	
		jQuery("#logfilecontents").html(jQuery("#loadingDiv").html());
		$.ajax({
			  type: "POST",
			  url: "<%=actionURL%>",
			  dataType: "json",
			  data:{"page":currentPage},
			  success:function(json){
				if(json.statusCode === "1"){
					jQuery("#logfilecontents").html(json.contents);
					currentPage = Number(json.currentPosition);									
					var endOfFile = json.endOfFile;								
					if(currentPage > 0  ){
						jQuery(".nextpage").show();
						jQuery(".toppage").show();
					}
											
					if(Number(endOfFile) - (currentPage+Number(bytesperpage)) > 0){
						jQuery(".prevpage").show();						
					}else{
						jQuery(".prevpage").hide();						
					}
										
				}else if(json.statusCode === "2"){
					jQuery("#logfilecontents").html("End Of File Contents");
					jQuery(".nextpage").hide();
				}else{				
					jQuery("#logfilecontents").html(json.statusText);
				}		  
			  }
		});
	}

</script>
<style>
#next-button {
	background: url('/wintersky-theme/images/ase/Next.png') no-repeat
		scroll 5px 50% transparent;
	padding-left: 25px;
}
#previous-button {
	background: url('/wintersky-theme/images/ase/Previous.png') no-repeat scroll
		5px 50% transparent;
	padding-left: 25px;
}

</style>