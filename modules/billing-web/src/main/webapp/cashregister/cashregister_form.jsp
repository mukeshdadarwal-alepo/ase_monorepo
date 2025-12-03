<%@include file="../init.jsp"%>

<%
	final Log logger = LogFactoryUtil.getLog("CashRegister.jsp");
	CashRegister cashRegister=null; 
	actionURL.setParameter("ENTITY", CashRegister.class.getName());	
	long cashRegisterIndex = ParamUtil.getLong(request, "recId", 0);
	logger.info("cashRegisterIndex : "+cashRegisterIndex );
	boolean isInsert = false;
	RoleBasedAccessUtility rbaUtility=RoleBasedAccessUtility.getInstance();
	boolean isVisible=false;
	String affiliateIndex=String.valueOf(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
	String loggedUser = (String) sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER);
	if (cashRegisterIndex == 0L)
	{
	    isInsert = true;
	    actionURL.setParameter("CMD", "addCashRegister");
	    actionURL.setParameter("generatePrimaryKey", "true");
	    cashRegister = CashRegisterLocalServiceUtil.createCashRegister(cashRegisterIndex);
	    cashRegister.setUpdatedBy(loggedUser);
	}
	else
	{
	    actionURL.setParameter("CMD", "updateCashRegister");
	    cashRegister = CashRegisterLocalServiceUtil.getCashRegister(cashRegisterIndex);
	}
	if(cashRegister != null && StringUtils.isNotEmpty(cashRegister.getAssignedTo()) && !cashRegister.getAssignedTo().equals("0") && rbaUtility.hasRole("POS Admin", user.getUserId()))
	{
		isVisible = true;
	}
	cashRegister.setAffiliateIndex(GetterUtil.getLong(affiliateIndex));
	request.setAttribute("actionURL", actionURL);
	request.setAttribute("cashRegister", cashRegister);
	request.setAttribute("loggedUser", loggedUser);
	request.setAttribute("cashRegisterIndex", cashRegisterIndex);
	request.setAttribute("isVisible", isVisible);
	
	long plidValRewardStatement=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"cashregisterledger_WAR_billing");
	
	PortletURL withdrawURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	withdrawURL.setParameter("mvcPath", "/cashregister/cashregister_withdraw.jsp");
	withdrawURL.setParameter("CMD", "withdraw");
	withdrawURL.setWindowState(LiferayWindowState.POP_UP);
	request.setAttribute("withdrawURL", withdrawURL);
	
	PortletURL changeStausURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	changeStausURL.setWindowState(WindowState.NORMAL);
	changeStausURL.setParameter("mvcPath","/cashregister/cashregister_assign.jsp");
	changeStausURL.setParameter("ENTITY", CashRegister.class.getName());	
	changeStausURL.setParameter("CMD", "updateCashRegister");
	request.setAttribute("changeStausURL", changeStausURL);
	long timeStamp=new Date().getTime();
%>
<link href="<%=ctxPath %>/cashregister/css/cashregister.css?t=<%=timeStamp %>" rel="stylesheet">
<liferay-portlet:renderURL  varImpl="cashRegisterLedgerRenderURL" windowState="normal" plid="<%=plidValRewardStatement%>" 
	portletName="cashregisterledger_WAR_billing">
	<liferay-portlet:param name="mvcPath" value="/cashregisterledger/cashregisterledger_list.jsp" />
	<liferay-portlet:param name="CMD" value="view"/>
	<liferay-portlet:param name="cashRegisterIndex" value="<%=String.valueOf(cashRegisterIndex) %>"/>
