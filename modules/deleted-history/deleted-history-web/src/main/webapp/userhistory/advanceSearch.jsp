<%@ include file="../init.jsp"%>

<alepo-core:div class="taglib-search-iterator">
    <alepo-core:div class="row px-4">
        <alepo-core:div class="col-md-12 pb-2">
            <liferay-ui:tabs names="PERSONAL_DETAILS,ACCOUNT_DETAILS" refresh="<%=false%>">
                <liferay-ui:section> 

					<alepo-core:div class="row px-4">
                        <alepo-core:div class="col-md-6 pb-2">
                            <label>
								<liferay-ui:message key="ADVANCESEARCH_CITY"/>
							</label>
							<br/>
							<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
                     		    	<select id="cityCheck" class="form-control">  
										<option value="eq">Is</option>
								   		<option value="sw">StartsWith</option>
									   	<option value="ew">EndsWith</option>
									   	<option value="like">Contains</option>
								    </select>
							    </div>
							    <input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.City" searchCondition="cityCheck"/>
						    </div>
						</alepo-core:div>					
						<alepo-core:div class="col-md-6 pb-2">
						    <label>
						 	   <liferay-ui:message key="ADVANCESEARCH_STATE"/>
						    </label>
						    <br/>
						    <div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
								<select id="stateCheck">
								    <option value="eq">Is</option>
								    <option value="sw">StartsWith</option>
								    <option value="ew">EndsWith</option>
								    <option value="like">Contains</option>
								</select>
							    </div>
							    <input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.State"  searchCondition="stateCheck"/>
						    </div>
						</alepo-core:div>
				   	</alepo-core:div>

				    <alepo-core:div class="row px-4">
					    <alepo-core:div class="col-md-6 pb-2">
					        <label>
						 	   <liferay-ui:message key="ADVANCESEARCH_COUNTRY"/>
						    </label>
						    <br/>
						    <div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
								    <select id="countryCheck">
									    <option value="eq">Is</option>
								    	<option value="sw">StartsWith</option>
									    <option value="ew">EndsWith</option>
									    <option value="like">Contains</option>
								    </select>
							    </div>
							    <input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.Country" searchCondition="countryCheck"/>
							</div>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
						    <label>
							    <liferay-ui:message key="ADVANCESEARCH_ZIP"/>
							</label>
							<br/>
							<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
							    <div class="input-group-prepend">
								    <select id="zipCheck">
									    <option value="eq">Is</option>
									    <option value="sw">StartsWith</option>
									    <option value="ew">EndsWith</option>
									    <option value="like">Contains</option>
								    </select>
							    </div>
							    <input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.Zip" searchCondition="zipCheck"/>
							</div>
						</alepo-core:div>
					</alepo-core:div>

					<alepo-core:div class="row px-4">
					    <alepo-core:div class="col-md-6 pb-2">
							<label>
					      		<liferay-ui:message key="ADVANCESEARCH_CUSTOM_INFO3"/>
						    </label>
							<br/>
							<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
								    <select id="customInfo3Check">
									    <option value="eq">Is</option>
										<option value="sw">StartsWith</option>
										<option value="ew">EndsWith</option>
										<option value="like">Contains</option>									    
									</select>
								</div>
								<input class="search form-control" type="text" maxlength="253" name="table.UserDetailsHistory.CustomInfo3" searchCondition="customInfo3Check"/>
							</div>
						</alepo-core:div>
						<alepo-core:div class="col-md-6 pb-2">
 							<label>
								<liferay-ui:message key="ADVANCESEARCH_CUSTOM_INFO4"/>
							</label>							   
							<br/>
							<div class="form-group search-field-group input-group" style="padding-bottom: 0.5em;">
								<div class="input-group-prepend">
									<select id="customInfo4Check">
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

					<alepo-core:div class="row px-4">
						<alepo-core:div class="col-md-12 pb-2">
							<alepo-core:div class="row">
								<alepo-core:div class="col-12"> 
									<label>
										<liferay-ui:message key="ADVANCESEARCH_CREATED_DATE"/>
									</label>
									<br/>
								</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="row align-items-center">
								<alepo-core:div class="col">
									<select id="fromCreateDateCheck" class="form-control">
										<option value="lt">Less Than</option>
										<option value="le">Less Than Equals</option>
										<option value="ge" selected="selected">Greater Than Equals</option>
										<option value="gt">Greater Than</option>
									</select>
								</alepo-core:div>
								<alepo-core:div class="col">
									<input id="fromCreateDateValue" type="text" class="fromDate search sqlDate" readonly="readonly" name="table.UserDetailsHistory.CreateDate" searchcondition="fromCreateDateCheck">
								</alepo-core:div>
								<alepo-core:div class="col-auto">
									<label>
										<liferay-ui:message key="and"/>									
									</label>
								</alepo-core:div>
								<alepo-core:div class="col">
									<select id="toCreateDateCheck" class="form-control">
										<option value="lt">Less Than</option>
										<option value="le" selected="selected">Less Than Equals</option>
										<option value="ge">Greater Than Equals</option>
										<option value="gt">Greater Than</option>
									</select>
								</alepo-core:div>
								<alepo-core:div class="col">
									<input id="toCreateDateValue" type="text" class="toDate search sqlDate" readonly="readonly" attribute="table.UserDetailsHistory.CreateDate" searchcondition="toCreateDateCheck">
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>


					<alepo-core:div class="row px-4">
    					<alepo-core:div class="col-md-12 pb-2">
        					<alepo-core:div class="row">
            					<alepo-core:div class="col-12"> 
                					<label>
										<liferay-ui:message key="ADVANCESEARCH_LAST_MODIFIED"/>
									</label>
									<br/>
            					</alepo-core:div>
        					</alepo-core:div>
        					<alepo-core:div class="row align-items-center">
            					<alepo-core:div class="col">
                					<select id="fromLastModifyCheck" class="form-control">
                    					<option value="lt">Less Than</option>
                    					<option value="le">Less Than Equals</option>
                    					<option value="ge" selected="selected">Greater Than Equals</option>
                    					<option value="gt">Greater Than</option>
                					</select>
            					</alepo-core:div>
            					<alepo-core:div class="col">
                					<input id="fromLastModifyValue" type="text" class="fromDate search sqlDate" readonly="readonly" name="table.UserDetailsHistory.LastModify" searchcondition="fromLastModifyCheck">
            					</alepo-core:div>
            					<alepo-core:div class="col-auto">
                					<label>
										<liferay-ui:message key="and"/>									
									</label>
            					</alepo-core:div>
            					<alepo-core:div class="col">
                					<select id="toLastModifyCheck" class="form-control">
                    					<option value="lt">Less Than</option>
                    					<option value="le" selected="selected">Less Than Equals</option>
                    					<option value="ge">Greater Than Equals</option>
                    					<option value="gt">Greater Than</option>
                					</select>
            					</alepo-core:div>
            					<alepo-core:div class="col">
                					<input id="toLastModifyValue" type="text" class="toDate search sqlDate" readonly="readonly" attribute="table.UserDetailsHistory.LastModify" searchcondition="toLastModifyCheck">
            					</alepo-core:div>
        					</alepo-core:div>
    					</alepo-core:div>
					</alepo-core:div>

					<alepo-core:div class="row px-4">
    					<alepo-core:div class="col-md-12 pb-2">
        					<alepo-core:div class="row">
            					<alepo-core:div class="col-12"> 
                					<label>
										<liferay-ui:message key="ADVANCESEARCH_START_DATE"/>
									</label>
									<br/>
            					</alepo-core:div>
        					</alepo-core:div>
        					<alepo-core:div class="row align-items-center">
            					<alepo-core:div class="col">
                					<select id="fromStartDateCheck" class="form-control">
                    					<option value="lt">Less Than</option>
                    					<option value="le">Less Than Equals</option>
                    					<option value="ge" selected="selected">Greater Than Equals</option>
                    					<option value="gt">Greater Than</option>
                					</select>
            					</alepo-core:div>
            					<alepo-core:div class="col">
                					<input id="fromStartDateValue" type="text" class="fromDate search sqlDate" readonly="readonly" name="table.UsersHistory.StartDate" searchcondition="fromStartDateCheck">
            					</alepo-core:div>
            					<alepo-core:div class="col-auto">
                					<label>
										<liferay-ui:message key="and"/>									
									</label>
            					</alepo-core:div>
            					<alepo-core:div class="col">
                					<select id="toStartDateCheck" class="form-control">
                    					<option value="lt">Less Than</option>
                    					<option value="le" selected="selected">Less Than Equals</option>
                    					<option value="ge">Greater Than Equals</option>
                    					<option value="gt">Greater Than</option>
                					</select>
            					</alepo-core:div>
            					<alepo-core:div class="col">
                					<input id="toStartDateValue" type="text" class="toDate search sqlDate" readonly="readonly" attribute="table.UsersHistory.StartDate" searchcondition="toStartDateCheck">
            					</alepo-core:div>
        					</alepo-core:div>
    					</alepo-core:div>
					</alepo-core:div>

					<alepo-core:div class="row px-4">
    					<alepo-core:div class="col-md-12 pb-2">
        					<alepo-core:div class="row">
            					<alepo-core:div class="col-12"> 
                					<label>
										<liferay-ui:message key="ADVANCESEARCH_EXPIRATION_DATE"/>
									</label>
									<br/>
            					</alepo-core:div>
        					</alepo-core:div>
        					<alepo-core:div class="row align-items-center">
            					<alepo-core:div class="col">
                					<select id="fromExpiryDateCheck" class="form-control">
                    					<option value="lt">Less Than</option>
                    					<option value="le">Less Than Equals</option>
                    					<option value="ge" selected="selected">Greater Than Equals</option>
                    					<option value="gt">Greater Than</option>
                					</select>
            					</alepo-core:div>
            					<alepo-core:div class="col">
                					<input id="fromExpiryDateValue" type="text" class="fromDate search sqlDate" readonly="readonly" name="table.UsersHistory.ExpiryDate" searchcondition="fromExpiryDateCheck">
            					</alepo-core:div>
            					<alepo-core:div class="col-auto">
                					<label>
										<liferay-ui:message key="and"/>									
									</label>
            					</alepo-core:div>
            					<alepo-core:div class="col">
                					<select id="toExpiryDateCheck" class="form-control">
                    					<option value="lt">Less Than</option>
                    					<option value="le" selected="selected">Less Than Equals</option>
                    					<option value="ge">Greater Than Equals</option>
                    					<option value="gt">Greater Than</option>
                					</select>
            					</alepo-core:div>
            					<alepo-core:div class="col">
                					<input id="toExpiryDateValue" type="text" class="toDate search sqlDate" readonly="readonly" attribute="table.UsersHistory.ExpiryDate" searchcondition="toExpiryDateCheck">
            					</alepo-core:div>
        					</alepo-core:div>
    					</alepo-core:div>
					</alepo-core:div>
					
				</liferay-ui:section>
			</liferay-ui:tabs>
		</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>  