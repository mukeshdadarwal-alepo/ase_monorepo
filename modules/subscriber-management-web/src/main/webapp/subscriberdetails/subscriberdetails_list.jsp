










<%@ include file="../init.jsp" %>
<% 
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement");
	
	long plidValADD = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"addcustomerwizard_WAR_subscribermanagement");
	String pNameADD = "addcustomerwizard_WAR_subscribermanagement";
	PortletURL addURLwizard = PortletURLFactoryUtil.create(request, pNameADD, plidValADD, PortletRequest.RENDER_PHASE);
	addURLwizard.setWindowState(WindowState.NORMAL);
	
	PortletURL addSubscriptionsURLwizard = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addSubscriptionsURLwizard.setWindowState(WindowState.NORMAL);
	addSubscriptionsURLwizard.setParameter("mvcPath", "/addsubscriptionswizard/addcustomerwizard_list.jsp");
	addSubscriptionsURLwizard.setParameter("CMD", "subscriptionview");

	PortletURL portletURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	portletURL.setParameter("mvcPath", "/subscriberdetails/view.jsp");
	portletURL.setParameter("CMD","search");
	
	PortletURL renderURLajx1 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURLajx1.setWindowState(LiferayWindowState.POP_UP);
	renderURLajx1.setParameter("mvcPath", "/subscriberdetails/view.jsp");
	renderURLajx1.setParameter("CMD", "searchlist");
	renderURLajx1.setParameter("AJAX_CMD", "setSession");
	String checkBox1 = "<input type='checkbox' name='" + plns + "check' onClick='" + plns + "checkAll(this);'/>";
	
	renderURL.setParameter("mvcPath", "/360customerview/customer_view.jsp");
 	renderURL.setParameter("recId", "recId_value");  
 	renderURL.setParameter("CMD", "viewpage"); 
 	
	PortletURL renderURL3 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL3.setParameter("mvcPath", "/ase/home_action");
	//renderURL3.setParameter("CMD","approve");
	
	int countColumn =0;
	String affiliateName="";
	
	int affIndex = 0;
	 boolean isViewEnabled = GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("ViewAllSubscriber", "ViewAllSubscriber", "Message.properties"));
	 
	if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null)
	{
		affIndex = Integer.parseInt((sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) + ""));
		if(AffiliatesLocalServiceUtil.getAffiliates((long) affIndex).getPartnerType() != 3 && isViewEnabled)
		{    
		    affIndex=0;
		}
	}
	
	PortletURL emailUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE); 
	emailUrl.setParameter("mvcPath", "/subscriberdetails/sendEmailToSubscribers.jsp"); 
	emailUrl.setParameter("CMD", "sendemail");
	emailUrl.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL smsUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE); 
	smsUrl.setParameter("mvcPath", "/subscriberdetails/sendSmsToSubscribers.jsp"); 
	smsUrl.setParameter("CMD", "sendpassword");
	smsUrl.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL reindexUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE); 
	reindexUrl.setParameter("mvcPath", "/subscriberdetails/view.jsp"); 
	reindexUrl.setParameter("CMD", "reindexEntity");
	reindexUrl.setParameter("ENTITY", Subscriber.class.getName());
	
	PortletURL openDeletePopup = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	openDeletePopup.setParameter("mvcPath", "/subscriberdetails/deleteSubscriber.jsp");
	openDeletePopup.setParameter("CMD", "OpenDeletePopup"); 
	openDeletePopup.setWindowState(LiferayWindowState.POP_UP);
	//openDeletePopup.setParameter("recId", recId);
	
	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setParameter("mvcPath", "/subscriberdetails/view.jsp");
	addURL.setParameter("CMD", "form");
	
	PortletURL whatsappUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE); 
	whatsappUrl.setParameter("mvcPath", "/subscriberdetails/whatsappToSubscribers.jsp"); 
	whatsappUrl.setParameter("CMD", "sendwhatsapp");
	whatsappUrl.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL subscribertagsURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE); 
	subscribertagsURL.setParameter("mvcPath", "/subscriberdetails/subscribertags.jsp"); 
	subscribertagsURL.setParameter("CMD", "subscribertags");
	subscribertagsURL.setWindowState(LiferayWindowState.POP_UP);
	
  	StringBuilder getInputParam = new StringBuilder(); 
  	getInputParam.append(PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE)+"&");
  	getInputParam.append("iDisplayLength=1&");
  	getInputParam.append("modelClass="+SubscriberDetail.class.getName()+"&");    
  	getInputParam.append("sColumns=userIndex&");    
  	getInputParam.append("appFilter=mbrUserIndex:");

	Map<String,String> userCategoryMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","UserCategory");
