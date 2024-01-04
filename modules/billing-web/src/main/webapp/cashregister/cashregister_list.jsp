

<jsp:directive.include file="../init.jsp" />

<jsp:directive.page
	import="com.liferay.portal.kernel.service.LayoutLocalServiceUtil" />
<jsp:directive.page
	import="com.liferay.portal.kernel.portlet.LiferayWindowState" />





<%
    		String strutsPath = "/ase/cashregister_view";
			PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
			editURL.setParameter("mvcPath", strutsPath);
			editURL.setParameter("CMD", "form");
			editURL.setParameter("Index", "recId_value");

			PortletURL assignURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
			assignURL.setParameter("mvcPath", strutsPath);
			assignURL.setParameter("CMD", "assign");
			assignURL.setWindowState(LiferayWindowState.EXCLUSIVE);
			request.setAttribute("assignURL", assignURL);

			PortletURL withdrawURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
			withdrawURL.setParameter("mvcPath", strutsPath);
			withdrawURL.setParameter("CMD", "withdraw");
			withdrawURL.setWindowState(LiferayWindowState.EXCLUSIVE);
			request.setAttribute("withdrawURL", withdrawURL);
			String addVisible="false";
			RoleBasedAccessUtility rbaUtility = RoleBasedAccessUtility.getInstance();
			String affiliateIndex = String.valueOf(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
			String pushVariables = "";
			if (GetterUtil.getLong(affiliateIndex) > 0) {
				pushVariables += "appFilter=table.CD.affiliateIndex:" + affiliateIndex;
			}
			if(rbaUtility.hasRole("POS Agent", user.getUserId())){
			    pushVariables +=",table.CD.assignedTo:"+user.getScreenName();
			}
			if(rbaUtility.hasRole("POS Admin", user.getUserId())){
			    addVisible="true";
			}
%>

<script type="text/javascript">
	
	function assignPopup(index) {
		<%if(rbaUtility.hasRole("POS Admin", user.getUserId())){%>
			modalPopup('<liferay-ui:message key="CD_ASSIGN" />','${assignURL}&cashRegisterIndex=' + index + '');
		<%}%>
	}
	
	function withDrawMoney(index,balance){
		if(balance<=0){
			return balance;
		}		
		return '<a href="javascript: ;;" onClick="withDrawMoneyPopup('+ index +');">'+balance+'</a>';		
	}
	function withDrawMoneyPopup(index){
		modalPopup('<liferay-ui:message key="CD_ADD_WITHDRAW" />','${withdrawURL}&cashRegisterIndex=' + index + '');
	}
	jQuery(document).ready(function() {
		<%if(rbaUtility.hasRole("POS Agent", user.getUserId())){
			String screenName=user.getScreenName();
			try{
			   CashRegister cashRegister = CashRegisterLocalServiceUtil.getCashRegisterAsignee(screenName);
			%>
			cashregister_WAR_billing5231updateRecord('<%=cashRegister.getCashRegisterIndex()%>');
			<%
			}catch(NoSuchCashRegisterException e){
				    
			}
		}%>		
	});
</script>

<%if(rbaUtility.hasRole("POS Agent", user.getUserId())){%>
  <span id="instructionMessage">Please Click On Current Balance To Withdraw Cash From Cash Till.</span>  
<%}%>

<alepo-datatable:datatable tableIdentifier="oTableCashRegister"
	datatableColumns="table.CD.CASHREGISTERINDEX,
	table.CD.CASHREGISTERID,
	table.CD.CURRENTBALANCE,
	table.CD.ASSIGNEDTO,
	table.CD.UPDATEDBY,
	[d]table.CD.UPDATEDDATE,
	table.CD.STATUS,
	assign,
	checkBox"
	queryId="CASHREGISTER.LIST" 
	pushVariables="<%=pushVariables%>"
	hidddenColumnsIndex="0" 
	languageKeyPrefix="CASHREGISTER"
	sortedColumnIndex="0"
	aaSorting='[[ 0, "asc" ]]'
	entityClass="<%=CashRegister.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath="" 
	addVisible="<%=addVisible %>"
	deleteVisible="true"
	showUpdateLink="true" 
	addUpdateWithPopup="false" deleteCMD="deleteCashRegister">
	<fnrender columnIndex="2"> 
		return withDrawMoney(row[0],row[2]); 
	</fnrender>
	<fnrender columnIndex="6"> 
		if(row[6]==0){
			return 'Closed';
		}else{
			return 'Open'; 
		}
	</fnrender>
	<fnrender columnIndex="3">
		if(row[3]!=0){
			return row[3]; 
		} else{
			return ''; 
		}
	</fnrender>
	<fnrender columnIndex="7"> 
		if(row[6]==1 || row[6]=='Open')
		{
			return '-';	
		}
		return '<a href="javascript: ;;" onClick="assignPopup('+ row[0] +');">Assign To</a>'; 
	</fnrender>
	<fnrender columnIndex="8">
		var disabled=''; 
		if(row[3]!=0 || row[6]==1 || row[6]=='Open'){
			disabled='disabled';
		} 
		return '<input '+disabled+' type="checkbox" onclick="checkAllRev();" value="'+ row[0] +'" name="deleteItem" title="Assigned & Open cash Register cant be deleted">'; 
	</fnrender>
</alepo-datatable:datatable>
