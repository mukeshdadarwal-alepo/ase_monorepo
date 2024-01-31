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
package com.alepo.se.workflow.handler;

import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.alepo.se.workflow.handler.listener.DelegatePreOperationListener;
import com.alepo.se.workflow.service.executor.PipelineOperationExecutor;

import org.osgi.annotation.versioning.ProviderType;


@ProviderType
public interface DelegateHandlerService
{

    public DelegateResponse process(DelegateContext ctx);


    public DelegateResponse process(DelegateContext ctx, String operation);


    public void putDelegates(String operationName, PipelineOperationExecutor pipelineOperationExecutor);


    public void registerPreListener(DelegatePreOperationListener delegatePreOperationListener);


    public void registerPostListener(DelegatePostOperationListener delegatePostOperationListener);
}