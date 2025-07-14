package com.alepo.se.crm.subscriber.web;

import com.alepo.se.crm.billing.model.UserAccumulateDays;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberAccount;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.UserBankLog;
import com.liferay.portal.kernel.portlet.LiferayWindowState;
import com.liferay.portal.kernel.portlet.PortletURLFactoryUtil;
import com.liferay.portal.kernel.service.LayoutLocalServiceUtil;
import com.liferay.portal.kernel.theme.ThemeDisplay;

import javax.portlet.PortletRequest;
import javax.portlet.PortletURL;
import javax.portlet.WindowState;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

/**
 * Helper class to generate PortletURLs for Account Summary page.
 * This class reduces the JSP compilation size by moving URL generation logic to Java.
 */
public class AccountSummaryUrlHelper {
    
    private final HttpServletRequest request;
    private final ThemeDisplay themeDisplay;
    private final String recId;
    private final String userId;
    private final long subscriberIndex;
    private final long productIndex;
    private final long layoutGroupId;
    
    public AccountSummaryUrlHelper(HttpServletRequest request, ThemeDisplay themeDisplay, 
                                   String recId, Subscriber subscriber) {
        this.request = request;
        this.themeDisplay = themeDisplay;
        this.recId = recId;
        this.userId = subscriber.getSubscriberId();
        this.subscriberIndex = subscriber.getSubscriberIndex();
        this.productIndex = subscriber.getProductIndex();
        this.layoutGroupId = themeDisplay.getLayout().getGroupId();
    }
    
    /**
     * Generates all URLs needed for the account summary page
     * @return Map of URL name to PortletURL
     */
    public Map<String, PortletURL> generateAllUrls() {
        Map<String, PortletURL> urls = new HashMap<>();
        
        // Quick action URLs
        urls.put("openDeletePopup", createOpenDeletePopupUrl());
        urls.put("extendExpiryDate", createExtendExpiryDateUrl());
        urls.put("barUnBarAAA", createBarUnBarAAAUrl());
        urls.put("barUnBarICMS", createBarUnBarICMSUrl());
        urls.put("updateVolumeQuota", createUpdateVolumeQuotaUrl());
        urls.put("blockUnBlock", createBlockUnBlockUrl());
        urls.put("freezeUnFreeze", createFreezeUnFreezeUrl());
        urls.put("approveAccount", createApproveAccountUrl());
        urls.put("approvePaymentPending", createApprovePaymentPendingUrl());
        urls.put("revokeSuspendDunning", createRevokeSuspendDunningUrl());
        urls.put("resumeDunning", createResumeDunningUrl());
        urls.put("removeDunning", createRemoveDunningUrl());
        
        // Payment and billing URLs
        urls.put("postPayment", createPostPaymentUrl());
        urls.put("viewTransactions", createViewTransactionsUrl());
        urls.put("viewInvoice", createViewInvoiceUrl());
        urls.put("viewPayment", createViewPaymentUrl());
        urls.put("balanceAdjustment", createBalanceAdjustmentUrl());
        urls.put("generateProformaInvoice", createGenerateProformaInvoiceUrl());
        
        // Bank and wallet URLs
        urls.put("editBank", createEditBankUrl());
        urls.put("editWallet", createEditWalletUrl());
        urls.put("editWalletStatement", createEditWalletStatementUrl());
        urls.put("bankStatement", createBankStatementUrl());
        urls.put("validityStatement", createValidityStatementUrl());
        urls.put("bankAdjust", createBankAdjustUrl());
        urls.put("bankValidityAdjust", createBankValidityAdjustUrl());
        urls.put("showExpiredBanks", createShowExpiredBanksUrl());
        
        // Plan and service URLs
        urls.put("changePlan", createChangePlanUrl());
        urls.put("changeEOP", createChangeEOPUrl());
        urls.put("changePlanEOPInfo", createChangePlanEOPInfoUrl());
        urls.put("revokeChangePlanEOP", createRevokeChangePlanEOPUrl());
        urls.put("terminateContract", createTerminateContractUrl());
        urls.put("purchaseContract", createPurchaseContractUrl());
        
        // Credit and points URLs
        urls.put("creditTransfer", createCreditTransferUrl());
        urls.put("creditTransferHistory", createCreditTransferHistoryUrl());
        urls.put("redeem", createRedeemUrl());
        urls.put("redeemHistory", createRedeemHistoryUrl());
        urls.put("rewardPointRedeem", createRewardPointRedeemUrl());
        urls.put("rewardPointStatement", createRewardPointStatementUrl());
        urls.put("SOSCredit", createSOSCreditUrl());
        
        // Other URLs
        urls.put("refillByPhysicalVoucher", createRefillByPhysicalVoucherUrl());
        urls.put("voucherRefillByOffer", createVoucherRefillByOfferUrl());
        urls.put("manageSharing", createManageSharingUrl());
        urls.put("recurringGift", createRecurringGiftUrl());
        urls.put("applyOTCChargeView", createApplyOTCChargeViewUrl());
        urls.put("listOTCCharges", createListOTCChargesUrl());
        urls.put("revokeFinalizeUrl", createRevokeFinalizeUrl());
        
        return urls;
    }
    
