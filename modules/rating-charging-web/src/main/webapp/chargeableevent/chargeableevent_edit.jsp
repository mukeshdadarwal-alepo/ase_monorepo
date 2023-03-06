<%@ include file="../init.jsp"%>
<jsp:directive.page isELIgnored="false"/>
<%@page import="java.util.Date"%>

<%@page import="org.apache.commons.lang.StringEscapeUtils"%>

<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>

<%@page import="com.alepo.se.crm.rc.service.ChargeableEventLocalServiceUtil"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>
<%@page import="com.alepo.se.crm.rc.model.ChargeableEvent"%>
<%@page import="com.alepo.se.workflow.utils.AjaxHelper"%>
<%@page import="com.alepo.se.workflow.utils.UIHelper"%>

<%@include file="chargeableevent.js.jsp"%>


<%
	String chargeableEventIndex = request.getParameter("recId");
	ChargeableEvent objChargeableEvent = null;
	if (chargeableEventIndex != null)
    {
       objChargeableEvent = ChargeableEventLocalServiceUtil.getChargeableEvent(new Long(chargeableEventIndex));
    }
    else
    {
    	objChargeableEvent = ChargeableEventLocalServiceUtil.getChargeableEvent(0L);
    }
	
	PortletURL createURL = renderResponse.createActionURL();
	createURL.setParameter("ENTITY", ChargeableEvent.class.getName());
	createURL.setParameter("CMD", "updateRequestType");
	createURL.setParameter("struts_action", "/ase/chargeableevent_action");

	renderURL.setParameter("struts_action","/ase/chargeableevent_action");
	request.setAttribute("objChargeableEvent",objChargeableEvent);
