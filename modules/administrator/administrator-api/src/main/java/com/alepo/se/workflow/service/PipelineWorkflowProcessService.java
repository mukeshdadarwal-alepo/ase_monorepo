package com.alepo.se.workflow.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.custom.exception.ErrorCodeProcessorException;
import com.alepo.se.administrator.custom.exception.TransactionCommitExeception;
import com.alepo.se.administrator.pojo.TransactionCommitHandlerVO;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Transactional;

import org.osgi.annotation.versioning.ProviderType;


@ProviderType
/**
 * The PipelineWorkflowProcessService interface declares methods for managing and
 * executing workflows in a pipeline-based processing system.
 *
 * Implementations of this interface are expected to handle the orchestration of different
 * stages in a workflow, ensuring that each step is executed in the correct order and that
 * data is passed between stages as required. This interface is central to the modularity
 * and scalability of the processing pipeline.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface PipelineWorkflowProcessService
{

    public void process(TransactionCommitHandlerVO handlerObject)
            throws AlepoRollBackException, TransactionCommitExeception, ErrorCodeProcessorException;
}
