<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<%@page import="com.alepo.product.ase.model.InventoryType"%>
<%@page import="com.alepo.product.ase.service.InventoryTypeLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.InventoryRepository"%>
<%@page import="com.alepo.product.ase.service.AffiliatesLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"%>
<%@page import="org.apache.commons.lang.StringUtils"%>

<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.alepo.se.crm.pc.delegate.processor.ListChannelFacade"%>

<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>

<%@ include file="../init.jsp" %>

<head>
	<meta http-equiv="X-UA-Compatible" content="IE=8">
</head>
<%
	final Log logger = LogFactoryUtil.getLog("channelList_popup_jsp");
	
	String packageName = request.getParameter("packageName");
	if(packageName == null)
		packageName = "";

	try{
	    DelegateContext ctx=new DelegateContext();
	    ctx.setOperationCode("getPCChannelList");
	    ctx.setValue("offerName", packageName);
        ListChannelFacade facade=new ListChannelFacade(ctx.getOperationCode());
        List<Map<String, String>> mapObj  = facade.convertJSONOfferInChannelData(facade.listChannelByOffer(ctx));
        request.setAttribute("noOfOffers",mapObj.size());
        request.setAttribute("offerList",mapObj);
        }catch(Exception e){
            request.setAttribute("noOfOffers",0);	
            logger.error(e);        
        }   	 
%>
<script type="text/javascript">
	
	jQuery(document).ready(function() {
			jQuery('#pcChannelTable').dataTable({
				"sPaginationType": "full_numbers",
				"bAutoWidth": false,
				"aoColumns": [{ "bSortable": false },{ "bSortable": false }]
			});
			$("#pcChannelTable_filter").css("display","none");	
			$("#pcChannelTable_paginate").css("padding-bottom","50px");
		 });

</script>
<input type="hidden" id ="index" name="indexData">
<fieldset style="overflow:auto;height:500px">
<table class="display" id="pcChannelTable" >
	<thead>
		<tr class="portlet-section-header results-header">		
				<th><liferay-ui:message key="" /><br></th>
				<th><liferay-ui:message key="ITEM_NAME" /><br></th>
				<th><liferay-ui:message key="PCITEM_DESCRIPTION" /><br></th>
				<th><liferay-ui:message key="ITEM_TAGS" /><br></th>
		</tr>
	</thead>
	<tbody>
		<c:forEach items="${offerList}" var="offerObject">
			<tr>
				<td><img style="width:30px;height:30px;" src="data:image/jpeg;base64,${offerObject.imageData}"/></td>
				<td>${offerObject.name}</td>
				<td>${offerObject.description}</td>
				<td>${offerObject.tags}</td>
			</tr>
		</c:forEach>
	</tbody>
</table>

<br>								
</fieldset>