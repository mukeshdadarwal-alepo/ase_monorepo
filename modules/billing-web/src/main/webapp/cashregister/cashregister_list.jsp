<%@include file="../init.jsp"%>

<%
			PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
			editURL.setParameter("mvcPath", "/cashregister/cashregister_form.jsp");
			editURL.setParameter("CMD", "form");
			editURL.setParameter("Index", "recId_value");

			PortletURL assignURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
			assignURL.setParameter("mvcPath", "/cashregister/cashregister_assign.jsp");
			assignURL.setParameter("CMD", "assign");
			assignURL.setWindowState(LiferayWindowState.POP_UP);
			request.setAttribute("assignURL", assignURL);

			PortletURL withdrawURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
			withdrawURL.setParameter("mvcPath", "/cashregister/cashregister_withdraw.jsp");
			withdrawURL.setParameter("CMD", "withdraw");
			withdrawURL.setWindowState(LiferayWindowState.POP_UP);
			request.setAttribute("withdrawURL", withdrawURL);
			String addVisible="false";
			RoleBasedAccessUtility rbaUtility = RoleBasedAccessUtility.getInstance();
			String affiliateIndex= String.valueOf(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
			if(rbaUtility.hasRole("POS Admin", user.getUserId())){
			    addVisible="true";
			}
%>

<script type="text/javascript">
	
	function assignPopup(index) {
		<%if(rbaUtility.hasRole("POS Admin", user.getUserId())){%>
			modalPopup('<liferay-ui:message key="CD_ASSIGN" />','${assignURL}&cashRegisterIndex=' + index + '',400,300);
		<%}%>
	}
	
	function withDrawMoney(index,balance){
		if(balance<=0){
			return balance;
		}		
		return '<a href="javascript: ;;" onClick="withDrawMoneyPopup('+ index +');">'+balance+'</a>';		
	}
	function withDrawMoneyPopup(index){
		modalPopup('<liferay-ui:message key="CD_ADD_WITHDRAW" />','${withdrawURL}&cashRegisterIndex=' + index + '',400,580);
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
	
	function getAffiliateIndex(formId, data){
		var affiliateIndex=<%=affiliateIndex %>;
		<%if (GetterUtil.getLong(affiliateIndex) > 0) {%>
			data['appFilter']="table.CD.affiliateIndex:" + affiliateIndex;
		<% } %>
		<%if (rbaUtility.hasRole("POS Agent", user.getUserId())) {%>
			data['appFilter']="table.CD.affiliateIndex:" + affiliateIndex + ",table.CD.assignedTo:" + <%=user.getScreenName()%>;

		<% } %>
	}
</script>

<%if(rbaUtility.hasRole("POS Agent", user.getUserId())){%>
  <span id="instructionMessage">Please Click On Current Balance To Withdraw Cash From Cash Till.</span>  
<%}%>

<alepo-datatable:datatable tableIdentifier="oTableCashRegister"
	datatableColumns="
	checkBox,
	table.CD.CASHREGISTERINDEX,
	table.CD.CASHREGISTERID,
	table.CD.CURRENTBALANCE,
	table.CD.ASSIGNEDTO,
	table.CD.UPDATEDBY,
	[d]table.CD.UPDATEDDATE,
	table.CD.STATUS,
	assign"
	queryId="CASHREGISTER.LIST" 
	hidddenColumnsIndex="1" 
	languageKeyPrefix="CASHREGISTER"
	sortedColumnIndex="1"
	aaSorting='[[ 1, "asc" ]]'
	entityClass="<%=CashRegister.class.getName()%>" 
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	addMvcPath="/cashregister/cashregister_form.jsp"
	updateMvcPath="/cashregister/cashregister_form.jsp"
	addVisible="<%=addVisible %>"
	linkColumnIndex="2"
	deleteVisible="true"
	showUpdateLink="true" 
	addUpdateWithPopup="false" deleteCMD="deleteCashRegister"
	deleteKeyColumnIndex="1"
	beforecallbackfunction="getAffiliateIndex">
	<fnrender columnIndex="3"> 
		return withDrawMoney(row['CASHREGISTERINDEX'],row['CURRENTBALANCE']); 
	</fnrender>
	<fnrender columnIndex="7"> 
		if(row['STATUS']==0){
			return 'Closed';
		}else{
			return 'Open'; 
		}
	</fnrender>
	<fnrender columnIndex="4">
		if(row['ASSIGNEDTO']!=0){
			return row['ASSIGNEDTO']; 
		} else{
			return ''; 
		}
	</fnrender>
	<fnrender columnIndex="8"> 
		if(row['STATUS']==1 || row['STATUS']=='Open')
		{
			return '-';	
		}
		return '<a href="javascript: ;;" onClick="assignPopup('+ row['CASHREGISTERINDEX'] +');">Assign To</a>'; 
	</fnrender>
	<fnrender columnIndex="9">
		var disabled=''; 
		if(row['ASSIGNEDTO']!=0 || row['STATUS']==1 || row['STATUS']=='Open'){
			disabled='disabled';
		} 
		return '<input '+disabled+' type="checkbox" onclick="checkAllRev();" value="'+ row['CASHREGISTERINDEX'] +'" name="deleteItem" title="Assigned & Open cash Register cant be deleted">'; 
	</fnrender>
</alepo-datatable:datatable>
