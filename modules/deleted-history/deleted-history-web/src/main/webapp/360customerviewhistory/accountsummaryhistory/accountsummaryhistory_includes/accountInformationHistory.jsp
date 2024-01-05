

















<%@page import="com.alepo.se.crm.archive.service.SubscriberDetailHistoryLocalServiceUtil"%>
<%@page import="java.util.List"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page import="com.alepo.se.crm.archive.service.SubscriberHistoryLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page import="com.alepo.se.crm.archive.model.SubscriberDetailHistory"%>
<%@page import="javax.portlet.WindowState"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.alepo.se.crm.archive.model.SubscriberHistory"%>
<%@page import="com.alepo.se.workflow.helper.DynamicQueryHelper"%>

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
			pURL.setParameter("mvcpath", "/ase/customerview_action");
			pURL.setParameter("CMD", "view");
			%>
			var url = '<%=pURL%>'+ '&userIndex=' +  userIndex + '&_' + '<%=pName%>' + '_recId=' + userIndex + '&userId=' + userId ;
			window.location=url;
	}
</script>	


<alepo-core:div  id="block1" class="card customer360card content-tab">
	<alepo-core:div class="alepo-card-header generic-text-color">
			<h4><liferay-ui:message key="ACCOUNT_INFORMATION"/></h4>
	</alepo-core:div>
	<alepo-core:div class="alepo-card-body">
		<alepo-core:div>
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6"><label class="pull-text-right"><liferay-ui:message key="NAME"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6 ">  
                            <span class="firstnameofuser"><%=userDetailsHistoryObject.getEncryptedFirstName() %> </span>  <span class="lastnameofuser"><%= userDetailsHistoryObject.getEncryptedLastName()%>  </span>
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6"><label class="pull-text-right"><liferay-ui:message key="ADVANCESEARCH_CUSTOM_INFO1"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
							<span class="firstnameofuser"><%=userDetailsHistoryObject.getEncryptedCustomInfo1() %> </span>
					</div>			
				</alepo-core:div>	

				<alepo-core:div class="row nowrap" >
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="CUSTOMER_TYPE" /></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6 ">  
						<%String optionIdpi12= userDetailsHistoryObject.getEncryptedUserCategory(); %> 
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
					</div>
				</alepo-core:div>
				
				<alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6"> <label ><liferay-ui:message key="USER_ID" /> </label></div>
					<div class="col-lg-6 col-md-6 col-xs-6 <portlet:namespace/>userId">  
						<%=usersHistoryObject.getUserId()%>
					</div>
				</alepo-core:div>

                <alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="PASSWORD"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<input type="password" readonly="readonly" value=<%=usersHistoryObject.getPassword()%>>
					</div>
				</alepo-core:div>
                
                <alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="ENABLE_SELF_CARE_ACCESS"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6 <portlet:namespace/>enableSelfCare">  
						<%=(usersHistoryObject.isEnableSelfCare()) ? "Enable" : "Disable" %>
					</div>
				</alepo-core:div>
                
                <alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="LOCKOUT"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%=usersHistoryObject.isLockout() %>
					</div>
				</alepo-core:div>

                <alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="LOCKOUT_TIME"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%=AjaxHelper.formatDate(usersHistoryObject.getLockoutTime()) %>
					</div>
				</alepo-core:div>
				<hr size="2" style="color:black; border-style:solid; border-color:black; border-style:solid;">
                <alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="EXPIRY_DATE" /></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<span class="manualExpirationDateSP"> 
					</div>
				</alepo-core:div>

                <alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="CUSTOMER_DETAILS_CALLERID"/></label><label class="pull-text-right"><liferay-ui:message key="ACTIVATION_DATE"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%=AjaxHelper.formatDate(userDetailsHistoryObject.getCreateDate())%> 
					</div>
				</alepo-core:div>

                <alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="START_DATE"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%=AjaxHelper.formatDate(usersHistoryObject.getStartDate())%>
					</div>
				</alepo-core:div>

                <alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="SUSPEND_DATE"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%=AjaxHelper.formatDate(usersHistoryObject.getSuspendDate())%>
					</div>
				</alepo-core:div>

                <alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="LAST_MODIFIED" /></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%=AjaxHelper.formatDate(userDetailsHistoryObject.getLastModify())%>
					</div>
				</alepo-core:div>
                <hr size="2" style="color:black; border-style:solid; border-color:black; border-style:solid;">
                <alepo-core:div class="row nowrap">
                    <%	Date suspendDate=null; int days=0;
                        suspendDate = usersHistoryObject.getSuspendDate();
                    %>     
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="DSL_STATE"/></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6 <portlet:namespace/>userActive">  
                    <%if(usersHistoryObject.isUserActive()){%>
                    <%if(null != suspendDate){%>
                    : On Freeze till <%=AjaxHelper.formatDate(usersHistoryObject.getSuspensionEndDate())%>
                    <%} }%>	
					</div>
				</alepo-core:div>

                <alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="ONLINE_STATUS" /></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						Offline
					</div>
				</alepo-core:div>

                <alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="DUNNING_STATUS_LABEL" /></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%=usersHistoryObject.getHotLineStatus()%>
					</div>
				</alepo-core:div>

                <alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="BARRING_STATUS_BY_AAA" /></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%if(usersHistoryObject.getBarringStatus() == 0){ %>
                            <liferay-ui:message key="USER_UNBLOCKED" />
                        <%}else{ %>
                            <liferay-ui:message key="BLOCKED" />
                        <%}%>
					</div>
				</alepo-core:div>

                <alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="BARRING_STATUS_BY_ICMS" /></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%if(usersHistoryObject.getCustomNumField3() == 0){ %>
                            <liferay-ui:message key="USER_UNBLOCKED" />
                        <%}else{ %>
                            <liferay-ui:message key="BLOCKED" />
                        <%}%>
					</div>
				</alepo-core:div>

                <alepo-core:div class="row nowrap">
					<div class="col-lg-6 col-md-6 col-xs-6 "><label class="pull-text-right"><liferay-ui:message key="WATCHED_USER_STATUS" /></label></div>
					<div class="col-lg-6 col-md-6 col-xs-6">  
						<%=usersHistoryObject.getCustomField4()%>
					</div>
				</alepo-core:div>
				
		</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>