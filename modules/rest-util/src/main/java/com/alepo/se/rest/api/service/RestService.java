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
package com.alepo.se.rest.api.service;

import com.alepo.se.rest.api.pojo.RestResponse;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;

import org.osgi.annotation.versioning.ProviderType;


@ProviderType
public interface RestService
{

    public RestResponse get(MultivaluedMap<String, String> queryParams, HttpServletRequest httpServletRequest);


    public RestResponse post(MultivaluedMap<String, String> queryParams, HttpServletRequest httpServletRequest);


    public RestResponse put(MultivaluedMap<String, String> queryParams, HttpServletRequest httpServletRequest);


    public RestResponse delete(MultivaluedMap<String, String> queryParams, HttpServletRequest httpServletRequest);


    public RestResponse initializePipeline();


    public RestResponse importPipeline();


    public RestResponse clearQueries();


    public RestResponse notFound(MultivaluedMap<String, String> formParams, HttpServletRequest httpServletRequest);


    public RestResponse invalidQueryParamResponse(MultivaluedMap<String, String> queryParams);
}