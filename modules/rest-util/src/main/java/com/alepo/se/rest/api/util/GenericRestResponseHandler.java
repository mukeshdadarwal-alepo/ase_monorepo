package com.alepo.se.rest.api.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.WriteListener;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;

import org.osgi.service.component.annotations.Component;


@Component(
        immediate = true, property = {"dispatcher=REQUEST", "dispatcher=FORWARD", "servlet-context-name=", "servlet-filter-name=REST Response Filter",
                "url-pattern=/o/rest-services/*", "url-pattern=/o/aaa-ems/*"},
        service = Filter.class)
public class GenericRestResponseHandler implements Filter
{

    private static final Log _log = LogFactoryUtil.getLog(GenericRestResponseHandler.class);
    
    // Cache the ObjectMapper instance as a static final field for reuse
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    
    // Pre-compute error messages as constants
    private static final String ERROR_BAD_REQUEST = "Bad Request";
    private static final String ERROR_UNAUTHORIZED = "Unauthorized Access";
    private static final String ERROR_FORBIDDEN = "Access Forbidden";
    private static final String ERROR_NOT_FOUND = "Resource Not Found";
    private static final String ERROR_METHOD_NOT_ALLOWED = "Method Not Allowed";
    private static final String ERROR_INTERNAL_SERVER = "Internal Server Error";
    private static final String ERROR_SERVICE_UNAVAILABLE = "Service Unavailable";
    private static final String ERROR_UNKNOWN = "Unknown Error";

    // Define ResponseWrapper as inner class
    private static class ResponseWrapper extends HttpServletResponseWrapper
    {

        private final ByteArrayOutputStream capture;
        private ServletOutputStream output;
        private PrintWriter writer;


        public ResponseWrapper(HttpServletResponse response)
        {
            super(response);
            capture = new ByteArrayOutputStream();
        }


        @Override
        public ServletOutputStream getOutputStream() throws IOException
        {
            if (writer != null)
            {
                throw new IllegalStateException("getWriter() has already been called on this response.");
            }
            if (output == null)
            {
                output = new ServletOutputStream()
                {

                    @Override
                    public void write(int b) throws IOException
                    {
                        capture.write(b);
                    }


                    @Override
                    public boolean isReady()
                    {
                        return true;
                    }


                    @Override
                    public void setWriteListener(WriteListener writeListener)
                    {
                        // Not implementing async writing
                    }
                };
            }
            return output;
        }


        @Override
        public PrintWriter getWriter() throws IOException
        {
            if (output != null)
            {
                throw new IllegalStateException("getOutputStream() has already been called on this response.");
            }
            if (writer == null)
            {
                writer = new PrintWriter(new OutputStreamWriter(capture, StandardCharsets.UTF_8), true);
            }
            return writer;
        }


        public String getCapturedContent() throws IOException
        {
            if (writer != null)
            {
                writer.flush();
            }
            if (output != null)
            {
                output.flush();
            }
            return capture.toString(StandardCharsets.UTF_8.name());
        }
    }


    @Override
    public void init(FilterConfig filterConfig)
    {
        if (_log.isInfoEnabled())
        {
            _log.info("Initializing REST Response Detection Filter");
        }
    }


    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException
    {
        // Create wrapper to capture response
        ResponseWrapper responseWrapper = new ResponseWrapper((HttpServletResponse) response);
        try
        {
            // Continue filter chain
            chain.doFilter(request, responseWrapper);
            // Get the captured content
            String responseContent = responseWrapper.getCapturedContent();
            int statusCode = responseWrapper.getStatus();
            String contentType = responseWrapper.getContentType();
            // Process response
            processResponse(statusCode, contentType, responseContent, (HttpServletResponse) response);
        }
        catch (Exception e)
        {
            _log.error("Error in REST Response Filter: " + e.getMessage(), e);
            handleErrorResponse(e, (HttpServletResponse) response);
        }
        response = null;
    }


    private void processResponse(int statusCode, String contentType, String content, HttpServletResponse response) throws IOException
    {
        if (contentType != null && statusCode >= HttpServletResponse.SC_BAD_REQUEST)
        {
            handleJsonResponse(content, statusCode, response);
        }
        else
        {
            response.getWriter().write(content);
        }
    }


    private void handleJsonResponse(String content, int statusCode, HttpServletResponse response) throws IOException
    {
        try
        {
            String responseMessage = content;
            if (statusCode != HttpServletResponse.SC_FORBIDDEN && isValidJsonJackson(responseMessage))
            {
                _log.debug("Validating Response " + statusCode);
            }
            else if (statusCode == HttpServletResponse.SC_FORBIDDEN)
            {
                statusCode = HttpServletResponse.SC_UNAUTHORIZED;
                responseMessage = String.format("{\"errorCode\":\"%d\"," + "\"errorMessage\":\"%s\"}", statusCode, getErrorMessage(statusCode));
            }
            else if (statusCode >= 400)
            {
                responseMessage = String.format("{\"errorCode\":\"%d\"," + "\"errorMessage\":\"%s\"}", statusCode, getErrorMessage(statusCode));
                _log.debug("Error Response (JSON) - Status " + statusCode + ": " + responseMessage);
            }
            response.setStatus(statusCode);
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write(responseMessage);
        }
        catch (Exception e)
        {
            _log.error("Error processing JSON response: " + e.getMessage(), e);
            handleErrorResponse(e, response);
        }
    }


    public static boolean isValidJsonJackson(String jsonString)
    {
        if (jsonString == null || jsonString.trim().isEmpty())
        {
            return false;
        }
        try
        {
            // Use cached ObjectMapper instance
            OBJECT_MAPPER.readTree(jsonString);
            return true;
        }
        catch (Exception e)
        {
            return false;
        }
    }


    private String getErrorMessage(int statusCode)
    {
        // Use pre-computed error messages
        switch (statusCode) {
            case HttpServletResponse.SC_BAD_REQUEST:
                return ERROR_BAD_REQUEST;
            case HttpServletResponse.SC_UNAUTHORIZED:
                return ERROR_UNAUTHORIZED;
            case HttpServletResponse.SC_FORBIDDEN:
                return ERROR_FORBIDDEN;
            case HttpServletResponse.SC_NOT_FOUND:
                return ERROR_NOT_FOUND;
            case HttpServletResponse.SC_METHOD_NOT_ALLOWED:
                return ERROR_METHOD_NOT_ALLOWED;
            case HttpServletResponse.SC_INTERNAL_SERVER_ERROR:
                return ERROR_INTERNAL_SERVER;
            case HttpServletResponse.SC_SERVICE_UNAVAILABLE:
                return ERROR_SERVICE_UNAVAILABLE;
            default:
                return ERROR_UNKNOWN;
        }
    }


    private void handleErrorResponse(Exception e, HttpServletResponse response) throws IOException
    {
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        String errorJson = String.format("{\"errorCode\": \"%d\"," + "\"errorMessage\": \"%s\"}", HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                ERROR_INTERNAL_SERVER);
        response.getWriter().write(errorJson);
    }


    @Override
    public void destroy()
    {
        if (_log.isInfoEnabled())
        {
            _log.info("Destroying REST Response Filter");
        }
    }
}