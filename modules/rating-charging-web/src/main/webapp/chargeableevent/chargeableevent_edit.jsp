<%@ include file="../init.jsp"%>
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
	
	PortletURL createURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	createURL.setParameter("ENTITY", ChargeableEvent.class.getName());
	createURL.setParameter("CMD", "updateRequestType");

	request.setAttribute("objChargeableEvent",objChargeableEvent);
%>
<div class="card">	
	<form id="alepo-chargeableevent-fm" name="<portlet:namespace/>fm" action="<%=createURL%>" method="POST">
		<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="CHARGEABLEEVENT_CONFIGURATION"/></h4>
		<input type="hidden" id="formName" value="chargeableEventForm"/>
		<div class="alepo-card-body border-bottom card-border-color">
			<div class="row px-4 taglib-search-iterator">
				<alepo-core:div class="col-md-6 pb-2" dependson="eventName">
					<div class="row">
						<label><liferay-ui:message key="CHARGEABLEEVENT_NAME" /><font color="red">*</font></label>
					</div>
					<div class="row">
						<input type="text" id="requestName" name="<portlet:namespace/>eventName" readonly="readonly" class="required" maxlength="56" size="25" value="<%= UIHelper.getValue(objChargeableEvent,"eventName") %>"/>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" dependson="applicationInterface">
					<div class="row">
						<label><liferay-ui:message key="CHARGEABLEEVENT_APPLICATIONINTERFACE" /></label>
					</div>
					<div class="row">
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
					</div>	
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" dependson="eventDescription">
					<div class="row">
						<label><liferay-ui:message key="CHARGEABLEEVENT_DESCRIPTION" /><font color="red">*</font></label>
					</div>
					<div class="row">
						<textarea name="<portlet:namespace/>eventDescription" class="required" ><%= objChargeableEvent.getEventDescription() %></textarea>
					</div>
				</alepo-core:div>	
				
				<alepo-core:div class="col-md-6 pb-2" dependson="service">
					<div class="row">
						<label><liferay-ui:message key="CHARGEABLEEVENT_SERVICE" /></label>
					</div>
					<div class="row">	
						<select id="service" name="<portlet:namespace/>service" onchange="hideDestinationCategoryEdit('service1', 'dc1')" class="service1" >
								</select>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" dependson="chargingEventLabel">
					<div class="row">
						<label><liferay-ui:message key="CHARGEABLEEVENT_CHARGINGEVENTLABEL" /><font color="red">*</font></label>
					</div>
					<div class="row">
						<input type="text" id="chargingEventLabel" name="<portlet:namespace/>chargingEventLabel" size="60"
									value="<%= objChargeableEvent.getChargingEventLabel() %>" class="required"/>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" id="hideMsgType" dependson="messageType">
					<div class="row">
						<label><liferay-ui:message key="CHARGEABLEEVENT_MESSAGETYPE" /></label>
					</div>
					<div class="row">
						<select id="messageType" name="<portlet:namespace/>messageType">
							<option value="0">--Select--</option>
						</select>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-3 pb-2" style="display: none;" id="hideMsgClass" dependson="messageClass">
					<div class="row">
						<label><liferay-ui:message key="CHARGEABLEEVENT_MESSAGECLASS" /></label>
					</div>
					<div class="row">
						<select id="messageClass" name="<portlet:namespace/>messageClass">
							<option value="0">--Select--</option>
						</select>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" style="display: none;" id="hideDirection" dependson="direction">
					<div class="row">
						<label><liferay-ui:message key="CHARGEABLEEVENT_DIRECTION" /></label>
					</div>							
					<div class="row">
						<select id="direction" name="<portlet:namespace/>direction">
							<option value="0">--Select--</option>
						</select>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2" dependson="priority">
					<div class="row pt-4">
						<label><liferay-ui:message key="CHARGEABLEEVENT_PRIORITY" /></label>
						<input type="hidden" name="<portlet:namespace/>priority" maxlength="56" size="25" value="<%=objChargeableEvent.getPriority()%>" />
						<b>&nbsp;&nbsp;:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=objChargeableEvent.getPriority()%></b>
					</div>
				</alepo-core:div>
			
				<alepo-core:div class="col-md-6 pb-2 dc" dependson="destCategory">
					<div class="row">
						<liferay-ui:message key="CHARGEABLEEVENT_DESTCATEGORY" />
					</div>
					<div class="row">
						<select id="destCategory" name="<portlet:namespace/>destCategory">
							<option value="0">--Select--</option>
						</select>
					</div>
				</alepo-core:div>
				
				<alepo-core:div dependson="isActive" class="col-md-6 pb-2">
                   	<div class="row pt-4">
                        <alepo-core:check  id="isActive" dependson="isActive"  checked="${objChargeableEvent.isActive}" name="isActive" />
                        <label><liferay-ui:message key="CHARGEABLEEVENT_ISACTIVE" /></label>
                   	</div>
                </alepo-core:div>	
                
                <alepo-core:div class="col-md-6 pb-2" dependson="subscriberLocation">
					<div class="row">
						<label><liferay-ui:message key="CHARGEABLEEVENT_SUBSCRIBERLOCATION" /></label>
					</div>
					<div class="row">
						<select id="subscriberLocation" name="<portlet:namespace/>subscriberLocation">
							<option value="0">--Select--</option>
						</select>
					</div>	
				</alepo-core:div>				
		</div>
		
		<alepo-core:div class="taglib-search-iterator">
			<alepo-core:div class="row">
				<alepo-core:div class="col-md-12" colspan="4">
					<jsp:include page="/avplistutil/avplist_gen.jsp"/>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="row" dependson="view-edit-script">
				<alepo-core:div class="col-md-12" colspan="5" style="text-align: right;">
					
					<input type="hidden" value="<%=StringEscapeUtils.escapeHtml(objChargeableEvent.getGeneratedRequestScript()) %>" id="generatedScript"
						name="<portlet:namespace/>generatedRequestScript" />
					
					
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
		
		<alepo-core:div class="taglib-search-iterator" style="width: 90%;"></alepo-core:div>
		
		
		<input type="hidden" name="<portlet:namespace/>command" value="1" />
		</div>
		<div class="actions alepo-card-footer p-3 mx-2">
			<button type="submit" id="save-button"><i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="UPDATE" />
			</button>
			<button type="button" id="cancel-button" onclick="location.href='<%=renderURL.toString()%>'"><i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL" />
			</button>
			<button type="button" id="view-edit-script-button" class="btn btn-outline-secondary"><i class="fa-solid fa-eye btn-outline-icon"></i> <liferay-ui:message key='VIEW_EDIT_SCRIPT'/>
			</button>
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
</div>
<div style="display:none">
	<div id="dialog" title="<liferay-ui:message key="VIEW_EDIT_SCRIPT"/>">	
		 <script>
			$(function() {
				$( "#alepo-tabs" ).tabs();
			});
		</script>
		<div id="alepo-tabs" style="width: 100%;">
			<ul class="tabs-select">
				<li><a href="#alepo-tabs-1">Generated Script</a></li>
				<li><a href="#alepo-tabs-2">Modified Script</a></li>
			</ul>
			<div id="alepo-tabs-1" style="clear: both;">
				<textarea id="policyGeneratedScriptTextArea" readonly name="policyGeneratedScriptTextArea" cols="5" rows="2"  class="focus" value=""></textarea>
			</div>
			<div id="alepo-tabs-2" style="clear: both;">
				<textarea id="policyModifiedScriptTextArea" name="policyModifiedScriptTextArea" cols="5" rows="2" class="focus" value=""></textarea>
			</div>
			<div class="float-right mr-3 dialogbutton mt-2">
				<button type="button" class="update-button btn btn-outline-primary" id="update-button-script" onclick="closeDialog()" dependson="update-button-script"><i class="fa-solid fa-floppy-disk btn-outline-icon"></i> <liferay-ui:message key='UPDATE'/>
				</button>
			    <button type="button" class="btn btn-outline-secondary" onclick="closeDialog()" id="cancel-button"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key='CANCEL'/></button>
			</div>
		</div>

	</div>
</div>

<script type="text/javascript">

  	var theDialog;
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
		
		theDialog  = $( "#dialog" ).dialog({
          	autoOpen: false,
           	show: "blind",
           	hide: "explode",
           	width:750,
			height:500,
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
		theDialog.dialog( "open" );		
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
	
	function closeDialog(){
		theDialog.dialog("close");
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