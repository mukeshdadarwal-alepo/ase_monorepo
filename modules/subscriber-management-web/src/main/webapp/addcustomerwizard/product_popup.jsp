<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.alepo.se.extension.constants.RoleBasedAccessConstants"/>
<jsp:directive.page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.se.taglib.datatable.SearchCriteriasHelper" />
<jsp:directive.page import="com.alepo.se.crm.pc.model.Plan"/>
<jsp:directive.page import="com.alepo.se.crm.pc.service.PlanLocalServiceUtil"/>
<%
	PortletURL renderServices = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderServices.setParameter("CMD","serviceoptionslist");
	renderServices.setParameter("mvcPath", "/addcustomerwizard/serviceoptionslist.jsp");
	renderServices.setWindowState(LiferayWindowState.EXCLUSIVE);
	//Newly added
	renderServices.setParameter("fromAddSubscriber","true");

	Map<String, String> allowedLocationsMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","allowedplanlocations");
    Date currentTime=new Date();  
    PortletURL postRequest = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    postRequest.setWindowState(LiferayWindowState.NORMAL);
%>

<script type="text/javascript" src="<%=request.getContextPath()%>/js/js_wizard/wizard_custom.js?<%=currentTime%>"></script>

<script type="text/javascript">

    var postRequest="<%=postRequest%>";
 	var planMap = {};
	function setPlan( productIndex, productName )
	{	
        console.log("productName",productName);
        parent.document.getElementById('productName').value =productName;
        parent.document.getElementById('productsName').value =productName;
        $('.productDescription').html('');
		var productName=$("#productName").val();
		getPlanContractList($("#productName").val());
        parent.callServiceList();
        setTimeout(function() {
            closePopup('product_Popup');
        }, 500);	
	}
	
	
	function getPlanContractList(planName){
		if (planName != ""){
			var postData = {
					"CMD": "getPlanContractList",
					"planName":planName
			};	
			processAjaxPostRequest(postRequest, postData, function(err,data){
				if(err){
					alert('Failed to get contract list, please try again');
					return;
				}		
				$('#contractIndex').html('<option value="">None</option>');
				if(data.statusCode==0 && data.additional && data.additional.rowMap){
					var rowMap = data.additional.rowMap;
					for(var i=0;i<rowMap.length;i++){
						$('#contractIndex').append('<option value='+rowMap[i].contractIndex+'>'+rowMap[i].contractname+'</option>');
					}
				}
			});
		}
	}
	
	function callServiceList() {
	    var productName = parent.document.getElementById('productName').value;
	    var subscriptionType = '';
	    var contractIndex = '';
	    var optionalServices = $("#purchaseOptionsKeys").val();
	    $('.response').remove();

	    if ($('#subscriptionTypeSelect').val() != null && $('#subscriptionTypeSelect').val() != '') {
	        subscriptionType = $('#subscriptionTypeSelect').val().join() + ",";
	    }
	    if ($('#contractIndex').val() != '') {
	        contractIndex = $('#contractIndex').val();
	    }
	    if ($('.cb-value').is(':checked')) {
	        optionalServices = '0';
	    }

	    // Update product description with trimming and popover
	    if (productName != "" && productName != undefined) {
	        if (planMap && planMap[productName]) {
	        	console.log("inner if called");
	            var fullDescription = planMap[productName];
	            var trimmedDescription = fullDescription.length > 150 ? fullDescription.substr(0, 150) + "..." : fullDescription;

	            $('.productDescription').text(trimmedDescription);

	            // Remove existing popover
	            $('.productDescription').popover('dispose');

	            // Add new popover if description is trimmed
	            if (fullDescription.length > 150) {
	                $('.productDescription').popover({
	                    trigger: 'hover',
	                    content: fullDescription,
	                    placement: 'bottom',
	                    container: 'body',
	                    template: '<div class="popover" role="tooltip" style="max-width: 500px;"><div class="arrow"></div><h3 class="popover-header"></h3><div class="popover-body"></div></div>'
	                });
	            }
	        } else {
	            $('.productDescription').text('Description not available');
	            $('.productDescription').popover('dispose');
	        }

	        $("#avptreepane").html($("#loadingdivcontent").html());

	        var renderServiceURL = $('#renderServices').val();
	        var renderURL = renderServiceURL + '&product='
	                      + encodeURIComponent(productName) + '&subscriptionType='
	                      + encodeURIComponent(subscriptionType) + '&optionalServices='
	                      + optionalServices + '&contractIndex='
	                      + encodeURIComponent(contractIndex);
	        $.ajax({
	            url: renderURL,
                beforeSend: function() {
                    console.log("AJAX request is about to be sent");
                },
	            success: function(data) {
	                parent.$("#ServiceViewer").html(data);
	                $("#ServiceViewer").hide().show(0);
	            },
	            error: function(data) {
	                $.ajax({
	                    url: renderURL,
	                    success: function(data) {
	                        parent.$("#ServiceViewer").html(data);
	                    },
	                    error: function(data) {
	                        parent.$("#ServiceViewer").html('');
	                        console.log('Something went wrong');
	                        $(".crudform").before('<span class="response portlet-msg-error"> Something went wrong please contact Administrator ! </span>');
	                    },
	                    timeout: 300
	                });
	            },
	            timeout: 300
	        });
	    } else {
	        $("#ServiceViewer").html("");
	        $('.productDescription').text(''); // Clear description if no product is selected
	        $('.productDescription').popover('dispose'); // Remove popover if no product is selected
	    }

	    $('.tab-content').removeAttr('style');
	    $('.tab-content').attr('style', 'height: auto');
	}
    
