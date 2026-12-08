/*
 * (c) Copyright 2026 Palantir Technologies Inc. All rights reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.palantir.conjure.java.api.config.service;

/**
 * Controls which TLS key exchange mechanisms a client offers, and in particular whether it uses the TLS 1.3
 * post-quantum hybrid key exchange groups such as {@code X25519MLKEM768}, which combine ML-KEM with a classical
 * elliptic-curve exchange (see <a href="https://openjdk.org/jeps/527">JEP 527</a>).
 * <p>
 * The mode can be configured for all services with {@link ServicesConfigBlock#defaultTlsKeyExchangeMode()}, and for
 * a single service with {@link PartialServiceConfiguration#tlsKeyExchangeMode()}, which takes precedence.
 * <p>
 * The mode is fixed when a client is built: clients are not expected to fall back from one mode to another
 * automatically. Not all client implementations support every mode, and the mode used when none is configured is
 * chosen by the client implementation.
 */
public enum TlsKeyExchangeMode {
    /**
     * Prefers post-quantum hybrid key exchange, while still allowing classical key exchange with servers that do not
     * support it. Clients that support this mode prefer {@code X25519MLKEM768}, followed by the classical
     * {@code x25519}, even if the JVM's named groups are configured otherwise.
     */
    PREFER_PQ,

    /**
     * Requires post-quantum hybrid key exchange: connections to servers that do not support a post-quantum hybrid
     * group fail the TLS handshake. Clients that support this mode offer {@code X25519MLKEM768} even if the JVM's
     * named groups are configured otherwise.
     */
    STRICT_PQ,

    /**
     * Uses only classical key exchange: post-quantum hybrid groups are not offered, so connections to servers that
     * require post-quantum key exchange fail the TLS handshake. This works around servers and network middleboxes that
     * cannot handle the larger handshake messages post-quantum key exchange requires.
     */
    CLASSICAL;
}
