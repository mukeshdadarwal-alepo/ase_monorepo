<%@ include file="../init.jsp"%>

<%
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
	
	PortletURL getSubCagegoryURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	getSubCagegoryURL.setParameter("CMD", "GetTroubleTicketSubCategory");
	
	PortletURL getSubCagegoryDetailURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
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
			// Hide details section initially for new records
	        $("#categoryDetailsSection").hide();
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
		 // Show/hide details section based on category selection
	    if(categoryIndex !== "") {
	        $("#categoryDetailsSection").show();
	    } else {
	        $("#categoryDetailsSection").hide();
	    }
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
		if(roleData && roleData !== "")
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
			$("#autoAssignTo").addClass("required");
		}
	}
</script>
<style>
	.wraptext{
		white-space:normal !important;
	}
</style>

<div id="troubleTicketEscalationRule" class="card">
   <form id="troubleTicketEscalationRule-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
   <input type="hidden" name="<portlet:namespace/>troubleTicketEscalationRuleIndex" value="${recordId}"/>
   <input type="hidden" id="userRoles" name="<portlet:namespace/>userRoleNames" value="<%=troubleTicketEscalationRule.getUserRoleNames()%>"/>
   <input type="hidden" name="<portlet:namespace/>active" value="<%=troubleTicketEscalationRule.getActive()%>"/>
   <input type="hidden" id="tempUserRoleJSON"/>
   <input type="hidden" name="<portlet:namespace/>compositeUniqueCheckColumns" value="categoryIndex,subCategoryIndex,escalationTime,assignedTo"/>
   <% if(recordId==0){%><input type="hidden" name="createDate" value="<%=AjaxHelper.formatDate(new Date()) %>"/><%}%>
      <h4 class="alepo-card-header generic-text-color"><alepo-core:message key="ETESCALATION_RULE"/></h4>
      <div class="alepo-card-body border-bottom card-border-color">
         <div class="row px-4">
          <div class="col-12">
           <div class="row">
            <alepo-core:div class="col-md-6 pb-2" dependson="assignedTo">
               <alepo-core:div class="row assignedTo pt-4">
               		<label class="mr-3"><alepo-core:message key="ASSIGNED_TO" dependson="assignedTo"/></label>
               		<input type="radio" id="toDepartment" name="assignedTo" value="0" onchange="assignedToRadioButtonValidation()" checked="checked" class="mr-1"/>
					<% if(recordId==0){%>
						<alepo-core:message key="DEPARTMENT" dependson="assignedTo"/>&nbsp;&nbsp;&nbsp;
					<%}else{
						if(!troubleTicketEscalationRule.getAssignedTo()){
						%>
						<alepo-core:message key="DEPARTMENT" dependson="assignedTo"/>&nbsp;&nbsp;&nbsp;
						<%
                    	}
					}%>
					<input type="radio" id="toAffiliate" name="assignedTo" value="1" onchange="assignedToRadioButtonValidation()" class="mr-1"/>
					<% if(recordId==0){%>
						<alepo-core:message key="AFFILIATE" dependson="assignedTo"/>
					<%}
					else{
						if(troubleTicketEscalationRule.getAssignedTo()){
					%>
						<alepo-core:message key="AFFILIATE" dependson="assignedTo"/>
					<%
						}
					}%>
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="col-md-6 pb-2" dependson="categoryIndex">
               <alepo-core:div class="row">
               		<label><alepo-core:message key="ETESCALATION_CATEGORY_NAME" dependson="categoryIndex"/></label>
               </alepo-core:div>
               <alepo-core:div class="row">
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
               </alepo-core:div>
            </alepo-core:div>
          </div>
         </div>
          <div class="col-6">
          <div class="row">
            <alepo-core:div class="col-md-12 pb-2" dependson="subCategoryIndex">
               <alepo-core:div class="row">
					<label><alepo-core:message key="ETESCALATION_SUBCATEGORY_NAME" dependson="subCategoryIndex"/></label>
               </alepo-core:div>
               <alepo-core:div class="row">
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
               </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="col-md-12 pb-2" dependson="escalationTime">
               <alepo-core:div class="row">
					<label><alepo-core:message key="ETESCALATION_ESCALATIONTIME" dependson="escalationTime"/></label>
               </alepo-core:div>
               <alepo-core:div class="row">
					<c:choose>
						<c:when test="${recordId!=0}">
							<alepo-core:input name="escalationTime" id="escalationTime" value="<%=troubleTicketEscalationRule.getEscalationTime()%>" class="digits escalationTime" min="1"/>
						</c:when>
						<c:otherwise>
							<alepo-core:input name="escalationTime" id="escalationTime" size="39" class="digits escalationTime" min="1"/>
						</c:otherwise>
					</c:choose>
               </alepo-core:div>
            </alepo-core:div>
			<alepo-core:div class="col-md-12 pb-2 autoAssignTo" dependson="autoAssignTo">
               <alepo-core:div class="row">
					<label><alepo-core:message key="ETESCALATION_AUTOASSIGNTO" dependson="autoAssignTo"/><font color="red">*</font></label>	
               </alepo-core:div>
               <alepo-core:div class="row">
					<c:choose>
						<c:when test="${recordId!=0}">
							<select name="autoAssignTo" id="autoAssignTo" onchange="setUserRoles()" class="autoAssignTo"></select>
						</c:when>
						<c:otherwise>
							<alepo-core:select name="autoAssignTo" id="autoAssignTo" onchange="setUserRoles()" class="autoAssignTo"></alepo-core:select>
						</c:otherwise>
					</c:choose>
               </alepo-core:div>
            </alepo-core:div>
         </div>
        </div>
        <div class="col-6">
        	<div id="categoryDetailsSection">
	        	<alepo-core:div class="row pb-4 pt-4" dependson="ttSubcategoryPriority">
	        		<div class="col-2 pl-0">
						<label><alepo-core:message key="TROUBLETICKETSUBCATEGORY_PRIORITY" dependson="ttSubcategoryPriority"/></label>
					</div>
					<div class="col-6">
						<label for="ttSubcategoryPriority"></label>
					</div>
	            </alepo-core:div>
	            <alepo-core:div class="row pb-4" dependson="ttSubcategorySeverity">
	            	<div class="col-2 pl-0">
						<label><alepo-core:message key="TROUBLETICKETSUBCATEGORY_SEVERITY" dependson="ttSubcategorySeverity"/></label>
					</div>
					<div class="col-6">
						<label for="ttSubcategorySeverity"></label>
					</div>
	            </alepo-core:div>
	            <alepo-core:div class="row userGroup pb-4" dependson="userGroup">
	            	<div class="col-2 pl-0">
						<label><alepo-core:message key="ETESCALATION_USERGROUP" dependson="userGroup"/></label>
					</div>
					<div class="col-6">
						<label for="userGroup"></label>
					</div>
	            </alepo-core:div>
	            <alepo-core:div class="row pb-4">
	            	<div class="col-2 pl-0">
						<label><alepo-core:message key="ETESCALATION_USER_ROLE" dependson="autoAssignTo"/></label>
					</div>
					<div class="col-9">
						<label for="userRoles" class="wraptext"></label>
					</div>
	            </alepo-core:div>
            </div>
        </div>
      </div>
     </div>
      <alepo-core:div class="actions alepo-card-footer mx-2">
      	<c:choose>
        	<c:when test="${recordId==0}">
            	<alepo-core:submit id="save-button" languageKey="SAVE" dependson="save" class="submitbutton" iconClass="fa-solid fa-floppy-disk btn-icon" onclick="formValidation();"/>
				<button id="reset-button" type="button" onclick="resetForm('troubleTicketEscalationRule-fm');">
					<i class="fas fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
				</button>
            </c:when>
            <c:otherwise>
            	<alepo-core:submit id="update-button" languageKey="UPDATE" dependson="update"  iconClass="fa-solid fa-floppy-disk btn-icon" class="submitbutton" onclick="formValidation();"/>
			</c:otherwise>
        </c:choose>
		  <button class="cancel-button" onclick="closeForm('<%=renderURL.toString()%>')"><i class="fas fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
		  </button>
      </alepo-core:div>
   </form>
</div>
