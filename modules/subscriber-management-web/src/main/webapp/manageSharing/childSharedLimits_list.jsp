

<%@ include file="../init.jsp"%>

<%
	String subscriberID = ParamUtil.getString(request, "subscriberId");
	String subscriberIndex = ParamUtil.getString(request, "subscriberIndex");
	
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(new Long(subscriberIndex));
	
	List<Subscriber> childList = subscriber.fetchChlidSubscribers();
	
	
	actionURL.setParameter("subscriberId", subscriberID);
	actionURL.setParameter("subscriberIndex", subscriberIndex);
	actionURL.setParameter("CMD", "childSharedLimitsList");
	
	actionURL2.setParameter("mvcPath", "/manageSharing/childSharedLimits_list.jsp");
	actionURL2.setParameter("subscriberId", subscriberID);
	actionURL2.setParameter("subscriberIndex", subscriberIndex);
	actionURL2.setParameter("CMD", "setSharedDataLimit");
	
	ResourceURL resourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	resourceURL.setParameter("BLOCK_MODE", "true");
	resourceURL.setParameter("appFilter", "table.userDetails.mbruserindex:" + subscriberIndex);
	
	request.setAttribute("childList", childList);
%>
<script type="text/javascript">

	var selectedObject = [];
	var storedJSONObj = {};
	var sharedLimitJSONObj = {};

	$(document).ready(function(){
		storedJSONObj = {};
		sharedLimitJSONObj = {};
		makeAjaxSubmit('alepo-managesharing-fm', true, true);
		$("#sharingLimit").val(convertByteToGbMbKb('0'));
		$("#comments").val("");
		setDefaultValues();
	});
	
	function loadChildSharedAllocatedData(){
		$.ajax({
			type: "POST",
			dataType: "json",
			url: '<%=actionURL%>',
			data: {},
			success: function(json)
			{	
				if(json && json.statusCode == "0" && json.additional && json.additional.childListJSON)
				{
						loadChildSharedAllocation(json.additional.childListJSON);
				}
				else
				{
					console.log("No data found");
				}
			},
			error: function(xhr, status, error) {
			    console.error("AJAX Error:", status, error);
			}
		});
	}
	
	function loadChildSharedAllocation(json){
		var dataJSON = $.parseJSON(json);
		var checkData = false;
		$.each(dataJSON.data, function(key, jsonObj)
		{
			var convertAllocation = 0;
			var allocation = jsonObj.allocation;
			
			if(allocation.match(/^\d+$/))
			{
				checkData = true;
				convertAllocation = convertByteToGbMbKb(allocation);
				var checkBox = '<input type="checkbox" name="deleteItem" onClick="checkAllRev(this);" />';
				var dataROW = "<tr><td>"+jsonObj.subscriberid+"</td><td>"+jsonObj.planname+"</td>" +
				"<td>"+jsonObj.msisdn+"</td><td>"+jsonObj.imsi+"</td>"+
				"<td>"+jsonObj.expirydate+"</td><td>"+convertAllocation+"</td>"+
				"<td>"+checkBox+"</td></tr>"
			}
			else
			{
				convertAllocation = allocation;
				var checkBox = '';
				var dataROW = "<tr><td>"+jsonObj.subscriberid+"</td><td>"+jsonObj.planname+"</td>" +
				"<td>"+jsonObj.msisdn+"</td><td>"+jsonObj.imsi+"</td>"+
				"<td>"+jsonObj.expirydate+"</td><td style='color:RED'>"+convertAllocation+"</td>"+
				"<td>"+checkBox+"</td></tr>"
			}
			
			$("#oTableChildUserTBody").append(dataROW);
		});
		if(checkData == false)
		{
			$("#save-button").remove();
		}
	}
	
	function checkAllRev(obj){
		var parentObj = $(obj).parents("form:first");
		var items = $("[name=deleteItem]",$(parentObj));
		size = items.length;
		if(size == getCheckedCount(obj)) {
			$("[name=check]",$(parentObj)).attr("checked","checked");
		} else {
			$("[name=check]",$(parentObj)).removeAttr("checked");
		}
		checkDeleteAll(obj);
	}
	
	function getCheckedCount(obj){
		var parentObj = $(obj).parents("form:first");
		var items = $("[name=deleteItem]",$(parentObj)) ;
		checkedCount=0;
		for (i=0; i<items.length; i++)
		{
			if(items[i].checked)
			{
				checkedCount += 1;
			}
		}
		return checkedCount;
	}
	
	function checkAll(obj){
		var parentObj = $(obj).parents("form:first");
		var items = $("[name=deleteItem]",$(parentObj)) ;
		for (var i=0; i<items.length && !items[i].disabled; i++) 
		{
			items[i].checked = obj.checked;
		}
		checkDeleteAll(obj);
	}	

	function checkDeleteAll(obj){
		selectedObject = [];
		var parentObj = $(obj).parents("form:first");
		var items = $("[name=deleteItem]", $(parentObj));
		checkedCount=0;
		for (i=0; i< items.length; i++)
		{
			if(items[i].checked)
			{
				checkedCount += 1;
				selectedObject.push(items[i]);
			}
		}
		return false;
	}
	
	function setDefaultValues(){
		var defaultLimitValue = "0";
		$("#sharingLimit").val(convertByteToGbMbKb('0'));
		$("#comments").val("");
		$("#oTableChildUserTBody").empty();
		loadChildSharedAllocatedData();
		sharedLimitJSONObj = {};
		$('#alepo-managesharing-fm').find('[name=check]').each(function(){
			$(this).attr('checked', false);
		});
		$('#alepo-managesharing-fm').find('[name=deleteItem]').each(function(){
			$(this).attr('checked', false);
		});
	}
	
	function setLimitValueOfObject(element, value){
		var obj = element;
		var currentChildren = $($(obj).parents()[1]).children();
		var limitObj = currentChildren[5];
		var subscriberId = $(currentChildren[0]).html();
		var convertValue = parseInt(convertGbMbKbToByte(value));
		var limitComments = $("#comments").val();
		var dataJSON = {"limit": convertValue, "comments": limitComments};
		sharedLimitJSONObj[subscriberId]=dataJSON;
		value = convertByteToGbMbKb(convertValue);
		$(limitObj).html(value);
	}
	
	function checkJSONEmpty(sharedLimitJSONObj){
		if(Object.keys(sharedLimitJSONObj).length > 0)
		{
			return false;
		}
		return true;
	}
	
	function applySharingLimit(){
		var limitValue = $("#sharingLimit").val();
		var limitComments = $("#comments").val();
		
		if(checkLimitValue(limitValue))
		{
			if(selectedObject.length>0)
			{
				$.each(selectedObject, function(i, val) {
					setLimitValueOfObject(val, $("#sharingLimit").val());
				});
			}
			else
			{
				alert("Please select customer.");
				return false;
			}
			if(checkJSONEmpty(sharedLimitJSONObj))
			{
				alert("Blank Shared limit is not allowed.");
				return false;
			}
		}
		else
		{
			return false;
		}
		return true;
	}
	
	function checkLimitValue(limitValue){
		if(limitValue.length > 0)
		{
			if (limitValue.indexOf(':') == -1) 
			{
				alert("Add Shared limit value in GB:MB:KB format only.");
				return false;
			}
			else
			{
				var limitArray = limitValue.split(':');
				
				if(limitArray.length != 3)
				{
					alert("Add Shared limit value in GB:MB:KB format only.");
					return false;
				}
				else
				{
					var zeroFlag = true;
					for(var i=0; i<limitArray.length; i++)
					{
						var value = limitArray[i];
						if(!value)
						{
							value='0';
							limitArray[i] = value;
						}
						if(!value.match(/^\d+$/))
						{
							alert("Provide numeric value for GB:MB:KB");
							return false;
						}
						
					}
				}
			}
		}
		else
		{
			alert("Blank Shared limit is not allowed.");
			return false;
		}
		return true;
	}
	
	function submitChildSharedLimit(){
		if(applySharingLimit())
		{
			if(!checkJSONEmpty(sharedLimitJSONObj))
			{
				$("#childSubscribers").val(JSON.stringify(sharedLimitJSONObj));
				return true;
			}
			return false;
		}
		return false;
	}
	
	function onSuccessExecute(data){
		setDefaultValues();
	}
	
	function onfailureExecute(data){
		$('.response').remove();
		$("#alepo-managesharing-fm").before('<span class="response portlet-msg-error"> ' + data.statusText + ' [Error code '+ data.statusCode +' ]</span>');
		setDefaultValues();
	}
	
	function convertByteToGbMbKb(byteData){
		var byte_data   = byteData;
		var gbData = Math.floor(byte_data / 1073741824);
		var mbData = Math.floor((byte_data - (gbData * 1073741824)) / 1048576);
		var kbData = Math.floor((byte_data - (gbData * 1073741824) - (mbData * 1048576)) / 1024);

		if(isNaN(gbData)) { gbData = 0;}
		if(isNaN(mbData)) { mbData = 0;}
		if(isNaN(kbData)) { kbData = 0;}
			
		var data = gbData+':'+mbData +':'+kbData ;
		return data+"(GB:MB:KB)";
	}
	
	function convertGbMbKbToByte(inputVolume){
		var gbData  = 0;
		var mbData  = 0;
		var kbData  = 0;
		var pieces = [];
		
		pieces = inputVolume.split(':');
		gbData = parseInt(pieces[0]) * 1024 * 1024 * 1024;
		mbData = parseInt(pieces[1]) * 1024 * 1024;
		kbData = parseInt(pieces[2]) * 1024;
		
		if(isNaN(gbData)) { gbData = 0;}
		if(isNaN(mbData)) { mbData = 0;}
		if(isNaN(kbData)) { kbData = 0;}
		
		var byteData = kbData + mbData + gbData;
		return byteData;
	}
	
