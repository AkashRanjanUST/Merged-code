package com.costco.replatform.foundation.printrouter.service;

import com.costco.replatform.foundation.printrouter.config.PrinterIppProperties;
import com.costco.replatform.foundation.printrouter.model.ActiveDirectoryDiscoveryResponse;
import com.costco.replatform.foundation.printrouter.model.ApiResponse;
import com.costco.replatform.foundation.printrouter.model.PrinterMetadata;
import com.costco.replatform.foundation.printrouter.security.JasyptEncryptor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.naming.NamingException;
import org.springframework.test.util.ReflectionTestUtils;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.lang.reflect.Method;
import java.util.List;

import javax.naming.NamingEnumeration;
import javax.naming.directory.BasicAttributes;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.ldap.LdapContext;

import static org.mockito.ArgumentMatchers.*;

class ActiveDirectoryDiscoveryServiceTest {

    private ActiveDirectoryDiscoveryService service;

    @BeforeEach
    void setUp() {

        PrinterIppProperties properties =
                new PrinterIppProperties();

        JasyptEncryptor encryptor =
                mock(JasyptEncryptor.class);

        service =
                new ActiveDirectoryDiscoveryService(
                        properties,
                        encryptor);
    }

    @Test
    void extractIpAddress_validIp()
            throws Exception {

        Method method =
                ActiveDirectoryDiscoveryService.class
                        .getDeclaredMethod(
                                "extractIpAddress",
                                String.class);

        method.setAccessible(true);

        String result =
                (String) method.invoke(
                        service,
                        "IP_10.20.30.40");

        assertEquals(
                "10.20.30.40",
                result);
    }

    @Test
    void discoverPrintersByLocation_whenConnectionFails_returnsResponse()
            throws Exception {

        PrinterIppProperties properties =
                new PrinterIppProperties();

        JasyptEncryptor encryptor =
                mock(JasyptEncryptor.class);

        ActiveDirectoryDiscoveryService service =
                new ActiveDirectoryDiscoveryService(
                        properties,
                        encryptor);

        ReflectionTestUtils.setField(
                service,
                "dcProtocol",
                "ldap://");

        ReflectionTestUtils.setField(
                service,
                "dcHost",
                "invalid-host");

        ReflectionTestUtils.setField(
                service,
                "dcPort",
                ":389");

        ReflectionTestUtils.setField(
                service,
                "bindUser",
                "user");

        ReflectionTestUtils.setField(
                service,
                "bindPassword",
                "password");

        ReflectionTestUtils.setField(
                service,
                "domainDn",
                "dc=test,dc=com");

        ApiResponse<ActiveDirectoryDiscoveryResponse> response =
                service.discoverPrintersByLocation(null);

        assertNotNull(response);

        assertTrue(response.isSuccess());

        assertNotNull(response.getResponse());
    }

    @Test
    void extractIpAddress_withoutIp_returnsNull()
            throws Exception {

        Method method =
                ActiveDirectoryDiscoveryService.class
                        .getDeclaredMethod(
                                "extractIpAddress",
                                String.class);

        method.setAccessible(true);

        String result =
                (String) method.invoke(
                        service,
                        "USB001");

        assertNull(result);
    }

    @Test
    void extractIpAddress_nullValue_returnsNull()
            throws Exception {

        Method method =
                ActiveDirectoryDiscoveryService.class
                        .getDeclaredMethod(
                                "extractIpAddress",
                                String.class);

        method.setAccessible(true);

        String result =
                (String) method.invoke(
                        service,
                        new Object[]{null});

        assertNull(result);
    }

    @Test
    void escapeLDAPSearchFilter_escapesSpecialCharacters()
            throws Exception {

        Method method =
                ActiveDirectoryDiscoveryService.class
                        .getDeclaredMethod(
                                "escapeLDAPSearchFilter",
                                String.class);

        method.setAccessible(true);

        String result =
                (String) method.invoke(
                        null,
                        "abc*(test)\0");

        assertEquals(
                "abc\\2a\\28test\\29\\00",
                result);
    }

    @Test
    void searchPrintQueues_withNullLocation_returnsPrinter()
            throws Exception {

        LdapContext ctx =
                mock(LdapContext.class);

        @SuppressWarnings("unchecked")
        NamingEnumeration<SearchResult> enumeration =
                mock(NamingEnumeration.class);

        SearchResult searchResult =
                mock(SearchResult.class);

        Attributes attributes =
                new javax.naming.directory.BasicAttributes();

        attributes.put("cn", "PRINTER1");
        attributes.put("printsharename", "SHARE1");
        attributes.put("shortservername", "SERVER1");
        attributes.put("location", "STORE1");
        attributes.put("drivername", "HP");
        attributes.put("portname", "IP_10.20.30.40");

        when(ctx.search(
                anyString(),
                anyString(),
                any(SearchControls.class)))
                .thenReturn(enumeration);

        when(enumeration.hasMore())
                .thenReturn(true, false);

        when(enumeration.next())
                .thenReturn(searchResult);

        when(searchResult.getAttributes())
                .thenReturn(attributes);

        when(ctx.getResponseControls())
                .thenReturn(null);

        Method method =
                ActiveDirectoryDiscoveryService.class
                        .getDeclaredMethod(
                                "searchPrintQueues",
                                LdapContext.class,
                                String.class,
                                String.class);

        method.setAccessible(true);

        @SuppressWarnings("unchecked")
        List<PrinterMetadata> printers =
                (List<PrinterMetadata>) method.invoke(
                        service,
                        ctx,
                        "dc=test,dc=com",
                        null);

        assertEquals(
                1,
                printers.size());

        assertEquals(
                "PRINTER1",
                printers.get(0).getPrinterName());

        assertEquals(
                "10.20.30.40",
                printers.get(0).getIpAddress());

        verify(enumeration).close();
    }

