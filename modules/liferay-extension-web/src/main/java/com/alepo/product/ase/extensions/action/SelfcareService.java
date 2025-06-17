package com.alepo.product.ase.extensions.action;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.util.PropsUtil;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.IntStream;
import java.util.stream.StreamSupport;

import javax.ws.rs.core.MediaType;

public class SelfcareService {

	private static final Log LOGGER = LogFactoryUtil.getLog(SelfcareService.class);

	private String url = null;
	private HttpClient client = null;
	
	private String token = null;
	private String csrf = null;
	
	private Map<String, String> cookies = null;
	
	public SelfcareService() {

		Map<String, String> entries = new HashMap<>();

		try {
			entries = SystemConfigurationsLocalServiceUtil.getConfiguration("WSRC", "WSRCSubSystem");
		} catch (SystemException e) {
			LOGGER.error("WSRC SubSystem not configured " + e.getMessage());
			return;
		}
		
		url = entries.get("URL");
		client = HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1)
				.connectTimeout(Duration.ofMillis(GetterUtil.getInteger(PropsUtil.get("com.liferay.portal.util.HttpImpl.timeout"), 10000)))
				.build();

		// 1. Call auth and get bearer token
		Map<String, Object> authRequestBody = new HashMap<>();
		authRequestBody.put("username", entries.get("AuthUserName"));
		authRequestBody.put("password", entries.get("AuthPassword"));
		authRequestBody.put("systemName", "Alepo Technologies");

		String authURL = url + "/urm/api/v1.0/user/login";
		JsonNode jsonResponse = invokeRestService(client, authURL, authRequestBody, null, "POST");
		token = jsonResponse.get("data").get("token").asText();

		// 2 Call csrf and get csrf token
		String csrfurl = url + "/portal-api/csrfToken";
		Map<String, String> authHeader = new HashMap<>();
		authHeader.put("Authorization", "Bearer " + token);

