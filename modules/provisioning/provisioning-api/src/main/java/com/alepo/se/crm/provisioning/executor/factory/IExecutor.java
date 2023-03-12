package com.alepo.se.crm.provisioning.executor.factory;

import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandVO;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningList;


public interface IExecutor
{

    void execute(ProvisioningList commandList);


    void execute(ProvisioningCommandVO provisioningCommandVO);
}
