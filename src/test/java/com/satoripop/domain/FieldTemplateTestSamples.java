package com.satoripop.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class FieldTemplateTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static FieldTemplate getFieldTemplateSample1() {
        return new FieldTemplate().id(1L).fieldName("fieldName1").fieldType("fieldType1").regexValidation("regexValidation1");
    }

    public static FieldTemplate getFieldTemplateSample2() {
        return new FieldTemplate().id(2L).fieldName("fieldName2").fieldType("fieldType2").regexValidation("regexValidation2");
    }

    public static FieldTemplate getFieldTemplateRandomSampleGenerator() {
        return new FieldTemplate()
            .id(longCount.incrementAndGet())
            .fieldName(UUID.randomUUID().toString())
            .fieldType(UUID.randomUUID().toString())
            .regexValidation(UUID.randomUUID().toString());
    }
}
