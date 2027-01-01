/*
 * SPDX-FileCopyrightText: Copyright (c) 2014-2026 Yegor Bugayenko
 * SPDX-License-Identifier: MIT
 */
package com.jcabi.email;

import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

/**
 * Tests for independent mail sessions in {@link Envelope}.
 *
 * @since 2.0
 */
final class EnvelopeSessionTest {

    /**
     * Empty messages do not share a session.
     *
     * @throws Exception If fails
     */
    @Test
    void createsSeparateEmptySessions() throws Exception {
        MatcherAssert.assertThat(
            "empty messages must use independent sessions",
            Envelope.EMPTY.unwrap().getSession(),
            Matchers.not(Matchers.sameInstance(Envelope.EMPTY.unwrap().getSession()))
        );
    }

    /**
     * MIME envelopes do not share a session.
     *
     * @throws Exception If fails
     */
    @Test
    void createsSeparateMimeSessions() throws Exception {
        MatcherAssert.assertThat(
            "MIME messages must use independent sessions",
            new Envelope.Mime().unwrap().getSession(),
            Matchers.not(Matchers.sameInstance(new Envelope.Mime().unwrap().getSession()))
        );
    }
}
