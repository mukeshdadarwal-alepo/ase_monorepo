package com.alepo.se.extension.listener;

import com.alepo.se.extension.util.CompanyDataInitializerUtil;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.ModelListener;

import org.osgi.service.component.annotations.Component;


@Component(immediate = true, service = ModelListener.class)
public class CompanyModelListener extends BaseModelListener<Company>
{

    private static final Log LOGGER = LogFactoryUtil.getLog(CompanyModelListener.class);


    @Override
    public void onAfterCreate(Company company) throws ModelListenerException
    {
        LOGGER.info("Starting company initialization process for WebId: " + company.getWebId());
        try
        {
            CompanyDataInitializerUtil.initializeCompanyData(company);
            LOGGER.info("Successfully completed company initialization for WebId: " + company.getWebId());
        }
        catch (Exception e)
        {
            LOGGER.error("Failed to initialize company data for WebId: " + company.getWebId(), e);
            throw new ModelListenerException("Failed to initialize company data", e);
        }
    }
}