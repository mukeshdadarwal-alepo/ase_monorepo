
<%@page import="com.alepo.se.utils.AseInfoLogger"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.service.UserLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.model.User" %>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="java.util.List"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.liferay.portal.kernel.util.PortalUtil"%>
<%@page import="com.liferay.portal.kernel.model.UserGroup"%>
<%@page import="com.liferay.portal.kernel.service.UserGroupLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.model.Group"%>
<%@page import="com.liferay.portal.kernel.service.UserServiceUtil"%>
<%@page import="com.liferay.portal.liveusers.LiveUsers"%>
<%@page import="com.liferay.portal.kernel.service.GroupLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>

<%
final Log logger = AseInfoLogger.getLogger();
	try 
	{
	long companyId=0l;
	long groupId=0l;
	List<Long> userids=new ArrayList<Long>();
		logger.info("Admin Association Starts: ");
		
	            List<User> listUsers =UserLocalServiceUtil.getUsers(0,UserLocalServiceUtil.getUsersCount());
	            
	            logger.info("listUsers size: " + listUsers.size());
                    for(User userInDatabase:listUsers){
                    	if(!userInDatabase.getScreenName().equalsIgnoreCase("master")){
							logger.info("Updating community for [" + userInDatabase.getScreenName()+"("+userInDatabase.getUserId()+")]");
							userids.add(userInDatabase.getUserId());
							try 
							{
							companyId=userInDatabase.getCompanyId();
							
							}
							catch (Exception t) 
							{
							}
						}
					}
	            
		
		long[] addUserIds = new long[userids.size()];
		int i=0;
		for(Long userIndex:userids){
		addUserIds[i++]=userIndex;
		}
		DynamicQuery queryGroup = DynamicQueryFactoryUtil.forClass(Group.class).add(PropertyFactoryUtil.forName("name").eq("admin"));
		List<Group> listGroup = (List)GroupLocalServiceUtil.dynamicQuery(queryGroup);
		if(listGroup.size()>0){
			groupId=listGroup.get(0).getGroupId();
		}
		
		logger.info("companyId=" + companyId+",groupId="+groupId);
		UserServiceUtil.addGroupUsers(groupId, addUserIds);

		LiveUsers.joinGroup(companyId, groupId, addUserIds);
			
	}
	catch (Exception t) 
	{
		t.printStackTrace();
		PortalUtil.sendError(t, request, response);
	}
	JSONObject json = JSONFactoryUtil.createJSONObject();
	json.put("result" , "Successfully Updated all Operators");
	out.print(json.toString());
%>