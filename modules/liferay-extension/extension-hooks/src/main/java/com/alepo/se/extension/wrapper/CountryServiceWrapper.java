package com.alepo.se.extension.wrapper;

import com.alepo.se.workflow.handler.DelegateHandler;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Country;
import com.liferay.portal.kernel.service.CountryLocalService;
import com.liferay.portal.kernel.service.CountryLocalServiceUtil;
import com.liferay.portal.kernel.service.CountryLocalServiceWrapper;
import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class CountryServiceWrapper extends CountryLocalServiceWrapper
{

    /** The _logger. */
    public Log _logger = LogFactoryUtil.getLog(this.getClass());
    public static Map<String, Country> countryMap = new HashMap<>();


    @Reference(unbind = "-")
    private void serviceSetter(CountryLocalService countryLocalService)
    {
        setWrappedService(countryLocalService);
    }


    @Activate
    public void activate()
    {
        List<Country> countryList = CountryLocalServiceUtil.getCompanyCountries(PortalUtil.getDefaultCompanyId());
        countryMap = countryList.stream().collect(Collectors.toMap(Country::getNameCurrentValue, value -> value));
        _logger.info("Country by name loaded in static map");
    }


    public CountryServiceWrapper()
    {
        super(null);
    }


    @Override
    public Country getCountryByName(long companyId, String name) throws PortalException
    {
        // Reload country by name if the country is not present in the map or passed
        // companyId is different that default country id
        if (countryMap.get(name) == null || companyId != PortalUtil.getDefaultCompanyId())
        {
            List<Country> countryList = CountryLocalServiceUtil.getCompanyCountries(companyId);
            countryMap = countryList.stream().collect(Collectors.toMap(Country::getNameCurrentValue, value -> value));
        }
        return countryMap.get(name);
    }
}