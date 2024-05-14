package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.AffiliateHierarchy;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.extension.keycloak.KeycloakUtil;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;


@Component(service = RequestProcessorAbstract.class)
public class PasswordExpiryDaysbyScreenName extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(PasswordExpiryDaysbyScreenName.class);
    private final String SCREENNAME_QUERY_ID = "affiliatedetails.screenname";


    public PasswordExpiryDaysbyScreenName() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return getPasswordExpiryDaysbyScreenName(ctx);
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    private DelegateResponse getPasswordExpiryDaysbyScreenName(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        response.setStatusKey(operation, ResellerErrorCode.KEY_SUCCESS);
        if (ctx.containsKey("rowMap"))
        {
            Map<String, String>[] map = (Map<String, String>[]) ctx.getValue("rowMap");
            try
            {
                // TODO: resolve after liferay module migration
                Long noOfDayConfiguredInKeycloak = 0L;// Long.parseLong(KeycloakUtil.getInstance().getPasswordPolicy());
                String query = SqlQueriesUtil.getInstance().getQuery(SCREENNAME_QUERY_ID);
                query = query.replace("WHERE_CLAUSE", "screenName='" + ctx.getValue("screenName") + "'");
                logger.debug("Executing Query: " + query);
                List<Object> id = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 10);
                String userId = String.valueOf(id.get(0));
                logger.info("User's Userid: " + userId);
                SystemUserExtended sysext = SystemUserExtendedLocalServiceUtil.getSystemUserExtended(Long.valueOf(userId));
                // TODO: resolve after liferay module migration
                Long PasswordCreationDate = 0L;// Long.parseLong(KeyCloakUtil.getgetPasswordCreationDate(sysext.getKeycloakId()));
                Date crDate = new Date(PasswordCreationDate);
                logger.info("Password Creation Date: " + crDate);
                Date expDate = new Date(PasswordCreationDate + (noOfDayConfiguredInKeycloak * 86400000));
                SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
                String expiryDate = dateFormat.format(expDate);
                logger.info("Password Expiry Date: " + expiryDate);
                map[0].put("EXPIRYDATE", expiryDate);
                Long affiliateIndex = sysext.getAffiliateIndex();
                if (!"0".equals(String.valueOf(affiliateIndex)))
                {
                    AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateIndex);
                    String parentAffiliateIndex = "";
                    String parentAffiliateName = "";
                    String rootAffiliateIndex = "";
                    String rootAffiliateName = "";
                    if (!affiliateHierarchy.getIsRoot())
                    {
                        Affiliates parentAffiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateHierarchy.getParentAffiliateIndex());
                        parentAffiliateIndex = String.valueOf(parentAffiliate.getAffiliateIndex());
                        parentAffiliateName = parentAffiliate.getAffiliateName();
                        Affiliates rootAffiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateHierarchy.getRootParent());
                        rootAffiliateIndex = String.valueOf(rootAffiliate.getAffiliateIndex());
                        rootAffiliateName = rootAffiliate.getAffiliateName();
                    }
                    logger.info("Parent Affiliate : index-" + parentAffiliateIndex + ", name-" + parentAffiliateName);
                    logger.info("Root Affiliate : index-" + rootAffiliateIndex + ", name-" + rootAffiliateName);
                    map[0].put("PARENTAFFILIATEINDEX", parentAffiliateIndex);
                    map[0].put("PARENTAFFILIATENAME", parentAffiliateName);
                    map[0].put("ROOTAFFILIATEINDEX", rootAffiliateIndex);
                    map[0].put("ROOTAFFILIATENAME", rootAffiliateName);
                }
            }
            catch (SystemException | PortalException | NumberFormatException e)
            {
                logger.error("Error while fetching the expiry date" + e.getMessage());
            }
            response.setValue("rowMap", map);
        }
        return response;
    }
}
