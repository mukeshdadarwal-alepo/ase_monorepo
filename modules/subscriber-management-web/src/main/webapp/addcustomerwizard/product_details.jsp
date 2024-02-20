

































<%@ include file="../init.jsp"%>
<%
    PortletURL renderServices = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderServices.setParameter("CMD","serviceoptionslist");
	renderServices.setParameter("mvcPath", "/addcustomerwizard/serviceoptionslist.jsp");
	renderServices.setWindowState(LiferayWindowState.EXCLUSIVE);
	//Newly added
	renderServices.setParameter("fromAddSubscriber","true");
		
    Log logger = LogFactoryUtil.getLog("Product_details.jsp");
    long timeStamp=new Date().getTime();
	request.setAttribute("test", "test123");    
    Map<String, String> purchaseOptions = ConfUtil.getInstance().getKeyValues("[PurchaseOption]", "Message.properties");
	String purchaseOptionsKeys  =  purchaseOptions.keySet().toString().replaceAll("\\[|\\]","");
	String msisdnAsCustomerId= ConfUtil.getInstance().getKeyValue("Misc", "msisdnAsCustomerId", "Message.properties");
    
%>
<input id="purchaseOptionsKeys" type="hidden" value="<%=purchaseOptionsKeys%>"/>
<input id="renderServices" type="hidden" value="<%=renderServices%>"/>
<div class="taglib-search-iterator row px-4">
     <alepo-core:div class="col-md-6 pb-2">
       <alepo-core:div class="row">
         <label><alepo-core:message key="PRODUCT_LOCATION"/></label>
       </alepo-core:div>
       <alepo-core:div class="row">
           <alepo-core:select id="location"  name="location" onchange="loadProducts();">
                 <option selected value="All"> All</option>
              <% Map<String ,String> allowedLocations =ConfUtil.getInstance().getKeyValues("allowedplanlocations",""); 
                    allowedLocations.remove("All", "All");
              for(Map.Entry<String,String> entry : allowedLocations.entrySet()){
             %>
              <option value="<%=entry.getValue()%>"> <%=entry.getKey() %> </option>
        <% } %>
           </alepo-core:select>
       </alepo-core:div>
       <alepo-core:div class="row">
         <label><alepo-core:message key="PLAN_TYPE"/></label>
       </alepo-core:div>
       <alepo-core:div class="row">
           <alepo-core:select id="contractType"  name="contractType" onchange="loadProducts();">
              <option value="">Both</option>
              <option value="1"><alepo-core:message key="PREPAID"/></option>
               <option value="0"><alepo-core:message key="POSTPAID"/></option>
           </alepo-core:select>
       </alepo-core:div>
     </alepo-core:div>
    <alepo-core:div class="col-md-6 pb-2">
        <alepo-core:div class="row">
            <label for="productIndex"><alepo-core:message key="PRODUCT_TYPE"  dependson="productName"/></label>
        </alepo-core:div>
        <alepo-core:div class="row">
            <alepo-core:select id="productName"  name="productName" class="" >
                <option value="">--select plan--</option> 
            </alepo-core:select>
            <br/>
            <font color="red"><alepo-core:span id="msg_product"></alepo-core:span></font>
        </alepo-core:div>
        <alepo-core:div class="row">
            <label><alepo-core:message key="DESCRIPTION" /></label>
        </alepo-core:div>
        <alepo-core:div class="row">
            <textarea name="textarea"  class="productDescription" readonly></textarea> 
        </alepo-core:div>
    </alepo-core:div>
    <alepo-core:div class="col-md-6 pb-2">
        <alepo-core:div class="row">
              <label><alepo-core:message key="SUBSCRIPTION_TYPE"/></label>
           </alepo-core:div>
           <alepo-core:div class="row">
                <select class="form-control" name="subscriptionTypeSelect" id="subscriptionTypeSelect" placeholder="Select Tag"
                    multiple>
                    <%
                        List<String> tokenList = new ArrayList<String>();
                        String sqlRoleQuery = SqlQueriesUtil.getInstance().getQuery("PLANS.SERVICETOKENS");
                        tokenList = (List) CustomQueryLocalServiceUtil.queryResultSet(sqlRoleQuery, null, null, null);
                        for(String token:tokenList){%>
                            <option value="<%=token%>"><%=token%></option>
                    <%  }
                    %>
                </select>
          </alepo-core:div>
        </alepo-core:div>
        <alepo-core:div class="col-md-6 pb-2">
          <alepo-core:div class="row">
                <label><liferay-ui:message key="CONTRACT"/></label>
          </alepo-core:div>
          <alepo-core:div class="row">
                    <select class="form-control" name="contractIndex" id="contractIndex">
                        <option value="">None</option>
            </select>
          </alepo-core:div>
    </alepo-core:div>
</div>
	<br/>
	<div>
		<div style="text-align:right">
			<div class="status statusvalue">
				<div class="toggle-btn">
				  <input type="checkbox" class="cb-value" />
				  <span class="toggle-text"></span>
				  <span class="round-btn"></span>
				</div>
			</div>
		</div>
		<div id="ServiceViewer"></div>
	</div>	 

<div id="loadingdivcontent" style="display:none;">
	<div class="loadingdiv" style="text-align:center">
		<img src="<%=ctxPath%>/images/loading.gif" />
	</div>
</div>
<script type="text/javascript">

 $(document).ready(function()
 {
	    var msisdnAsCustomerId = "<%=msisdnAsCustomerId.toString()%>";
		var MSISDN = undefined;
		
		$('.buttonNext').click(function (){
			if(msisdnAsCustomerId.toLowerCase() == "true"){
				
				var MSISDN = $('input').filter(function() {
					return $(this).attr('name').toLowerCase().indexOf('msisdn') > -1;
				}).val();

				if(MSISDN){
					//populate customerId as MSISDN
					$('#subscriberId').val(MSISDN);
					
					//Restrict customerId as read-only
					$('#subscriberId').attr('readonly',true);
					
					//Disable auto-generate customerId flag
					$("input[name='userGenerateModeAdmin']").prop("disabled", true);
				}
			}
		});
		
		$('#productName').change(function (){
		    $('.productDescription').html('');
            callServiceList();
			if(msisdnAsCustomerId.toLowerCase() == "true"){	
				MSISDN = undefined;
				$('#subscriberId').val("");
				$('#subscriberId').attr('readonly',false);
				$("input[name='userGenerateModeAdmin']").attr("disabled", false);
			}
		});
		
     });
</script>
<script type="text/javascript">
var planMap = {};
function callServiceList() {
	var productName = $("#productName").val();
	$('.response').remove();
	
	if (productName != "" && productName != undefined) {
		$('.productDescription').html(planMap[productName]);
			$.blockUI({
				message : "<h2><img src='/wintersky-theme/images/ajax/loader-small.gif' /> Loading data, Please wait...</h2>"
			});
		$("#avptreepane").html($("#loadingdivcontent").html());
		var renderServiceURL=$('#renderServices').val();
		var renderURL=renderServiceURL+'&product='+ encodeURIComponent(productName);
		$.ajax({
		   url: renderURL,
		   success: function(data){
			   $("#ServiceViewer").html(data);
				$.unblockUI();
		   },
		   error: function(data){
			   $("#ServiceViewer").html('');
			   console.log('Something went wrong');
			   $(".crudform").before('<span class="response portlet-msg-error"> Something went wrong please contact Administrator ! </span>'); 
				$.unblockUI();
		   },
		   timeout: 3000
		});
		
	} else {
		$("#ServiceViewer").html("");
	}
}
</script>