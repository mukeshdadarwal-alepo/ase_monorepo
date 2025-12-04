package com.alepo.se.crm.inventory.service.impl;

import com.alepo.se.crm.inventory.service.base.DispatchOrderLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;

import org.osgi.service.component.annotations.Component;


/**
 * The DispatchOrderLocalServiceImpl class extends the DispatchOrderLocalServiceBaseImpl
 * to provide the business logic for dispatching orders within a local context. This
 * service implementation contains methods for creating, updating, deleting, and querying
 * dispatch orders specific to the local environment. It is intended to be used where
 * local business rules and processing are required for order dispatch management.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.inventory.model.DispatchOrder", service = AopService.class)
public class DispatchOrderLocalServiceImpl extends DispatchOrderLocalServiceBaseImpl
{
}