
<%@ include file="../init.jsp"%>
<%
    String eleSelector=ParamUtil.getString(request, "affiliateELE");
    String displaySelector=ParamUtil.getString(request, "affiliateDisplayELE");
    String affiliateQuery = "select \\'All\\',\\'@All\\',1 union select affiliates.affiliateName,affiliates.affiliateIndex,1 from affiliates " ;
%>
<script type="text/javascript">
var eleSelector= "<%=eleSelector%>";

var displaySelector= "<%=displaySelector%>";
var affIndexes = "";
var affNames = "";
window.onload = function () {
  affIndexes = $(eleSelector).val();
  affNames = $(displaySelector).val();
  console.log("onload affNames",affNames);	
};

function selectAffiliates()
{
  var values=$(eleSelector).val();
  var names=$(displaySelector).val();
  $("#oTableAffiliates-table input[name=deleteItem]:checked").each(function(i, obj) {
    var val = $(this).val().replace("@","");
    if(!values.includes(val+",") && !values.includes(","+val))
    {
      values += ","+val;
    }
    if(!names.includes($(this).attr("affiliateName")+",") && !names.includes(","+$(this).attr("affiliateName")))
    {
      names += ","+$(this).attr("affiliateName");
    }
  });
  if(values.charAt(0) === ",")
  {
    values = values.slice(1);
  }
  if(names.charAt(0) === ","){
    names = names.slice(1);
  }
  $(eleSelector).val(values);
  $(displaySelector).val(names);
  $('.ui-dialog-titlebar-close').click();
}

function addNoSelect(formId, data)
{
  data['ADD_NO_SELECT']="ADD_NO_SELECT";
}

function checkAffiliate(ele)
{
  if(ele.checked)
    {return;}
  var values=$(eleSelector).val();
  var names=$(displaySelector).val();
  var val = $(ele).val().replace("@","");
  var name = $(ele).attr("affiliateName");
  if(values.includes(val+","))
  {
    values = values.replace(val+",","");
  }
  else if (values.includes(","+val))
  {
	  values = values.replace(","+val,"");
  }
  else
  {
	  values = values.replace(val,"");
  }
  if(names.includes(name+",")) 
  {
		names = names.replace(name+",","");  
  }	  
  else if (names.includes(","+name))
  {
	  names = names.replace(","+name,"");  
  }
  else 
  {
	 names = names.replace(name,"");  
  }
  $(eleSelector).val(values);
  $(displaySelector).val(names);
}
jQuery(document).ready(function () {
	eleSelector = "<%=eleSelector%>";
    displaySelector = "<%=displaySelector%>";
	});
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
	hidddenColumnsIndex="2" addVisible="false"  deleteVisible="false" aaSorting="[[0,'asc']]">	
	<fnrender columnIndex="0"> 
		var affilName = row['affiliateIndex'];
	  if(affNames.includes(affilName)){
		 return '<input type="checkbox" name="deleteItem" checked onclick="checkAffiliate(this);" value="'+row['affiliateIndex']+'" affiliateName="'+row['affiliateName']+'">'	
		}
		else
		{
			return '<input type="checkbox" name="deleteItem"  value="'+row['affiliateIndex']+'" affiliateName="'+row['affiliateName']+'">'	
		}
	</fnrender>	
	
</alepo-datatable:datatable>
<div class="actions alepo-card-footer pt-3 mr-0 pr-0">
	<input type="button" class="cancel-button" style="float:right;" value="Cancel" onclick="Liferay.Popup.close(this);" name="popup-close">
	<alepo-core:button id="select-button" class="search-button"  style="float:right;" languageKey="Select"   onclick="selectAffiliates()" />
</div>