










<%@ include file="../init.jsp" %>
<% 
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_subscribermanagement5231");
	
	long plidValADD = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"addcustomerwizard_WAR_subscribermanagement5231");
	String pNameADD = "addcustomerwizard_WAR_subscribermanagement5231";
	PortletURL addURLwizard = new PortletURLImpl(request, pNameADD, plidValADD, PortletRequest.RENDER_PHASE);
	addURLwizard.setWindowState(WindowState.NORMAL);
	addURLwizard.setParameter("mvcPath", "/addcustomerwizard/addcustomerwizard_list.jsp");
	addURLwizard.setParameter("CMD", "view");
	
	PortletURL addSubscriptionsURLwizard = new PortletURLImpl(request, pNameADD, plidValADD, PortletRequest.RENDER_PHASE);
	addSubscriptionsURLwizard .setWindowState(WindowState.NORMAL);
	addSubscriptionsURLwizard .setParameter("mvcPath", "/ase/addcustomerwizard_action");
	addSubscriptionsURLwizard .setParameter("CMD", "subscriptionview");
		
	String strutsPath = "/ase/subscriberdetails_action";
	
	actionURL.setParameter("CMD", "deleteSubscriber");	

	PortletURL portletURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	portletURL.setParameter("mvcPath", "/subscriberdetails/view.jsp");
	portletURL.setParameter("CMD","search");
	
	PortletURL renderURLajx1 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURLajx1.setWindowState(LiferayWindowState.POP_UP);
	renderURLajx1.setParameter("mvcPath", "/subscriberdetails/view.jsp");
	renderURLajx1.setParameter("CMD", "searchlist");
	renderURLajx1.setParameter("AJAX_CMD", "setSession");
	String checkBox1 = "<input type='checkbox' name='" + plns + "check' onClick='" + plns + "checkAll(this);'/>";
	
	renderURL.setParameter("mvcPath", strutsPath);
 	renderURL.setParameter("recId", "recId_value");  
 	renderURL.setParameter("CMD", "viewpage"); 
 	
	PortletURL renderURL3 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL3.setParameter("mvcPath", "/ase/home_action");
	//renderURL3.setParameter("CMD","approve");
	
	int countColumn =0;
	String affiliateName="";
	
	int affIndex = 0;
	 boolean isViewEnabled = GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("ViewAllSubscriber", "ViewAllSubscriber", "Message.properties"));
	 
	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null)
	{
		affIndex = Integer.parseInt((session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) + ""));
		if(AffiliatesLocalServiceUtil.getAffiliates((long) affIndex).getPartnerType() != 3 && isViewEnabled)
		{    
		    affIndex=0;
		}
	}
	
	PortletURL emailUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE); 
	emailUrl.setParameter("mvcPath", "/subscriberdetails/sendSmsToSubscribers.jsp"); 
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
	openDeletePopup.setParameter("mvcPath", "/360customerview/accountsummary/deleteUsers.jsp");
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
	function getTable(userIndex){
	  var str ="";
	  str = str+"<table id='alepo-customerdetails-table-"+userIndex+"' class='display' >";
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

	function loadDataTable(userIndex){
		var oTableChildMbrUsers;
		var searchColumnsChild='';
		var searchValuesChild='';
		var searchConditionsChild='';
		//code to start data Table
		
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableChildMbrUsers = jQuery('#alepo-customerdetails-table-'+userIndex+'').dataTable({
			"oColVis": {
                "aiExclude": [2]
        	 },
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				$("#delete-button").css('display', 'none');
				$("#sms-button").css('display', 'none');
				$("#email-button").css('display', 'none');
				$(".reset-button").css('display', 'none');
				$("#add-subscription-button-span").css('display', 'none');
				$(".add-subscription-button").css('display', 'none');
				var search = getSearchCriteria('searchCustomerDetails');
				aoData.push( 
						{ "name": "processorType", 	"value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
						{ "name": "queryId",		"value": "customer.query"},
						{ "name" : "appFilter", 	"value": 'table.userdetails.mbrUserIndex:'+userIndex}
						);
				jQuery.getJSON( sSource, aoData, function (json) { 
				
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'rRt',
			"iDisplayLength":1000,
			"bAutoWidth": false,
			"aaSorting": [[ 0, "asc" ]],
			"aoColumnDefs": [
								
								{"sName" : "table.users.userId", "bVisible": true, "bSortable": true,  "aTargets": [0],
									"fnRender": function ( oObj ) {
										return renderURL(row[0], row[7]) ;
									}
								},
								{"sName" : "table.UserDetails.firstName", "bVisible": true, "bSortable": true ,"aTargets": [ 1 ],
									"fnRender": function ( oObj ) {
										return (row[1] + " " + row[2]) ;
									}
								},
								{"sName" : "table.UserDetails.lastName", "bVisible": false, "bSortable": true,  "aTargets": [2]},
		
								{"sName" : "table.Plans.planName", "bVisible": true, "bSortable": false,  "aTargets": [3]},
								{"sName" : "Affiliates.affiliateName", "bVisible": false, "bSortable": false,  "aTargets": [4],
                                    "fnRender": function ( oObj ) {
			                			return '';
									}
								},
								{"sName" : "[d]table.Users.ExpiryDate" ,"bVisible": true, "bSortable": true,  "aTargets": [5],
									"fnRender": function ( oObj ) {
		                				return toDateTimeFormat(row[5]);
									}
								},
								{"sName" : "[d]table.users.lastModify" ,"bVisible": true, "bSortable": true,  "aTargets": [6],
									"fnRender": function ( oObj ) {
		                				return toDateTimeFormat(row[6]);
									}
								},
				                {"sName" : "table.users.userIndex", "bVisible": false, "bSortable": true,  "aTargets": [7]}
				     		]
		});
		// code end to populate dataTable
	}

		
	function details(obj,userIndex)
	{
		var nTr = obj.parentNode.parentNode;
       if ( obj.src.match('minus') )
       {
           /* This row is already open - close it */
           obj.src = "/wintersky-theme/images/ase/plus.png";
           oTableCustomerDetails.fnClose( nTr );
           var aData = oTableCustomerDetails.fnGetData( nTr );
       }
       else
       {
           obj.src = "/wintersky-theme/images/ase/minus.png";
           var aData = oTableCustomerDetails.fnGetData( nTr );
           oTableCustomerDetails.fnOpen( nTr, getTable(userIndex), 'details' );
		   loadDataTable(userIndex);
       }
	}

	
	function renderURL(userId, userIndex, withoutAnchor) {
	<%
		String pName = "customerview_WAR_subscribermanagement5231";
		PortletURL pUsersURL = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
		pUsersURL.setWindowState(WindowState.NORMAL);
		pUsersURL.setParameter("mvcPath", "/360customerview/view.jsp");
		pUsersURL.setParameter("CMD", "view");
		String currentTime=String.valueOf(System.currentTimeMillis());
	%>
		var url = '<%=pUsersURL%>' + 
					'&userIndex=' +  userIndex + 
					'&_' + '<%=pName%>' + 
					'_recId=' + userIndex + 
					'&userId=' + userId + 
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

	
	var oTableCustomerDetails;
	var searchColumns='';
	var searchValues='';
	var searchConditions='';
	var DISPLAY_ALL_SESSIONS=false; 
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableCustomerDetails = jQuery('#alepo-customerdetails-table').dataTable({
			"oColVis": {
                "aiExclude": [3]
        	 },
			"bProcessing": true,
			"bServerSide": true,
			"bFilter": false,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
				var displayall = $("#displayall").val();
				var displayallvalue = "";
				var search = getSearchCriteria('searchCustomerDetails');
				var isMBR=$("#isMBR").val();
				var queryId = "";
				if(isMBR == 0 && isMBR != '' ){
					queryId = "customerchild.query";
				}else{
					queryId = "customer.query";	
				}
				aoData.push( 
						{ "name": "processorType", 		"value": '<%=SQLTableAjaxProcessor.class.getName()%>' },						
						{ "name": "queryId",			"value": queryId},	
						{ "name": "searchColumns", 		"value": search['SEARCH_COLUMNS']},
						{ "name": "searchValues", 		"value": search['SEARCH_VALUES']},
						{ "name": "searchConditions", 	"value": search['SEARCH_CONDITIONS']},
						{ "name": "DISPLAY_ALL", 		"value":  DISPLAY_ALL_SESSIONS}
				<%	if(affIndex != 0) { %>
						,{ "name": "appFilter", 		"value": 'table.userdetails.affiliateIndex:'+'<%=affIndex%>' }
				<%	}	%>
						);
					jQuery.getJSON( sSource, aoData, function (json) { 
						DISPLAY_ALL_SESSIONS = true;
						if (json.iTotalDisplayRecords == 0){
							showSearch('#searchCustomerDetails', '#alepo-customerdetails-list');
							$('#show_filter').css('display','none');
						}
						else{
							//if(json.iTotalDisplayRecords == 1 &&  '<%=ParamUtil.getString(request,"SOURCE").equalsIgnoreCase("DIRECT")%>'){
							//	window.location = renderURL(json.aaData[0][1], json.aaData[0][12], true);
							//}
							hideSearch('#searchCustomerDetails', '#alepo-customerdetails-list');
						}
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 0, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "details",  "bSortable": false, 
										"fnRender": function ( oObj ) {
											var temp = row[8];
											if((row[9]+"")!="1" ){
												// not a mbr user need not t show childMbr
												return "";
											}
											return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="details(this,'+temp+')">';
										}, "sClass": "table_colapse","bSortable": false, "aTargets": [0]
									},
								{"sName" : "table.users.userId", "bVisible": true, "bSortable": true,  "aTargets": [1],
									"fnRender": function ( oObj ) {
										return renderURL(row[1], row[8]) ;
									}
								},
								{"sName" : "table.UserDetails.firstName", "bVisible": true, "bSortable": true ,"aTargets": [ 2 ],
									"fnRender": function ( oObj ) {
										return (row[2] + " " + row[3]) ;
									}
								},
								{"sName" : "table.UserDetails.lastName", "bVisible": false, "bSortable": true,  "aTargets": [3]},
								{"sName" : "table.UserDetails.usercategory", "bVisible": false, "bSortable": true,  "aTargets": [4],
                                    "fnRender": function ( oObj ) {
										if(row[4] == "2"){
											return "<%=userCategoryMap.get(String.valueOf("2"))%>";
										} else if(row[4] == "3"){
											return "<%=userCategoryMap.get(String.valueOf("3"))%>";
										} else if(row[4] == "4"){
											return "<%=userCategoryMap.get(String.valueOf("4"))%>";
										} else if(row[4] == "5"){
											return "<%=userCategoryMap.get(String.valueOf("5"))%>";
										} else if(row[4] == "6"){
											return "<%=userCategoryMap.get(String.valueOf("6"))%>";
										} else{
											return "<%=userCategoryMap.get(String.valueOf("1"))%>";
										}
									}
								},
								{"sName" : "table.Plans.planName", "bVisible": true, "bSortable": true,  "aTargets": [5]},
								{"sName" : "Affiliates.affiliateName", "bVisible": false, "bSortable": false,  "aTargets": [6],
                                    "fnRender": function ( oObj ) {
			                			return '';
									}
								},
								{"sName" : "[d]table.users.lastModify" ,"bVisible": true, "bSortable": true,  "aTargets": [7],
									"fnRender": function ( oObj ) {
		                				return toDateTimeFormat(row[6]);
									}
								},
								{"sName" : "table.users.userIndex", "bVisible": false, "bSortable": true,  "aTargets": [8]},
								{"sName" : "table.userhierarchy.isparent", "bVisible": false, "bSortable": true,  "aTargets": [9]},
								{"sName" : "table.userDetails.company", "bVisible": false, "bSortable": true,  "aTargets": [10]},
				                {"sName" : "checkBox" , "bSortable": false, "aTargets": [11],
                                    "fnRender": function ( oObj ) {
				                		return '<input type="checkbox" name="<portlet:namespace/>deleteItem"' +  ' value="'+ row[8] + '"' + ' onClick="<portlet:namespace/>checkAllRev();" />';
									}
								}
				                
				     		]
		});
	});
	
	function <portlet:namespace/>checkAll(obj) 
	{
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		for (var i=0; i<items.length; i++) {
			items[i].checked = obj.checked;
		}
		<portlet:namespace/>checkDeleteAll();
	}
	
	
	function <portlet:namespace/>checkDeleteAll() 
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
	
	function <portlet:namespace/>checkAllRev() 
	{
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		size = items.length;
		if(size == <portlet:namespace/>getCheckedCount()) {
			document.getElementsByName("<portlet:namespace/>check")[0].checked = true;

		} else {
			document.getElementsByName("<portlet:namespace/>check")[0].checked = false;
		}
		<portlet:namespace/>checkDeleteAll();
	}
	
	function <portlet:namespace/>getCheckedCount() 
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
	
	function <portlet:namespace/>sendEmail(param) {	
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
	function <portlet:namespace/>sendSms(param) {	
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
		    modalPopup('Send SMS', url, 320, 300);
		    //w.focus();
		}		
	}
	
	function <portlet:namespace/>reindex(param)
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
						$.blockUI({ message: '<h4><img src="/wintersky-theme/images/ase/wait30trans.gif" /> Applying reindex on selected elements. It might takes several minutes.Please Wait ...</h3>'});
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
	
	function <portlet:namespace/>sendWhatsApp(){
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
			modalPopup('Send WhatsApp', url);
		    
	}
	
	function <portlet:namespace/>getCheckedCounts() 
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
		if(<portlet:namespace/>getCheckedCounts() == 0)
		{
			alert("Please select atleast one user to send SMS.");
			return false;
		}
		<portlet:namespace/>sendSms("multipleSms");
		return false;
	}
	
	function reIndex()
	{
		if(<portlet:namespace/>getCheckedCounts() == 0)
		{
			alert("Please select atleast one user to Reindex.");
			return false;
		}
		<portlet:namespace/>reindex("reindexUsers");
		return false;
	}
	
	function sendIndividualEmail()
	{
		if(<portlet:namespace/>getCheckedCounts()==0){
			alert("Please select atleast one user to send Email.");
			return false;
		}
		<portlet:namespace/>sendEmail("multipleEmail");
		return false;		
	}
	
	function whatsappToSubscriber()
	{
		if(<portlet:namespace/>getCheckedCounts()==0){
			alert("Please select atleast one user to WhatsApp.");
			return false;
		}
		<portlet:namespace/>sendWhatsApp();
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
			modalPopup('Delete Users', popupurl);
			
	}
	function addSubscription(){
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		console.log('items ',items);
		var subscriberIndex;
		var selectedCount=0;
		for (i=0; i< items.length; i++){
	        if(items[i].checked){
	        	console.log();
	        	subscriberIndex = items[i].value;
	        	selectedCount++;
	        }
		}
		console.log('subscriberIndex ',subscriberIndex ,'selectedCount',selectedCount);
		if(selectedCount>1){
			alert('Please select single subscriber!');
			return false;
		}else{
	        var addSubscriptionURL='<%=addSubscriptionsURLwizard.toString()+"&subscriberIndex="%>'+subscriberIndex;
			console.log('addSubscriptionURL:',addSubscriptionURL);
			window.location=addSubscriptionURL;
		}
		return false;
	}
	
	function bulkUpdateSubscribertags()
	{
		if(<portlet:namespace/>getCheckedCounts()==0){
			alert("Please select atleast one user to update tag.");
			return false;
		}
		<portlet:namespace/>updateSubscribertags();
		return false;		
	}
	
	
	
	function <portlet:namespace/>updateSubscribertags(){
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
			modalPopup('Update Subscriber Tags', url);
		    
	}
</script>

<form id="alepo-customerdetails-list"  name="<portlet:namespace/>fm" action="<%=actionURL%>"
	method="post">
	<div class="actions">
	  <alepo-core:span dependson="addSubscriber">
		<input id="add-button" type="button" value="<liferay-ui:message key="Add"/>" onClick="location.href='<%=addURLwizard.toString()%>'" />
	  </alepo-core:span>
	  <alepo-core:span id="delete-button-span" dependson="deleteSubscriber">
			<input class="delete-button" type="Button" value="<liferay-ui:message key="CUSTOMER_DETAILS_DELETECUSTOMER"/>" onClick="return checkMBRUser();" style="display:none"/>
		</alepo-core:span>
		<%--<input id="search-button" class="search-button" type="button"  value="<liferay-ui:message key="SEARCH_BUTTON"/>" onClick="toggleSearch('#searchCustomerDetails','#alepo-customerdetails-list');" /> --%>
		<alepo-core:span id="sms-button-span" dependson="sendSMS">
			<input class="sms-button" type="button" value="<liferay-ui:message key="SEND_INDIVIDUAL_SMS"/>" onClick="return sendIndividualSMS()" style="display:none"/>
		</alepo-core:span>
		<alepo-core:span id="email-button-span" dependson="sendEmail">
			<input class="email-button" type="button" value="<liferay-ui:message key="SEND_INDIVIDUAL_EMAIL"/>" onClick="return sendIndividualEmail()" style="display:none"/>
		</alepo-core:span>		
		<alepo-core:span id="whatsapp-button-span" dependson="whatsappSubscriber">
			<input class="sms-button" id="whatsapp-button" type="Button" value="<liferay-ui:message key="WHATSAPP_TO_CUSTOMER"/>" onClick="return whatsappToSubscriber();" style="display:none"/>
		</alepo-core:span>
		<alepo-core:span id="add-subscription-button-span" dependson="addSubscription">
			<input class="add-subscription-button" type="Button" value="<liferay-ui:message key="ADD_SUBSCRIPTION"/>" onClick="return addSubscription();" style="display:none"/>
		</alepo-core:span>
		<alepo-core:span id="subscribertag-button-span" dependson="subscribertag">
			<input class="sms-button" id="subscribertag-button-button" type="Button" value="<liferay-ui:message key="UPDATE_SUBSCRIBER_TAG"/>" onClick="return bulkUpdateSubscribertags();" style="display:none"/>
		</alepo-core:span>
		<input type="hidden" id="cColumns" value="" />
		<input type="hidden" id="cSearch" value="" />
	<%  if(request.getParameter("fromHome") != null && !request.getParameter("fromHome").equals("")) { %>
			<input id="cancel-button" type="button" value="Cancel" onClick="Liferay.Popup.close(this)">
	<%	} %>
	</div>
	<br/><br/>	
	<table id="alepo-customerdetails-table" class="display" >
		<thead>
			<tr class="portlet-section-header results-header">
				<th width="1">
				</th>
				<th>
					<liferay-ui:message key="CUSTOMER_DETAILS_USERID" />
				</th>
				<th>
					<liferay-ui:message key="FULL_NAME" />
				</th>
				<th>
					<liferay-ui:message key="LAST_NAME" />
				</th>
				<th>
					<liferay-ui:message key="CUSTOMER_DETAILS_CUSTOMER_TYPE" />
				</th>
				<th>
					<liferay-ui:message key="CUSTOMER_DETAILS_PRODUCTTYPE" />
				</th>
				<th>
					<liferay-ui:message key="AFFILIATE" />
				</th>
				<th>
					<liferay-ui:message key="CUSTOMER_DETAILS_LASTMODIFY" />
				</th>
				<th>
					<liferay-ui:message key="USER_INDEX" />
				</th>
				<th>
					<liferay-ui:message key="IS_MBR" />
				</th>
				<th> <liferay-ui:message key="COMPANY" />  </th>
				<th><liferay-ui:message key="SELECT_ALL" /><br/><%=checkBox1%></th>
			</tr>
		</thead>
		<tbody>
			<tr class="odd">
				<td colspan="14" class="dataTables_empty" >Loading data from server</td>				
			</tr>
		</tbody>
	</table>
</form>