package com.acme.limits.provider;

import java.lang.System.Logger.Level;
import java.util.Optional;

import io.helidon.common.concurrency.limits.Limit;

record AcmeLimit(String name, String algorithm) implements Limit {

    static final System.Logger LOGGER = System.getLogger(AcmeLimit.class.getName());

    @Override
    public Limit copy() {
        return new AcmeLimit(name, algorithm);
    }

    @Override
    public String type() {
        return "acme";
    }

    @Override
    public Outcome tryAcquireOutcome(boolean wait) {
        LOGGER.log(Level.INFO, "tryAcquireOutcome, algorithm: {0}", algorithm);
        return Outcome.immediateAcceptance("@default", algorithm, new Token() {
            @Override
            public void dropped() {
            }

            @Override
            public void ignore() {
            }

            @Override
            public void success() {
            }
        });
    }

    @Override
    @SuppressWarnings("removal")
    public Optional<Token> tryAcquire() {
        throw new UnsupportedOperationException();
    }

    @Override
    @SuppressWarnings("removal")
    public Optional<Token> tryAcquire(boolean wait) {
        throw new UnsupportedOperationException();
    }
}
