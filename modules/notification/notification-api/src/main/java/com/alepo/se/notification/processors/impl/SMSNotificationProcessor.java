/*
 * Alepo Copyright
 */
package com.alepo.se.notification.processors.impl;

import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.notification.exception.custom.InvalidDataEncoding;
import com.alepo.se.notification.exception.custom.TriggerProcessException;
import com.alepo.se.notification.processors.factory.ProcessorObjectFactory;
import com.alepo.se.notification.processors.factory.SMSConnectionFactory;
import com.alepo.se.notification.processors.pojo.DataItem;
import com.alepo.se.notification.processors.pojo.Notification;
import com.alepo.se.notification.processors.pojo.TriggerResponse;
import com.alepo.se.notification.utils.PropertiesUtil;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Random;

import org.apache.commons.lang.StringUtils;
import org.jsmpp.InvalidResponseException;
import org.jsmpp.PDUException;
import org.jsmpp.bean.Alphabet;
import org.jsmpp.bean.ESMClass;
import org.jsmpp.bean.GSMSpecificFeature;
import org.jsmpp.bean.GeneralDataCoding;
import org.jsmpp.bean.MessageMode;
import org.jsmpp.bean.MessageType;
import org.jsmpp.bean.OptionalParameter;
import org.jsmpp.bean.OptionalParameters;
import org.jsmpp.bean.RegisteredDelivery;
import org.jsmpp.bean.SMSCDeliveryReceipt;
import org.jsmpp.extra.NegativeResponseException;
import org.jsmpp.extra.ResponseTimeoutException;
import org.jsmpp.session.SMPPSession;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class SMSNotificationProcessor extends Notification class to send SMS notifications
 * to the subscriber.
 */
@Component(service = Notification.class)
public class SMSNotificationProcessor extends Notification
{

    protected static final Log _logger = LogFactoryUtil.getLog(SMSNotificationProcessor.class);
    /** The factory. */
    SMSConnectionFactory factory = ProcessorObjectFactory.getSMSConnection();
    /** The send status. */
    protected String sendStatus;
    /** The mobile no. */
    protected String mobileNo;
    /** The split size. */
    private final int splitSize;
    /** The total size. */
    private final int totalSize;
    /** The FLASH DATA ENCODING. */
    private static int FLASH_DATA_ENCODING = 8;


    /**
     * Instantiates a new SMS notification processor.
     */
    public SMSNotificationProcessor()
    {
        splitSize = GetterUtil.get(PropertiesUtil.getInstance().getString("smpp.msg.splitSize"), 200);
        _logger.info("key:smpp.msg.splitSize, value: " + splitSize);
        totalSize = GetterUtil.get(PropertiesUtil.getInstance().getString("smpp.msg.totalSize"), 200);
        _logger.info("key:smpp.msg.totalSize, value: " + totalSize);
    }


    /*
     * Processes the trigger response.
     * 
     * @see com.alepo.notification.processors.vo.Notification#process()
     */
    public TriggerResponse process() throws TriggerProcessException
    {
        TriggerResponse response = new TriggerResponse();
        _logger.info("SMS Notification Process Started");
        try
        {
            sendStatus = "Sent Successfully";
            String contents = parseContents(parseContents());
            _logger.info(new StringBuilder().append("parsed contents  ==== ").append(contents).toString());
            if (event.getCustom1() != null && !event.getCustom1().equals(""))
            {
                String key = event.getCustom1().substring(1, event.getCustom1().length() - 1);
                if (resultMap.containsKey(key))
                {
                    mobileNo = (String) resultMap.get(key);
                }
                else
                {
                    mobileNo = parseVariable(event.getCustom1());
                }
            }
            if (StringUtils.isEmpty(mobileNo))
            {
                throw new TriggerProcessException("Mobile Number is not set");
            }
            else
            {
                String[] mobileNos = mobileNo.split(",");
                DataItem items[] = new DataItem[mobileNos.length];
                int i = 0;
                String senderAddress = parseVariable(event.getSentfrom());
                for (String msdn : mobileNos)
                {
                    String[] messageids = getMessageIds(msdn, senderAddress, contents);
                    response = processResponse(response, messageids, items, msdn, i);
                }
            }
        }
        catch (TriggerProcessException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            throw new TriggerProcessException(e.getMessage(), e);
        }
        _logger.info("SMS Notification Process Completed");
        return response;
    }


