/**
 * Copyright 2000-present Liferay, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.alepo.se.hooks.startup;

import com.alepo.se.workflow.helper.PipelineImportHelper;
import com.liferay.portal.kernel.events.ActionException;
import com.liferay.portal.kernel.events.LifecycleAction;
import com.liferay.portal.kernel.events.LifecycleEvent;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.alepo.se.workflow.handler.listener.ActivationListener;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "key=application.startup.events", "service.ranking:Integer=1000" },
         service = {LifecycleAction.class, ActivationListener.class})
public class PipelineWorkflowImportAction implements LifecycleAction, ActivationListener {

	private static Log _logger = LogFactoryUtil.getLog(PipelineWorkflowImportAction.class);
	private boolean delegateHandlerActivated = false;

	@Override
	public void processLifecycleEvent(LifecycleEvent lifecycleEvent) throws ActionException {
		_logger.debug("PipelineWorkflowImportAction called");	
	}

	 @Override
    public void onActivation() {
        _logger.info("DelegateHandler has been activated. Proceeding with pipeline import.");
        delegateHandlerActivated = true;
        importPipeline();
    }

    private void importPipeline() {
        if (delegateHandlerActivated) {
            PipelineImportHelper helper = new PipelineImportHelper();
            helper.importPipeline();
        } else {
            _logger.warn("Attempted to import pipeline before DelegateHandler activation.");
        }
    }

}