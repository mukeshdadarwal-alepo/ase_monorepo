<%@ include file="../init.jsp"%>

<alepo-core:div class="card">
      <h4 class="alepo-card-header generic-text-color">
         <alepo-core:message key="TROUBLE_TICKET_INFORMATION"/>
      </h4>
      <alepo-core:div class="alepo-card-body">
         <alepo-core:div class="container">
            <alepo-core:div class="accordion" id="tt-edit-accordion">
               <alepo-core:div class="card">
                  <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseTTEdit" aria-expanded="true">
                     <a class="accordion-toggle generic-text-color" data-toggle="collapse" href="#collapseTTEdit">
                        <liferay-ui:message key="TROUBLE_TICKET_INFORMATION"/>
                     </a>
                  </alepo-core:div>
                  <alepo-core:div id="collapseTTEdit" class="collapse show" data-parent="#tt-edit-accordion">
                     <alepo-core:div class="card-body">
                        <jsp:include page="troubleticket_edit.jsp" />
                     </alepo-core:div>
                  </alepo-core:div>
               </alepo-core:div>
               <alepo-core:div class="card">
                  <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseTTAttachment" aria-expanded="false">
                     <a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" href="#collapseTTAttachment">
                        <liferay-ui:message key="UPLOAD_ATTACHMENT"/>
                     </a>
                  </alepo-core:div>
                  <alepo-core:div id="collapseTTAttachment" class="collapse" data-parent="#tt-edit-accordion">
                     <alepo-core:div class="card-body">
                        <jsp:include page="troubleticket_attachment_list.jsp"/>
                     </alepo-core:div>
                  </alepo-core:div>
               </alepo-core:div>
               <alepo-core:div class="card">
                  <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseTTHistory" aria-expanded="false">
                     <a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" href="#collapseTTHistory">
                        <liferay-ui:message key="TROUBLE_TICKETS_HISTORY_LIST"/>
                     </a>
                  </alepo-core:div>
                  <alepo-core:div id="collapseTTHistory" class="collapse" data-parent="#tt-edit-accordion">
                     <alepo-core:div class="card-body">
                        <jsp:include page="troubletickethistory_list.jsp"/>
                     </alepo-core:div>
                  </alepo-core:div>
               </alepo-core:div>
            </alepo-core:div>
         </alepo-core:div>
      </alepo-core:div>
</alepo-core:div>