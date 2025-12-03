<%@ include file="../init.jsp" %>


<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/codemirror.js"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/formatting.js"></script>
<link href="<%=ctxPath%>/css/codemirror.css?21221222" rel="stylesheet">
<%
	Map<String,String> importTemplates = ConfUtil.getInstance().getKeyValues("ImportTemplates","");
	String operationName = ParamUtil.getString(request,"templateName",StringUtils.EMPTY);
%>
<style>
.CodeMirror {
    border: 1px solid #eee;
    height: auto;
	width:800px;
	background:#FFF;
}
.CodeMirror-scroll {
  overflow-y: hidden;
  overflow-x: auto;
}
.CodeMirror-lines pre:first-child{
	color:red !important;
	font-weight:bold;	
}
.CodeMirror-lines pre{
	font-size:12px;
}
.CodeMirror-lines pre:nth-child(even){color: green;}
.CodeMirror-lines pre:nth-child(odd){color: #000;}
</style>

	<div>
		<% if(importTemplates!=null && importTemplates.containsKey(operationName)){ %>
			<div style="border:#ddd 1px solid">
				<textarea style="width:600px;height:400px" id="templateText"><%=importTemplates.get(operationName) %></textarea>
			</div>
			 <script>
			    var editor = CodeMirror.fromTextArea(document.getElementById("templateText"), {
			       mode: "markdown",
					lineWrapping: true,
				  lineNumbers: true,
			      mode: "markdown",			      
				  foldGutter: true,
				gutters: ["CodeMirror-linenumbers", "CodeMirror-foldgutter"]
			    });
			  </script>
		<% }else{ %>
			<span class="response portlet-msg-error"> <liferay-ui:message key="BATCHIMPORT_TEMPLATENOTDEFINED"/> </span>
		<% } %>	
	</div>
	

	<button type="button" class="cancel-button mt-2 mr-2 float-right" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/></button>