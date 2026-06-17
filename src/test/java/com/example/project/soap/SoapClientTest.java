package com.example.project.soap;

import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.stereotype.Component;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class SoapClientTest {

    @Mock
    private SOAPConnectionFactory soapConnectionFactory;

    @Mock
    private MessageFactory messageFactory;

    @Mock
    private SOAPConnection soapConnection;

    @InjectMocks
    private SoapClient soapClient;

    @BeforeEach
    public void setup() {
        when(soapConnectionFactory.newInstance()).thenReturn(soapConnectionFactory);
        when(messageFactory.createMessage()).thenReturn(SOAPMessage.class);
        when(soapConnectionFactory.createConnection()).thenReturn(soapConnection);
    }

    @Test
    public void testCallSoap_ValidInput_ReturnsSoapResponse() throws Exception {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";
        SOAPMessage expectedResponse = SOAPMessage.class;

        when(soapConnection.call(any(), anyString())).thenReturn(expectedResponse);

        // Act
        SOAPMessage actualResponse = soapClient.callSoap(fromDate, toDate);

        // Assert
        assertEquals(expectedResponse, actualResponse);
    }

    @Test
    public void testCallSoap_NullFromDate_ThrowsException() {
        // Arrange
        String fromDate = null;
        String toDate = "2022-01-31";

        // Act and Assert
        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testCallSoap_EmptyFromDate_ThrowsException() {
        // Arrange
        String fromDate = "";
        String toDate = "2022-01-31";

        // Act and Assert
        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testBuildRequest_ValidInput_ReturnsSoapMessage() throws Exception {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        // Act
        SOAPMessage actualResponse = soapClient.buildRequest(fromDate, toDate);

        // Assert
        assertNotNull(actualResponse);
    }

    @Test
    public void testBuildRequest_NullFromDate_ThrowsException() {
        // Arrange
        String fromDate = null;
        String toDate = "2022-01-31";

        // Act and Assert
        assertThrows(Exception.class, () -> soapClient.buildRequest(fromDate, toDate));
    }

    @Test
    public void testBuildRequest_EmptyFromDate_ThrowsException() {
        // Arrange
        String fromDate = "";
        String toDate = "2022-01-31";

        // Act and Assert
        assertThrows(Exception.class, () -> soapClient.buildRequest(fromDate, toDate));
    }
}