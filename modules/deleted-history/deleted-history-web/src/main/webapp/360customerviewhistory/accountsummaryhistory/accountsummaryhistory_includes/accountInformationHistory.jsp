<%@page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"%>
<%@page import="java.util.Date"%>
<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"%>
<%@page import="com.alepo.ase.util.DynamicQueryHelper"%>
<%@page import="com.alepo.product.ase.model.SubscriberHistory"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="java.util.Map"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="javax.portlet.WindowState"%>
<%@page import="javax.portlet.PortletRequest"%>

<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page import="java.util.Iterator"%>
<%!

 public String getCommaSeperatedValues(String[] strings){
    try{
        if(strings==null){
            return "";
        }
        String returnString ="";
        boolean isFirst = true;
        for(String str: strings){
            SubscriberHistory user = (SubscriberHistory)DynamicQueryHelper.getObjectByColumnFilter("userId",str,SubscriberHistory.class);
            str = "<a href='#' onclick=getURL('"+str+"','"+user.getUserIndex()+"')>"+str+"</a>"; 
            if(isFirst){
                
                returnString = returnString+str;
                isFirst =false ;
            }else{
                returnString = returnString+", "+str;
            }
        }
        return returnString;
    }catch(Throwable th){
        th.printStackTrace();
    }
        return "";
    }
 %>


<script type="text/javascript">
	function getURL(userId, userIndex){
		<%
			String pName = "customerview_WAR_ase5231";
			PortletURL pURL = renderResponse.createRenderURL();
			pURL.setWindowState(WindowState.NORMAL);
			pURL.setParameter("struts_action", "/ase/customerview_action");
			pURL.setParameter("CMD", "view");
			%>
			var url = '<%=pURL%>'+ '&userIndex=' +  userIndex + '&_' + '<%=pName%>' + '_recId=' + userIndex + '&userId=' + userId ;
			window.location=url;
	}
</script>	

