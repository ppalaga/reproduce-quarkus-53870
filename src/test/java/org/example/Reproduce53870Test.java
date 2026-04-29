package org.example;

import org.junit.jupiter.api.Test;
import org.jboss.logging.Logger;

class Reproduce53870Test {
    private static final Logger log = Logger.getLogger(Reproduce53870Test.class);

    @Test
    void reproduce() {
        log.debug("This is not logged");
    }

}
