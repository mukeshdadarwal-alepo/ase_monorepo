
<%@ page import="com.alepo.se.crm.inventory.model.InventoryType"%>


<%@ include file="../init.jsp" %>
<%
	Log logger=LogFactoryUtil.getLog("repository_search.jsp");
	PortletURL availableInventoriesUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	availableInventoriesUrl.setParameter("mvcPath", "/inventoryrepository/inventoryrepository_form.jsp");
	availableInventoriesUrl.setParameter("CMD", "getInventoryByQuantity");
	String origAffiliateName = "";
	if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null)
    {
    	Long affiliateIndex = (Long)sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
        origAffiliateName = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex).getAffiliateName();
    }
	else
	{
		String webId = company.getWebId();
		if (webId != null) {
		    StringBuilder builder = new StringBuilder();
		    int dotIndex = webId.indexOf('.');
		    if (dotIndex > 0) {
		        builder.append(webId, 0, dotIndex);
		    } else {
		        builder.append(webId);
		    }
		    builder.append("ISP");
		    origAffiliateName = builder.toString();
		} else {
			origAffiliateName = "rootISP";
		}
	}
	
	PortletURL transferURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    transferURL.setParameter("mvcPath","/inventoryrepository/inventorytransfer_form.jsp");
    transferURL.setParameter("CMD","transfer");
    transferURL.setWindowState(LiferayWindowState.POP_UP);
	transferURL.setParameter("origAffiliateName",origAffiliateName);	
	transferURL.setParameter("isQuantityBasedTransfer","true");
%>


