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

<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>

<%@ include file="../init.jsp" %>

<head>
	<meta http-equiv="X-UA-Compatible" content="IE=8">
</head>
<%
	Log logger = LogFactoryUtil.getLog("channelList_popup_jsp");

	PortletURL fetchPackage = renderResponse.createActionURL();
	fetchPackage.setParameter("struts_action", "/ase/servicesparameters_action");
	fetchPackage.setParameter("CMD", "getAllPCOffers");

	String itemOffersTags = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PCTAGS", "itemOffers");

    logger.debug("loginuserid : "+session.getAttribute(RoleBasedAccessConstants.AFFILIATEUSERID));
    
%>
<script type="text/javascript">
	
	function setPackage(offerName)
	{
		offerName=decodeURIComponent(offerName)
		if(offerName != null)
		{
			jQuery('#alepo-serviceparameters-fm #packageName').val(offerName);
			showchannelList();
		}
		$('#packageList .cancel-button').click();
	}
	
	function doSearch() {
		$('.error').hide();
		var ele='#packageMessage';
		var name = $('input[name="name"]').val();
		var tagsName = $('input[name="tags"]').val();
		var category = $('input[name="category"]').val();
		$.ajax({
				type: "POST",
				dataType: "json",
				url: '<%=fetchPackage%>',
				data: { "name" : name ,
					    "tags" : tagsName,
						"category" : category},
				beforeSend: function(){
					downloading = $(ele).html();
					$(ele).html('<span class="processing">&nbsp;</span>');
				},
				success: function(json)
				{
					if(json.statusCode == "0")
					{
						$('.dynamicrow').remove();
						$.each(json.additional.rowMap, function (i,obj){
							var tbl = ('#pcPackageTable');
							var description = '';
							if(obj.description != null && !obj.description.includes('null'))
								description = obj.description;
							var category = '';
							if(obj.category != null && !obj.category.includes('null'))
								category = obj.category;
							var $row = '';
							if(i % 2 != 0)
							{
								$row = $('<tr class ="odd dynamicrow">'+
								'<td><a href="javascript:;;" onClick="javascript:setPackage(\''+obj.name+'\');">'+obj.name+'</a></td>'+
								'<td>'+description+'</td>'+
								'<td>'+category+'</td>'+
								'<td>'+obj.tags+'</td>'+
								'</tr>'); 
							}
							else
							{
								$row = $('<tr class ="even dynamicrow">'+
								'<td><a href="javascript:;;" onClick="javascript:setPackage(\''+obj.name+'\');">'+obj.name+'</a></td>'+
								'<td>'+description+'</td>'+
								'<td>'+category+'</td>'+
								'<td>'+obj.tags+'</td>'+
								'</tr>');  
							} 
							$('table> tbody:last').append($row);
						});
						if(json.additional.rowMap.length == 0)
						{
							$('.dynamicrow').remove();
							$('.error').show();		
						}
					}
					else
					{
						$('.dynamicrow').remove();
						$('.error').show();
						$("#save-button").attr("disabled", true);
					}
					$(ele).html(downloading);
				},
				error: function(data)
				{
					$('.dynamicrow').remove();
					$('.error').show();
					$(ele).html(downloading);
					 $("#save-button").attr("disabled", true);
				},
				
			});
		
	}
	
	jQuery(document).ready(function(){
      listAllPackages();
      $("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
  
  });
	
	function listAllPackages() {
		$('.error').hide();
		var ele1='#packageMessage';
		 $.ajax({
				type: "POST",
				dataType: "json",
				url: '<%=fetchPackage%>',
				data: {
					"tags" : '<%=itemOffersTags%>'
				},
				beforeSend: function(){
					downloading = $(ele1).html();
					$(ele1).html('<span class="processing">&nbsp;</span>');
				},
				success: function(json)
				{
					if(json.statusCode == "0")
					{
						$('.dynamicrow').remove();
						$.each(json.additional.rowMap, function (i,obj){
							var tbl = ('#pcPackageTable');
							var description = '';
							if(obj.description != null && !obj.description.includes('null'))
								description = obj.description;
							var category = '';
							if(obj.category != null && !obj.category.includes('null'))
								category = obj.category;
							var $row = '';
							if(i % 2 != 0)
							{
								$row = $('<tr class ="even dynamicrow">'+
								'<td><a href="javascript:;;" onClick="javascript:setPackage(\''+encodeURIComponent(obj.name)+'\');">'+obj.name+'</a></td>'+
								'<td>'+description+'</td>'+
								'<td>'+category+'</td>'+
								'<td>'+obj.tags+'</td>'+
								'</tr>'); 
							}
							else
							{
								$row = $('<tr class ="even dynamicrow">'+
								'<td><a href="javascript:;;" onClick="javascript:setPackage(\''+encodeURIComponent(obj.name)+'\');">'+obj.name+'</a></td>'+
								'<td>'+description+'</td>'+
								'<td>'+category+'</td>'+
								'<td>'+obj.tags+'</td>'+
								'</tr>');  
							}			
							$('table> tbody:last').append($row);
						});
						if(json.additional.rowMap.length == 0)
						{
							$('.dynamicrow').remove();
							$('.error').show();
						}
					}
					else
					{
						$('.error').show();
					}
					$(ele1).html(downloading);
				},
				error: function(data)
				{
					$('.dynamicrow').remove();
					$('.error').show();
					$(ele1).html(downloading);
					 $("#save-button").attr("disabled", true);
				},
				
			});
	}

</script>
<input type="hidden" id ="index" name="indexData">
<fieldset style="overflow:auto; height:500px">
		<legend>Package List</legend>
		<jsp:include page="/html/serviceparameters/packagelist_search.jsp" />
<table class="display" id="pcPackageTable alepo-table">
	<thead>
	<tr class="portlet-section-header results-header">		
			<th><liferay-ui:message key="PACKAGE_NAME" /><br></th>
			<th><liferay-ui:message key="OFFER_DESCRIPTION" /><br></th>
			<th><liferay-ui:message key="OFFER_CATEGORY" /><br></th>
			<th><liferay-ui:message key="ITEM_TAGS" /><br></th>
	<tr>
	</thead>
<tbody>

</tbody>
</table>
<hr>
<br>
<div id="packageMessage" ></div>
<div class ="alert alert-danger fade in alert-dismissable error portlet-msg-error">
	No Package found.
</div>
<br>								
</fieldset>
<alepo-core:div class="actions" id="packageList">
		<alepo-core:button class="cancel-button" languageKey="CANCEL"  onclick="Liferay.Popup.close(this);"/>
</alepo-core:div>	
