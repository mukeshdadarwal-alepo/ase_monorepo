package com.alepo.product.ase.provisioning.executor.factory;

import com.alepo.product.ase.provisioning.model.ProvisioningCommandVO;
import com.alepo.product.ase.provisioning.model.ProvisioningList;


public interface IExecutor
{

    void execute(ProvisioningList commandList);


    void execute(ProvisioningCommandVO provisioningCommandVO);
}
