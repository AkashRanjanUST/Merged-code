package com.costco.replatform.foundation.printrouter.config;

import org.junit.jupiter.api.Test;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.SecurityFilterChain;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CostcoWebConfigTest {

    @Test
    @SuppressWarnings({"unchecked", "rawtypes"})
    void securityFilterChain_configuresCsrfAndPermitsAllRequests() throws Exception {
        CostcoWebConfig config = new CostcoWebConfig();

        HttpSecurity http = mock(HttpSecurity.class, RETURNS_SELF);
        DefaultSecurityFilterChain expectedChain = mock(DefaultSecurityFilterChain.class);
        when(http.build()).thenReturn(expectedChain);

        // Execute the csrf lambda passed into http.csrf(csrf -> csrf.disable())
        doAnswer(invocation -> {
            Customizer<CsrfConfigurer<HttpSecurity>> customizer = invocation.getArgument(0);
            CsrfConfigurer<HttpSecurity> csrfConfigurer = mock(CsrfConfigurer.class, RETURNS_SELF);
            customizer.customize(csrfConfigurer);
            verify(csrfConfigurer).disable();
            return http;
        }).when(http).csrf(any());

        // Execute the authorizeHttpRequests lambda passed into http.authorizeHttpRequests(...)
        doAnswer(invocation -> {
            Customizer<AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry> customizer =
                    invocation.getArgument(0);
            AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry registry =
                    mock(AuthorizeHttpRequestsConfigurer.AuthorizationManagerRequestMatcherRegistry.class);
            AuthorizeHttpRequestsConfigurer.AuthorizedUrl authorizedUrl =
                    mock(AuthorizeHttpRequestsConfigurer.AuthorizedUrl.class);

            when(registry.anyRequest()).thenReturn(authorizedUrl);
            when(authorizedUrl.permitAll()).thenReturn(registry);

            customizer.customize(registry);
            verify(registry).anyRequest();
            verify(authorizedUrl).permitAll();
            return http;
        }).when(http).authorizeHttpRequests(any());

        SecurityFilterChain actualChain = config.securityFilterChain(http);

        assertSame(expectedChain, actualChain);
        verify(http).build();
    }
}
