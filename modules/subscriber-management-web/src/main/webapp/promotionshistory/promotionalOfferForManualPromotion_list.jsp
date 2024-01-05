<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>

<%@page import="com.alepo.product.ase.model.PromotionalOffer"%>

<%
	String userIndex2 = "0";
	if(request.getAttribute("userIndex") != null)
	{
		userIndex2 = (String)request.getAttribute("userIndex");
	}
	
	String strutsPath = "/ase/manualpromotion_action";
   	
	PortletURL offerURL = renderResponse.createActionURL();    
    offerURL.setParameter("struts_action", strutsPath); 
    offerURL.setParameter("CMD", "offer"); 
    offerURL.setParameter("recId", "recId_value"); 
    offerURL.setParameter("userIndex", userIndex2);
    
    int countColumn = 0;
%>

<script type="text/javascript">
	function renderAjax(renderURL)
	{
		renderURL = renderURL + "&"+ "<%=plns%>"+"ENTITY="+"<%=PromotionalOffer.class.getName() %>";
		$.ajax({
			url:  renderURL,
			type: 'POST',
			dataType: 'json',
			beforeSend: function()
			{
				$('.response').remove();
				return true;
			},
			success:    function(data) 
			{
				if(data.statusCode == 0)
				{
					$('#alepo-promotionalOffer-list').before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
					//$('#cancel-button').click();
				}
				else
				{
					$("#alepo-promotionalOffer-list").before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
					//$('.cancel-button').click();
				}
			}
		});
	}
	
	$('.cancel-button').click(function()
	{
		Liferay.Popup.close(this);
	});
	
	var oTablePromotionalOffer
	jQuery(document).ready(function() {
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTablePromotionalOffer = jQuery('#alepo-promotionalOffer-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) 
			{
				$("#delete-button").css('display', 'none');
				aoData.push( 
					{ "name": "renderURL", "value": '<%=offerURL%>' },
					{ "name": "plns", "value": '<%=plns%>' },
					{ "name": "modelClass", "value": '<%=PromotionalOffer.class.getName()%>' }
				);
				jQuery.getJSON( sSource, aoData, function (json) 
				{ 
					fnCallback(json)
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'flCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 1, "asc" ]],
			"aoColumnDefs": [
				{"sName" : "promotionalOfferIndex","bVisible": false, "bSortable": false , "aTargets":[0]},
				{"sName" : "promotionalOfferName", "aTargets": [1]},
				{"sName" : "products" , "aTargets":[2]},
				{"sName" : "priority" , "aTargets":[3]},
				{"sName" : "promotionType" , "bVisible": false, "bSortable": false, "aTargets":[4]},
				{"sName" : "offerStartDate" , "aTargets":[5],
					"fnRender": function ( oObj ) {
						return toDateTimeFormat(oObj.aData[5]);
					}
				},
				{"sName" : "offerEndDate" , "aTargets":[6],
					"fnRender": function ( oObj ) {
						return toDateTimeFormat(oObj.aData[6]);
					}
				},
				{"sName" : "days", "bVisible": false, "bSortable": false, "aTargets":[7]},
				{"sName" : "months", "bVisible": false, "bSortable": false, "aTargets":[8]},
				{"sName" : "minutes" , "bVisible": false, "bSortable": false, "aTargets":[9]},
				{"sName" : "sqlQuery" , "bVisible": false , "bSortable": false , "aTargets":[10]},
				{"sName" : "offerDescription" ,  "aTargets":[11]},			
				{"sName" : "<%=userIndex2+"@dynamicUserIndex2"%>","bVisible": false, "bSortable": false, "aTargets": [12]},	
				{"sName" : "<%=userIndex2+"@AlreadyGiven"%>" , "bSortable": false, "aTargets": [13]},
				{"sName" : "Offer" , "bSortable": false, "aTargets": [14],
					"fnRender": function ( oObj ) 
					{
						//return "<font size='2' color='blue'><b><u>" + oObj.aData[14] + "</u></b></font>";
						var tempUrl = "<%=offerURL%>".replace("recId_value",oObj.aData[0]);
						return "<a href='javascript:return false;' onclick=renderAjax('"+tempUrl+"')>Offer</a>"
					}
				}			
     		]
		});
	});	
</script>

<form id="alepo-promotionalOffer-list" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="post">
	<fieldset>
		<legend> <liferay-ui:message key="OFFER_MANUAL_PROMOTION"/>  </legend>
		<div class="colapse-section">		
			<table id="alepo-promotionalOffer-table" class="display">
				<thead>
					<tr class="portlet-section-header results-header">
						<th><liferay-ui:message key="OFFER_INDEX" /></th>
						<th><liferay-ui:message key="PROMOTION_OFFER_NAME" /></th>
						<th><liferay-ui:message key="PRODUCTS_ON_OFFER" /></th>
						<th><liferay-ui:message key="PRIORITY" /></th>
						<th><liferay-ui:message key="PROMOTION_TYPE" /></th>
						<th><liferay-ui:message key="OFFER_START_FROM" /></th>
						<th><liferay-ui:message key="OFFER_ENDS_ON" /></th>
						<th><liferay-ui:message key="DAYS" /></th>
						<th><liferay-ui:message key="MONTHS" /></th>
						<th><liferay-ui:message key="MINUTES" /></th>
						<th><liferay-ui:message key="SQL_QUERY" /></th>
						<th><liferay-ui:message key="PROMOTION_OFFER_DESCRIPTION" /></th>
						<th><center><liferay-ui:message key="LoggedInUser"/></center></th>				
						<th><center><liferay-ui:message key="Already Given"/></center></th>	
						<th><center><liferay-ui:message key="Action"/></center></th>
					</tr>
				</thead>
				<tbody>
					<tr>
						<td colspan="4" class="dataTables_empty">
							Loading data from server
						</td>
					</tr>
				</tbody>
			</table>
		</div>
	</fieldset>
	<br/>
	<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />"/>
</form>