<%@page import="org.apache.axis.utils.StringUtils"%>
<%@page import="com.liferay.portal.service.UserLocalServiceUtil"%>
<%@page import="com.liferay.portal.model.User"%>
<%@page import="com.alepo.product.ase.model.TTStandardReply"%>
<%@page import="com.alepo.product.ase.model.TTReplyDept"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="java.util.Date"%>
<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.service.persistence.RoleUtil"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.service.UserGroupLocalServiceUtil"%>
<%@page import="com.liferay.portal.model.UserGroup"%>
<%@page import="org.hibernate.criterion.Order"%>
<%@ include file="../init.jsp"%>
<%
    String strutsActionPath = "/ase/ttstandardreply_action";
    actionURL.setParameter("struts_action", strutsActionPath);
    actionURL.setParameter("generatePrimaryKey", "true");
    actionURL.setParameter("ENTITY", TTStandardReply.class.getName());
    actionURL.setParameter("subEntity", TTReplyDept.class.getName());
    actionURL.setParameter("CMD", "createReply");
    actionURL.setParameter("uniqueCheckColumns", "");
    actionURL.setParameter("primaryCheckColumns", "");
    com.liferay.portal.kernel.dao.orm.Order defaultOrder = OrderFactoryUtil.asc("userGroupId");
    DynamicQuery query = DynamicQueryFactoryUtil.forClass(UserGroup.class).addOrder(defaultOrder);
    List<Object> groupList = UserGroupLocalServiceUtil.dynamicQuery(query);
    PortletURL addURL = renderResponse.createRenderURL();
%>

<style type="text/css">
	input[type="text"] {
		width: 145px;
	}	
	
	select {
	 width: 155px;
	}
	
	.multiSelectOptions LABEL {
    text-align: left;
}
</style>
<script>
	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-standardreply-fm', true, true);
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	});

	function doTheseBeforeSubmit(){
		$("#alepo-standardreply-fm").submit();
	}
</script>

<form id="alepo-standardreply-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<input type="hidden" name="<portlet:namespace/>status" id="status"/>
	<input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="title" />
	<input type="hidden" id="replyListIndex" name="<portlet:namespace/>ttStandardReplyIndex" />
	<fieldset>
		
		<table class="taglib-search-iterator" width="90%">
			<tr <%=getDisplay("title")%>>
				<td><span class="title"><label><liferay-ui:message key="TITLE"/><%=getRequiredFont("title")%></label></span></td>
				<td><input type="text" name="<portlet:namespace/>title" size="30" maxchars="56" class="<%=getRequiredClass("title")%>"  ></td>
			</tr>
			<tr <%=getDisplay("status")%>>
				<td><span class="status"><label><liferay-ui:message key="STATUS"/></label></span></td>
				<td>
					<span class="status"><b><liferay-ui:message key="ACTIVE"/></span> &nbsp;
					<input type="radio" id="active" checked="checked">&nbsp;&nbsp;&nbsp;&nbsp;
					<span class="status"><b><liferay-ui:message key="INACTIVE"/></span>&nbsp;
					<input type="radio"  id="offline">	
				</td>
			</tr>
			<tr <%=getDisplay("visibility")%>>
				<td><span class="visibility"><label><liferay-ui:message key="VISIBILITY"/><%=getRequiredFont("visibility")%></label></span></td>
				<td>
					<select name="<portlet:namespace/>visibility" id="visibility">
				        <option value="1"  ><liferay-ui:message key="INTERNAL_NOTES" /></option>
				        <option value="2" ><liferay-ui:message key="EXTERNAL_NOTES"/></option>
				        <option value="0" ><liferay-ui:message key="BOTH"/></option>
					</select>
				</td>
			</tr>
			<tr <%=getDisplay("userGroupIndex")%>>
				<td><span class="userGroupIndex"><label><liferay-ui:message key="DEPARTMENT"/><%=getRequiredFont("userGroupIndex")%></label></span></td>
				<td>
					<select name="<portlet:namespace/>userGroupIndex" id="department" multiple="multiple" class="<%=getRequiredClass("userGroupIndex")%>" <%=getDisabled("userGroupIndex")%>>
						<% if(!groupList.isEmpty()){
						    for(int i=0;i<groupList.size();i++){
						        UserGroup group = (UserGroup)groupList.get(i);
						        %>
						        <option value="<%=group.getUserGroupId()%>" ><%=group.getName()%></option>
						        <%
						            }
						            }
						        %>
					</select>
				</td>
			</tr>
			<tr <%=getDisplay("replyText")%>>
				<td><span class="replyText"><label><liferay-ui:message key="REPLY_TEXT"/><%=getRequiredFont("replyText")%></label></span></td>
				<td><textarea class="<%=getRequiredClass("replyText")%>" <%=getDisabled("replyText")%>  name="<portlet:namespace/>replyText" id="replyText"  style="height:30px" maxchars="6500"></textarea></td>
			</tr>
		</table>
		</br>
		</br>
		<div class="actions">
			<input class="save-button" type="submit"  value="<liferay-ui:message key='SAVE'/>" />
			<input class="reset-button" type="reset" value="<liferay-ui:message key='RESET'/>">	
			<input class="cancel-button" type="button" value="<liferay-ui:message key='CANCEL'/>" onclick="Liferay.Popup.close(this);"/>
		</div>
	</fieldset>
</form>

<script type="text/javascript" >
	var status = '';

	jQuery(document).ready(function(){
		
		if($("#active:checked").length == 1) {
			$("#offline").removeAttr("checked");
			$("#status").val("1");
		}
		if($("#offline:checked").length == 1) {
			$("#active").removeAttr("checked");
			$("#status").val("0");
		}
		
	});

	$("#active").change(function (){
		$("#offline").removeAttr("checked");
		$("#status").val("1");
	});
	$("#offline").change(function (){
		$("#active").removeAttr("checked");
		$("#status").val("0");
	});
	
</script>