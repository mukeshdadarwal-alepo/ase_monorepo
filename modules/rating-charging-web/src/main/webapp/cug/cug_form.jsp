<jsp:directive.include file="../init.jsp"/>

<%
    CUG cug = null;
    String recId = request.getParameter("recId");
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
		oTableCugMember.draw(true);
	}
</script>
<div class="card">
        <form id="alepo-cug-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
        <h4 class="alepo-card-header generic-text-color"><alepo-core:message key="CUG_CUG" /></h4>
            <div class="alepo-card-body border-bottom card-border-color">
                <div class="row px-4 taglib-search-iterator">
                    <input type="hidden" name="<portlet:namespace/>cugId"  value="<%=recId %>" />
                   <alepo-core:div dependson="cugId" class="col-md-6 pb-2">
                        <div class="row">
                            <label><alepo-core:message key="cugId" dependson="cugId" /></label>
                        </div>
                        <div class="row">
                            	<input type="text" id="cug" name="cugId" maxlength="28" value="${cug.cugId}"  size="39" class="required">
								<input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="<liferay-ui:message key="cugId" />">
                        </div>
                    </alepo-core:div>
                    <alepo-core:div dependson="cugDescription" class="col-md-6 pb-2">
                        <div class="row">
                            <label><alepo-core:message key="CUG_CUG_DESCRIPTION" dependson="cugDescription" /></label>
                        </div>
                        <div class="row">
                            <alepo-core:textarea name="cugDescription" maxlength="128" >${cug.cugDescription}</alepo-core:textarea>
                        </div>
                    </alepo-core:div>
                </div>
            </div>
            <div class="actions alepo-card-footer p-3 mx-2">
                <%if(recId == null){%>
                    <button type="submit" id="save-button" class="add-button" dependson="save-cug-button">
                      <i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="SAVE"/>
                    </button>
                    <button type="button" id="reset-button" onclick="resetForm('alepo-cug-fm');">
                      <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
                    </button>
                <%}else{%>
                    <button type="submit" id="save-button" class="add-button" dependson="update-cug-button">
                      <i class="fa-solid fa-pencil btn-icon"></i> <alepo-core:message key="UPDATE"/>
                    </button>
                <%}%>
                    <button type="button" class="cancel-button" onclick="navigateToListPage()"><i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key="CANCEL"/>
                    </button>
            </div>
        </form>
</div>
<table class="taglib-search-iterator">
<alepo-core:div class="row">
	<alepo-core:div class="col-md-12 pb-2">
		<%if(recId != null){%>
			<b><liferay-ui:message key="cugId" /> </b>:&nbsp;<label><%=recId%></label>
		<%}else{%>
			<b><liferay-ui:message key="cugId" /> </b>:&nbsp;<label for="cug"></label>
		<%}%>
	</alepo-core:div>
</alepo-core:div>
</table>
<input type="hidden" id="cugIdAdded" value="${cug.cugId}"/>
<div class="colapse-section">
	 <jsp:include page="/cugmember/cugmember_list.jsp"></jsp:include>
</div>