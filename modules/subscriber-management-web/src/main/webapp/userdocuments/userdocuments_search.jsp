<%@ include file="../init.jsp" %>
<%
	
	
	String userIndex = request.getParameter("recId");	
	
	
	Map<String,String> userDocumentsDocNames = ConfUtil.getConfiguration("admin","","UserDocuments_Names");	
	Map<String,String> userDocumentsDocTypes = ConfUtil.getConfiguration("admin","","UserDocuments_Types");	
	Map<String,String> userDocumentsVerificationStatus = ConfUtil.getConfiguration("admin","","UserDocuments_VerificationStatus");	
%>
<script type="text/javascript">

function populateDocumentSearch(field){
	var val = $(field).val();
	var attrVal = $("option[value="+val+"]",$(field)).attr("systemKey");
	$("[name=table.ud.document] option",$("#searchInventoryRepository")).each(function() {
	    $(this).remove();
	});
	$("[name=table.ud.document]",$("#searchInventoryRepository")).append('<option value=""><liferay-ui:message key="ALL"/></option>');
	if(val!=""){
		<%
		if(userDocumentsDocNames!=null){
			Iterator<String> iter = userDocumentsDocTypes.keySet().iterator();
			while(iter.hasNext()){
			    String key = iter.next();
			      if(userDocumentsDocNames.containsKey(key)){
			  		String values[] =userDocumentsDocNames.get(key).split(","); 
					for(String value :values){
						%>	
						if(attrVal == '<%=key%>'){
							$("[name=table.ud.document]",$("#searchInventoryRepository")).append("<option value=<%=value%>><%=value%></option>");
						}
						<%
					}
			    }
			}
		}
		%>
		
	}
	
}
jQuery(document).ready(function() {
	if(<%=request.getParameter("from360")%> == true)
	{
		$("[name=table.u.userid]").prop('readonly', true);
	}
	else
	{
		$("[name=table.u.userid]").prop('readonly', false);
	}
});
</script>
<div class="accordion" id="searchInventoryRepository-accordion">
    <div class="card">
        <form id="searchInventoryRepository">
            <div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color collapsed" data-toggle="collapse" data-target="#collapse-searchInventoryRepository" aria-expanded="false" data-parent="#searchInventoryRepository-accordion">
                <a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" href="#collapse-searchInventoryRepository" aria-expanded="false">
                    <liferay-ui:message key="USERDOCUMENTS_SEARCH" />
                </a>
            </div>
            <div id="collapse-searchInventoryRepository" class="collapse" data-parent="#searchInventoryRepository-accordion" style="">
                <div class="alepo-card-body">
                    <div class="row px-2 taglib-search-iterator">
                        <div class="col-md-4 pb-2">
                            <label>
                                <liferay-ui:message key="USERDOCUMENTS_DOCUMENTTYPE" />
                            </label>
                            <br />
                            <select id="documenttypecheck" style="display: none">
                                <option value="eq">Is</option>
                            </select>
                           <select  name="table.ud.documentType" class="search" searchCondition="documenttypecheck" onchange="populateDocumentSearch(this)">
                               <option value=""><liferay-ui:message key="ALL"/></option>
                               <% if(userDocumentsDocTypes!=null){ Iterator<String> iter = userDocumentsDocTypes.keySet().iterator(); while(iter.hasNext()){ String key = iter.next(); %>
                               <option systemKey="<%=key %>" value="<%=userDocumentsDocTypes.get(key)%>"><%= userDocumentsDocTypes.get(key)%></option>
                               <%	} } %>
                           </select>
                        </div>
                        <div class="col-md-4 pb-2">
                            <label>
                                <liferay-ui:message key="USERDOCUMENTS_DOCUMENT" />
                            </label>
                            <br />
                            <select id="documentTypeCheck" style="display: none">
                                <option value="like">Contains</option>
                            </select>
                            <select  name="table.ud.document" class="search" searchCondition="documentTypeCheck" >
                                <option value=""><liferay-ui:message key="ALL"/></option>
                            </select>
                        </div>
                        <div class="col-md-4 pb-2" style="display: none">
                            <select id="documentTypeCheck" >
                                <option value="eq">Equals</option>
                            </select>
                            <input type="text" size="20" readonly="readonly" class="search" name="table.ud.isAffiliateDocument"  value="0"/>
                        </div>
                        <div class="col-md-4 pb-2">
                            <label>
                                <liferay-ui:message key="USER_ID" />
                            </label>
                            <br />
                            <div class="form-group search-field-group input-group ">
                              <div class="input-group-prepend">
                                <select id="userId">
                            		<option value="eq">Is</option>
                            		<option value="sw">StartsWith</option>
                            		<option value="ew">EndsWith</option>
                            		<option value="like">Contains</option>
                            	</select>
                              </div>
                              <input type="text" size="20" class="search" name="table.u.userid" searchCondition="userId" />
                            </div>
                        </div>
                        <div class="col-md-4 pb-2">
                            <label>
                                <liferay-ui:message key="USERDOCUMENTS_VERIFICATIONSTATUS" />
                            </label>
                            <br />
                            <select id="verificationStatusCheck" style="display: none">
                                <option value="eq">Is</option>
                            </select>
                            <select  name="table.ud.verificationStatus" class="search" searchCondition="verificationStatusCheck">
                                <option value=""><liferay-ui:message key="ALL"/></option>
                                <% if(userDocumentsVerificationStatus!=null){ Iterator<String> iter = userDocumentsVerificationStatus.keySet().iterator(); while(iter.hasNext()){ String key = iter.next(); %>
                                <option  value="<%=userDocumentsVerificationStatus.get(key)%>"><%= userDocumentsVerificationStatus.get(key)%></option>
                                <%	} } %>
                            </select>
                        </div>
                        <div class="col-md-4 pb-2">
                            <label>
                                <liferay-ui:message key="USERDOCUMENTS_CREATEDDATE" />
                            </label>
                            <br />
                            <select id="fromDateOfUseCheck" style="display: none;">
                                <option value="ge">Greater Than Equals</option>
                            </select>
                            <input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.ud.createdDate" searchCondition="fromDateOfUseCheck" />
                        </div>
                        <div class="col-md-4 pb-2">
                            <label>
                                <liferay-ui:message key="TO_DATE" />
                            </label>
                            <select id="toDateOfUseCheck" style="display: none;">
                                <option value="le">Less Than Equals</option>
                            </select>
                            <input type="text" class="toDate search sqlDate" readonly="readonly" name="table.ud.createdDate" searchCondition="toDateOfUseCheck" />
                        </div>
                        <div class="col-md-4 pb-2">
                            <label>
                                <liferay-ui:message key="USERDOCUMENTS_MODIFIEDDATE" />
                            </label>
                            <br />
                            <select id="fromDateOfUseCheck" style="display: none;">
                                <option value="ge">Greater Than Equals</option>
                            </select>
                            <input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.ud.lastModifiedDate" searchCondition="fromDateOfUseCheck" />
                        </div>
                        <div class="col-md-4 pb-2">
                            <label>
                                <liferay-ui:message key="TO_DATE" />
                            </label>
                            <select id="toDateOfUseCheck" style="display: none;">
                                <option value="le">Less Than Equals</option>
                            </select>
                            <input type="text" class="toDate search sqlDate" readonly="readonly" name="table.ud.lastModifiedDate" searchCondition="toDateOfUseCheck" />
                        </div>
                    </div>
                </div>
                <div class="actions alepo-card-footer p-3 mx-2">
                    <button class="search-button" type="button" onclick="doSearch(oTableUserDocuments, 'searchInventoryRepository');""oTableUserDocuments.draw(true);"><i class="fa-solid fa-magnifying-glass btn-icon"></i> <liferay-ui:message key='SEARCH_BUTTON' />
                    </button>
                    <button class="reset-button" type="button" onclick="resetForm('searchInventoryRepository');oTableUserDocuments.draw(true);">
                        <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> 
                        <liferay-ui:message key='RESET' />
                    </button>
                </div>
            </div>
        </form>
    </div>
</div>