<jsp:directive.include file="../init.jsp" />
<jsp:directive.page isELIgnored="false" />

<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState" />

<jsp:directive.page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper" />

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
		table.FREEZEACCOUNTPOLICY.GLCODEPERBILLINGCYCLE"
	searchColumns="
		table.FREEZEACCOUNTPOLICY.FREEZEACCOUNTPOLICYNAME"
	queryId="FREEZEACCOUNTPOLICY.LIST" languageKeyPrefix="freezeAccountPolicy"
	deleteCMD="deleteFreezeAccountPolicy"	
	entityClass="<%=FreezeAccountPolicy.class.getName()%>"
	hidddenColumnsIndex="0,2,8,9,10" addVisible="true" deleteVisible="false"
	showUpdateLink="true" addUpdateWithPopup="false">
	
	<fnrender columnIndex="8"> 
		 return getGLCodeValue(oObj.aData[8]);
	</fnrender>
	
	<fnrender columnIndex="10"> 
		 return getGLCodeValue(oObj.aData[10]);
	</fnrender>
	
	<fnrender columnIndex="3">
		if((oObj.aData[3])=="1"){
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
		oTableFreezeAccountPolicy.fnDraw(true);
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