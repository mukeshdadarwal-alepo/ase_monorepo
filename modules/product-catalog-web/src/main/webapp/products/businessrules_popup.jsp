
<%@ include file="../init.jsp"%>
<%
    String eleSelector=ParamUtil.getString(request, "ruleELE");
    String displaySelector=ParamUtil.getString(request, "ruleDisplayELE");
    long companyId = themeDisplay.getCompanyId();
    String businessRuleQuery = "select businessrules.ruleName,businessrules.ruleCategory,businessrules.attributeName,businessrules.operator,businessrules.value,businessrules.ruleStatus,businessrules.businessRuleIndex from businessrules where businessrules.CompanyId=" + companyId ;
%>
<script type="text/javascript">
var eleSelector= "<%=eleSelector%>";
var displaySelector= "<%=displaySelector%>";
var ruleNames = "";

jQuery(document).ready(function () {
	eleSelector = "<%=eleSelector%>";
    displaySelector = "<%=displaySelector%>";
    ruleNames = parent.window.$(displaySelector).val();
});

function selectBusinessRules()
{
  var values="";
  var names="";
  $("#oTableBusinessRules-table input[name='deleteItem']:checked").each(function(i, obj) {
    var val = $(this).val();
    var name = $(this).attr("ruleName");
    values=values+","+val;
    names=names+","+name;
  })
  if(values.charAt(0) == ",")
	 {
		values = values.slice(1);
	 }
  if(names.charAt(0) == ",")
	 {
		names = names.slice(1);
	 }
  parent.window.$(eleSelector).val(values);
  parent.window.$(displaySelector).val(names);
  Liferay.Popup.close(this);
}

function addNoSelect(formId, data)
{
  data['ADD_NO_SELECT']="ADD_NO_SELECT";
}

</script>
<alepo-datatable:datatable tableIdentifier="oTableBusinessRules"
	datatableColumns="
		checkbox,
	   table.businessrules.ruleName,
	   table.businessrules.ruleCategory,
	   table.businessrules.attributeName,
	   table.businessrules.operator,
	   table.businessrules.value,
	   table.businessrules.ruleStatus,
	   table.businessrules.businessRuleIndex"
	searchColumns="
		table.businessrules.ruleName,
		table.businessrules.ruleCategory"
	queryId="<%=businessRuleQuery%>"
	languageKeyPrefix="BUSINESS_RULES"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	entityClass="<%=BusinessRule.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	beforecallbackfunction="addNoSelect"
	hiddenColumnsIndex="7" addVisible="false"  deleteVisible="false" aaSorting="[[1,'asc']]">
	<fnrender columnIndex="0">
	  if(ruleNames.includes(row['ruleName'])){
		 return '<input type="checkbox" name="deleteItem" checked value="'+row['businessRuleIndex']+'" ruleName="'+row['ruleName']+'">'
		}
		else
		{
			return '<input type="checkbox" name="deleteItem"  value="'+row['businessRuleIndex']+'" ruleName="'+row['ruleName']+'">'
		}
	</fnrender>

</alepo-datatable:datatable>
<div class="actions alepo-card-footer mr-0 pr-0">
	<button type="button" id="cancel-button" name="popup-close" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/></button>
	<alepo-core:button id="select-button" class="search-button float-right" iconClass="fa-solid fa-plus btn-icon" languageKey="Select" onClick="selectBusinessRules();"/>
</div>
