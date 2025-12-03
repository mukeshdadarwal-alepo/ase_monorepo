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
package com.alepo.se.crm.inventory.exception;

import com.liferay.portal.kernel.exception.NoSuchModelException;


/**
 * @author Brian Wing Shun Chan
 */
public class NoSuchStockTransferItemsException extends NoSuchModelException
{

    public NoSuchStockTransferItemsException()
    {
    }


    public NoSuchStockTransferItemsException(String msg)
    {
        super(msg);
    }


    public NoSuchStockTransferItemsException(String msg, Throwable throwable)
    {
        super(msg, throwable);
    }


    public NoSuchStockTransferItemsException(Throwable throwable)
    {
        super(throwable);
    }
}