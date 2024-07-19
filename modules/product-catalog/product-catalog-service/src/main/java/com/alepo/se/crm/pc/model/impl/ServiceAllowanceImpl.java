package com.alepo.se.crm.pc.model.impl;

/**
 * The ServiceAllowanceImpl class is an implementation of the ServiceAllowanceBaseImpl.
 *
 * It provides specific functionalities to manage service allowances, such as querying and
 * updating allowance data. This class is typically used in the context of a
 * telecommunications system where service allowances are tracked and managed.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ServiceAllowanceImpl extends ServiceAllowanceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. All methods that expect a model instance
     * should use the corresponding interface {@link
     * com.alepo.se.crm.pc.model.ServiceAllowance} instead.
     */

    /**
     * Retrieves the unlimited service allowance status.
     *
     * @return An integer representing the unlimited status, typically 0 for not unlimited
     *         and 1 for unlimited.
     *
     * @AIGeneratedComment.
     */
    public int getUnlimited()
    {
        if (this.getIsUnlimited())
        {
            return 1;
        }
        else
        {
            return 0;
        }
    }
}
