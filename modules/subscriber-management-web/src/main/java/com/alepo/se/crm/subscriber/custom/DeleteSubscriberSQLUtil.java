/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.custom;

// TODO: Auto-generated Javadoc
/**
 * This is the interface for DeleteSubscriberSQLUtil Class.
 */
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