</script>
<input id="renderServices" type="hidden" value="<%=renderServices%>"/>

<alepo-datatable:datatable tableIdentifier="oTableProducts"
    datatableColumns=
    "table.plans.PLANINDEX,
     table.plans.PLANNAME,
     table.plans.DESCRIPTION,
     table.billingPolicies.billingPolicyName,
     table.billingPolicies.isPrepaid,
     table.plans.AVAILABLEONDAYS,
     table.plans.active"
     searchColumns="
     table.plans.PLANNAME,
     table.BILLINGPOLICIES.ISPREPAID,
     table.ALLOWEDPLANLOCATIONS.CONFIGKEY@PRODUCT_LOCATION,
     table.TAGSANDTOKENS.TAG_TOKEN@PLAN_TAG"
     
      queryId="PLANS.LIST"
      deleteVisible="false"
      languageKeyPrefix="PLANS"
      entityClass="<%=Plan.class.getName()%>"
      processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
      addVisible="false"  
>

<searchColumnCriterias columnName="table.BILLINGPOLICIES.ISPREPAID">
</searchColumnCriterias>
<searchColumnValues columnName="table.BILLINGPOLICIES.ISPREPAID">
    =All,0=Postpaid,1=Prepaid
</searchColumnValues>
<searchColumnCriterias columnName="table.ALLOWEDPLANLOCATIONS.CONFIGKEY">
</searchColumnCriterias>
<searchColumnValues columnName="table.ALLOWEDPLANLOCATIONS.CONFIGKEY">
        <%=SearchCriteriasHelper.getCriteriaByMap(allowedLocationsMap, true) %>			
</searchColumnValues>

<fnrender columnIndex="1"> 

   return "<a href=\"javascript:;;\" onclick=\"setPlan(\'"+ row['PLANINDEX'] + "\',\'" + row['PLANNAME'] +"\');\">" + row['PLANNAME'] + "</a>"; 
</fnrender>

<fnrender columnIndex="4">
   if(row['isPrepaid']== ""){
       return "ALL";
   }else if(row['isPrepaid']==1){
       return "Prepaid Plan";
   }
   else if(row['isPrepaid']==0){
       return "Postpaid Plan";
   }
</fnrender>
</alepo-datatable:datatable>	

<button type="button" id='cancel-button' class="float-right" onclick="Liferay.Popup.close(this);">
    <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
    </button>