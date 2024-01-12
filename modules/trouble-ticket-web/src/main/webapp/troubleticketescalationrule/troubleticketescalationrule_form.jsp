<%@page import="java.util.Date"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.model.User"%>
<%@page import="com.liferay.portal.model.UserGroup"%>
<%@page import="com.liferay.portal.service.UserGroupLocalServiceUtil"%>
<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="java.text.DateFormat"%>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page isELIgnored="false"/>

<jsp:directive.page import= "com.liferay.portal.kernel.util.GetterUtil"/>

<%! Log logger = LogFactoryUtil.getLog("troubleticketescalationrule_form_jsp"); %>

<%
	String strutsActionPath = "/ase/troubleticketescalationrule_action";
	
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", TroubleTicketEscalationRule.class.getName());
	
	TroubleTicketEscalationRule troubleTicketEscalationRule = null;
	
	List<TroubleTicketCategory> ttCategoryList = TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategories(0, TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategoriesCount());
	List<TroubleTicketSubcategory> ttSubCategoryList = TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategories(0, TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategoriesCount());
	
	long recordId = GetterUtil.getLong(request.getParameter("recId"));
	
	if(recordId == 0L)
	{
		actionURL.setParameter("CMD", "addTroubleTicketEscalationRule");
		actionURL.setParameter("generatePrimaryKey", "true");
		troubleTicketEscalationRule = TroubleTicketEscalationRuleLocalServiceUtil.createTroubleTicketEscalationRule(recordId);
		troubleTicketEscalationRule.setActive(true);
	}
	else
	{
	    actionURL.setParameter("CMD", "updateTroubleTicketEscalationRule");
	    troubleTicketEscalationRule = TroubleTicketEscalationRuleLocalServiceUtil.getTroubleTicketEscalationRule(recordId);
	}
	
	PortletURL getSubCagegoryURL = renderResponse.createActionURL();
	getSubCagegoryURL.setParameter("struts_action", strutsActionPath);
	getSubCagegoryURL.setParameter("CMD", "GetTroubleTicketSubCategory");
	
	PortletURL getSubCagegoryDetailURL = renderResponse.createActionURL();
	getSubCagegoryDetailURL.setParameter("struts_action", strutsActionPath);
	getSubCagegoryDetailURL.setParameter("CMD", "GetTroubleTicketSubCategoryDetail");
	
	request.setAttribute("recordId", recordId);
    request.setAttribute("ttCategoryList", ttCategoryList);
    request.setAttribute("ttSubCategoryList", ttSubCategoryList);
%>

