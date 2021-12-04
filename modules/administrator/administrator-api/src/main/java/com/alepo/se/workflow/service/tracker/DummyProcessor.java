package com.alepo.se.workflow.service.tracker;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

public class DummyProcessor extends RequestProcessorAbstract {

	public DummyProcessor(String configurationParam, boolean checkProperty) throws AlepoCustomException {
		super(configurationParam, checkProperty);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected DelegateResponse processRequest(DelegateContext ctx) {
		// TODO Auto-generated method stub
		return null;
	}

}