    // Individual URL creation methods
    
    private PortletURL createOpenDeletePopupUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/deleteUsers.jsp");
        url.setParameter("CMD", "OpenDeletePopup");
        url.setParameter("recId", recId);
        url.setParameter("from360", "true");
        url.setParameter("MBRUSER", "notmbr");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createExtendExpiryDateUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/extendexpirydate.jsp");
        url.setParameter("CMD", "expiryform");
        url.setParameter("recId", recId);
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createBarUnBarAAAUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/barUnBarAAA.jsp");
        url.setParameter("CMD", "barUnBarAAA");
        url.setParameter("recId", recId);
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createBarUnBarICMSUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/barUnBarICMS.jsp");
        url.setParameter("CMD", "barUnBarICMS");
        url.setParameter("recId", recId);
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createUpdateVolumeQuotaUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/updateVolumeQuota.jsp");
        url.setParameter("CMD", "updateVolumeQuota");
        url.setParameter("recId", recId);
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createBlockUnBlockUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/blockUnBlockUser.jsp");
        url.setParameter("userIndex", recId);
        url.setParameter("recId", userId);
        url.setParameter("subscriberId", userId);
        url.setParameter("CMD", "blockUnBlockUserForm");
        url.setParameter("mode", "replace");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createFreezeUnFreezeUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/freezeUnFreezeUser.jsp");
        url.setParameter("userIndex", recId);
        url.setParameter("recId", userId);
        url.setParameter("subscriberId", userId);
        url.setParameter("CMD", "freezeUnFreezeURLForm");
        url.setParameter("mode", "replace");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createPostPaymentUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/postpayment/postpayment_form.jsp");
        url.setParameter("recId", String.valueOf(subscriberIndex));
        url.setParameter("CMD", "form");
        url.setParameter("autoRenew", "1");
        url.setParameter("userId", userId);
        url.setParameter("userType", "1");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createViewTransactionsUrl() {
        try {
            String portletName = "viewFinancialStatements_WAR_billing";
            long plid = LayoutLocalServiceUtil.getDefaultPlid(layoutGroupId, true, portletName);
            PortletURL url = PortletURLFactoryUtil.create(request, portletName, plid, PortletRequest.RENDER_PHASE);
            url.setParameter("mvcPath", "/viewFinancialStatements/viewFinancialStatement_list.jsp");
            url.setParameter("userId", userId);
            url.setParameter("CMD", "view");
            setPopupWindow(url);
            return url;
        } catch (Exception e) {
            return null;
        }
    }
    