</liferay-portlet:renderURL >
<script type="text/javascript">	
	jQuery(document).ready(function() {
		$('#instructionMessage').hide();	
		<%if(isInsert){%>
			makeAjaxSubmit('cashRegister-general-fm', true, true);
			$('.status').css('display','none');
		<%}else{%>
			makeAjaxSubmit('cashRegister-general-fm', false, true);
			if(${cashRegister.status}==1){
				console.log('In If Condition...');
				$('#clockinout').removeClass('clockin').addClass('clockout');
				$('#clockinout').html('Clock Out');
			}
		<%}%>
		
		var ele='#cashRegisterContent';
		$.ajax({
			type: "GET",
			url: '${cashRegisterLedgerRenderURL}',
			//async:   false,
			dataType: 'html',
			//data: {},
			beforeSend: function()
			{
				console.log('In beforeSed...');
				downloading = $(ele).html();
				$(ele).html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
			},
			success: function(data)
			{
				$(ele).html(data);
			},
			error: function(data)
			{
				$(ele).html(downloading);
			}
		});  
		if(${cashRegister.status}==0){
			console.log('Register is closed ');	
			$('.toggle-text').html('Closed');
			$('.cb-value').removeAttr("checked");
		}else{
			console.log('Register is opened ');
			$('.toggle-btn').addClass('active');
			$('.toggle-text').html('Open');
			$('.cb-value').attr("checked","checked");
		}
		$('.cb-value').click(function() {
		  if($('.cb-value').is(':checked')) {
			console.log('checked');  
			$('.toggle-btn').addClass('active');
			$('.toggle-text').html('Open');
			changeStatus('1');
		  } else {
			$('.toggle-btn').removeClass('active');
			$('.toggle-text').html('Closed');
			console.log('unchecked');  
			changeStatus('0');
		  }
		});
	if(!${isVisible}){
			$('.toggle-btn').hide();
			if(${cashRegister.status==1}){
				$('.statusvalue').html('Open');	
			}else{
				$('.statusvalue').html('Closed');
			}
			
		}
	});
	function withDrawMoneyPopup(index){
		modalPopup('<liferay-ui:message key="CD_WITHDRAW" />','${withdrawURL}&cashRegisterIndex=' + index + '',400,550);
	}
	function clockInOut(){
		console.log('test');
		if($('#clockinout').hasClass('clockin')){
			$('#clockinout').removeClass('clockin').addClass('clockout');
			$('#clockinout').html('Clock Out');
			changeStatus('1');
		}else{
			$('#clockinout').removeClass('clockout').addClass('clockin');
			$('#clockinout').html('Clock In');
			changeStatus('0');
		}
		return false;
	}
	function changeStatus(status){
		var ele='#clockinout';
		var dateFormat=new SimpleDateFormat('<%=AjaxHelper.getAlepoDateTimeFormat()%>');
		$.ajax({
			type: "POST",
			url: '${actionURL}',
			dataType: 'json',
			data: {'cashRegisterIndex': ${cashRegisterIndex} ,'status':status,'clockInOutTime':dateFormat.format(new Date())},
			beforeSend: function()
			{
				downloading = $(ele).html();
				$(ele).html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
			},
			success: function(data)
			{
				console.log('In Success...',data);
				$(ele).html(downloading);
				
			},
			error: function(data)
			{
				console.log('In Error...',data);
				$(ele).html(downloading);
			}
		});
	}
	function redirectList()
	{
		location.href='<%=renderURL.toString()%>';
	}
