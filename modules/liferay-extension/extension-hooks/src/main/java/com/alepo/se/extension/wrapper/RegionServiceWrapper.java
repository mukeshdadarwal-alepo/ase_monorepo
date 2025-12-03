package com.alepo.se.extension.wrapper;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Region;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.RegionService;
import com.liferay.portal.kernel.service.ServiceWrapper;

import java.util.List;
import java.util.stream.Collectors;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * The RegionServiceWrapper class serves as a decorator for the RegionService,
 * providing company-specific filtering for regions to prevent cross-tenant data exposure.
 *
 * @author alepo
 */
@Component(immediate = true, property = {}, service = ServiceWrapper.class)
public class RegionServiceWrapper extends com.liferay.portal.kernel.service.RegionServiceWrapper {

    private static final Log _logger = LogFactoryUtil.getLog(RegionServiceWrapper.class);

    /**
     * Sets the reference to the RegionService. This method is used for dependency
     * injection by the OSGi framework.
     *
     * @param regionService The RegionService to set.
     */
    @Reference(unbind = "-")
    private void serviceSetter(RegionService regionService) {
        setWrappedService(regionService);
    }

    /**
     * Activates the region service wrapper.
     */
    @Activate
    public void activate() {
        _logger.info("RegionServiceWrapper activated for company-specific region filtering");
    }

    /**
     * Default constructor for RegionServiceWrapper.
     */
    public RegionServiceWrapper() {
        super(null);
    }

    /**
     * Retrieves all regions filtered by the current company.
     *
     * @return List of regions available for the current company
     */
    @Override
    public List<Region> getRegions() {
        long currentCompanyId = CompanyThreadLocal.getCompanyId();

        List<Region> regions = super.getRegions();

        // Filter regions by current company
        return regions.stream()
                .filter(region -> region.getCompanyId() == currentCompanyId)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves regions for a specific country, filtered by the current company.
     *
     * @param countryId The ID of the country
     * @return List of regions for the specified country
     */
    @Override
    public List<Region> getRegions(long countryId) {
        long currentCompanyId = CompanyThreadLocal.getCompanyId();

        List<Region> regions = super.getRegions(countryId);

        // Filter regions by current company
        return regions.stream()
                .filter(region -> region.getCompanyId() == currentCompanyId)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a specific region by its ID, ensuring it belongs to the current company.
     *
     * @param regionId The ID of the region
     * @return The region if it belongs to the current company
     * @throws PortalException if the region doesn't exist or doesn't belong to the current company
     */
    @Override
    public Region getRegion(long regionId) throws PortalException {
        long currentCompanyId = CompanyThreadLocal.getCompanyId();

        Region region = super.getRegion(regionId);

        if (region != null && region.getCompanyId() != currentCompanyId) {
            _logger.warn("Region " + regionId + " does not belong to current company " + currentCompanyId);
            throw new PortalException("Region does not belong to current company");
        }

        return region;
    }
}