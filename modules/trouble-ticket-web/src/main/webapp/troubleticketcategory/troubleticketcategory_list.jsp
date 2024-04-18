<%
	long plidVal1=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticketsubcategory_WAR_troubleticket"); 
	long plidVal2=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticketcategory_WAR_troubleticket");
	PortletURL addQyeryTypeURL = new PortletURLImpl(request, "troubleticketsubcategory_WAR_troubleticket", plidVal1, PortletRequest.RENDER_PHASE);
	PortletURL editQyeryTypeURL = new PortletURLImpl(request, "troubleticketsubcategory_WAR_troubleticket", plidVal1, PortletRequest.RENDER_PHASE);
	String strutsPath = "/ase/troubleticketsubcategory_action";
	addQyeryTypeURL.setParameter("mvcPath", "/troubleticketcategory/troubleticketsubcategory_form.jsp");
	addQyeryTypeURL.setParameter("CMD", "form");
	addQyeryTypeURL.setWindowState(LiferayWindowState.POP_UP);
	editQyeryTypeURL.setParameter("mvcPath", "/troubleticketcategory/troubleticketsubcategory_edit.jsp");
	editQyeryTypeURL.setParameter("CMD", "edit");
	editQyeryTypeURL.setWindowState(LiferayWindowState.POP_UP);
	String strutsActionPath1 = "/ase/troubleticketcategory_action";
	renderURL.setParameter("mvcPath", "/troubleticketcategory/troubleticketcategory_form.jsp");
	renderURL.setParameter("ENTITY", TroubleTicketCategory.class.getName());	
	renderURL.setParameter("CMD", "form");
	renderURL.setWindowState(LiferayWindowState.POP_UP);
	ResourceURL ttCategoryURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
    ttCategoryURL.setParameter("BLOCK_MODE", "true");
    Map<String, String> ticketTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTType");
%>
<script type="text/javascript">
	function onSuccessExecute(data){
		oTableCategory.draw(false);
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
		table.SYS.CONFIGVALUE=priority,
		table.B.TTType"
	languageKeyPrefix="TROUBLETICKETSCATEGORY"
	entityClass="<%=TroubleTicketSubcategory.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	sAjaxSource="<%=ttCategoryURL.toString() %>"
	hidddenColumnsIndex="1,4,6,8,9"
	deleteKeyColumnIndex="1">
	<searchColumnCriterias columnName="table.B.TTType">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.B.TTType">
			  <%=SearchCriteriasHelper.getCriteriaByMap(ticketTypeMap, true) %>			
	</searchColumnValues>
	<fnrender columnIndex="2"> 
		return '<a href="javascript:;;" onclick="updateQueryType('+row['TTSUBCATEGORYINDEX']+')">'+row['TTSUBCATEGORYNAME']+'</a>';
	</fnrender>
	<fnrender columnIndex="8">
	  return '<div style= "word-wrap: break-word; width: 100px">'+row['TTCATEGORYDESCRIPTION']+'</div>';
	</fnrender>
	<rowGroupingJS>
			rowGrouping({
			iGroupingColumnIndex: 3,
			bExpandableGrouping:true,
			sEmptyGroupLabel:'N/A',
			sGroupLabelPrefix:'<a href="javascript:;;" style="float:right;" onclick="updateCategory(this)" /><liferay-ui:message key="UPDATE" /></a>'+'<a name="delete" href="javascript:;;" style="float:right;width:80px" onclick="deleteCategory(this)" /><liferay-ui:message key="DELETE" /></a>'
		});
	</rowGroupingJS>
	<actionHTML> 
		<input id="add-querytype-button"  class="add-button" type="Button" value="<liferay-ui:message key="ADD_SUBCATEGORY"/>" onClick="modalPopup('<liferay-ui:message key="ADD_SUBCATEGORY"/>', '<%=addQyeryTypeURL.toString()%>');" />
	</actionHTML>
</alepo-datatable:datatable>
<script language="javaScript">
	function updateCategory(elem)
	{
		var categoryName = $(elem).parent().text().replace('<liferay-ui:message key="UPDATE" /><liferay-ui:message key="DELETE" />',"");
		modalPopup('Edit category','<%=renderURL.toString()%>&ttCategoryName='+categoryName);
		oTableCategory.draw();
		return false;
	}
	function updateQueryType(id)
	{
		modalPopup('Edit Sub Category','<%=editQyeryTypeURL%>&recId='+id);
		oTableCategory.draw();
		return false;
	}
	function deleteCategory(elem)
	{
		if(!confirm("Are you sure that you want to delete this record ?.")){
			return false;
		}else{
			var categoryName = $(elem).parent().text().replace('<liferay-ui:message key="UPDATE" /><liferay-ui:message key="DELETE" />',"");
			var previousrequest=$.post('<liferay-portlet:actionURL  windowState="<%= LiferayWindowState.POP_UP.toString() %>" plid="<%=plidVal2 %>" 	portletName="troubleticketcategory_WAR_troubleticket"><liferay-portlet:param /><liferay-portlet:param name="CMD" value="delete"/>
					</liferay-portlet:actionURL >&deleteCategory='+categoryName+'',function(data){
						var json = JSON.parse(data);
						JSON.stringify(json);
						if(json.statusCode=='0'){
							$(".actions").append('</br><span id="success" class="response portlet-msg-success"></span>');
							$('#success').text(json.statusText);
							$('#failure').hide();
							$('#warning').hide();
						}else if(json.statusCode=='10110'){
							$(".actions").append('</br><span id="warning" class="response portlet-msg-alert" ></span>');
							$('#warning').text(json.statusText);
							$('#success').hide();
							$('#failure').hide();
						}else{
							$(".actions").append('</br><span id="failure" class="response portlet-msg-error"></span>');
							$('#failure').text(json.statusText);
							$('#success').hide();
							$('#warning').hide();
						}
			});
		}
		oTableCategory.draw();
	}
	$().ready(function(){
		oTableCategory.draw();
	});
</script>