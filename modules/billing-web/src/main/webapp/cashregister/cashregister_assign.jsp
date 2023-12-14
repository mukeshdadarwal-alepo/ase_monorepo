<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="com.alepo.utils.SqlQueriesUtil"%>
<%@page import="com.alepo.product.ase.service.persistence.SqlQueryUtil"%>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "com.liferay.portal.kernel.util.GetterUtil"/>
<%
	final Log logger = LogFactoryUtil.getLog("AssignCashRegister.jsp");
	String strutsActionPath = "/ase/cashregister_view";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", CashRegister.class.getName());	
	long cashRegisterIndex = ParamUtil.getLong(request, "cashRegisterIndex", 0);
    actionURL.setParameter("CMD", "updateCashRegister");
    CashRegister cashRegister = CashRegisterLocalServiceUtil.getCashRegister(cashRegisterIndex);
    request.setAttribute("actionURL", actionURL);
    request.setAttribute("cashRegister", cashRegister);
    String loggedUser = (String) session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER);
    RoleBasedAccessUtility rbaUtility=RoleBasedAccessUtility.getInstance();
    String affiliateIndex=String.valueOf(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
    String queryString = "";
    if(affiliateIndex!=null){
	  	queryString = SqlQueriesUtil.getInstance().getQuery("LIFERAYEXTENSION.SYSTEMAFFILIATEUSERS");
	  	queryString=queryString.replace("SELECT_CLAUSE", "USER_.SCREENNAME,USER_.USERID");
	  	queryString=queryString.replace("WHERE_CLAUSE", "SYSTEMUSEREXTENDED.AFFILIATEINDEX="+affiliateIndex);
    }  	
    List<Object> list = CustomQueryLocalServiceUtil.queryResultSet(queryString, 100);
    Map<String,String> affilaiteUserMap=new TreeMap<String,String>();
    
    List<Object> assigedToList = CustomQueryLocalServiceUtil.queryResultSet("select ASSIGNEDTO from cashregister where ASSIGNEDTO!='0'", 100);
    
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
		oTableCashRegister.fnDraw(true);
	}
</script>
<form id="cashRegister-asignee-fm" name="cashRegister-asignee-fm" action="${actionURL}" method="POST">
	<fieldset>
		<legend></legend>
			<div class="taglib-search-iterator row px-4">	
				<alepo-core:div dependson="cashRegisterId" class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<alepo-core:span class="cashRegisterId">
							<label><alepo-core:message key="CD_cashRegisterId" dependson="cashRegisterId"/></label>
						</alepo-core:span>
					</alepo-core:div>
					<alepo-core:div class="row">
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
						<alepo-core:select style="width: 150px;" name="assignedTo" id="assignedTo" class="required">
							<option value="0">None</option>
							<c:forEach items="${affilaiteUserMap}" var="affilaiteUserEntry">
								<option value="${affilaiteUserEntry.key}" <c:out value="${cashRegister.assignedTo == affilaiteUserEntry.key?'selected':''}"   />>${affilaiteUserEntry.value}</option>
							</c:forEach>
						</alepo-core:select>	
						<input type="hidden" name="updatedBy"  value="${cashRegister.updatedBy}"/>
						<input type="hidden" name="updatedDate"  value="<%=AjaxHelper.formatDate(new Date())%>"/>			
					</alepo-core:div>
				</alepo-core:div>
			</div>
			<br/>
			<hr/>
			<br/>
			<div class="actions">
				<alepo-core:submit id="update-button" class="submitbutton" languageKey='UPDATE' dependson="update"/>
				<alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/>
			</div>
	</fieldset>	
</form>