		jsonResponse = invokeRestService(client, csrfurl, null, authHeader, "GET");
		csrf = jsonResponse.get("_csrf").asText();
	}

	private JsonNode invokeRestService(HttpClient client, String url, Map<String, Object> body, Map<String, String> headers,String httpMethod) {
		ObjectMapper objectMapper = new ObjectMapper();
		JsonNode jsonResponse = null;
		try {
			HttpRequest.Builder reqBuilder = HttpRequest.newBuilder(new URI(url))
					.header("Content-Type", MediaType.APPLICATION_JSON)
					.header("Accept", MediaType.APPLICATION_JSON);
			
			if(cookies != null) {
				for(Map.Entry<String, String> entry: cookies.entrySet()) {
					reqBuilder.header("Cookie", entry.getKey()+"="+entry.getValue());
				}
			}
			
			if(headers != null) {
				for(Map.Entry<String, String> entry: headers.entrySet()) {
					reqBuilder = reqBuilder.header(entry.getKey(), entry.getValue());	
				}
			}
			
			String requestBody = null;
			if (body != null) {
				requestBody = objectMapper.writeValueAsString(body);
			}
			
			HttpRequest request = null;
			switch (httpMethod) {
			case "GET":
				request = reqBuilder.GET().build();
				break;
			case "POST":
				request = reqBuilder.POST(HttpRequest.BodyPublishers.ofString(requestBody)).build();
				break;
			case "PUT":	
				request = reqBuilder.PUT(HttpRequest.BodyPublishers.ofString(requestBody)).build();
				break;
			}

			CompletableFuture<HttpResponse<String>> responseFuture = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());
			HttpResponse<String> response = responseFuture.get(10, TimeUnit.SECONDS);
			if(cookies == null) {
				extractCookies(response.headers());
			}
			
			jsonResponse = objectMapper.readTree(response.body());
			LOGGER.info("Rest API Response "+ jsonResponse.toPrettyString());
			
		} catch (InterruptedException | ExecutionException | TimeoutException | JsonProcessingException | URISyntaxException e) {
			LOGGER.error("Something went wrong..."+ e.getMessage());
		}
		
		return jsonResponse;
	}
	
	
	private void extractCookies(HttpHeaders headers) {
		cookies = new HashMap<>();
        List<String> setCookieHeaders = headers.allValues("Set-Cookie");

        for (String setCookieHeader : setCookieHeaders) {
            String[] cookieParts = setCookieHeader.split(";");
            String[] nameValue = cookieParts[0].split("=", 2); // Split only once
            if (nameValue.length == 2) {
                String name = nameValue[0].trim();
                String value = nameValue[1].trim();
                cookies.put(name, value);
            }
        }
    }

	/**
	 * @param companyId, Date Format, Time format, currency, Timezone, Language
	 */

	public void createCompany(String companyId, String virtualHost, String mailDomain, String dateFormat, String timeFormat, String timeZone) {

		// 1. Get /portal-api/organization/find
		String getCompanyUrl = url + "/portal-api/organization/find?companyId=" + companyId;
		JsonNode jsonResponse = invokeRestService(client, getCompanyUrl, null, null, "GET");
		if (!jsonResponse.isEmpty()) {
			LOGGER.error("Company " + companyId + " already exist !");
			return;
		}

		getCompanyUrl = url + "/portal-api/organization/find?companyId=alepo";
		jsonResponse = invokeRestService(client, getCompanyUrl, null, null, "GET");
		jsonResponse = jsonResponse.get(0);

		// 2. Post /portal-api/organization
		Map<String, Object> requestBody = transformJson(jsonResponse, companyId, virtualHost, mailDomain, timeZone);
		LOGGER.info("Tenant to be created "+ requestBody);
		String cloneOrgUrl = url + "/portal-api/organization?clone=true";
		Map<String, String> headers = new HashMap<>();
		headers.put("Authorization", "Bearer " + token);
		headers.put("x-csrf-token", csrf);

		jsonResponse = invokeRestService(client, cloneOrgUrl, requestBody, headers, "POST");
		if (jsonResponse.get("statusCode").asInt() == 0) {
			LOGGER.info("Organization Cloned successfully");
			
			// 3. Put /portal-api/configuration/update
			String updateConfigUrl = url + "/portal-api/configuration/update";

			Map<String, Object> body = new HashMap<>();
			body.put("companyId", companyId);

			body.put("configKey", "dateFormat");
			body.put("configValue", dateFormat);
			invokeRestService(client, updateConfigUrl, body, headers, "PUT");

			body.put("configKey", "timeFormat");
			body.put("configValue", timeFormat);
			invokeRestService(client, updateConfigUrl, body, headers, "PUT");

			body.put("configKey", "dateTimeFormat");
			body.put("configValue", dateFormat + " " + timeFormat);
			invokeRestService(client, updateConfigUrl, body, headers, "PUT");
		}

	}

	private Map<String, Object> transformJson(JsonNode jsonResponse, String companyId, String virtualHost, String mailDomain, String timeZone) {
		ObjectMapper mapper = new ObjectMapper();
		final SelfcareService thisTransformer = this;

		JsonNode inputObj = jsonResponse.get(0);
		ObjectNode outputObj = mapper.createObjectNode();
		Set<String> fieldsToExclude = new HashSet<>(Arrays.asList("createdAt", "updatedAt", "id"));
        
        // Copy all fields from input to output using streams, excluding specified fields
        StreamSupport.stream(
                Spliterators.spliteratorUnknownSize(
                        inputObj.fieldNames(), 
                        Spliterator.ORDERED), 
                false)
            .filter(fieldName -> !fieldsToExclude.contains(fieldName))
            .forEach(fieldName -> outputObj.set(fieldName, inputObj.get(fieldName)));
        
        // Add "source":"alepo" to the output
        outputObj.put("source", "alepo");
        
        // Update company-specific fields
        outputObj.put("virtualHost", virtualHost);
        outputObj.put("mailDomain", mailDomain);
        outputObj.put("companyId", companyId);
        outputObj.put("name", companyId+" Technologies");
        outputObj.put("description", companyId+" Technologies Is Telecom Software Creator");
        
        // Process communities array
        Optional.ofNullable(outputObj.get("communities"))
            .filter(JsonNode::isArray)
            .map(ArrayNode.class::cast)
            .ifPresent(communities -> {
                IntStream.range(0, communities.size())
                    .mapToObj(communities::get)
                    .filter(JsonNode::isObject)
                    .map(ObjectNode.class::cast)
                    .forEach(community -> {
                        // Update community name from "AlepoISP" to "TecloplusISP"
                        Optional.ofNullable(community.get("name"))
                            .filter(name -> "AlepoISP".equals(name.asText()))
                            .ifPresent(name -> {
                                community.put("name", companyId+"ISP");
                                
                                // Update menu items
                                Optional.ofNullable(community.get("menu"))
                                    .filter(JsonNode::isArray)
                                    .map(ArrayNode.class::cast)
                                    .ifPresent(menu -> {
                                        IntStream.range(0, menu.size())
                                            .mapToObj(menu::get)
                                            .filter(JsonNode::isObject)
                                            .map(ObjectNode.class::cast)
                                            .forEach(menuItem -> {
                                                // Update links
                                                updateLink(menuItem, companyId);
                                                
                                                // Update children links if they exist
                                                Optional.ofNullable(menuItem.get("children"))
                                                    .filter(JsonNode::isArray)
                                                    .map(ArrayNode.class::cast)
                                                    .ifPresent(children -> {
                                                        IntStream.range(0, children.size())
                                                            .mapToObj(children::get)
                                                            .filter(JsonNode::isObject)
                                                            .map(ObjectNode.class::cast)
                                                            .forEach(child ->thisTransformer.updateLink(child, companyId));
                                                    });
                                            });
                                    });
                            });
                    });
            });
        
        // Write transformed JSON to output file with pretty printing
        //mapper.writerWithDefaultPrettyPrinter().writeValue(System.out, outputObj);
        outputObj.put("timeZone", timeZone);
		return mapper.convertValue(outputObj, new TypeReference<Map<String, Object>>() {});

	}
	
    private void updateLink(ObjectNode node, String companyId) {
        Optional.ofNullable(node.get("link"))
            .map(JsonNode::asText)
            .map(link -> link.replace("/portal/AlepoISP/", "/portal/"+companyId+"ISP/"))
            .ifPresent(updatedLink -> node.put("link", updatedLink));
    }
    
}
