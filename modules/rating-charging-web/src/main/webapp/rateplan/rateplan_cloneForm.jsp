<%@ include file="../init.jsp"%>
<%
PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
editURL.setWindowState(LiferayWindowState.NORMAL);
editURL.setParameter("mvcPath","/rateplan/rateplan_edit.jsp");
editURL.setParameter("CMD","edit");
editURL.setParameter("recId","recId_value");
editURL.setParameter("ENTITY",RatePlan.class.getName());

actionURL2.setParameter("ENTITY",RatePlan.class.getName());
actionURL2.setParameter("CMD","cloneRatePlan");
%>
<script>
jQuery(document).ready(function() 
{ 
			makeAjaxSubmit('alepo-ratePlanClone-fm', false, true);
});
function onSuccessExecute(data)	
{
	if(data.statusCode == 0) 
	{
		var url="<%= editURL %>";
		url=url.replace('recId_value',data.entity.RatePlanIndex);
		window.open(url,"_parent");
	}
}
</script>
<div class="container-fluid">
	<form id="alepo-ratePlanClone-fm" name="fm" action="<%=actionURL2 %>" method="POST">
	<input type="hidden" name="<portlet:namespace/>ratePlanIndexForClone" id="ratePlanIndexForClone" value="<%=request.getParameter("ratePlanIndexForClone") %>" />
		<alepo-core:div class="taglib-search-iterator">
		    <alepo-core:div class="row px-4" valign="top" dependson="name">
		        <alepo-core:div class="col-md-6 pb-2">
		            <alepo-core:div class="row">
		                <label><alepo-core:message key="RATEPLAN_NAME" dependson="name"/></label>
		            </alepo-core:div>
		            <alepo-core:div class="row">
		                <alepo-core:input class="" id="ratePlanName" dependson="name" name="name" maxlength="50"/>
		            </alepo-core:div>
		        </alepo-core:div>
		    </alepo-core:div>
		    <alepo-core:div class="row px-4" dependson="ratingGroupIdentifier">
		        <alepo-core:div class="col-md-6 pb-2">
		            <alepo-core:div class="row">
		                <label><alepo-core:message key="RATEPLAN_RATINGIDENTIFIER"/></label>
		            </alepo-core:div>
		            <alepo-core:div class="row">
		                <input type="text" name="ratingGroupIdentifier" size="39" value="" class="number" maxchars="11"/>
		            </alepo-core:div>
		        </alepo-core:div>
		    </alepo-core:div>
		    <alepo-core:div class="row px-4" dependson="serviceIdentifier">
		        <alepo-core:div class="col-md-6 pb-2">
		            <alepo-core:div class="row">
		                <label><alepo-core:message key="RATEPLAN_SERVICEIDENTIFIER"/></label>
		            </alepo-core:div>
		            <alepo-core:div class="row">
		                <input type="text" name="serviceIdentifier" size="39" value="" class="number" maxchars="11"/>
		            </alepo-core:div>
		        </alepo-core:div>
		    </alepo-core:div>
		</alepo-core:div>
	<br/>
	<br/>
    <div class="actions alepo-card-footer pt-3 mr-0 pr-0">
		<alepo-core:submit class="save-button" languageKey="SAVE"  dependson="save"/>
		<alepo-core:button class="cancel-button" languageKey="CANCEL"  onclick="Liferay.Popup.close(this);"/>
	</div>
	 </form>
</div>