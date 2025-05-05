<%@ include file="../init.jsp" %>
<%

	String configKey=ParamUtil.getString(request, "configKey");
	String tagaction=ParamUtil.getString(request, "tagaction");
	actionURL.setParameter("CMD","deleteSubscriberTag");
	actionURL.setParameter("ENTITY",SystemConfigurations.class.getName());
	actionURL.setParameter("tagaction",tagaction);
%>
<link href="<%=ctxPath %>/html/clusterstatus/bootstrap.css?t=<%=new Date() %>" rel="stylesheet">
<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('delete-subscribertags-form', false, true);
	});
	function onSuccessExecute(data){		
		parent.oTableSubscriberTags.draw(false);
	}
</script>
<div class="container-fluid">
<form id="delete-subscribertags-form" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<h4 class="alepo-card-header generic-text-color px-3">Are you sure you want to delete this tag?</h4>
	<div class="alepo-card-body">
		<div class="alert alert-danger">
			Are you sure you want to delete this tag? <%if(tagaction.equalsIgnoreCase("disassociate")){%> This will also dissociate the tag from the customers.<%}%>	
		</div>
		<div class="row pt-2">
			<div class="col-md-6 px-0  pb-2" >
				<div class="row px-0">
					<div class="col-4"><label><liferay-ui:message key="subscribertags_configValue"/></label>							
					</div>
					<div class="col-8">
						<input type="hidden" name="<portlet:namespace/>subSystemIndex" value="1"/>
						<input type="hidden" name="<portlet:namespace/>configGroup" value="SubscriberTags"/>
						<input type="hidden" name="<portlet:namespace/>valueType" value="text"/>
						<input type="hidden" name="<portlet:namespace/>disabled" value="true"/>
						<input type="hidden" name="<portlet:namespace/>configKey" id="configKey" value="<%=configKey %>"/>
						<label><%=configKey %></label>
					</div>
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label>	<liferay-ui:message key="COMMENTS"/><font color="red">*</font></label>
				</div>
				<div class="row">
					<textarea name="<portlet:namespace/>operationComment" class="required" ></textarea>
				</div>
			</div>
		</div>
		<div class="actions alepo-card-footer">
			<button type="submit" class="save-button"><i class="fa-solid fa-trash btn-icon"></i><liferay-ui:message key="DELETE_BUTTON"/>
			</button>
			<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
			</button>
		</div>
	</div>
</form>
</div>