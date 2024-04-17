<%
	long plidVal1=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticketsubcategory_WAR_troubleticket"); 
	PortletURL addURL = new PortletURLImpl(request, "troubleticketsubcategory_WAR_troubleticket", plidVal1, PortletRequest.RENDER_PHASE);
	String strutsPath = "/ase/troubleticketsubcategory_action";
	addURL.setParameter("mvcPath", "/troubleticketcategory/troubleticketsubcategory_form.jsp");
	addURL.setParameter("CMD", "form");
	addURL.setParameter("category", GetterUtil.getString(request.getParameter("recId")));
	addURL.setWindowState(LiferayWindowState.POP_UP);
	ResourceURL ttsubcategoryURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
    ttsubcategoryURL.setParameter("BLOCK_MODE", "true");
%>
	<script>
		function onSuccessExecute(data){
			oTableSubcategory.draw(false);
		}
	</script>
<alepo-datatable:datatable tableIdentifier="oTableSubcategory"
	datatableColumns="checkbox,
					 table.a.ttsubcategoryIndex,
					 table.a.ttsubcategoryName,
					 table.a.ttsubcategoryPriority,
					 table.b.ttcategoryName,
					 table.a.estimatedHoursToClose"
	queryId="troubleticket.subcategoryquery"	
	searchColumns="
					table.ttsubcategoryName,
					table.ttsubcategoryPriority"
	languageKeyPrefix="TROUBLETICKETSUBCATEGORY"
	entityClass="<%=TroubleTicketSubcategory.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	sAjaxSource="<%=ttsubcategoryURL.toString() %>"
	deleteCMD="deleteSubCategory"
	hidddenColumnsIndex="1"
	deleteKeyColumnIndex="1">
	<searchColumnValues columnName="table.ttsubcategoryPriority">
			 =All,Normal=Normal,Low=Low,High=High,Emergency=Emergency
	</searchColumnValues>
	<searchColumnCriterias columnName="table.ttsubcategoryPriority">
	</searchColumnCriterias>
</alepo-datatable:datatable>
<script language="javascript">
	jQuery(document).ready(function () {
		$(".oTableSubcategory-list_addbutton").removeAttr('onClick');
		$(".oTableSubcategory-list_addbutton").click(function (){
			<%=plns.substring(0, plns.lastIndexOf("_"))%>addRecord();
		});
		oTableSubcategory.draw(true);
	});
	function <%=plns.substring(0, plns.lastIndexOf("_"))%>addRecord(){
			modalPopup("Add Subcategory",'<%=addURL.toString()%>');
			return false;
	    }
</script>