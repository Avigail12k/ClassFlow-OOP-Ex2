
package com.classflow.classflow;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "CLASSFLOW_LECTURER_PASSWORD=TestOnlyPassword123!"
})
class ClassflowApplicationTests {

    @Test
    void contextLoads() {
    }
}