<script type="text/javascript">
var rowIndex = 1;
var rowToappend = "";
var  autoAcceptSet = new Set();

	jQuery(document).ready(function(){	
		rowToappend = $("#transferCriteriaTable").html();
		var defaultRow = rowToappend.replace(/identifier/gi,rowIndex);
		$("#transferCriteriaTable").html(defaultRow);
		$("#transferCriteriaTable #buttonRemoveOption_1").css("display","none");
	    registerEvents();
	});
	 
	 function registerEvents()
	 {
	   $("#QuantityBased-transfer-button").click(function(){
			if(validateForm())
			{				
				return false;
			}
			autoAcceptSet.clear();
			var inventoryIndexArray = "";
			for(var i=1;i<=rowIndex;i++)
			{
				var items = $("#inventoryIndexValues_"+i).val();
				if(items)
				{
					items = items.split(",")
					var transferItems = $("#TransferQuantity_"+i).val();					
					inventoryIndexArray += items.splice(0,transferItems)+",";					
					autoAcceptSet.add($("#isAutoAccept_"+i).val());					
				}
			}
			inventoryIndexArray = inventoryIndexArray.slice(0,-1);
			var indexArray = inventoryIndexArray.split(",");			
			renderTransferForm('<%=transferURL%>',indexArray);
			return false;
		});
	  
	   $("#transferCriteriaTable .required").change(function(){
	       var id = $(this).attr("id");
           $('[htmlfor="'+id+'"]').remove();		   
	   });	 
	 }
	 
	function validateForm()
	{
		var value = false;
		$(".inventorytypeNameSelect").each(function(index, element) {
			identifier = element.id.split("_")[1];
			var quantity = parseInt($("#TransferQuantity_"+identifier).val());					
       			 if(element.value == '')
				 {	
		  			value = true;
					 $('[htmlfor="inventorytypename_'+identifier+'"]').remove();		   
					$("#inventorytypename_"+identifier).after('<b htmlfor="inventorytypename_'+identifier+'" generated="true" class="error" style="display: inline;"><br>This field is required.</b>');
					 return false;
				 }
				 else if(quantity == 0 || isNaN(quantity))
				 {
					 value = true;
					 $('[htmlfor="TransferQuantity_'+identifier+'"]').remove();		   
					 $("#TransferQuantity_"+identifier).after('<b htmlfor="TransferQuantity_'+identifier+'" generated="true" class="error" style="display: inline;"><br>Invalid quantity.</b>');
					 return false;
				 }
		});	    
		return value;
	}
	
	function addNewRow(ele)
	{		
		var newRow = rowToappend.replace(/identifier/gi,++rowIndex);
		$('#transferCriteriaTable').append(newRow);
	}
	
	function removeNewRow(ele){
		var identifier = $(ele).attr('value');		
		$('#transferCriteriaTable .row_'+identifier).remove();
	}
	
	function validateQuantity(identifier)
	{		
		var availableInventories = parseInt($("#AvailableQuantity_"+identifier).html());
		var quantity = parseInt($("#TransferQuantity_"+identifier).val());		
		if(quantity > availableInventories)
		{
			alert(availableInventories+" inventories are available");
			$("#TransferQuantity_"+identifier).val(availableInventories);
		}	
	}
	
	function validateinventoryType()
	{
		var flag = false
		var inventoryTypeName =",";
		$(".inventorytypeNameSelect").each(function(index, element) {
			if(inventoryTypeName.includes(","+element.value+","))
			{
				alert(element.value+" is already selected");
				$("#"+element.id).val("");
				flag =true;
				return false;
			}
			inventoryTypeName += element.value+",";
		});	
        return flag;		
	}
	
	function resetRow(identifier)
	{
			$("#inventorytypename_"+identifier).val("");
			$("#BatchNo_"+identifier).val("");
			$("#SerialNumberFrom_"+identifier).val("");
			$("#SerialNumberTo_"+identifier).val("");
			$("#AvailableQuantity_"+identifier).html("0");
			$("#TransferQuantity_"+identifier).val("");
			$("#inventoryIndexValues_"+identifier).val("");
	}
	
	function getAvailableInventories(identifier)
	{		
						
			var inventoryTypeName = $("#inventorytypename_"+identifier).val();
			var availableInventoriesUrl ='<%=availableInventoriesUrl%>'	;
			if(inventoryTypeName != '')
			{
				availableInventoriesUrl += '&Location='+'<%=origAffiliateName%>';
				availableInventoriesUrl += '&inventoryTypeName='+inventoryTypeName;
			}
			else{
				resetRow(identifier);
				return;
			} 
			if(validateinventoryType())
			{
				resetRow(identifier);
				return;
			}
			var BATCHNUMBER = $("#BatchNo_"+identifier).val();
			var SERIALNUMBERFROM = $("#SerialNumberFrom_"+identifier).val();
			var SERIALNUMBERTO = $("#SerialNumberTo_"+identifier).val();
			
				if(BATCHNUMBER != '')
				{
				availableInventoriesUrl += '&BATCHNUMBER='+BATCHNUMBER;
				}
				if(SERIALNUMBERFROM != '')
				{
					availableInventoriesUrl += '&SERIALNUMBERFROM='+SERIALNUMBERFROM;
				}
				if(SERIALNUMBERTO != '')
				{
					availableInventoriesUrl += '&SERIALNUMBERTO='+SERIALNUMBERTO;
				}
			
		 $.ajax({
				type: "POST",
				dataType: "json",
				url: availableInventoriesUrl,				
				beforeSend: function(){										
				},
				success: function(json)
				{
					if(json.statusCode == "0")
					{	
						$("#AvailableQuantity_"+identifier).html(json.additional.rowMap.length);
						$("#TransferQuantity_"+identifier).val(json.additional.rowMap.length);
						var indexes = new Array();
						$.each(json.additional.rowMap, function (i,obj){
								indexes.push(obj.INVENTORYREPOSITORYINDEX);
						});	
						$("#inventoryIndexValues_"+identifier).val(indexes);
						var autoAcceptValue = json.additional.rowMap[0].ISAUTOACCEPT;
						if(autoAcceptValue == ''){
							$("#isAutoAccept_"+identifier).val(false);
						}
						else
						{
							$("#isAutoAccept_"+identifier).val(autoAcceptValue);								
						}
					}
					else
					{			
						$("#AvailableQuantity_"+identifier).html("0");
						$("#TransferQuantity_"+identifier).val("");
						$("#inventoryIndexValues_"+identifier).val("");
					}  					
				},
				error: function(data)
				{				  
				},				
			}); 
	}
		
	function renderTransferForm(url,inventoryArray)
	{       				
		var isDifferentAutoAccept = false;
		if(autoAcceptSet.size > 1)
		{
			isDifferentAutoAccept =true;
		}		
		var renderURL=url+'&deleteItem='+inventoryArray+'&isDifferentAutoAccept='+isDifferentAutoAccept;		
		$.ajax({
		   url: renderURL,
		   success: function(data){			   		   
			   $("#quantityBasedInventoryTransferView").css("display","none");
			   $("#InventoryTransferView").html(data);			   
				$("#alepo-inventorytransfer-fm #cancel-button").after('<button id="back-button" type="button" class="return-button btn btn-primary"><i class="fas fa-arrow-left"></i> Back</button>');
				$("#alepo-inventorytransfer-fm #cancel-button").css("display","none");				
				$("#alepo-inventorytransfer-fm #back-button").click(function(){
					$("#quantityBasedInventoryTransferView").css("display","block");
					$("#InventoryTransferView").html('');					
				});				
				$.unblockUI();
		   },
		   error: function(data){
			   $("#InventoryTransferView").html('');			 
				$.unblockUI();
		   },
		   timeout: 3000
		});
	}

