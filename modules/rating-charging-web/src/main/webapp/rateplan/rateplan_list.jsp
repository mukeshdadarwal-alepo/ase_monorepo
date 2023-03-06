<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil" />
<jsp:directive.page import="com.liferay.portal.kernel.util.HttpUtil"/>

<jsp:directive.page import="com.alepo.se.taglib.datatable.SearchCriteriasHelper"/>
<jsp:directive.page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"/>
<jsp:directive.page import="com.alepo.se.crm.rc.model.RatePlan"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.include file= "ratePlan.js.jsp"/>

<% 
	List<RatePlan> ratePlanList = RatePlanLocalServiceUtil.getRatePlans(0, RatePlanLocalServiceUtil.getRatePlansCount());

	String strutsPath = "/ase/rateplan_action";
	
	renderURL.setParameter("struts_action", strutsPath);
	renderURL.setParameter("CMD", "form");
	renderURL.setParameter("recId","value");
	renderURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL deleteRatePlan = actionURL;
	deleteRatePlan.setParameter("struts_action", strutsPath);
	deleteRatePlan.setParameter("CMD", "deleteRatePlan");
	deleteRatePlan.setParameter("ENTITY",RatePlan.class.getName());
	
	PortletURL cloneURL = renderResponse.createRenderURL();
	cloneURL.setParameter("struts_action",strutsPath);
	cloneURL.setParameter("CMD","clone");
	cloneURL.setParameter("recId","recId_value");
%>

<script>
	function deleteRatePlan()
	{
		javascript:confirmDelRecords('delmultiple', '<%=deleteRatePlan.toString()%>',
				oTableRatePlan,'','Deleting this records will Delete associated Rate Plan Periods!! Are you sure you want to delete records?','json');
	}
	
	function returnCloneURL(pKey)
	{
		var url="<%= cloneURL %>";
		url=url.replace('recId_value',pKey);
		window.location=url;
		return url;
	}
</script>

<alepo-core:help name="rateplan-guide"/>

<alepo-datatable:datatable tableIdentifier="oTableRatePlan"	
	datatableColumns="
		table.rateplan.RATEPLANINDEX,
		table.rateplan.NAME,
		table.rateplan.DESCRIPTION,
		table.rateplan.QUOTA,
		table.rateplan.QUOTATHRESHOLD,
		table.rateplan.RATINGMETHOD,
		clone,
		checkbox"
	searchColumns="table.rateplan.NAME, table.rateplan.RATINGMETHOD"
	queryId="rateplan.list" 	
	languageKeyPrefix="RATEPLAN"
	entityClass="<%=RatePlan.class.getName()%>"
	hidddenColumnsIndex="0" 
	addVisible="true" 
	deleteVisible="false" showUpdateLink="true" addUpdateWithPopup="false">
	<fnrender columnIndex="5">
		var ratingMethod = new Array("None.No usage rating", "Timeband based rate", "Non Timeband based rate");
		var arrayIndex = parseInt(oObj.aData[5]);
		return ratingMethod[arrayIndex];
	</fnrender>
	<fnrender columnIndex="2">
		return '<div style= "word-wrap: break-word; width: 200px">'+oObj.aData[2]+'</div>';
	</fnrender>
	<fnrender columnIndex="6"> 
        return '<a href="javascript: ;;" onclick=returnCloneURL("'+oObj.aData[0]+'") >Clone</a>';
    </fnrender>	
	<searchColumnCriterias columnName="table.rateplan.NAME">        
	</searchColumnCriterias>
	<searchColumnValues columnName="table.rateplan.NAME">
         <%=SearchCriteriasHelper.getCriteriaByList(ratePlanList, "NAME", "NAME") %>
	</searchColumnValues>
	<searchColumnCriterias columnName="table.rateplan.RATINGMETHOD">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.rateplan.RATINGMETHOD">
         =All,0=None.No usage rating,1=Timeband based rate,2=Non Timeband based rate
	</searchColumnValues>
	<actionHTML>
		 <input class="delete-button" type="Button" value="<liferay-ui:message key="RATEPLAN_DELETE"/>" onClick="deleteRatePlan();" style="display: none;" />
	</actionHTML>
</alepo-datatable:datatable>