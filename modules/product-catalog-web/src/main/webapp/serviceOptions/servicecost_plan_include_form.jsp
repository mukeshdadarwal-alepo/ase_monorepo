<%@ include file="../init.jsp" %>
<%
    String serviceIndex=request.getParameter("serviceIndex");
	PortletURL deleteUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	deleteUrl.setParameter("CMD","deleteServiceAssoication");
	deleteUrl.setParameter("planrecId","Plan");
	deleteUrl.setParameter("ENTITY",PlanServiceOptions.class.getName());
	
	PortletURL planCreatePageUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	String strutsPathForProductsCreatePage = "/ase/products_action";
	planCreatePageUrl.setParameter("mvcPath",strutsPathForProductsCreatePage);
	planCreatePageUrl.setParameter("CMD","form");
	planCreatePageUrl.setParameter("ENTITY",Plan.class.getName());
	planCreatePageUrl.setParameter("openingthrough360","serviceOption");
	planCreatePageUrl.setWindowState(LiferayWindowState.NORMAL);
	
	PortletURL planViewPageUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	planViewPageUrl.setParameter("mvcPath","/products/serviceoption_products_list.jsp");
	planViewPageUrl.setParameter("CMD","productselection");
	planViewPageUrl.setWindowState(LiferayWindowState.POP_UP);
	
	Layout layout1=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, "/products");
	PortletURL getPlanCreatePageUrl = PortletURLFactoryUtil.create(request, "Products_WAR_productcatalog", layout1.getPlid(), PortletRequest.RENDER_PHASE);
	getPlanCreatePageUrl.setParameter("mvcPath", "/products/products_form.jsp");
	getPlanCreatePageUrl.setParameter("CMD", "form");
	getPlanCreatePageUrl.setParameter("openingthrough360", "serviceOption");
	getPlanCreatePageUrl.setParameter("ENTITY", Plan.class.getName());
	getPlanCreatePageUrl.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL openPlan = PortletURLFactoryUtil.create(request, "Products_WAR_productcatalog", layout1.getPlid(), PortletRequest.RENDER_PHASE);
	openPlan.setParameter("mvcPath", "/products/products_edit_360.jsp");
	openPlan.setParameter("CMD", "360edit");
	openPlan.setParameter("ENTITY", Plan.class.getName());
	openPlan.setParameter("planrecId", "planrecIdVal");
	openPlan.setWindowState(LiferayWindowState.NORMAL);
	
	 PortletURL backURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			 themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	 	backURL.setParameter("mvcPath","/services/services_update360.jsp");
	 	backURL.setParameter("CMD", "update360");
	 	backURL.setWindowState(LiferayWindowState.NORMAL);
		 if(serviceIndex!=null ){
				backURL.setParameter("recId", serviceIndex);
		}

 %>


<script>
function getCheckedcount() {
		var items = document.getElementsByName("deleteItem");
		var checkedCount=0;
		for (i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	        	checkedCount += 1;
	        	
	        }
		}
		return checkedCount;
	}

function getEditUrl(pKey)
	{
		var url="<%= openPlan %>";
		url=url.replace('planrecIdVal',pKey);
		window.open(url, '_blank');
		return url;	
	}

function onSuccessOfPlanServiceCost(){
	$("#delete-button").hide();
}


 function afterPlanIsAdded(data){
	 var out=$(".response").html();
	   $(' tab li').show();
	if(out.match(/Plan  Account missing/g)){
		
		$("#planCreatePageHolder").show();
		
	}
    else if(out.match(/Plan  Add sucesses/g)){
        $("#planCreatePageHolder").show();	
		
	}
	/* $("#planCreatePageHolder").html("");
	$("#planCreatePageHolder").hide("");
	$("#planservicescostHolder").show();
	oTablePlanServicesCost.draw(true); */
		
	/*$("#planservicescost").before("<span class='response portlet-msg-success'> Plan Created And Assosiated Successfully. </span>");*/
	} 


function bindBackButton(){
	$('.backOnReload').click(function(){
	    $("#planservicescostHolder").show();
		$(".cancel-button").show();
		$("#planCreatePageHolder").html("");
		$("#planCreatePageHolder").hide();
		$("#planListPageHolder").hide("");
		$("#delete-button").hide();
		oTableDisPlanServicesCost.draw(true);
	});
	
}

function backResultTest(data){
  	if($(".portlet-msg-success",$(".response ")).length>0){
			$('#resultMessage').show();
			$('#resultMessage').attr('class','portlet-msg-success');
		}else{
		   $('#resultMessage').hide();
   }
}

