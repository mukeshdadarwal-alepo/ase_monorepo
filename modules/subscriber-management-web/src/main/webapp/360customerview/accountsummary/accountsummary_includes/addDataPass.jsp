<jsp:directive.include file="../../../init.jsp"/>

<%
    String recId = (String) request.getParameter("recId");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
    PortletURL addDataPassURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    addDataPassURL.setParameter("subscriberIndex", recId);
    addDataPassURL.setParameter("callMethod", "addDataPass");
    addDataPassURL.setParameter("CMD", "AddDataPass");
    addDataPassURL.setParameter("ENTITY", Subscriber.class.getName());
%>
<%
    SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(new Long(recId));
%>
<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('addDataPass-fm', false, true);
	});
	function onSuccessExecute(data){
		parent.$('#reload-account-summary').click();
	}
</script>

<div class="container-fluid">
   <form id="addDataPass-fm" action="<%=addDataPassURL%>" method="POST">
   	  <input type="hidden" value="<%=subscriber.getSubscriberId()%>" name="subscriberId">
      <alepo-core:div class="row px-4">
         <alepo-core:div class="col-md-6 pb-2" >
            <alepo-core:div class="row">
               <label><alepo-core:message key="ALLOTMENT" /><font color="red">*</font></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <div class="input-group pr-4">
					<div class="input-group-prepend">
						<span class="input-group-text input-group-left">MB</span>
					</div>
					<alepo-core:input id="expireValue" min="1" name="allotment" class="required digit prepend-left ml-0" style="min-width: 85%;"/>
	            </div>
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2" dependson="startDate" id="expiresOn">
            <alepo-core:div class="row">
               <label><alepo-core:message key="EXPIRESON" /><font color="red">*</font></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <input type="text" name="expiresOn" readonly="readonly" value="" class="required dateTime" />
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2">
            <alepo-core:div class="row">
               <label><liferay-ui:message key="PRIORITY" /></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <alepo-core:select name="priority" class="priority">
			   	<option value="1">1</option>
				<option value="2">2</option>
				<option value="3">3</option>
				<option value="4">4</option>
				<option value="5">5</option>
			   </alepo-core:select>
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2" dependson="operationcomment">
            <alepo-core:div class="row">
               <label><alepo-core:message key="COMMENTS"/> <font color="red">*</font></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <textarea name="operationcomment" class="required operationcomment" maxchars="750"></textarea>
            </alepo-core:div>
         </alepo-core:div>
      </alepo-core:div>
      <div class="actions alepo-card-footer mx-2">
        <alepo-core:submit id="add-button" class="submitbutton" languageKey='ADD' iconClass="fa-solid fa-plus btn-icon"/>
		<alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);" iconClass="fa-solid fa-xmark btn-outline-icon"/>
      </div>
   </form>
</div>