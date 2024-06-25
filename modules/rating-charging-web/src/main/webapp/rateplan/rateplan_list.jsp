<jsp:directive.include file="../init.jsp" />
<jsp:directive.include file= "ratePlan.js.jsp"/>
<jsp:directive.page import="com.alepo.se.taglib.datatable.SearchCriteriasHelper"/>

<% 
	List<RatePlan> ratePlanList = RatePlanLocalServiceUtil.getRatePlans(0, RatePlanLocalServiceUtil.getRatePlansCount());
	
	PortletURL deleteRatePlan = actionURL;
	deleteRatePlan.setParameter("CMD", "deleteRatePlan");
	deleteRatePlan.setParameter("ENTITY",RatePlan.class.getName());
	
	PortletURL cloneURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	cloneURL.setParameter("mvcPath","/rateplan/rateplan_edit.jsp");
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

<alepo-datatable:datatable tableIdentifier="oTableRatePlan"	
	datatableColumns="
		checkbox,
		table.rateplan.RATEPLANINDEX,
		table.rateplan.NAME,
		table.rateplan.DESCRIPTION,
		table.rateplan.QUOTA,
		table.rateplan.QUOTATHRESHOLD,
		table.rateplan.RATINGMETHOD,
		Clone"
	searchColumns="table.rateplan.NAME, table.rateplan.RATINGMETHOD"
	queryId="rateplan.list" 	
	languageKeyPrefix="RATEPLAN"
	entityClass="<%=RatePlan.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hiddenColumnsIndex="1" 
	deleteKeyColumnIndex="1"
	linkColumnIndex="2"
	addVisible="true"
	addMvcPath="/rateplan/rateplan_form.jsp"
	updateMvcPath="/rateplan/rateplan_edit.jsp"  
	deleteVisible="false" showUpdateLink="true" addUpdateWithPopup="false">
	
	<fnrender columnIndex="6">
		var ratingMethod = new Array("None. No usage rating", "Timeband based rate", "Non Timeband based rate");
		return ratingMethod[parseInt(row['RATINGMETHOD'])];
	</fnrender>
	<fnrender columnIndex="3">
		return '<div style= "word-wrap: break-word; width: 200px">'+row['DESCRIPTION']+'</div>';
	</fnrender>
	<fnrender columnIndex="7"> 
       	return '<a href="javascript:;" onclick=\'returnCloneURL("'+row['RATEPLANINDEX'] + '")\'><i class="fa-regular fa-clone gray-icon"></i></a>';
    </fnrender>
    	
	<searchColumnCriterias columnName="table.rateplan.NAME">        
	</searchColumnCriterias>
	<searchColumnValues columnName="table.rateplan.NAME">
         <%=SearchCriteriasHelper.getCriteriaByList(ratePlanList, "NAME", "NAME") %>
	</searchColumnValues>
	<searchColumnCriterias columnName="table.rateplan.RATINGMETHOD">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.rateplan.RATINGMETHOD">
         =All,0=None. No usage rating,1=Timeband based rate,2=Non Timeband based rate
	</searchColumnValues>
	
	<actionHTML>
		 <button type="button" id="oTableRatePlan_delete-button" class="delete-button float-right" onclick="deleteRatePlan();" style="display: none;">
           <i class="fa-regular fa-trash-can btn-icon"></i> <liferay-ui:message key="RATEPLAN_DELETE"/>
         </button>
	</actionHTML>
	
</alepo-datatable:datatable>