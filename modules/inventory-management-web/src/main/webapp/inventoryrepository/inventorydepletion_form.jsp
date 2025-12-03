
<%@ include file="../init.jsp"%>








<%
	long recordId = GetterUtil.getLong(request.getParameter("recId"));
	InventoryDepletionThreshold inventoryDepletionThreshold = InventoryDepletionThresholdLocalServiceUtil.createInventoryDepletionThreshold(0L);
	inventoryDepletionThreshold.setInventoryTypeIndex(0L);
	if (recordId>0)
	{
	    try
	    {
	    	inventoryDepletionThreshold = InventoryDepletionThresholdLocalServiceUtil.getInventoryDepletionThreshold(recordId);
	    }
	    catch (Exception e)
	    {
	        
	    }
	}
	Long affiliateIndex = 0l;
	 if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null)
    {
    	affiliateIndex = (Long)sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
    }
	int index = 0;
	request.setAttribute("inventoryDepletionThreshold", inventoryDepletionThreshold);
	request.setAttribute("affiliateIndex", affiliateIndex);
    List<InventoryType> inventoryTypeList = InventoryTypeLocalServiceUtil.getInventoryTypes(0, InventoryTypeLocalServiceUtil.getInventoryTypesCount());
    request.setAttribute("inventoryTypeList",inventoryTypeList);
    request.setAttribute("states",SystemConfigurationsLocalServiceUtil.getConfiguration("admin","InventoryStatus"));
	Map<Long,Long> affliateInventoryTypeMap = InventoryDepletionThresholdLocalServiceUtil.getDepletionThresholdList(affiliateIndex);
    
%>

<portlet:actionURL var="createURL">

	<portlet:param name="CMD" value="addInventoryDepletionThreshold" />
	<portlet:param name="ENTITY"
		value="com.alepo.se.crm.inventory.model.InventoryDepletionThreshold" />
	<portlet:param name="generatePrimaryKey" value="true" />
</portlet:actionURL>


<script type="text/javascript">
	jQuery(document).ready(function(){
		$(".depletionAlertThreshold").attr("disabled",true);
		$(".inventoryTypeIndex").attr("disabled",true);
		<% 	if(recordId != 0L) {	%>
		makeAjaxSubmit('alepo-inventoryDepletionThreshold-fm', true, false);
		<%	} else { %>
			makeAjaxSubmit('alepo-inventoryDepletionThreshold-fm', false, false);
		<%	}	%>

		parent[0].window.jQuery('#alepo-inventoryDepletionThreshold-fm .check').click(function(){
			let idd=this.id;
			if (parent[0].window.jQuery('#'+idd).prop('checked'))
			{
				parent[0].window.jQuery(".text"+idd).prop("disabled",false);
			}
			else
			{
				parent[0].window.jQuery(".text"+idd).prop("disabled",true);
			}
		});

	});

	/*$('#head').click(function(){
    if ($('#head').attr('checked')) {
        $('.changeall').attr('checked',true);
		$(".depletionAlertThreshold").attr("disabled",false);
		$(".inventoryTypeIndex").attr("disabled",false);
    }
	else
	{
		$(".depletionAlertThreshold").attr("disabled",true);
		$(".inventoryTypeIndex").attr("disabled",true);
		$('.changeall').attr('checked',false);
	}
});*/

</script>


 

<div class="card">
<form id="alepo-inventoryDepletionThreshold-fm" name="alepo-inventoryDepletionThreshold-fm" action="${createURL}" method="POST">
	<h4 class="alepo-card-header generic-text-color">
		<alepo-core:message key="INVENTORY_Depletion_Threshold_CONFIG" />
	</h4>
	<div class="alepo-card-body">
		<input
			type="hidden" name="affiliateIndex" value="${affiliateIndex}" />
		<div class="taglib-search-iterator row px-4">


								<div class="portlet-section-header results-header col-md-12 d-flex pb-2">
									<div  class="col-md-4"><label> <alepo-core:message
												key="INVENTORY_TYPE"
												dependson="inventoryTypeIndex" />
									</label></div>
									<div  class="col-md-4"><label> <alepo-core:message
												key="THRESHOLD" dependson="depletionAlertThreshold" />
									</label></div>
									<div  class="col-md-4"> <!--<input type="checkbox" class="checkbox" id="head" onChange/>-->
										Edit
									</div>
								</div>


								<%for(Object object:inventoryTypeList)
							 {
								InventoryType inventoryType=(InventoryType)object;
							%>
								<alepo-core:div dependson="depletionAlertThreshold" class="col-md-12 d-flex pb-2">
									<alepo-core:div class="col-md-4">
										<label> <%=inventoryType.getInventoryTypeName()%>
										</label>
									</alepo-core:div>
									<input type="hidden" class="number changeall inventoryTypeIndex textmodify<%=index%>" name="inventoryTypeIndex" min="0"	maxlength="11" value="<%=inventoryType.getInventoryTypeIndex()%>"
										/>
									<alepo-core:div class="col-md-4">
										<input class="number changeall depletionAlertThreshold textmodify<%=index%>" type="text" name="depletionAlertThreshold" min="0"
											maxlength="11"
											value="<%= affliateInventoryTypeMap.containsKey(inventoryType.getInventoryTypeIndex())?affliateInventoryTypeMap.get(inventoryType.getInventoryTypeIndex()):0%>"
											 />
									</alepo-core:div>
									<alepo-core:div class="col-md-4">
									<input type="checkbox" class="changeall check modify<%=index%>" id="modify<%=index%>"/>
									</alepo-core:div>
								</alepo-core:div>
								<%index++;%>
								<%}%>

						</div>
						<br/>
						<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
							<alepo-core:submit id="save-button" languageKey="Save" dependson="save"  iconClass="fa-solid fa-floppy-disk btn-icon"/>
							<input type="button" class="cancel-button" value="<liferay-ui:message key='CANCEL'/>"  onClick="Liferay.Popup.close();" >
						</alepo-core:div>

		</div>

</form>
</div>