%>
<fieldset>
	<legend><liferay-ui:message key="CHARGEABLEEVENT_CONFIGURATION" /></legend>
	<form id="alepo-chargeableevent-fm" name="<portlet:namespace/>fm" action="<%=createURL%>" method="POST">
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
								<input type="text" id="requestName" name="<portlet:namespace/>eventName" readonly="readonly" class="required" maxlength="56" size="25" value="<%= UIHelper.getValue(objChargeableEvent,"eventName") %>"/>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="eventDescription">
							<alepo-core:td>
								<label><liferay-ui:message key="CHARGEABLEEVENT_DESCRIPTION" /><font color="red">*</font></label>
							</alepo-core:td>
							<alepo-core:td>
								<textarea name="<portlet:namespace/>eventDescription" style=" height: 80px;" class="required" ><%= objChargeableEvent.getEventDescription() %></textarea>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="chargingEventLabel">
							<alepo-core:td width="10%">
								<label><liferay-ui:message key="CHARGEABLEEVENT_CHARGINGEVENTLABEL" /><font color="red">*</font></label>
							</alepo-core:td>
							<alepo-core:td width="90%" align="left">
								<input type="text" id="chargingEventLabel" name="<portlet:namespace/>chargingEventLabel" size="60"
									value="<%= objChargeableEvent.getChargingEventLabel() %>" class="required"/>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="priority">
							<alepo-core:td>
								<label><liferay-ui:message key="CHARGEABLEEVENT_PRIORITY" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<input type="hidden" name="<portlet:namespace/>priority" maxlength="56" size="25" value="<%=objChargeableEvent.getPriority()%>" />
								<label style="float: left"><%=objChargeableEvent.getPriority()%></label>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td></alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td></alepo-core:td>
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
								<alepo-core:check  id="isActive" dependson="isActive"  checked="${objChargeableEvent.isActive}" name="isActive" />
							</alepo-core:td>
						</alepo-core:tr>	
						<alepo-core:tr dependson="applicationInterface">
							<alepo-core:td>
								<label><liferay-ui:message key="CHARGEABLEEVENT_APPLICATIONINTERFACE" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<select id="applicationInterfacelist" name="<portlet:namespace/>applicationInterface" class="" >
								<%	Map<String, String> interfaceValues = ConfUtil.getInstance().getKeyValues("[ApplicationInterface]", "admin.conf");
										for (Object key : interfaceValues.keySet().toArray()) {
											if(key.equals("4") || key.equals("5")) {
								%>
												<option <%= objChargeableEvent.getApplicationInterface()==(new Integer(key.toString()))?"selected":"" %> 
												value="<%=key.toString()%>"><%=interfaceValues.get((String) key)%></option>
								<%			}
										} %>
								</select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="service">
							<alepo-core:td>
								<label><liferay-ui:message key="CHARGEABLEEVENT_SERVICE" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<select id="service" name="<portlet:namespace/>service" onchange="hideDestinationCategoryEdit('service1', 'dc1')" class="service1" >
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
							<alepo-core:td>
								<label><liferay-ui:message key="CHARGEABLEEVENT_DIRECTION" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<select id="direction" name="<portlet:namespace/>direction">
									<option value="0">--Select--</option>
								</select>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr class="dc1" dependson="destCategory">
							<alepo-core:td>
								<label>
									<liferay-ui:message key="CHARGEABLEEVENT_DESTCATEGORY" />
								</label>
							</alepo-core:td>
							<alepo-core:td>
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
						<alepo-core:tr>
							<alepo-core:td></alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td></alepo-core:td>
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
				<alepo-core:td width="100%" colspan="2" align="right">
					<br/>
					<input type="hidden" value="<%=StringEscapeUtils.escapeHtml(objChargeableEvent.getGeneratedRequestScript()) %>" id="generatedScript"
						name="<portlet:namespace/>generatedRequestScript" />
					<input style="margin: -20px 0 10px 0;" id="view-edit-script-button" type="button" value="<liferay-ui:message key='VIEW_EDIT_SCRIPT'/>" />
					<br/>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<table class="taglib-search-iterator" width="90%">
		</table>
		<br />
		<hr>
		<br />
		<input type="hidden" name="<portlet:namespace/>command" value="1" />
		<div class="actions">
			<input id="save-button" type="submit" value="<liferay-ui:message key="UPDATE" />" />
			<input id="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onClick="location.href='<%=renderURL.toString()%>'">
			<input type="hidden" name="createdBy" value="<%=user.getUserId() %>" />
			<input type="hidden" name="lastUpdatedBy" />
			<input type="hidden" name="requestLuaUpdatedby" />
			<input type="hidden" name="<portlet:namespace/>lastUpdatedOn" />
			<input type="hidden" name="<portlet:namespace/>requestLuaUpdatedOn" />
			<input type="hidden" name="<portlet:namespace/>CreatedOn" value="<%=AjaxHelper.parseDate(UIHelper.getValue(objChargeableEvent,"createdOn")) %>" />
			<input type="hidden" name="<portlet:namespace/>chargeableEventIndex" value="<%= objChargeableEvent.getChargeableEventIndex() %>" />
			<input type="hidden" id="modifiedScript" value="<%=StringEscapeUtils.escapeHtml(objChargeableEvent.getModifiedRequestScript()) %>" name="<portlet:namespace/>modifiedRequestScript" />
			<input type="hidden" id="modifiedScriptUpdated" name="modifiedScriptUpdated" value="0"/>	
			<input type="hidden" id="generatedScriptUpdated" name="generatedScriptUpdated" value="0"/>	
			<input type="hidden" id="userID" name="userID" value="<%=user.getUserId() %>"/>	
		</div>
	</form>
