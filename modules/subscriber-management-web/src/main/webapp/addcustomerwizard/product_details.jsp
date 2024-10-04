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
              <alepo-core:div class="row pb-2">
                        <select class="form-control" name="contractIndex" id="contractIndex">
                            <option value="">None</option>
                </select>
              </alepo-core:div>
        </alepo-core:div>
     <alepo-core:div class="col-md-6 pb-2">
       <alepo-core:div class="row">
           <label for="productIndex"><alepo-core:message key="PRODUCT_TYPE"  dependson="productName"/></label>
       </alepo-core:div>
       <alepo-core:div class="row pb-2">
           <alepo-core:input type="hidden" readonly="readonly" id="productName" name="productName" value="" class=""/> 
           <portlet:renderURL var="productByUrl" windowState="pop_up">
                <portlet:param name="mvcPath" value="/addcustomerwizard/product_popup.jsp" />
                <portlet:param name="CMD" value="product_popup" />
            </portlet:renderURL>
           <alepo-core:buttonsearch id="productsName" class="required" inputValue="" readOnly="readonly" buttonName="searchPlans" buttonClass="" iconClass="" name="productSearch" popuptitle="Select Plan" modalurl='${productByUrl}' popupwidth="850" popupheight="800" popupId="product_Popup" />
           <br/>
           <font color="red"><alepo-core:span id="msg_product"></alepo-core:span></font>
       </alepo-core:div>
     </alepo-core:div>
</div>
	<br/>
	<div>
		<div class="row d-flex flex-row-reverse pr-7 mb-3">
           <label class="switch">
                <input type="checkbox" class="cb-value" >
                <div class="slider round"></div>
            </label>
            <label class="pt-2">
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