
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.1//EN" "http://www.w3.org/TR/xhtml11/DTD/xhtml11.dtd">

<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portlet.PortletURLFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>

<%@page import="com.alepo.product.ase.delegate.constants.IxfBusinessDelegateConstants"%>
<%@page import="com.alepo.product.ase.delegate.constants.DelegateErrorCode"%>
<%@page import="com.alepo.se.utils.AseInfoLogger"%>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>

<%@ include file="../init.jsp" %>

<%
	final Log logger = LogFactoryUtil.getLog("emailrule_form.jsp");
	
	long ruleIndex = GetterUtil.getLong(request.getParameter("recId"));
	
	actionURL.setParameter("ENTITY", EmailRule.class.getName());
	actionURL.setParameter("struts_action", "/notify/emailrule_action");
	actionURL.setParameter("generatePrimaryKey", String.valueOf(true));

	EmailRule emailRule = null;
	if(ruleIndex == 0L)
	{
	    actionURL.setParameter("CMD", "scheduleEmailRuleProcess");	
	    emailRule = EmailRuleLocalServiceUtil.createEmailRule(ruleIndex);
	}
	else
	{
	    actionURL.setParameter("CMD", "editScheduleEmailRuleProcess");	
	 	emailRule = EmailRuleLocalServiceUtil.getEmailRule(ruleIndex);
	}
	
	String strutsPath = "/querybuilder/querybuilder_action";
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"querybuilder_WAR_alepoutils");
	PortletURL editURL = PortletURLFactoryUtil.create(request, "querybuilder_WAR_alepoutils", plidVal, PortletRequest.RENDER_PHASE);
	editURL.setParameter("struts_action", strutsPath);
	editURL.setParameter("CMD", "editform");
	editURL.setParameter("recId", "recIdValue");
	editURL.setParameter("ENTITY", ExportTemplate.class.getName());
	editURL.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	PortletURL actionGetQuery = renderResponse.createActionURL();
	actionGetQuery.setParameter("struts_action", "/notify/emailrule_action");
	actionGetQuery.setParameter("CMD", "callQueryBuilder");
	
	PortletURL startScheduledEmailRuleURL = renderResponse.createActionURL();
	startScheduledEmailRuleURL.setParameter("struts_action", "/notify/emailrule_action");
	startScheduledEmailRuleURL.setParameter("CMD", "startScheduledEmailRule");
	startScheduledEmailRuleURL.setParameter("ENTITY", EmailRule.class.getName());
	
	PortletURL stopScheduledEmailRuleURL = renderResponse.createActionURL();
	stopScheduledEmailRuleURL.setParameter("struts_action", "/notify/emailrule_action");
	stopScheduledEmailRuleURL.setParameter("CMD", "stopScheduledEmailRule");
	stopScheduledEmailRuleURL.setParameter("ENTITY", EmailRule.class.getName());
	
	String sqlquery = "Select * from Users, UserDetails Where Users.UserIndex = UserDetails.UserIndex ";
	Object sqlqueryObj = session.getAttribute("sqlquery");
	
	if(null != sqlqueryObj)
	{
		sqlquery = sqlqueryObj.toString();
	}
	List<Event> events = EventLocalServiceUtil.getEvents(0, EventLocalServiceUtil.getEventsCount());
	List<ExportTemplate> queryTemplates  = ExportTemplateServiceUtil.getExportTemplates(0, ExportTemplateServiceUtil.getExportTemplatesCount());
	
	String portletId = "CronBuilder_WAR_notification";
	long cronBuilderPlidVal = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), portletId);
%>

