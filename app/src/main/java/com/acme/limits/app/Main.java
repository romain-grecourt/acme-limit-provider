package com.acme.limits.app;

import io.helidon.config.Config;
import io.helidon.logging.common.LogConfig;
import io.helidon.service.registry.Services;
import io.helidon.webserver.WebServer;
import io.helidon.webserver.http.HttpRouting;

public class Main {
    private Main() {
    }

    public static void main(String[] args) {

        // load logging configuration
        LogConfig.configureRuntime();

        // initialize global config from default configuration
        Config config = Services.get(Config.class);

        WebServer server = WebServer.builder()
                .config(config.get("server"))
                .routing(HttpRouting.builder()
                        .get("/", (req, res) -> res.send("OK")))
                .concurrencyLimitDiscoverServices(true)
                .build()
                .start();

        System.out.println("WEB server is up! http://localhost:" + server.port() + "/");
    }
}
