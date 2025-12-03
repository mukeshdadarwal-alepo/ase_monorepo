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
                  <label><alepo-core:message key="SUBSCRIPTION_TYPE"/></label>
               </alepo-core:div>
               <alepo-core:div class="row pb-2">
                    <select class="form-control simple-tags" name="subscriptionTypeSelect" id="subscriptionTypeSelect" placeholder="Select Tag"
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
              <alepo-core:div class="row pb-2">
                        <select class="form-control" name="contractIndex" id="contractIndex">
                            <option value="">None</option>
                </select>
              </alepo-core:div>
        </alepo-core:div>
     <alepo-core:div class="col-md-6 pb-2">
        <alepo-core:div class="row">
            <label><alepo-core:message key="PRODUCT_LOCATION"/></label>
          </alepo-core:div>
          <alepo-core:div class="row pb-2">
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
           <label for="productIndex"><alepo-core:message key="PRODUCT_TYPE"  dependson="productName"/></label>
       </alepo-core:div>
       <alepo-core:div class="row pb-2">
        <alepo-core:select id="productName"  name="productName" class="" >
            <option value="">--select plan--</option>
        </alepo-core:select>
           <br/>
           <font color="red"><alepo-core:span id="msg_product"></alepo-core:span></font>
       </alepo-core:div>
     </alepo-core:div>
     <alepo-core:div class="col-md-6 pb-2">
        <alepo-core:div class="row">
             <label><alepo-core:message key="PLAN_TYPE"/></label>
           </alepo-core:div>
           <alepo-core:div class="row pb-2">
               <alepo-core:select id="contractType"  name="contractType" onchange="loadProducts();">
                  <option value="">Both</option>
                  <option value="1"><alepo-core:message key="PREPAID"/></option>
                   <option value="0"><alepo-core:message key="POSTPAID"/></option>
               </alepo-core:select>
           </alepo-core:div>
        <alepo-core:div class="row description-div d-none pb-2 ">
            <label><alepo-core:message key="DESCRIPTION" /></label>
        </alepo-core:div>
        <alepo-core:div class="row pb-2 px-1">
            <div class="description-container">
                <p name="textarea" class="productDescription gray-text" readonly></p>
                <div class="description-popover"></div>
            </div>
        </alepo-core:div>
    </alepo-core:div>
</div>
	<br/>
	<div>
		<div class="row d-flex flex-row-reverse pr-7 mb-3">
			<div class="pt-1">
	           <label class="switch">
	                <input type="checkbox" class="cb-value" >
	                <div class="slider round"></div>
	            </label>
	         </div>   
            <label>
              <liferay-ui:message key="HIDE_OPTIONAL_SERVICES" />
           </label>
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
					$('#subscriberId').prop('readonly',true);
					
					//Disable auto-generate customerId flag
					$("input[name='userGenerateModeAdmin']").prop("disabled", true);
				}
			}
		});
		
		$('#productName').change(function (){
			if(msisdnAsCustomerId.toLowerCase() == "true"){
				MSISDN = undefined;
				$('#subscriberId').val("");
				$('#subscriberId').attr('readonly',false);
				$("input[name='userGenerateModeAdmin']").attr("disabled", false);
			}
		});
		
     });
</script>
<style>
.moon .alert-info, .portlet-msg-help, .portlet-msg-info, .portlet-msg-progress {
    background-color: var(--alepo-dark950) !important;
    border-color: var(--alepo-color1000) !important;
    color: var(--alepo-color1000) !important;
}
.chosen-container-multi .chosen-choices li.search-choice{
	margin: .3em .3em .3em .3em !important;
    padding: 4px 18px 4px 10px !important;
    color: var(--alepo-dark100) !important;
    border: 0.2px solid var(--alepo-gray-dark-text) !important;
    background-color: var(--alepo-nav200) !important;
    border-radius: 5px !important;
}  
.chosen-container-multi .chosen-choices li.search-choice .search-choice-close{
	top: 5px !important;
}

.moon .chosen-container-multi .chosen-choices li.search-choice {
    color: var(--alepo-color1000) !important;
    background-color: var(--alepo-dark800) !important;
    border: 0.2px solid var(--alepo-dark400) !important;
    background-image: var(--alepo-dark800) !important;
}
.moon .chosen-container-active .chosen-choices li.search-field input[type="text"] {
   color: var(--alepo-color1000) !important;
}
.moon .chosen-container .chosen-results {
   color: var(--alepo-color950) !important;
}
</style>