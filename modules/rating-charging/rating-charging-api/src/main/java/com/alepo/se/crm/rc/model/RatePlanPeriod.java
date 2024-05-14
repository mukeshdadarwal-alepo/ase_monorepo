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
package com.alepo.se.crm.rc.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The extended model interface for the RatePlanPeriod service. Represents a row in the
 * &quot;rateplanperiod&quot; database table, with each column mapped to a property of
 * this class.
 *
 * @author Brian Wing Shun Chan
 * @see RatePlanPeriodModel
 * @generated
 */
@ImplementationClassName("com.alepo.se.crm.rc.model.impl.RatePlanPeriodImpl")
@ProviderType
public interface RatePlanPeriod extends PersistedModel, RatePlanPeriodModel
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add methods to
     * <code>com.alepo.se.crm.rc.model.impl.RatePlanPeriodImpl</code> and rerun
     * ServiceBuilder to automatically copy the method declarations to this interface.
     */
    public static final Accessor<RatePlanPeriod, Integer> RATE_PLAN_INDEX_ACCESSOR = new Accessor<RatePlanPeriod, Integer>()
    {

        @Override
        public Integer get(RatePlanPeriod ratePlanPeriod)
        {
            return ratePlanPeriod.getRatePlanIndex();
        }


        @Override
        public Class<Integer> getAttributeClass()
        {
            return Integer.class;
        }


        @Override
        public Class<RatePlanPeriod> getTypeClass()
        {
            return RatePlanPeriod.class;
        }
    };
    public static final Accessor<RatePlanPeriod, Integer> DAYS_IN_WEEK_ACCESSOR = new Accessor<RatePlanPeriod, Integer>()
    {

        @Override
        public Integer get(RatePlanPeriod ratePlanPeriod)
        {
            return ratePlanPeriod.getDaysInWeek();
        }


        @Override
        public Class<Integer> getAttributeClass()
        {
            return Integer.class;
        }


        @Override
        public Class<RatePlanPeriod> getTypeClass()
        {
            return RatePlanPeriod.class;
        }
    };
    public static final Accessor<RatePlanPeriod, Integer> START_TIME_ACCESSOR = new Accessor<RatePlanPeriod, Integer>()
    {

        @Override
        public Integer get(RatePlanPeriod ratePlanPeriod)
        {
            return ratePlanPeriod.getStartTime();
        }


        @Override
        public Class<Integer> getAttributeClass()
        {
            return Integer.class;
        }


        @Override
        public Class<RatePlanPeriod> getTypeClass()
        {
            return RatePlanPeriod.class;
        }
    };
    public static final Accessor<RatePlanPeriod, Integer> HOLIDAY_POLICY_INDEX_ACCESSOR = new Accessor<RatePlanPeriod, Integer>()
    {

        @Override
        public Integer get(RatePlanPeriod ratePlanPeriod)
        {
            return ratePlanPeriod.getHolidayPolicyIndex();
        }


        @Override
        public Class<Integer> getAttributeClass()
        {
            return Integer.class;
        }


        @Override
        public Class<RatePlanPeriod> getTypeClass()
        {
            return RatePlanPeriod.class;
        }
    };
}