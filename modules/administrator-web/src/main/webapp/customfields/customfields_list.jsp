<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.workflow.utils.SqlQueriesUtil"%>
<%
    String strutsPath = "/ase/customfields_action";
    
	PortletURL editURL = renderResponse.createRenderURL();
    editURL.setParameter("mvcPath","/customfields/customfields_form.jsp");
    editURL.setParameter("CMD","form");
	editURL.setParameter("recId", "recIdValue");
    editURL.setParameter("ENTITY", CustomFieldsEntity.class.getName());
    editURL.setWindowState(LiferayWindowState.POP_UP);	
   
	ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
	resourceURL.setParameter("queryId", "customfields.list");
	
	StringBuilder mapStringBuilder = new StringBuilder();
	String query = SqlQueriesUtil.getInstance().getQuery("ADMIN.CUSTOM_FIELDS.LIST_ENTITIES");
	List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
	for(Object obj:items)
	{
		mapStringBuilder.append(",");
		mapStringBuilder.append(obj);
		mapStringBuilder.append("=");
		mapStringBuilder.append(obj);
	}
%>

<script type="text/javascript">
	function onSuccessExecute(data){
		oTableCustomFields.draw(true);
	}
	function addKey(popwin_name, editURL){ 
		editURL = editURL.replace("recIdValue", ""); 
		modalPopup(popwin_name, editURL);
	}
	function editURL(recordId)
	{
		var url='<%=editURL%>';
		url = url.replace("recIdValue", recordId);
		modalPopup('Update Custom Field',url,'850','520');
	}


</script>
<alepo-datatable:datatable tableIdentifier="oTableCustomFields"	
	datatableColumns="
		table.customFieldsEntity.entityName,
		table.customFieldsEntity.fieldName,
		table.customFieldsEntity.fieldlabel,
		table.customFieldsEntity.required,
		table.customFieldsEntity.enabled,
		table.customFieldsEntity.fieldtype"
	searchColumns="
		table.customFieldsEntity.entityName,
		table.customFieldsEntity.fieldName,
		table.customFieldsEntity.fieldlabel"
	queryId="customfields.list" 	
	languageKeyPrefix="CUSTOMFIELDS"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	entityClass="<%=CustomFieldsEntity.class.getName()%>"
	hiddenColumnsIndex="0"
	sortedColumnIndex="0,1,2,3" 
	aaSorting="[[ 0, 'asc' ],[ 1, 'asc' ]]"
	addVisible="false"
	deleteVisible="false" showUpdateLink="true" addUpdateWithPopup="false">
	<searchColumnValues columnName="table.customFieldsEntity.entityName">
        =All<%=mapStringBuilder.toString() %>
	</searchColumnValues>
	<searchColumnCriterias columnName="table.customFieldsEntity.entityName">
            [hidden]eq=Equals
    </searchColumnCriterias>
    <searchColumnCriterias columnName="table.customFieldsEntity.required">
     </searchColumnCriterias>
    <searchColumnCriterias columnName="table.customFieldsEntity.enabled">
    </searchColumnCriterias>
    <searchColumnValues columnName="table.customFieldsEntity.required">
     =All,1=Yes,0=No
    </searchColumnValues>
     <searchColumnValues columnName="table.customFieldsEntity.enabled">
       =All,1=Yes,0=No
     </searchColumnValues>
     <searchColumnCriterias columnName="table.customFieldsEntity.fieldtype">
     </searchColumnCriterias>
     <searchColumnValues columnName="table.customFieldsEntity.fieldtype">
          =All,text=Text Field,textarea=TextArea,select=Dropdown,date=Date & Time
     </searchColumnValues>
	<fnrender columnIndex="1">
		return '<a href="javascript:;;" onclick="return editURL('+"'"+row['entityName']+','+row['fieldName']+"'"+')">'+row['fieldName']+'</a>';
	</fnrender>
	<fnrender columnIndex="3">
		if( row['required'] == '0' ||  row['required'] =='false'){
			return "No";
		 }
			 return "Yes";
	</fnrender>
	<fnrender columnIndex="4">
		if( row['enabled'] == '0' ||  row['enabled'] =='false'){
			return "No";
		 }
			 return "Yes";
	</fnrender>
	
	<fnrender columnIndex="5">
		if( row['fieldtype'] =='text'){
			return "Text Field";
		 }else  if( row['fieldtype'] =='textarea'){
			return "TextArea";
		 }else  if( row['fieldtype'] =='select'){
			return "Dropdown";
		 }else  if( row['fieldtype'] =='date'){
			return "Date & Time";
		 }
		 return "Text Field";
	</fnrender>
	<rowGroupingJS columnName="entityName">
			return group +' ('+rows.count()+')';
	</rowGroupingJS>
</alepo-datatable:datatable>
<style>
    tr.dtrg-group.dtrg-start.dtrg-level-0 > td {
        width: 100% !important;
    }
</style>	
