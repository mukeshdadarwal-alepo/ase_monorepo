<%@include file="banktypes.js.jsp"%>

<%
    Map<String, String> configSettings = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    String currencySymbol = configSettings.get("CurrencySymbol");
    double totalUserBalance = usersHistoryObject.getUserPaymentBalance();
    String userIndex = String.valueOf(usersHistoryObject.getUserIndex());
    String pushVariables = "appFilter=table.BankInstancesHistory.CrmSystemId:" + userIndex;
%>

<script type="text/javascript">
function renderImage(sharedBank) 
{
    if (sharedBank == 1) 
    {
      	return '<img src="/o/alepo-theme/images/ase/Group.png" />';
    } 
    else
    {
        return '';
    }
}

function prepareBalanceForDisplay(bankCategory, balance, isUnlimited) 
{
    if (!isUnlimited && isUnlimited !== "") return "";

    if (isUnlimited === "1") return "Unlimited";

    if (balance == null || balance === "" || parseFloat(balance) === 0) return "0";

    let balanceAmount = parseFloat(balance);
    const isNegative = balanceAmount < 0;
    if (isNegative) 
    {
        balanceAmount *= -1; 
    }

    // Convert balance based on category and check if conversion resulted in a negative value
    const convertedValue = convertSmallUnitToBigUnit(bankCategory, balanceAmount);
    const unitValue = getBankTypeUnitAndValue(bankCategory)[0];
    
    return (isNegative ? "-" : "") + convertedValue + " " + unitValue;
}
</script>

<alepo-core:div class="card customer360card banksAndBalancesCard col-md-12">
    <div class="customer-card-header">
        <h4>
            <liferay-ui:message key="BILL_BALANCES_AND_BANK"/>
        </h4>
    </div>
    <br>
    <div class="alepo-card-body">
        <div class="row">
            <div class="col-md-4 textWrap">
                <label>
                    <liferay-ui:message key="TOTAL_BALANCE"/>
                </label>
            </div>
            <div class="col-md-8 textWrap">
                <label for="userTotalBalance" style="display: block; text-align: left;">
                    <%= currencySymbol + " " + totalUserBalance %>
                </label>
            </div>
        </div>
     </div>
     <div class="h-line"></div>
     <alepo-datatable:datatable tableIdentifier="oTableBankInstancesHistory"
            datatableColumns="
                table.BankInstancesHistory.BankInstanceIndex,
                table.BankTypes.IsSharedBank,
                table.BankTypes.BankName,
                table.BankTypes.BankCategory,
                table.BankInstancesHistory.Balance,
                table.BankInstancesHistory.AccumulatedUsage,
                [d]table.BankInstancesHistory.ValidityDate,
                table.BankInstancesHistory.IsUnlimitedBank"
            queryId="bankinstanceshistory.list"
            languageKeyPrefix="DELETEDUSER360BANKSHISTORY"
            entityClass="<%= BankInstancesHistory.class.getName() %>"
            processorClass="<%= DataTableAjaxProcessor.class.getName() %>"
            sAjaxSource="<%=cleanResourceURL.toString() %>"
            sDom='<"alptabletop"l>r<"alptablewrapper"t>ip<"alptablebottom">'
            hiddenColumnsIndex="0,3,7"
            aaSorting="[[ 1, 'asc']]"
            sortedColumnIndex=""
            pushVariables="<%=pushVariables%>"
            addVisible="false"
            deleteVisible="false"
            showUpdateLink="false"
            showListCard="false"
            addUpdateWithPopup="false"
            bAutoWidth="false">

            <fnrender columnIndex="1">
                return renderImage(row['IsSharedBank']);
            </fnrender>
            <fnrender columnIndex="4">
                return prepareBalanceForDisplay(row['BankCategory'], row['Balance'], row['IsUnlimitedBank']);
            </fnrender>
            <fnrender columnIndex="5">
                return prepareBalanceForDisplay(row['BankCategory'], row['AccumulatedUsage'], row['IsUnlimitedBank']);
            </fnrender>
            <fnrender columnIndex="6">
                return toDateTimeFormat(row['ValidityDate']);
            </fnrender>
      </alepo-datatable:datatable>
</alepo-core:div>