package com.alepo.se.crm.inventory.service;


public class CustomQueryServiceUtil
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to <code>com.alepo.se.crm.inventory.service.impl.DispatchOrderDetailServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
     */

    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static java.lang.String getOSGiServiceIdentifier() {
        return getService().getOSGiServiceIdentifier();
    }

    public static CustomQueryService getService() {
        return _service;
    }

    private static volatile CustomQueryService _service;

}