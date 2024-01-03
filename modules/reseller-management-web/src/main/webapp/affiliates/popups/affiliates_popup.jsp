<%@page import="com.alepo.product.ase.common.utils.LiferayExtensionHelper"%>
<%@ include file="../../init.jsp"%>
<%
	String pushVariables = "ADD_NO_SELECT=ADD_NO_SELECT";    
    String displaySelector=ParamUtil.getString(request, "affiliateDisplayELE");
    String affiliateQuery = "select affiliates.affiliateName,affiliates.affiliateIndex,1 from affiliates where  WHERE_CLAUSE" ;	
%>
<script type="text/javascript">
var displaySelector= ""	;
var affNames = "";  
var  affNamesMap ={};

function selectAffiliates()	
{	 
	
  var names=","+$(displaySelector).val(); 
  $("#oTableAffiliates-table input[name=deleteItem]:checked").each(function(i, obj) {
       var aff = $(this).attr("affiliateName");
	 if(!names.includes(aff+",") && !names.includes(","+aff))
	   {
			names += ","+aff;		                			
	   }
	});     
	 if(names.charAt(0) == ",")	
	 {
		names = names.slice(1,names.length);				
		
	 }	
	$(displaySelector).val(names);		
	$('.ui-dialog-titlebar-close').click();
}


jQuery(document).ready(function() {	 
	 displaySelector="<%=displaySelector%>";	 
	 affNames = $(displaySelector).val();		 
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
	   table.affiliates.affiliateName,
	   table.affiliates.affiliateIndex,
	   checkbox"
	searchColumns="
		table.affiliates.affiliateName"
	queryId="<%=affiliateQuery%>" 	
	languageKeyPrefix="AFFILIATES"
	entityClass="<%=Affiliates.class.getName()%>" 
	pushVariables="<%=pushVariables%>"
	hidddenColumnsIndex="1" addVisible="false"  deleteVisible="false" aaSorting="[[1,'asc']]">	
	<fnrender columnIndex="2"> 	    	    
		if(affNamesMap[oObj.aData[0]] != undefined){
		 return '<input type="checkbox" name="deleteItem" checked onclick="checkAffiliate(this);" value="'+oObj.aData[1]+'" affiliateName="'+oObj.aData[0]+'">'	
		}
		else
		{
			return '<input type="checkbox" name="deleteItem"  value="'+oObj.aData[1]+'" affiliateName="'+oObj.aData[0]+'">'	
		}
	</fnrender>	
	
</alepo-datatable:datatable>
<div class="actions" >
<hr>
<br>
<input type="button" class="cancel-button" style="float:right;" value="Cancel" onclick="Liferay.Popup.close(this);" name="popup-close">
<alepo-core:button id="select-button" class="search-button"  style="float:right;" languageKey="Select"   onclick="selectAffiliates()" />
</div>