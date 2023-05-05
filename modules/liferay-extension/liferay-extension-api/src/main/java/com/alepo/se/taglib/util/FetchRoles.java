/*
 * Alepo Copyright
 */
package com.alepo.se.taglib.util;

import com.alepo.se.extension.model.PortletFieldsPermission;
import com.alepo.se.extension.model.PortletFieldsTable;
import com.alepo.se.extension.service.PortletFieldsPermissionLocalServiceUtil;
import com.alepo.se.extension.service.PortletFieldsTableLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.UserGroupRole;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.UserGroupRoleLocalServiceUtil;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;


/**
 * The class FetchRoles is used to fetch roles depending on the input parameters.
 */
public class FetchRoles
{

    private static Log _logger = LogFactoryUtil.getLog(FetchRoles.class);


    /**
     * Returns the portlet map class based on plan, http servlet request and user.
     * 
     * @param plns1 the plns1
     * @param request the request
     * @param user the user
     * @return the portlet map class
     * @throws Exception the exception
     */
    public static PortletMapClass getPortletMapClass(String portletNameSpace, HttpServletRequest request, User user) throws Exception
    {
        HttpSession session = request.getSession();
        String nameSpacePortletMap = "PortletMapClass" + portletNameSpace;
        _logger.info("Getting portlet fields data for portlet : " + portletNameSpace + " in key " + nameSpacePortletMap);
        if (session.getAttribute(nameSpacePortletMap) == null)
        {
            PortletMapClass portletMapClass = getPortletMapClass(portletNameSpace, request, user, true);
            session.setAttribute(nameSpacePortletMap, portletMapClass);
            return portletMapClass;
        }
        else
        {
            return (PortletMapClass) session.getAttribute(nameSpacePortletMap);
        }
    }


