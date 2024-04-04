<%@ include file="../init.jsp" %>

<%
	Log logger = LogFactoryUtil.getLog("channelList_popup_jsp");

	PortletURL fetchPackage = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	fetchPackage.setParameter("CMD", "getAllPCOffers");

	String itemOffersTags = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PCTAGS", "itemOffers");

    logger.debug("loginuserid : "+sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEUSERID));
    
%>
<script type="text/javascript">
	
	function setPackage(offerName)
	{
		offerName=decodeURIComponent(offerName)
		if(offerName != null)
		{
			parent.window[0].jQuery('#alepo-serviceparameters-fm #packageName').val(offerName);
			showchannelList();
		}
		$('#packageList .cancel-button').click();
	}

	function showchannelList(){
    	parent.window[0].$('#packageListTR').removeClass('d-none').addClass('d-block');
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
		<h2><label><alepo-core:message key="PACKAGE_LIST"/></label></h2>
		<jsp:include page="/serviceparameters/packagelist_search.jsp" />
<div class="table-responsive alptablewrapper">
    <table class="table table-striped table-bordered table-hover" id="pcPackageTable alepo-table">
        <thead>
            <tr>
                <th><liferay-ui:message key="PACKAGE_NAME" /></th>
                <th><liferay-ui:message key="OFFER_DESCRIPTION" /></th>
                <th><liferay-ui:message key="OFFER_CATEGORY" /></th>
                <th><liferay-ui:message key="ITEM_TAGS" /></th>
            </tr>
        </thead>
        <tbody>

        </tbody>
    </table>
</div>

<div id="packageMessage" ></div>
<div class ="alert alert-danger fade in alert-dismissable error portlet-msg-error">
	No Package found.
</div>
<br>
<alepo-core:div class="actions alepo-card-footer p-3 mx-2 d-flex flex-row-reverse row border-top pt-2" id="packageList">
		<alepo-core:button class="cancel-button" languageKey="CANCEL"  onclick="Liferay.Popup.close(this);"/>
</alepo-core:div>	