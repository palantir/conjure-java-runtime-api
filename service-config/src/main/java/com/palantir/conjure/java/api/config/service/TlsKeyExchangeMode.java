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
 * post-quantum key exchange groups such as {@code X25519MLKEM768}, which combine ML-KEM with a classical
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
     * Prefers post-quantum key exchange, while allowing fallback to classical key exchange.
     * <p>
     * Clients MUST offer at least {@code X25519MLKEM768} and {@code x25519}, with {@code X25519MLKEM768} being the
     * most preferred algorithm. Other post-quantum and classical algorithms are allowed.
     * <p>
     * Note that as of JDK25 only hybrid post-quantum algorithms are implemented, and {@code X25519MLKEM768} is the
     * only one enabled by default.
     */
    PREFER_PQ,

    /**
     * Requires post-quantum key exchange: connections to servers that do not support a post-quantum group will fail.
     * <p>
     * Clients MUST offer at least {@code X25519MLKEM768} as the most preferred algorithm. Other post-quantum
     * algorithms are allowed. Classical algorithms are not allowed.
     */
    STRICT_PQ,

    /**
     * Use only classical algorithms for key exchange: post-quantum groups are not offered, so connections to servers
     * that require post-quantum key exchange will fail.
     * <p>
     * Clients MUST offer at least {@code x25519} as the most preferred algorithm. Other classical algorithms are
     * allowed. Post-quantum algorithms are not allowed.
     * <p>
     * <b>This should only be used as a last-resort when post-quantum cryptography is not yet available!</b>
     */
    CLASSICAL;
}
