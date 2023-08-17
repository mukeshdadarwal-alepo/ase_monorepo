<%@page import="com.alepo.se.taglib.util.FetchRoles"%>
<%@page import="java.util.concurrent.ConcurrentHashMap"%>
<%@page import="com.alepo.se.taglib.util.PortletMapClass"%>
<%!
	PortletMapClass portletMapClass = null;
    Map<Long, String> roleMap = new ConcurrentHashMap<Long, String>();%>
<%
    String star = "<font color=\"red\">*</font>";
    String req = " class=\"required\" ";
    if (request.getSession().getAttribute("filterKey") == null)
    {
        Map searchMap = new HashMap();
        searchMap.put("customerId", new ArrayList());
        searchMap.put("recId", new ArrayList());
        request.getSession().setAttribute("filterKey", searchMap);
    }
    Map search = (Map) request.getSession().getAttribute("filterKey");
    if (search.get("customerId") == null)
    {
        search.put("customerId", new ArrayList());
    }
    if (search.get("recId") == null)
    {
        search.put("recId", new ArrayList());
    }
    String sourcePage =  ParamUtil.getString(request, "sourcePage","");
	String portletResource = ParamUtil.getString(request, "portletResource","");
	
    String portletNameVar = portletResource;
	if(!"op-permission".equalsIgnoreCase(sourcePage)){
	    portletNameVar = portletResource + "5231";
	}
	portletMapClass = FetchRoles.getPortletMapClass(portletNameVar, request, user);
	roleMap = portletMapClass.getRoleMap();
    
%>

<%!public boolean isShowable(String fldName)
    {
        if (getDisplay(fldName).contains("none"))
            return false;
        else
            return true;
    }


    public String getDisplay(String fldName)
    {
        fldName += "display";
        Map<String, String> portletFieldAttrMap = portletMapClass.getPortletFieldAttrMap();
        if (portletFieldAttrMap.get(fldName) != null && !portletFieldAttrMap.get(fldName).equals(""))
            return portletFieldAttrMap.get(fldName);
        else
            return "";
    }


    public String getDisabled(String fldName)
    {
        fldName += "disabled";
        Map<String, String> portletFieldAttrMap = portletMapClass.getPortletFieldAttrMap();
        if (portletFieldAttrMap.get(fldName) != null && !portletFieldAttrMap.get(fldName).equals(""))
            return portletFieldAttrMap.get(fldName);
        else
            return "";
    }


    public String getReadonly(String fldName)
    {
        fldName += "readonly";
        Map<String, String> portletFieldAttrMap = portletMapClass.getPortletFieldAttrMap();
        if (portletFieldAttrMap.get(fldName) != null && !portletFieldAttrMap.get(fldName).equals(""))
            return portletFieldAttrMap.get(fldName);
        else
            return "";
    }


    public String getRequiredClass(String fldName)
    {
        Map<String, String> portletFieldMandatoryMap = portletMapClass.getPortletFieldMandatoryMap();
        if (portletFieldMandatoryMap.get(fldName) != null && !portletFieldMandatoryMap.get(fldName).equals(""))
            return "required";
        else
            return "";
    }


    public String getRequiredFont(String fldName)
    {
        Map<String, String> portletFieldMandatoryMap = portletMapClass.getPortletFieldMandatoryMap();
        if (portletFieldMandatoryMap.get(fldName) != null && !portletFieldMandatoryMap.get(fldName).equals(""))
            return "<font color=\"red\">*</font>";
        else
            return "";
    }%>


