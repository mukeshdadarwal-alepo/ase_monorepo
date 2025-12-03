package com.alepo.se.extension.wrapper;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Country;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CountryLocalService;
import com.liferay.portal.kernel.service.CountryLocalServiceUtil;
import com.liferay.portal.kernel.service.CountryLocalServiceWrapper;
import com.liferay.portal.kernel.service.ServiceWrapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * The CountryServiceWrapper class serves as a decorator for the CountryLocalService,
 * providing additional functionality or enhancements. This class can be used to intercept
 * calls to the CountryLocalService and perform pre- or post-processing.
 *
 * It extends CountryLocalServiceWrapper, which allows it to inherit and potentially
 * override the methods of the base class.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class CountryServiceWrapper extends CountryLocalServiceWrapper
{

    /**
     * A static map that caches Country objects for quick lookup. The map's keys are
     * country names, and the values are the corresponding Country objects.
     *
     * This cache is used to improve performance by avoiding repeated lookups in the data
     * store.
     *
     * @AIGeneratedComment.
     */
    public Log _logger = LogFactoryUtil.getLog(this.getClass());
    public static Map<String, Country> countryMap = new HashMap<>();


    /**
     * Sets the reference to the CountryLocalService. This method is used for dependency
     * injection, typically by the OSGi framework or during unit testing.
     *
     * @param countryLocalService The CountryLocalService to set.
     *
     * @AIGeneratedComment.
     */
    @Reference(unbind = "-")
    private void serviceSetter(CountryLocalService countryLocalService)
    {
        setWrappedService(countryLocalService);
    }


    /**
     * Activates the country service, performing any necessary setup or initialization.
     * This method is typically called when the service is being started, ensuring that
     * the service is ready to handle requests.
     *
     * @AIGeneratedComment.
     */
    @Activate
    public void activate()
    {
        _logger.info("Country by name loaded in static map");
    }


    /**
     * Default constructor for CountryServiceWrapper. Initializes a new instance of this
     * wrapper. This constructor is typically used for service initialization in the
     * application context.
     *
     * @AIGeneratedComment.
     */
    public CountryServiceWrapper()
    {
        super(null);
    }


    /**
     * Retrieves a Country object by its name for a specific company. If the country with
     * the given name and companyId does not exist, a PortalException is thrown.
     *
     * @param companyId The ID of the company to which the country belongs.
     * @param name The name of the country to retrieve.
     * @return The Country object corresponding to the provided name and companyId.
     * @throws PortalException If the country with the specified name and companyId cannot
     *             be found.
     *
     * @AIGeneratedComment.
     */
    @Override
    public Country getCountryByName(long companyId, String name) throws PortalException
    {
        // Reload country by name if the country is not present in the map or passed
        // companyId is different that default country id
        if (countryMap.get(name) == null || companyId != CompanyThreadLocal.getCompanyId())
        {
            List<Country> countryList = CountryLocalServiceUtil.getCompanyCountries(companyId);
            countryMap = countryList.stream().collect(Collectors.toMap(Country::getNameCurrentValue, value -> value));
        }
        return countryMap.get(name);
    }
}