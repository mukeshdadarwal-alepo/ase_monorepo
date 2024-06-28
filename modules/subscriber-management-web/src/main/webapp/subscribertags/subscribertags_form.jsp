<%@ include file="../init.jsp" %>
<%
	actionURL.setParameter("CMD","addSystemConfiguration");
	actionURL.setParameter("generatePrimaryKey","false");
	actionURL.setParameter("ENTITY",SystemConfigurations.class.getName());
%>
<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('add-subscribertagsform', false, true);
		
		jQuery.validator.addMethod("configKey", function(value, element,regex) {			
			return this.optional(element) || (value.indexOf(',')<0); 
		}, "<br>Comma Not Allowed In A Tag");		
		jQuery.validator.addClassRules("configKey", {
			configKey: true
		});
		
		
		$('#configKey').change(function(){
			$('#configValue').val(this.value);
		});
	});
	function onSuccessExecute(data){		
		parent.oTableSubscriberTags.draw(false);
	}
</script>
<div class="card">
<form id="add-subscribertagsform" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<h4 class="alepo-card-header generic-text-color"><liferay-ui:message key="subscribertags_configValue"/></h4>
	<div class="alepo-card-body">
		<div class="row px-4 taglib-search-iterator">
			<div class="col-md-6 pb-2" >
				<div class="row"><label>	<liferay-ui:message key="subscribertags_configValue"/><font color="red">*</font></label>							
				</div>
				<div class="row">
					<input type="hidden" name="<portlet:namespace/>subSystemIndex" value="1"/>
					<input type="hidden" name="<portlet:namespace/>configGroup" value="SubscriberTags"/>
					<input type="hidden" name="<portlet:namespace/>valueType" value="text"/>
					<input type="hidden" name="<portlet:namespace/>disabled" value="false"/>
					<input type="hidden" name="<portlet:namespace/>configValue" id="configValue" value=""/>
					<input type="text" name="<portlet:namespace/>configKey" id="configKey" value="" class="configKey required" maxchars="75"/>
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label>	<liferay-ui:message key="CONGURATION_DESCRIPTION"/></label>
				</div>
				<div class="row">
					<textarea name="<portlet:namespace/>description"></textarea>
				</div>
			</div>
		</div>
		<div class="actions alepo-card-footer p-3 mx-2">
			<button type="submit" class="save-button"><i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="SAVE_BUTTON"/>
			</button>
			<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
			</button>
		</div>
	</div>
</form>
</div>
