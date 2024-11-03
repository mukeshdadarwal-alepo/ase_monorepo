<%@page import="com.alepo.se.config.management.intf.CMConstants"%>
<%@ include file="../init.jsp"%>
<%
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest); 
	httpRequest = PortalUtil.getOriginalServletRequest(httpRequest);
	PortletDisplay portletDislay = themeDisplay.getPortletDisplay();
	//String portletId = portletDislay.getId();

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
	showlogs.setWindowState(LiferayWindowState.POP_UP);	
	showlogs.setParameter("CMD", "showlogfolder");
	showlogs.setParameter("mvcPath", "/nodetypes/showlogfolder.jsp");
	showlogs.setParameter("nodeId", request.getParameter("nodeId"));	
	showlogs.setParameter("recId",""+recId);
	
	PortletURL showFile = renderResponse.createRenderURL();
	/*if(request.getParameter("global").equals("1")){
		showFile.setWindowState(LiferayWindowState.POP_UP);
	}
	else{
		showFile.setWindowState(LiferayWindowState.POP_UP);	
	}*/
	showFile.setWindowState(LiferayWindowState.POP_UP);	
	showFile.setParameter("CMD", "showlog");	
	showFile.setParameter("mvcPath", "/nodetypes/showlog.jsp");	
	showFile.setParameter("nodeId", request.getParameter("nodeId"));	
	showFile.setParameter("recId",""+recId);
	showFile.setParameter("directoryname",""+dir);
	showFile.setParameter("global", request.getParameter("global"));
	//showFile.setParameter("isFromtraceLog",GetterUtil.getString(request.getParameter("IsTraceLog"));

	PortletURL viewtraceLogs = renderResponse.createRenderURL();
	//viewtraceLogs.setParameter("CMD", "traceLogs");
	viewtraceLogs.setWindowState(LiferayWindowState.POP_UP);
	viewtraceLogs.setParameter("CMD", "showTracelogs");
	viewtraceLogs.setParameter("mvcPath", "/nodetypes/showTracelogs.jsp");
	viewtraceLogs.setParameter("recId",""+recId);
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
	<input type="button" id="back-button" class='btn btn-outline-primary btn-sm' onclick="return loadContents('<%=viewtraceLogs%>')" value="Back"/>
</div>
<%  } else { %>
<div style="float:right">
	<input type="button" id="back-button" class='btn btn-outline-primary btn-sm' onclick="return loadContents('<%=showlogs%>')" value="Back To Log Folder"/>
</div>
<% } %>  
<div style="clear:both"></div>
<br />
<div id="customstatusdiv" style="display:none"></div>

<div style="float:left;padding:6px;">	
	<input type="text" name="searchterm" /> 
	<button type="button" id="searchBut" class='btn btn-outline-primary btn-sm'>
		<i class="fa-solid fa-magnifying-glass btn-icon"></i><liferay-ui:message key="SEARCH"/>
	</button>
	<button type="button" id="resetBut" class='btn btn-outline-primary btn-sm'>
		<i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
	</button>
	<button type="button" id="refreshBut" class='btn btn-outline-primary btn-sm' onclick="return loadContents('<%=showFile%>&IsTraceLog=1&filePath=<%=filePath%>')">
		<i class="fa-solid  fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="REFRESH"/>
	</button>

</div>
<div style="float:right;padding:6px;">		
	
	<button type="button" id="add-button1" class="toppage btn btn-outline-primary btn-sm">
		<i class="fa-solid fa-angle-double-up btn-outline-icon"></i><liferay-ui:message key="FIRST"/>
	</button>
	<button type="button" id="previous-button" class="prevpage btn btn-outline-primary btn-sm">
		<i class="fa-solid fa-angle-left btn-outline-icon"></i><liferay-ui:message key="PREVIOUS"/>
	</button>
	<button type="button" id="next-button" class="nextpage btn btn-outline-primary btn-sm">
		<i class="fa-solid fa-angle-right btn-outline-icon"></i><liferay-ui:message key="NEXT"/>
	</button>
	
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
	background: url('/o/alepo-theme/images/ase/Next.png') no-repeat
		scroll 5px 50% transparent;
	padding-left: 25px;
}
#previous-button {
	background: url('/o/alepo-theme/images/ase/Previous.png') no-repeat scroll
		5px 50% transparent;
	padding-left: 25px;
}

</style>