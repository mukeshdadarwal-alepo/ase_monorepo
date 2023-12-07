
<%@page import="com.alepo.product.ase.service.PlanLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.Plan"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>

<%@include file="../init.jsp" %>
<% 
	
	String planrecId =request.getParameter("planrecId");
	request.setAttribute("planrecId",planrecId);
	String serviceCosts= request.getParameter("callFrom");
	Plan products=PlanLocalServiceUtil.getPlan(Long.parseLong(planrecId));
	String productsName=products.getPlanName();
	
%>
<label id="PlanNameup">Plan: <%=productsName%></label>
<br/><br/>
<liferay-ui:tabs names="Plan,AVAILABLE_WITH_SERVICEOPTION,AVAILABLE_CONTRACT_WITH_PLAN" refresh="false">
	<liferay-ui:section>
		<jsp:include page="products_form.jsp"  >
			 <jsp:param name="CMD" value="edit" /> 
			 <jsp:param name="planrecId" value="<%=planrecId %>" /> 
		</jsp:include>
	</liferay-ui:section>
	<liferay-ui:section>
	<jsp:include page="360/assosiated_serviceoptions.jsp">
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
		<jsp:include page="360/associated_contract.jsp">
			 <jsp:param name="planrecId" value="<%=planrecId%>"/>
		</jsp:include>
	</liferay-ui:section>
</liferay-ui:tabs>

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
	$("#alepo-products-fm").append('<input type="button" id="cancel-button"  value="Close" onclick="Liferay.Popup.close(this);"/>');
	$('#assosiatedServicesHolder').append('<input type="button" id="cancel-button" class="cancel" value="Close" onclick="Liferay.Popup.close(this);"/>');
	// hiding the paticular column of paticular jqury datatable
	oTablePlanServicesCost.fnSetColumnVis( 9, false );
<% }%>
});
</script>