function loadAddPlanPage(){
	 var URL='<%=getPlanCreatePageUrl%>';
	 
		$.ajax({
			url:  URL,
			type: 'GET', 
			dataType: 'html',		
			beforeSend: function(){
				$("#planservicescostHolder").hide();
				$(".cancel-button").hide();
				 $.blockUI({ message: '<h3><img src="/o/alepo-theme/images/ase/loading.gif" /></h3>' });	
				return true;
			}, 
			success: function(data) {
						$("#planCreatePageHolder").html(data);
						$.unblockUI();
						$("#planCreatePageHolder").show();
						$("#alepo-products-fm").attr("onsuccess", "afterPlanIsAdded(data)"); 
						$("#alepo-products-fm").append("<input type='hidden' id='serviceOptionIndex' name='serviceOptionIndex' value='"+$("#serviceOptionIndex").val()+"'>");
						var testDiv = $("<div />");
						$(testDiv).html("&lt;script type=&quot;text/javascript&quot; 	src=&quot;/o/alepo-theme/js/ase/onload.js&quot;&gt;&lt;/script&gt;");
						$("head").append($(testDiv).text());
						bindBackButton();
			},
			error: function(error, data){
				$.unblockUI();
			}
		});	
}
$(document).ready(function(){
	bindBackButton();
	
});

function dissociatePlanFromServiceOption(){
		   $("#resultMessage").hide()
			var count=getCheckedcount();
			confirmDelRecords('delmultiple', '<%=deleteUrl.toString()%>',oTableDisPlanServicesCost,'oTableDisPlanServicesCost-list',count +' Record(s) selected. Are you sure to disassociate?','json');
}

function associatewithexistingplan()
{
	$.blockUI({ message: '<h3><img src="/o/alepo-theme/images/ase/loading.gif" /></h3>' });	
	bindBackButton();
	$.get( "<%=planViewPageUrl%>", function( data ) {
	$("#planservicescostHolder").hide();
	$.unblockUI();
	$(".cancel-button").hide();
	$("#planListPageHolder").html(data);
	$("#planListPageHolder").show();
	actionUrl = actionUrl.replace("delete", "assosiate");
	var testDiv = $("<div />");
	$(testDiv).html("&lt;script type=&quot;text/javascript&quot; 	src=&quot;/o/alepo-theme/js/ase/onload.js&quot;&gt;&lt;/script&gt;");
	$("head").append($(testDiv).text());
	bindBackButton();
	});
}

function testpushnew(formId, data){
	          var serviceOptionindex=$('#serviceOptionIndex').val();
			  if(serviceOptionindex!=''){
			   data['appFilter']="table.planserviceoptions.serviceOptionindex:"+ serviceOptionindex;
			   }
	}
</script>

	<div id="planservicescostHolder">
		<alepo-datatable:datatable tableIdentifier="oTableDisPlanServicesCost"
			datatableColumns="
			  checkbox,
	          table.planserviceoptions.planserviceoptionindex,
			  table.planserviceoptions.planindex,
		      table.plans.planName,
			  table.plans.description"			  
			
			searchColumns="
	        table.plans.planName"
		    
			queryId="plansServices.list"
			deleteVisible="false"
			deleteKeyColumnIndex="1"
			languageKeyPrefix="plansServices"
			linkColumnIndex="3"
			entityClass="<%=PlanServiceOptions.class.getName() %>"
			processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
			sAjaxSource="<%=cleanResourceURL.toString() %>"
			beforecallbackfunction="testpushnew"
			hidddenColumnsIndex="1,2"
			sortedColumnIndex="2"
			aaSorting="[[2,'asc']]"
			addVisible="false">
           
					
			<actionHTML>
				<input id="load-plan-listPage" class="add-button float-right" type="Button" value="<liferay-ui:message key="ASSOSIATE_WITH_EXISTING_PLAN"/>" onclick="associatewithexistingplan()"/>
				<input id="load-plan-addPage" class="add-button float-right" type="Button" value="<liferay-ui:message key="ASSOSIATE_NEW_PLAN"/>"  onclick="loadAddPlanPage()"/>
				<input id="delete-button" class="oTableDisPlanServicesCost_delete-button float-right" type="Button"  value="<liferay-ui:message key="DELETE_PLAN_ASSOSIATION"/>" style="display: none;" onclick="dissociatePlanFromServiceOption()" />
				<label  id="resultMessage" style="display:none" ><alepo-core:message key="ASSOCIATION_DONE_SUCCESSFULLY"/></label>
			</actionHTML>
			
			
			<fnrender columnIndex="3"> 
				return '<a href="javascript:;;" onclick=getEditUrl("'+row['planindex']+'") >'+row['planName']+'</a>';
			</fnrender>	
	
		</alepo-datatable:datatable>
		</div>
		</br>
		<input class="cancel-button float-right" type="button" class="cancel" value="<liferay-ui:message key="CANCEL" />" onClick="location.href='<%=backURL.toString()%>'"/>
			
	
<div id="planCreatePageHolder"> </div>
<div id="planListPageHolder"> </div>