    @Test
    void getFirstValue_attributeExists()
            throws Exception {

        Attributes attributes =
                mock(Attributes.class);

        Attribute attribute =
                mock(Attribute.class);

        when(attributes.get("cn"))
                .thenReturn(attribute);

        when(attribute.get())
                .thenReturn("PRINTER001");

        Method method =
                ActiveDirectoryDiscoveryService.class
                        .getDeclaredMethod(
                                "getFirstValue",
                                Attributes.class,
                                String.class);

        method.setAccessible(true);

        String result =
                (String) method.invoke(
                        service,
                        attributes,
                        "cn");

        assertEquals(
                "PRINTER001",
                result);
    }

    @Test
    void getFirstValue_attributeMissing_returnsEmptyString()
            throws Exception {

        Attributes attributes =
                mock(Attributes.class);

        when(attributes.get("cn"))
                .thenReturn(null);

        Method method =
                ActiveDirectoryDiscoveryService.class
                        .getDeclaredMethod(
                                "getFirstValue",
                                Attributes.class,
                                String.class);

        method.setAccessible(true);

        String result =
                (String) method.invoke(
                        service,
                        attributes,
                        "cn");

        assertEquals(
                "",
                result);
    }

    @Test
    @SuppressWarnings("unchecked")
    void searchPrintQueues_twoArg_coversPaginationReferralAndResults() throws Exception {
        LdapContext ctx = mock(LdapContext.class);
        NamingEnumeration<SearchResult> page1Enum = mock(NamingEnumeration.class);
        NamingEnumeration<SearchResult> page2Enum = mock(NamingEnumeration.class);
        SearchResult searchResult = mock(SearchResult.class);

        Attributes attrs = new BasicAttributes();
        attrs.put("cn", "ZEBRA-01");
        attrs.put("printsharename", "SHARE1");
        attrs.put("shortservername", "SRV1");
        attrs.put("location", "LOC1");
        attrs.put("drivername", "ZDesigner");

        when(ctx.search(eq("dc=test,dc=com"), eq("(objectCategory=printQueue)"), any(SearchControls.class)))
                .thenReturn(page1Enum, page2Enum);

        // Page 1: returns 1 result then stops, followed by a non-empty PagedResultsResponseControl cookie
        when(page1Enum.hasMore()).thenReturn(true, false);
        when(page1Enum.next()).thenReturn(searchResult);
        when(searchResult.getAttributes()).thenReturn(attrs);

        javax.naming.ldap.PagedResultsResponseControl pageControl =
                mock(javax.naming.ldap.PagedResultsResponseControl.class);
        when(pageControl.getCookie()).thenReturn(new byte[]{1, 2}, new byte[0]);
        javax.naming.ldap.Control otherControl = mock(javax.naming.ldap.Control.class);

        // Page 2: throws PartialResultException to cover the referral catch block, then empty cookie ends loop
        when(page2Enum.hasMore()).thenThrow(new javax.naming.PartialResultException("Referral skipped"));
        when(ctx.getResponseControls()).thenReturn(new javax.naming.ldap.Control[]{otherControl, pageControl});

        Method method = ActiveDirectoryDiscoveryService.class
                .getDeclaredMethod("searchPrintQueues", LdapContext.class, String.class);
        method.setAccessible(true);

        List<PrinterMetadata> printers = (List<PrinterMetadata>) method.invoke(service, ctx, "dc=test,dc=com");

        assertEquals(1, printers.size());
        assertEquals("ZEBRA-01", printers.get(0).getPrinterName());
        verify(page1Enum).close();
        verify(page2Enum).close();
    }

    @Test
    void getFirstValue_whenNamingExceptionThrown_returnsEmptyString() throws Exception {
        Attributes attributes = mock(Attributes.class);
        Attribute attribute = mock(Attribute.class);

        when(attributes.get("cn")).thenReturn(attribute);
        when(attribute.get()).thenThrow(new NamingException("Attribute read error"));

        Method method = ActiveDirectoryDiscoveryService.class
                .getDeclaredMethod("getFirstValue", Attributes.class, String.class);
        method.setAccessible(true);

        String result = (String) method.invoke(service, attributes, "cn");
        assertEquals("", result);
    }

