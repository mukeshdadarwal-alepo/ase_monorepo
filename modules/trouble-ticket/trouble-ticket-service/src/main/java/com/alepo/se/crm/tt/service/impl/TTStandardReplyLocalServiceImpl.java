package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.tt.model.TTStandardReply;
import com.alepo.se.crm.tt.service.base.TTStandardReplyLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the concrete implementation of the local service for TTStandardReply entities.
 *
 * This class implements the business logic to manage TTStandardReply entities, typically
 * interacting with the database. It extends the TTStandardReplyLocalServiceBaseImpl to
 * utilize common base functionality.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.tt.model.TTStandardReply", service = AopService.class)
public class TTStandardReplyLocalServiceImpl extends TTStandardReplyLocalServiceBaseImpl
{

    /**
     * Retrieves the TTStandardReply object based on the provided title.
     *
     * @param title The title of the TTStandardReply to retrieve.
     * @return The TTStandardReply object corresponding to the given title, or null if not
     *         found.
     * @throws SystemException if a system-level error occurs during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    public TTStandardReply getTTStandardReplyByTitle(String title) throws SystemException
    {
        return ttStandardReplyPersistence.fetchByTitle(title, CompanyThreadLocal.getCompanyId());
    }
}