<script type="text/javascript">	

	jQuery(document).ready(function() {
		
		var recordId = "${recordId}";
		if (recordId!=0) {
			makeAjaxSubmit('troubleTicketEscalationRule-fm', false, true);
			changeCategory();
			changeSubCategory();
			if(<%=troubleTicketEscalationRule.getAssignedTo()%>){
				$("#toAffiliate").attr('checked', true);
				assignedToRadioButtonValidation();
			}else{
				$("#toDepartment").attr('checked', true);
			}
			$("#toDepartment").hide();
			$("#toAffiliate").hide();
		}
		else 
		{
			makeAjaxSubmit('troubleTicketEscalationRule-fm', true, true);
		}
	});
	
	function onSuccessExecute(data){
		$('#subCategoryIndex').html('');
		$('#autoAssignTo').html('');
		$("label[for=ttSubcategoryPriority]").html("");
		$("label[for=ttSubcategorySeverity]").html("");
		$("label[for=userGroup]").html("");
		$("#escalationTime").val("");
		$("label[for=userRoles]").html("");
		$("#userRoles").val("");
		$('.submitbutton').hide();
	}
	
	function changeCategory()
	{
		var categoryIndex = $("#categoryIndex").val();
		var recordId = "${recordId}";
		var subCategoryIndex = '<%=troubleTicketEscalationRule.getSubCategoryIndex()%>';
		if(categoryIndex !== "")
		{
			$.ajax({
				type:"POST",
				dataType:"json",
				url:'<%=getSubCagegoryURL%>',
				data:{"ttcategoryindex":categoryIndex},
				success: function(json)
				{
					if(json.statusCode == "0")
					{
						if(typeof json.additional.rowMap !== 'undefined')
						{
							var subcategorydata = json.additional.rowMap;
							$('#subCategoryIndex').html('');
							if(subCategoryIndex === "-1" || subCategoryIndex === "0")
								$("#subCategoryIndex").append($("<option value='-1' selected> Any </option>"));
							else
								$("#subCategoryIndex").append($("<option value='-1'> Any </option>"));
							$.each(subcategorydata, function(i, value){
								if(subCategoryIndex === value.ttsubcategoryindex)
								{
									$("#subCategoryIndex").append($("<option value='"+ value.ttsubcategoryindex +"' selected>"+value.ttsubcategoryname+"</option>"));
								}
								else
								{
									$("#subCategoryIndex").append($("<option value='"+ value.ttsubcategoryindex +"'>"+value.ttsubcategoryname+"</option>"));
								}
							});
							changeSubCategory();
						}
						else
						{
							$('#subCategoryIndex').html('');
						}
					}
				},
				error: function(data)
				{
					$('#subCategoryIndex').html('');
				}
			});
		}
		else
		{
			$('#subCategoryIndex').html('');
		}
	}
	
	function changeSubCategory()
	{
		var categoryIndex = $("#categoryIndex").val();
		var subCategoryIndex = $("#subCategoryIndex").val();
		var recordId = "${recordId}";
		var autoAssignTo = '<%=troubleTicketEscalationRule.getAutoAssignTo()%>';
		if(subCategoryIndex !== "")
		{
			$.ajax({
				type:"POST",
				dataType:"json",
				url:'<%=getSubCagegoryDetailURL%>',
				data:{"ttsubcategoryindex":subCategoryIndex,"ttcategoryindex":categoryIndex},
				success: function(json)
				{
					if(json.statusCode == '0')
					{
						if(typeof json.additional.subCategoryDetail !== 'undefined')
						{
							var subcategoryDetailData = json.additional.subCategoryDetail;
							var jsonObj = $.parseJSON(subcategoryDetailData);
							$("label[for=ttSubcategoryPriority]").html(jsonObj.subCategoryPriorityString);
							$("label[for=ttSubcategorySeverity]").html(jsonObj.subCategorySeverity);
							$("label[for=userGroup]").html(jsonObj.departmentNamesList);
							var memberJson = $.parseJSON(jsonObj.departmentMemberList);
							var memberRoleJson = $.parseJSON(jsonObj.departmentMemberRoleList);
							$('#autoAssignTo').html('');
							$('#tempUserRoleJSON').val("");
							$.each(memberJson, function(key, value){
								if(autoAssignTo === key)
								{
									$("#autoAssignTo").append($("<option value='"+ key+"' selected>"+value+"</option>"));
								}
								else
								{	
									$("#autoAssignTo").append($("<option value='"+ key+"'>"+value+"</option>"));
								}
							});
							$('#tempUserRoleJSON').val(JSON.stringify(memberRoleJson));
							setUserRoles();
						}
						else
						{
							$('#autoAssignTo').html('');
							$('#tempUserRoleJSON').val("");
						}	
					}
					else
					{
						$('#autoAssignTo').html('');
						$('#tempUserRoleJSON').val("");
					}
				},
				error: function(json)
				{
					$('#autoAssignTo').html('');
					$('#tempUserRoleJSON').val("");
				}
			});
		}
	}
	
	function setUserRoles()
	{
		var autoAssignTo = $("#autoAssignTo").val();
		if(subCategoryIndex !== "")
		{
			var roleJSON = $.parseJSON($('#tempUserRoleJSON').val());
			var roleData = getRoleData(roleJSON[autoAssignTo]);
			$("label[for=userRoles]").html(roleData);
			$("#userRoles").val(roleJSON[autoAssignTo]);
		}
	}
	
	function getRoleData(roleData)
	{
		if(roleData !== "")
		{
			var array = roleData.split(',');
			array = $.grep(array, function(value) {
				return $.trim(value) !== "User";
			});
			return array.join( ", " );
		}
		else
		{
			return '';
		}
	}
	
	function assignedToRadioButtonValidation(){
		if($('input[name=assignedTo]:checked').val()=="0"){
			$(".userGroup").show();
			$('.autoAssignTo').show();
			changeSubCategory();
			
		}else{
			$("label[for=userGroup]").html("");
			$(".userGroup").hide();
			$('#autoAssignTo').html('');
			$("label[for=userRoles]").html("");
			$("#userRoles").val("");
			$('.autoAssignTo').hide();
		}
	}
	
	function formValidation(){
		if($('input[name=assignedTo]:checked').val()=="1"){
			$("label[for=userGroup]").html("");
			$('#autoAssignTo').html('');
			$("#autoAssignTo").append($("<option value='0' selected>none</option>"));
			$("#userRoles").val("");
		}else{
			$("#autoAssignTo").attr('class', "required");
		}
	}
</script>

