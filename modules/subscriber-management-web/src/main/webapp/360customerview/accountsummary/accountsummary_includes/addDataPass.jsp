<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../../../init.jsp"/>
<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>
<jsp:directive.page import="com.alepo.product.ase.model.Subscriber"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.SubscriberDetail"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>
<jsp:directive.page import="com.alepo.product.ase.model.DiscountPolicies"/>
<jsp:directive.page import="com.alepo.product.ase.service.DiscountPoliciesLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>

	

<%
    String recId = (String) request.getParameter("recId");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
    PortletURL addDataPassURL = renderResponse.createActionURL();
    addDataPassURL.setParameter("subscriberIndex", recId);
    addDataPassURL.setParameter("struts_action", "/ase/customerview_action");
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
			$('#reload-account-summary').click();
	}
</script>
<form id="addDataPass-fm" action="<%=addDataPassURL%>" method="POST">
	<fieldset>
		<table class="taglib-search-iterator" width="100%">
		<alepo-core:td><input type="hidden" value="<%=subscriber.getSubscriberId()%>" name="subscriberId"></alepo-core:td>
		 	<alepo-core:tr>
                <alepo-core:td>
                    <label>
                        <alepo-core:message key="ALLOTMENT" /><span style="color: red">*</span>
                    </label>
                </alepo-core:td>
                <alepo-core:td nowrap="nowrap">
                    <alepo-core:input  id="expireValue" min="1" name="allotment" class="required digit" /> (in MB)
                </alepo-core:td>
            </alepo-core:tr>
			<alepo-core:tr dependson="startDate" class="cDisplay" id="expiresOn">
				<alepo-core:td >
					<label>
						<alepo-core:message key="EXPIRESON"/><span style="color: red">*</span>
					</label>
				</alepo-core:td>
				<alepo-core:td ><input type="text" name="expiresOn"  readonly="readonly" value="" class="required dateTime"  /></alepo-core:td>
			</alepo-core:tr>
			 <alepo-core:tr>
                <alepo-core:td>
                    <label>
                        <liferay-ui:message key="PRIORITY" />
                    </label>
                </alepo-core:td>
                <alepo-core:td>
                    <alepo-core:select name="priority" class="priority alepo-customtag-element">
                        <option value="1">1</option>
                        <option value="2">2</option>
                        <option value="3">3</option>
                        <option value="4">4</option>
                        <option value="5">5</option>
                    </alepo-core:select>
                </alepo-core:td>
            </alepo-core:tr>
			<alepo-core:tr dependson="operationcomment" >
				<alepo-core:td><label><alepo-core:message key="Comments"/> <font color="red">*</font></label> </alepo-core:td>
				<alepo-core:td>
				<textarea name="operationcomment"  	class="required operationcomment" maxchars="750"></textarea>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<alepo-core:submit id="add-button" class="submitbutton" languageKey='ADD'/>
			<alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/> 
		</div>
	</fieldset>
</form>
