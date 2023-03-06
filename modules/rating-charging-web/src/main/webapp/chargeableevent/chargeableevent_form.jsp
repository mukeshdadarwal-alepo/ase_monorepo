<%@ include file="../init.jsp"%>

<%@page import="java.util.Date"%>

<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>

<%@page import="com.alepo.se.crm.rc.service.ChargeableEventLocalServiceUtil"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>
<%@page import="com.alepo.se.crm.rc.model.ChargeableEvent"%>
<%@page import="com.alepo.se.workflow.utils.AjaxHelper"%>
<jsp:directive.page import= "com.liferay.portal.kernel.util.GetterUtil"/>
<%@include file="chargeableevent.js.jsp"%>

<%
	PortletURL createURL = renderResponse.createActionURL();
	createURL.setParameter("ENTITY", ChargeableEvent.class.getName());
	createURL.setParameter("CMD", "processRequestType");
	createURL.setParameter("struts_action","/ase/chargeableevent_action");
	createURL.setParameter("generatePrimaryKey", String.valueOf(true));

	renderURL.setParameter("struts_action", "/ase/chargeableevent_action");
	
	
	PortletURL reLaodURL = renderResponse.createRenderURL();
	reLaodURL.setParameter("struts_action","/ase/chargeableevent_action");
	reLaodURL.setWindowState(WindowState.NORMAL);
	reLaodURL.setParameter("CMD","form");
	reLaodURL.setParameter("formName", "chargeableEventForm");
	
	Long chargeableEventIndex = GetterUtil.getLong(request.getParameter("recId"));
	ChargeableEvent objChargeableEvent = null;	
	objChargeableEvent = ChargeableEventLocalServiceUtil.createChargeableEvent(chargeableEventIndex);
	
	request.setAttribute("objChargeableEvent",objChargeableEvent);