    /**
     * Returns the message ids.
     *
     * @param msdn the msdn
     * @param senderAddress the sender address
     * @param contents the contents
     * @return the message ids
     * @throws TriggerProcessException the trigger process exception
     */
    private String[] getMessageIds(String msdn, String senderAddress, String contents) throws TriggerProcessException
    {
        String[] messageidArray = {};
        try
        {
            messageidArray = submitSMS(msdn.trim(), senderAddress, contents);
        }
        catch (ResponseTimeoutException e)
        {
            if (e.getMessage().contains("submit_sm"))
            {
                _logger.info("Processed without ack for submit_sm to " + mobileNo);
                _logger.error(e);
            }
            else
            {
                _logger.info("Failed to send sms to " + mobileNo);
                _logger.error(e);
                throw new TriggerProcessException("SMS Send Failed - MSISDN=" + msdn + ", Error:" + e.getMessage(), e);
            }
        }
        catch (Exception e)
        {
            sendStatus = "Failed to send";
            _logger.error("SMS Send Failed to : " + msdn, e);
            throw new TriggerProcessException("SMS Send Failed - MSISDN=" + msdn + ", Error:" + e.getMessage(), e);
        }
        return messageidArray;
    }


    /**
     * Processes the response.
     *
     * @param response the response
     * @param messageids the messageids
     * @param items the items
     * @param msdn the msdn
     * @param i the i
     * @return the trigger response
     */
    private TriggerResponse processResponse(TriggerResponse response, String[] messageids, DataItem[] items, String msdn, int i)
    {
        try
        {
            int ii = i;
            String[] messageid = messageids;
            if (messageid == null)
            {
                messageid = new String[1];
            }
            DataItem item = new DataItem();
            item.setKey(msdn);
            item.setValue(arrayToString(messageid, ", "));
            items[ii++] = item;
            _logger.info("SMS Send Successfully to : " + msdn);
            response.setDataItems(items);
            response.setResponseDate(new Date());
            response.setNotificationId(getNotificationId());
            response.setStatusCode(102);
            response.setStatusMessage("Sent SMS Successfully - MSISDN=" + msdn);
        }
        catch (Exception e)
        {
            _logger.error(e.getMessage());
            _logger.error(e);
        }
        return response;
    }


