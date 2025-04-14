
<%@ include file="../init.jsp"%>
<%
    String eleSelector=ParamUtil.getString(request, "affiliateELE");
    String displaySelector=ParamUtil.getString(request, "affiliateDisplayELE");
    String affiliateQuery = "select \\'All\\',\\'@All\\',1 union select affiliates.affiliateName,affiliates.affiliateIndex,1 from affiliates " ;
%>
<script type="text/javascript">
var eleSelector= "<%=eleSelector%>";
var displaySelector= "<%=displaySelector%>";
var affNames = "";

jQuery(document).ready(function () {
	eleSelector = "<%=eleSelector%>";
    displaySelector = "<%=displaySelector%>";
    affNames = parent.window.$(displaySelector).val();
});
	
function selectAffiliates()
{
  var values="";
  var names="";
  $("#oTableAffiliates-table input[name='deleteItem']:checked").each(function(i, obj) {
    var val = $(this).val().replace("@","");
    var name = $(this).attr("affiliateName");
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
<alepo-datatable:datatable tableIdentifier="oTableAffiliates"
	datatableColumns="
		checkbox,	   
	   table.affiliates.affiliateName,
	   table.affiliates.affiliateIndex"
	searchColumns="
		table.affiliates.affiliateName"
	queryId="<%=affiliateQuery%>" 	
	languageKeyPrefix="AFFILIATES"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	entityClass="<%=Affiliates.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	beforecallbackfunction="addNoSelect"
	hiddenColumnsIndex="2" addVisible="false"  deleteVisible="false" aaSorting="[[0,'asc']]">	
	<fnrender columnIndex="0"> 
	  if(affNames.includes(row['affiliateName'])){
		 return '<input type="checkbox" name="deleteItem" checked value="'+row['affiliateIndex']+'" affiliateName="'+row['affiliateName']+'">'	
		}
		else
		{
			return '<input type="checkbox" name="deleteItem"  value="'+row['affiliateIndex']+'" affiliateName="'+row['affiliateName']+'">'	
		}
	</fnrender>	

</alepo-datatable:datatable>
<div class="actions alepo-card-footer mr-0 pr-0">
	<button type="button" id="cancel-button" name="popup-close" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/></button>
	<alepo-core:button id="select-button" class="search-button float-right" iconClass="fa-solid fa-plus btn-icon" languageKey="Select" onClick="selectAffiliates();"/>
</div>