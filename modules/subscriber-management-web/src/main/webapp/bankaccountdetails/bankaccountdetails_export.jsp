
<%@ include file="../init.jsp"%>

<%
            ResourceURL downloadURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
            downloadURL.setParameter("CMD", "exportOperation");
            downloadURL.setParameter("ENTITY", SubscriberAccount.class.getName());
            downloadURL.setParameter("queryId", "SubscriberAccountExport");
            
            ResourceURL downloadZipURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
            downloadZipURL.setParameter("CMD", "downloadFile");
				
		    String[] statusList = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "DirectDebit", "Status").split(",");
		    String[] accountTypeList = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "DirectDebit", "AccountType").split(",");
		    String[] bankNameList = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "DirectDebit", "BankName").split(",");
		    
		    Map<String,String> statusMap = new TreeMap<String,String>();
		    Map<String,String> accountTypeMap = new TreeMap<String,String>();
		    Map<String,String> bankMap = new TreeMap<String,String>();
		    
		    for(int i=0 ; i< statusList.length; i++)
			{
			    String[] statusVal = statusList[i].split("=");
			    statusMap.put(statusVal[0], statusVal[1]);
			}
		    
		    for(int i=0 ; i< accountTypeList.length; i++)
			{
			    String[] accountTypeVal = accountTypeList[i].split("=");
			    accountTypeMap.put(accountTypeVal[0],accountTypeVal[1]);
			}
		    
		    for(int i=0 ; i< bankNameList.length; i++)
			{
			    String[] bankNameVal = bankNameList[i].split("=");
			    bankMap.put(bankNameVal[0],bankNameVal[1]);
			}
		    
			request.setAttribute("directDebitStatusMap",statusMap);
			request.setAttribute("accountTypeForDirectDebitMap",accountTypeMap);
			request.setAttribute("bankListForDirectDebitMap",bankMap);	
%>
<script type="text/javascript">
	var search;
	
	function downloadFile(fileName){
		window.location = '<%=downloadZipURL%>'+'&fileName='+fileName;
		return false;
	}
	
	function onSuccessExecute(data) {
	    var message = '<a href="#" onclick="downloadFile(\'' + data.exportedFileName + '\')">Download</a>';
	    showSuccessAlert('exportCustomerAccount','<liferay-ui:message key="SUCCESSMSG" />'+' '+ message);
	}
	
	jQuery(document).ready(function($) {
        $("#exportCustomerAccount").submit(function(e){
            e.preventDefault(); 

            var formData = new FormData(this);

            $.ajax({
                url: this.action,
                method: "POST",
                data: formData,
                processData: false,
                contentType: false,
                success : function(data) {
                	onSuccessExecute(data);
                },
                error: function(error){
                    console.error("An error occurred during the submission: ", error);
                }
            });
        });
        
        $("select[multiple]").each(function(){
			$("[name="+$(this).attr("name")+"_hidden]").attr("class",$(this).attr("class")+" multiselect");
		});
		// Options displayed in comma-separated list	
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		
    });

	function callSearch() {
		search = getSearchCriteria('exportCustomerAccount');
		$('[name=searchColumns]').val(search['SEARCH_COLUMNS']);
		$('[name=searchValues]').val(search['SEARCH_VALUES']);
		$('[name=searchConditions]').val(search['SEARCH_CONDITIONS']);
		return true; 
	}
	
</script>

 

