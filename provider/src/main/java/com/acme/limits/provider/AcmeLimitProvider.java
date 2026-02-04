package com.acme.limits.provider;

import io.helidon.common.concurrency.limits.Limit;
import io.helidon.common.concurrency.limits.spi.LimitProvider;

public class AcmeLimitProvider implements LimitProvider {
    @Override
    public String configKey() {
        return "acme";
    }

    @Override
    @SuppressWarnings("removal")
    public Limit create(io.helidon.common.config.Config config, String name) {
        return new AcmeLimit(name, config.get("algorithm").asString().orElse("default"));
    }
}