%>
<fieldset>
	<legend><liferay-ui:message key="CHARGEABLEEVENT_CONFIGURATION" /></legend>
	<form id="alepo-chargeableevent-fm" name="<portlet:namespace/>fm" action="<%=createURL%>" method="POST" onsuccess="reLoadForm">
		<input type="hidden" id="formName" value="chargeableEventForm"/>
		<table class="taglib-search-iterator" width="90%">
			<alepo-core:tr valign="top">
				<alepo-core:td width="50%">
					<table>
						<alepo-core:tr dependson="eventName">
							<alepo-core:td width="29%">
								<label><liferay-ui:message key="CHARGEABLEEVENT_NAME" /><font color="red">*</font></label>
							</alepo-core:td>
							<alepo-core:td>
								<input type="text" id="eventName" name="<portlet:namespace/>eventName" maxlength="56" size="60" class="required"  />
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="eventDescription">
							<alepo-core:td>
								<label><liferay-ui:message key="CHARGEABLEEVENT_DESCRIPTION" /><font color="red">*</font></label>
							</alepo-core:td>
							<alepo-core:td>
								<textarea name="<portlet:namespace/>eventDescription" style=" height: 80px;" maxlength="256" class="required"></textarea>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="chargingEventLabel">
							<alepo-core:td width="10%">
								<label><liferay-ui:message key="CHARGEABLEEVENT_CHARGINGEVENTLABEL" /><font color="red">*</font></label>
							</alepo-core:td>
							<alepo-core:td width="90%" align="left">
								<input type="text" id="chargingEventLabel" class="required" name="<portlet:namespace/>chargingEventLabel"  maxlength="256" size="60" class="" />
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="priority">
							<alepo-core:td>
								<label><liferay-ui:message key="CHARGEABLEEVENT_PRIORITY" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<input type="hidden" name="<portlet:namespace/>priority" maxlength="56" size="25" id="priority" value="<%=ChargeableEventLocalServiceUtil.getChargeableEventsCount() + 1%>" />
								<%=ChargeableEventLocalServiceUtil.getChargeableEventsCount() + 1%>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td></alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
				<alepo-core:td>
					<table>
						<alepo-core:tr dependson="isActive">
							<alepo-core:td>
								<label><liferay-ui:message key="CHARGEABLEEVENT_ISACTIVE" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:check  id="isActive" dependson="isActive"  checked="${objChargeableEvent.isActive eq true}" name="isActive" />
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="applicationInterface">
							<alepo-core:td>
								<label><liferay-ui:message key="CHARGEABLEEVENT_APPLICATIONINTERFACE" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<select id="applicationInterfacelist" name="<portlet:namespace/>applicationInterface" class="">
								<%	Map<String, String> interfaceValues = ConfUtil.getInstance().getKeyValues("[ApplicationInterface]", "admin.conf");
									for (Object key : interfaceValues.keySet().toArray()) 
									{
										if(key.equals("4") || key.equals("5")) {
								%>
											<option <%=(key.equals("4"))?"selected":"" %> value="<%=key.toString()%>"><%=interfaceValues.get((String) key)%></option>
								<%		}
									} %>
								</select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="service">
							<alepo-core:td>
								<label><liferay-ui:message key="CHARGEABLEEVENT_SERVICE" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<select id="service" name="<portlet:namespace/>service" onchange="hideDestinationCategory('service', 'dc')" class="service">
									<option value="">--Select--</option>
								</select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr style="display: none;" id="hideMsgType" dependson="messageType">
							<alepo-core:td>
								<label><liferay-ui:message key="CHARGEABLEEVENT_MESSAGETYPE" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<select id="messageType" name="<portlet:namespace/>messageType">
									<option value="0">--Select--</option>
								</select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr style="display: none;" id="hideMsgClass" dependson="messageClass">
							<alepo-core:td>
								<label><liferay-ui:message key="CHARGEABLEEVENT_MESSAGECLASS" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<select id="messageClass" name="<portlet:namespace/>messageClass">
									<option value="0">--Select--</option>
								</select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr style="display: none;" id="hideDirection" dependson="direction">
							<alepo-core:td >
								<label><liferay-ui:message key="CHARGEABLEEVENT_DIRECTION" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<select id="direction" name="<portlet:namespace/>direction">
									<option value="0">--Select--</option>
								</select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr class="dc" dependson="destCategory">
							<alepo-core:td>
								<label><liferay-ui:message key="CHARGEABLEEVENT_DESTCATEGORY" /></label>
							</alepo-core:td>
							<alepo-core:td >
								<select id="destCategory" name="<portlet:namespace/>destCategory">
									<option value="0">--Select--</option>
								</select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="subscriberLocation">
							<alepo-core:td>
								<label><liferay-ui:message key="CHARGEABLEEVENT_SUBSCRIBERLOCATION" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<select id="subscriberLocation" name="<portlet:namespace/>subscriberLocation">
									<option value="0">--Select--</option>
								</select>
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<table class="taglib-search-iterator" width="90%">
 			<alepo-core:tr valign="top">
				<alepo-core:td width="100%" colspan="4">
					<c:import url="/html/avplistutil/avplist_gen.jsp" context="/rating-charging-5.2.3.1" />
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="view-edit-script">
				<alepo-core:td width="100%" colspan="5" align="right">
					<br/>
					<input type="hidden" value="" id="generatedScript" name="<portlet:namespace/>generatedRequestScript" />
					<input style="margin: -20px 0 10px 0;" id="view-edit-script-button" type="button" class="" value="<liferay-ui:message key='VIEW_EDIT_SCRIPT'/>" />
					<br />
				</alepo-core:td>	
			</alepo-core:tr>
		</table>
		<br />
		<hr>
		<br />
		<input type="hidden" name="<portlet:namespace/>command" value="1" />
		<input type="hidden" name="createdBy" value="<%=user.getUserId() %>" />
		<input type="hidden" name="lastUpdatedBy" />
		<input type="hidden" name="requestLuaUpdatedby" />
		<input type="hidden" name="<portlet:namespace/>createdOn"  value="<%= AjaxHelper.formatDate(new Date()) %>" />
		<input type="hidden" name="<portlet:namespace/>lastUpdatedOn" />
		<input type="hidden" name="<portlet:namespace/>requestLuaUpdatedOn" />
		<input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="eventName" />
		<input type="hidden" id="modifiedScript" name="<portlet:namespace/>modifiedRequestScript"/>
		<input type="hidden" id="modifiedScriptUpdated" name="modifiedScriptUpdated" value="0"/>	
		<input type="hidden" id="generatedScriptUpdated" name="generatedScriptUpdated" value="0"/>
		
		<div class="actions">
			<alepo-core:submit languageKey="SAVE" id="save-button" onclick="preSubmitActions()" dependson="save"></alepo-core:submit>
			<input id="reset-button" type="button" value="<liferay-ui:message key="RESET" />" onclick="resetForm('alepo-chargeableevent-fm');" />
			<input id="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onClick="location.href='<%=renderURL.toString()%>'">
			<input style="display:none" id="reLoad" type="button" value="<liferay-ui:message key="RELOAD" />" onclick="location.href='<%=reLaodURL.toString()%>'">
		</div>
	</form>
