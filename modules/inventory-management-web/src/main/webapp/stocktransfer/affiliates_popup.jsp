
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.workflow.utils.SqlQueriesUtil"%>
<%
	String pushVariables = "ADD_NO_SELECT=ADD_NO_SELECT";    
    String displaySelector=ParamUtil.getString(request, "affiliateDisplayELE");
    String affiliateQuery = SqlQueriesUtil.getInstance().getQuery("INVENTORY.AFFILIATES.SELECT_FOR_POPUP");	
%>
<script type="text/javascript">
var displaySelector= ""	;
var affNames = "";  
var  affNamesMap ={};

function selectAffiliates() {
    var names = parent.$(`${displaySelector}`).val() || '';

    $("#oTableAffiliates-table input[name=deleteItem]:checked").each(function (i, obj) {
        var aff = $(this).attr("affiliateName");
        if (aff !== undefined && !names.includes(aff + ",")) {
            names += "," + aff;
        }
    });

    names = names.replace(/^undefined,/, '');
	if (names.charAt(0) == ",") {
        names = names.slice(1, names.length);
    }

	parent.document.getElementById(displaySelector.substring(1)).value = names;
	$('.cancel-aff-button').click();	
}

jQuery(document).ready(function() {	 
	 displaySelector="<%=displaySelector%>";	 
	 affNames = parent.$(`${displaySelector}`).val();		 
	 affNames.split(",").map(function(name){
		 
		 affNamesMap[name] = name;
		 return name;
	 });
});

function checkAffiliate(ele)
{
  if(ele.checked)
  {return;}  
  var names=$(displaySelector).val();    
  var name = $(ele).attr("affiliateName");  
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
  $(displaySelector).val(names); 
}

function checkAll(obj) {	
	var parentObj = $(obj).parents("#oTableAffiliates-list");
	var items = $("[name=deleteItem]",$(parentObj)) ;
	for (var i=0; i<items.length && !items[i].disabled; i++) {
		items[i].checked = obj.checked;
	}
	checkDeleteAll(obj);
}	

function checkDeleteAll(obj) {
	var parentObj = $(obj).parents("#oTableAffiliates-list");
	var items = $("[name=deleteItem]",$(parentObj)) ;
	var checkedCount=0;
	for (i=0; i< items.length; i++)
	{
        if(items[i].checked)
        {
            checkedCount += 1;
        }
	}
   	if(checkedCount >= 1){
   		$('#delete-button',$(parentObj)).css('display', '');
   		$('.delete-button',$(parentObj)).css('display', '');
   	}else{
   		$('#delete-button',$(parentObj)).css('display', 'none');
   		$('.delete-button',$(parentObj)).css('display', 'none');
   	}	
	return false;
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
	entityClass="<%=Affiliates.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	pushVariables="<%=pushVariables%>"
	hiddenColumnsIndex="2" addVisible="false"  deleteVisible="false" aaSorting="[[2,'asc']]">	
	<fnrender columnIndex="0"> 	    	    
		if(affNamesMap[row['affiliateName']] != undefined){
		 return '<input type="checkbox" name="deleteItem" checked onclick="checkAffiliate(this);" value="'+row['affiliateIndex']+'" affiliateName="'+row['affiliateName']+'">'	
		}
		else
		{
			return '<input type="checkbox" name="deleteItem"  value="'+row['affiliateIndex']+'" affiliateName="'+row['affiliateName']+'">'	
		}
	</fnrender>	
	
</alepo-datatable:datatable>
<div class="actions" >
<hr>
<br>
<button type="button" class="cancel-button cancel-aff-button" style="float:right;" onclick="Liferay.Popup.close(this);" name="popup-close">
  <i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
</button>
<alepo-core:button id="select-button" class="search-button"  style="float:right;" languageKey="Select"   onclick="selectAffiliates()" />
</div>