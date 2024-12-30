
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.subscriber.enums.PortStatus" %>

<%
       // Create a map for port status values
       Map<String, String> portStatusMaps = new HashMap<String, String>();
       PortStatus[] portStatusValues = PortStatus.values();
       for (PortStatus status : portStatusValues) {
           portStatusMaps.put(status.getIntValue().toString(), status.getFormattedName());
       }
%>

<script type="text/javascript">
       var portStatusMap = new Map();

       function toCamelCase(str){
           return str.replace(/_/g, " ").toLowerCase().replace(/(?:(^.)|(\s+.))/g, function(match) {
               return match.charAt(match.length-1).toUpperCase();
           });
       }

       jQuery(document).ready(function() {
           <%
             for (PortStatus portStatus : portStatusValues)
             {
                %>
                    portStatusMap.set('<%=portStatus.getIntValue().toString()%>','<%=portStatus.toString()%>');
                <%}
           %>
       });
</script>

<alepo-datatable:datatable tableIdentifier="oTablePortRequest"
       datatableColumns="
           table.portrequests.portRequestId,
           table.portrequests.customerFirstname,
           table.portrequests.customerLastname,
           table.portrequests.subscriberId,
           table.portrequests.numberToPort,
           table.portrequests.portStatus,
           table.portrequests.portDirection,
           table.portrequests.requestedPortDate,
           table.portrequests.lastModifiedDate,
           table.portrequests.rejectionReason,
           table.portrequests.transactionId,
           table.portrequests.currentProviderId,
           table.portrequests.currentProviderName,
           table.portrequests.accountNumber,
           table.portrequests.email,
           table.portrequests.contactNumber,
           table.portrequests.validationPIN,
           table.portrequests.addressLine1,
           table.portrequests.addressLine2,
           table.portrequests.city,
           table.portrequests.state,
           table.portrequests.postalCode,
           table.portrequests.country,
           table.portrequests.deviceId,
           table.portrequests.cancelDependencies,
           table.portrequests.preferredWindow,
           table.portrequests.dealerName,
           table.portrequests.dealerContact,
           table.portrequests.dealerContactNo,
           table.portrequests.customField1,
           table.portrequests.customField2,
           table.portrequests.customField3,
           table.portrequests.customField4,
           table.portrequests.customField5,
           table.portrequests.customNumField1,
           table.portrequests.customNumField2,
           table.portrequests.customNumField3,
           table.portrequests.customNumField4,
           table.portrequests.customNumField5,
           table.portrequests.customDateField1,
           table.portrequests.customDateField2,
           table.portrequests.customDateField3,
           table.portrequests.customDateField4,
           table.portrequests.customDateField5"
       searchColumns="
		   table.portrequests.portRequestId,
		   table.portrequests.customerFirstname,
		   table.portrequests.subscriberId,
		   table.portrequests.numberToPort,
           table.portrequests.portStatus,
           table.portrequests.rejectionReason"
       queryId="PORTREQUESTS.LIST"
       entityClass="<%=PortRequests.class.getName()%>"
       processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
       languageKeyPrefix="PORTREQUEST"
       sAjaxSource="<%=cleanResourceURL.toString() %>"
       deleteVisible="false"
       addVisible="false"
       showUpdateLink="false"
       addUpdateWithPopup="false"
       usePostMethod="true"
       hiddenColumnsIndex="2,6,7,8,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38,39,40,41,42,43">
       <searchColumnCriterias columnName="table.portrequests.portStatus">
       </searchColumnCriterias>
       <searchColumnValues columnName="table.portrequests.portStatus">
        <%= SearchCriteriasHelper.getCriteriaByMap(portStatusMaps, true)%>
       </searchColumnValues>
        <fnrender columnIndex="5">
            var state = toCamelCase(portStatusMap.get(row['portStatus']));
            return '<span class='+ state +' >'+ state +'</span>';
        </fnrender>
</alepo-datatable:datatable>