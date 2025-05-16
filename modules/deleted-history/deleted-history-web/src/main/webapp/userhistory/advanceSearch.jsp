<%@ include file="../init.jsp"%>

<alepo-core:div class="taglib-search-iterator">
    <alepo-core:div class="row px-4" id="alepo-liferay-tabs">
        <alepo-core:div class="col-md-12 pb-2">
            <liferay-ui:tabs names="PERSONAL_DETAILS,ACCOUNT_DETAILS" refresh="<%=false%>">
                <liferay-ui:section> 

					<alepo-core:div class="row px-1">
                        <alepo-core:div class="col-md-4 pb-2">
                            <label>
								<liferay-ui:message key="ADVANCESEARCH_CITY"/>
							</label>
							<br/>
							<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
                     		    	<select id="cityCheck" class="form-control append-right mr-2">  
										<option value="eq">Is</option>
								   		<option value="sw">StartsWith</option>
									   	<option value="ew">EndsWith</option>
									   	<option value="like">Contains</option>
								    </select>
							    </div>
							    <input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.City" searchCondition="cityCheck"/>
						    </div>
						</alepo-core:div>					
						<alepo-core:div class="col-md-4 pb-2">
						    <label>
						 	   <liferay-ui:message key="ADVANCESEARCH_STATE"/>
						    </label>
						    <br/>
						    <div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
								<select id="stateCheck" class="append-right mr-2">
								    <option value="eq">Is</option>
								    <option value="sw">StartsWith</option>
								    <option value="ew">EndsWith</option>
								    <option value="like">Contains</option>
								</select>
							    </div>
							    <input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.State"  searchCondition="stateCheck"/>
						    </div>
						</alepo-core:div>

					    <alepo-core:div class="col-md-4 pb-2">
					        <label>
						 	   <liferay-ui:message key="ADVANCESEARCH_COUNTRY"/>
						    </label>
						    <br/>
						    <div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
								    <select id="countryCheck" class="append-right mr-2">
									    <option value="eq">Is</option>
								    	<option value="sw">StartsWith</option>
									    <option value="ew">EndsWith</option>
									    <option value="like">Contains</option>
								    </select>
							    </div>
							    <input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.Country" searchCondition="countryCheck"/>
							</div>
						</alepo-core:div>
						<alepo-core:div class="col-md-4 pb-2">
						    <label>
							    <liferay-ui:message key="ADVANCESEARCH_ZIP"/>
							</label>
							<br/>
							<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
							    <div class="input-group-prepend">
								    <select id="zipCheck" class="append-right mr-2">
									    <option value="eq">Is</option>
									    <option value="sw">StartsWith</option>
									    <option value="ew">EndsWith</option>
									    <option value="like">Contains</option>
								    </select>
							    </div>
							    <input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.Zip" searchCondition="zipCheck"/>
							</div>
						</alepo-core:div>

					    <alepo-core:div class="col-md-4 pb-2">
							<label>
					      		<liferay-ui:message key="ADVANCESEARCH_CUSTOM_INFO3"/>
						    </label>
							<br/>
							<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
								    <select id="customInfo3Check" class="append-right mr-2">
									    <option value="eq">Is</option>
										<option value="sw">StartsWith</option>
										<option value="ew">EndsWith</option>
										<option value="like">Contains</option>									    
									</select>
								</div>
								<input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.CustomInfo3" searchCondition="customInfo3Check"/>
							</div>
						</alepo-core:div>
						<alepo-core:div class="col-md-4 pb-2">
 							<label>
								<liferay-ui:message key="ADVANCESEARCH_CUSTOM_INFO4"/>
							</label>							   
							<br/>
							<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
									<select id="customInfo4Check" class="append-right mr-2">
										<option value="eq">Is</option>
										<option value="sw">StartsWith</option>
										<option value="ew">EndsWith</option>
										<option value="like">Contains</option>
									</select>
								</div>
							   	<input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.CustomInfo4" searchCondition="customInfo4Check"/>
						   	</div>
						</alepo-core:div>
				</alepo-core:div>
				</liferay-ui:section>
		   		<liferay-ui:section>

					<alepo-core:div class="row px-0">
						<alepo-core:div class="col-md-12 pb-2">
						
							<alepo-core:div class="row px-3">
									<label>
										<liferay-ui:message key="ADVANCESEARCH_CREATED_DATE"/>
									</label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-5 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="fromCreateDateCheck" class="form-control mr-2 append-right">
												<option value="lt">Less Than</option>
												<option value="le">Less Than Equals</option>
												<option value="ge" selected="selected">Greater Than Equals</option>
												<option value="gt">Greater Than</option>
											</select>
										</div>
									   	<input id="fromCreateDateValue" type="text" class="fromDate search sqlDate" readonly="readonly" name="table.UserDetailsHistory.CreateDate" searchcondition="fromCreateDateCheck">
								   	</div>
								</alepo-core:div>
								<alepo-core:div class="col-auto">
									<label class="pt-2">
										<liferay-ui:message key="and"/>									
									</label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="toCreateDateCheck" class="form-control mr-2 append-right">
												<option value="lt">Less Than</option>
												<option value="le" selected="selected">Less Than Equals</option>
												<option value="ge">Greater Than Equals</option>
												<option value="gt">Greater Than</option>
											</select>
										</div>
									   	<input id="toCreateDateValue" type="text" class="toDate search sqlDate" readonly="readonly" attribute="table.UserDetailsHistory.CreateDate" searchcondition="toCreateDateCheck">
								   	</div>
								</alepo-core:div>   	
							</alepo-core:div>
														
						</alepo-core:div>
					</alepo-core:div>
					
					<alepo-core:div class="row px-0">
						<alepo-core:div class="col-md-12 pb-2">
						
							<alepo-core:div class="row px-3">
									<label>
										<liferay-ui:message key="ADVANCESEARCH_LAST_MODIFIED"/>
									</label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-5 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="fromLastModifyCheck" class="form-control append-right mr-2">
		                    					<option value="lt">Less Than</option>
		                    					<option value="le">Less Than Equals</option>
		                    					<option value="ge" selected="selected">Greater Than Equals</option>
		                    					<option value="gt">Greater Than</option>
		                					</select>
										</div>
									   	<input id="fromLastModifyValue" type="text" class="fromDate search sqlDate" readonly="readonly" name="table.UserDetailsHistory.LastModify" searchcondition="fromLastModifyCheck">
								   	</div>
								</alepo-core:div>
								<alepo-core:div class="col-auto">
									<label class="pt-2">
										<liferay-ui:message key="and"/>									
									</label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="toLastModifyCheck" class="form-control append-right mr-2">
		                    					<option value="lt">Less Than</option>
		                    					<option value="le" selected="selected">Less Than Equals</option>
		                    					<option value="ge">Greater Than Equals</option>
		                    					<option value="gt">Greater Than</option>
		                					</select>
										</div>
									   	<input id="toLastModifyValue" type="text" class="toDate search sqlDate" readonly="readonly" attribute="table.UserDetailsHistory.LastModify" searchcondition="toLastModifyCheck">
								   	</div>
								</alepo-core:div>   	
							</alepo-core:div>
														
						</alepo-core:div>
					</alepo-core:div>
					
					<alepo-core:div class="row px-0">
						<alepo-core:div class="col-md-12 pb-2">
							<alepo-core:div class="row px-3">
									<label>
										<liferay-ui:message key="ADVANCESEARCH_START_DATE"/>
									</label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-5 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="fromStartDateCheck" class="form-control append-right mr-2">
		                    					<option value="lt">Less Than</option>
		                    					<option value="le">Less Than Equals</option>
		                    					<option value="ge" selected="selected">Greater Than Equals</option>
		                    					<option value="gt">Greater Than</option>
		                					</select>
										</div>
									   	<input id="fromStartDateValue" type="text" class="fromDate search sqlDate" readonly="readonly" name="table.UsersHistory.StartDate" searchcondition="fromStartDateCheck">
								   	</div>
								</alepo-core:div>
								<alepo-core:div class="col-auto">
									<label class="pt-2">
										<liferay-ui:message key="and"/>									
									</label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="toStartDateCheck" class="form-control append-right mr-2">
		                    					<option value="lt">Less Than</option>
		                    					<option value="le" selected="selected">Less Than Equals</option>
		                    					<option value="ge">Greater Than Equals</option>
		                    					<option value="gt">Greater Than</option>
		                					</select>
										</div>
									   	<input id="toStartDateValue" type="text" class="toDate search sqlDate" readonly="readonly" attribute="table.UsersHistory.StartDate" searchcondition="toStartDateCheck">
								   	</div>
								</alepo-core:div>   	
							</alepo-core:div>
														
						</alepo-core:div>
					</alepo-core:div>

					<alepo-core:div class="row px-0">
						<alepo-core:div class="col-md-12 pb-2">
							<alepo-core:div class="row px-3">
									<label>
										<liferay-ui:message key="ADVANCESEARCH_EXPIRATION_DATE"/>
									</label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:div class="col-md-5 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="fromExpiryDateCheck" class="form-control append-right mr-2">
		                    					<option value="lt">Less Than</option>
		                    					<option value="le">Less Than Equals</option>
		                    					<option value="ge" selected="selected">Greater Than Equals</option>
		                    					<option value="gt">Greater Than</option>
		                					</select>
										</div>
									   	<input id="fromExpiryDateValue" type="text" class="fromDate search sqlDate" readonly="readonly" name="table.UsersHistory.ExpiryDate" searchcondition="fromExpiryDateCheck">
								   	</div>
								</alepo-core:div>
								<alepo-core:div class="col-auto">
									<label class="pt-2">
										<liferay-ui:message key="and"/>									
									</label>
								</alepo-core:div>
								<alepo-core:div class="col-md-6 pb-2">
									<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
										<div class="input-group-prepend">
											<select id="toExpiryDateCheck" class="form-control append-right mr-2">
	                    					<option value="lt">Less Than</option>
	                    					<option value="le" selected="selected">Less Than Equals</option>
	                    					<option value="ge">Greater Than Equals</option>
	                    					<option value="gt">Greater Than</option>
	                					</select>
										</div>
									   	<input id="toExpiryDateValue" type="text" class="toDate search sqlDate" readonly="readonly" attribute="table.UsersHistory.ExpiryDate" searchcondition="toExpiryDateCheck">
								   	</div>
								</alepo-core:div>   	
							</alepo-core:div>
														
						</alepo-core:div>
					</alepo-core:div>
					
				</liferay-ui:section>
			</liferay-ui:tabs>
		</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>  