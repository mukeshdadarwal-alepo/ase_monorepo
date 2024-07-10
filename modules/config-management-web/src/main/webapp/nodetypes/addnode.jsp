<%@ include file="../init.jsp"%>
<%
	
	//added ajax specific code
	String strutsActionPath = "/ase/confmanage_action";
	actionURL.setParameter("mvcPath", "/nodetypes/addnode.jsp");
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("ENTITY", ConfNode.class.getName());
	actionURL.setParameter("generatePrimaryKey", "true");	
	
	String cloning = GetterUtil.getString(request.getParameter("clone"));
	
	ConfNode record = ConfNodeLocalServiceUtil.createConfNode(0);
	ConfNode cloneNode = null;
	if(!cloning.equals("1")){	
		if(request.getParameter("recId")!=null){
			int recId = Integer.parseInt(request.getParameter("recId"));
			record = ConfNodeLocalServiceUtil.getConfNode(recId);
			actionURL.setParameter("CMD", "editnode");	
		}else{
			actionURL.setParameter("CMD", "processnode");	
		}
	}else{
	    int recId = Integer.parseInt(request.getParameter("recId"));
	    cloneNode = ConfNodeLocalServiceUtil.getConfNode(recId);
	    actionURL.setParameter("CMD", "cloneNode");	
	}
	DynamicQuery query = ConfNodeLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("isMaster").eq(1)).add(PropertyFactoryUtil.forName("nodeType").eq(GetterUtil.getLong(request.getParameter("nodeType")))).add(PropertyFactoryUtil.forName("recId").ne(record.getRecId()));
	List ls = ConfNodeLocalServiceUtil.dynamicQuery(query);
	
	
%>	

<script type="text/javascript">
	// Ajax function for duplicacy check
	
	jQuery(document).ready(function() {		
		makeAjaxSubmit('node-fm',true,true);		
	});	
	function onSuccessExecute(data){
		oTableNodeList.draw(true);
	 }
	
</script> 

<div class="container-fluid">
<form id="node-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
	<div class="row px-4 taglib-search-iterator">
		<%
			if(cloning.equals("1")){	
		%>	<div class="row pb-2">
				<div style="border:#333 1px dotted;padding:5px;margin-bottom:5px;">
				<div style="font-weight:bold;color:green;padding-bottom:5px;"><label><liferay-ui:message key="NODETYPES_CLONING_HOST" /></label> <%=cloneNode.getHost() %></div>
				<div style="padding-bottom:5px;">Cloning operation synchronizes the operation and configuration files from selected node.</div>
			</div>
			<input type="hidden" name="<portlet:namespace/>cloneNodeId" value="<%=cloneNode.getRecId() %>" />
			</div>
		<%
			}	
		%>	
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label><liferay-ui:message key="NODETYPES_HOST_IDENTIFIER" /> <font color="red">*</font></label>
			</div>
			<div class="row">
				<input type="text" name="<portlet:namespace/>host" value ="<%=record.getHost() %>" size="40" class="required">
			</div>
		</div>
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label><liferay-ui:message key="NODETYPES_HOST_ADDRESS" /><font color="red">*</font></label> 
			</div>
			<div class="row">
				<input type="text" name="<portlet:namespace/>hostAddress" value ="<%=record.getHostAddress() %>" size="40" class="required">
			</div>
		</div>
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label><liferay-ui:message key="NODETYPES_JMX_URL" /> <font color="red">*</font></label>
			</div>
			<div class="row">
				<input type="text" name="<portlet:namespace/>jmxUri" value ="<%=record.getJmxUri() %>" size="60"  class="required">
			</div>
		</div>
		<div class="col-sm-6 pb-2">
			<div class="row">
				<label>Is Master</label>
				<% if(ls.size() > 0){
					ConfNode node = (ConfNode)ls.get(0);
				 %>
					<span><%=node.getHost() %> Is Marked As Master Node, Mark No To Make This Node As Master Node.</span>
					<input type="hidden" name="<portlet:namespace/>isMaster" value ="0" />
				<% }else{ %>
				<input type="radio" name="<portlet:namespace/>isMaster" value ="1" <% if(record.getIsMaster()==1) {%>checked<%} %>> Yes  &nbsp;&nbsp;
				<input type="radio" name="<portlet:namespace/>isMaster" value ="0" <% if(record.getIsMaster()==0) {%>checked<%} %>>  No
				<% } %> 
			</div>
		</div>
		<div class="col-sm-6 pb-2" style="display:none">
			<div class="row">
				<label>Administration Port<font color="red">*</font></label>
			</div>
			<div class="row">
				<input type="text" name="<portlet:namespace/>port" class="required digits" value ="<%=record.getPort()%>">
			</div>
		</div>
	</div>
	<div class="actions alepo-card-footer pt-3 mr-0 pr-0">
		<button id="save-button" type="submit"><i class="fa-solid fa-floppy-disk btn-icon"></i> <alepo-core:message key="SAVE" />
		</button>
		<button id="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><alepo-core:message key="RESET" />
		</button>
		<button id="cancel-button" type="button" onclick="javascript:  Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><alepo-core:message key="CANCEL" />
		</button>
		<input type="hidden" id="recid" name="<portlet:namespace/>recId" value="<%=record.getRecId() %>" />
		<input type="hidden" name="<portlet:namespace/>nodeType" value="<%=request.getParameter("nodeType") %>" />
	</div>
</form>
</div>