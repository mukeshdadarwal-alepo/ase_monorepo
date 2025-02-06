package com.alepo.se.extension.listener;

import com.alepo.se.extension.larimport.LarImportAction;
import com.alepo.se.extension.util.CompanyDataInitializerUtil;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.ModelListener;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, service = ModelListener.class)
public class CompanyModelListener extends BaseModelListener<Company>
{

    private static final Log LOGGER = LogFactoryUtil.getLog(CompanyModelListener.class);
    @Reference
    private LarImportAction larImportAction;


    @Override
    public void onAfterCreate(Company company) throws ModelListenerException
    {
        String webId = company.getWebId();
        LOGGER.info("Starting company initialization process for WebId: " + webId);
        try
        {
            CompanyDataInitializerUtil.initializeCompanyData(company);
            larImportAction.processLarImport(company);
        }
        catch (Exception e)
        {
            LOGGER.error("Failed to initialize company data for WebId: " + webId, e);
            throw new ModelListenerException(e);
        }
    }
}