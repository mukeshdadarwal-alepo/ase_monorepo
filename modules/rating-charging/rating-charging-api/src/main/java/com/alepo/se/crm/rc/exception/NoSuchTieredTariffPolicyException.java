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
package com.alepo.se.crm.rc.exception;

import com.liferay.portal.kernel.exception.NoSuchModelException;


/**
 * @author Brian Wing Shun Chan
 */
public class NoSuchTieredTariffPolicyException extends NoSuchModelException
{

    public NoSuchTieredTariffPolicyException()
    {
    }


    public NoSuchTieredTariffPolicyException(String msg)
    {
        super(msg);
    }


    public NoSuchTieredTariffPolicyException(String msg, Throwable throwable)
    {
        super(msg, throwable);
    }


    public NoSuchTieredTariffPolicyException(Throwable throwable)
    {
        super(throwable);
    }
}