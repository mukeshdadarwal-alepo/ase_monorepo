<%@ include file="../init.jsp" %>
<%
	
	
	String userIndex = request.getParameter("recId");	
	
	
	Map<String,String> userDocumentsDocNames = ConfUtil.getConfiguration("admin","","AffiliateDocumentNames");	
	Map<String,String> userDocumentsDocTypes = ConfUtil.getConfiguration("admin","","AffiliateDocumentTypes");	
	Map<String,String> userDocumentsVerificationStatus = ConfUtil.getConfiguration("admin","","UserDocuments_VerificationStatus");	
%>
<script type="text/javascript">

function populateDocumentSearch(field){
	var val = $(field).val();
	var attrVal = $("option[value="+val+"]",$(field)).attr("systemKey");
	$("[name=table.ud.document] option",$("#searchAffiliateDocument")).each(function() {
	    $(this).remove();
	});
	$("[name=table.ud.document]",$("#searchAffiliateDocument")).append('<option value=""><liferay-ui:message key="ALL"/></option>');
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
							$("[name=table.ud.document]",$("#searchAffiliateDocument")).append("<option value=<%=value%>><%=value%></option>");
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
		$("[name=table.u.userid]").attr('readonly', true);
	}
	else
	{
		$("[name=table.u.userid]").attr('readonly', false);
	}	
});
</script>
<form id="searchAffiliateDocument" class="searchForm">			
	<div class="accordion" id="alepo-search-accordion-searchAffiliateDocument-Acc-searchtab">    
	   <div class="card">
	   		<div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color collapsed" data-toggle="collapse" data-target="#collapse-searchAffiliateDocument-Acc-searchtab" aria-expanded="false">
				<a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapse-searchAffiliateDocument-Acc-searchtab" aria-expanded="false">
				<liferay-ui:message key="USERDOCUMENTS_SEARCH"/>
				</a>
			</div>
			<div id="collapse-searchAffiliateDocument-Acc-searchtab" class="collapse" data-parent="#alepo-search-accordion-searchAffiliateDocument-Acc-searchtab" style="">
            <div class="card-body">
            <alepo-core:div class="taglib-search-iterator" >
            	<alepo-core:div class="row px-4 ">
                            <alepo-core:div class="col-md-4 pb-2 px-4" >
                                <alepo-core:div class="row">
                                    <label><liferay-ui:message key="USERDOCUMENTS_DOCUMENTTYPE" /></label>
                                    <br />
                                    <select id="documenttypecheck" style="display: none">
                                        <option value="eq">Is</option>
                                    </select>
                                    <select  name="table.ud.documentType"  class="search" searchCondition="documenttypecheck" onchange="populateDocumentSearch(this)">
                                        <option value=""><liferay-ui:message key="ALL"/></option>
                                        <%
                                        if(userDocumentsDocTypes!=null){
                                            Iterator<String> iter = userDocumentsDocTypes.keySet().iterator();
                                            while(iter.hasNext()){
                                                String key = iter.next();
                                        %>
                                            <option systemKey="<%=key %>" value="<%=userDocumentsDocTypes.get(key)%>"><%= userDocumentsDocTypes.get(key)%></option>
                                        <%	}
                                        }
                                        %>
                                    </select>
                                </alepo-core:div>
                            </alepo-core:div>
                            <alepo-core:div class="col-md-4 pb-2  px-4">
                                <alepo-core:div class="row">
                                    <label><liferay-ui:message key="USERDOCUMENTS_DOCUMENT" /></label>
                                    <br />
                                    <select id="documentTypeCheck" style="display: none">
                                        <option value="like">Contains</option>
                                    </select>
                                    <select  name="table.ud.document"  class="search" searchCondition="documentTypeCheck" >
                                        <option value=""><liferay-ui:message key="ALL"/></option>										
                                    </select>
                                </alepo-core:div>
                            </alepo-core:div>
                            <alepo-core:div class="col-md-4 pb-2 px-4" style="display:none">
                                <alepo-core:div class="row">
                                    <br />
                                    <select id="documentTypeCheck" style="display: none">
                                        <option value="eq">Equals</option>
                                    </select>
                                    <input type="text" size="20" readonly="readonly" class="search" name="table.ud.isAffiliateDocument"  value="1"/>
                                </alepo-core:div>
                            </alepo-core:div>	
                            <alepo-core:div class="col-md-4 pb-2  px-4">
                            	<label><liferay-ui:message key="AFFILIATE_NAME" /></label>	
                                <alepo-core:div class="row">
                                	<alepo-core:div class="row input-group">
										<alepo-core:div class="input-group-prepend" style="padding-left: 1em;">
											<select id="userId" class="customer-search-input-group" >
                                        <option value="eq">Is</option>
                                        <option value="sw">StartsWith</option>
                                        <option value="ew">EndsWith</option>
                                        <option value="like">Contains</option>
                                    </select>
                                    <input type="text" size="20" class="search" name="table.u.userid"  searchCondition="userId" />	
										</alepo-core:div>
									</alepo-core:div>				
                                </alepo-core:div>
                            </alepo-core:div>					
                            <alepo-core:div class="col-md-4 pb-2 px-4" >
                                <alepo-core:div class="row">
                                    <label><liferay-ui:message key="USERDOCUMENTS_VERIFICATIONSTATUS" /></label>
                                    <br />
                                    <select id="verificationStatusCheck" style="display: none">
                                        <option value="eq">Is</option>
                                    </select>
                                    <select  name="table.ud.verificationStatus" class="search" searchCondition="verificationStatusCheck" >
                                        <option value=""><liferay-ui:message key="ALL"/></option>
                                        <%
                                        if(userDocumentsVerificationStatus!=null){
                                            Iterator<String> iter = userDocumentsVerificationStatus.keySet().iterator();
                                            while(iter.hasNext()){
                                                String key = iter.next();
                                        %>
                                            <option  value="<%=userDocumentsVerificationStatus.get(key)%>"><%= userDocumentsVerificationStatus.get(key)%></option>
                                        <%	}
                                        }
                                        %>
                                    </select>
                                </alepo-core:div>
                            </alepo-core:div>
                            <alepo-core:div class="col-md-4 pb-2 px-4">
                                <alepo-core:div class="row">
                                    <label><liferay-ui:message key="USERDOCUMENTS_CREATEDDATE"/></label>
                                    <br/>
                                    <select id="fromDateOfUseCheck" style="display: none;">
                                        <option value="ge" selected="selected">Greater Than Equals</option>
                                    </select>
                                    <input type="text" class="fromDate search sqlDate" 	readonly="readonly" name="table.ud.createdDate" searchCondition="fromDateOfUseCheck" >
                                    <label><liferay-ui:message key="TO_DATE" /></label>
                                    <select id="toDateOfUseCheck" style="display: none;">
                                        <option value="le" selected="selected">Less Than Equals</option>
                                    </select>
                                    <input type="text" class="toDate search sqlDate" readonly="readonly" name="table.ud.createdDate" searchCondition="toDateOfUseCheck" >
                                </alepo-core:div>
                            </alepo-core:div>
                            <alepo-core:div class="col-md-4 pb-2 px-4">
                                <alepo-core:div class="row">
                                    <label><liferay-ui:message key="USERDOCUMENTS_MODIFIEDDATE"/></label>
                                    <br/>
                                    <select id="fromDateOfUseCheck" style="display: none;">
                                        <option value="ge" selected="selected">Greater Than Equals</option>
                                    </select>
                                    <input type="text" class="fromDate search sqlDate" 	readonly="readonly" name="table.ud.lastModifiedDate" searchCondition="fromDateOfUseCheck" >
                                    <label><liferay-ui:message key="TO_DATE" /></label>
                                    <select id="toDateOfUseCheck" style="display: none;">
                                        <option value="le" selected="selected">Less Than Equals</option>
                                    </select>
                                    <input type="text" class="toDate search sqlDate" readonly="readonly" name="table.ud.lastModifiedDate" searchCondition="toDateOfUseCheck" >
                                </alepo-core:div>
                            </alepo-core:div>		
            		</alepo-core:div>
       			</alepo-core:div>
		        <alepo-core:div class="actions alepo-card-footer p-3 mx-2">
                    <button class="search-button" type="button" onclick="oTableAffiliateDocument.draw(true);"><i class="fa-solid fa-magnifying-glass btn-icon"></i><liferay-ui:message key="SEARCH_BUTTON"/>
                    </button>
                    <button class="reset-button" type="button" onclick="resetForm('searchAffiliateDocument');oTableAffiliateDocument.draw(true);"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/>
                    </button>
		        </alepo-core:div>
		         </div>
        	</div>
		</div>
	</div>
</form>
