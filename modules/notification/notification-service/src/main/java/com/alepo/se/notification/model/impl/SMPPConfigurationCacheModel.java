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
package com.alepo.se.notification.model.impl;

import com.alepo.se.notification.model.SMPPConfiguration;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


/**
 * The cache model class for representing SMPPConfiguration in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class SMPPConfigurationCacheModel implements CacheModel<SMPPConfiguration>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof SMPPConfigurationCacheModel))
        {
            return false;
        }
        SMPPConfigurationCacheModel smppConfigurationCacheModel = (SMPPConfigurationCacheModel) object;
        if (recId == smppConfigurationCacheModel.recId)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, recId);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(33);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", recId=");
        sb.append(recId);
        sb.append(", host=");
        sb.append(host);
        sb.append(", port=");
        sb.append(port);
        sb.append(", systemtype=");
        sb.append(systemtype);
        sb.append(", typeofnumberbind=");
        sb.append(typeofnumberbind);
        sb.append(", planindicatorbind=");
        sb.append(planindicatorbind);
        sb.append(", servicetype=");
        sb.append(servicetype);
        sb.append(", typeofnumberdest=");
        sb.append(typeofnumberdest);
        sb.append(", planindicatordest=");
        sb.append(planindicatordest);
        sb.append(", esmclass=");
        sb.append(esmclass);
        sb.append(", typeofnumbersource=");
        sb.append(typeofnumbersource);
        sb.append(", planindicatorsource=");
        sb.append(planindicatorsource);
        sb.append(", sourceaddress=");
        sb.append(sourceaddress);
        sb.append(", systemid=");
        sb.append(systemid);
        sb.append(", password=");
        sb.append(password);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public SMPPConfiguration toEntityModel()
    {
        SMPPConfigurationImpl smppConfigurationImpl = new SMPPConfigurationImpl();
        smppConfigurationImpl.setCompanyId(companyId);
        smppConfigurationImpl.setRecId(recId);
        if (host == null)
        {
            smppConfigurationImpl.setHost("");
        }
        else
        {
            smppConfigurationImpl.setHost(host);
        }
        if (port == null)
        {
            smppConfigurationImpl.setPort("");
        }
        else
        {
            smppConfigurationImpl.setPort(port);
        }
        if (systemtype == null)
        {
            smppConfigurationImpl.setSystemtype("");
        }
        else
        {
            smppConfigurationImpl.setSystemtype(systemtype);
        }
        if (typeofnumberbind == null)
        {
            smppConfigurationImpl.setTypeofnumberbind("");
        }
        else
        {
            smppConfigurationImpl.setTypeofnumberbind(typeofnumberbind);
        }
        if (planindicatorbind == null)
        {
            smppConfigurationImpl.setPlanindicatorbind("");
        }
        else
        {
            smppConfigurationImpl.setPlanindicatorbind(planindicatorbind);
        }
        if (servicetype == null)
        {
            smppConfigurationImpl.setServicetype("");
        }
        else
        {
            smppConfigurationImpl.setServicetype(servicetype);
        }
        if (typeofnumberdest == null)
        {
            smppConfigurationImpl.setTypeofnumberdest("");
        }
        else
        {
            smppConfigurationImpl.setTypeofnumberdest(typeofnumberdest);
        }
        if (planindicatordest == null)
        {
            smppConfigurationImpl.setPlanindicatordest("");
        }
        else
        {
            smppConfigurationImpl.setPlanindicatordest(planindicatordest);
        }
        if (esmclass == null)
        {
            smppConfigurationImpl.setEsmclass("");
        }
        else
        {
            smppConfigurationImpl.setEsmclass(esmclass);
        }
        if (typeofnumbersource == null)
        {
            smppConfigurationImpl.setTypeofnumbersource("");
        }
        else
        {
            smppConfigurationImpl.setTypeofnumbersource(typeofnumbersource);
        }
        if (planindicatorsource == null)
        {
            smppConfigurationImpl.setPlanindicatorsource("");
        }
        else
        {
            smppConfigurationImpl.setPlanindicatorsource(planindicatorsource);
        }
        if (sourceaddress == null)
        {
            smppConfigurationImpl.setSourceaddress("");
        }
        else
        {
            smppConfigurationImpl.setSourceaddress(sourceaddress);
        }
        if (systemid == null)
        {
            smppConfigurationImpl.setSystemid("");
        }
        else
        {
            smppConfigurationImpl.setSystemid(systemid);
        }
        if (password == null)
        {
            smppConfigurationImpl.setPassword("");
        }
        else
        {
            smppConfigurationImpl.setPassword(password);
        }
        smppConfigurationImpl.resetOriginalValues();
        return smppConfigurationImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        recId = objectInput.readInt();
        host = objectInput.readUTF();
        port = objectInput.readUTF();
        systemtype = objectInput.readUTF();
        typeofnumberbind = objectInput.readUTF();
        planindicatorbind = objectInput.readUTF();
        servicetype = objectInput.readUTF();
        typeofnumberdest = objectInput.readUTF();
        planindicatordest = objectInput.readUTF();
        esmclass = objectInput.readUTF();
        typeofnumbersource = objectInput.readUTF();
        planindicatorsource = objectInput.readUTF();
        sourceaddress = objectInput.readUTF();
        systemid = objectInput.readUTF();
        password = objectInput.readUTF();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeInt(recId);
        if (host == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(host);
        }
        if (port == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(port);
        }
        if (systemtype == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(systemtype);
        }
        if (typeofnumberbind == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(typeofnumberbind);
        }
        if (planindicatorbind == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(planindicatorbind);
        }
        if (servicetype == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(servicetype);
        }
        if (typeofnumberdest == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(typeofnumberdest);
        }
        if (planindicatordest == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(planindicatordest);
        }
        if (esmclass == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(esmclass);
        }
        if (typeofnumbersource == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(typeofnumbersource);
        }
        if (planindicatorsource == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(planindicatorsource);
        }
        if (sourceaddress == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(sourceaddress);
        }
        if (systemid == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(systemid);
        }
        if (password == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(password);
        }
    }

    public long companyId;
    public int recId;
    public String host;
    public String port;
    public String systemtype;
    public String typeofnumberbind;
    public String planindicatorbind;
    public String servicetype;
    public String typeofnumberdest;
    public String planindicatordest;
    public String esmclass;
    public String typeofnumbersource;
    public String planindicatorsource;
    public String sourceaddress;
    public String systemid;
    public String password;
}