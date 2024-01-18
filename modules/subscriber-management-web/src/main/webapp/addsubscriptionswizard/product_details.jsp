

































<%@ include file="../init.jsp"%>
<%
	long subscriberIndex=(Long)request.getAttribute("subscriberIndex");
	PortletURL renderServices = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderServices.setParameter("CMD","serviceoptionslist");
	renderServices.setParameter("mvcPath", "/addcustomerwizard/addcustomerwizard_list.jsp");
	renderServices.setWindowState(LiferayWindowState.POP_UP);
	//Added on 23 july 2018
	renderServices.setParameter("subscriberIndex",""+subscriberIndex);
	
    Log logger = LogFactoryUtil.getLog("Product_details.jsp");
	String segmentedOfferChanges = ConfUtil.get("Segmented.Offer");
    logger.debug("segemtned.offer value read from portal-ext.properties=" + segmentedOfferChanges);
	Map<String, String> purchaseOptions = ConfUtil.getInstance().getKeyValues("[PurchaseOption]", "Message.properties");
	String purchaseOptionsKeys  =  purchaseOptions.keySet().toString().replaceAll("\\[|\\]","");
%>
<input id="purchaseOptionsKeys" type="hidden" value="<%=purchaseOptionsKeys%>"/>
<input id="renderServices" type="hidden" value="<%=renderServices%>"/>
<table class="taglib-search-iterator" style="width:95%">
	     <alepo-core:tr style="display:none">
	       <alepo-core:td>
	         <label><alepo-core:message key="PRODUCT_LOCATION"/></label>
	       </alepo-core:td>
	       <alepo-core:td>
	           <alepo-core:select id="location"  name="location" onchange="loadProducts();">
	              <% Map<String ,String> allowedLocations =ConfUtil.getInstance().getKeyValues("allowedplanlocations",""); 
				  for(Map.Entry<String,String> entry : allowedLocations.entrySet()){
				 %>
				  <option value="<%=entry.getValue()%>"> <%=entry.getKey() %> </option>
			<% } %>
	           </alepo-core:select>
	       </alepo-core:td>
	       <alepo-core:td>
	         <label><alepo-core:message key="PLAN_TYPE"/></label>
	       </alepo-core:td>
	       <alepo-core:td>
	           <alepo-core:select id="contractType"  name="contractType" onchange="loadProducts();">
	              <option value="">Both</option>
	              <option value="1"><alepo-core:message key="PREPAID"/></option>
	               <option value="0"><alepo-core:message key="POSTPAID"/></option>
	           </alepo-core:select>
	       </alepo-core:td>
	     </alepo-core:tr>
	    <alepo-core:tr>
			<alepo-core:td width="18%">
				<label for="productIndex"><alepo-core:message key="PRODUCT_TYPE"  dependson="productName"/></label>
			</alepo-core:td>
			<alepo-core:td>
				<input type="hidden" id="productName"  name="productName" value="<%=request.getAttribute("productName") %>"/>
				<%=request.getAttribute("productName") %>
			</alepo-core:td>
			<alepo-core:td style="padding-left:110px;">
				<label><alepo-core:message key="DESCRIPTION" /></label>
			</alepo-core:td>
			<alepo-core:td>
				<textarea class="productDescription" readonly><%=request.getAttribute("productDescription") %></textarea> 
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td colspan="4">
			<hr>
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td>
	         	<label><alepo-core:message key="SUBSCRIPTION_TYPE"/></label>
	       	</alepo-core:td>
	       	<alepo-core:td>
					<select class="form-control" name="subscriptionTypeSelect" id="subscriptionTypeSelect" placeholder="Select Tag"
						multiple>
						<%
							List<String> tokenList = new ArrayList<String>();
							String sqlRoleQuery = SqlQueriesUtil.getInstance().getQuery("PLANS.SERVICETOKENS");
							tokenList = (List) CustomQueryLocalServiceUtil.queryResultSet(sqlRoleQuery, null, null, null);
							for(String token:tokenList){%>
								<option val="<%=token%>"><%=token%></option>
						<%	}
						%>
					</select>
			  </alepo-core:td>
			 <!--  SER-3630:Contract option must be only displayed during registration of subscriber and not while purchasing an subscription.-->
		     <%--  <alepo-core:td>
		       		<label><liferay-ui:message key="CONTRACT"/></label>
		      </alepo-core:td>
		      <alepo-core:td>
		       			<select class="form-control" name="contractIndex" id="contractIndex">
								<option value="">None</option>
					</select>
		      </alepo-core:td> --%>
		</alepo-core:tr>
	</table>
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