package com.costco.replatform.foundation.printrouter;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;

class PrintRouterApplicationTest {

    @Test
    void main_invokesSpringApplicationRun() {
        try (MockedStatic<SpringApplication> mockedSpringApp = mockStatic(SpringApplication.class)) {
            ConfigurableApplicationContext mockContext = mock(ConfigurableApplicationContext.class);
            String[] args = new String[]{"--spring.profiles.active=test"};

            mockedSpringApp.when(() -> SpringApplication.run(PrintRouterApplication.class, args))
                    .thenReturn(mockContext);

            PrintRouterApplication.main(args);

            mockedSpringApp.verify(() -> SpringApplication.run(PrintRouterApplication.class, args));
        }
    }

    @Test
    void constructor_createsInstance() {
        PrintRouterApplication application = new PrintRouterApplication();
        assertNotNull(application);
    }
}