</script>
<style>
.error{
  color:#da1414 !important;
}
</style>
	<div id="quantityBasedInventoryTransferView" class="pt-3">
		<div class="card">
		   <form id="quantityBasedInventoryTransfer">
			  <div class="alepo-card-body">
				 <div class="taglib-search-iterator">
						
						  <div id="transferCriteriaTable" class=" px-4 taglib-search-iterator">
							 <div  class="pb-2 row row_identifier filterRow searchForm pt-3">
								<div class="col-md-2 ">
								   <label class="ml-1">
									  <liferay-ui:message key="INVENTORY_TYPE" />
								   </label>
								   <font color="red">*</font><br/>
								   <select onchange="getAvailableInventories(identifier)" class="inventorytypeNameSelect required form-control" id="inventorytypename_identifier">
									  <option value="">Please Select</option>
									  <%	List<InventoryType> inventoryTypeList =  (InventoryTypeLocalServiceUtil.getInventoryTypes(0, InventoryTypeLocalServiceUtil.getInventoryTypesCount())); 
										 if(inventoryTypeList.size() > 0){
										 for(InventoryType obj : inventoryTypeList){	
										 %>
									  <option value="<%=obj.getInventoryTypeName() %>"> <%=obj.getInventoryTypeName() %>  </option>
									  <%}} %>
								   </select>
								</div>
								
								<div class="col-md-2  ">
								   <label class="ml-1">
									  <liferay-ui:message key="Batch" />
								   </label>
								   <br/>
								   <input type="text" class="modalInput form-control" placeholder="Batch No" onchange="getAvailableInventories(identifier)" id="BatchNo_identifier">													
								</div>

							

								<div class="col-md-3  ">
									<label>
										<liferay-ui:message key="SerialNumber" />
									</label>
									<div class="row px-3 ">
										<input style="width: 45%;" class="form-control" type="number" placeholder="From"	onchange="getAvailableInventories(identifier)" id="SerialNumberFrom_identifier">						
									<input style="width: 45%;" class="form-control" type="number" placeholder="To" onchange="getAvailableInventories(identifier)" id="SerialNumberTo_identifier" >
									</div>
									
									
								</div>
								<input type="hidden" id="inventoryIndexValues_identifier" value="" >
								<input type="hidden" id="isAutoAccept_identifier" value="" >
							
								<div class="col-md-2">
								   <label>
									  <liferay-ui:message key="Available Quantity" />
								   </label>
							        <br/>
								   <div class="mt-2 ml-1" id="AvailableQuantity_identifier">0</div>
								</div>
								
								<div class="col-md-2  ">
								   <label>
									  <liferay-ui:message key="Transfer Quantity" />
								   </label>
								   <font color="red">*</font><br/>
								   <input class="required form-control ml-1" type="number" onchange="validateQuantity(identifier)" placeholder="Quantity"	value="" id="TransferQuantity_identifier">
								</div>
							
								<div class="col-md-1 " >
									<i class="fa-solid fa-circle-plus mt-4 pt-2" id='buttonAddNewRow_identifier' value="identifier" onclick='addNewRow(this)' ></i>
									<i class="fa-solid fa-circle-minus mt-4 pt-2 " id='buttonRemoveOption_identifier' onclick='removeNewRow(this)'  value="identifier"  ></i>
								</div>
								
							 </div>
							 <div class="col-md-6 pb-2 row_identifier "></div>
						  </div>
					
					
					   
					
				 </div>
				
			  </div>
			  <div class="actions alepo-card-footer mx-2">
				<button id="QuantityBased-transfer-button" class="btn btn-outline-secondary" type="submit"><i class="fa-solid fa-arrow-right btn-outline-icon"></i><liferay-ui:message key="PROCEED"/>
                </button>
			  </div>
		   </form>
		</div>
	 </div>
	 <div>
		<div id="InventoryTransferView"></div>
	 </div>