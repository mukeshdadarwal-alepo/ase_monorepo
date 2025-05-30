/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.subscriber.service;

import com.alepo.se.crm.subscriber.model.BillingAllowancePromotion;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for BillingAllowancePromotion. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.BillingAllowancePromotionLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see BillingAllowancePromotionLocalService
 * @generated
 */
public class BillingAllowancePromotionLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * BillingAllowancePromotionLocalServiceImpl</code> and rerun ServiceBuilder to
     * regenerate this class.
     */
    /**
     * Adds the billing allowance promotion to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingAllowancePromotionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingAllowancePromotion the billing allowance promotion
     * @return the billing allowance promotion that was added
     */
    public static BillingAllowancePromotion addBillingAllowancePromotion(BillingAllowancePromotion billingAllowancePromotion)
    {
        return getService().addBillingAllowancePromotion(billingAllowancePromotion);
    }


    /**
     * Creates a new billing allowance promotion with the primary key. Does not add the
     * billing allowance promotion to the database.
     *
     * @param promotionIndex the primary key for the new billing allowance promotion
     * @return the new billing allowance promotion
     */
    public static BillingAllowancePromotion createBillingAllowancePromotion(long promotionIndex)
    {
        return getService().createBillingAllowancePromotion(promotionIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the billing allowance promotion from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingAllowancePromotionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingAllowancePromotion the billing allowance promotion
     * @return the billing allowance promotion that was removed
     */
    public static BillingAllowancePromotion deleteBillingAllowancePromotion(BillingAllowancePromotion billingAllowancePromotion)
    {
        return getService().deleteBillingAllowancePromotion(billingAllowancePromotion);
    }


    /**
     * Deletes the billing allowance promotion with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingAllowancePromotionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param promotionIndex the primary key of the billing allowance promotion
     * @return the billing allowance promotion that was removed
     * @throws PortalException if a billing allowance promotion with the primary key could
     *             not be found
     */
    public static BillingAllowancePromotion deleteBillingAllowancePromotion(long promotionIndex) throws PortalException
    {
        return getService().deleteBillingAllowancePromotion(promotionIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.BillingAllowancePromotionModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.BillingAllowancePromotionModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static BillingAllowancePromotion fetchBillingAllowancePromotion(long promotionIndex)
    {
        return getService().fetchBillingAllowancePromotion(promotionIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the billing allowance promotion with the primary key.
     *
     * @param promotionIndex the primary key of the billing allowance promotion
     * @return the billing allowance promotion
     * @throws PortalException if a billing allowance promotion with the primary key could
     *             not be found
     */
    public static BillingAllowancePromotion getBillingAllowancePromotion(long promotionIndex) throws PortalException
    {
        return getService().getBillingAllowancePromotion(promotionIndex);
    }


    /**
     * Returns a range of all the billing allowance promotions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.BillingAllowancePromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing allowance promotions
     * @param end the upper bound of the range of billing allowance promotions (not
     *            inclusive)
     * @return the range of billing allowance promotions
     */
    public static List<BillingAllowancePromotion> getBillingAllowancePromotions(int start, int end)
    {
        return getService().getBillingAllowancePromotions(start, end);
    }


    /**
     * Returns the number of billing allowance promotions.
     *
     * @return the number of billing allowance promotions
     */
    public static int getBillingAllowancePromotionsCount()
    {
        return getService().getBillingAllowancePromotionsCount();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the billing allowance promotion in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BillingAllowancePromotionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param billingAllowancePromotion the billing allowance promotion
     * @return the billing allowance promotion that was updated
     */
    public static BillingAllowancePromotion updateBillingAllowancePromotion(BillingAllowancePromotion billingAllowancePromotion)
    {
        return getService().updateBillingAllowancePromotion(billingAllowancePromotion);
    }


    /**
     * Updates the billing allowance promotion details in the database. This method takes
     * a status code and a BillingAllowancePromotion object as input, updates the
     * corresponding record in the database with the new details, and returns the updated
     * BillingAllowancePromotion object.
     *
     * @param statusCode The status code that indicates the new state of the promotion.
     * @param billingAllowancePromotion The BillingAllowancePromotion object containing
     *            the updated details.
     * @return The updated BillingAllowancePromotion object after persisting changes to
     *         the database. @AIGeneratedComment.
     */
    public static BillingAllowancePromotion updateBillingAllowancePromotion(long statusCode, BillingAllowancePromotion billingAllowancePromotion)
            throws SystemException
    {
        return getService().updateBillingAllowancePromotion(statusCode, billingAllowancePromotion);
    }


    public static BillingAllowancePromotionLocalService getService()
    {
        return _service;
    }

    private static volatile BillingAllowancePromotionLocalService _service;
}