package com.alepo.se.crm.subscriber.custom;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The DeleteSubscriberSQLUtil interface defines SQL utility methods for handling the
 * deletion of subscribers.
 *
 * It provides a set of predefined SQL queries that can be used to remove subscriber
 * records from the database. This interface is intended to be implemented by classes that
 * require database operations related to subscriber deletion.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@ProviderType
public interface DeleteSubscriberSQLUtil
{

    void executeAll(String userIndex);


    void executeDeleteOnly(String userIndex);


    void execute(String query);
}