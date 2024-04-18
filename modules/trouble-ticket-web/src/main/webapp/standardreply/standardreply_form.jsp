<%@ include file="../init.jsp"%>
<%
    String strutsActionPath = "/ase/ttstandardreply_action";
    actionURL.setParameter("generatePrimaryKey", "true");
    actionURL.setParameter("ENTITY", TTStandardReply.class.getName());
    actionURL.setParameter("subEntity", TTReplyDept.class.getName());
    actionURL.setParameter("CMD", "createReply");
    actionURL.setParameter("uniqueCheckColumns", "");
    actionURL.setParameter("primaryCheckColumns", "");
    com.liferay.portal.kernel.dao.orm.Order defaultOrder = OrderFactoryUtil.asc("userGroupId");
    DynamicQuery query = UserGroupLocalServiceUtil.dynamicQuery().addOrder(defaultOrder);
    List<Object> groupList = UserGroupLocalServiceUtil.dynamicQuery(query);
    PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
%>

<script>
	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-standardreply-fm', true, true);
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	});
	function doTheseBeforeSubmit(){
		$("#alepo-standardreply-fm").submit();
	}
</script>
<div class="card">
	<form id="alepo-standardreply-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
		<input type="hidden" name="<portlet:namespace/>status" value="1" id="status"/>
		<input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="title" />
		<input type="hidden" id="replyListIndex" name="<portlet:namespace/>ttStandardReplyIndex" />
		<h4 class="alepo-card-header generic-text-color"><legend></legend></h4>
		<div class="alepo-card-body">
			<div class="row px-4 taglib-search-iterator">
				<div class="col-md-6 pb-2" <%=getDisplay("title")%>>
					<div class="row"><span class="title"><label><liferay-ui:message key="TITLE"/><%=getRequiredFont("title")%></label></span></div>
					<div class="row"><input type="text" name="<portlet:namespace/>title" size="30" maxchars="56" class="<%=getRequiredClass("title")%>"></div>
				</div>
				<div class="col-md-6 pb-2" <%=getDisplay("status")%>>
					<div class="row"><span class="status"><label><liferay-ui:message key="STATUS"/></label></span></div>
					<div class="row">
						<span class="status"><b><liferay-ui:message key="ACTIVE"/></b></span> &nbsp;
						<input type="radio" id="active" checked="checked"/>&nbsp;&nbsp;&nbsp;&nbsp;
						<span class="status"><b><liferay-ui:message key="INACTIVE"/></b></span>&nbsp;
						<input type="radio"  id="offline"/>		
					</div>
				</div>
				<div class="col-md-6 pb-2" <%=getDisplay("visibility")%>>
					<div class="row"><span class="visibility"><label><liferay-ui:message key="VISIBILITY"/><%=getRequiredFont("visibility")%></label></span></div>
					<div class="row">
						<select name="<portlet:namespace/>visibility" id="visibility">
					        <option value="1"  ><liferay-ui:message key="INTERNAL_NOTES" /></option>
					        <option value="2" ><liferay-ui:message key="EXTERNAL_NOTES"/></option>
					        <option value="0" ><liferay-ui:message key="Both"/></option>
						</select>
					</div>
				</div>
				<div class="col-md-6 pb-2" <%=getDisplay("userGroupIndex")%>>
					<div class="row"><span class="userGroupIndex"><label><liferay-ui:message key="DEPARTMENT"/><%=getRequiredFont("userGroupIndex")%></label></span></div>
					<div class="row">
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
					</div>
				</div>
				<div class="col-md-6 pb-2" <%=getDisplay("forAffiliates")%>>
					<div class="row"><span class="forAffiliates"><label><liferay-ui:message key="STANDARDREPLY_FORAFFILIATES"/><%=getRequiredFont("forAffiliates")%></label></span></div>
					<div class="row">
						<input type="checkbox" name="forAffiliates_checkBox" id="forAffiliates_checkBox" onchange="setHiddenFiledValue('forAffiliates')" class="<%=getRequiredClass("forAffiliates")%>" <%=getDisabled("forAffiliates")%>>
						<input type="hidden" value="false" name="forAffiliates">
					</div>
				</div>
				<div class="col-md-6 pb-2" <%=getDisplay("replyText")%>>
					<div class="row"><span class="replyText"><label><liferay-ui:message key="REPLY_TEXT"/><%=getRequiredFont("replyText")%></label></span></div>
					<div class="row"><textarea class="<%=getRequiredClass("replyText")%>" <%=getDisabled("replyText")%>  name="<portlet:namespace/>replyText" id="replyText" style="height:30px" maxchars="6500"></textarea></div>
				</div>
			</div>
			</br>
			</br>
			<div class="actions alepo-card-footer p-3 mx-2">
				<input class="save-button" type="submit"  value="<liferay-ui:message key='SAVE'/>" />
				<input class="reset-button" type="reset" value="<liferay-ui:message key='RESET'/>" onclick="resetForm('alepo-standardreply-fm');setDefaultValues();" />		
				<input class="cancel-button" type="button" value="<liferay-ui:message key='CANCEL'/>" onclick="Liferay.Popup.close(this);"/>
			</div>
		</div>
	</form>
</div>
<script type="text/javascript" >
 
	function setDefaultValues()
	{
		document.getElementById('active').setAttribute('checked', 'checked');
		$("#status").val("1");
		$("input[name='forAffiliates']").val('false');
	}
	
	$("#active").change(function ()
	{
		$("#offline").removeAttr("checked");
		$("#status").val("1");
	});
	$("#offline").change(function ()
	{
		$("#active").removeAttr("checked");
		$("#status").val("0");
	});
</script>