%>

<script type="text/javascript" src="<%=ctxPath %>/js/ckeditor/ckeditor.js?t=122"></script>
<script type="text/javascript">
$(document).ready(function() {
	sessionStorage.clear();
});
</script>
<script type="text/javascript">
	function getTable(row){
	  var str ="";
	  str = str+"<table id='alepo-customerdetails-table-"+row['userIndex']+"' class='display' >";
	  str = str+"<thead>";
	  str = str+"	<tr class='portlet-section-header results-header'>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='CUSTOMER_DETAILS_USERID' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='FIRST_NAME' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='LAST_NAME' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='CUSTOMER_DETAILS_PRODUCTTYPE' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='AFFILIATE' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='CUSTOMER_DETAILS_USEREXPIRYDATE' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='CUSTOMER_DETAILS_LASTMODIFY' />";
		str = str+"</th>";
		str = str+"<th>";
		str = str+"<liferay-ui:message key='USER_INDEX' />";
		str = str+"</th>";
		str = str+"</tr>";
		str = str+"</thead>";
		str = str+"<tbody>";
		str = str+"<tr class='odd'>";
		str = str+"<td colspan='14' class='dataTables_empty' >Loading data from server</td>";
		str = str+"</tr>";
		str = str+"</tbody>";
		str = str+"</table>";
		return str;
	}

	function loadDataTable(row){
		//code to start data Table

		$("#delete-button").css('display', 'none');
		$("#sms-button").css('display', 'none');
		$("#email-button").css('display', 'none');
		$(".reset-button").css('display', 'none');
		$("#add-subscription-button-span").css('display', 'none');
		$(".add-subscription-button").css('display', 'none');
		oTableChildMbrUsers = jQuery('#alepo-customerdetails-table-'+row['userIndex']).dataTable({
			'processing': true,
	        'serverSide': true,
	        'colReorder': true,
	        'pagingType': 'numbers',
	        'dom': '<"alptabletop">r<"alptablewrapper"t>ip<"alptablebottom">',
	        'autoWidth': false,
	        'sTaglibTable': 'true',
	        'ajax': {
	            'url': '<%=cleanResourceURL.toString()%>',
	            'type': 'POST',
	            'data': function(data, callback) {
	                data['processorType'] = 'com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor';
	                data['queryId'] = 'customer.query';
	                data['appFilter'] = 'table.userdetails.mbrUserIndex:'+row['userIndex'];
	                return data;
	            }
	        },
	        'drawCallback': function(settings) {
	            var api = this.api();
	        },
	        'columnDefs': [{
	            'targets': 0,
	            'visible': true,
	            'orderable': true
	        },{
	            'targets': 1,
	            'visible': true,
	            'orderable': true
	        },{
	            'targets': 2,
	            'visible': false,
	            'orderable': true
	        },{
	            'targets': 3,
	            'visible': true,
	            'orderable': false
	        },{
	            'targets': 4,
	            'visible': false,
	            'orderable': false
	        },
			{
	            'targets': 5,
	            'visible': true,
	            'orderable': true
	        },
			{
	            'targets': 6,
	            'visible': true,
	            'orderable': true
	        },
			{
	            'targets': 7,
	            'visible': false,
	            'orderable': true
	        }
			],
			'columns': [{
	            'data': 'userId',
	            'name': 'table.users.userId',
	            'title': 'userId',
				'render': function (  data, type, row  ) { return renderURL(row['userId'], row['userIndex'])}
	        },
	        {
	            'data': 'firstName',
	            'name': 'table.UserDetails.firstName',
	            'title': 'firstName',
				'render': function (  data, type, row  ) { return (row['firstName'] + " " + row['lastName']);}
	        },
	        {
	            'data': 'lastName',
	            'name': 'table.UserDetails.lastName',
	            'title': 'lastName'	            
	        },
	        {
	            'data': 'planName',
	            'name': 'table.Plans.planName',
	            'title': 'planName',
	        },
	        {
	            'data': 'affiliateName',
	            'name': 'Affiliates.affiliateName',
	            'title': 'affiliateName',
				'render': function (  data, type, row  ) { return '';}
	        },
			{
	            'data': 'ExpiryDate',
	            'name': '[d]table.Users.ExpiryDate',
	            'title': 'ExpiryDate',
				'render': function (  data, type, row  ) { return toDateTimeFormat(row['ExpiryDate']);}
	        },
			{
	            'data': 'lastModify',
	            'name': '[d]table.users.lastModify',
	            'title': 'lastModify',
				'render': function (  data, type, row  ) { return toDateTimeFormat(row['lastModify']);}
	        },
			{
	            'data': 'userIndex',
	            'name': 'table.users.userIndex',
	            'title': 'userIndex'
	        }]
		});
		// code end to populate dataTable
	}

		
	

	
	function renderURL(userId, userIndex, withoutAnchor) {
	<%
		String pName = "customerview_WAR_subscribermanagement";
		PortletURL pUsersURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.RENDER_PHASE);
		pUsersURL.setWindowState(WindowState.NORMAL);
		pUsersURL.setParameter("mvcPath", "/360customerview/customer_view.jsp");
		pUsersURL.setParameter("CMD", "view");
		String currentTime=String.valueOf(System.currentTimeMillis());
	%>
		// Base64 encode the parameters
    	var encodedUserIndex = btoa(userIndex.toString());
    	var encodedUserId = btoa(userId.toString());
		var url = '<%=pUsersURL%>' + 
					'&userIndex=' +   encodeURIComponent(encodedUserIndex) + 
					'&_' + '<%=pName%>' + 
					'_recId=' + encodeURIComponent(encodedUserIndex) + 
					'&userId=' + encodeURIComponent(encodedUserId) + 
					'&refreshTime=<%=currentTime%>';
		if(withoutAnchor != null){
			return url;
		}			
		return '<a href="' + url + '">' + userId + '</a>'
	}

	
	function setSession(msg) {
		jQuery.ajax({   
			type: 'POST',
			url: "<%=renderURLajx1%>",
			data: "userIndex=" + msg,
			dataType: 'html',
			error: function(req, textStatus, err){	
			},
			success: function(data, textStatus, req){
				var response = jQuery('<div />').html(data);
				msg=jQuery(response).find("#DataContainer1").html();
			}
		});
	}

	 
	jQuery(document).ready(function() {

		// Add event listener for opening and closing details
		$('#oTableCustomerDetails-table tbody').on('click', 'div.dt-control', function() {
			var tr = $(this).closest('tr');
			var row = oTableCustomerDetails.row(tr);
             var icon = $(this).find('i');
			if (row.child.isShown()) {
				// This row is already open - close it
				row.child.hide();
				tr.removeClass('shown');
				icon.removeClass('fa-angle-up').addClass('fa-angle-down'); // Change icon back to down
			} else {
				// Open this row
				row.child(getTable(row.data())).show();
				tr.addClass('shown');
				icon.removeClass('fa-angle-down').addClass('fa-angle-up'); // Change icon to up
				loadDataTable(row.data());
			}
		});
		
	});
	
	function checkAll(obj) 
	{
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		for (var i=0; i<items.length; i++) {
			items[i].checked = obj.checked;
		}
		checkDeleteAll();
	}
	
	
	function checkDeleteAll() 
	{
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		checkedCount=0;
		for (i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	            checkedCount += 1;
	        }
		}
       	if(checkedCount >= 1){
			$('#delete-button').css("display","");
			$('.delete-button').css("display","");
			$('#sms-button').css("display","");
			$('.sms-button').css("display","");
			$('#email-button').css("display","");
			$('.email-button').css("display","");
			$('.reset-button').css("display","");
			$("#add-subscription-button-span").css('display', '');
			$(".add-subscription-button").css('display', '');
       	}else{
       		$('#delete-button').css("display","none");
       		$('.delete-button').css("display","none");
			$('#sms-button').css("display","none");
			$('.sms-button').css("display","none");
			$('#email-button').css("display","none");
			$('.email-button').css("display","none");
			$('.reset-button').css("display","none");
			$("#add-subscription-button-span").css('display', 'none');
			$(".add-subscription-button").css('display', 'none');
       	}

		return false;
	}
	
	function checkAllRev() 
	{
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		size = items.length;
		if(size == getCheckedCount()) {
			document.getElementsByName("check")[0].checked = true;

		} else {
			document.getElementsByName("check")[0].checked = false;
		}
		checkDeleteAll();
	}
	
	function getCheckedCount() 
	{
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		checkedCount=0;
		for (i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	        	checkedCount += 1;
	        }
		}
		return checkedCount;
	}
	
	function sendEmail(param) {	
		var selectedUsers = "";
		var userIndex = "";
		var isMultipleSelected = false;
		if(param == "multipleEmail") 
		{
			var items = document.getElementsByName("<portlet:namespace/>deleteItem");
			if(items.length >1){
				isMultipleSelected = true;
			}
			for (i=0; i< items.length; i++){
		        if(items[i].checked){
		        	selectedUsers = selectedUsers+","+items[i].value; 	
		        }
			}
			userIndex = selectedUsers.substring(1,selectedUsers.length);
			var url = '<%= emailUrl %>' + '&' + '<%=plns%>' + 'userIndex=' + userIndex + '&' + 'isFromCustomerList=true'+ '&' + 'isMultipleSelected='+ isMultipleSelected;
		    //var w = window.open(url, '','height=550,width=600,toolbar=0,resizable=0,scrollbars=1'); 
			modalPopup('Send Email', url, 550, 600); 
		    //w.focus();
		}		
	}
	function sendSms(param) {	
		var selectedUsers = "";
		var userIndex = "";
		var isMultipleSelected = false;
		if(param == "multipleSms") 
		{
			var items = document.getElementsByName("<portlet:namespace/>deleteItem");
			if(items.length >1){
				isMultipleSelected = true;
			}
			for (i=0; i< items.length; i++){
		        if(items[i].checked){
		        	selectedUsers = selectedUsers+","+items[i].value; 	
		        }
			}
			userIndex = selectedUsers.substring(1,selectedUsers.length);
			var url = '<%= smsUrl %>' + '&' + '<%=plns%>' + 'userIndex=' + userIndex + '&' + 'isFromCustomerList=true'+ '&' + 'isMultipleSelected='+ isMultipleSelected;
		    //var w = window.open(url, '','height=250,width=300,toolbar=0,resizable=0,scrollbars=1'); 
		    modalPopup('Send SMS', url, 450, 500);
		    //w.focus();
		}		
	}
	
	function reindex(param)
	{
		var selectedUsers = "";
		var userIndex = "";
		var isMultipleSelected = false;
		if(param == "reindexUsers") 
		{
			var items = document.getElementsByName("<portlet:namespace/>deleteItem");
			if(items.length >1)
			{
				isMultipleSelected = true;
			}
			for (i = 0; i < items.length; i++)
			{
		        if(items[i].checked)
		        {
		        	selectedUsers = selectedUsers + "," + items[i].value; 	
		        }
			}
			userIndex = selectedUsers.substring(1, selectedUsers.length);
			var reindexmsg = "Are you sure you want to reindex record(s)?";
			if(confirm(reindexmsg)) {
				//reIndexAjaxCall();
				$.ajax({
					type:"POST",
					dataType : "json",
					url : '<%=reindexUrl%>',
					data : {"primaryKeyIndexes":userIndex},
					beforeSubmit:function() {
						$.blockUI({ message: '<h4><i class="fa fa-spinner fa-spin"></i> Applying reindex on selected elements. It might takes several minutes.Please Wait ...</h3>'});
					},
					success: function(json){
						if(json.statusCode == "0")
						{
							$("#statusdiv").html('<span class="response portlet-msg-success"> '+ json.statusText +' </span>').css('display','block');
						}
						else
						{
							if(json.statusText != undefined)
				    		{
				    			$("#statusdiv").before().html('<span class="response portlet-msg-error"> '+ json.statusText +' </span>').css('display','block');
				    		}
						}
						$.unblockUI();
					},
					error:function(json){
						$.unblockUI();
					}
				});
			}
		}
	}
	
	function sendWhatsApp(){
		var selectedUsers = "";
		var userIndex = "";	
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");			
			for (i=0; i< items.length; i++){
		        if(items[i].checked){
		        	selectedUsers = selectedUsers+","+items[i].value; 	
		        }
			}
			userIndex = selectedUsers.substring(1,selectedUsers.length);
			var url = '<%= whatsappUrl %>' + '&' + 'userIndexes=' + userIndex + '&' + 'isFromCustomerList=true';		    
			modalPopup('Send WhatsApp', url,'450','310');
		    
	}
	
	function getCheckedCounts() 
	{
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		checkedCount=0;
		for (i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	        	checkedCount += 1;
	        }
		}
		return checkedCount;
	}
	
	function sendIndividualSMS()
	{
		if(getCheckedCounts() == 0)
		{
			alert("Please select atleast one user to send SMS.");
			return false;
		}
		sendSms("multipleSms");
		return false;
	}
	
	function reIndex()
	{
		if(getCheckedCounts() == 0)
		{
			alert("Please select atleast one user to Reindex.");
			return false;
		}
		reindex("reindexUsers");
		return false;
	}
	
	function sendIndividualEmail()
	{
		if(getCheckedCounts()==0){
			alert("Please select atleast one user to send Email.");
			return false;
		}
		sendEmail("multipleEmail");
		return false;		
	}
	
	function whatsappToSubscriber()
	{
		if(getCheckedCounts()==0){
			alert("Please select atleast one user to WhatsApp.");
			return false;
		}
		sendWhatsApp();
		return false;		
	}
	
	function checkMBRUser()
	{
		var popupurl='<%= openDeletePopup.toString() %>';
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		var mbrUserCount=0;
		var onembrPresent = false;
		for (i=0; i< items.length; i++)
		{	
	        if(items[i].checked)
	        {	        
	        	//alert("checking called");
	        	var userIndex=items[i].value;
	        	var url = '<%=getInputParam%>'+userIndex;
	        	$.ajax({
				  url: url,
				  dataType: 'json',
				  async: false,
				  success: function(json) {
				    mbrUserCount=json.aaData.length;
					if(mbrUserCount > 0){
						onembrPresent = true;
					}
				  }
				});
				if(onembrPresent){
					popupurl = '<%= openDeletePopup %>' + '&' + '<%=plns%>' + 'MBRUSER=isMBR';
					break;
				}else{
					popupurl = '<%= openDeletePopup %>' + '&' + '<%=plns%>' + 'MBRUSER=notmbr';
				}
		     }
		}
			modalPopup('Delete Users', popupurl,'450','310');
			
	}
	function addSubscription(){
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		var subscriberIndex;
		var selectedCount=0;
		for (i=0; i< items.length; i++){
	        if(items[i].checked){
	        	subscriberIndex = items[i].value;
	        	selectedCount++;
	        }
		}
		if(selectedCount>1){
			alert('Please select single subscriber!');
			return false;
		}else{
	        var addSubscriptionURL='<%=addSubscriptionsURLwizard.toString()+"&subscriberIndex="%>'+subscriberIndex;
			window.location=addSubscriptionURL;
		}
		return false;
	}
	
	function bulkUpdateSubscribertags()
	{
		if(getCheckedCounts()==0){
			alert("Please select atleast one user to update tag.");
			return false;
		}
		updateSubscribertags();
		return false;		
	}
	
	
	
	function updateSubscribertags(){
		var selectedUsers = "";
		var userIndex = "";	
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");			
			for (i=0; i< items.length; i++){
		        if(items[i].checked){
		        	selectedUsers = selectedUsers+","+items[i].value; 	
		        }
			}
			userIndex = selectedUsers.substring(1,selectedUsers.length);
			var url = '<%= subscribertagsURL %>' + '&' + 'userIndexes=' + userIndex + '&' + 'isFromCustomerList=true';		    
			modalPopup('Update Subscriber Tags', url,'450','400');
		    
	}

	function getAppFilter(formId, data)
	{	
		var isMBR=$("#isparent").val();		
		var queryId = "";
		if(isMBR == 0 && isMBR != '' ){
			queryId = "customerchild.query";
		}else{
			queryId = "customer.query";	
		}
		data['queryId']=queryId;
		<%	if(affIndex != 0) {	%>
			data['appFilter']="table.userdetails.affiliateIndex:"+ "<%=affIndex%>";
		<%	}	%>
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableCustomerDetails"
		datatableColumns="
				checkbox,
				table.users.userId,
				table.userDetails.firstName,
				table.userDetails.lastName,
				table.userDetails.usercategory,
				table.plans.planName,
				table.affiliates.affiliateName,
				[d]table.users.lastModify,
				table.users.userIndex,
				table.userhierarchy.isparent,
				table.userDetails.company,
				customer_child"
		queryId="customer.query"
		processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
		entityClass="<%=Subscriber.class.getName()%>"
		sAjaxSource="<%=cleanResourceURL.toString() %>"
		languageKeyPrefix="CUSTOMER_DETAILS"
		sortedColumnIndex="1,2,3,4,5,7,8,9,10" 
		hiddenColumnsIndex="3,4,6,8,9,10" 
		deleteVisible="false" 
		deleteKeyColumnIndex="8"
		addVisible="false" 
		showUpdateLink="false" 
		addUpdateWithPopup="false"
		usePostMethod="true"
		showListCard="false"
		beforecallbackfunction="getAppFilter">

		<fnrender columnIndex="0">
        	return '<input type="checkbox" name="<portlet:namespace/>deleteItem"' +  ' value="'+ row['userIndex'] + '"' + ' onClick="checkAllRev();" />';
    	</fnrender>
		<fnrender columnIndex="1">
			return renderURL(row['userId'],row['userIndex']) ;
    	</fnrender>
    	<fnrender columnIndex="2">
        	return (row['firstName'] + " " + row['lastName']) ;
    	</fnrender>
    	<fnrender columnIndex="4">
        	if(row['usercategory'] == "2"){
				return "<%=userCategoryMap.get(String.valueOf("2"))%>";
			} else if(row['usercategory'] == "3"){
				return "<%=userCategoryMap.get(String.valueOf("3"))%>";
			} else if(row['usercategory'] == "4"){
				return "<%=userCategoryMap.get(String.valueOf("4"))%>";
			} else if(row['usercategory'] == "5"){
				return "<%=userCategoryMap.get(String.valueOf("5"))%>";
			} else if(row['usercategory'] == "6"){
				return "<%=userCategoryMap.get(String.valueOf("6"))%>";
			} else{
				return "<%=userCategoryMap.get(String.valueOf("1"))%>";
			}
    	</fnrender>
		<fnrender columnIndex="6">
        	return '';
    	</fnrender>
		<fnrender columnIndex="7">
		    return toDateTimeFormat(row['lastModify']);
		</fnrender>
       <fnrender columnIndex="11">
           if(row['isparent'] == "1"){
               return '<div class="dt-control dt-width"><i class="fa-solid fa-angle-down"></i></div>';
           }
       </fnrender>
    	

		<actionHTML>
			<button type="button" id="add-button" class="add-button float-right oTableBillingPolicy-list_addbutton btn btn-primary" onclick="location.href='<%=addURLwizard.toString()%>'"><i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key="Add"/></button>
			<button type="button" id="delete-button" class="delete-button oTableInventory_delete-button float-right" onclick="return checkMBRUser();" style="display: none;"><i class="fa-regular fa-trash-can btn-icon"></i> <liferay-ui:message key="DELETE"/></button>
			
			<button type="button" class="sms-button view-button float-right" onclick="return sendIndividualSMS()" style="display:none"><i class="fa-solid fa-comment-sms btn-outline-icon"></i> <liferay-ui:message key="SEND_INDIVIDUAL_SMS"/></button>
			<button type="button" class="email-button view-button float-right" onclick="return sendIndividualEmail()" style="display:none"><i class="fa-regular fa-envelope btn-outline-icon"></i> <liferay-ui:message key="SEND_INDIVIDUAL_EMAIL"/></button>
			<button type="button" class="sms-button view-button float-right" id="whatsapp-button" onclick="return whatsappToSubscriber();" style="display:none"><i class="fa-brands fa-whatsapp btn-outline-icon"></i> <liferay-ui:message key="WHATSAPP_TO_CUSTOMER"/></button>
			<button type="button" class="add-subscription-button view-button float-right" onclick="return addSubscription();" style="display:none"><i class="fa-solid fa-plus btn-outline-icon"></i> <liferay-ui:message key="ADD_SUBSCRIPTION"/></button>
			<button type="button" class="sms-button view-button float-right" id="subscribertag-button-button" onclick="return bulkUpdateSubscribertags();" style="display:none"><i class="fa-solid fa-user-pen btn-outline-icon"></i> <liferay-ui:message key="UPDATE_SUBSCRIBER_TAG"/></button>
			<%  if(request.getParameter("fromHome") != null && !request.getParameter("fromHome").equals("")) { %>
				<button type="button" id="cancel-button" class="view-button float-right" onclick="Liferay.Popup.close(this)"><i class="fa-solid fa-xmark btn-outline-icon"></i> Cancel</button>
			<%	} %>
	
					
		</actionHTML>

</alepo-datatable:datatable>