</fieldset>
<div style="display:none">
	<div id="dialog" title="<liferay-ui:message key="VIEW_EDIT_SCRIPT"/>">	
		 <script>
			$(function() {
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
		</div>
	 	<div>
			<table>
				<alepo-core:tr>
					<alepo-core:td>
						<input type="button" class="update-button" id="update-button-script" onclick="preSubmitActions()" value="<liferay-ui:message key="UPDATE"/>" dependson="update-button-script"/>
					</alepo-core:td>
					<alepo-core:td  align="left">
						<input type="button" onclick="return closeDialog(this)" value="Cancel" id="cancel-button"/>
					</alepo-core:td>
				</alepo-core:tr>
			</table>
	    </div>
	</div>
</div>

<script type="text/javascript">


	jQuery(document).ready(function() 
	{ 		
		$("#attributeListField").removeAttr("name");
		$("#attributeListField").attr("name","<portlet:namespace/>configuredRequest");
		$("[name=<portlet:namespace/>configuredRequest]").val('<%=StringEscapeUtils.escapeJavaScript(UIHelper.getValue(objChargeableEvent,"configuredRequest").toString())%>');
		
		$("[id=reset-button][type=button]").click(function(){
			$("#alepo-chargeableevent-fm").resetForm();
			$("#attributeListField").removeAttr("name");
			$("#attributeListField").attr("name","<portlet:namespace/>configuredRequest");		
			loadAvpList('<%=StringEscapeUtils.escapeJavaScript(UIHelper.getValue(objChargeableEvent,"configuredRequest").toString())%>');
		});	
		
		onChangeInterface('<%=objChargeableEvent.getApplicationInterface()%>', '1');	
		onServiceChange('<%=objChargeableEvent.getService()%>','<%=objChargeableEvent.getApplicationInterface()%>','1');	
		makeAjaxSubmit('alepo-chargeableevent-fm', false, true);
			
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
			mode: "text/x-lua",
			readOnly: true
		});
			
		editorModifiedScript= CodeMirror.fromTextArea(document.getElementById("policyModifiedScriptTextArea"), {
			matchBrackets: true,
			tabMode: "indent",
			lineNumbers: true,
			theme: "neat",
			mode: "text/x-lua"
		});
	});
	
	$("#view-edit-script-button").click(function ()
	{
		editor.setValue($('#generatedScript').val());
		editorModifiedScript.setValue($('#modifiedScript').val());
		$( "#dialog" ).dialog( "open" );				
		editor.refresh();
		editorModifiedScript.refresh();
	});
	
	$("#stopMoreRules").click(function () 
	{
		if($("#stopMoreRules:checked").length==1)
		{
			$("#stopMoreRules").val('1');
		}else{
			$("#stopMoreRules").val('0');
		}			
	});
		
	$('#update-button-script').click(function() 
	{	
		setRuleLastUpdatedOnBy();
		setModifiedScriptUpdatedOn();
		$('#generatedScript').val(editor.getValue());
		$('#modifiedScript').val(editorModifiedScript.getValue());	
		Liferay.Popup.close(this);
	});
	
	function onChangeInterface(applicationInterface, checkValue)
	{
		$("#avpvendor option[value='Gx_3GPP']").remove();
		$("#avpvendor option[value='Gx_Cisco']").remove();
		$('select#direction').empty().append('<option value="0">--Select--</option>');
		$('select#destCategory').empty().append('<option value="0">--Select--</option>');
		$('select#subscriberLocation').empty().append('<option value="0">--Select--</option>');
		$('select#messageType').empty().append('<option value="0">--Select--</option>');
		$('select#messageClass').empty().append('<option value="0">--Select--</option>');
		
		var applicationInterfaceIntVal = parseInt(applicationInterface);
		
		if(applicationInterfaceIntVal == 4)
		{
			$('.command').attr('style','');
			$('select#service').empty();
			$('select#service').append(gppServiceOption);
			if(checkValue == 1 && '<%= objChargeableEvent.getService()%>' != 0)
			{
				$("select#service option[value='<%= objChargeableEvent.getService()%>']").attr("selected", "selected");
				hideDestinationCategoryEdit('service1', 'dc1');
			}
			$('select#requestListSelect').show();
			$('#requestListSelectValue').show();
			$('#addToList').show();
			$('select#avpvendor').empty().append('<option value="Gx_3GPP">Gx_3GPP</option>');
				$('select#avpvendor').append('<option value="Gx_Cisco">Gx_Cisco</option>');
				$('select#avpvendor').append('<option value="Gy_3GPP">Gy_3GPP</option>');
				loadVendorAttributes('Gx_3GPP');
		}
		else if(applicationInterfaceIntVal == 5)
		{
			$('.command').attr('style','display:none;');
			$('select#service').empty();
			$('select#service').append(textServiceOption);
			if(checkValue == 1 && '<%= objChargeableEvent.getService()%>' != 0)
			{
				$("select#service option[value='<%= objChargeableEvent.getService()%>']").attr("selected", "selected");
				hideDestinationCategoryEdit('service1', 'dc1');
			}
			$('#hideDirection').hide();
			$('select#requestListSelect').hide();
			$('#requestListSelectValue').hide();
			$('#hideMsgType').hide();
			$('#hideMsgClass').hide();
			$('#addToList').hide();
			$('select#avpvendor').empty().append('<option value="Gx_3GPP">Gx_3GPP</option>');
			$('select#avpvendor').append('<option value="Gx_Cisco">Gx_Cisco</option>');
			$('select#avpvendor').append('<option value="Gy_3GPP">Gy_3GPP</option>');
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
	}
	
	function onServiceChange(serviceIndex, applicationInterface, checkValue)
	{
		if($('#applicationInterfacelist').val()==5)
		{
			$('#hideDirection').hide();
			$('select#requestListSelect').hide();
			$('#requestListSelectValue').hide();
			$('#addToList').hide();
			$('#hideMsgType').hide();
			$('#hideMsgClass').hide();
		}
		else if((parseInt(serviceIndex) == 1 || parseInt(serviceIndex) == 2) && parseInt(applicationInterface) == 4)
		{
			$('#hideDirection').attr('style','');
			$('#hideMsgType').attr('style','display:none;');
			$('#hideMsgClass').attr('style','display:none;');
			$('select#direction').empty();
			$('select#destCategory').empty();
			$('select#subscriberLocation').empty();
			$('select#direction').append(directionOption);
			$('select#requestListSelect').show();
			$('#requestListSelectValue').show();
			$('#addToList').show();
			if(checkValue == 1 && '<%=objChargeableEvent.getDirection()%>' != 0)
			{
				$("select#direction option[value='<%= objChargeableEvent.getDirection()%>']").attr("selected", "selected");
			}
		}
		else if(parseInt(serviceIndex) == 3 && parseInt(applicationInterface) == 4)
		{
			$('#hideDirection').attr('style','display:none;');
			$('#hideMsgType').show();
			$('#hideMsgClass').show();
			$('select#messageType').empty();
			$('select#messageClass').empty();					
			$('select#messageClass').append(mmsClassOption);
			if(checkValue == 1 && '<%= objChargeableEvent.getMessageClass()%>' != 0)
			{
				$("select#messageClass option[value='<%= objChargeableEvent.getMessageClass()%>']").attr("selected", "selected");
			}
			$('select#messageType').append(mmsTypeOption);
			
			if(checkValue == 1 && '<%= objChargeableEvent.getMessageType()%>' != 0)
			{
				$("select#messageType option[value='<%= objChargeableEvent.getMessageType()%>']").attr("selected", "selected");
			}
			$('select#requestListSelect').show();
			$('#requestListSelectValue').show();
			$('#addToList').show();
		}
		else if(parseInt(serviceIndex) == 4 && parseInt(applicationInterface) == 4)
		{
			$('#hideDirection').attr('style','display:none;');
			$('#hideMsgClass').attr('style','display:none;');
			$('#hideMsgType').attr('style','');
			$('select#requestListSelect').show();
			$('#requestListSelectValue').show();
			$('#addToList').show();
			$('select#messageType').empty();				
			$('select#messageType').append(sms_msgTypeOption);
			if(checkValue == 1 && '<%= objChargeableEvent.getMessageType()%>' != 0)
			{
				$("select#messageType option[value='<%= objChargeableEvent.getMessageType()%>']").attr("selected", "selected");
			}
		}
		else if(($('#service').val() == 5 || $('#service').val() == 6) && $('#applicationInterfacelist').val() == 4)
		{
			$('#hideDirection').hide();
			$('#hideMsgType').hide();
			$('#hideMsgClass').hide();
		}
		
		$('select#destCategory').empty();
		$('select#subscriberLocation').empty();
		$('select#destCategory').append(categoryOption);
		$('select#subscriberLocation').append(locationOption);
		if(checkValue==1 && '<%= objChargeableEvent.getDestCategory()%>'!= 0)
		{
			$("select#destCategory option[value='<%= objChargeableEvent.getDestCategory()%>']").attr("selected", "selected");
		}
		if(checkValue==1 && '<%= objChargeableEvent.getSubscriberLocation()%>'!= 0)
		{
			$("select#subscriberLocation option[value='<%= objChargeableEvent.getSubscriberLocation()%>']").attr("selected", "selected");
		}
	}	
</script>
<style>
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