/**
 * Copyright 2000-present Liferay, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 * file except in compliance with the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under
 * the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied. See the License for the specific language governing
 * permissions and limitations under the License.
 */
package com.alepo.se.administrator.utils;

import java.util.Locale;

import org.osgi.annotation.versioning.ProviderType;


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