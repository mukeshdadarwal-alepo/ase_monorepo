<jsp:directive.include file="../../../init.jsp"/>
<%@page import="com.alepo.se.administrator.conf.ConfUtil"%>

<%
    String recId = request.getParameter("recId");
    PortletURL updateTaxExemptionCodeURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    updateTaxExemptionCodeURL.setParameter("subscriberIndex", recId);
    updateTaxExemptionCodeURL.setParameter("CMD", "UpdateAccountInformation");
    updateTaxExemptionCodeURL.setParameter("ENTITY", SubscriberDetail.class.getName());
    
    SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.valueOf(recId));

    Map<String, String> taxExemptionCodesMap = ConfUtil.getInstance().getConfiguration("admin","","TaxExemptionCodesForSubscriber");
%>
<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('updateTaxExemptionCode-fm', false, true);
	});
	function onSuccessExecute(data){
	    parent.$('#reload-account-summary').click();
	}
</script>

<div class="container-fluid">
   <form id="updateTaxExemptionCode-fm" action="<%=updateTaxExemptionCodeURL%>" method="POST">
      <alepo-core:div class="row px-4">
         <alepo-core:div class="col-md-6 pb-2" id="taxExemptionCode">
            <alepo-core:div class="row">
               <label><alepo-core:message key="TAX_EXEMPTION_CODE"/></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <alepo-core:select name="taxExemptionCode">
            		<option value="00" <%= subscriberDetail.getTaxExemptionCode() != null && subscriberDetail.getTaxExemptionCode().equals("00") ? "selected" : "" %>><alepo-core:message key="NO_EXEMPTION"/></option>
            			<% if(taxExemptionCodesMap != null) {
                		   for(Map.Entry<String, String> entry : taxExemptionCodesMap.entrySet()) {
                   		   String key = entry.getKey();
                    			if(!key.equals("00")) { %>
                        	   <option value="<%=key%>" <%= subscriberDetail.getTaxExemptionCode() != null && subscriberDetail.getTaxExemptionCode().equals(key) ? "selected" : "" %>><%= entry.getValue() %></option>
                    			<%}
                			}
            			}%>
        			</alepo-core:select>
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2">
            <alepo-core:div class="row">
               <label><alepo-core:message key="COMMENTS"/> <font color="red">*</font></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <textarea name="operationcomment" class="required operationcomment" maxlength="750"></textarea>
            </alepo-core:div>
         </alepo-core:div>
      </alepo-core:div>
      <div class="actions alepo-card-footer mx-2">
         <alepo-core:submit id="update-button" class="submit" languageKey='UPDATE' iconClass="fa-solid fa-floppy-disk btn-icon"/>
		 <alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);" iconClass="fa-solid fa-xmark btn-outline-icon"/>
      </div>
   </form>
</div>