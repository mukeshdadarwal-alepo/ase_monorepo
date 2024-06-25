<%@ include file="../init.jsp"%>

<%
	String cugId = (String) request.getParameter("cugId");
    actionURL.setParameter("mvcPath", "/cugmember/cugmember_form.jsp");
    actionURL.setParameter("CMD","addCugMember");
    request.setAttribute("actionURL", actionURL);
%>
<script type="text/javascript">
	jQuery(document).ready(function()
	{
		makeAjaxSubmit("alepo-cugmember-fm", false, true);
	});
	function onSuccessExecute(data) 
	{
		oTableCugMember.draw(true);
	}
</script>
<div class="container-fluid">
    <form id="alepo-cugmember-fm" name="<portlet:namespace/>fm"action="<%=actionURL%>" method="POST">
	<input type="hidden" name="primaryCheckColumns" value="cugId,msisdnNumber">
    <div class="colapse-section">
            <div class="row px-4 taglib-search-iterator">
               <alepo-core:div dependson="cugId" class="col-sm-6 pb-2">
                    <div class="row">
                        <label><alepo-core:message key="cugId" dependson="cugId"/></label>
                        <input  id="cugHiddenId" type="hidden" name="<portlet:namespace/>cugId" value="<%=cugId%>"/>
						<b id="cugId"  name="cugId"> : <%=cugId%></b>
                    </div>
                </alepo-core:div>
                <alepo-core:div dependson="msisdnNumber" class="col-sm-6 pb-2">
                    <div class="row">
						<label><alepo-core:message key="msisdnNumber" dependson="msisdnNumber"/></label>
                    </div>
                    <div class="row">
                       <input type="text" id="msisdnNumberId" name="<portlet:namespace/>msisdnNumber" size="30" maxchars="16" class="digits required" />
                    </div>
                </alepo-core:div>
        	</div>
        <br>
        <div class="actions alepo-card-footer pt-3 mr-0 pr-0">
            <button type="submit" id="save-button" dependson="save-cugmember-button">
              <i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="SAVE"/>
            </button>
		    <button type="button" id="reset-button" onclick="resetForm('alepo-cugmember-fm');">
              <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
            </button>
		    <button type="button" id="cancel-button" onclick="Liferay.Popup.close(this);">
              <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
            </button>
        </div>
    </div>
    </form>
</div>