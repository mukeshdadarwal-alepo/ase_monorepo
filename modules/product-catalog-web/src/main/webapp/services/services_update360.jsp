
<%@page import="com.alepo.product.ase.service.ServicesLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.Services"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@ include file="../init.jsp"%>
<%@taglib uri="http://www.alepo.com/core" prefix="alepo"%>
<% String recId = request.getParameter("recId");
	
	
    Services entityImpl = ServicesLocalServiceUtil.getServices(Long.valueOf(recId)); 
    String service_Name=entityImpl.getServiceName();  
	
	String serviceIndex=request.getParameter("serviceIndex");
	
	PortletURL backToServiceListURL = renderResponse.createRenderURL();
	backToServiceListURL.setParameter("struts_action","/ase/services_action");
	backToServiceListURL.setParameter("CMD", "list");
	backToServiceListURL.setParameter("recId", recId);
	backToServiceListURL.setParameter("commingFromService", "back");
  %>    

 <label id="servicetab">Service: <%=service_Name%></label>
<script>
   var serviceName='<%=service_Name%>';
   $().ready(function(){
	   $(".tabs li.first a").html();	
	
	$('.tabs li ').click(function(){
		var selectTab=$(this).attr('class');
	   $.cookie('selectTab', selectTab); 
	   
	 });	
   var	setCookieValue=$.cookie('selectTab');
	if(setCookieValue && setCookieValue.match(/last/g)){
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
	}
	
	
	   
   });
   
   function getBackUrl(serviceIndex)
	{
	   
		var url="<%= backToServiceListURL %>";
		url=url.replace('recId',serviceIndex);
		
		window.location=url;
		return url;
	}
</script>
<a href="javascript: ;;" style="float:right;" onclick=getBackUrl(); ><liferay-ui:message key="BACK" /></a>
<liferay-ui:tabs names="GENERAL,SERVICE_PARAMETER,SERVICE_OPTION,"   refresh="false" >
	<liferay-ui:section>
		<jsp:include page="services_update.jsp"/>
	</liferay-ui:section>
	<liferay-ui:section>
		<jsp:include page="../serviceparameters/serviceparameters_list.jsp"/>
	</liferay-ui:section>
	<liferay-ui:section>
		<jsp:include page="../serviceOptions/servicescost_view.jsp"/>
	</liferay-ui:section>
</liferay-ui:tabs>