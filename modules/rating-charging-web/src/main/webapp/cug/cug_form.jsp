<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.HttpUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.CUG"/>

<%
    CUG cug = null;
    String recId = request.getParameter("recId");
    renderURL.setParameter("struts_action","/ase/cug_action");
    actionURL.setParameter("struts_action", "/ase/cug_action");
    actionURL.setParameter("ENTITY", CUG.class.getName());	
    if(recId == null)
    {
	   	actionURL.setParameter("CMD", "addCug");
		cug = CUGLocalServiceUtil.createCUG(recId);
    }
    else
    {
        actionURL.setParameter("CMD", "updateCug");
		cug = CUGLocalServiceUtil.getCUG(recId);
    }
    request.setAttribute("cug",cug);
%>

<script type="text/javascript">
	var cugId = "<%=recId%>" ;
	jQuery(document).ready(function()
	{
		if(cugId != 'null')
		{
			$("#cug").attr('readonly','readonly');
		}
		makeAjaxSubmit("alepo-cug-fm", false, true);
	});

	function navigateToListPage()
	{
		location.href='<%=renderURL.toString()%>'
	}
	
	function onSuccessExecute(data) 
	{	
		$('#reset-button').hide();
		$('.add-button').removeAttr("disabled");		
		$("#cugIdAdded").val(data.entity.CugId);
		jQuery("label[for='cug']").html($("#cug").val());
		$("#cug").attr('readonly','readonly');
		oTableCugMember.fnDraw(true);
	}
</script>
<form id="alepo-cug-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<fieldset>
		<legend><big><alepo-core:message key="CUG_CUG" /></big></legend>
		<table class="taglib-search-iterator" width="100%">
		<input type="hidden" name="<portlet:namespace/>cugId"  value="<%=recId %>" />
			<tr valign="top">
				<alepo-core:td>
					<table class="taglib-search-iterator">
						<alepo-core:tr dependson="cugId">
							<alepo-core:td>
								<label><alepo-core:message key="cugId" dependson="cugId" /></label>
							</alepo-core:td>
							<alepo-core:td style="display: inline-block; margin-right: 72em;">
								<input type="text" id="cug" name="cugId" maxlength="28" value="${cug.cugId}"  size="39" class="required">
								<input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="cugId">
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="cugDescription" >
							<alepo-core:td>
								<label><alepo-core:message key="CUG_CUG_DESCRIPTION" dependson="cugDescription" /></label>
							</alepo-core:td>
							<alepo-core:td style="display: inline-block; margin-right: 72em;">
								<alepo-core:textarea name="cugDescription" maxlength="128" >${cug.cugDescription}</alepo-core:textarea>
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
			</tr>
		</table>
		<br />
		<hr>
		<br />
		<div class="actions">		
		<%if(recId == null){%>
			<alepo-core:submit id="save-button"  languageKey="SAVE" class="add-button" dependson="save-cug-button"/>
			<input id="reset-button" type="button" value="<liferay-ui:message key="RESET" />" onclick="resetForm('alepo-cug-fm');" />
		<%}else{%>
			<alepo-core:submit id="save-button"  languageKey="UPDATE" class="add-button" dependson="update-cug-button"/>
		<%}%>
			<alepo-core:button class="cancel-button"  languageKey="CANCEL" onclick="navigateToListPage()"/> 
		</div>
	</fieldset>
</form>
<input type="hidden" id="cugIdAdded" value="${cug.cugId}"/>
<fieldset>
	 <div class="colapse-section">
	 <jsp:include page="../cugmember/cugmember_list.jsp"></jsp:include>
	 </div>
</fieldset>
<br />
<br />

