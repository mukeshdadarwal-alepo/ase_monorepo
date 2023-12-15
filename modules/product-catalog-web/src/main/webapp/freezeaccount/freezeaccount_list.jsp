<jsp:directive.include file="../init.jsp" />







<%
	List<FeesType> feeTypeList = FeesTypeLocalServiceUtil.getFeesTypes(0, FeesTypeLocalServiceUtil.getFeesTypesCount());
%>
<alepo-datatable:datatable tableIdentifier="oTableFreezeAccountPolicy"
	datatableColumns="
		table.FREEZEACCOUNTPOLICY.FREEZEACCOUNTPOLICYINDEX,
		table.FREEZEACCOUNTPOLICY.FREEZEACCOUNTPOLICYNAME,
		table.FREEZEACCOUNTPOLICY.DESCRIPTION,
		table.FREEZEACCOUNTPOLICY.ACTIVE,
		table.FREEZEACCOUNTPOLICY.MAXFREEZEPERIOD,
		table.FREEZEACCOUNTPOLICY.MININTERVAL,
		table.FREEZEACCOUNTPOLICY.MAXTIMESINYEAR,
		table.FREEZEACCOUNTPOLICY.FIXEDFREEZEFEE,
		table.FREEZEACCOUNTPOLICY.GLCODEFORFIXEDFREEZEFEE,
		table.FREEZEACCOUNTPOLICY.FREEZEFEEPERBILLINGCYCLE,
		table.FREEZEACCOUNTPOLICY.GLCODEPERBILLINGCYCLE,
		checkbox"
	searchColumns="
		table.FREEZEACCOUNTPOLICY.FREEZEACCOUNTPOLICYNAME"
	queryId="FREEZEACCOUNTPOLICY.LIST" languageKeyPrefix="freezeAccountPolicy"
	deleteCMD="deleteFreezeAccountPolicy"	
	entityClass="<%=FreezeAccountPolicy.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath="/freezeaccount/freezeaccount_form.jsp"
	updateMvcPath="/freezeaccount/freezeaccount_form.jsp"
	hidddenColumnsIndex="0,2,8,9,10" addVisible="true" deleteVisible="false"
	showUpdateLink="true" addUpdateWithPopup="false"
	sortedColumnIndex="1"
	aaSorting="[[1,'asc']]">
	
	<fnrender columnIndex="8"> 
		return getGLCodeValue(row[8]);
   </fnrender>
   
   <fnrender columnIndex="10"> 
		return getGLCodeValue(row[10]);
   </fnrender>
   <fnrender columnIndex="3">
		if((row['ACTIVE'])=="1"){
			return "Yes";
		}else{
			return "No";
		}
    </fnrender>	
</alepo-datatable:datatable>
<script type="text/javascript">
	var GLCodeMap = new Map();
	jQuery(document).ready(function() {
		setGLCodeValue();		
	});
	function onfailureExecute() 
	{
		oTableFreezeAccountPolicy.draw(true);
	}
	
	function setGLCodeValue()
	{
		<%  
		for(FeesType feesTypeObj : feeTypeList)
		{%>
		GLCodeMap.set('<%=feesTypeObj.getGlCode()%>','<%=feesTypeObj.getName()%>');
		<%}%>
	}
	function getGLCodeValue(GLCode) {
		var GLCodeValue = "";
		GLCodeValue = GLCodeMap.get(GLCode);
		return GLCodeValue;
	}
</script>