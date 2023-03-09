<%@page import="java.util.Map"%>
<%@page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="java.util.HashMap"%>
<%@page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"%>
<%@page import="com.alepo.product.ase.model.TroubleTicketCategory"%>
<%@page import="com.alepo.product.ase.model.TroubleTicketSubcategory"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%
	long plidVal1=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticketsubcategory_WAR_troubleticket5231"); 
	long plidVal2=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "troubleticketcategory_WAR_troubleticket5231");
	
	PortletURL addQyeryTypeURL = new PortletURLImpl(request, "troubleticketsubcategory_WAR_troubleticket5231", plidVal1, PortletRequest.RENDER_PHASE);
	PortletURL editQyeryTypeURL = new PortletURLImpl(request, "troubleticketsubcategory_WAR_troubleticket5231", plidVal1, PortletRequest.RENDER_PHASE);
	
	String strutsPath = "/ase/troubleticketsubcategory_action";
	addQyeryTypeURL.setParameter("struts_action", strutsPath);
	addQyeryTypeURL.setParameter("CMD", "form");
	addQyeryTypeURL.setWindowState(LiferayWindowState.POP_UP);
	
	editQyeryTypeURL.setParameter("struts_action", strutsPath);
	editQyeryTypeURL.setParameter("CMD", "edit");
	editQyeryTypeURL.setWindowState(LiferayWindowState.POP_UP);
	
	String strutsActionPath1 = "/ase/troubleticketcategory_action";
	renderURL.setParameter("struts_action", strutsActionPath1);
	renderURL.setParameter("ENTITY", TroubleTicketCategory.class.getName());	
	renderURL.setParameter("CMD", "form");
	renderURL.setWindowState(LiferayWindowState.POP_UP);
	
	ResourceURL ttCategoryURL = renderResponse.createResourceURL();
    ttCategoryURL.setParameter("BLOCK_MODE", "true");
    Map<String, String> ticketTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","TTType");
%>
<script type="text/javascript">
	function onSuccessExecute(data){
		oTableCategory.fnDraw(false);
	}
</script>
			
<alepo-datatable:datatable tableIdentifier="oTableCategory"
	datatableColumns="table.A.TTSUBCATEGORYINDEX,
		table.A.TTSUBCATEGORYNAME,
		table.B.TTCATEGORYNAME,
		table.B.TTCATEGORYINDEX,
		table.SYS.CONFIGVALUE@priority,
		table.A.TTSUBCATEGORYSEVERITY,
		table.A.ESTIMATEDHOURSTOCLOSE,
		table.B.TTCATEGORYDESCRIPTION,
		table.B.TTType,
		CHECKBOX"
	queryId="troubleticket.categoryquery"
	searchColumns="
		table.B.TTCATEGORYNAME,
		table.A.TTSUBCATEGORYNAME,
		table.SYS.CONFIGVALUE=priority,
		table.B.TTType"
	languageKeyPrefix="TROUBLETICKETSCATEGORY"
	entityClass="<%=TroubleTicketSubcategory.class.getName() %>"
	sAjaxSource="<%=ttCategoryURL.toString() %>"
	hidddenColumnsIndex="0,3,5,7,8">
	<searchColumnCriterias columnName="table.B.TTType">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.B.TTType">
			  <%=SearchCriteriasHelper.getCriteriaByMap(ticketTypeMap, true) %>			
	</searchColumnValues>
	<fnrender columnIndex="1"> 
		return '<a href="javascript:;;" onclick="updateQueryType('+oObj.aData[0]+');">'+oObj.aData[1]+'</a>';
	</fnrender>
	
	<fnrender columnIndex="7">
	  return '<div style= "word-wrap: break-word; width: 100px">'+oObj.aData[7]+'</div>';
	</fnrender>
	<rowGroupingJS>
			rowGrouping({
			iGroupingColumnIndex: 2,
			bExpandableGrouping:true,
			sEmptyGroupLabel:'N/A',
			sGroupLabelPrefix:'<a href="javascript:;;" style="float:right;" onclick="updateCategory(this)" /><liferay-ui:message key="UPDATE" /></a>'+'<a name="delete" href="javascript:;;" style="float:right;width:80px" onclick="deleteCategory(this)" /><liferay-ui:message key="DELETE" /></a>'
		});
	</rowGroupingJS>
	<actionHTML> 
		<input id="add-querytype-button"  class="add-button" type="Button" value="<liferay-ui:message key="ADD_SUBCATEGORY"/>" onClick="popup('Add Subcategory','<%=addQyeryTypeURL.toString()%>');" />
	</actionHTML>
</alepo-datatable:datatable>

<script language="javaScript">
	function updateCategory(elem)
	{
		var categoryName = $(elem).parent().text().replace('<liferay-ui:message key="UPDATE" /><liferay-ui:message key="DELETE" />',"");
		popup('Edit category','<%=renderURL.toString()%>&ttCategoryName='+categoryName);
		oTableCategory.fnDraw();
		return false;
	}
	
	function updateQueryType(id)
	{
		popup('Edit Sub Category','<%=editQyeryTypeURL%>&recId='+id);
		oTableCategory.fnDraw();
		return false;
	}

	function deleteCategory(elem)
	{
		if(!confirm("Are you sure that you want to delete this record ?.")){
			return false;
		}else{
			var categoryName = $(elem).parent().text().replace('<liferay-ui:message key="UPDATE" /><liferay-ui:message key="DELETE" />',"");
			var previousrequest=$.post('<liferay-portlet:actionURL  windowState="<%= LiferayWindowState.EXCLUSIVE.toString() %>" plid="<%=plidVal2 %>" 	portletName="troubleticketcategory_WAR_troubleticket5231"><liferay-portlet:param name="struts_action" value="/ase/troubleticketcategory_action" /><liferay-portlet:param name="CMD" value="delete"/>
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
		oTableCategory.fnDraw();
	}
	
	$().ready(function(){
		oTableCategory.fnDraw();
	});
	
</script>
