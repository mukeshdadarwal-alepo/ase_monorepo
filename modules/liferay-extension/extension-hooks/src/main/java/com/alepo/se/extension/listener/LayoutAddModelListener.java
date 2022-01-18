package com.alepo.se.extension.listener;

import com.liferay.exportimport.kernel.configuration.ExportImportConfigurationSettingsMapFactoryUtil;
import com.liferay.exportimport.kernel.configuration.constants.ExportImportConfigurationConstants;
import com.liferay.exportimport.kernel.lar.PortletDataHandlerKeys;
import com.liferay.exportimport.kernel.model.ExportImportConfiguration;
import com.liferay.exportimport.kernel.service.ExportImportConfigurationLocalServiceUtil;
import com.liferay.exportimport.kernel.service.ExportImportLocalServiceUtil;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.model.Layout;
import com.liferay.portal.kernel.model.ModelListener;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.LayoutLocalServiceUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.HashMapBuilder;
import com.liferay.portal.util.PropsValues;

import java.io.File;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.osgi.service.component.annotations.Component;


@Component(immediate = true, service = ModelListener.class)
public class LayoutAddModelListener extends BaseModelListener<Layout>
{

    @Override
    public void onAfterCreate(Layout layout) throws ModelListenerException
    {
        try
        {
            // updateLayout(layout);
            //importLarFile(layout.getGroup());
        }
        catch (Exception e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }


    @Override
    public void onAfterUpdate(Layout layout) throws ModelListenerException
    {
        try
        {
            // updateLayout(layout);
            // importLarFile(layout.getGroup());
        }
        catch (Exception e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }


    private void updateLayout(Layout layout) throws Exception
    {
        LayoutLocalServiceUtil.updateLayout(layout.getGroupId(), true, layout.getLayoutId(), layout.getTypeSettings());
    }


    private void _addDefaultLayoutsByLARJit()
    {
        try
        {
            List<Group> adminGroupList = GroupLocalServiceUtil.getGroups(0, GroupLocalServiceUtil.getGroupsCount());
            Optional<Group> findFirst = adminGroupList.stream().filter(group -> group.getName().equalsIgnoreCase("admin")).findFirst();
            if (findFirst.isPresent())
            {
                Group group = findFirst.get();
                File larFile = new File("D:/LIFERAY/7_4_GA2/ase/bundles/tomcat-9.0.43/conf/ase/menu/AdminSite.lar");
                System.out.println("larFile:" + larFile);
                Company company = CompanyLocalServiceUtil.getCompanyByWebId(PropsValues.COMPANY_DEFAULT_WEB_ID);
                User user = UserLocalServiceUtil.getUserByScreenName(company.getCompanyId(), "master");
                Map<String, Serializable> importLayoutSettingsMap = ExportImportConfigurationSettingsMapFactoryUtil.buildImportLayoutSettingsMap(user,
                        group.getGroupId(), true, null,
                        HashMapBuilder.put(PortletDataHandlerKeys.PERMISSIONS, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_ARCHIVED_SETUPS_ALL, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_CONFIGURATION, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_CONFIGURATION_ALL, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_DATA, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_DATA_ALL, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_DATA_CONTROL_DEFAULT, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_SETUP_ALL, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.PORTLET_USER_PREFERENCES_ALL, new String[]{Boolean.TRUE.toString()})
                                .put(PortletDataHandlerKeys.THEME_REFERENCE, new String[]{Boolean.TRUE.toString()}).build());
                ExportImportConfiguration exportImportConfiguration = ExportImportConfigurationLocalServiceUtil.addDraftExportImportConfiguration(
                        user.getUserId(), ExportImportConfigurationConstants.TYPE_IMPORT_LAYOUT, importLayoutSettingsMap);
                ExportImportLocalServiceUtil.importLayouts(exportImportConfiguration, larFile);
            }
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }


    private void importLarFile(Group group) throws PortalException
    {
        File larFile = new File("D:/LIFERAY/7_4_GA2/ase/bundles/tomcat-9.0.43/conf/ase/menu/AdminSiteWithPageTemplate.lar");
        System.out.println("larFile:" + larFile);
        Company company = CompanyLocalServiceUtil.getCompanyByWebId(PropsValues.COMPANY_DEFAULT_WEB_ID);
        User user = UserLocalServiceUtil.getUserByScreenName(company.getCompanyId(), "master");
        Map<String, Serializable> importLayoutSettingsMap = ExportImportConfigurationSettingsMapFactoryUtil.buildImportLayoutSettingsMap(user,
                group.getGroupId(), true, null,
                HashMapBuilder.put(PortletDataHandlerKeys.PERMISSIONS, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_ARCHIVED_SETUPS_ALL, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_CONFIGURATION, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_CONFIGURATION_ALL, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_DATA, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_DATA_ALL, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_DATA_CONTROL_DEFAULT, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_SETUP_ALL, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.PORTLET_USER_PREFERENCES_ALL, new String[]{Boolean.TRUE.toString()})
                        .put(PortletDataHandlerKeys.THEME_REFERENCE, new String[]{Boolean.TRUE.toString()}).build());
        ExportImportConfiguration exportImportConfiguration = ExportImportConfigurationLocalServiceUtil
                .addDraftExportImportConfiguration(user.getUserId(), ExportImportConfigurationConstants.TYPE_IMPORT_LAYOUT, importLayoutSettingsMap);
        ExportImportLocalServiceUtil.importLayouts(exportImportConfiguration, larFile);
    }

    protected File privateLARFile;
    /** The logger_. */
    private static Log logger_ = LogFactoryUtil.getLog(LayoutAddModelListener.class);
}
