package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.tt.model.TTReplyDept;
import com.alepo.se.crm.tt.service.base.TTReplyDeptLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides local service implementation for handling TTReplyDept entities. This class
 * implements the business logic to manage TTReplyDept entities, typically involving
 * database interaction through persistence layer.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.tt.model.TTReplyDept", service = AopService.class)
public class TTReplyDeptLocalServiceImpl extends TTReplyDeptLocalServiceBaseImpl
{

    /**
     * Retrieves a list of TTReplyDept entities associated with the given standard reply
     * index.
     *
     * @param ttStandardReplyIndex The index of the standard reply used to filter
     *            TTReplyDept entities.
     * @return A list of TTReplyDept entities that match the given standard reply index.
     * @throws SystemException if there is an error accessing the data.
     *
     * @AIGeneratedComment.
     */
    public List<TTReplyDept> getTTReplyDeptByStandardReplyIndex(long ttStandardReplyIndex) throws SystemException
    {
        return ttReplyDeptPersistence.findByttStandardReplyIndex(ttStandardReplyIndex, CompanyThreadLocal.getCompanyId());
    }
}