    /**
     * Submits the SMS.
     * 
     * @param MSISDN the msisdn
     * @param senderAddr the sender addr
     * @param message the message
     * @return the string[]
     * @throws PDUException the PDU exception
     * @throws ResponseTimeoutException the response timeout exception
     * @throws InvalidResponseException the invalid response exception
     * @throws NegativeResponseException the negative response exception
     * @throws IOException Signals that an I/O exception has occurred.
     * @throws InvalidDataEncoding
     */
    private String[] submitSMS(String MSISDN, String senderAddr, String message)
            throws PDUException, ResponseTimeoutException, InvalidResponseException, NegativeResponseException, IOException, InvalidDataEncoding
    {
        String newMessage = message;
        if (StringUtils.isEmpty(newMessage))
        {
            newMessage = "";
        }
        String msgId[] = null;
        int totalSegments = 0;
        SMPPSession session = factory.getSession();
        RegisteredDelivery registeredDelivery = new RegisteredDelivery(SMSCDeliveryReceipt.DEFAULT);
        GeneralDataCoding dataCoding = new GeneralDataCoding();
        byte[] messageBytes = newMessage.getBytes(Charset.defaultCharset());
        if (event.getCustom4() != null && GetterUtil.getInteger(event.getCustom4()) == FLASH_DATA_ENCODING)
        {
            messageBytes = newMessage.getBytes("UTF-16");
        }
        if (messageBytes.length > totalSize)
        {
            totalSegments = getTotalSegmentsForTextMessage(messageBytes, splitSize);
        }
        _logger.info(new StringBuilder().append("Total segments of message : ").append(totalSegments).toString());
        String priority_s = PropertiesUtil.getInstance().getString("smpp.msg.priority");
        if (StringUtils.isEmpty(priority_s))
        {
            priority_s = "0";
        }
        int priority = 0;
        try
        {
            priority = Integer.parseInt(priority_s);
        }
        catch (Exception e)
        {
            _logger.error("Invalid value of smpp.msg.priority configured : " + priority_s);
            _logger.error("For value of smpp.msg.priority configured : " + e.getCause());
        }
        if (event.getCustom4() != null)
        {
            dataCoding = new GeneralDataCoding(getSMSDataEncoding(event.getCustom4()));
        }
        _logger.info("Data Encoding Configuration : " + dataCoding);
        if (totalSegments == 0)
        {
            factory.setEmsClass(GSMSpecificFeature.DEFAULT);
            _logger.info("GSMSpecificFeature : " + factory.getEmsClass());
            ESMClass esmClass = new ESMClass(MessageMode.DEFAULT, MessageType.DEFAULT, factory.getEmsClass());
            msgId = new String[1];
            msgId[0] = session.submitShortMessage(factory.getServiceType(), factory.getSourceTON(), factory.getSourceNPI(), senderAddr,
                    factory.getDestTON(), factory.getDestNPI(), MSISDN, esmClass, (byte) 0, (byte) priority, null, null,
                    new RegisteredDelivery(SMSCDeliveryReceipt.DEFAULT), (byte) 0, dataCoding, (byte) 0, messageBytes, new OptionalParameter[0]);
        }
        else
        {
            Random random = new Random();
            OptionalParameter sarMsgRefNum = OptionalParameters.newSarMsgRefNum((short) random.nextInt());
            OptionalParameter sarTotalSegments = OptionalParameters.newSarTotalSegments(totalSegments);
            // Method changed
            byte segmentData[][] = splitUnicodeMessage(messageBytes, splitSize, totalSegments);// splitIntoByteArray(messageBytes,
                                                                                               // splitSize,totalSegments);
            factory.setEmsClass(GSMSpecificFeature.UDHI);
            _logger.info("Default GSMSpecificFeature : " + factory.getEmsClass());
            ESMClass esmClass = new ESMClass(MessageMode.DEFAULT, MessageType.DEFAULT, factory.getEmsClass());
            _logger.debug("Long SMS total Segments: " + totalSegments);
            for (int i = 0; i < segmentData.length; i++)
            {
                _logger.debug("Segment:" + i + ", size=" + segmentData[i].length + ", Data= " + Arrays.toString(segmentData[i]));
            }
            int seqNum = 0;
            msgId = new String[totalSegments];
            for (int i = 0; i < totalSegments; i++)
            {
                seqNum = i + 1;
                OptionalParameter sarSegmentSeqnum = OptionalParameters.newSarSegmentSeqnum(seqNum);
                msgId[i] = session.submitShortMessage(factory.getServiceType(), factory.getSourceTON(), factory.getSourceNPI(), senderAddr,
                        factory.getDestTON(), factory.getDestNPI(), MSISDN, esmClass, (byte) 0, (byte) priority, null, null, registeredDelivery,
                        (byte) 0, dataCoding, (byte) 0, segmentData[i], new OptionalParameter[]{sarMsgRefNum, sarSegmentSeqnum, sarTotalSegments});
                _logger.info(new StringBuilder().append("Message id  for segment ").append(seqNum).append(" out of totalsegment ")
                        .append(totalSegments).append(" is ").append(msgId[i]).toString());
            }
        }
        return msgId;
    }


    private Alphabet getSMSDataEncoding(String string) throws InvalidDataEncoding
    {
        int encoding = GetterUtil.getInteger(event.getCustom4());
        Alphabet encodingValue = Alphabet.ALPHA_DEFAULT;
        switch (encoding)
        {
            case 0 :
                encodingValue = Alphabet.ALPHA_DEFAULT;
                break;
            case 1 :
                encodingValue = Alphabet.ALPHA_IA5;
                break;
            case 2 :
                encodingValue = Alphabet.ALPHA_UNSPECIFIED_2;
                break;
            case 3 :
                encodingValue = Alphabet.ALPHA_LATIN1;
                break;
            case 4 :
                encodingValue = Alphabet.ALPHA_8_BIT;
                break;
            case 5 :
                encodingValue = Alphabet.ALPHA_JIS;
                break;
            case 6 :
                encodingValue = Alphabet.ALPHA_CYRILLIC;
                break;
            case 7 :
                encodingValue = Alphabet.ALPHA_LATIN_HEBREW;
                break;
            case 8 :
                encodingValue = Alphabet.ALPHA_UCS2;
                break;
            default :
                throw new InvalidDataEncoding();
        }
        return encodingValue;
    }


