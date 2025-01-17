package com.alepo.se.rest.api.helper;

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
                "url-pattern=/o/rest-services/*"},
        service = Filter.class)
public class GenericRestResponseHandler implements Filter
{

    private static final Log _log = LogFactoryUtil.getLog(GenericRestResponseHandler.class);
    private HttpServletResponse response;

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
        this.response = (HttpServletResponse) response;
        // Create wrapper to capture response
        ResponseWrapper responseWrapper = new ResponseWrapper(this.response);
        try
        {
            // Continue filter chain
            chain.doFilter(request, responseWrapper);
            // Get the captured content
            String responseContent = responseWrapper.getCapturedContent();
            int statusCode = responseWrapper.getStatus();
            String contentType = responseWrapper.getContentType();
            // Process response
            processResponse(statusCode, contentType, responseContent);
        }
        catch (Exception e)
        {
            _log.error("Error in REST Response Filter: " + e.getMessage(), e);
            handleErrorResponse(e);
        }
    }


    private void processResponse(int statusCode, String contentType, String content) throws IOException
    {
        if (_log.isInfoEnabled())
        {
            _log.info(String.format("Response - Status: %d, Content-Type: %s", statusCode, contentType));
            _log.info("Response Content: " + content);
        }
        if (contentType != null && statusCode >= 400)
        {
            if (contentType.contains("application/xml") || contentType.contains("text/xml"))
            {
                handleXmlResponse(content, statusCode);
            }
            else if (contentType.contains("application/json"))
            {
                handleJsonResponse(content, statusCode);
            }
            else
            {
                // Handle other content types
                handleJsonResponse(content, statusCode);
            }
        }
        else
        {
            response.getWriter().write(content);
        }
    }


    private void handleJsonResponse(String content, int statusCode) throws IOException
    {
        try
        {
            if (isValidJsonJackson(content))
            {
                response.setStatus(statusCode);
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write(content);
            }
            else if (statusCode >= 400)
            {
                String errorResponse = String.format("{\"errorCode\": \"%d\"," + "\"errorMessage\": \"%s\"}", statusCode,
                        getErrorMessage(statusCode));
                _log.error("Error Response (JSON) - Status " + statusCode + ": " + errorResponse);
                // Send error response
                response.setStatus(statusCode);
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write(errorResponse);
            }
            else
            {
                _log.info("Successful JSON Response: " + content);
                // Send original response
                response.setStatus(statusCode);
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write(content);
            }
        }
        catch (Exception e)
        {
            _log.error("Error processing JSON response: " + e.getMessage(), e);
            handleErrorResponse(e);
        }
    }


    private void handleXmlResponse(String content, int statusCode) throws IOException
    {
        try
        {
            if (statusCode >= 400)
            {
                String errorResponse = String.format("{\"errorCode\": \"%d\"," + "\"errorMessage\": \"%s\"," + "\"details\": \"%s\"}", statusCode,
                        getErrorMessage(statusCode), content.replace("\"", "\\\"").replace("\n", " "));
                _log.error("Error Response (XML converted to JSON) - Status " + statusCode + ": " + errorResponse);
                // Convert XML error to JSON format and send
                response.setStatus(statusCode);
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write(errorResponse);
            }
            else
            {
                _log.info("Successful XML Response: " + content);
                // Send original XML response
                response.setStatus(statusCode);
                response.setContentType("application/xml");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write(content);
            }
        }
        catch (Exception e)
        {
            _log.error("Error processing XML response: " + e.getMessage(), e);
            handleErrorResponse(e);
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
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.readTree(jsonString);
            return true;
        }
        catch (Exception e)
        {
            return false;
        }
    }


    private String getErrorMessage(int statusCode)
    {
        if (statusCode == HttpServletResponse.SC_BAD_REQUEST)
        {
            return "Bad Request";
        }
        else if (statusCode == HttpServletResponse.SC_UNAUTHORIZED)
        {
            return "Unauthorized Access";
        }
        else if (statusCode == HttpServletResponse.SC_FORBIDDEN)
        {
            return "Access Forbidden";
        }
        else if (statusCode == HttpServletResponse.SC_NOT_FOUND)
        {
            return "Resource Not Found";
        }
        else if (statusCode == HttpServletResponse.SC_METHOD_NOT_ALLOWED)
        {
            return "Method Not Allowed";
        }
        else if (statusCode == HttpServletResponse.SC_INTERNAL_SERVER_ERROR)
        {
            return "Internal Server Error";
        }
        else if (statusCode == HttpServletResponse.SC_SERVICE_UNAVAILABLE)
        {
            return "Service Unavailable";
        }
        else
        {
            return "Unknown Error";
        }
    }


    private void handleErrorResponse(Exception e) throws IOException
    {
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        String errorJson = String.format("{\"errorCode\": \"%d\"," + "\"errorMessage\": \"%s\"}", HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Internal Server Error");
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