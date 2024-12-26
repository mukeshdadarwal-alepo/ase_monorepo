package com.alepo.se.extension.listener;

import com.alepo.se.extension.util.CompanyDataInitializerUtil;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModelListener;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.model.ModelListener;
import com.liferay.portal.kernel.util.PropsUtil;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, service = ModelListener.class)
public class CompanyModelListener extends BaseModelListener<Company> {

	private static final Log LOGGER = LogFactoryUtil.getLog(CompanyModelListener.class);

	@Override
	public void onAfterCreate(Company company) throws ModelListenerException {
		LOGGER.info("Starting company initialization process for WebId: " + company.getWebId());
		try {
			String defaultCompany = PropsUtil.get("company.default.web.id");
			if (!defaultCompany.equalsIgnoreCase(company.getWebId())) {
				CompanyDataInitializerUtil.initializeCompanyData(company);
				LOGGER.info("Successfully completed company initialization for WebId: " + company.getWebId());
			} else {
				// To-Do
				LOGGER.info("Successfully completed default company initialization for WebId:" + company.getWebId());
			}

		} catch (Exception e) {
			LOGGER.error("Failed to initialize company data for WebId: " + company.getWebId(), e);
			throw new ModelListenerException("Failed to initialize company data", e);
		}
	}
}