</script>

	<form id="alepo-managesharing-fm" name="<portlet:namespace/>fm" action="<%=actionURL2%>" method="POST">
		<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)%>"/>
		<input type="hidden" id="childSubscribers" name="childSubscribers" />
		<alepo-core:div class="taglib-search-iterator row px-4">
						<%-- <alepo-core:div class="col-md-6 pb-2" style="display:none;">
							<alepo-core:td>
								<label><alepo-core:message key="SHARING_BANKS"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:select id="sharedBanks" name="sharedBanks">
									<option value=""><alepo-core:message key="SELECT_BANKS" /></option>
									<option value=""> PCRF Shared Bank </option>
								</alepo-core:select>
							</alepo-core:td>
						</alepo-core:div class="col-md-6 pb-2"> --%>
						<alepo-core:div class="col-md-12 pb-2" dependson="sharingLimit">
							<alepo-core:div class="row">
								<label><alepo-core:message key="SHARING_LIMIT" dependson="sharingLimit"/></label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:input name="sharingLimit" id="sharingLimit" class="w80" maxchars="32" size="18" dependson="sharingLimit" />
								<div>
									<label for="bankUnit">(GB:MB:KB)</label>
								</div>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="col-md-12 pb-2" dependson="manageSharingComments">
							<alepo-core:div class="row">
								<label><alepo-core:message key="MANAGESHARING_COMMENTS" dependson="manageSharingComments"/></label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:textarea name="comments" id="comments" class="comments required" maxchars="50" cols="5" rows="1" dependson="manageSharingComments"></alepo-core:textarea>
							</alepo-core:div>
						</alepo-core:div>

						<div class="actions alepo-card-footer p-3 mx-2">
									<alepo-core:submit id="save-button" onClick="return submitChildSharedLimit();" class="save-button float-right" iconClass="fa-solid fa-circle-check btn-icon" languageKey='MANAGESHARING_APPLY' dependson="apply"/>
						</div>
		</alepo-core:div>