<div class="card">
	<form id="exportCustomerAccount" class="crudform" action="<%=downloadURL%>" method="POST" >
		<alepo-core:div class="alepo-card-body">
			<alepo-core:div  class="row px-4 taglib-search-iterator">
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div dependson="sColumns" class="row">
						<label><liferay-ui:message key="RESULTSET_COLUMNS" /><font color="red">*</font></label>  
					</alepo-core:div>	
					<alepo-core:div class="row">
						<alepo-core:select name="sColumns"  id="sColumns" multiple="multiple"  class="required form-control" >
							<option value="table.blogs.CF1" >Account Holder Name</option>
							<option value="table.blogs.CF6" >Account Type</option>
							<option value="table.blogs.CF3" >Bank Name</option>
							<option value="table.blogs.CF4" >Branch Code</option>
							<option value="table.blogs.DF1" >Create Date</option>
							<option value="table.blogs.CNF2" >Direct Debit Status</option>
							<option value="table.u.userId">User Id</option>
							<option value="table.u.userIndex" >User Index</option>
						</alepo-core:select>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">	
					<alepo-core:div  dependson="password" class="row">
						<label><liferay-ui:message key="FILE_PASSWORD" /><font color="red">*</font></label>
					</alepo-core:div>
					<alepo-core:div class="row">	
						<input type="password" name="password" value="" class="required"/>
					</alepo-core:div>
				</alepo-core:div>	
				
			
			<input type="hidden" name="searchColumns" value="" /> 
			<input type="hidden" name="searchValues" value="" /> 
			<input type="hidden" name="searchConditions" value="" />
			
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div dependson="exportCustomerAccount_directDebitStatus" class="row">
						<label><liferay-ui:message key="DIRECT_DEBIT_STATUS" /></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<select id="CNF2" name="CNF2" style="display: none">
							<option selected value="eq">Is</option>
						</select> 
					</alepo-core:div>
					<alepo-core:div class="row">				
						<select class="search CNF2" name="table.blogs.CNF2" searchCondition="CNF2">
							<option value="">--Select--</option>
							<c:forEach items="${directDebitStatusMap}" var="directDebitStatusEntry">
							<option value="${directDebitStatusEntry.key}" <c:out value="${directDebitStatusEntry.key==0 ? 'selected' : ' '}" /> >${directDebitStatusEntry.value}</option>
							</c:forEach>
						</select>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div dependson="exportCustomerAccount_bankName" class="row">
						<label><liferay-ui:message key="EXPORT_BANK_NAME" /></label>
					</alepo-core:div>
					<alepo-core:div class="row">
						<select id="CF3" name="CF3" style="display: none">
							<option selected value="eq">Is</option>
						</select> 
					</alepo-core:div>				
					<alepo-core:div class="row">					
						<select class="search CF3" name="table.blogs.CF3" searchCondition="CF3" >
							<option value="">--Select--</option>
							<c:forEach items="${bankListForDirectDebitMap}" var="bankListForDirectDebitEntry">
							<option value="${bankListForDirectDebitEntry.key}" >${bankListForDirectDebitEntry.value}</option>
						</c:forEach>
					</select>
					</alepo-core:div>
				</alepo-core:div>
						
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div dependson="exportCustomerAccount_accountType" class="row">
						<label><liferay-ui:message key="EXPORT_ACCOUNT_TYPE" /></label>
					</alepo-core:div>	
					<alepo-core:div class="row">
						<select id="CF6" name="CF6" style="display: none">
							<option selected value="eq">Is</option>
						</select> 
					</alepo-core:div>				
					<alepo-core:div class="row">					
						<select class="search CF6" name="table.blogs.CF6" searchCondition="CF6">
							<option value="">--Select--</option>
							<c:forEach items="${accountTypeForDirectDebitMap}" var="accountTypeForDirectDebitEntry">
							<option value="${accountTypeForDirectDebitEntry.key}" >${accountTypeForDirectDebitEntry.value}</option>
							</c:forEach>
						</select>
					</alepo-core:div>
				</alepo-core:div>
				
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div dependson="exportCustomerAccount_branchCode" class="row">
						<label><liferay-ui:message key="BRANCH_CODE" /></label>
					</alepo-core:div>	
					<alepo-core:div class="row px-0">
						<alepo-core:div class="col-md-6 px-0">	
							<alepo-core:select id="CF4" name="CF4">
								<option value="eq">Is</option>
								<option value="sw">StartsWith</option>
								<option value="ew">EndsWith</option>
								<option value="like">Contains</option>
							</alepo-core:select> 
						</alepo-core:div>
						<alepo-core:div class="col-md-6 px-4">
							<input class="search CF4" type="text" size="16" name="table.blogs.CF4" searchCondition="CF4">
						</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>

				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div class="row">
					<alepo-core:div class="col-md-6 pb-2">
						<alepo-core:div dependson="createDate" class="row">
							<label><liferay-ui:message key="CREATE_DATE" /></label>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:select id="fromDateCheck" name="createDate" style="display: none;">
								<option value="ge" selected="selected">Greater Than Equals</option>
							</alepo-core:select>
							<input type="text" class="fromDate sqlDate search" readonly="readonly" name="table.blogs.DF1" searchCondition="fromDateCheck" size="16">
							<alepo-core:select id="toDateCheck" name="createDate" style="display: none;">
								<option value="le" selected="selected">Less Than Equals</option>
							</alepo-core:select>
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="col-md-6 px-4">	
						<alepo-core:div class="row">
							<label><liferay-ui:message key="To" /> </label>
						</alepo-core:div>
						<alepo-core:div class="row mr-1">
							<input type="text" class="toDate sqlDate search" readonly="readonly" name="table.blogs.DF1" searchCondition="toDateCheck" size="16">
						</alepo-core:div>
					</alepo-core:div>
					</alepo-core:div>
				 </alepo-core:div>
				 
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div class="row">
						<alepo-core:div class="col-md-6 pb-2">	
							<alepo-core:div dependson="modifyDate" class="row">
								<label><liferay-ui:message key="LAST_MODIFY_DATE" /></label>
							</alepo-core:div>
							<alepo-core:div class="row">	
								<alepo-core:select id="fromDateCheck" name="modifyDate" style="display: none;">
									<option value="ge" selected="selected">Greater Than Equals</option>
								</alepo-core:select>					
								<input type="text" class="fromDate sqlDate search" readonly="readonly" name="table.blogs.DF2" searchCondition="fromDateCheck" size="16">
								<alepo-core:select id="toDateCheck" name="modifyDate" style="display: none;">
									<option value="le" selected="selected">Less Than Equals</option>
								</alepo-core:select>
							</alepo-core:div>	
						</alepo-core:div>
						<alepo-core:div class="col-md-6 px-4">	
							<alepo-core:div class="row">
								<label><liferay-ui:message key="To" /></label>
							</alepo-core:div>
							<alepo-core:div class="row mr-1">
								<input type="text" class="toDate sqlDate search" readonly="readonly" name="table.blogs.DF2" searchCondition="toDateCheck" size="16">
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>	
		<div class="actions alepo-card-footer mx-2">
			<button id="export-button" class="export-button btn btn-outline-secondary" type="submit" onclick="callSearch();"><i class="fa-solid fa-file-export btn-outline-icon"></i><liferay-ui:message key="EXPORT_BUTTON"/>
			</button>
			<button class="reset-button" type="button" onclick="resetForm('exportCustomerAccount');"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
			</button>
		</div>
	</form>
</div>