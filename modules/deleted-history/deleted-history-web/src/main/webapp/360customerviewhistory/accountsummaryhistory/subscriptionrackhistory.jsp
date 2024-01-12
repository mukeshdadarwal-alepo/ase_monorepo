
<%@page import="org.apache.commons.lang.StringUtils"%><%@ include file="../../init.jsp"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%	
	String recId = request.getParameter("recId");
	System.out.println("rec id on radius attributes show jsp is:"+recId);
	String userNasAttributes= null; String groupsNasAttributes = null; long productIndex = 0;
	UsersHistory usersHistoryObject = null;
	DynamicQuery userHistoryQuery = DynamicQueryFactoryUtil.forClass(UsersHistory.class).add(
	        PropertyFactoryUtil.forName("primaryKey.userIndex").eq(Long.parseLong(recId)));
	List<UsersHistory> usersHistoryObjecthistoryList = (List)UsersHistoryLocalServiceUtil.dynamicQuery(userHistoryQuery);
	for (Object object : usersHistoryObjecthistoryList) {
	     usersHistoryObject = (UsersHistory) object;
	}
	if(null!=recId){
		userNasAttributes = usersHistoryObject.getNasattributes();
		productIndex = usersHistoryObject.getProductIndex();
	}
	long groupIndex = AutoRegAccountsLocalServiceUtil.getAutoRegAccounts(productIndex).getGroupIndex();
	groupsNasAttributes = GroupsLocalServiceUtil.getGroups(groupIndex).getNasAttributes();
	//System.out.println("groupsNasAttributes:"+groupsNasAttributes);
	
	actionURL.setParameter("struts_action", "/ase/customerview_action");
	actionURL.setParameter("CMD", "changeProfile");
	actionURL.setParameter("ENTITY", Users.class.getName());
%>
<%!
	public String drawTable(String str){
		String arr[] = str.split("\\,",-1);
		String result = "";
	    for(String row : arr){
   	      	String col[] = row.split("=");
           	result = result+"<tr>";
           	result = result+"<td>";
           	result = result+col[0];
           	result = result+"</td>";
           	result = result+"<td>";
           	result = result+col[1];
           	result = result+"</td>";
          	 result = result+"</tr>";
      		}
       return result;
       }
 %>
 <script type="text/javascript">
	jQuery(document).ready(function() {		
		makeAjaxSubmit('extendRadiusAttributes-fm', false, true);
	});
</script>
<fieldset>	
	<table class="taglib-search-iterator" width="100%">
		<tr>
			<td><label><liferay-ui:message key="User Level Attributes"/></label></td>
			<td><input type="hidden" name="<portlet:namespace/>userIndex" value="<%=recId%>" />
				<textarea name="<portlet:namespace/>nasattributes"  readonly="readonly" style="width: 200px; height: 78px;"
				class="<%=getRequiredClass("nasattributes")%>" <%=getDisabled("nasattributes")%>><%=userNasAttributes%></textarea>
			</td> 
		</tr>
		<tr>
			<td><label><liferay-ui:message key="Group Level Attributes"/></label></td> 
			<td><textarea readonly="readonly"  style="width: 200px; height: 78px;"><%=groupsNasAttributes%></textarea>
			</td>
		</tr>
		<tr>
			<td><label><liferay-ui:message key="Comments"/></label></td>
			<td><textarea name="<portlet:namespace/>operationcomment" style="width: 200px; height: 78px;"
				class="<%=getRequiredClass("operationcomment")%>" <%=getDisabled("operationcomment")%>></textarea>
			</td>
		</tr>
	</table>
</fieldset>	