    private PortletURL createViewInvoiceUrl() {
        try {
            String portletName = "viewinvoice_WAR_billing";
            long plid = LayoutLocalServiceUtil.getDefaultPlid(layoutGroupId, true, portletName);
            PortletURL url = PortletURLFactoryUtil.create(request, portletName, plid, PortletRequest.RENDER_PHASE);
            url.setParameter("mvcPath", "/viewinvoice/viewinvoice_list.jsp");
            url.setParameter("userIndex", String.valueOf(subscriberIndex));
            url.setParameter("from360", "true");
            url.setParameter("userType", "1");
            url.setParameter("userId", userId);
            setPopupWindow(url);
            return url;
        } catch (Exception e) {
            return null;
        }
    }
    
    private PortletURL createViewPaymentUrl() {
        try {
            String portletName = "Payments_WAR_billing";
            long plid = LayoutLocalServiceUtil.getDefaultPlid(layoutGroupId, true, portletName);
            PortletURL url = PortletURLFactoryUtil.create(request, portletName, plid, PortletRequest.RENDER_PHASE);
            url.setParameter("mvcPath", "/paymentlogs/paymentlogs_view.jsp");
            url.setParameter("userId", userId);
            url.setParameter("userIndex", String.valueOf(subscriberIndex));
            url.setParameter("recId", String.valueOf(subscriberIndex));
            url.setParameter("isFromCust360", "true");
            url.setParameter("CMD", "view");
            setPopupWindow(url);
            return url;
        } catch (Exception e) {
            return null;
        }
    }
    
    private PortletURL createBalanceAdjustmentUrl() {
        try {
            String portletName = "ManualBilling_WAR_billing";
            long plid = LayoutLocalServiceUtil.getDefaultPlid(layoutGroupId, true, portletName);
            PortletURL url = PortletURLFactoryUtil.create(request, portletName, plid, PortletRequest.RENDER_PHASE);
            url.setParameter("mvcPath", "/balanceadjustment/balanceadjustment_form.jsp");
            url.setParameter("recId", String.valueOf(subscriberIndex));
            url.setParameter("CMD", "form");
            url.setParameter("userId", userId);
            setPopupWindow(url);
            return url;
        } catch (Exception e) {
            return null;
        }
    }
    
