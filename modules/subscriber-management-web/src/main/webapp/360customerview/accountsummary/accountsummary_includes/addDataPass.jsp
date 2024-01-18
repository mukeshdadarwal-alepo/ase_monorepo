
<jsp:directive.include file="../../../init.jsp"/>










	

<%
    String recId = (String) request.getParameter("recId");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
    PortletURL addDataPassURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    addDataPassURL.setParameter("subscriberIndex", recId);
    addDataPassURL.setParameter("mvcPath", "/360customerview/view.jsp");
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
<alepo-core:div class="card">
<form id="addDataPass-fm" action="<%=addDataPassURL%>" method="POST">
		<alepo-core:div class="card-body">
			<alepo-core:div class="row px-4 taglib-search-iterator">
			    <alepo-core:div>
			        <input type="hidden" value="<%=subscriber.getSubscriberId()%>" name="subscriberId">
			    </alepo-core:div>
			    <alepo-core:div class="col-md-6 pb-2">
			        <alepo-core:div class="row">
			            <label>
			                <alepo-core:message key="ALLOTMENT" /><span>*</span>
			            </label>
			        </alepo-core:div>
			        <alepo-core:div class="row" nowrap="nowrap">
			            <alepo-core:input id="expireValue" min="1" name="allotment" class="required digit" /> (in MB)
			        </alepo-core:div>
			    </alepo-core:div>
			    
			    <alepo-core:div class="col-md-6 pb-2 cDisplay" dependson="startDate" id="expiresOn">
			        <alepo-core:div class="row">
			            <label>
			                <alepo-core:message key="EXPIRESON"/><span>*</span>
			            </label>
			        </alepo-core:div>
			        <alepo-core:div class="row">
			            <input type="text" name="expiresOn" readonly="readonly" value="" class="required dateTime" />
			        </alepo-core:div>
			    </alepo-core:div>
			    
			    <alepo-core:div class="col-md-6 pb-2">
			        <alepo-core:div class="row">
			            <label>
			                <liferay-ui:message key="PRIORITY" />
			            </label>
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
			            <label><alepo-core:message key="Comments"/> <font color="red">*</font></label>
			        </alepo-core:div>
			        <alepo-core:div class="row">
			            <textarea name="operationcomment" class="required operationcomment" maxchars="750"></textarea>
			        </alepo-core:div>
			    </alepo-core:div>
			</alepo-core:div>
					
			</alepo-core:div>
	<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
		<alepo-core:submit id="add-button" class="submitbutton" languageKey='ADD'/>
		<alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/> 
	</alepo-core:div>

</form>
</alepo-core:div>