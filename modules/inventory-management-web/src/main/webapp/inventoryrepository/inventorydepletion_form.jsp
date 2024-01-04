<jsp:directive.page isELIgnored="false" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.liferay.portal.kernel.log.Log" />
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil" />
<jsp:directive.page import="com.alepo.product.ase.service.InventoryTypeLocalServiceUtil" />
<jsp:directive.page import="com.alepo.product.ase.service.InventoryDepletionThresholdLocalServiceUtil" />
<jsp:directive.page import="com.alepo.product.ase.model.InventoryType" />
<jsp:directive.page import="com.alepo.product.ase.model.InventoryDepletionThreshold" />
<jsp:directive.page import="java.util.Map" />
<%@page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"%>
<%
	long recordId = GetterUtil.getLong(request.getParameter("recId"));
	InventoryDepletionThreshold inventoryDepletionThreshold = new InventoryDepletionThresholdImpl();
	inventoryDepletionThreshold.setInventoryTypeIndex(0L);
	if (recordId>0)
	{
	    try
	    {
	    	inventoryDepletionThreshold = InventoryDepletionThresholdServiceUtil.getInventoryDepletionThreshold(recordId);
	    }
	    catch (Exception e)
	    {
	        
	    }
	}
	Long affiliateIndex = 0l;
	 if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null)
    {
    	affiliateIndex = (Long)session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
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
	<portlet:param name="struts_action"
		value="/ase/inventoryrepository_action" />
	<portlet:param name="CMD" value="addInventoryDepletionThreshold" />
	<portlet:param name="ENTITY"
		value="com.alepo.product.ase.model.InventoryDepletionThreshold" />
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
	});
	$('.check').click(function(){
			var idd=this.id;
		if ($('#'+idd).attr('checked')) 
		{
			$(".text"+idd).attr("disabled",false);
		}
		else
		{
			$(".text"+idd).attr("disabled",true);
		}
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


<form id="alepo-inventoryDepletionThreshold-fm"
	name="alepo-inventoryDepletionThreshold-fm"
	action="${createURL}" method="POST">
	<fieldset>

		 <input
			type="hidden" name="affiliateIndex" value="${affiliateIndex}" />
		<table class="taglib-search-iterator">
			<fieldset style="width: 100%">
				<legend>
					<alepo-core:message key="INVENTORY_Depletion_Threshold_CONFIG" />
				</legend>
				<alepo-core:tr>
					<alepo-core:td colspan="4">
						<table border="1">
							<thead>
								<tr class="portlet-section-header results-header">
									<th align="center" width="30%"><label> <alepo-core:message
												key="INVENTORY_TYPE"
												dependson="inventoryTypeIndex" />
									</label></th>
									<th align="center" width="30%"><label> <alepo-core:message
												key="THRESHOLD" dependson="depletionAlertThreshold" />
									</label></th>
									<th align="center" width="30%"> <!--<input type="checkbox" class="checkbox" id="head" onChange/>-->
										Edit
									</th>

								</tr>
							</thead>
							<tbody>
								<%for(Object object:inventoryTypeList)
							 {
								InventoryType inventoryType=(InventoryType)object;
							%>
								<alepo-core:tr dependson="depletionAlertThreshold">
									<alepo-core:td width="30%">
										<label> <%=inventoryType.getInventoryTypeName()%>
										</label>
									</alepo-core:td>
									<input type="hidden" class="number changeall inventoryTypeIndex textmodify<%=index%>" name="inventoryTypeIndex" min="0"
										maxlength="11"
										value="<%=inventoryType.getInventoryTypeIndex()%>"
										/>
									<alepo-core:td width="30%">
										<input class="number changeall depletionAlertThreshold textmodify<%=index%>" type="text" name="depletionAlertThreshold" min="0"
											maxlength="11"
											value="<%= affliateInventoryTypeMap.containsKey(inventoryType.getInventoryTypeIndex())?affliateInventoryTypeMap.get(inventoryType.getInventoryTypeIndex()):0%>"
											 style="width: 80%;"/>
									</alepo-core:td>
									<alepo-core:td width="30%">
									<input type="checkbox" class="changeall check modify<%=index%>" id="modify<%=index%>"/>
									</alepo-core:td>
								</alepo-core:tr>
								<%index++;%>
								<%}%>
							</tbody>
						</table>
						<br>
						<alepo-core:div class="actions">
							<alepo-core:submit id="save-button" languageKey="Save"
								dependson="save" />
								<input id="cancel-button" type="button" class="cancel"
					value="<liferay-ui:message key="CANCEL" />" onClick="Liferay.Popup.close(this);" />
						</alepo-core:div>
					</alepo-core:td>
				</alepo-core:tr>
			</fieldset>
		</table>
</form>