    private PortletURL createEditBankUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/bankcrdb/bankcrdb_form.jsp");
        url.setParameter("CMD", "form");
        url.setParameter("isFromCust360", "true");
        url.setParameter("userId", userId);
        url.setParameter("bankInstanceIndex", "bankInstanceValue");
        return url;
    }
    
    private PortletURL createEditWalletUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/bankcrdb/bankcrdb_form.jsp");
        url.setParameter("CMD", "form");
        url.setParameter("isFromCust360", "true");
        url.setParameter("userId", userId);
        url.setParameter("bankInstanceIndex", "bankInstanceValue");
        return url;
    }
    
    private PortletURL createEditWalletStatementUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/bankcrdb/bankcrdb_view.jsp");
        url.setParameter("CMD", "view");
        url.setParameter("isFromCust360", "true");
        url.setParameter("userId", userId);
        url.setParameter("userType", "1");
        return url;
    }
    
    private PortletURL createBankStatementUrl() {
        try {
            String portletName = "customerview_WAR_billing";
            long plid = LayoutLocalServiceUtil.getDefaultPlid(layoutGroupId, true, portletName);
            PortletURL url = PortletURLFactoryUtil.create(request, portletName, plid, PortletRequest.RENDER_PHASE);
            url.setParameter("CMD", "view");
            url.setParameter("mvcPath", "/bankcrdbview/bankcrdbview_view.jsp");
            url.setParameter("ENTITY", UserBankLog.class.getName());
            url.setParameter("userId", userId);
            setPopupWindow(url);
            return url;
        } catch (Exception e) {
            return null;
        }
    }
    
    private PortletURL createValidityStatementUrl() {
        try {
            String portletName = "useraccumulatedays_WAR_billing";
            long plid = LayoutLocalServiceUtil.getDefaultPlid(layoutGroupId, true, portletName);
            PortletURL url = PortletURLFactoryUtil.create(request, portletName, plid, PortletRequest.RENDER_PHASE);
            url.setParameter("CMD", "view");
            url.setParameter("mvcPath", "/useraccumulatedays/useraccumulatedays_view.jsp");
            url.setParameter("ENTITY", UserAccumulateDays.class.getName());
            url.setParameter("userId", userId);
            url.setParameter("bankName", "");
            setPopupWindow(url);
            return url;
        } catch (Exception e) {
            return null;
        }
    }
    
    private PortletURL createChangePlanUrl() {
        try {
            String portletName = "changeproductnow_WAR_subscribermanagement";
            long plid = LayoutLocalServiceUtil.getDefaultPlid(layoutGroupId, true, portletName);
            PortletURL url = PortletURLFactoryUtil.create(request, portletName, plid, PortletRequest.RENDER_PHASE);
            url.setParameter("mvcPath", "/changeproductnow/changeproductnow_form.jsp");
            url.setParameter("subscriberIndex", String.valueOf(subscriberIndex));
            url.setParameter("productIndex", String.valueOf(productIndex));
            url.setParameter("CMD", "changeproductnow");
            setPopupWindow(url);
            return url;
        } catch (Exception e) {
            return null;
        }
    }
    
    private PortletURL createGenerateProformaInvoiceUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/proformaInvoice.jsp");
        url.setParameter("recId", String.valueOf(subscriberIndex));
        url.setParameter("subscriberId", userId);
        url.setParameter("CMD", "proformainvoice");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createBankAdjustUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/bankcrdb/bankcrdb_form.jsp");
        url.setParameter("CMD", "form");
        url.setParameter("isFromCust360", "true");
        url.setParameter("userIndex", String.valueOf(subscriberIndex));
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createChangeEOPUrl() {
        try {
            String portletName = "changeproducteop_WAR_subscribermanagement";
            long plid = LayoutLocalServiceUtil.getDefaultPlid(layoutGroupId, true, portletName);
            PortletURL url = PortletURLFactoryUtil.create(request, portletName, plid, PortletRequest.RENDER_PHASE);
            url.setParameter("mvcPath", "/changeproductendofperiod/changeproductendofperiod_form.jsp");
            url.setParameter("userIndex", String.valueOf(subscriberIndex));
            url.setParameter("productIndex", String.valueOf(productIndex));
            url.setParameter("CMD", "eopform");
            setPopupWindow(url);
            return url;
        } catch (Exception e) {
            return null;
        }
    }
    
    private PortletURL createChangePlanEOPInfoUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/changeproductendofperiod/changeproductEOPdetails.jsp");
        url.setParameter("userIndex", String.valueOf(subscriberIndex));
        url.setParameter("userId", userId);
        url.setParameter("recId", recId);
        url.setParameter("productIndex", String.valueOf(productIndex));
        url.setParameter("CMD", "changeproducteopdetails");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createRevokeChangePlanEOPUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/changeproductendofperiod/revokeproductchangeeop_view.jsp");
        url.setParameter("userIndex", String.valueOf(subscriberIndex));
        url.setParameter("productIndex", "0");
        url.setParameter("CMD", "revokeplaneopform");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createRefillByPhysicalVoucherUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/voucherRefill/physicalVoucherRefill.jsp");
        url.setParameter("subscriberIndex", String.valueOf(subscriberIndex));
        url.setParameter("subscriberId", userId);
        url.setParameter("CMD", "physicalVoucherRefill");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createVoucherRefillByOfferUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/voucherRefill/voucherRefillByOffer.jsp");
        url.setParameter("subscriberIndex", recId);
        url.setParameter("subscriberId", userId);
        url.setParameter("planIndex", String.valueOf(productIndex));
        url.setParameter("CMD", "voucherRefillByOffer");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createSOSCreditUrl() {
        try {
            String portletName = "creditLineStatement_WAR_subscribermanagement";
            long plid = LayoutLocalServiceUtil.getDefaultPlid(layoutGroupId, true, portletName);
            PortletURL url = PortletURLFactoryUtil.create(request, portletName, plid, PortletRequest.RENDER_PHASE);
            url.setParameter("mvcPath", "/creditLinePurchase/creditLinePurchase_list.jsp");
            url.setParameter("subscriberIndex", recId);
            url.setParameter("subscriberId", userId);
            url.setParameter("CMD", "view");
            setPopupWindow(url);
            return url;
        } catch (Exception e) {
            return null;
        }
    }
    
    private PortletURL createManageSharingUrl() {
        try {
            String portletName = "manageSharing_WAR_subscribermanagement";
            long plid = LayoutLocalServiceUtil.getDefaultPlid(layoutGroupId, true, portletName);
            PortletURL url = PortletURLFactoryUtil.create(request, portletName, plid, PortletRequest.RENDER_PHASE);
            url.setParameter("mvcPath", "/manageSharing/childSharedLimits_list.jsp");
            url.setParameter("subscriberIndex", recId);
            url.setParameter("subscriberId", userId);
            url.setParameter("CMD", "view");
            setPopupWindow(url);
            return url;
        } catch (Exception e) {
            return null;
        }
    }
    
    private PortletURL createBankValidityAdjustUrl() {
        try {
            String portletName = "useraccumulatedays_WAR_billing";
            long plid = LayoutLocalServiceUtil.getDefaultPlid(layoutGroupId, true, portletName);
            PortletURL url = PortletURLFactoryUtil.create(request, portletName, plid, PortletRequest.RENDER_PHASE);
            url.setParameter("mvcPath", "/useraccumulatedays/useraccumulatedays_form.jsp");
            url.setParameter("userId", userId);
            url.setParameter("ENTITY", UserAccumulateDays.class.getName());
            url.setParameter("isFromCust360", "true");
            url.setParameter("CMD", "form");
            setPopupWindow(url);
            return url;
        } catch (Exception e) {
            return null;
        }
    }
    
    private PortletURL createShowExpiredBanksUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/accountsummary_includes/expiredBanksList.jsp");
        url.setParameter("recId", String.valueOf(subscriberIndex));
        url.setParameter("CMD", "ShowExpiredBanks");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createRecurringGiftUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/accountsummary_includes/recurringGiftList.jsp");
        url.setParameter("recId", String.valueOf(subscriberIndex));
        url.setParameter("CMD", "RecurringGift");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createRewardPointRedeemUrl() {
        try {
            String portletName = "rewardPointStatement_WAR_subscribermanagement";
            long plid = LayoutLocalServiceUtil.getDefaultPlid(layoutGroupId, true, portletName);
            PortletURL url = PortletURLFactoryUtil.create(request, portletName, plid, PortletRequest.RENDER_PHASE);
            url.setParameter("mvcPath", "/rewardStatement/pointsredemption_form.jsp");
            url.setParameter("CMD", "form");
            url.setParameter("userId", userId);
            setPopupWindow(url);
            return url;
        } catch (Exception e) {
            return null;
        }
    }
    
    private PortletURL createRewardPointStatementUrl() {
        try {
            String portletName = "rewardPointStatement_WAR_subscribermanagement";
            long plid = LayoutLocalServiceUtil.getDefaultPlid(layoutGroupId, true, portletName);
            PortletURL url = PortletURLFactoryUtil.create(request, portletName, plid, PortletRequest.RENDER_PHASE);
            url.setParameter("mvcPath", "/rewardStatement/rewardstatement_list.jsp");
            url.setParameter("CMD", "view");
            url.setParameter("userId", userId);
            setPopupWindow(url);
            return url;
        } catch (Exception e) {
            return null;
        }
    }
    
    private PortletURL createApproveAccountUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/approveAccount.jsp");
        url.setParameter("userIndex", recId);
        url.setParameter("recId", userId);
        url.setParameter("CMD", "approveAccount");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createApprovePaymentPendingUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/approvePaymentPending.jsp");
        url.setParameter("userIndex", recId);
        url.setParameter("recId", userId);
        url.setParameter("CMD", "approvePaymentPending");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createRevokeSuspendDunningUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/revokeSuspendDunning.jsp");
        url.setParameter("userIndex", recId);
        url.setParameter("recId", userId);
        url.setParameter("CMD", "revokeSuspendDunning");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createResumeDunningUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/resumeDunning.jsp");
        url.setParameter("userIndex", recId);
        url.setParameter("recId", userId);
        url.setParameter("CMD", "resumeDunning");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createRemoveDunningUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/removeDunning.jsp");
        url.setParameter("userIndex", recId);
        url.setParameter("recId", userId);
        url.setParameter("CMD", "removeDunning");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createTerminateContractUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/contract/terminateContract_view.jsp");
        url.setParameter("subscriberIndex", String.valueOf(subscriberIndex));
        url.setParameter("contractIndex", String.valueOf(subscriberIndex)); // This needs to be passed separately
        url.setParameter("CMD", "terminateContractView");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createPurchaseContractUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/contract/purchaseContract_view.jsp");
        url.setParameter("subscriberIndex", String.valueOf(subscriberIndex));
        url.setParameter("CMD", "purchaseContractView");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createApplyOTCChargeViewUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/applyOTCChargeView.jsp");
        url.setParameter("subscriberId", userId);
        url.setParameter("CMD", "applyOTCChargeView");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createListOTCChargesUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/listOTCCharges.jsp");
        url.setParameter("subscriberId", userId);
        url.setParameter("CMD", "listOTCCharges");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createCreditTransferUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/paymentResponsible.jsp");
        url.setParameter("CMD", "creditTransfer");
        url.setParameter("userId", userId);
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createCreditTransferHistoryUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/paymentResponsible.jsp");
        url.setParameter("CMD", "creditTransferHistory");
        url.setParameter("sourceUserId", userId);
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createRedeemUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/ase/pointsredemption_action");
        url.setParameter("CMD", "pointsredemption");
        url.setParameter("userId", userId);
        url.setParameter("bankInstanceValue", "bankInstanceValue");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createRedeemHistoryUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/ase/pointsredemption_action");
        url.setParameter("CMD", "pointsredemptionhistory");
        url.setParameter("userIndex", String.valueOf(subscriberIndex));
        url.setParameter("isFromCust360", "true");
        setPopupWindow(url);
        return url;
    }
    
    private PortletURL createRevokeFinalizeUrl() {
        PortletURL url = createRenderUrl();
        url.setParameter("mvcPath", "/360customerview/accountsummary/revokeFinalisation.jsp");
        url.setParameter("recId", String.valueOf(subscriberIndex));
        url.setParameter("userId", userId);
        setPopupWindow(url);
        return url;
    }
    
    // Helper methods
    
    private PortletURL createRenderUrl() {
        return PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
                                           themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    }
    
    private void setPopupWindow(PortletURL url) {
        try {
            url.setWindowState(LiferayWindowState.POP_UP);
        } catch (Exception e) {
            // Log error if needed
        }
    }
    
    /**
     * Creates edit subscriber account URL
     */
    public PortletURL createEditSubscriberAccountUrl(SubscriberAccount subscriberAccount) {
        PortletURL url = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
                                                      themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
        url.setParameter("CMD", subscriberAccount == null ? "addSubscriberAccount" : "updateSubscriberAccount");
        url.setParameter("SubscriberIndex", String.valueOf(subscriberIndex));
        url.setParameter("ENTITY", SubscriberAccount.class.getName());
        if (subscriberAccount != null) {
            url.setParameter("accountIndex", String.valueOf(subscriberAccount.getAccountIndex()));
        }
        return url;
    }
    
    /**
     * Creates edit itemized bill URL
     */
    public PortletURL createEditItemizedBillUrl() {
        PortletURL url = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
                                                      themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
        url.setParameter("CMD", "UpdateAccountInformation");
        url.setParameter("SubscriberIndex", String.valueOf(subscriberIndex));
        url.setParameter("ENTITY", Subscriber.class.getName());
        return url;
    }
}