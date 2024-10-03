package com.alepo.se.administrator.utils;

import java.util.Locale;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The StatusCodeService interface defines the contract for services that provide
 * retrieval and management of status codes. These status codes might represent various
 * states or outcomes of business processes and transactions. Implementing classes are
 * expected to provide concrete mechanisms to access and manipulate these codes.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@ProviderType
public interface StatusCodeService
{

    public Status getStatusCodeAndMessage(String operation, String statusKey, String... args);


    public Long getStatusCode(String operation, String statusKey);


    public Long getValue(String errorKey);


    public String createStatusMessage(String operation, String statusKey, String... args);


    public String getOperationMessage(Locale locale, String languageKey, String statusKey, String operationStatusKey);


    public String getOperationLanguageKey(String operation, String statusKey, String operationStatusKey);


    public String getOperationStatusKey(String operation, String statusKey);


    public String replaceArguments(String statusMessage, String[] args);


    public String replaceArgeument(String messageToReplace, String arg, int argIndex);
}