package com.satoripop.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DocumentTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Document getDocumentSample1() {
        return new Document().id(1L).fileName("fileName1").type("type1").link("link1").uploadedBy("uploadedBy1");
    }

    public static Document getDocumentSample2() {
        return new Document().id(2L).fileName("fileName2").type("type2").link("link2").uploadedBy("uploadedBy2");
    }

    public static Document getDocumentRandomSampleGenerator() {
        return new Document()
            .id(longCount.incrementAndGet())
            .fileName(UUID.randomUUID().toString())
            .type(UUID.randomUUID().toString())
            .link(UUID.randomUUID().toString())
            .uploadedBy(UUID.randomUUID().toString());
    }
}
