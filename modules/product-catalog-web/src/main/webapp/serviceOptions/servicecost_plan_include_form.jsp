<%@page import="com.alepo.product.ase.model.Plan"%>
<%@page import="au.id.jericho.lib.html.Logger"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.alepo.product.ase.model.PlanServiceOptions"%>
<%@ include file="../init.jsp" %>
<%
    String serviceIndex=request.getParameter("serviceIndex");
	PortletURL deleteUrl = renderResponse.createActionURL();
	String strutsPath = "/ase/services_plan_action";
	deleteUrl.setParameter("struts_action", strutsPath);
	deleteUrl.setParameter("CMD","deleteServiceAssoication");
	deleteUrl.setParameter("planrecId","Plan");
	deleteUrl.setParameter("ENTITY",PlanServiceOptions.class.getName());
	
	PortletURL planCreatePageUrl = renderResponse.createRenderURL();
	String strutsPathForProductsCreatePage = "/ase/products_action";
	planCreatePageUrl.setParameter("struts_action",strutsPathForProductsCreatePage);
	planCreatePageUrl.setParameter("CMD","form");
	planCreatePageUrl.setParameter("ENTITY",Plan.class.getName());
	planCreatePageUrl.setParameter("openingthrough360","serviceOption");
	planCreatePageUrl.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	PortletURL planViewPageUrl = renderResponse.createRenderURL();
	String strutsPathForProductsViewPage = "/ase/products_action";
	planViewPageUrl.setParameter("struts_action",strutsPathForProductsViewPage);
	planViewPageUrl.setParameter("CMD","productselection");
	planViewPageUrl.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	 PortletURL backURL = renderResponse.createRenderURL();
	 	backURL.setParameter("struts_action","/ase/services_action");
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
		
		var urledit = Liferay.PortletURL.createRenderURL();
	    urledit.setWindowState("NORMAL");
		urledit.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "Products_WAR_productcatalog5231")%>');
		urledit.setPortletId('Products_WAR_productcatalog5231');
		urledit.setParameter("CMD","360edit");
		urledit.setPortletMode("view");
		urledit.setParameter("struts_action","/ase/products_action");
		urledit.setParameter("ENTITY",'<%=Plan.class.getName()%>');
		urledit.setParameter("planrecId",pKey);
		window.open(urledit, '_blank');
	}

function getPlanCreatePageUrl(){
	
	var url = Liferay.PortletURL.createRenderURL();
	url.setWindowState('exclusive');	
	url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "Products_WAR_productcatalog5231")%>');
	url.setPortletId('Products_WAR_productcatalog5231');
	url.setParameter("CMD","form");
	url.setPortletMode("view");
	url.setParameter("struts_action","/ase/products_action");
	url.setParameter("ENTITY",'<%=Plan.class.getName()%>');
	url.setParameter("openingthrough360", "serviceOption");
	//displayPage(url.toString());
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
	oTablePlanServicesCost.fnDraw(true); */
		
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
		oTableDisPlanServicesCost.fnDraw(true);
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
	 var URL=getPlanCreatePageUrl();
		
		$.ajax({
			url:  URL,
			type: 'GET', 
			dataType: 'html',		
			beforeSend: function(){
				$("#planservicescostHolder").hide();
				$(".cancel-button").hide();
				 $.blockUI({ message: '<h3><img src="/wintersky-theme/images/ajax/loading.gif" /> Processing...</h3>' });	
				return true;
			}, 
			success: function(data) {
						$("#planCreatePageHolder").html(data);
						$.unblockUI();
						$("#planCreatePageHolder").show();
						$("#alepo-products-fm").attr("onsuccess", "afterPlanIsAdded(data)"); 
						$("#alepo-products-fm").append("<input type='hidden' id='serviceOptionIndex' name='serviceOptionIndex' value='"+$("#serviceOptionIndex").val()+"'>");
						var testDiv = $("<div />");
						$(testDiv).html("&lt;script type=&quot;text/javascript&quot; 	src=&quot;/wintersky-theme/javascript/ase/onload.js&quot;&gt;&lt;/script&gt;");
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
	$.blockUI({ message: '<h3><img src="/wintersky-theme/images/ajax/loading.gif" /> Processing...</h3>' });	
	bindBackButton();
	$.get( "<%=planViewPageUrl%>", function( data ) {
	$("#planservicescostHolder").hide();
	$.unblockUI();
	$(".cancel-button").hide();
	$("#planListPageHolder").html(data);
	$("#planListPageHolder").show();
	actionUrl = actionUrl.replace("delete", "assosiate");
	var testDiv = $("<div />");
	$(testDiv).html("&lt;script type=&quot;text/javascript&quot; 	src=&quot;/wintersky-theme/javascript/ase/onload.js&quot;&gt;&lt;/script&gt;");
	$("head").append($(testDiv).text());
	bindBackButton();
	});
}

function testpushnew(searchFormId,aoData){
	          var serviceOptionindex=$('#serviceOptionIndex').val();
			  if(serviceOptionindex!=''){
			   aoData.push({ 'name':'appFilter','value':'table.planserviceoptions.serviceOptionindex:'+serviceOptionindex});
			   }
	}
</script>

	<div id="planservicescostHolder">
		<alepo-datatable:datatable tableIdentifier="oTableDisPlanServicesCost"
			datatableColumns="
	          table.planserviceoptions.planserviceoptionindex,
			  table.planserviceoptions.planindex,
		      table.plans.planName,
			  table.plans.description,
			  checkbox"			  
			
			searchColumns="
	        table.plans.planName"
		    
			queryId="plansServices.list"
			deleteVisible="false"
			languageKeyPrefix="plansServices"
			entityClass="<%=PlanServiceOptions.class.getName() %>"
			beforecallbackfunction="testpushnew"
			hidddenColumnsIndex="0,1"
			
			addVisible="false">
           
					
			<actionHTML>
				<input id="load-plan-listPage" type="Button" value="<liferay-ui:message key="ASSOSIATE_WITH_EXISTING_PLAN"/>" onclick="associatewithexistingplan()"/>
				<input id="load-plan-addPage" class="add-button" type="Button" value="<liferay-ui:message key="ASSOSIATE_NEW_PLAN"/>"  onclick="loadAddPlanPage()""/>
				<input id="delete-button" type="Button"  value="<liferay-ui:message key="DELETE_PLAN_ASSOSIATION"/>" style="display: none;" onclick="dissociatePlanFromServiceOption()" />
				<label  id="resultMessage" style="display:none" > Association done successfully </label>
			</actionHTML>
			
			<searchColumnCriterias columnName="table.planserviceoptions.planserviceoptionindex">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
			</searchColumnCriterias>
			<searchColumnCriterias columnName="table.planserviceoptions.planindex">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
			</searchColumnCriterias>
			
			<fnrender columnIndex="2"> 
				return '<a href="javascript:;;" onclick=getEditUrl("'+oObj.aData[1]+'") >'+oObj.aData[2]+'</a>';
			</fnrender>	
	
			<fnrender columnIndex="4"> 
				return '<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[0] + '"' + ' onClick="checkAllRev();" />';
			</fnrender>	
	
		</alepo-datatable:datatable>
		</div>
		</br>		
		<div class="actions">
			<input class="cancel-button" type="button" class="cancel" value="<liferay-ui:message key="CANCEL" />" onClick="location.href='<%=backURL.toString()%>'"/>
			
		</div>			
	
<div id="planCreatePageHolder"> </div>
<div id="planListPageHolder"> </div>

