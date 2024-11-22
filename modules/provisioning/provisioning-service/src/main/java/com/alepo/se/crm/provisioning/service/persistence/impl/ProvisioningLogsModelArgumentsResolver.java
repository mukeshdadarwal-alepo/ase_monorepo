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
package com.alepo.se.crm.provisioning.service.persistence.impl;

import com.alepo.se.crm.provisioning.model.ProvisioningLogsTable;
import com.alepo.se.crm.provisioning.model.impl.ProvisioningLogsImpl;
import com.alepo.se.crm.provisioning.model.impl.ProvisioningLogsModelImpl;

import com.liferay.portal.kernel.dao.orm.ArgumentsResolver;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.model.BaseModel;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.osgi.service.component.annotations.Component;


/**
 * The arguments resolver class for retrieving value from ProvisioningLogs.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = ArgumentsResolver.class)
public class ProvisioningLogsModelArgumentsResolver implements ArgumentsResolver
{

    @Override
    public Object[] getArguments(FinderPath finderPath, BaseModel<?> baseModel, boolean checkColumn, boolean original)
    {
        String[] columnNames = finderPath.getColumnNames();
        if ((columnNames == null) || (columnNames.length == 0))
        {
            if (baseModel.isNew())
            {
                return new Object[0];
            }
            return null;
        }
        ProvisioningLogsModelImpl provisioningLogsModelImpl = (ProvisioningLogsModelImpl) baseModel;
        long columnBitmask = provisioningLogsModelImpl.getColumnBitmask();
        if (!checkColumn || (columnBitmask == 0))
        {
            return _getValue(provisioningLogsModelImpl, columnNames, original);
        }
        Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
        if (finderPathColumnBitmask == null)
        {
            finderPathColumnBitmask = 0L;
            for (String columnName : columnNames)
            {
                finderPathColumnBitmask |= provisioningLogsModelImpl.getColumnBitmask(columnName);
            }
            _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
        }
        if ((columnBitmask & finderPathColumnBitmask) != 0)
        {
            return _getValue(provisioningLogsModelImpl, columnNames, original);
        }
        return null;
    }


    @Override
    public String getClassName()
    {
        return ProvisioningLogsImpl.class.getName();
    }


    @Override
    public String getTableName()
    {
        return ProvisioningLogsTable.INSTANCE.getTableName();
    }


    private static Object[] _getValue(ProvisioningLogsModelImpl provisioningLogsModelImpl, String[] columnNames, boolean original)
    {
        Object[] arguments = new Object[columnNames.length];
        for (int i = 0; i < arguments.length; i++)
        {
            String columnName = columnNames[i];
            if (original)
            {
                arguments[i] = provisioningLogsModelImpl.getColumnOriginalValue(columnName);
            }
            else
            {
                arguments[i] = provisioningLogsModelImpl.getColumnValue(columnName);
            }
        }
        return arguments;
    }

    private static final Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
}