    /**
     * Returns the total segments for text message.
     * 
     * @param message the message
     * @param splitPos the split pos
     * @return the total segments for text message
     */
    private int getTotalSegmentsForTextMessage(byte[] message, int splitPos)
    {
        int totalsegments = 0;
        if (message.length > splitPos)
        {
            totalsegments = message.length / splitPos + (message.length % splitPos <= 0 ? 0 : 1);
        }
        return totalsegments;
    }


    /**
     * Splits the segments into byte array.
     * 
     * @param msg the msg
     * @param pos the pos
     * @param totalSegments the total segments
     * @return the byte[][]
     */
    // TODO: Tobe removed
    @SuppressWarnings("unused")
    private byte[][] splitIntoByteArray(byte[] msg, int pos, int totalSegments)
    {
        byte segmentData[][] = new byte[totalSegments][];
        for (int i = 0; i < totalSegments; i++)
        {
            int startPos = i * pos;
            int endPos = (i + 1) * pos;
            if (endPos >= msg.length)
            {
                endPos = msg.length;
            }
            segmentData[i] = Arrays.copyOfRange(msg, startPos, endPos);
        }
        return segmentData;
    }


    /**
     * Converts array to string.
     * 
     * @param a the a
     * @param separator the separator
     * @return the string
     */
    public String arrayToString(String a[], String separator)
    {
        if (a == null || separator == null)
        {
            return null;
        }
        StringBuffer result = new StringBuffer();
        if (a.length > 0)
        {
            result.append(a[0]);
            for (int i = 1; i < a.length; i++)
            {
                result.append(separator);
                result.append(a[i]);
            }
        }
        return result.toString();
    }


    /*
     * Writes the operation history.
     * 
     * @see com.alepo.notification.processors.vo.Notification#writeOperationHistory()
     */
    @Override
    protected void writeOperationHistory()
    {
        try
        {
            long eventIndex = 0L;
            DynamicQuery dynamicQuery = OperationsEventLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("commandName").eq("sendSMS"));
            List<Object> list = OperationsEventLocalServiceUtil.dynamicQuery(dynamicQuery);
            eventIndex = ((OperationsEvent) list.get(0)).getOperationsEventIndex();
            _logger.debug("Result Map " + resultMap);
            StringBuffer smsDesc = new StringBuffer("");
            if (mobileNo != null)
            {
                smsDesc.append("To : ").append(mobileNo);
            }
            writeNotificationOperationHistory(eventIndex, smsDesc.toString(), sendStatus);
        }
        catch (Exception ex)
        {
            _logger.error("Error while writting operation history [" + ex.getMessage() + "]");
        }
    }


    private byte[][] splitUnicodeMessage(byte[] aMessage, Integer maximumMultipartMessageSegmentSize, int numberOfSegments)
    {
        final byte UDHIE_HEADER_LENGTH = 0x05;
        final byte UDHIE_IDENTIFIER_SAR = 0x00;
        final byte UDHIE_SAR_LENGTH = 0x03;
        // determine how many messages have to be sent
        int messageLength = aMessage.length;
        // prepare array for all of the msg segments
        byte[][] segments = new byte[numberOfSegments][];
        int lengthOfData;
        // generate new reference number
        byte[] referenceNumber = new byte[1];
        // new Random().nextBytes(referenceNumber);
        // split the message adding required headers
        for (int i = 0; i < numberOfSegments; i++)
        {
            if (numberOfSegments - i == 1)
            {
                lengthOfData = messageLength - i * maximumMultipartMessageSegmentSize;
            }
            else
            {
                lengthOfData = maximumMultipartMessageSegmentSize;
            }
            // new array to store the header
            segments[i] = new byte[6 + lengthOfData];
            // UDH header
            // doesn't include itself, its header length
            segments[i][0] = UDHIE_HEADER_LENGTH;
            // SAR identifier
            segments[i][1] = UDHIE_IDENTIFIER_SAR;
            // SAR length
            segments[i][2] = UDHIE_SAR_LENGTH;
            // reference number (same for all messages)
            segments[i][3] = referenceNumber[0];
            // total number of segments
            segments[i][4] = (byte) numberOfSegments;
            // segment number
            segments[i][5] = (byte) (i + 1);
            // copy the data into the array
            _logger.debug("lengthOfData : " + lengthOfData);
            System.arraycopy(aMessage, (i * maximumMultipartMessageSegmentSize), segments[i], 6, lengthOfData);
        }
        return segments;
    }
}