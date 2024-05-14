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
package com.alepo.se.batchjob.exception;

import com.liferay.portal.kernel.exception.NoSuchModelException;


/**
 * @author Jitendra Jaware
 */
public class NoSuchExportTemplateException extends NoSuchModelException
{

    public NoSuchExportTemplateException()
    {
    }


    public NoSuchExportTemplateException(String msg)
    {
        super(msg);
    }


    public NoSuchExportTemplateException(String msg, Throwable throwable)
    {
        super(msg, throwable);
    }


    public NoSuchExportTemplateException(Throwable throwable)
    {
        super(throwable);
    }
}