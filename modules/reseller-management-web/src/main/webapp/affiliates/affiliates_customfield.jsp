















<%@include file="../init.jsp"%>

<%
	Affiliates affiliates = AffiliatesLocalServiceUtil.createAffiliates(/* TODO: FIX PRIMARY KEY*/);
	long recordId = GetterUtil.getLong(request.getParameter("recId"));
	
	actionURL.setParameter("ENTITY", Affiliates.class.getName());	
 	actionURL.setParameter("CMD", "updateAffiliates");	
 	affiliates = AffiliatesLocalServiceUtil.getAffiliates(recordId);
	
%>


<script type="text/javascript">	
	jQuery(document).ready(function() 
	{
		<% 	if(recordId != 0L) {	%>
				var recId = '<%=recordId%>';
				$("#affiliateName").attr('readonly','readonly');
				makeAjaxSubmit('alepo-customfields-fm', false, false);
		<%	} %>
    });
	function Close(){
		location.href='<%=renderURL.toString()%>';
	}
</script>
<fieldset>
	
     <div class="card">
    <form id="alepo-customfields-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
        <input type="hidden" name="<portlet:namespace/>userIndex" value ="<%=affiliates.getUserIndex() %>"/>
        <div class="alepo-card-body">
            <div class="taglib-search-iterator row px-4" width="100%">
                <customfields:customfields entity="Affiliates" recordId="<%=String.valueOf(affiliates.getAffiliateIndex())%>" />
            </div>
            <br/>
            <hr/>
            <br/>
        </div>
        <div class="actions alepo-card-footer p-3 mx-2">
            <input type="hidden" name="<portlet:namespace/>affiliateIndex" value="<%=affiliates.getAffiliateIndex() %>" />
            <input type="hidden" name="<portlet:namespace/>firstName" class="firstName"/>
            <input type="hidden" name="<portlet:namespace/>lastName" class="lastName" />
            <input type="hidden" name="<portlet:namespace/>email" class="email" value="<%=affiliates.getEmail() %>"/>
            <input type="hidden" name="affiliateName" class=""  value ="<%=affiliates.getAffiliateName() %>"/>
            <alepo-core:submit  id="update-button" languageKey="UPDATE"  onclick="return chkFields();" dependson="update"/> 
            <alepo-core:button id="cancel-button" class="back-button" languageKey="CANCEL_BUTTON" onclick="Close()"  />
        </div>
    </form>
</div>
</fieldset>