/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.custom;

import org.osgi.annotation.versioning.ProviderType;

// TODO: Auto-generated Javadoc
/**
 * This is the interface for DeleteSubscriberSQLUtil Class.
 */
@ProviderType
public interface DeleteSubscriberSQLUtil
{

    /**
     * Executes all.
     *
     * @param userIndex the user index
     */
    void executeAll(String userIndex);


    /**
     * Executes delete only.
     *
     * @param userIndex the user index
     */
    void executeDeleteOnly(String userIndex);


    /**
     * Execute.
     *
     * @param query the query
     */
    void execute(String query);
}