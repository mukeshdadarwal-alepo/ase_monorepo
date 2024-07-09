<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.administrator.service.*"%>
<%
	String pNameCategory = "troubleticketcategory_WAR_troubleticket"; 
	long plidValCategory=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pNameCategory);
	
	String pNameSubcategory = "troubleticketsubcategory_WAR_troubleticket"; 
	long plidValSubcategory=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pNameSubcategory);
	
	PortletURL addQyeryTypeURL = PortletURLFactoryUtil.create(request, pNameSubcategory, plidValSubcategory, PortletRequest.RENDER_PHASE);
	addQyeryTypeURL.setParameter("mvcPath", "/troubleticketcategory/troubleticketsubcategory_form.jsp");
	addQyeryTypeURL.setParameter("CMD", "form");
	addQyeryTypeURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL editQyeryTypeURL = PortletURLFactoryUtil.create(request, pNameSubcategory, plidValSubcategory, PortletRequest.RENDER_PHASE);
	editQyeryTypeURL.setParameter("mvcPath", "/troubleticketcategory/troubleticketsubcategory_edit.jsp");
	editQyeryTypeURL.setParameter("CMD", "edit");
	editQyeryTypeURL.setWindowState(LiferayWindowState.POP_UP);
	
	renderURL.setParameter("mvcPath", "/troubleticketcategory/troubleticketcategory_form.jsp");
	renderURL.setParameter("ENTITY", TroubleTicketCategory.class.getName());	
	renderURL.setParameter("CMD", "form");
	renderURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL deleteCategoryURL = PortletURLFactoryUtil.create(request, pNameCategory, plidValCategory, PortletRequest.ACTION_PHASE);
	deleteCategoryURL.setParameter("CMD", "delete");
	
	
    Map<String, String> ticketTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTType");
    Map<String, String> priorityMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTpriority");
%>
<script type="text/javascript">
	function onSuccessExecute(data){
		oTableCategory.draw(false);
	}
	
	function updateCategory(elem)
	{
		var categoryName = $(elem).parent().text().replace('<liferay-ui:message key="UPDATE" /><liferay-ui:message key="DELETE" />',"");
		modalPopup('<liferay-ui:message key="EDIT_CATEGORY" />','<%=renderURL.toString()%>&ttCategoryName='+categoryName, '450', '450');
		oTableCategory.draw();
		return false;
	}
	
	function updateQueryType(id)
	{
		modalPopup('<liferay-ui:message key="EDIT_SUB_CATEGORY" />','<%=editQyeryTypeURL%>&recId='+id, '1000', '700');
		oTableCategory.draw();
		return false;
	}
	
	function deleteCategory(elem)
	{
		if(!confirm("Are you sure that you want to delete this record ?")){
			return false;
		}else{
			var categoryName = $(elem).parent().text().replace('<liferay-ui:message key="UPDATE" /><liferay-ui:message key="DELETE" />',"");
			var previousrequest=$.post('<%=deleteCategoryURL.toString()%>&deleteCategory='+categoryName+'',function(data){
						if(data.statusCode=='0'){
							showSuccessAlert('',data.statusText);
						}else if(data.statusCode=='10110'){
							showWarningAlert(data.statusText);
						}else{
							showErrorAlert('',data.statusText);
						}
			});
		}
		oTableCategory.draw();
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableCategory"
	datatableColumns="CHECKBOX,
		table.A.TTSUBCATEGORYINDEX,
		table.A.TTSUBCATEGORYNAME,
		table.B.TTCATEGORYNAME,
		table.B.TTCATEGORYINDEX,
		table.SYS.CONFIGVALUE@priority,
		table.A.TTSUBCATEGORYSEVERITY,
		table.A.ESTIMATEDHOURSTOCLOSE,
		table.B.TTCATEGORYDESCRIPTION,
		table.B.TTType"
	queryId="troubleticket.categoryquery"
	searchColumns="
		table.B.TTCATEGORYNAME,
		table.A.TTSUBCATEGORYNAME,
		table.SYS.CONFIGKEY@priority,
		table.B.TTType"
	languageKeyPrefix="TROUBLETICKETSCATEGORY"
	entityClass="<%=TroubleTicketSubcategory.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath="/troubleticketcategory/troubleticketcategory_form.jsp"
	hiddenColumnsIndex="1,3,4,6,8,9"
	deleteKeyColumnIndex="1"
	aaSorting="[[ 3, 'asc' ],[ 2, 'asc' ]]"
	popupWidthHeight = "450,450">
	<searchColumnCriterias columnName="table.B.TTType">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.B.TTType">
			  <%=SearchCriteriasHelper.getCriteriaByMap(ticketTypeMap, true) %>			
	</searchColumnValues>
	<searchColumnCriterias columnName="table.SYS.CONFIGKEY">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.SYS.CONFIGKEY">
			<%=SearchCriteriasHelper.getCriteriaByMap(priorityMap, true) %>
	</searchColumnValues>
	<fnrender columnIndex="2"> 
		if(row['TTSUBCATEGORYNAME'] !== '')
		{
			return '<a href="javascript:;;" onclick="updateQueryType('+row['TTSUBCATEGORYINDEX']+')">'+row['TTSUBCATEGORYNAME']+'</a>';
		}
		else
		{
			return '';
		}
	</fnrender>
	<fnrender columnIndex="8">
	  	return '<div style= "word-wrap: break-word; width: 100px">'+row['TTCATEGORYDESCRIPTION']+'</div>';
	</fnrender>
	<rowGroupingJS columnName="TTCATEGORYNAME">
			return group + '<a href="javascript:;;" style="float:right;" onclick="updateCategory(this)" /><liferay-ui:message key="UPDATE" /></a>'+
						   '<a name="delete" href="javascript:;;" class="mr-4" style="float:right;" onclick="deleteCategory(this)" /><liferay-ui:message key="DELETE" /></a>';
	</rowGroupingJS>
	<actionHTML> 
		<button id="add-querytype-button" class="add-button d-flex" type="button" style="align-items:center;" onclick="modalPopup('<liferay-ui:message key="ADD_SUBCATEGORY"/>', '<%=addQyeryTypeURL.toString()%>', '1000', '700');"><i class="fas fa-plus btn-icon"></i><liferay-ui:message key="ADD_SUBCATEGORY" />
        </button>
	</actionHTML>
</alepo-datatable:datatable>
