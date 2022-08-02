<%@page import="java.net.URLDecoder"%>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>
<%@page import="com.liferay.portal.kernel.model.User"%>
<%@page import="com.liferay.portal.kernel.service.UserLocalServiceUtil"%>
<%@page import="com.alepo.se.administrator.service.persistence.DataTableViewPreferencesPK"%>
<%@page import="com.alepo.se.administrator.service.DataTableViewPreferencesLocalServiceUtil"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.portal.kernel.util.ParamUtil"%>
<%@page import="com.alepo.se.administrator.model.DataTableViewPreferences"%>
<%@page import="com.liferay.portal.util.PortalUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%
try{
	long userId = ParamUtil.getLong(request,"userid",0L);
	User userObj = UserLocalServiceUtil.getUser(userId);
	JSONObject json = JSONFactoryUtil.createJSONObject();
	
	String CMD = ParamUtil.getString(request,"CMD",StringPool.BLANK);
	long plid = ParamUtil.getLong(request,"plid",0L);
	String tableId = ParamUtil.getString(request,"tableId",StringPool.BLANK);
	if(plid !=0 && userObj!=null){
		if(CMD.equalsIgnoreCase("save")){		
			String hiddenColumns = URLDecoder.decode( ParamUtil.getString(request,"hiddenColumns",StringPool.BLANK));
			String searchColumns = URLDecoder.decode( ParamUtil.getString(request,"searchColumns",StringPool.BLANK));
			String columnOrder = ParamUtil.getString(request,"columnOrder",StringPool.BLANK);
			try{
				DataTableViewPreferences currentPreference = DataTableViewPreferencesLocalServiceUtil.getDataTableViewPreferences(new DataTableViewPreferencesPK(plid,userObj.getUserId(),tableId));
				currentPreference.setHiddenColumns(hiddenColumns);
				currentPreference.setSearchColumns(searchColumns);
				currentPreference.setColumnOrder(columnOrder);
				DataTableViewPreferencesLocalServiceUtil.updateDataTableViewPreferences(currentPreference);
			}catch(Exception ex){
				DataTableViewPreferences currentPreference = DataTableViewPreferencesLocalServiceUtil.createDataTableViewPreferences(new DataTableViewPreferencesPK(plid,userObj.getUserId(),tableId));
				currentPreference.setHiddenColumns(hiddenColumns);
				currentPreference.setSearchColumns(searchColumns);
				currentPreference.setColumnOrder(columnOrder);
				DataTableViewPreferencesLocalServiceUtil.addDataTableViewPreferences(currentPreference);
			}
			json.put("statusCode","0");
			json.put("statusText","Preferences saved successfully. Please Reload.");		
		}else if(CMD.equalsIgnoreCase("clear")){
			try{
				DataTableViewPreferences currentPreference = DataTableViewPreferencesLocalServiceUtil.getDataTableViewPreferences(new DataTableViewPreferencesPK(plid,userObj.getUserId(),tableId));
				DataTableViewPreferencesLocalServiceUtil.deleteDataTableViewPreferences(currentPreference);
			}catch(Exception ex){
			
			}
			json.put("statusCode","0");
			json.put("statusText","Preferences deleted successfully, Reload page to reflect changes");
			
		}else{
			DataTableViewPreferences currentPreference = DataTableViewPreferencesLocalServiceUtil.getDataTableViewPreferences(new DataTableViewPreferencesPK(plid,userObj.getUserId(),tableId));
			json.put("statusCode","0");
			json.put("statusText","Preferences loaded successfully");
			json.put("entity", JSONFactoryUtil.createJSONObject(currentPreference));
		}
	}else{
		json.put("statusCode","9999");
		json.put("statusText","Invalid request");		
	}
	out.print(json);
}catch(Exception ex){
	
}
%>