<div id="troubleTicketEscalationRule">		
	<form id="troubleTicketEscalationRule-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
		<fieldset>
			<legend>
				<alepo-core:message key="ETESCALATION_RULE"/>
			</legend>
			<input type="hidden" name="<portlet:namespace/>troubleTicketEscalationRuleIndex" value="${recordId}"/>
			<input type="hidden" id="userRoles" name="<portlet:namespace/>userRoleNames" value="<%=troubleTicketEscalationRule.getUserRoleNames()%>"/>
			<input type="hidden" name="<portlet:namespace/>active" value="<%=troubleTicketEscalationRule.getActive()%>"/>
			<input type="hidden" id="tempUserRoleJSON"/>
			<input type="hidden" name="<portlet:namespace/>compositeUniqueCheckColumns" value="categoryIndex,subCategoryIndex,escalationTime,assignedTo"/>
			<% if(recordId==0){%><input type="hidden" name="createDate" value="<%=AjaxHelper.formatDate(new Date()) %>"/><%}%>
			<table class="taglib-search-iterator" style="width:100%">
				<tr valign="top">
					<alepo-core:td width="50%">
						<table class="taglib-search-iterator">
						
							<alepo-core:tr dependson="assignedTo">
								<alepo-core:td>
									<alepo-core:span class="assignedTo">
										<label><alepo-core:message key="ASSIGNED_TO" dependson="assignedTo"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td>
									<input type="radio" id="toDepartment" name="assignedTo" value="0" onchange="assignedToRadioButtonValidation()" checked="checked"/>
									<% if(recordId==0){%>
									&nbsp;&nbsp; <alepo-core:message key="DEPARTMENT" dependson="assignedTo"/>&nbsp;&nbsp;
									<%}else{
										if(!troubleTicketEscalationRule.getAssignedTo()){
										    %>
										    &nbsp;&nbsp; <alepo-core:message key="DEPARTMENT" dependson="assignedTo"/>&nbsp;&nbsp;
										    <%
									    	}
									}
									%>
									<input type="radio" id="toAffiliate" name="assignedTo" value="1" onchange="assignedToRadioButtonValidation()"/>
									<% if(recordId==0){%>
									 &nbsp;&nbsp;<alepo-core:message key="AFFILIATE" dependson="assignedTo"/>
									<%}else{
										if(troubleTicketEscalationRule.getAssignedTo()){
										    %>
										     &nbsp;&nbsp;<alepo-core:message key="AFFILIATE" dependson="assignedTo"/>
										    <%
									    	}
									}
									%>
								</alepo-core:td>
							</alepo-core:tr>
						
							<alepo-core:tr dependson="categoryIndex">
								<alepo-core:td>
									<alepo-core:span class="categoryIndex">
										<label><alepo-core:message key="ETESCALATION_CATEGORY_NAME" dependson="categoryIndex"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td>
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:select name="categoryIndex" id="categoryIndex" class="categoryIndex" onChange="changeCategory()">
												<c:set var="categoryIndexDB" scope="request" value="<%=troubleTicketEscalationRule.getCategoryIndex() %>" />
												<c:forEach var="ttCategory" items="${ttCategoryList}">
													<option value="${ttCategory.ttCategoryIndex}" <c:out value="${ttCategory.ttCategoryIndex==categoryIndexDB?'selected' : ' '}" />>${ttCategory.ttCategoryName}</option>
												</c:forEach>
											</alepo-core:select>
										</c:when>
										<c:otherwise>
											<alepo-core:select name="categoryIndex" id="categoryIndex" class="categoryIndex" onChange="changeCategory()">
												<option value="">Select</option>
												<c:forEach var="ttCategory" items="${ttCategoryList}">
													<option value="${ttCategory.ttCategoryIndex}">${ttCategory.ttCategoryName}</option>
												</c:forEach>
											</alepo-core:select>
										</c:otherwise>
									</c:choose>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="subCategoryIndex">
								<alepo-core:td>
									<alepo-core:span class="subCategoryIndex">
										<label><alepo-core:message key="ETESCALATION_SUBCATEGORY_NAME" dependson="subCategoryIndex"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td>
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:select name="subCategoryIndex" id="subCategoryIndex" class="subCategoryIndex" onChange="changeSubCategory()">
												<c:set var="subCategoryIndexDB" scope="request" value="${troubleTicketEscalationRule.subCategoryIndex}" />
												<c:forEach var="ttSubCategory" items="${ttSubCategoryList}">
													<option value="${ttSubCategory.ttSubcategoryIndex}" <c:out value="${ttSubCategory.ttSubcategoryIndex==subCategoryIndexDB ? 'selected' : ''}" />>${ttSubCategory.ttSubcategoryName}</option>
												</c:forEach>
											</alepo-core:select>
										</c:when>
										<c:otherwise>
											<alepo-core:select name="subCategoryIndex" id="subCategoryIndex" class="subCategoryIndex" onChange="changeSubCategory()">
											</alepo-core:select>
										</c:otherwise>
									</c:choose>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="ttSubcategoryPriority">
								<alepo-core:td>
									<alepo-core:span class="ttSubcategoryPriority">
										<label><alepo-core:message key="TROUBLETICKETSUBCATEGORY_PRIORITY" dependson="ttSubcategoryPriority"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td>
									<label for="ttSubcategoryPriority" style="text-align:left;"></label>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="ttSubcategorySeverity">
								<alepo-core:td>
									<alepo-core:span class="ttSubcategorySeverity">
										<label><alepo-core:message key="TROUBLETICKETSUBCATEGORY_SEVERITY" dependson="ttSubcategorySeverity"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td>
									<label for="ttSubcategorySeverity" style="text-align:left;"></label>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="userGroup" class="userGroup">
								<alepo-core:td>
									<alepo-core:span class="userGroup">
										<label><alepo-core:message key="ETESCALATION_USERGROUP" dependson="userGroup"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td>
									<label for="userGroup" style="text-align:left;"></label>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="escalationTime">
								<alepo-core:td>
									<alepo-core:span class="escalationTime">
										<label><alepo-core:message key="ETESCALATION_ESCALATIONTIME" dependson="escalationTime"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td>
									<c:choose>
										<c:when test="${recordId!=0}">
											<alepo-core:input name="escalationTime" id="escalationTime" value="<%=troubleTicketEscalationRule.getEscalationTime()%>" class="digits escalationTime" min="1"/>
										</c:when>
										<c:otherwise>
											<alepo-core:input name="escalationTime" id="escalationTime" size="39" class="digits escalationTime" min="1"/>
										</c:otherwise>
									</c:choose>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="autoAssignTo" class="autoAssignTo">
								<alepo-core:td>
									<alepo-core:span class="autoAssignTo">
										<label><alepo-core:message key="ETESCALATION_AUTOASSIGNTO" dependson="autoAssignTo"/><font color="red">*</font></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td>
									<c:choose>
										<c:when test="${recordId!=0}">
											<select name="autoAssignTo" id="autoAssignTo" onchange="setUserRoles()" class="autoAssignTo" 
											onmouseover="Liferay.Portal.ToolTip.show(event,this,'<font size=1><liferay-ui:message key="TROUBLETICK_AUTOASSIGNTO"/></font>')">
											</select>
										</c:when>
										<c:otherwise>
											<alepo-core:select name="autoAssignTo" id="autoAssignTo" onchange="setUserRoles()" class="autoAssignTo">
											</alepo-core:select>
										</c:otherwise>
									</c:choose>
								</alepo-core:td>
							</alepo-core:tr>
							
							<alepo-core:tr dependson="autoAssignTo" class="autoAssignTo">
								<alepo-core:td>
									<alepo-core:span>
										<label><alepo-core:message key="ETESCALATION_USER_ROLE" dependson="autoAssignTo"/></label>
									</alepo-core:span>
								</alepo-core:td>
								<alepo-core:td>
									<label for="userRoles" style="text-align:left;"></label>
								</alepo-core:td>
							</alepo-core:tr>
							
						</table>
					</alepo-core:td>
					<td width="50%">
						<table>
						</table>
					<td>
			</table>
			<hr/>
			<br/>
			<alepo-core:div class="actions">
            	<c:choose>
            		<c:when test="${recordId==0}">
            			<alepo-core:submit id="save-button" languageKey="SAVE" dependson="save" class="submitbutton" onclick="formValidation();"/>
                    	<input id="reset-button" type="button" onclick="resetForm('troubleTicketEscalationRule-fm');" value="<liferay-ui:message key="RESET" />"/>
            		</c:when>
            		<c:otherwise>
            			<alepo-core:submit id="update-button" languageKey="UPDATE" dependson="update" class="submitbutton" onclick="formValidation();"/>
					</c:otherwise>
            	</c:choose>
            	<alepo-core:button class="cancel-button"  languageKey="CANCEL" onclick="oTableTroubleTicketEscalationRule_cancelPage()"/>
            </alepo-core:div>
		</fieldset>
	</form>
</div>
<script type="text/javascript">	

	jQuery(document).ready(function() {
		$("select[multiple]").each(function(){
			$("[name="+$(this).attr("name")+"_hidden]").attr("class",$(this).attr("class")+" multiselect");
		});
		// Options displayed in comma-separated list	
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	});
</script>
