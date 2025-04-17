

<%@ include file="../init.jsp"%>
<%
	long subscriberIndex=(Long)request.getAttribute("subscriberIndex");
	PortletURL renderServices = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderServices.setParameter("CMD","serviceoptionslist");
	renderServices.setParameter("mvcPath", "/addcustomerwizard/serviceoptionslist.jsp");
	renderServices.setWindowState(LiferayWindowState.EXCLUSIVE);
	renderServices.setParameter("subscriberIndex",""+subscriberIndex);
	
    Log logger = LogFactoryUtil.getLog("Product_details.jsp");
	String segmentedOfferChanges = ConfUtil.get("Segmented.Offer");
    logger.debug("segemtned.offer value read from portal-ext.properties=" + segmentedOfferChanges);
	Map<String, String> purchaseOptions = ConfUtil.getInstance().getKeyValues("[PurchaseOption]", "Message.properties");
	String purchaseOptionsKeys  =  purchaseOptions.keySet().toString().replaceAll("\\[|\\]","");
%>
<input id="purchaseOptionsKeys" type="hidden" value="<%=purchaseOptionsKeys%>"/>
<input id="renderServices" type="hidden" value="<%=renderServices%>"/>
<div class="taglib-search-iterator row px-4">
  <alepo-core:div style="display:none" class="col-md-6 pb-2">
    <alepo-core:div class="row">
      <label><alepo-core:message key="PRODUCT_LOCATION"/></label>
    </alepo-core:div>
    <alepo-core:div class="row">
      <alepo-core:select id="location"  name="location" onchange="loadProducts();">
        <% Map<String ,String> allowedLocations =ConfUtil.getInstance().getKeyValues("allowedplanlocations",""); 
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
  <alepo-core:div class="col-md-6 my-4 pl-0">
    <alepo-core:div class="row">
      <alepo-core:div class="col-3">
        <label for="productIndex"><alepo-core:message key="PRODUCT_TYPE"  dependson="productName"/></label>
      </alepo-core:div>
      <alepo-core:div class="col-9">
        <input type="hidden" id="productName"  name="productName" value="<%=request.getAttribute("productName") %>"/>
      <%=request.getAttribute("productName") %>
      </alepo-core:div>
    </alepo-core:div>
  </alepo-core:div>
  <alepo-core:div class="col-md-6 pb-2">
    <alepo-core:div class="row">
      <label><alepo-core:message key="DESCRIPTION" /></label>
    </alepo-core:div>
    <alepo-core:div class="row">
      <textarea class="productDescription" readonly><%=request.getAttribute("productDescription") %></textarea> 
    </alepo-core:div>
  </alepo-core:div>
  <alepo-core:div class="col-md-6 pb-2">
    <alepo-core:div class="row">
      <label><alepo-core:message key="SUBSCRIPTION_TYPE"/></label>
    </alepo-core:div>
    <alepo-core:div class="row">
      <select class="form-control" name="subscriptionTypeSelect" id="subscriptionTypeSelect" placeholder="Select Tag" multiple>
        <%
          List<String> tokenList = new ArrayList<String>();
          String sqlRoleQuery = SqlQueriesUtil.getInstance().getQuery("PLANS.SERVICETOKENS");
          tokenList = (List) CustomQueryLocalServiceUtil.queryResultSet(sqlRoleQuery, null, null, null);
          for(String token:tokenList){%>
            <option val="<%=token%>"><%=token%></option>
        <%  }
        %>
      </select>
    </alepo-core:div>
  </alepo-core:div>
</div>
	<br/>
	<div>
		<div style="col-12">
			<div class="status statusvalue row d-flex flex-row-reverse pr-7 mb-3">
               <label class="switch">
                    <input type="checkbox" class="cb-value" >
                    <div class="slider round"></div>
                </label>
                <label class="pt-2">
                  <liferay-ui:message key="HIDE_OPTIONAL_SERVICES" />
               </label>
            </div>
		</div>
		<div id="ServiceViewer"></div>
	</div>	 

<div id="loadingdivcontent" style="display:none;">
	<div class="loadingdiv" style="text-align:center">
		<img src="${pageContext.request.contextPath}/images/loading.gif" />
	</div>
</div>
<script type="text/javascript">
	$(document).ready(function()
	{
		getPlanContractList($("#productName").val());
		callServiceList();
	});
</script>