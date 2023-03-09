<%@page import="org.apache.axis.utils.StringUtils"%>
<%@page import="com.liferay.portal.service.UserLocalServiceUtil"%>
<%@page import="com.liferay.portal.model.User"%>
<%@page import="com.alepo.product.ase.model.TTStandardReply"%>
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
	<%! 
		String strutsActionPath = "/ase/ttstandardreply_action";
		Map<String,String> replyDeptMap = new HashMap<String,String>();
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
</style>
<%
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", TTStandardReply.class.getName());	
	long recId = GetterUtil.getLong(request.getParameter("recId"));
	actionURL.setParameter("CMD", "updateReply");
	
	TTStandardReply replyObj = TTStandardReplyLocalServiceUtil.getTTStandardReply(recId);
	
	DynamicQuery updateDependent = DynamicQueryFactoryUtil.forClass(TTReplyDept.class).add(
            PropertyFactoryUtil.forName("ttStandardReplyIndex").eq(replyObj.getTtStandardReplyIndex()));
    List<Object> ttReplyDeptList = TTReplyDeptLocalServiceUtil.dynamicQuery(updateDependent);
    replyDeptMap.clear();
    if (!ttReplyDeptList.isEmpty())
    {
        for (Object object : ttReplyDeptList)
        {
            TTReplyDept replyDeptObj = (TTReplyDept) object;
            replyDeptMap.put(GetterUtil.getString(replyDeptObj.getUserGroupIndex()+"",""),"selectedIndex");
        }
    }
    
	com.liferay.portal.kernel.dao.orm.Order defaultOrder = OrderFactoryUtil.asc("name");
	DynamicQuery query = DynamicQueryFactoryUtil.forClass(UserGroup.class).addOrder(defaultOrder);
	List<Object> groupList = UserGroupLocalServiceUtil.dynamicQuery(query);
%>


<script>
	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-troubleticketkb-fm', false, true);
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		$('#titleKey').val('<%=replyObj.getTitle()%>');
	});
	
	
	
</script>

<form id="alepo-troubleticketkb-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" onsuccess="onSuccessReplyList">
	<input type="hidden" id="replyListIndex" name="<portlet:namespace/>ttStandardReplyIndex" value="<%=replyObj.getTtStandardReplyIndex() %>" />
	<fieldset>
		<table class="taglib-search-iterator">
			<tr <%=getDisplay("title")%>>
				<td><label><liferay-ui:message key="TITLE"/><%=getRequiredFont("title")%></label></td>
				<td><input type="text"  id= "titleKey" name="<portlet:namespace/>title" size="30" maxchars="56" class="<%=getRequiredClass("title")%>"  value="" ></td>
			</tr>
			<tr <%=getDisplay("status")%>>
				<td><label><liferay-ui:message key="STATUS"/></label></td>
				<td>
					<span class="status"><liferay-ui:message key="ACTIVE"/></span> &nbsp;
					<input type="radio" name="status" value="1" <%if(replyObj.getStatus()==1){%>checked="checked" <%} %>>&nbsp;&nbsp;&nbsp;
					<span class="status"><liferay-ui:message key="INACTIVE"/></span>&nbsp;
					<input type="radio"  name="status" value="0" <%if(replyObj.getStatus()==0){%>checked="checked" <%} %>>
					
				</td>
			</tr>
			<tr <%=getDisplay("visibility")%>>
				<td><label><liferay-ui:message key="VISIBILITY"/><%=getRequiredFont("visibility")%></label></td>
				<td>
					<select name="<portlet:namespace/>visibility" id="visibility">
				        <option value="1"  <%if(replyObj.getVisibility()==1){%> selected="selected" <%} %>><liferay-ui:message key="INTERNAL_NOTES" /></option>
				        <option value="2" <%if(replyObj.getVisibility()==2){%> selected="selected" <%} %>><liferay-ui:message key="EXTERNAL_NOTES"/></option>
				        <option value="0" <%if(replyObj.getVisibility()==0){%> selected="selected" <%} %>><liferay-ui:message key="BOTH"/></option>
					</select>
				</td>
			</tr>
			<tr <%=getDisplay("userGroupIndex")%>>
				<td><label><liferay-ui:message key="DEPARTMENT"/><%=getRequiredFont("userGroupIndex")%></label></td>
				<td>
					<select name="<portlet:namespace/>userGroupIndex" id="department" class="<%=getRequiredClass("userGroupIndex")%>" <%=getDisabled("userGroupIndex")%> multiple="multiple">
						<% if(!groupList.isEmpty()){
						    for(int i=0;i<groupList.size();i++){
						        UserGroup group = (UserGroup)groupList.get(i);
						        %>
						        <option value="<%=group.getUserGroupId()%>" <%if(replyDeptMap.get(group.getUserGroupId()+"")!=null){%> selected="selected" <%} %> ><%=group.getName()%></option>
						        <%
						    }
						}
						%>
					</select>
				</td>
			</tr>
			<tr <%=getDisplay("replyText")%>>
				<td><label><liferay-ui:message key="REPLY_TEXT"/><%=getRequiredFont("replyText")%></label></td>
				<td><textarea class="<%=getRequiredClass("replyText")%>" <%=getDisabled("replyText")%>  style="height:30px" name="<portlet:namespace/>replyText" maxchars="6500"><%=replyObj.getReplyText()%></textarea></td>
			</tr>
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<input class="save-button" type="submit" value="<liferay-ui:message key="UPDATE" />">
			<input class="reset-button" type="reset" value="<liferay-ui:message key='RESET'/>">	
			<input class="cancel-button" type="button" value="<liferay-ui:message key='CANCEL'/>" onclick="Liferay.Popup.close(this);"/>
		</div>
	</fieldset>
</form>