<!-- 		<table class="display"> -->
<!-- 			<thead> -->
<!-- 				<tr class="portlet-section-header results-header"> -->
<%-- 					<th width="15%" class="sorting_disabled"><liferay-ui:message key="SUBSCRIBERID" /></th> --%>
<%-- 					<th width="15%" class="sorting_disabled"><liferay-ui:message key="PRODUCTS_PRODUCT_NAME" /></th> --%>
<%-- 					<th width="15%" class="sorting_disabled"><liferay-ui:message key="MSISDN" /></th> --%>
<%-- 					<th width="15%" class="sorting_disabled"><liferay-ui:message key="IMSI" /></th> --%>
<%-- 					<th width="15%" class="sorting_disabled"><liferay-ui:message key="MANAGESHARING_EXPIRYDATE" /></th> --%>
<%-- 					<th width="15%" class="sorting_disabled"><liferay-ui:message key="LIMIT"/>&nbsp; (GB:MB:KB)</th> --%>
<!-- 					<th width="15%" class="sorting_disabled"><input type='checkbox' name='check' onClick='checkAll(this);'/></th> -->
<!-- 				</tr> -->
<!-- 			</thead> -->
<!-- 			<tbody id="oTableChildUserTBody"> -->
<!-- 			</tbody> -->
<!-- 		</table> -->
		
		

<div class="card">
    <form id="oTableChildUserTBody-list">
       <div class="alepo-list-header card-header list-header-padding bg-white border-bottom card-border-color">
          <div class="row">
             <div class="col-4 generic-text-color list-header-align">
                <liferay-ui:message key="USER_HIERARCHY_LIST" />
             </div>
          </div>
       </div>
       <div class="alepo-card-body card-body card-border-color">
            <div id="oTableChildUserTBody_wrapper" class="dataTables_wrapper no-footer">
                <div class="alptablewrapper">
                    <table id="oTableChildUserTBody_List" class="display dataTable no-footer" aria-describedby="oTableChildUserTBody_info">
                        <thead>
                            <tr class="portlet-section-header results-header">
                                <th class="sorting_disabled" rowspan="1" colspan="1"><liferay-ui:message key="SUBSCRIBERID" /></th>
                                <th class="sorting_disabled" rowspan="1" colspan="1"><liferay-ui:message key="PRODUCTS_PRODUCT_NAME" /></th>
                                <th class="sorting_disabled" rowspan="1" colspan="1"><liferay-ui:message key="MSISDN" /></th>
                                <th class="sorting_disabled" rowspan="1" colspan="1"><liferay-ui:message key="IMSI" /></th>
                                <th class="sorting_disabled" rowspan="1" colspan="1"><liferay-ui:message key="MANAGESHARING_EXPIRYDATE" /></th>
                                <th class="sorting_disabled" rowspan="1" colspan="1"><liferay-ui:message key="MANAGESHARING_LIMIT" />&nbsp; (GB:MB:KB)</th>
                            	<th class="sorting_disabled" rowspan="1" colspan="1"><input type='checkbox' name='check' onClick='checkAll(this);'/></th>                      
                            </tr>
                        </thead>
                        <tbody id="oTableChildUserTBody">
				 		</tbody>
                    </table>
                </div>
            </div>
        </div>
    </form>
</div>
		
		<br/>
		<%-- <div class="actions">
			<alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onclick="Liferay.Popup.close(this);"/>
		</div> --%>
	</form>