<%@page import="com.liferay.portal.service.UserLocalServiceUtil"%>
<div class="content-tab">
	<h2><liferay-ui:message key="ACCOUNT_INFORMATION"/></h2>
	<table class="taglib-search-iterator" width="100%">
		<tr>
			<td width="5%"width="40%"><label><liferay-ui:message key="NAME"/></label></td>
			<td > <span class="firstnameofuser"><%=userDetailsHistoryObject.getFirstName() %> </span>  <span class="lastnameofuser"><%= userDetailsHistoryObject.getLastName()%>  </span> </td>
		</tr>
		<tr>
			<td width="40%"><label ><liferay-ui:message key="USER_ID" /> </label></td>
			<td class="<portlet:namespace/>userId"><%=usersHistoryObject.getUserId()%></td>
		</tr>
		<tr>
			<td width="40%"><label><liferay-ui:message key="PASSWORD"/></label>	</td>
			<td > <input type="password" readonly="readonly" value=<%=usersHistoryObject.getPassword()%>>
			</td>
		</tr>
		<tr>
			<td><label><liferay-ui:message key="CUSTOMER_TYPE" /></label></td>
			<td><%String optionIdpi12= userDetailsHistoryObject.getUserCategory(); %> 
				<%
					String category = "";
				    Map<String, String> paramOption1 = ConfUtil.getConfiguration("admin","", "UserCategory");
					Iterator<Map.Entry<String, String>> itr = paramOption1.entrySet().iterator();
				        while (itr.hasNext())
				        {
				            Map.Entry<String, String> e = itr.next();
				            if(optionIdpi12.equals(e.getKey())){
				            	category = e.getValue();
				            }
				        }
				%>
				<%=category%>
				
			</td>
		</tr>
		<tr>
			<td><label><liferay-ui:message key="SUB_TYPE" /></label></td>
			<td><%= userDetailsHistoryObject.getUserSubCategory()%> 	
			</td>
		</tr>
		<tr>
			<td width="40%"><label><liferay-ui:message key="ENABLE_SELF_CARE_ACCESS"/></label></td>
			<td class="<portlet:namespace/>enableSelfCare"><%=(usersHistoryObject.isEnableSelfCare()) ? "Enable" : "Disable" %></td>
		</tr>
		<tr>
			<td width="40%"><label><liferay-ui:message key="LOCKOUT"/></label></td>
			<td ><%=usersHistoryObject.isLockout() %></td>
		</tr>
		<tr>
			<td width="40%"><label><liferay-ui:message key="LOCKOUT_TIME"/></label></td>
			<td ><%=AjaxHelper.formatDate(usersHistoryObject.getLockoutTime()) %></td>
		</tr>
		<tr><td colspan="2"><hr/></td></tr>
		<tr>
			<td width="40%"><label><liferay-ui:message key="EXPIRY_DATE" /></label> </td>
			<td> <span class="manualExpirationDateSP"> 
		 	</td>
		</tr>
		<tr>
			<td width="40%"><label><liferay-ui:message key="SUSPEND_DATE"/></label>	</td>
			<td > <%=AjaxHelper.formatDate(usersHistoryObject.getSuspendDate())%> </td>
		</tr>
		<tr>
			<td width="40%"><label><liferay-ui:message key="ACTIVATION_DATE"/></label>	</td>
			<td > <%=AjaxHelper.formatDate(userDetailsHistoryObject.getCreateDate())%> </td>
		</tr>
		<tr>
			<td width="40%"><label><liferay-ui:message key="FIRST_LOGON"/></label></td>
			<td > <%=AjaxHelper.formatDate(usersHistoryObject.getStartDate())%></td>
		</tr>	
		<tr>
			<td width="40%"><label><liferay-ui:message key="LAST_MODIFIED" /></label></td>
			<td ><%=AjaxHelper.formatDate(userDetailsHistoryObject.getLastModify())%></td>
		</tr>
		<tr><td colspan="2"><hr/></td></tr>
		<tr>
			<%	Date suspendDate=null; int days=0;
				suspendDate = usersHistoryObject.getSuspendDate();
			 %>
			<td width="40%"><label><liferay-ui:message key="DSL_STATE_ARCHIVED"/></label></td>
			<td class="<portlet:namespace/>userActive"><%=(usersHistoryObject.isUserActive()) ? "Active" : "Inactive" %>
				<%if(usersHistoryObject.isUserActive()){%>
				<%if(null != suspendDate){%>
				: On Freeze till <%=AjaxHelper.formatDate(usersHistoryObject.getSuspensionEndDate())%>
				<%} }%>							
			</td>
		</tr>
		<tr>
			<td>
				<label>
					<liferay-ui:message key="DISCOUNT_POLICY_INDEX" />
				</label>
			</td>
			<td>
				<% if(usersHistoryObject.getDiscountPolicyIndex()!=null && !(""+usersHistoryObject.getDiscountPolicyIndex()).isEmpty()){%>
				<%= DiscountPoliciesLocalServiceUtil.getDiscountPolicies(Long.parseLong(usersHistoryObject.getDiscountPolicyIndex())).getDiscountPolicyName() %>
				<%}else{%>None<%}%>
			</td>
		</tr>
		<tr>
			<td width="40%"><label><liferay-ui:message key="GRACE_PERIOD_EXPIRATION"/></label></td>
			<td ><%=AjaxHelper.formatDate(usersHistoryObject.getGracePeriodExpiration())%> </td>
		</tr>
		<tr>
			<td width="40%"><label><liferay-ui:message key="GRACE_PERIOD_DAYS" /></label></td>
			<td ><%=usersHistoryObject.getGracePeriodDays()%></td>
		</tr>
		<tr>
			<td ><label><liferay-ui:message key="USER_ACCOUNT_TYPE"/></label></td>
			<td >
				 
				<%if(userDetailsHistoryObject.isIsMbr()){%>
				    <liferay-ui:message key="PARENT_ACCOUNT" />
				<%}else{
				    if(userDetailsHistoryObject.getMbrUserIndex()==0){%>
				    	<liferay-ui:message key="INDIVIDUAL_ACCOUNT" />    
				    <%}else{%>
				        <liferay-ui:message key="CHILD_ACCOUNT" />
				    <%}
				}%>&nbsp;&nbsp;
				 <br>
			</td>
		</tr>
	</table> 
	<br/>
</div>