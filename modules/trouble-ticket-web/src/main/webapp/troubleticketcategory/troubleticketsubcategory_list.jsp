<%
	long plidVal1=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticketsubcategory_WAR_troubleticket5231"); 
	PortletURL addURL = new PortletURLImpl(request, "troubleticketsubcategory_WAR_troubleticket5231", plidVal1, PortletRequest.RENDER_PHASE);
	String strutsPath = "/ase/troubleticketsubcategory_action";
	addURL.setParameter("struts_action", strutsPath);
	addURL.setParameter("CMD", "form");
	addURL.setParameter("category", GetterUtil.getString(request.getParameter("recId")));
	addURL.setWindowState(LiferayWindowState.POP_UP);
	ResourceURL ttsubcategoryURL = renderResponse.createResourceURL();
    ttsubcategoryURL.setParameter("BLOCK_MODE", "true");
%>
	<script>
		function onSuccessExecute(data){
			oTableSubcategory.fnDraw(false);
		}
	</script>
<alepo-datatable:datatable tableIdentifier="oTableSubcategory"
	datatableColumns="table.a.ttsubcategoryIndex,
					 table.a.ttsubcategoryName,
					 table.a.ttsubcategoryPriority,
					 table.b.ttcategoryName,
					 table.a.estimatedHoursToClose,
					 checkbox"
	queryId="troubleticket.subcategoryquery"	
	searchColumns="
					table.ttsubcategoryName,
					table.ttsubcategoryPriority"
	languageKeyPrefix="TROUBLETICKETSUBCATEGORY"
	entityClass="<%=TroubleTicketSubcategory.class.getName() %>"
	sAjaxSource="<%=ttsubcategoryURL.toString() %>"
	deleteCMD="deleteSubCategory"
	hidddenColumnsIndex="0">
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
		oTableSubcategory.fnDraw(true);
	});
	function <%=plns.substring(0, plns.lastIndexOf("_"))%>addRecord(){
			popup("Add Subcategory",'<%=addURL.toString()%>');
			return false;
	    }
</script>