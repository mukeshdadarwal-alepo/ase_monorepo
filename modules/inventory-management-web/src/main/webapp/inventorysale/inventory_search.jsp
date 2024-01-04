<%@page import="javax.portlet.WindowState"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.DispatchOrder"%>
<%@page import="com.alepo.product.ase.service.InventoryRepositoryLocalServiceUtil"%>
<script>
	var affiliateName='<%=affiliateName%>';
	jQuery(document).ready(function() {
		//$('#searchresult').css('display','none');	
		 $('.reset-button').click(function(){
			$('#searchresult').css("display","none");
			$('#serialNumber').val("");
			$('#searchTags').val("");
			$('#inventoryTypeID').val("");
			$('.alepotag').css("display","block");
			$('.alepopanel').css("display","block");	
		 });
	    $('#search-button').click(function(){
			var serialNumber=$('#serialNumber').val();
			var tagName=$('#searchTags').val();
			var inventoryType=$('#inventoryTypeID').val();
			if(serialNumber==''){
				if(tagName ==='' && inventoryType === '')
				{
					$('.alepotag').css("display","block");
					$('.alepopanel').css("display","block");	
				}
				$('#searchresult').css("display","none");
				
			}else{
				$('#searchresult').css("display","block");
				var ele=$('#searchresult');
				$.ajax({
					type: "GET",
					url: ctxPath+'/html/inventorysale/search_result.jsp',
					//async:   false,
					dataType: 'html',
					data: {'serialNumber':serialNumber,"affiliateName":affiliateName},
					beforeSend: function()
					{
						downloading = $(ele).html();
						$(ele).html('<span class="processing">&nbsp;</span>');
					},
					success: function(data)
					{
						console.log('success');
						$(ele).html(data);
					},
					error: function(data)
					{
						console.log('error');
						$(ele).html('Error occurred!');
					}
				});
			}
			tagName = tagName.toUpperCase();
			inventoryType = inventoryType.toUpperCase();
			if(tagName!='' && inventoryType!='')
			{
				$('.alepotag').css("display","none");
				$('.alepopanel').css("display","none");
				$('fieldset[name*="'+tagName+'"]').css("display","block");
				$('div[name*="'+inventoryType+'"]').css("display","block");
			}
			else if(tagName!='' && inventoryType==='')
			{
				
				$('.alepotag').css("display","none");
				$('.alepopanel').css("display","block");
				$('fieldset[name*="'+tagName+'"]').css("display","block");
			}
			else if(tagName==='' && inventoryType!='')
			{
				$('.alepotag').css("display","none");
				$('.alepopanel').css("display","none");
				var selector = 'div[name*="'+inventoryType+'"]';
				$(selector).css("display","block");
				$(selector).parent().css("display","block");
			}
	    });
	    
	});
</script>
<%
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"dispatchorder_WAR_inventorymanagement5231");
	String pName = "dispatchorder_WAR_inventorymanagement5231";
	PortletURL returnRenderURL1 = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
	returnRenderURL1.setWindowState(WindowState.NORMAL);
	returnRenderURL1.setParameter("struts_action", "/ase/dispatchorder_action");
	returnRenderURL1.setParameter("CMD", "view");
%>
<div>
	<fieldset>
		<legend>
			<label>Search Inventory</label>
		</legend>
		
		<div style="margin: 10px;">
			<div class="row nowrap a-collapse">
				<div class="col-lg-4 col-md-4 col-xs-4">
						<div class="row nowrap ">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap">						
								<label>Serial Number</label>
							</div>
						</div>
						<div class="row nowrap ">	
							<div class="col-lg-12 col-md-12 col-xs-12 nowrap">						
								<input type="text" value="" id="serialNumber" style="width: 100%"/>
							</div>
						</div>
				</div>
				<div class="col-lg-4 col-md-4 col-xs-4">
						<div class="row nowrap ">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap">						
								<label>Tags</label>
							</div>
						</div>
						<div class="row nowrap ">	
							<div class="col-lg-12 col-md-12 col-xs-12 nowrap">	
								<input type="text" list="tags" name="tags" id="searchTags" style="width: 100%">
								<datalist id="tags">
								<%
									for(String tag:allSalableTags)
									{
								%>
										<option value="<%=tag%>">
								<%}%>
								</datalist>
							</div>
						</div>
				</div>
				<div class="col-lg-4 col-md-4 col-xs-4">
						<div class="row nowrap ">
							<div class="col-lg-6 col-md-6 col-xs-6 nowrap">						
								<label>Inventory Type</label>
							</div>
						</div>
						<div class="row nowrap ">	
							<div class="col-lg-12 col-md-12 col-xs-12 nowrap">	
								<input type="text" list="inventoryType" name="inventoryTypes" id="inventoryTypeID" style="width: 100%">
								<datalist id="inventoryType">
								<%
									for(InventoryType inventoryType:inventoryTypeList)
									{
								%>
										<option value="<%=inventoryType.getInventoryTypeName()%>">
								<%}%>
								</datalist>
							</div>
						</div>
				</div>
		</div>
		<div style="margin: 10px;">
			<div class="row nowrap a-collapse">
				<div class="col-lg-4 col-md-4 col-xs-4">
					<input type="submit" id="search-button" value="Search" />
					<input class="reset-button" type="button" value="Reset" >
				</div>
				<div class="col-lg-4 col-md-4 col-xs-4" id="searchresult">
				</div>
			</div>
		</div>	
	</fieldset>
</div>	