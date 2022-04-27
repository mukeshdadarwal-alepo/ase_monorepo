package com.alepo.se.notification.processors.impl;

import com.alepo.se.notification.exception.custom.TriggerProcessException;
import com.alepo.se.notification.processors.pojo.Notification;
import com.alepo.se.notification.processors.pojo.TriggerResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;

import org.osgi.service.component.annotations.Component;


/**
 * This class is used to send push notification. By default "PushNotification" type is
 * DEVICETOKEN. Currently this class support 2 types "PushNotification" i.e. DEVICETOKEN
 * and PUSHNOTIFICATIONTOKEN
 * 
 * @author kailas.chougule
 *
 */
// TODO
@Component(service = Notification.class)
public class PushNotificationProcessor extends Notification
{

    @Override
    protected TriggerResponse process() throws TriggerProcessException
    {
        // TODO Auto-generated method stub
        return null;
    }
    /*
     * 
     * protected static final Log _logger =
     * LogFactoryUtil.getLog(PushNotificationProcessor.class); protected String
     * sendStatus; protected String tokenKey; protected String pushTokenType =
     * "DEVICETOKEN";
     * 
     * @Override protected TriggerResponse process() throws TriggerProcessException {
     * TriggerResponse response = new TriggerResponse();
     * _logger.info("Push Notification Process Started"); try { sendStatus =
     * "Sent Successfully"; String serverURL = parseContents(event.getCustom2()); String
     * title = parseContents(event.getSubject()); String contents =
     * parseContents(parseContents(event.getContents())); _logger.info(new
     * StringBuilder().append("parsed contents  ==== ").append(contents).toString()); if
     * (event.getCustom3() != null && StringUtils.isNotBlank(event.getCustom3())) {
     * pushTokenType = event.getCustom3(); } if (event.getCustom1() != null &&
     * !event.getCustom1().equals("")) { String key = event.getCustom1().substring(1,
     * event.getCustom1().length() - 1); if (resultMap.containsKey(key)) { tokenKey =
     * (String) resultMap.get(key); } else { tokenKey = parseVariable(event.getCustom1());
     * } } if (StringUtils.isEmpty(tokenKey)) { throw new
     * TriggerProcessException(pushTokenType + " is not set"); } else { String[] tokenKeys
     * = tokenKey.split(","); DataItem items[] = new DataItem[tokenKeys.length]; int i =
     * 0; String serverAPIKey = parseVariable(event.getSentfrom()); for (String
     * notificationTokenKey : tokenKeys) { response = sendNotification(serverURL,
     * serverAPIKey, items, notificationTokenKey, title, contents, i); } } } catch
     * (TriggerProcessException e) { throw e; } catch (Exception e) { throw new
     * TriggerProcessException(e.getMessage(), e); }
     * _logger.info("Push Notification Process Completed"); return response; }
     * 
     * private TriggerResponse sendNotification(String serverURL, String serverAPIKey,
     * DataItem[] items, String notificationTokenKey, String title, String message, int i)
     * throws IOException, JSONException, TriggerProcessException { TriggerResponse
     * response = new TriggerResponse(); JSONObject obj = new JSONObject(); JSONObject
     * msgObject = new JSONObject(); msgObject.put("body", message);
     * msgObject.put("title", title); // msgObject.put("icon", "test");
     * msgObject.put("color", "#990000"); obj.put("to", notificationTokenKey);
     * obj.put("notification", msgObject); response = post(serverURL, serverAPIKey, obj,
     * items, notificationTokenKey, i); return response; }
     * 
     * private TriggerResponse post(String serverURL, String serverAPIKey, JSONObject
     * body, DataItem[] items, String notificationTokenKey, int i) throws
     * TriggerProcessException { TriggerResponse response = new TriggerResponse(); try {
     * //TODO: Compilation Resolution Client client = Client.create(); WebResource
     * webResrource = client.resource(serverURL); Builder builder =
     * addHeaderParameters(webResrource, serverAPIKey); _logger.debug("MSG Body : " +
     * body.toString()); ClientResponse clientResponse =
     * builder.post(ClientResponse.class, body.toString());
     * 
     * response = processResponse(clientResponse, items, notificationTokenKey, i);
     * _logger.debug("restResponse : " + response); } catch (TriggerProcessException e) {
     * throw e; } catch (Exception e) { _logger.error("Error occurred " + e); throw new
     * TriggerProcessException("Push notification send Failed - " + pushTokenType + " = "
     * + notificationTokenKey + ", Error:" + e.getMessage(), e); } return response; }
     * 
     * 
     * private Builder addHeaderParameters(WebResource webResrource, String serverAPIKey)
     * { Builder builder = null; if (StringUtils.isNotBlank(pushTokenType)) { if
     * (pushTokenType.equalsIgnoreCase("DEVICETOKEN")) { builder =
     * webResrource.header("authorization", "key=" +
     * serverAPIKey).type(MediaType.APPLICATION_JSON) .accept(MediaType.APPLICATION_JSON);
     * } else if (pushTokenType.equalsIgnoreCase("PUSHNOTIFICATIONTOKEN")) { builder =
     * webResrource.header("authorization", "key=" +
     * serverAPIKey).type(MediaType.APPLICATION_JSON)
     * .accept(MediaType.APPLICATION_JSON).header("cache-control", "no-cache"); } else {
     * _logger.error("Undefined Push notification type."); } } else { _logger.
     * error("Push notification token type is empty. So not able to set HEADER parameters."
     * ); } return builder; }
     * 
     * private TriggerResponse processResponse(ClientResponse clientResponse, DataItem[]
     * items, String notificationTokenKey, int i) throws TriggerProcessException {
     * TriggerResponse response = new TriggerResponse(); try { int j = i; String
     * responseString = clientResponse.getEntity(String.class);
     * _logger.debug("clientResponse String : " + clientResponse + " : " +
     * responseString); // responseString = responseString.replace("\"", "'");
     * com.liferay.portal.kernel.json.JSONObject jsonObject =
     * JSONFactoryUtil.createJSONObject(responseString); // Integer success =
     * jsonObject.getInt("success"); Integer failure = jsonObject.getInt("failure");
     * JSONArray jsonArrayResults = jsonObject.getJSONArray("results"); DataItem item =
     * new DataItem(); item.setKey(pushTokenType); item.setValue(notificationTokenKey);
     * items[j++] = item; response.setDataItems(items); response.setResponseDate(new
     * Date()); response.setNotificationId(getNotificationId()); if (failure == 1) {
     * jsonArrayResults = jsonObject.getJSONArray("results");
     * _logger.debug("Failed to send notification for " + pushTokenType + " = " +
     * notificationTokenKey + ", Error:" + jsonArrayResults.toString());
     * response.setStatusCode(100);
     * response.setStatusMessage("Failed to send push notification for " + pushTokenType +
     * " =" + notificationTokenKey + ", Error:" + jsonArrayResults.toString()); } else {
     * response.setStatusCode(102); response.setStatusMessage(
     * "Push notification sent Successfully - notificationTokenKey=" +
     * jsonArrayResults.toString()); } } catch (Exception e) {
     * _logger.error(e.getMessage()); _logger.error(e); } return response; }
     */
}