    /**
     * Returns the portlet map class based on plan, http servlet request, user and from
     * edit permission page.
     * 
     * @param portletNameSpace the plns1
     * @param request the request
     * @param user the user
     * @param fromEditPermissionPage the from edit permission page
     * @return the portlet map class
     * @throws Exception the exception
     */
    @SuppressWarnings("unchecked")
    public static PortletMapClass getPortletMapClass(String portletNameSpace, HttpServletRequest request, User user, boolean fromEditPermissionPage)
            throws Exception
    {
        Map<String, PortletMapClass> portletMapClassMap = new ConcurrentSkipListMap<String, PortletMapClass>(String.CASE_INSENSITIVE_ORDER);
        Map<String, String> portletFieldMap = new ConcurrentSkipListMap<String, String>(String.CASE_INSENSITIVE_ORDER);
        Map<String, Map<String, String>> roleTempMap = new ConcurrentSkipListMap<String, Map<String, String>>(String.CASE_INSENSITIVE_ORDER);
        Map<String, String> portletFieldAttrMap1 = new ConcurrentSkipListMap<String, String>(String.CASE_INSENSITIVE_ORDER);
        Map<String, String> portletFieldAttrMap = new ConcurrentSkipListMap<String, String>(String.CASE_INSENSITIVE_ORDER);
        Map<String, String> portletFieldMandatoryMap = new ConcurrentSkipListMap<String, String>(String.CASE_INSENSITIVE_ORDER);
        Map<Long, String> roleMap = new ConcurrentHashMap<Long, String>();
        // String portletNameVar = portletNameSpace.substring(1, portletNameSpace.length()
        // - 1);
        String portletNameVar = portletNameSpace;
        PortletMapClass portletMapClass = null;
        HttpSession session = null;
        if (fromEditPermissionPage)
        {
            session = request.getSession();
            if (session.getAttribute("portletMapClassMap") != null)
            {
                portletMapClassMap = (Map<String, PortletMapClass>) session.getAttribute("portletMapClassMap");
            }
        }
        if (portletMapClassMap.containsKey(portletNameSpace))
        {
            return portletMapClassMap.get(portletNameSpace);
        }
        else
        {
            portletMapClass = new PortletMapClass();
            List<PortletFieldsTable> listPortletFieldsTableInit = PortletFieldsTableLocalServiceUtil.getByPortletName(portletNameVar);
            int fieldSize = listPortletFieldsTableInit.size();
            if (0 < fieldSize)
            {
                Iterator<PortletFieldsTable> pdlitr = listPortletFieldsTableInit.iterator();
                while (pdlitr.hasNext())
                {
                    PortletFieldsTable pd = (PortletFieldsTable) pdlitr.next();
                    String controllName = pd.getControllName().contains("_") ? pd.getControllName().split("_")[1] : pd.getControllName();
                    portletFieldMap.put(String.valueOf(pd.getId()), controllName);
                    boolean flag = false;
                    if (pd.getMandatory() || pd.getSystemMandatory())
                        flag = true;
                    portletFieldMandatoryMap.put(controllName, (flag) ? " class=\"required\" " : "");
                }
            }
            roleMap = RoleBasedAccessUtility.getInstance().getRoleMap();
            Map<String, String> liferayRoleNameMap = RoleBasedAccessUtility.getInstance().getLiferayRolesMap();
            List<Long> assignedRoles = new ArrayList<Long>();
            boolean perbool = false;
            List<UserGroupRole> roles = UserGroupRoleLocalServiceUtil.getUserGroupRoles(user.getUserId());
            for (UserGroupRole role : roles)
            {
                String roleName = role.getRole().getName();
                if (!roleMap.containsKey(role.getRoleId()))
                {
                }
                if (!roleMap.containsKey(role.getRoleId()) || liferayRoleNameMap.containsKey(roleName))
                {
                }
                else
                    assignedRoles.add(role.getRoleId());
            }
            long[] roleids1 = user.getRoleIds();
            for (long id : roleids1)
            {
                String roleName = RoleLocalServiceUtil.getRole(id).getName();
                if (!roleMap.containsKey(id) || liferayRoleNameMap.containsKey(roleName))
                {
                }
                else
                {
                    assignedRoles.add(id);
                }
            }
            long[] roleids = new long[assignedRoles.size()];
            int croleids = 0;
            for (Long rolelong : assignedRoles)
            {
                roleids[croleids++] = rolelong.longValue();
            }
            for (long id : roleids)
            {
                String roleName = RoleLocalServiceUtil.getRole(id).getName();
                List<PortletFieldsPermission> listPortletFieldsPermission = PortletFieldsPermissionLocalServiceUtil
                        .getByPortletNameAndRoleName(portletNameVar, roleName);
                if (0 == listPortletFieldsPermission.size())
                {
                    perbool = true;
                    break;
                }
                else
                {
                    if (listPortletFieldsPermission.size() != fieldSize)
                    {
                        TreeMap<String, String> portletFieldMapTemp1 = new TreeMap<String, String>();
                        String[] pstr = new String[fieldSize * 2];
                        int i = 0;
                        for (Map.Entry<String, String> entry1 : portletFieldMap.entrySet())
                        {
                            boolean flagPer = false;
                            for (PortletFieldsPermission portletFieldsPermission : listPortletFieldsPermission)
                            {
                                if (entry1.getKey().equals(String.valueOf(portletFieldsPermission.getPortletFieldId())))
                                {
                                    pstr[i++] = String.valueOf(portletFieldsPermission.getPortletFieldId());
                                    pstr[i++] = portletFieldsPermission.getPermission();
                                    flagPer = true;
                                    break;
                                }
                            }
                            if (!flagPer)
                            {
                                pstr[i++] = entry1.getKey();
                                pstr[i++] = "E";
                            }
                        }
                        int j = 0;
                        while (j < pstr.length - 1)
                        {
                            portletFieldMapTemp1.put(pstr[j], pstr[j + 1]);
                            j = j + 2;
                        }
                        roleTempMap.put(String.valueOf(id), portletFieldMapTemp1);
                    }
                    else
                    {
                        TreeMap<String, String> portletFieldMapTemp1 = new TreeMap<String, String>();
                        Iterator<PortletFieldsPermission> portletFieldsPermissionIter = listPortletFieldsPermission.iterator();
                        while (portletFieldsPermissionIter.hasNext())
                        {
                            PortletFieldsPermission portletFieldsPermission = portletFieldsPermissionIter.next();
                            portletFieldMapTemp1.put(String.valueOf(portletFieldsPermission.getPortletFieldId()),
                                    portletFieldsPermission.getPermission());
                        }
                        roleTempMap.put(String.valueOf(id), portletFieldMapTemp1);
                    }
                }
            }
            if (perbool)
            {
                for (Map.Entry<String, String> entry1 : portletFieldMap.entrySet())
                {
                    portletFieldAttrMap.put(entry1.getValue() + "display", "");
                    portletFieldAttrMap.put(entry1.getValue() + "readonly", "");
                    portletFieldAttrMap.put(entry1.getValue() + "disabled", "");
                }
            }
            else
            {
                for (Map.Entry<String, String> entry1 : portletFieldMap.entrySet())
                {
                    String finalPermission = "H";
                    if (roleids.length > 0)
                    {
                        for (long id : roleids)
                        {
                            Map<String, String> mmmm = roleTempMap.get(String.valueOf(id));
                            String per = mmmm.get(entry1.getKey());
                            if ("E".equals(per))
                            {
                                finalPermission = per;
                                break;
                            }
                            else if ("R".equals(per))
                            {
                                finalPermission = per;
                            }
                        }
                        portletFieldAttrMap1.put(entry1.getValue(), finalPermission);
                    }
                    else
                    {
                        portletFieldAttrMap1.put(entry1.getValue(), "E");
                    }
                }
            }
            for (Map.Entry<String, String> entry1 : portletFieldAttrMap1.entrySet())
            {
                portletFieldAttrMap.put(entry1.getKey() + "display", "");
                portletFieldAttrMap.put(entry1.getKey() + "readonly", "");
                portletFieldAttrMap.put(entry1.getKey() + "disabled", "");
                if ("H".equals(entry1.getValue()))
                {
                    portletFieldAttrMap.put(entry1.getKey() + "display", " style=\"display: none;\" ");
                }
                else if ("R".equals(entry1.getValue()))
                {
                    portletFieldAttrMap.put(entry1.getKey() + "display", "");
                    portletFieldAttrMap.put(entry1.getKey() + "readonly", " readonly=\"readonly\" ");
                    portletFieldAttrMap.put(entry1.getKey() + "disabled", " disabled=\"disabled\" ");
                }
            }
            portletMapClass.setPortletFieldAttrMap(portletFieldAttrMap);
            portletMapClass.setPortletFieldMandatoryMap(portletFieldMandatoryMap);
            portletMapClass.setRoleMap(roleMap);
            portletMapClassMap.put(portletNameSpace, portletMapClass);
            if (fromEditPermissionPage)
            {
                session.setAttribute("portletMapClassMap", portletMapClassMap);
            }
            return portletMapClass;
        }
    }
}