    @Test
    @SuppressWarnings("unchecked")
    void searchPrintQueues_threeArg_coversNonBlankLocationPaginationAndReferral() throws Exception {
        LdapContext ctx = mock(LdapContext.class);
        NamingEnumeration<SearchResult> page1Enum = mock(NamingEnumeration.class);
        NamingEnumeration<SearchResult> page2Enum = mock(NamingEnumeration.class);

        // 1. Blank location ("   ") -> uses default filter "(objectCategory=printQueue)"
        when(ctx.search(eq("dc=test,dc=com"), eq("(objectCategory=printQueue)"), any(SearchControls.class)))
                .thenReturn(page1Enum);
        when(page1Enum.hasMore()).thenReturn(false);
        when(ctx.getResponseControls()).thenReturn(null);

        Method method = ActiveDirectoryDiscoveryService.class
                .getDeclaredMethod("searchPrintQueues", LdapContext.class, String.class, String.class);
        method.setAccessible(true);

        List<PrinterMetadata> blankLocResult =
                (List<PrinterMetadata>) method.invoke(service, ctx, "dc=test,dc=com", "   ");
        assertTrue(blankLocResult.isEmpty());
        verify(page1Enum).close();

        // 2. Non-blank location ("WH*1") -> escapes filter, hits PartialResultException, loops via cookie
        NamingEnumeration<SearchResult> filteredPage1 = mock(NamingEnumeration.class);
        NamingEnumeration<SearchResult> filteredPage2 = mock(NamingEnumeration.class);

        when(ctx.search(
                eq("dc=test,dc=com"),
                eq("(&(objectCategory=printQueue)(location=*WH\\2a1*))"),
                any(SearchControls.class)))
                .thenReturn(filteredPage1, filteredPage2);

        when(filteredPage1.hasMore()).thenThrow(new javax.naming.PartialResultException("Referral"));
        when(filteredPage2.hasMore()).thenReturn(false);

        javax.naming.ldap.PagedResultsResponseControl pageControl =
                mock(javax.naming.ldap.PagedResultsResponseControl.class);
        when(pageControl.getCookie()).thenReturn(new byte[]{1}, new byte[0]);
        javax.naming.ldap.Control nonPagingControl = mock(javax.naming.ldap.Control.class);

        when(ctx.getResponseControls()).thenReturn(new javax.naming.ldap.Control[]{nonPagingControl, pageControl});

        List<PrinterMetadata> filteredResult =
                (List<PrinterMetadata>) method.invoke(service, ctx, "dc=test,dc=com", "  WH*1  ");
        assertTrue(filteredResult.isEmpty());
        verify(filteredPage1).close();
        verify(filteredPage2).close();
    }

    @Test
    @SuppressWarnings("unchecked")
    void discoverPrintersByLocation_withMockedInitialLdapContext_coversSuccessAndCloseError() throws Exception {
        PrinterIppProperties props = new PrinterIppProperties();
        props.setCredEncoded(true);

        JasyptEncryptor mockEncryptor = mock(JasyptEncryptor.class);
        when(mockEncryptor.decrypt("encUser")).thenReturn("decUser");
        when(mockEncryptor.decrypt("encPass")).thenReturn("decPass");

        ActiveDirectoryDiscoveryService localService = new ActiveDirectoryDiscoveryService(props, mockEncryptor);
        ReflectionTestUtils.setField(localService, "dcProtocol", "ldap://");
        ReflectionTestUtils.setField(localService, "dcHost", "localhost");
        ReflectionTestUtils.setField(localService, "dcPort", ":389");
        ReflectionTestUtils.setField(localService, "bindUser", "encUser");
        ReflectionTestUtils.setField(localService, "bindPassword", "encPass");
        ReflectionTestUtils.setField(localService, "domainDn", "dc=test,dc=com");

        NamingEnumeration<SearchResult> enumeration = mock(NamingEnumeration.class);
        when(enumeration.hasMore()).thenReturn(false);

        // Mock InitialLdapContext construction in memory so connect(), try-block, and finally ctx.close() execute
        try (org.mockito.MockedConstruction<javax.naming.ldap.InitialLdapContext> mockedCtx =
                     mockConstruction(javax.naming.ldap.InitialLdapContext.class, (mock, context) -> {
                         when(mock.search(anyString(), anyString(), any(SearchControls.class))).thenReturn(enumeration);
                         when(mock.getResponseControls()).thenReturn(null);
                         doThrow(new NamingException("Close failure")).when(mock).close();
                     })) {

            ApiResponse<ActiveDirectoryDiscoveryResponse> response = localService.discoverPrintersByLocation("STORE1");

            assertNotNull(response);
            assertTrue(response.isSuccess());
            assertNotNull(response.getResponse().getPrinterList());
            assertTrue(response.getResponse().getPrinterList().isEmpty());
            verify(mockEncryptor).decrypt("encUser");
            verify(mockEncryptor).decrypt("encPass");
        }
    }
}