</fieldset>
<div style="display:none">
<div id="dialog" title="<liferay-ui:message key="VIEW_EDIT_SCRIPT"/>">	
	 <script type="text/javascript">
		$(function() 
		{
			$( "#tabs" ).tabs();
		});
	</script>
	<div id="tabs" style="width: 491px; height: 336px;">
		<ul class="tabs-select">
			<li><a href="#tabs-1">Generated Script</a></li>
			<li><a href="#tabs-2">Modified Script</a></li>
		</ul>
		<div id="tabs-1" style="clear: both;">
			<textarea id="policyGeneratedScriptTextArea" readonly name="policyGeneratedScriptTextArea" cols="5" rows="2" style="width: 250px; height: 200px;" class="focus" value=""></textarea>
		</div>
		<div id="tabs-2" style="clear: both;">
			<textarea id="policyModifiedScriptTextArea" name="policyModifiedScriptTextArea" cols="5" rows="2" style="width: 450px; height: 200px;" class="focus" value=""></textarea>	
		</div>
		&nbsp;&nbsp;&nbsp;
		<input type="button" class="update-button"  style="float : left;" id="update-button-script" value="<liferay-ui:message key="UPDATE"/>"/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		<input type="button" onclick="return closeDialog(this)" value="Cancel" id="cancel-button" style="float : left;"/>
	</div>
	
