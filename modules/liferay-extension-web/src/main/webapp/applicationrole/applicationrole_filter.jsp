<%@page import="com.liferay.portal.kernel.model.Role"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.alepo.se.taglib.util.RoleBasedAccessUtility"%>
<%@page import="com.liferay.portal.kernel.model.User"%>
<%@page import="com.alepo.se.utils.user.UserObjectThreadLocal"%>

<%
	User user = UserObjectThreadLocal.getObject().getUser();
	String roleIDs="(";
	List<Role> roles_ = user.getRoles();
    for (Role role : roles_)
    {
    	roleIDs+=role.getRoleId()+"@";
    }
    
	Map<String, Long> roleMap=RoleBasedAccessUtility.getInstance().getApplicationRoleMap(user.getUserId());
	Iterator<String> iterator= roleMap.keySet().iterator();
	
	while(iterator.hasNext()){
	    String roleNames=iterator.next();
	    Long roleIds=roleMap.get(roleNames);
	    roleIDs+=roleIds+"@";
	}
	roleIDs=roleIDs.substring(0, roleIDs.length()-1);
	roleIDs+=")";
    
	JSONObject json = JSONFactoryUtil.createJSONObject();
	json.put("roleIDs", roleIDs);
	out.print(json.toString());
%>