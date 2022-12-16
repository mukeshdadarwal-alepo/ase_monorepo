<%@page import="com.liferay.petra.string.StringPool"%>
<%@ include file="../init.jsp" %>
<%
	String strutsActionPath = "/notify/cronbuilder_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("CMD", "build");
	actionURL.setParameter("ENTITY", EventType.class.getName());	
	
	boolean popupMode = ParamUtil.getBoolean(request, "popupMode", false);
	String assignField = ParamUtil.getString(request, "assignField", StringPool.BLANK);
	String assignCronDescriptionField = ParamUtil.getString(request, "assignCronDescriptionField", StringPool.BLANK);
%>


<div style="min-width:700px;background:#FFF">
<fieldset>
	<legend></legend>	
		<div id="messageBox"></div>
		<div id="alepo-tabs">
		  <ul>
		    	<li><a href="#alepo-tabs-1">Minutes</a></li>
				<li><a href="#alepo-tabs-2">Hourly</a></li>
				<li><a href="#alepo-tabs-3">Daily</a></li>
				<li><a href="#alepo-tabs-4">Weekly</a></li>
				<li><a href="#alepo-tabs-5">Monthly</a></li>
				<li><a href="#alepo-tabs-6">Yearly</a></li>
		  </ul>
		  <div id="alepo-tabs-1" title="day">
				<p>
					<form method="POST" class="cronform">
						<table class='taglib-search-iterator' >
							<tbody><tr>
								<td> Every <input style="width: 40px" value="1" name="perminutes" class="digits required" min="1" max="60" type="text"> minute(s) </td>
							</tr>
							</tbody>
						</table>
					</form>
				</p>
			</div>
			<div id="alepo-tabs-2" title="hour" class="cronbuilder_panel">
				<p>
				<form method="POST" class="cronform">
				<table class='taglib-search-iterator' style="width:auto">
				   <tbody>
				      <tr>
				         <td>
				            <input name="hourradio" value="1" checked="checked" type="radio">
				         </td>
				         <td>
				            Every <input style="width: 40px" value="1" name="everyhours"  class="hourradio1 digits" min="1" max="24" type="text"> 
				            hour(s)
				         </td>
				      </tr>
				      <tr>
				         <td> <input name="hourradio" value="2" type="radio"> </td>
				         <td>
				            <table cellpadding="0" cellspacing="0">
				               <tbody>
				                  <tr>
				                     <td> At </td>
				                     <td>
				                        <span id="id63">
				                           <table>
				                              <tbody>
				                                 <tr>
				                                    <td>
				                                       <select name="everyhourathour">
				                                          <% for(int i=0;i<24; i++){ 
				                                        	 String selected = "";
				                                          	 String value = "";
				                                        	  if(i <10) value = "0"+i;
				                                        	  else value = i+"";
				                                        	  if(i ==12) selected = "selected = selected";
				                                          %>
				                                          	<option value="<%=i %>" <%=selected %>><%=value %></option>
				                                          <% } %>
				                                       </select>
				                                    </td>
				                                    <td>
				                                       <select name="everyhouratminute">
				                                          <% for(int i=0;i<60; i++){ 
				                                        	 String selected = "";
				                                          	 String value = "";
				                                        	  if(i <10) value = "0"+i;
				                                        	  else value = i+"";
				                                        	  if(i ==0) selected = "selected = selected";
				                                          %>
				                                          	<option value="<%=i %>" <%=selected %>><%=value %></option>
				                                          <% } %>
				                                       </select>
				                                    </td>
				                                 </tr>
				                              </tbody>
				                           </table>
				                        </span>
				                     </td>
				                  </tr>
				               </tbody>
				            </table>
				         </td>
				      </tr>
				   </tbody>
				</table>
				</form>
				</p>
			</div>
			<div id="alepo-tabs-3" title="daily" class="cronbuilder_panel">
				<p>
				<form method="POST" class="cronform">
				<table class='taglib-search-iterator' style="width:auto">
				   <tbody>
				      <tr>
				         <td> <input id="id6b" name="dailyradio" value="1" checked="checked" type="radio"></td>
				         <td> Every <input style="width: 40px" value="1" name="perdaily" class="digits dailyradio1" min="1" max="999" type="text"> 
				            day(s) 
				         </td>
				      </tr>
				      <tr>
				         <td> <input id="id6d" name="dailyradio" value="2" type="radio"> </td>
				         <td> Every Week Day </td>
				      </tr>
				      <tr>
				         <td colspan="2">
				            <table>
				               <tbody>
				                  <tr>
				                     <td> Start time </td>
				                     <td>
				                        <span id="id6e">
				                           <table>
				                              <tbody>
				                                 <tr>
				                                    <td>
				                                       <select name="dailystarttimehour">
				                                          <% for(int i=0;i<24; i++){ 
				                                        	 String selected = "";
				                                          	 String value = "";
				                                        	  if(i <10) value = "0"+i;
				                                        	  else value = i+"";
				                                        	  if(i ==12) selected = "selected = selected";
				                                          %>
				                                          	<option value="<%=i %>" <%=selected %>><%=value %></option>
				                                          <% } %>
				                                       </select>
				                                    </td>
				                                    <td>
				                                       <select name="dailystarttimeminute">
				                                          <% for(int i=0;i<60; i++){ 
															 String selected = "";
															 String value = "";
															  if(i <10) value = "0"+i;
															  else value = i+"";
															  if(i ==0) selected = "selected = selected";
															%>
															<option value="<%=i %>" <%=selected %>><%=value %></option>
															<% } %>
				                                       </select>
				                                    </td>
				                                 </tr>
				                              </tbody>
				                           </table>
				                        </span>
				                     </td>
				                  </tr>
				               </tbody>
				            </table>
				         </td>
				      </tr>
				   </tbody>
				</table>
				</form>
				</p>
			</div>
			<div id="alepo-tabs-4" title="week" class="cronbuilder_panel">
				<p>
				<form method="POST" class="cronform">
				<table class='taglib-search-iterator' style="width:auto">
				   <tbody>
				      <tr>
				         <td>
				            <table>
				               <tbody>
				                  <tr>
				                     <td> <input id="id76" name="weekcheckbox" class="required" value="MON" type="checkbox">    </td>
				                     <td> Monday </td>
				                  </tr>
				               </tbody>
				            </table>
				         </td>
				         <td>
				            <table>
				               <tbody>
				                  <tr>
				                     <td> <input id="id77" name="weekcheckbox" class="required" value="TUE"  type="checkbox"> </td>
				                     <td>  Tuesday  </td>
				                  </tr>
				               </tbody>
				            </table>
				         </td>
				         <td>
				            <table>
				               <tbody>
				                  <tr>
				                     <td> <input id="id78" name="weekcheckbox" class="required" value="WED" type="checkbox"> </td>
				                     <td> Wednesday </td>
				                  </tr>
				               </tbody>
				            </table>
				         </td>
				         <td>
				            <table>
				               <tbody>
				                  <tr>
				                     <td> <input id="id79" name="weekcheckbox" value="THU" class="required"  type="checkbox">  </td>
				                     <td> Thursday </td>
				                  </tr>
				               </tbody>
				            </table>
				         </td>
				      </tr>
				      <tr>
				         <td>
				            <table>
				               <tbody>
				                  <tr>
				                     <td> <input id="id7a" name="weekcheckbox" value="FRI" class="required"  type="checkbox">  </td>
				                     <td>  Friday </td>
				                  </tr>
				               </tbody>
				            </table>
				         </td>
				         <td>
				            <table>
				               <tbody>
				                  <tr>
				                     <td> <input id="id7b" name="weekcheckbox" value="SAT" class="required" type="checkbox">  </td>
				                     <td> Saturday  </td>
				                  </tr>
				               </tbody>
				            </table>
				         </td>
				         <td>
				            <table>
				               <tbody>
				                  <tr>
				                     <td> <input id="id7c" name="weekcheckbox" value="SUN" class="required"  type="checkbox">  </td>
				                     <td> Sunday </td>
				                  </tr>
				               </tbody>
				            </table>
				         </td>
				         <td></td>
				      </tr>
				      <tr>
				         <td colspan="7">
				            <table>
				               <tbody>
				                  <tr>
				                     <td> Start time </td>
				                     <td>
				                        <span id="id7d">
				                           <table>
				                              <tbody>
				                                 <tr>
				                                    <td>
				                                       <select name="weeklystarttimehour">
				                                          <% for(int i=0;i<24; i++){ 
																 String selected = "";
																 String value = "";
																  if(i <10) value = "0"+i;
																  else value = i+"";
																  if(i ==12) selected = "selected = selected";
																%>
																<option value="<%=i %>" <%=selected %>><%=value %></option>
																<% } %>
				                                       </select>
				                                    </td>
				                                    <td>
				                                       <select name="weeklystarttimeminute">
				                                       	<% for(int i=0;i<60; i++){ 
														 String selected = "";
														 String value = "";
														  if(i <10) value = "0"+i;
														  else value = i+"";
														  if(i ==0) selected = "selected = selected";
														%>
														<option value="<%=i %>" <%=selected %>><%=value %></option>
														<% } %>
				                                       </select>
				                                    </td>
				                                 </tr>
				                              </tbody>
				                           </table>
				                        </span>
				                     </td>
				                  </tr>
				               </tbody>
				            </table>
				         </td>
				      </tr>
				   </tbody>
				</table>
				</form>
				</p>
			</div>
			<div id="alepo-tabs-5" title="month" class="cronbuilder_panel">
				<p>
				<form method="POST" class="cronform">
				<table class='taglib-search-iterator' style="width:auto">
				   <tbody>
				      <tr>
				         <td> <input id="id85" name="monthradio" value="1" checked="checked" class="wicket-id84" type="radio"> </td>
				         <td> Day
				            <input style="width:40px" value="" name="monthofday" class="digits monthradio1" min="1" max = "31"  type="text">
				            of every
				            <input style="width:40px" value="" name="monthofmonth" class="digits monthradio1" min="1" max = "12"  type="text"> 
				            month(s)
				         </td>
				      </tr>
				      <tr>
				         <td> <input id="id88" name="monthradio" value="2"  type="radio"> </td>
				         <td>
				            The 
				            <select name="weekofmonth2" id="id89">
				               <option selected="selected" value="1">First</option>
				               <option value="2">Second</option>
				               <option value="3">Third</option>
				               <option value="4">Fourth</option>
				            </select>
				            <select name="dayofmonth2" id="id8a">
				                 <option selected="selected" value="MON">Monday</option>
					               <option value="TUE">Tuesday</option>
					               <option value="WED">Wednesday</option>
					               <option value="THU">Thursday</option>
					               <option value="FRI">Friday</option>
					               <option value="SAT">Saturday</option>
					               <option value="SUN">Sunday</option>
				            </select>
				            of every <input size="3" value="1" name="monthnumberofyear" class="digits monthradio2" min="1" max = "12"  type="text"> month(s)
				         </td>
				      </tr>
				      <tr>
				         <td colspan="2">
				            <table>
				               <tbody>
				                  <tr>
				                     <td> Start time </td>
				                     <td>
				                        <span id="id8c">
				                           <table>
				                              <tbody>
				                                 <tr>
				                                    <td>
				                                       <select name="monthstarttimehour">
				                                         <% for(int i=0;i<24; i++){ 
														 String selected = "";
														 String value = "";
														  if(i <10) value = "0"+i;
														  else value = i+"";
														  if(i ==12) selected = "selected = selected";
														%>
														<option value="<%=i %>" <%=selected %>><%=value %></option>
														<% } %>
				                                       </select>
				                                    </td>
				                                    <td>
				                                       <select name="monthstarttimeminute">
				                                         <% for(int i=0;i<60; i++){ 
														 String selected = "";
														 String value = "";
														  if(i <10) value = "0"+i;
														  else value = i+"";
														  if(i ==0) selected = "selected = selected";
														%>
														<option value="<%=i %>" <%=selected %>><%=value %></option>
														<% } %>
				                                       </select>
				                                    </td>
				                                 </tr>
				                              </tbody>
				                           </table>
				                        </span>
				                     </td>
				                  </tr>
				               </tbody>
				            </table>
				         </td>
				      </tr>
				   </tbody>
				</table>
				</form>
				</p>
			</div>
			<div id="alepo-tabs-6" title="year" class="cronbuilder_panel">
				<p>
				<form method="POST" class="cronform">
				<table class='taglib-search-iterator' style="width:auto">
					   <tbody>
					      <tr>
					         <td>
					            <input id="id94" name="yearradio" value="1" checked="checked" type="radio">
					         </td>
					         <td>
					            Every 
					            <select name="yeareverymonth" id="id95">
					               <option selected="selected" value="1">January</option>
					               <option value="2">February</option>
					               <option value="3">March</option>
					               <option value="4">April</option>
					               <option value="5">May</option>
					               <option value="6">June</option>
					               <option value="7">July</option>
					               <option value="8">August</option>
					               <option value="9">September</option>
					               <option value="10">October</option>
					               <option value="11">November</option>
					               <option value="12">December</option>
					            </select>
					            <input value="1" name="yeareverymonthday" class="digits yearradio1" min="1" max = "31" type="text">
					         </td>
					      </tr>
					      <tr>
					         <td>
					            <input id="id97" name="yearradio" value="2" type="radio">
					         </td>
					         <td>
					            The 
					            <select name="yeareveryweeknumber" id="id98">
					               <option selected="selected" value="1">First</option>
					               <option value="2">Second</option>
					               <option value="3">Third</option>
					               <option value="4">Fourth</option>
					            </select>
					            <select name="yeareveryweekname" id="id99">
					               <option selected="selected" value="MON">Monday</option>
					               <option value="TUE">Tuesday</option>
					               <option value="WED">Wednesday</option>
					               <option value="THU">Thursday</option>
					               <option value="FRI">Friday</option>
					               <option value="SAT">Saturday</option>
					               <option value="SUN">Sunday</option>
					            </select>
					            of
					            <select name="yeareverymonthname" id="id9a">
					               <option selected="selected" value="1">January</option>
					               <option value="2">February</option>
					               <option value="3">March</option>
					               <option value="4">April</option>
					               <option value="5">May</option>
					               <option value="6">June</option>
					               <option value="7">July</option>
					               <option value="8">August</option>
					               <option value="9">September</option>
					               <option value="10">October</option>
					               <option value="11">November</option>
					               <option value="12">December</option>
					            </select>
					         </td>
					      </tr>
					      <tr>
					         <td colspan="2">
					            <table>
					               <tbody>
					                  <tr>
					                     <td> Start time </td>
					                     <td>
					                        <span id="id9b">
					                           <table>
					                              <tbody>
					                                 <tr>
					                                    <td>
					                                       <select name="yearstarttimehour">
					                                          <% for(int i=0;i<24; i++){ 
																 String selected = "";
																 String value = "";
																  if(i <10) value = "0"+i;
																  else value = i+"";
																  if(i ==12) selected = "selected = selected";
																%>
																<option value="<%=i %>" <%=selected %>><%=value %></option>
																<% } %>
					                                       </select>
					                                    </td>
					                                    <td>
					                                       <select name="yearstarttimeminute">
					                                          <% for(int i=0;i<60; i++){ 
																 String selected = "";
																 String value = "";
																  if(i <10) value = "0"+i;
																  else value = i+"";
																  if(i ==0) selected = "selected = selected";
																%>
																<option value="<%=i %>" <%=selected %>><%=value %></option>
																<% } %>
					                                       </select>
					                                    </td>
					                                 </tr>
					                              </tbody>
					                           </table>
					                        </span>
					                     </td>
					                  </tr>
					               </tbody>
					            </table>
					         </td>
					      </tr>
					   </tbody>
					</table>
					</form>
					</p>
			</div>
			
		</div>
		 		
		<br />
		<br />
		<form id="cron-fm" onsuccess="onSuccessExecuteCron" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<input type="hidden" name="<portlet:namespace/>cronExpression" value="" />
		<div class="actions">
			<input type="submit" class="save-button" value="Generate Cron Expression" onclick="return triggerGenerateExpression();" />
		</div>
		</form>