</div>
</div>
<script type="text/javascript">

	function reLoadForm(){
		$("#reLoad").trigger('click');
	}
	
	function setAVPLIST()
	{
		$("#avpvendor option[value='Gx_3GPP']").remove();
		$("#avpvendor option[value='Gx_Cisco']").remove();
		$('select#direction').empty().append('<option value="0">--Select--</option>');
		$('select#destCategory').empty().append('<option value="0">--Select--</option>');
		$('select#subscriberLocation').empty().append('<option value="0">--Select--</option>');
		$('select#messageType').empty().append('<option value="0">--Select--</option>');
		$('select#messageClass').empty().append('<option value="0">--Select--</option>');
		
		if($('#applicationInterfacelist').val() == 4)
		{
			$('.command').attr('style','');
			$('select#service').empty();
			$('#hideDirection').show();
			$('select#service').append(gppServiceOption);
			$('select#destCategory').append(categoryOption);
			$('select#subscriberLocation').append(locationOption);
			$('select#requestListSelect').show();
			$('#requestListSelectValue').show();
			$('#addToList').show();
		}
		else if($('#applicationInterfacelist').val() == 5)
		{
			$('.command').attr('style','display:none;');
			$('select#service').empty();
			$('select#service').append(textServiceOption);
			$('select#destCategory').append(categoryOption);
			$('select#subscriberLocation').append(locationOption);
			$('#hideDirection').hide();
			$('select#requestListSelect').hide();
			$('#requestListSelectValue').hide();
			$('#addToList').hide();
			$('#hideMsgType').hide();
			$('#hideMsgClass').hide();
			$('select#avpvendor').empty().append('<option value="0"></option>');
			loadVendorAttributes('Gx_3GPP');
		}
		else 
		{
			$('select#service').empty().append('<option value="0">--Select--</option>');
			$('select#avpvendor').empty().append('<option value="Gx_3GPP">Gx_3GPP</option>');
			$('select#avpvendor').append('<option value="Gx_Cisco">Gx_Cisco</option>');
			$('select#avpvendor').append('<option value="Gy_3GPP">Gy_3GPP</option>');
			$('select#requestListSelect').hide();
			$('#requestListSelectValue').hide();
			$('#addToList').hide();
			//loadVendorAttributes('Gx_3GPP');
		}
		loadVendorAttributes($("#avpvendor :selected").text());
	}
		
		
	function serviceOnLoad()
	{
		if($('#applicationInterfacelist').val() == 5)
		{
			$('#hideDirection').hide();
			$('select#requestListSelect').hide();
			$('#requestListSelectValue').hide();
			$('#addToList').hide();
			$('#hideMsgType').hide();
			$('#hideMsgClass').hide();
		}
		else if(($('#service').val()==1|| $('#service').val()==2) && $('#applicationInterfacelist').val()==4 ){
			$('#hideDirection').attr('style','');
			$('#hideMsgType').attr('style','display:none;');
			$('#hideMsgClass').attr('style','display:none;');
			$('select#direction').empty();
			$('select#destCategory').empty();
			$('select#subscriberLocation').empty();
			$('select#direction').append(directionOption);
		}
		else if($('#service').val()==3 && $('#applicationInterfacelist').val()==4){
			$('select#requestListSelect').show();
			$('#requestListSelectValue').show();
			$('#addToList').show();
			$('#hideDirection').hide();
			$('#hideMsgType').show();
			$('#hideMsgClass').show();
			$('select#messageType').empty();
			$('select#messageClass').empty();					
			$('select#messageClass').append(mmsClassOption);
			$('select#messageType').append(mmsTypeOption);
		}
		else if($('#service').val()==4 && $('#applicationInterfacelist').val()==4){
			$('select#requestListSelect').show();
			$('#requestListSelectValue').show();
			$('#addToList').show();
			$('#hideDirection').hide();
			$('#hideMsgClass').hide();
			$('#hideMsgType').show();
			$('select#messageType').empty();				
			$('select#messageType').append(sms_msgTypeOption);
		}
		else if(($('#service').val()==5|| $('#service').val()==6) && $('#applicationInterfacelist').val()==4){
			$('#hideDirection').hide();
			$('#hideMsgType').hide();
			$('#hideMsgClass').hide();
			$('select#requestListSelect').show();
			$('#requestListSelectValue').show();
			$('#addToList').show();
			$('select#destCategory').empty();
			$('select#subscriberLocation').empty();
		}
		$('select#destCategory').empty();
		$('select#subscriberLocation').empty();
		$('select#destCategory').append(categoryOption);
		$('select#subscriberLocation').append(locationOption);
	}
		
	setAVPLIST();
	serviceOnLoad();

	$('#applicationInterfacelist').change(function (){
		setAVPLIST();
	});
	
	$('#service').change(function (){
		serviceOnLoad();
	});
	
	jQuery(document).ready(function()
	{	
		$("#attributeListField").removeAttr("name");
		$("#attributeListField").attr("name","<portlet:namespace/>configuredRequest");
		makeAjaxSubmit('alepo-chargeableevent-fm', true, true);
		
		$(".tabs-select li a").click(function(){
			setTimeout(reloadEditors,100);	
		});
		
		$( "#dialog" ).dialog({
			autoOpen: false,
        	show: "blind",
        	hide: "explode",
       		width:700,
			height:470,
        	resizable:false,
        	modal: true            
        });
       	
		editor = CodeMirror.fromTextArea(document.getElementById("policyGeneratedScriptTextArea"), {
			matchBrackets: true,
			tabMode: "indent",
			lineNumbers: true,
			theme: "neat",
			mode: "text/x-lua"
		});
		
		editorModifiedScript= CodeMirror.fromTextArea(document.getElementById("policyModifiedScriptTextArea"), {
			matchBrackets: true,
			tabMode: "indent",
			lineNumbers: true,
			theme: "neat",
			mode: "text/x-lua"
		});
	});
		
	$("#view-edit-script-button").click(function (){
		editor.setValue($('#generatedScript').val());
		editorModifiedScript.setValue($('#modifiedScript').val());
		$( "#dialog" ).dialog( "open" );				
		editor.refresh();
		editorModifiedScript.refresh();
	});
	
	$('#update-button-script').click(function() {	
		setRuleLastUpdatedOnBy();
		setModifiedScriptUpdatedOn();
		$('#generatedScript').val(editor.getValue());
		$('#modifiedScript').val(editorModifiedScript.getValue());	
		Liferay.Popup.close(this);
	});
</script>
<style type="text/css">
	.CodeMirror {
		overflow-y: auto;
		width: 670px;  
		line-height: 1em;
		font-family: monospace;
		_position: relative;
		border: 1px solid #909090; 
		background:#FFF;
	}	
	select {
		width: 150px;
		padding: 5px;
		line-height: 1;
		border: 1px solid #909090;
		border-radius: 0;
		height: 25px;
		-webkit-appearance: none;
	}
</style>