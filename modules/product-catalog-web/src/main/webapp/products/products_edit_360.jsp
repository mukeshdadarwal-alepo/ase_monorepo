<%@include file="../init.jsp" %>

<% 
	
	String planrecId =request.getParameter("planrecId");
	request.setAttribute("planrecId",planrecId);
	String serviceCosts= request.getParameter("callFrom");
	Plan products = PlanLocalServiceUtil.getPlan(Long.parseLong(planrecId));
	String productsName=products.getPlanName();
	
%>
<label id="PlanNameup">Plan: <%=productsName%></label>
<br/><br/>
    <alepo-core:div  class="card">
	<alepo-core:div  id="alepo-liferay-tabs">
	<liferay-ui:tabs names="Plan,AVAILABLE_WITH_SERVICEOPTION,AVAILABLE_CONTRACT_WITH_PLAN" refresh="false">
		<liferay-ui:section>
			<jsp:include page="/products/products_form.jsp"  >
				 <jsp:param name="CMD" value="edit" /> 
				 <jsp:param name="planrecId" value="<%=planrecId %>" /> 
			</jsp:include>
		</liferay-ui:section>
		<liferay-ui:section>
		<jsp:include page="/products/360/assosiated_serviceoptions.jsp">
			 <jsp:param name="planrecId" value="<%=planrecId %>" /> 
		</jsp:include>
		</liferay-ui:section>
		<%-- <liferay-ui:section>
			<jsp:include page="planindicator/planindicator_edit.jsp">
				<jsp:param name="CMD" value="edit" />
				<jsp:param name="recId" value="<%=planrecId %>" />
			</jsp:include>
		</liferay-ui:section> --%>
		<liferay-ui:section>
		<jsp:include page="/products/360/associated_contract.jsp">
			 <jsp:param name="planrecId" value="<%=planrecId%>"/>
		</jsp:include>
	</liferay-ui:section>
	</liferay-ui:tabs>
	</alepo-core:div>
</alepo-core:div>

<script type="text/javascript">
jQuery(document).ready(function() {
	
	
	<% if(serviceCosts!=null){%>
	       
	$('.tabs .first').removeClass("current");
	$('.tabs .last').addClass("current");	
	$(".tabs li").each(function(){
		var divIdTmp = $(this).attr("id");
		var divId = divIdTmp.replace("TabsId","");
		$("div#"+divId+"TabsSection").hide();
	});
	var currentTabId = $(".tabs .current").attr("id");
	
	var divId = currentTabId.replace("TabsId","");
	
	$("div#"+divId+"TabsSection").show();
	$('#alepo-products-fm input:text').attr('disabled',true);
	$('#alepo-products-fm input:checkbox').attr('disabled',true);
	$('#alepo-products-fm input:button').hide();
	$('#assosiatedServicesHolder input:button').hide();
	$('#alepo-products-fm input:submit').hide();
	$('#alepo-products-fm textarea').attr('disabled',true);
	$('#alepo-products-fm select').attr('disabled',true);
	$("#alepo-products-fm").append('<button type="button" id="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CLOSE"/></button>');
	$('#assosiatedServicesHolder').append('<button type="button" id="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CLOSE"/></button>');
	// hiding the paticular column of paticular jqury datatable
	oTablePlanServicesCost.fnSetColumnVis( 9, false );
	datepickerDestroyandRecreate();
<% }%>
});
</script>