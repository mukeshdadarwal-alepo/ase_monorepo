package com.alepo.se.crm.provisioning.executor.factory;

import com.alepo.se.crm.provisioning.custom.model.ProvisioningCommandVO;
import com.alepo.se.crm.provisioning.custom.model.ProvisioningList;


/**
 * The IExecutor interface defines the contract for execution classes within the system.
 *
 * It serves as a blueprint for classes that will implement execution logic for various
 * tasks. Classes implementing this interface should provide concrete implementations for
 * the execution of specific operations or processes.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public interface IExecutor
{

    void execute(ProvisioningList commandList);


    void execute(ProvisioningCommandVO provisioningCommandVO);
}