</script>
<alepo-core:div class="card">
<form id="cashRegister-general-fm" name="fm" action="${actionURL}" method="POST" class="crudform">
        <h4 class="alepo-card-header generic-text-color"><alepo-core:message key="CASHREGISTER_formName"/></h4>
		<alepo-core:div class="alepo-card-body border-bottom card-border-color">
			<alepo-core:div class="taglib-search-iterator row px-4">	
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div dependson="cashRegisterId" class="row">
								<alepo-core:span class="cashRegisterId">
									<label><alepo-core:message key="CD_cashRegisterId" dependson="cashRegisterId"/><FONT color=red>*</FONT></label>
								</alepo-core:span>
							</alepo-core:div>
							<alepo-core:div dependson="cashRegisterId" class="row">
									<input type="text" name="cashRegisterId"  value="${cashRegister.cashRegisterId}" class="required"/>
									<input type="hidden" name="cashRegisterIndex"  value="${cashRegister.cashRegisterIndex}"/>
							</alepo-core:div>
						</alepo-core:div>	
					<%if(!isInsert){ %>
						<alepo-core:div class="col-md-6 pb-2 pt-4">
						<alepo-core:div class="row">
								<alepo-core:div dependson="currentBalance" class="col-md-3 pb-2">
									<alepo-core:span class="currentBalance">
										<label><alepo-core:message key="CD_currentBalance"/></label>
									</alepo-core:span>
								</alepo-core:div>
								<alepo-core:div dependson="currentBalance" class="col-md-9 pb-2">
									<alepo-core:span class="currentBalance">${cashRegister.currentBalance}</alepo-core:span>
									&nbsp;
									<a href="#" onclick="withDrawMoneyPopup(${cashRegister.cashRegisterIndex})">Add/Withdraw Money</a>
								</alepo-core:div>	
							</alepo-core:div>
						</alepo-core:div>
					<%} %>

				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div dependson="description" class="row">
						<alepo-core:span class="description">
							<label><alepo-core:message key="CD_description"/><FONT color=red>*</FONT></label>
						</alepo-core:span>
					</alepo-core:div>
					<alepo-core:div dependson="description" class="row">
						<textarea id="description"
						name="description" maxchars="250"
						cols="50" rows="5" class="required">${cashRegister.description}</textarea>
					</alepo-core:div>
				</alepo-core:div>	
				<alepo-core:div class="col-md-6 pb-2 pt-4">
					<alepo-core:div class="row">
						<alepo-core:div dependson="status" class="status col-md-3 pb-2">
							<label><alepo-core:message key="CD_status"/></label>
						</alepo-core:div>
						<alepo-core:div dependson="status" class="status statusvalue col-md-9 pb-2">
						
							<div class="toggle-btn">
							  <input type="checkbox" class="cb-value" />
							  <span class="toggle-text"></span>
							  <span class="round-btn"></span>
							</div>
						</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>	
				<!-- 2nd row -->
				<alepo-core:div class="col-md-12 pb-2" style="display: none">
					<alepo-core:div class="row">
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div dependson="assignedTo" style="display: none" class="col-md-3 pb-2 px-0">
									<alepo-core:span class="assignedTo">
										<label><alepo-core:message key="CD_assignedTo" dependson="assignedTo"/></label>
									</alepo-core:span>
								</alepo-core:div>
								<alepo-core:div dependson="assignedTo" style="display: none" class="col-md-3 pb-2">
									<alepo-core:span class="assignedTo">${cashRegister.assignedTo}</alepo-core:span>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div dependson="updatedBy" class="col-md-4 pb-2 px-0">
									<alepo-core:span class="updatedBy">
										<label><alepo-core:message key="CD_updatedBy" dependson="updatedBy"/></label>
									</alepo-core:span>
								</alepo-core:div>
								<alepo-core:div dependson="updatedBy" class="col-md-3 pb-2">
									<alepo-core:span class="updatedBy">${cashRegister.updatedBy}</alepo-core:span>
									<input type="hidden" name="updatedBy"  value="${loggedUser}"/>
									<input type="hidden" name="affiliateIndex"  value="${cashRegister.affiliateIndex}"/>
									<input type="hidden" name="updatedDate"  value="<%=AjaxHelper.formatDate(new Date())%>"/>
								</alepo-core:div>
				 			</alepo-core:div>
				 		</alepo-core:div>
				 </alepo-core:div>
			</alepo-core:div>
			</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
			<%if(isInsert){ %>
				<alepo-core:submit id="save-button" class="submitbutton" languageKey='SAVE' dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon"/>
				<button id="reset-button" type="button" onclick="resetForm('cashRegister-general-fm');setDefaultValues()"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET"/>
				</button>
			<%}else{ %>
				<alepo-core:submit id="update-button" class="submitbutton" iconClass="fa-solid fa-floppy-disk btn-icon" languageKey='UPDATE' dependson="update"/>
			<%} %>				
			<alepo-core:button class="cancel-button"  languageKey="Close" iconClass="fa-solid fa-xmark btn-outline-icon" onclick="redirectList()"/>
			</alepo-core:div>
</form>
</alepo-core:div>
<%if(!isInsert){ %>
<div id="cashRegisterContent">Loading cash Register Ledger ....</div>
<%} %>