</fieldset>
<div class="resultDiv" style="display:none">
<fieldset>
	<legend>Result</legend>
	<table class="resultTable">
		<tbody>
		<tr>
			<td><label>Cron format </label></td>
			<td> <b><span id="expression"></span></b></td>
		</tr>
		<tr>
			<td><label>Cron description </label></td>
			<td> <span id="crondescription"></span></td>
		</tr>
		<tr>
			<td><label>Start time </label></td>
			<td><span id="startdate"></span></td>
		</tr>
		<tr>
			<td valign="top"><label>Next scheduled dates </label></td>
			<td><span id="nextfiredates"></span> </td>
		</tr>
		</tbody>
	</table>
	<input type="hidden" id="finalExpression" value="" />
	<input type="hidden" id="finalExpressionDescription" value="" />
</fieldset>
</div>
</div>
<% 	if(popupMode) { %>
	<hr>
	<% 	if(!StringUtils.isEmpty(assignField)){ %>
			<input type="button" value="Select and Close" class="add-button" id="select_and_savebut" style="display:none;" onClick="assingValueToParentField();closePopup('cronDialog');">
	<% 	} %>
	<input type="button" value="Close" id="cancel-button" onClick="closePopup('cronDialog');">
<%	} %>
<script type="text/javascript">
	$(document).ready(function(){
		makeAjaxSubmit('cron-fm',true,true);
		var $tabs = $( "#alepo-tabs" ).tabs(
				{
					select: function( index ) {
						$(".cronform").each(function(){
							this.reset();
						});
						$("#messageBox .error,.response").remove();
						$(".cronbuilder_panel input.error,.cronbuilder_panel select.error").removeClass("error");
						$(".cronbuilder_panel input[type=text].required").each(function(){
							$(this).removeClass("required");
						});
						$("[name=perminutes]").addClass("required");
						$(".resultDiv").hide();
						<% if(popupMode && !StringUtils.isEmpty(assignField)){ %>
								$("#select_and_savebut").hide();
						<% }%>
					}
				}
		);		
		var $current_tab = $('#'+$('a',$("#alepo-tabs ul li.ui-tabs-active")).attr('href').replace('#',''));
		var checkedRadio  = $("[type=radio]:checked",$current_tab);
		if(checkedRadio.length> 0 ){
			var classtomarkReq = $(checkedRadio).attr("name")+$(checkedRadio).val();
			$("input."+classtomarkReq).each(function(){
				$(this).addClass("required");
			});
		}

		$("[type=radio]").click(function(){
			var $current_tab = $('#'+$('a',$("#alepo-tabs ul li.ui-tabs-active")).attr('href').replace('#',''));
			$("#messageBox .error,.response").remove();
			$(".cronbuilder_panel input.error,.cronbuilder_panel select.error").removeClass("error");
			$(".cronbuilder_panel input[type=text].required").each(function(){
				$(this).removeClass("required");
			});
			$("[name=perminutes]").addClass("required");
			var checkedRadio  = $("[type=radio]:checked",$current_tab);
			if(checkedRadio.length> 0 ){
				var classtomarkReq = $(checkedRadio).attr("name")+$(checkedRadio).val();
				$("input."+classtomarkReq).each(function(){
					$(this).addClass("required");
				});
			}
		});
		$(".cronform").each(function(){
			$(this).validate(
					{
						errorLabelContainer: "#messageBox"
					}
				);
		});
	});
	
	function assingValueToParentField()
	{
		$(window.parent.document).find('<%=assignField%>').val($("#finalExpression").val())
		$(window.parent.document).find('<%=assignCronDescriptionField%>').val($("#finalExpressionDescription").val());
	}
	
	function triggerGenerateExpression()
	{		
		var $current_tab = $('#'+$('a',$("#alepo-tabs ul li.ui-tabs-active")).attr('href').replace('#',''));
		//var currentTabId = '#'+$('a',$("#tabs ul li.current")).attr('href').replace('#','');
		//var $current_tab = $(currentTabId);
		$("#messageBox .error,.response").remove();
		$(".cronbuilder_panel input.error,.cronbuilder_panel select.error").removeClass("error");
		$(".cronbuilder_panel input[type=text].required").each(function(){
			$(this).removeClass("required");
		});	
		$("[name=perminutes]").addClass("required");
		var checkedRadio  = $("[type=radio]:checked",$current_tab);
		if(checkedRadio.length> 0 ){
			var classtomarkReq = $(checkedRadio).attr("name")+$(checkedRadio).val();
			$("input."+classtomarkReq).each(function(){
				$(this).addClass("required");
			});
		}
		if($("form",$current_tab).valid()){
				var cronExpression = generateCronExpression($current_tab);
				$("#crondescription").html(cronDes);
				$("#finalExpressionDescription").val($("#crondescription").html());
				if(cronExpression!=''){
					$("[name=<portlet:namespace/>cronExpression]").val(cronExpression);
					return true;
				}
		}
		return false;
	}
	
	function generateCronExpression($currentTab)
	{
		cronDes = "";
		$(".resultDiv").hide();
		<% if(popupMode && !StringUtils.isEmpty(assignField)){ %>
				$("#select_and_savebut").hide();
		<% }%>
		var type = $currentTab.attr('title');
		switch(type){
			case 'day' :
				cronDes = "Starting from 0th minute of every hour, Every "+$("[name=perminutes]").val() +" minute(s)";
				return "0 0/"+$("[name=perminutes]").val()+" * 1/1 * ? *";
				
			break; 
			case 'hour' :
				if($("[name=hourradio]:checked").val()==1){
					cronDes = "Starting from 00:00, Every "+$("[name=everyhours]").val() +" hour(s) ";
					return "0 0 0/"+$("[name=everyhours]").val()+" 1/1 * ? *";
				}else{
					cronDes = "Every Day at "+$("[name=everyhourathour] option:selected").text()+":"+$("[name=everyhouratminute] option:selected").text()+"";
					return "0 "+$("[name=everyhouratminute]").val()+" "+$("[name=everyhourathour]").val()+" 1/1 * ? *";
				}
			break; 
			case 'daily' :
				if($("[name=dailyradio]:checked").val()==1){
					cronDes = "Every "+ $("[name=perdaily]").val() +" day(s) at "+$("[name=dailystarttimehour] option:selected").text()+":"+$("[name=dailystarttimeminute] option:selected").text();
					return "0 "+$("[name=dailystarttimeminute]").val()+" "+$("[name=dailystarttimehour]").val()+" 1/"+$("[name=perdaily]").val()+" * ? *";
				}else{
					cronDes = "Every day at "+$("[name=dailystarttimehour] option:selected").text()+":"+$("[name=dailystarttimeminute] option:selected").text();
					return "0 "+$("[name=dailystarttimeminute]").val()+" "+$("[name=dailystarttimehour]").val()+" ? * MON-FRI *";
				}
			break; 
			case 'week' :
				var selectedWeeks = "";
				var selectedWeeksVal = "";
				$("[name=weekcheckbox]:checked").each(function(){
					selectedWeeks += selectedWeeks==""?$(this).val():","+$(this).val();
					selectedWeeksVal += selectedWeeksVal==""?$.trim($(this).parent().next().text()):","+$.trim($(this).parent().next().text());
				});
				cronDes = "Every "+ selectedWeeksVal+" at "+$("[name=weeklystarttimehour] option:selected").text()+":"+$("[name=weeklystarttimeminute] option:selected").text();
				return "0 "+$("[name=weeklystarttimeminute]").val()+" "+$("[name=weeklystarttimehour]").val()+" ? * "+selectedWeeks+" *";
			break;
			case 'month' :
				if($("[name=monthradio]:checked").val()==1){
					cronDes = "Day "+ $("[name=monthofday]").val()+" of every "+$("[name=monthofmonth]").val()+" month(s) at "+ $("[name=monthstarttimehour] option:selected").text()+":"+$("[name=monthstarttimeminute] option:selected").text();
					return "0 "+$("[name=monthstarttimeminute]").val()+" "+$("[name=monthstarttimehour]").val()+" "+$("[name=monthofday]").val()+" 1/"+$("[name=monthofmonth]").val()+" ? *";
				}else{
					cronDes = "The "+ $("[name=weekofmonth2] option:selected").text()+" "+$("[name=dayofmonth2] option:selected").text()+" of every "+$("[name=monthnumberofyear]").val()+" month(s) at "+ $("[name=monthstarttimehour] option:selected").text()+":"+$("[name=monthstarttimeminute] option:selected").text();
					return "0 "+$("[name=monthstarttimeminute]").val()+" "+$("[name=monthstarttimehour]").val()+" ? 1/"+$("[name=monthnumberofyear]").val()+" "+$("[name=dayofmonth2]").val()+"#"+$("[name=weekofmonth2]").val()+" *";
				}
			break;
			case 'year' :
				if($("[name=yearradio]:checked").val()==1){
					cronDes = "Every "+$("[name=yeareverymonthday]").val()+"-"+$("[name=yeareverymonth] option:selected").text()+" at "+ $("[name=yearstarttimehour] option:selected").text()+":"+$("[name=yearstarttimeminute] option:selected").text();
					return "0 "+$("[name=yearstarttimeminute]").val()+" "+$("[name=yearstarttimehour]").val()+" "+$("[name=yeareverymonthday]").val()+" "+$("[name=yeareverymonth]").val()+" ? *";
				}else{
					cronDes = "The "+$("[name=yeareveryweeknumber] option:selected").text()+" "+$("[name=yeareveryweekname] option:selected").text()+" of "+$("[name=yeareverymonthname] option:selected").text()+" at "+ $("[name=yearstarttimehour] option:selected").text()+":"+$("[name=yearstarttimeminute] option:selected").text();
					return "0 "+$("[name=yearstarttimeminute]").val()+" "+$("[name=yearstarttimehour]").val()+" ? "+$("[name=yeareverymonthname]").val()+" "+$("[name=yeareveryweekname]").val()+"#"+$("[name=yeareveryweeknumber]").val()+" *";
				}
			break; 
		}
		return '';
	}
	
	function onSuccessExecute(data)
	{
		$("#startdate").html(data.additional.startDate);
		$("#nextfiredates").html(data.additional.nextFireDates);
		$("#expression").html(data.additional.cronExpression);
		$("#finalExpression").val(data.additional.cronExpression);
		$(".resultDiv").show();
		$(".response").remove();
		<% if(popupMode && !StringUtils.isEmpty(assignField)){ %>
				$("#select_and_savebut").show();
		<% }%>
	}
	
	var cronDes;
</script>
<style>

#messageBox .error {
    background: url("/wintersky-theme/images/messages/error.png") no-repeat scroll 6px 50% #fdd;
    border: 1px solid #f00;
    display: block;
    font-weight: bold;
    margin: 2px auto 14px;
    padding: 6px 6px 6px 30px;
    text-align: left;
}
#messageBox .error br{
	line-height:0px;
}
.ui-tabs {
    margin: 5px 0 0;
    padding: 0 15px;
}

.cronbuilder_panel input.error,  .cronbuilder_panel select.error{
    background-color: #ffffd5;
    border: 2px solid red;
    outline:2px solid red;
    color: red;
    margin: 0;
}


.resultTable td{
	padding:4px 35px 4px 0;	
}
tr{
	display: flex
}
td{
	display: flex
}
</style>