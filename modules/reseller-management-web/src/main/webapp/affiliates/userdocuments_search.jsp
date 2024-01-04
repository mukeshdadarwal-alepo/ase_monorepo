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
<fieldset>
	<legend><liferay-ui:message key="USERDOCUMENTS_SEARCH"/></legend>
			
	<div class="card">
    <form id="searchAffiliateDocument">
        <div class="alepo-card-body">
            <div class="row px-4 taglib-search-iterator" width="100%">
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <div class="row px-4 taglib-search-iterator" width="100%">
                            <div class="col-md-6 pb-2" align="left">
                                <div class="row">
                                    <label><liferay-ui:message key="USERDOCUMENTS_DOCUMENTTYPE" /></label>
                                    <br />
                                    <select id="documenttypecheck" style="display: none">
                                        <option value="eq">Is</option>
                                    </select>
                                    <select  name="table.ud.documentType" style="width: 150px" class="search" searchCondition="documenttypecheck" onchange="populateDocumentSearch(this)">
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
                                </div>
                            </div>
                            <div class="col-md-6 pb-2">
                                <div class="row">
                                    <label><liferay-ui:message key="USERDOCUMENTS_DOCUMENT" /></label>
                                    <br />
                                    <select id="documentTypeCheck" style="display: none">
                                        <option value="like">Contains</option>
                                    </select>
                                    <select  name="table.ud.document" style="width: 150px" class="search" searchCondition="documentTypeCheck" >
                                        <option value=""><liferay-ui:message key="ALL"/></option>										
                                    </select>
                                </div>
                            </div>
                            <div class="col-md-6 pb-2" style="display:none">
                                <div class="row">
                                    <br />
                                    <select id="documentTypeCheck" style="display: none">
                                        <option value="eq">Equals</option>
                                    </select>
                                    <input type="text" size="20" readonly="readonly" class="search" name="table.ud.isAffiliateDocument"  value="1"/>
                                </div>
                            </div>	
                        </div>
                    </div>
                    <div class="row">
                        <div class="row px-4 taglib-search-iterator" width="100%">
                            <div class="col-md-6 pb-2">
                                <div class="row">
                                    <label><liferay-ui:message key="AFFILIATE_NAME" /></label>
                                    <br />
                                    <select id="userId">
                                        <option value="eq">Is</option>
                                        <option value="sw">StartsWith</option>
                                        <option value="ew">EndsWith</option>
                                        <option value="like">Contains</option>
                                    </select>
                                    <input type="text" size="20" class="search" name="table.u.userid"  searchCondition="userId" />
                                </div>
                            </div>					
                            <div class="col-md-6 pb-2" align="left">
                                <div class="row">
                                    <label><liferay-ui:message key="USERDOCUMENTS_VERIFICATIONSTATUS" /></label>
                                    <br />
                                    <select id="verificationStatusCheck" style="display: none">
                                        <option value="eq">Is</option>
                                    </select>
                                    <select  name="table.ud.verificationStatus" class="search" searchCondition="verificationStatusCheck" style="width: 77px;">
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
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="row" valign="top">
                        <div class="row px-4 taglib-search-iterator">
                            <div class="col-md-6 pb-2">
                                <div class="row">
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
                                </div>
                            </div>
                            <div class="col-md-6 pb-2">
                                <div class="row">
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
                                </div>
                            </div>		
                        </div>
                    </div>
                </div>
            </div>
            <br />
            <hr>
            <br />
        </div>
        <div class="actions alepo-card-footer p-3 mx-2">
            <input class="search-button" TYPE="button" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="oTableAffiliateDocument.draw(true);"/> 
            <input class="reset-button" TYPE="button" 	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchAffiliateDocument');oTableAffiliateDocument.draw(true);"/>
            <input class="hide-search" TYPE="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onClick="toggleSearch('#searchAffiliateDocument','#alepo-userdocument-list');" />	
        </div>
    </form>
</div>
</fieldset>					