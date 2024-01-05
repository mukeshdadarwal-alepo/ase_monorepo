<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>
<jsp:directive.page import="org.apache.commons.lang.StringEscapeUtils"/>
<jsp:directive.page import="com.liferay.portal.model.Role"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.Plan"/>
<jsp:directive.page import="com.alepo.product.ase.service.PlanLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.liferay.portal.service.LayoutLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"/>
<jsp:directive.page import="com.liferay.portlet.PortletURLImpl"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="java.text.DateFormatSymbols"/>
<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page import="java.text.Format"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.AffiliatesLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.ase.utils.CommonUtils"/>
<jsp:directive.page import="com.alepo.product.ase.model.Plan"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.SubscriberDetail"/>
<jsp:directive.page import="com.alepo.product.ase.model.Affiliates"/>
<jsp:directive.page import="com.alepo.product.ase.model.Subscriber"/>
<jsp:directive.page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"/>
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page import="java.util.ArrayList"/>
<jsp:directive.page import="com.alepo.utils.SqlQueriesUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.CustomQueryLocalServiceUtil"/>
<jsp:directive.include file="../init.jsp" />
<%
    PortletURL renderServices = renderResponse.createRenderURL();
	renderServices.setParameter("CMD","serviceoptionslist");
	renderServices.setParameter("struts_action","/ase/addcustomerwizard_action");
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
<table class="taglib-search-iterator" style="width:95%">
	     <alepo-core:tr>
	       <alepo-core:td>
	         <label><alepo-core:message key="PRODUCT_LOCATION"/></label>
	       </alepo-core:td>
	       <alepo-core:td>
	           <alepo-core:select id="location"  name="location" onchange="loadProducts();">
					 <option selected value="All"> All</option>
	              <% Map<String ,String> allowedLocations =ConfUtil.getInstance().getKeyValues("allowedplanlocations",""); 
						allowedLocations.remove("All", "All");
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
				<alepo-core:select id="productName"  name="productName" class="" >
					<option value="">--select plan--</option> 
				</alepo-core:select>
				<br/>
				<font color="red"><alepo-core:span id="msg_product"></alepo-core:span></font>
			</alepo-core:td>
			<alepo-core:td style="padding-left:110px;">
				<label><alepo-core:message key="DESCRIPTION" /></label>
			</alepo-core:td>
			<alepo-core:td>
				<textarea name="textarea"  class="productDescription" readonly></textarea> 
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
								<option value="<%=token%>"><%=token%></option>
						<%	}
						%>
					</select>
			  </alepo-core:td>
		      <alepo-core:td>
		       		<label><liferay-ui:message key="CONTRACT"/></label>
		      </alepo-core:td>
		      <alepo-core:td>
		       			<select class="form-control" name="contractIndex" id="contractIndex">
								<option value="">None</option>
					</select>
		      </alepo-core:td>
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
		<img src="${pageContext.request.contextPath}/html/images/loading.gif" />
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
					$("input[name='userGenerateModeAdmin']").attr("disabled", true);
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
