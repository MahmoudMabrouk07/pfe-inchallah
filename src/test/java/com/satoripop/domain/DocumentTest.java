package com.satoripop.domain;

import static com.satoripop.domain.ClaimTestSamples.*;
import static com.satoripop.domain.DocumentTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.satoripop.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DocumentTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Document.class);
        Document document1 = getDocumentSample1();
        Document document2 = new Document();
        assertThat(document1).isNotEqualTo(document2);

        document2.setId(document1.getId());
        assertThat(document1).isEqualTo(document2);

        document2 = getDocumentSample2();
        assertThat(document1).isNotEqualTo(document2);
    }

    @Test
    void claimTest() {
        Document document = getDocumentRandomSampleGenerator();
        Claim claimBack = getClaimRandomSampleGenerator();

        document.setClaim(claimBack);
        assertThat(document.getClaim()).isEqualTo(claimBack);

        document.claim(null);
        assertThat(document.getClaim()).isNull();
    }
}
