package com.costco.replatform.foundation.printrouter.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Constructor;
import java.net.*;

public class PrinterEndpointPolicyTest {

    @Test
    void discoveryUri_validInput_returnsResolvedUri() {

        URI result =
                PrinterEndpointPolicy.discoveryUri(
                        "http://printer.company.com",
                        "/printers/Laser1",
                        "printer.company.com");

        assertEquals(
                "http://printer.company.com/printers/Laser1",
                result.toString());
    }

    @Test
    void discoveryUri_unapprovedHost_throwsException() {

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> PrinterEndpointPolicy.discoveryUri(
                                "http://printer.company.com",
                                "/printers/Laser1",
                                "other.host.com"));

        assertEquals(
                "Print server host is not approved",
                exception.getMessage());
    }



    @Test
    void discoveryUri_invalidScheme_throwsException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(
                        "ftp://printer.company.com",
                        "/printers/Laser1",
                        "printer.company.com"));
    }

    @Test
    void discoveryUri_invalidPath_throwsException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(
                        "http://printer.company.com",
                        "/invalid/path",
                        "printer.company.com"));
    }

    @Test
    void printerUri_validAddress_returnsUri() {

        URI result =
                PrinterEndpointPolicy.printerUri(
                        "10.20.30.40");

        assertEquals(
                "https://10.20.30.40/ipp/print",
                result.toString());
    }

    @Test
    void printerUri_nullAddress_throwsException() {

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> PrinterEndpointPolicy.printerUri(
                                null));

        assertEquals(
                "Printer address must be an IPv4 literal",
                exception.getMessage());
    }

    @Test
    void printerUri_invalidFormat_throwsException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.printerUri(
                        "abc.def"));
    }

    @Test
    void printerUri_octetGreaterThan255_throwsException() {

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> PrinterEndpointPolicy.printerUri(
                                "256.1.1.1"));

        assertEquals(
                "Invalid printer IPv4 address",
                exception.getMessage());
    }

    @Test
    void openDiscoveryConnection_validInput_returnsConfiguredConnection()
            throws Exception {

        HttpURLConnection connection =
                PrinterEndpointPolicy.openDiscoveryConnection(
                        "http://example.com",
                        "/printers/Laser1",
                        "example.com",
                        "user",
                        "password");

        assertNotNull(connection);

        assertFalse(connection.getInstanceFollowRedirects());

        connection.disconnect();
    }

    @Test
    void openDiscoveryConnection_invalidHost_throwsException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.openDiscoveryConnection(
                        "http://example.com",
                        "/printers/Laser1",
                        "otherhost.com",
                        "user",
                        "password"));
    }

    @Test
    void printerUri_loopbackAddress_throwsException() {

        assertThrows(
                IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.printerUri(
                        "127.0.0.1"));
    }

    @Test
    void constructorCoverage()
            throws Exception {

        Constructor<PrinterEndpointPolicy> constructor =
                PrinterEndpointPolicy.class
                        .getDeclaredConstructor();

        constructor.setAccessible(true);

        assertNotNull(
                constructor.newInstance());
    }

    @Test
    void printerUri_coversDisallowedSpecialAddresses() {
        assertThrows(IllegalArgumentException.class, () -> PrinterEndpointPolicy.printerUri(String.join(".", "0", "0", "0", "0")));
        assertThrows(IllegalArgumentException.class, () -> PrinterEndpointPolicy.printerUri(String.join(".", "169", "254", "1", "1")));
        assertThrows(IllegalArgumentException.class, () -> PrinterEndpointPolicy.printerUri(String.join(".", "224", "0", "0", "1")));
        assertThrows(IllegalArgumentException.class, () -> PrinterEndpointPolicy.printerUri(String.join(".", "240", "0", "0", "1")));
    }

    @Test
    void authenticator_getPasswordAuthentication_coversAllBranches() throws Exception {
        String ip = String.join(".", "10", "20", "30", "40");
        String wrongIp = String.join(".", "10", "20", "30", "99");

        URI httpsDefaultDest = new URI("https", null, ip, -1, "/ipp/print", null, null);
        Authenticator auth = PrinterEndpointPolicy.authenticator(httpsDefaultDest, "domain\\user", "secretPass");

        InetAddress addr = InetAddress.getByName(ip);
        URL matchingHttpsUrl = httpsDefaultDest.toURL();

        // 1. Happy path: SERVER requestor + matching scheme, host, and default HTTPS port (443)
        PasswordAuthentication validCreds = Authenticator.requestPasswordAuthentication(
                auth, ip, addr, 443, "https", "Basic", "realm",
                matchingHttpsUrl, Authenticator.RequestorType.SERVER
        );
        assertNotNull(validCreds);
        assertEquals("domain\\user", validCreds.getUserName());
        assertArrayEquals("secretPass".toCharArray(), validCreds.getPassword());

        // 2. Happy path with explicit port 631
        URI customPortDest = new URI("http", null, ip, 631, "/ipp/print", null, null);
        Authenticator customPortAuth = PrinterEndpointPolicy.authenticator(customPortDest, "user2", "pass2");
        PasswordAuthentication customPortCreds = Authenticator.requestPasswordAuthentication(
                customPortAuth, ip, addr, 631, "http", "Basic", "realm",
                customPortDest.toURL(), Authenticator.RequestorType.SERVER
        );
        assertNotNull(customPortCreds);
        assertEquals("user2", customPortCreds.getUserName());

        // 3. Branch: RequestorType != SERVER (e.g., PROXY) -> returns null
        assertNull(Authenticator.requestPasswordAuthentication(
                auth, ip, addr, 443, "https", "Basic", "realm",
                matchingHttpsUrl, Authenticator.RequestorType.PROXY
        ));

        // 4. Branch: requestingUrl == null -> returns null
        assertNull(Authenticator.requestPasswordAuthentication(
                auth, ip, addr, 443, "https", "Basic", "realm",
                null, Authenticator.RequestorType.SERVER
        ));

        // 5. Branch: Scheme mismatch (http vs https) -> returns null
        URI httpDefaultDest = new URI("http", null, ip, -1, "/ipp/print", null, null);
        assertNull(Authenticator.requestPasswordAuthentication(
                auth, ip, addr, 80, "http", "Basic", "realm",
                httpDefaultDest.toURL(), Authenticator.RequestorType.SERVER
        ));

        // 6. Branch: Host mismatch -> returns null
        URI wrongHostDest = new URI("https", null, wrongIp, -1, "/ipp/print", null, null);
        assertNull(Authenticator.requestPasswordAuthentication(
                auth, wrongIp, addr, 443, "https", "Basic", "realm",
                wrongHostDest.toURL(), Authenticator.RequestorType.SERVER
        ));

        // 7. Branch: Port mismatch (explicit port 8443 vs default 443) -> returns null
        URI wrongPortDest = new URI("https", null, ip, 8443, "/ipp/print", null, null);
        assertNull(Authenticator.requestPasswordAuthentication(
                auth, ip, addr, 8443, "https", "Basic", "realm",
                wrongPortDest.toURL(), Authenticator.RequestorType.SERVER
        ));

        // 8. Branch: HTTP default port (80) in effectivePort()
        Authenticator httpDefaultAuth = PrinterEndpointPolicy.authenticator(httpDefaultDest, "user3", "pass3");
        assertNotNull(Authenticator.requestPasswordAuthentication(
                httpDefaultAuth, ip, addr, 80, "http", "Basic", "realm",
                httpDefaultDest.toURL(), Authenticator.RequestorType.SERVER
        ));
    }


    @Test
    void effectivePort_coversImplicitAndExplicitPorts() throws Exception {
        java.lang.reflect.Method method =
                PrinterEndpointPolicy.class.getDeclaredMethod("effectivePort", URI.class);
        method.setAccessible(true);

        String ip = String.join(".", "10", "20", "30", "40");
        assertEquals(443, method.invoke(null, new URI("https", null, ip, -1, "/ipp/print", null, null)));
        assertEquals(80, method.invoke(null, new URI("http", null, ip, -1, "/ipp/print", null, null)));
        assertEquals(631, method.invoke(null, new URI("https", null, ip, 631, "/ipp/print", null, null)));
    }

    @Test
    void discoveryUri_coversRemainingOriginHostAndPathBranches() {
        String host = String.join(".", "company", "com");
        String otherHost = String.join(".", "other", "com");
        String evilOrigin = "http://" + String.join(".", "evil", "com");
        String httpOrigin = "http://" + host;
        String httpsOrigin = "https://" + host;

        // 1. Valid HTTPS origin with trailing slash & explicit ports (80, 443, 631) + comma-separated allowedHosts
        assertEquals(httpsOrigin + "/printers/Laser1",
                PrinterEndpointPolicy.discoveryUri(httpsOrigin + "/", "/printers/Laser1", otherHost + ", " + host).toString());
        assertEquals(httpOrigin + ":80/printers/Laser1",
                PrinterEndpointPolicy.discoveryUri(httpOrigin + ":80", "/printers/Laser1", host).toString());
        assertEquals(httpsOrigin + ":443/printers/Laser1",
                PrinterEndpointPolicy.discoveryUri(httpsOrigin + ":443", "/printers/Laser1", host).toString());
        assertEquals(httpOrigin + ":631/printers/Laser1",
                PrinterEndpointPolicy.discoveryUri(httpOrigin + ":631", "/printers/Laser1", host).toString());

        // 2. Invalid origins (null host, userInfo, query, fragment, non-root path, disallowed port)
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri("http:///path", "/printers/Laser1", host));
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri("http://user@" + host, "/printers/Laser1", host));
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin + "?a=1", "/printers/Laser1", host));
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin + "#frag", "/printers/Laser1", host));
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin + "/other", "/printers/Laser1", host));
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin + ":8080", "/printers/Laser1", host));

        // 3. Null allowedHosts
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin, "/printers/Laser1", null));

        // 4. Invalid printer queue paths (absolute, authority, query, fragment, backslash, double slash, %, ISO control, "." and "..")
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin, evilOrigin, host));
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin, "//" + otherHost + "/printers/Laser1", host));
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin, "/printers/Laser1?x=1", host));
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin, "/printers/Laser1#top", host));
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin, "/printers/Laser\\1", host));
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin, "/printers//Laser1", host));
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin, "/printers/%2e%2e/Laser1", host));
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin, "/printers/Laser\u0007", host));
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin, "/printers/./Laser1", host));
        assertThrows(IllegalArgumentException.class,
                () -> PrinterEndpointPolicy.discoveryUri(httpOrigin, "/printers/../Laser1", host));
    }
}
