<%@page import="com.alepo.se.administrator.portlet.helper.audit.*"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@ include file="../init.jsp"%>
<%
	List<AuditTrailDetailVO> items = new ArrayList<AuditTrailDetailVO>();
	if( request.getAttribute("auditTrailDetailList") != null ) {
		items = (List<AuditTrailDetailVO>)request.getAttribute("auditTrailDetailList");
	}

	PortletURL renderBackURL = renderResponse.createRenderURL();
%>
<script type="text/javascript">
	jQuery(document).ready(function() {
		oTableAuditTrail = jQuery('#audit_trail_detail').DataTable({
			"sPaginationType": "full_numbers",
			"sDom": '<"alptabletop"><"alptablebottom">',
			"autoWidth": false,
			"order": [[ 1, "asc" ]]
		});
	});
</script>
<div class="card">
  <h4 class="alepo-card-header generic-text-color"><liferay-ui:message key="AUDIT_TRAIL_DETAIL"/></h4>
  <div class="alepo-card-body">
    <div class="row px-4">
		<div class="col-md-12 pb-2">
			<table class="taglib-search-iterator" id="audit_trail_detail" width="90%" border="1">
				<tr class="portlet-section-header results-header">
					<TH style="height: 25px;"><FONT FACE="Verdana,Arial,Serif,Tahoma" SIZE="1" CLASS="small"><B>Column Name</B></FONT></TH>
					<TH style="height: 25px;"><FONT FACE="Verdana,Arial,Serif,Tahoma" SIZE="1" CLASS="small"><B>Column Value</B></FONT></TH>
				</tr>
				<%
				int i=0;
				for(AuditTrailDetailVO atd:items){ 
					if(atd.getColumn_name().equalsIgnoreCase("encryptedPassword")){
						continue;
					}	
				%>
				
				<tr class="portlet-section-body results-row <%= (i%2) == 0 ? "alt" : "" %>">
					<td style="height: 25px;"><%=atd.getColumn_name() %></td>
					<td style="height: 25px;"><%=atd.getColumn_value() %></td>
				</tr>
				<%
				i++;
				} %>
			</table>
		</div>
	</div>
	<div class="actions alepo-card-footer pt-3 mr-0 pr-0">
		<button type="button" class="cancel-button" onClick="location.href='<%=renderBackURL.toString()%>'"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key='CANCEL'/>
		</button>
	</div>
  </div>
</div>