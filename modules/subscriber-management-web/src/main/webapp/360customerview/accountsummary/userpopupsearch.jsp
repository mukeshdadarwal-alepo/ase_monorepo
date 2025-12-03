

<%@ include file="../../init.jsp"%>
<form id="tt-searchCustomerDetails">
<div class="accordion" id="alepo-search-accordion-oTableCustomerDetails-Acc-searchtab">
		<div class="card">
			<div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color collapsed" data-toggle="collapse" data-target="#collapse-oTableCustomerDetails-Acc-searchtab" aria-expanded="false">
				<a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapse-oTableCustomerDetails-Acc-searchtab" aria-expanded="false">
				<liferay-ui:message key="SEARCH"/>
				</a>
			</div>
			<div id="collapse-oTableCustomerDetails-Acc-searchtab" class="collapse" data-parent="#alepo-search-accordion-oTableCustomerDetails-Acc-searchtab" style="">
				<div class="card-body">
					<alepo-core:div class="row px-4 taglib-search-iterator">
						<alepo-core:div class="col-md-4 pb-2">
								<label><liferay-ui:message key="User Id" /></label><br/>
								<alepo-core:div class="row">
										<alepo-core:div class="row input-group">
											<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">
												<select id="userIdCheck" >
													<option value="eq">Is</option>
													<option value="sw">StartsWith</option>
													<option value="ew">EndsWith</option>
													<option value="like">Contains</option>
												</select>
											</alepo-core:div>
										<input class="search" type="text" size="20" name="table.users.userId" searchCondition="userIdCheck">
									</alepo-core:div>
								</alepo-core:div>
						</alepo-core:div>
						
						<alepo-core:div class="col-md-4 pb-2">
								<label><liferay-ui:message key="CUSTOMFIELD4" /></label><br/>
								<alepo-core:div class="row">
										<alepo-core:div class="row input-group">
											<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">
												<select id="customField4Check1" >
													<option value="eq">Is</option>
													<option value="sw">StartsWith</option>
													<option value="ew">EndsWith</option>
													<option value="like">Contains</option>
												</select>
											</alepo-core:div>	
											<input class="search" type="text" size="20" name="table.users.customField4" searchCondition="customField4Check1">
										</alepo-core:div>
								</alepo-core:div>		
						</alepo-core:div>
						
						<alepo-core:div class="col-md-4 pb-2">
								<label><liferay-ui:message key="First Name" /></label><br/>
								<alepo-core:div class="row">
										<alepo-core:div class="row input-group">
											<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">
												<select id="firstNameCheck1" >
													<option value="eq">Is</option>
													<option value="sw">StartsWith</option>
													<option value="ew">EndsWith</option>
													<option value="like">Contains</option>
												</select>
											</alepo-core:div>	
											<input class="search" type="text" size="20" name="table.userDetails.firstName" searchCondition="firstNameCheck1">
										</alepo-core:div>
								</alepo-core:div>		
						</alepo-core:div>
						
						<alepo-core:div class="col-md-4 pb-2">
								<label><liferay-ui:message key="Last Name" /></label><br/>
								<alepo-core:div class="row">
										<alepo-core:div class="row input-group">
											<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">
												<select id="lastNameCheck1" >
													<option value="eq">Is</option>
													<option value="sw">StartsWith</option>
													<option value="ew">EndsWith</option>
													<option value="like">Contains</option>
												</select>
											</alepo-core:div>	
											<input class="search" type="text" size="20" name="table.userDetails.lastName" searchCondition="lastNameCheck1">
										</alepo-core:div>
								</alepo-core:div>		
						</alepo-core:div>
						
						<alepo-core:div class="col-md-4 pb-2">
								<label><liferay-ui:message key="Mobile" /></label><br/>
								<alepo-core:div class="row">
										<alepo-core:div class="row input-group">
											<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">
												<select id="mobileCheck1" >
													<option value="eq">Is</option>
													<option value="sw">StartsWith</option>
													<option value="ew">EndsWith</option>
													<option value="like">Contains</option>
												</select>
											</alepo-core:div>	
													<input class="search" type="text" size="20" name="table.userDetails.mobile" searchCondition="mobileCheck1">
										</alepo-core:div>
								</alepo-core:div>			
						</alepo-core:div>
						
						<alepo-core:div class="col-md-4 pb-2">
								<label><liferay-ui:message key="Email" /></label><br/>
								<alepo-core:div class="row">
										<alepo-core:div class="row input-group">
											<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">
												<select id="emailCheck1" >
													<option value="eq">Is</option>
													<option value="sw">StartsWith</option>
													<option value="ew">EndsWith</option>
													<option value="like">Contains</option>
												</select>
											</alepo-core:div>	
												<input class="search" type="text" size="20" name="table.userDetails.email" searchCondition="emailCheck1">
										</alepo-core:div>
								</alepo-core:div>			
						</alepo-core:div>
						
					</alepo-core:div>
					<br/>
					<hr>
					<br/>
					<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
						<button id="search-button" type="button" onclick="oTableCustomerDetails.draw(true);">
							<i class="fa-solid fa-magnifying-glass btn-icon"></i> 
							<liferay-ui:message key="SEARCH"/>
						</button>
						<button id="reset-button" type="button" onclick="resetForm('tt-searchCustomerDetails');oTableCustomerDetails.draw(true);">
							<i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> 
							<liferay-ui:message key="RESET"/>
						</button>
						<button type="button" id='cancel-button' class="cancel-button-popup" onclick="closePopup('listsPopup');">
							<i class="fa-solid fa-xmark btn-outline-icon"></i> 
							<liferay-ui:message key="CANCEL"/>
						</button>
					</alepo-core:div>
				</div>
			</div>
		</div>
	</div>
</form>