<script type="text/javascript">
	jQuery(document).ready(function() 
	{
		<%	if(ruleIndex != 0) { %>
				makeAjaxSubmit('alepo-emailrule-fm-<%=ruleIndex%>', false, true);
		<%	} else { %>
				makeAjaxSubmit('alepo-emailrule-fm-<%=ruleIndex%>', true, true);
		<%	}	%>
		
		$(".viewExportTemplate").hide();
	});
	
	function onSuccessExecute(data)
	{
		oTableEmailRule.fnDraw(true);
	}

	function viewQueryTemplate()
	{
		var selectedVal = parseInt($('#exportTemplateSelect').val());
		
		if(selectedVal != 0) 
		{
			var url = '<%=editURL%>';
			url = url.replace("recIdValue",selectedVal);
			modifiedUrl = modalPopup('<liferay-ui:message key="UPDATE_EXPORTTEMPLATE"/>', url);
			return modifiedUrl;
		}
	}
	
	function setViewTemplate()
	{
		var selectedVal = parseInt($('#exportTemplateSelect').val());
		var templateQuery = '<%=sqlquery%>';
		
		if(selectedVal != 0) 
		{
			$(".viewExportTemplate").show();
		}
		else
		{
			$(".viewExportTemplate").hide();
		}
		$.ajax({
			type: "POST",
			url: '<%=actionGetQuery%>',
			dataType: "json",
			data:{"templateIndex":selectedVal},
			success:function(json)
			{
				if(json.statusCode == "0")
				{
					if(typeof json.additional.templateQuery === 'undefined')
					{
					   	$("#toSqlStatementId").val(templateQuery);
					} 
					else
					{
						templateQuery = json.additional.templateQuery;
					   	$("#toSqlStatementId").val(templateQuery);
					}
				}
				else
				{
					$("#toSqlStatementId").val(templateQuery);
				}
			}
		});
	}
	
	function viewBuildPopup(){
		popup('Build Cron Expression', '<liferay-portlet:renderURL  windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=cronBuilderPlidVal%>" portletName="CronBuilder_WAR_notification">
			<liferay-portlet:param name="struts_action" value="/notify/cronbuilder_action" />
			<liferay-portlet:param name="popupMode" value="true"/>
			<liferay-portlet:param name="assignField" value="[name=_emailrule_WAR_notification_runSchedule]"/>
			<liferay-portlet:param name="assignCronDescriptionField" value="[name=_emailrule_WAR_notification_runScheduleDescription]"/>
		</liferay-portlet:renderURL >');
	}
	
	function updateCheckboxHidden(checkbox) 
	{
		var ruleName_Value = '<%=emailRule.getRuleName()%>';
	
		if ($(checkbox).is(":checked")) {
			$("[name=" + $(checkbox).attr('id') + "]").val(1);
			$.ajax({
				type : "POST",
				url : '<%=stopScheduledEmailRuleURL%>',
				dataType : "json",
				data : {"ruleName" : ruleName_Value},
				beforeSend: function(){
					$(".response").remove();
					$.blockUI({ message: '<h3><img src="/o/alepo-theme/images/ase/wait30trans.gif" /> Processing... </h3>' });
					return true;
				},
				success: function(json) {
					$.unblockUI();
				},
				error: function(data)
				{
					$.unblockUI();
				}
			});
		} else {
			$("[name=" + $(checkbox).attr('id') + "]").val(0);
			$.ajax({
				type : "POST",
				url : '<%=startScheduledEmailRuleURL%>',
				dataType : "json",
				data : {"ruleName" : ruleName_Value},
				beforeSend: function(){
					$(".response").remove();
					$.blockUI({ message: '<h3><img src="/o/alepo-theme/images/ase/wait30trans.gif" /> Processing... </h3>' });
					return true;
				},
				success: function(json) {
					$.unblockUI();
				},
				error: function(data)
				{
					$.unblockUI();
				}
			});
		}
	}
</script>
		
<form id="alepo-emailrule-fm-<%=ruleIndex%>" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
	<fieldset>
		<legend >
			<liferay-ui:message key="EMAIL_RULE_CONFIGURATION" /> 
		</legend>
		
		<table class="taglib-search-iterator" width="90%" >
			<tr valign="top">
				<td> 
					<table class="taglib-search-iterator" width="50%" >
						<tr <%=getDisplay("ruleName")%>>
							<td>
								<label><liferay-ui:message key="RULE_NAME"/><%=getRequiredFont("ruleName")%></label>
							</td>
							<td>
								<input type="text" name="<portlet:namespace/>ruleName" id="ruleNameId" class="<%=getRequiredClass("ruleName")%>" <%=getDisabled("ruleName")%> value="<%=emailRule.getRuleName()%>"/>
								<div id="RuleNameViewer"></div>
							</td>
						</tr>
						<tr <%=getDisplay("run")%>>
							<td>
								<label><liferay-ui:message key="RUN_EVENT"/> <%=getRequiredFont("run")%></label>
							</td>
							<td>
								<select name="<portlet:namespace/>run" class="<%=getRequiredClass("run")%>" <%=getDisabled("run")%>>
									<%-- <option value="AfterBilling" <%=emailRule.getRun().equals("AfterBilling") ? "selected='selected'" : ""%>>AfterBilling</option>
									<option value="BeforeBilling" <%=emailRule.getRun().equals("BeforeBilling") ? "selected='selected'" : ""%>>BeforeBilling</option>
									<option value="InventoryAllocation" <%=emailRule.getRun().equals("InventoryAllocation") ? "selected='selected'" : ""%>>InventoryAllocation</option> --%>
									<option value="FixedTime" <%=emailRule.getRun().equals("FixedTime") ? "selected='selected'" : ""%>>FixedTime</option>
								</select>
							</td>
						</tr>
						<tr <%=getDisplay("runSchedule")%>>
							<td>
								<label><liferay-ui:message key="RUN_SCHEDULE"/><%=getRequiredFont("runSchedule")%></label>
							<td>
								<input type="text" name="<portlet:namespace/>runSchedule" size="20" class="<%=getRequiredClass("runSchedule")%>" <%=getDisabled("runSchedule")%> value="<%=emailRule.getRunSchedule()%>"> 
								<button  type="button" onclick='viewBuildPopup(); return false;'></button><liferay-ui:message key="BUILD" />
								</button>
							</td>
						</tr>
						<tr>
							<td>
								&nbsp;
							</td>
							<td>
								<textarea name="<portlet:namespace/>runScheduleDescription" id="runScheduleDescription"><%= emailRule.getRunScheduleDescription() == null ? "" : emailRule.getRunScheduleDescription() %> </textarea>
							</td>
						</tr>
						<tr <%=getDisplay("emailEventName")%>>
								<td>
									<label><liferay-ui:message key="EMAIL_EVENT"/> <%=getRequiredFont("emailEventName")%></label>
								</td>
								<td>
									<div <%=getDisplay("emailEventName")%>>
										<select name="<portlet:namespace/>emailEventName" class="<%=getRequiredClass("emailEventName")%>"  <%=getDisabled("emailEventName")%>>
										<%	for (Event event : events) 
											{
												if(event.getEventtype() == 1) 
												{
												    if(event.getEventname().equals(emailRule.getEmailEventName())) 
												    {	
										%>
														<option value="<%=event.getEventname()%>" selected="selected"><%=event.getEventname()%></option>
										<%			} else { %>
														<option value="<%=event.getEventname() %>"><%=event.getEventname() %></option>
										<%			}
												}
											}	%>
										</select>
									</div>
								</td>
							</tr>
							<tr <%=getDisplay("smsEventName")%>>
								<td>
									<label><liferay-ui:message key="SMS_EVENT"/> <%=getRequiredFont("smsEventName")%></label>
								</td>
								<td>
									<div <%=getDisplay("smsEventName")%>>
										<select name="<portlet:namespace/>smsEventName" class="<%=getRequiredClass("smsEventName")%>"  <%=getDisabled("smsEventName")%> >
										<%	for (Event event : events) 
											{
												if(event.getEventtype() == 17) 
												{
												    if(event.getEventname().equals(emailRule.getSmsEventName())) 
												    {
										%>
														<option value="<%=event.getEventname()%>" selected="selected"><%=event.getEventname()%></option>
										<%			} else { %>
														<option value="<%=event.getEventname() %>"><%=event.getEventname() %></option>
										<%			}
												}
											}	%>
										</select>
									</div>
								</td>
							</tr>
					</table>
				</td>
				<td> 
					<table class="taglib-search-iterator" width="50%">
						<tr <%=getDisplay("deliveryReports")%>>
							<td>
								<label><liferay-ui:message key="DELIVERY_REPORTS"/><%=getRequiredFont("deliveryReports")%></label>
							</td>
							<td>
								<select name="<portlet:namespace/>deliveryReports" class="<%=getRequiredClass("deliveryReports")%>" <%=getDisabled("deliveryReports")%>>
									<option value="Yes" <%=emailRule.getDeliveryReports().equals("Yes") ? "selected='selected'" : ""%>>Yes</option>
									<option value="No" <%=emailRule.getDeliveryReports().equals("No") ? "selected='selected'" : ""%>>No</option>
								</select>
							</td>
						</tr>
						<tr <%=getDisplay("sendDeliveryReportTo")%>>
							<td>
								<label><liferay-ui:message key="SEND_DELIVERY_REPORT_TO"/><%=getRequiredFont("sendDeliveryReportTo")%></label>
							</td>
							<td>
								<input type="text" name="<portlet:namespace/>sendDeliveryReportTo" class="<%=getRequiredClass("sendDeliveryReportTo")%>" <%=getDisabled("sendDeliveryReportTo")%> value="<%=emailRule.getSendDeliveryReportTo()%>"/>
							</td>
						</tr>
						<tr <%=getDisplay("successfulEmails")%>>
							<td>
								<label><liferay-ui:message key="SUCCESSFUL_EMAILS"/><%=getRequiredFont("successfulEmails")%></label>
							</td>
							<td>
								<select name="<portlet:namespace/>successfulEmails" class="<%=getRequiredClass("successfulEmails")%>" <%=getDisabled("successfulEmails")%> >
									<option value="Yes" <%=emailRule.getSuccessfulEmails().equals("Yes") ? "selected='selected'" : ""%>>Yes</option>
									<option value="No" <%=emailRule.getSuccessfulEmails().equals("No") ? "selected='selected'" : ""%>>No</option>
								</select>
							</td>
						</tr>
					<%	if(ruleIndex != 0) {
					    	//if(emailRule.getRun().equals("FixedTime")) {
					%>
								<tr <%=getDisplay("isDisabled")%>>
									<td>
										<label><liferay-ui:message key="DISABLED"/><%=getRequiredFont("isDisabled")%></label>
									</td>
									<td>
										<input type="checkbox" id="<portlet:namespace/>isDisabled" onchange="javascript:updateCheckboxHidden(this)" value="0" class="<%=getRequiredClass("isDisabled")%>" <%if(emailRule.getIsDisabled() == 1) { %> checked <% } %>>
										<input type="hidden"  name="<portlet:namespace/>isDisabled" value="<%=emailRule.getIsDisabled() %>"/>
									</td>
								</tr>
					<%		//}
						}	%>
					</table>
				</td>
			</tr>
		</table>
	</fieldset>
	<fieldset>
		<legend>
			<liferay-ui:message key="EMAIL_RULE_SETTING" /> 
		</legend>
		<div class="colapse-section">
			<table class="taglib-search-iterator" width="90%" >
				<tr valign="top">
					<td>
						<table class="taglib-search-iterator">
							<tr <%=getDisplay("buidQuery")%>>
								<td>
									<button id="save-button" type="submit"></i><liferay-ui:message key="SAVE" />
									</button>
								</td>
							</tr>
							<tr <%=getDisplay("toSqlStatement")%>>
								<td colspan="2">
									<label><liferay-ui:message key="QUERY_STATEMENT"/><%=getRequiredFont("toSqlStatement")%></label>
									<br/>
									<textarea name="<portlet:namespace/>toSqlStatement" id="toSqlStatementId" class="<%=getRequiredClass("toSqlStatement")%>" <%=getDisabled("toSqlStatement")%>><%= emailRule.getToSqlStatement() == null ? sqlquery : emailRule.getToSqlStatement() %></textarea>
								</td>
							</tr>
						</table>
					</td>
				</tr>
				<tr id="advancedQueryBuildOptionsLink" <%=getDisplay("advancedQueryBuilder")%>>
					<td>
						<a href="#" onclick="jQuery('#advancedQueryBuildOptionsLink').css('display', 'none');jQuery('#advancedQueryBuildOptions').css('display', '');return false;"><liferay-ui:message key="SHOW_ADVANCED_QUERY_BUILDER" /></a>
					</td>
				</tr>
				<tr id="advancedQueryBuildOptions" style="display: none;" <%=getDisplay("advancedQueryBuilder")%>>
					<td>
						<hr>
							<a class="seperator"  class="seperator" href="#" onclick="jQuery('#advancedQueryBuildOptionsLink').css('display', '');jQuery('#advancedQueryBuildOptions').css('display', 'none');return false;">
								<liferay-ui:message key="HIDE_ADVANCED_QUERY_BUILD"/>
							</a>
						</hr>
						<div>
							<select id="exportTemplateSelect" name="<portlet:namespace/>templateIndex" class="<%=getRequiredClass("templateIndex")%>"  <%=getDisabled("templateIndex")%> onchange="setViewTemplate()">
								<option value="0">Select query</option>
							<%	for (ExportTemplate expTemp : queryTemplates) {
							%>
									<option value="<%=expTemp.getTemplateIndex()%>"><%=expTemp.getTemplateName()%></option>
							<%	}	%>
							</select>
							<div class="viewExportTemplate" style="display:none;display:inline-block;">
								<a href="#" class="postPayment" onClick="return viewQueryTemplate()"><liferay-ui:message key="VIEW"/></a>
							</div>
						</div>
					</td>
				</tr>
			</table>
			<input type="hidden" name="<portlet:namespace/>ruleIndex" value="<%=emailRule.getRuleIndex() %>"/>
			<input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="ruleName" />
		</div>
	</fieldset>
	<hr/>	
	<div class="actions">
		<%	if(ruleIndex == 0L)	{ %>
				<button id="save-button" type="submit" class="submitbutton"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE" />
				</button>
				<button class="reset-button" type="reset"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET" />
				</button>
		<%	} else { %>
				<button type="submit" id="update-button" class="submitbutton"><i class="fa-solid fa-pencil btn-icon"></i><liferay-ui:message key="UPDATE" />
				</button>
				<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
				</button>
		<%	}	%>
			
	</div>
</form>
<script type="text/javascript">
	function onSuccessExecute(data) 
	{
		$(".submitbutton").hide();
		oTableEmailRule.fnDraw(true);
	}	
</script>