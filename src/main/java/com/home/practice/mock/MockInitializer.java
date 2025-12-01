package com.home.practice.mock;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import com.home.practice.utils.ApplicationConstants;
import com.home.practice.utils.CustomResponseTransformer;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.Objects;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;

@Component
@Configuration
public class MockInitializer {

    @Autowired
    private CustomResponseTransformer customResponseTransformer;

    @Autowired
    private WireMockConfigs wireMockConfigs;

    private WireMockServer wireMockServer = null;

    @PostConstruct
    public void initializeMocks(){
        if(Objects.isNull(wireMockServer)){
            wireMockServer = new WireMockServer(new WireMockConfiguration().port(ApplicationConstants.WIREMOCK_PORT)
                    .extensions(customResponseTransformer)
                    .disableRequestJournal()
                    .asynchronousResponseEnabled(true)
                    .asynchronousResponseThreads(100)
                    .containerThreads(300)
                    .jettyAcceptors(200)
            );
        }

        if(!wireMockServer.isRunning()){
            wireMockServer.start();
        }

        WireMock.configureFor("http", ApplicationConstants.WIREMOCK_HOST, ApplicationConstants.WIREMOCK_PORT);
        stubFor(WireMock.get(WireMock.urlMatching(wireMockConfigs.getEmployeeUrl)).willReturn(aResponse()));
        stubFor(WireMock.get(WireMock.urlMatching(wireMockConfigs.getAllEmployeeUrl)).willReturn(aResponse()));
        stubFor(WireMock.post(WireMock.urlMatching(wireMockConfigs.saveEmployeeUrl)).willReturn(aResponse()));
    }

    @PreDestroy
    public void destroy(){
        if(Objects.nonNull(wireMockServer) && wireMockServer.isRunning()){
            wireMockServer.shutdown();
            wireMockServer.shutdownServer();
        }
    }
}
