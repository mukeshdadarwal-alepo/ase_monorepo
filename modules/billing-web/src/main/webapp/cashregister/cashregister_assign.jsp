<%@include file="../init.jsp"%>
<%@page import="com.alepo.se.administrator.service.CustomQueryLocalServiceUtil"%>
<%@page import="com.alepo.se.workflow.utils.SqlQueriesUtil"%>
<%
	final Log logger = LogFactoryUtil.getLog("AssignCashRegister.jsp");
	actionURL.setParameter("ENTITY", CashRegister.class.getName());	
	long cashRegisterIndex = ParamUtil.getLong(request, "cashRegisterIndex", 0);
    actionURL.setParameter("CMD", "updateCashRegister");
    CashRegister cashRegister = CashRegisterLocalServiceUtil.getCashRegister(cashRegisterIndex);
    request.setAttribute("actionURL", actionURL);
    request.setAttribute("cashRegister", cashRegister);
    String loggedUser = (String) sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER);
    RoleBasedAccessUtility rbaUtility=RoleBasedAccessUtility.getInstance();
    String affiliateIndex=String.valueOf(LiferayExtensionHelper.getLoggedInAffiliateIndex());
    String queryString = "";
    if(affiliateIndex!=null){
	  	queryString = SqlQueriesUtil.getInstance().getQuery("LIFERAYEXTENSION.SYSTEMAFFILIATEUSERS");
	  	queryString=queryString.replace("SELECT_CLAUSE", "USER_.SCREENNAME,USER_.USERID");
	  	queryString=queryString.replace("WHERE_CLAUSE", "SYSTEMUSEREXTENDED.AFFILIATEINDEX="+affiliateIndex);
    }  	
    List<Object> list = CustomQueryLocalServiceUtil.queryResultSet(queryString, 100);
    Map<String,String> affilaiteUserMap=new TreeMap<String,String>();
    
    String assignedUsersQuery = SqlQueriesUtil.getInstance().getQuery("BILLING.CASHREGISTER.GET_ASSIGNED_USERS");
    List<Object> assigedToList = CustomQueryLocalServiceUtil.queryResultSet(assignedUsersQuery, 100);
    
    for(Object affiliateArray:list){
        Object[] affiliate=(Object[])affiliateArray;
        logger.info("affiliate : "+affiliate[0]);
        String userName=String.valueOf(affiliate[0]);
        if(!assigedToList.contains(userName)){
        	affilaiteUserMap.put(userName, userName);
        }
    }
    request.setAttribute("affilaiteUserMap", affilaiteUserMap);
%>
<script type="text/javascript">	
	jQuery(document).ready(function() {
		makeAjaxSubmit('cashRegister-asignee-fm', false, true);
	});
	function onSuccessExecute(data){
		parent.oTableCashRegister.draw(true);
	}
</script>
<alepo-core:div class="container-fluid">
<form id="cashRegister-asignee-fm" name="cashRegister-asignee-fm" action="${actionURL}" method="POST">
			<alepo-core:div class="taglib-search-iterator row px-4">	
				<alepo-core:div dependson="cashRegisterId" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<label class="mr-3"><alepo-core:message key="CD_cashRegisterId" dependson="cashRegisterId"/></label>
						<alepo-core:span>${cashRegister.cashRegisterId}</alepo-core:span>
						<input type="hidden" name="cashRegisterIndex"  value="${cashRegister.cashRegisterIndex}"/>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div dependson="assignedTo" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<alepo-core:span class="assignedTo">
							<label><alepo-core:message key="Select Agent" dependson="assignedTo"/></label>
						</alepo-core:span>
					</alepo-core:div>
					<alepo-core:div class="row">
						<alepo-core:select name="assignedTo" id="assignedTo" class="required">
							<option value="0">None</option>
							<c:forEach items="${affilaiteUserMap}" var="affilaiteUserEntry">
								<option value="${affilaiteUserEntry.key}" <c:out value="${cashRegister.assignedTo == affilaiteUserEntry.key?'selected':''}"   />>${affilaiteUserEntry.value}</option>
							</c:forEach>
						</alepo-core:select>	
						<input type="hidden" name="updatedBy"  value="${cashRegister.updatedBy}"/>
						<input type="hidden" name="updatedDate"  value="<%=AjaxHelper.formatDate(new Date())%>"/>			
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="actions alepo-card-footer mx-2">
				<alepo-core:submit id="update-button" class="submitbutton" languageKey='UPDATE' iconClass="fa-solid fa-floppy-disk btn-icon" dependson="update"/>
				<alepo-core:button class="cancel-button"  languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onClick="Liferay.Popup.close(this);"/>
			</alepo-core:div>
</form>
</alepo-core:div>
