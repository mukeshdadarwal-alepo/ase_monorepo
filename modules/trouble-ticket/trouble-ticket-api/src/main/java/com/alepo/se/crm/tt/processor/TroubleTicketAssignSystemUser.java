package com.alepo.se.crm.tt.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.tt.constants.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.model.TTSubcategoryDept;
import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;
import com.alepo.se.crm.tt.service.TTSubcategoryDeptLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Handles the assignment of system users to trouble tickets within the ticketing system.
 *
 * This class extends RequestProcessorAbstract to provide specific implementations for
 * assigning system users to trouble tickets. It ensures that tickets are properly
 * assigned to users while maintaining the integrity of the assignment process.
 *
 * The processor checks for existing ticket ownership before making new assignments,
 * preventing unintended overwrites of existing assignments. It also handles the
 * assignment of affiliate indices when necessary.
 *
 * @AIGeneratedComment.
 */
@Component(service = RequestProcessorAbstract.class)
public class TroubleTicketAssignSystemUser extends RequestProcessorAbstract
{

    /**
     * Initializes a new instance of the TroubleTicketAssignSystemUser class. This
     * constructor sets up the necessary state for processing ticket assignments.
     *
     * @throws AlepoCustomException if there is an error during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public TroubleTicketAssignSystemUser() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request to assign a system user to a trouble ticket. This
     * method serves as the main entry point for handling ticket assignment requests.
     *
     * The method performs the following operations: - Checks for an existing ticket owner
     * - Assigns the current user as the ticket owner if no owner exists - Updates the
     * affiliate index if specified - Returns a delegate response indicating the success
     * or failure of the operation
     *
     * @param ctx The delegate context containing the request details and necessary
     *            information for processing the assignment.
     * @return The DelegateResponse object containing the result of the assignment
     *         operation.
     *
     *         operation.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_SUCCESS);
        String existingTicketOwner = ctx.getStringValue("ticketOwner");
        String assignedAffiliateIndex = ctx.getStringValue("assignedAffiliateIndex");
        String subCategoryIndex = ctx.getStringValue("ttsubcategoryindex");
        long categoryIndex = Long.parseLong(subCategoryIndex);
        String ticketCategory = ctx.getStringValue("ttcategoryindex");
        long ticketCategoryIndex = Long.parseLong(ticketCategory);
        // Only set ticketOwner if it's null or blank
        if (existingTicketOwner == null || existingTicketOwner.isBlank())
        {
            long userIndex = UserObjectThreadLocal.getObject().getUser().getUserId();
            ctx.setValue("ticketOwner", userIndex);
        }
        try
        {
            TroubleTicketSubcategory ttSubCategory = TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(categoryIndex);
            if (!ctx.containsKey("assignedAffiliateIndex"))
            {
                List<TTSubcategoryDept> departments = TTSubcategoryDeptLocalServiceUtil.findByCategoryDepartment(ticketCategoryIndex);
                TTSubcategoryDept firstDepartment = departments.get(0);
                ctx.setValue("userGroupIndex", firstDepartment.getTtUserGroupIndex());
                logger_.debug("Department: " + firstDepartment.getTtUserGroupIndex());
            }
            if (!ctx.containsKey("priority"))
            {
                ctx.setValue("priority", ttSubCategory.getTtSubcategoryPriority());
            }
            if (!ctx.containsKey("severity"))
            {
                ctx.setValue("severity", ttSubCategory.getTtSubcategorySeverity());
            }
        }
        catch (PortalException e)
        {
            logger_.error(e);
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNKNOWN_ERROR);
        }
        return delegateResponse;
    }
}
