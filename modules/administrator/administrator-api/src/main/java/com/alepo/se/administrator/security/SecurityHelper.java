package com.alepo.se.administrator.security;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.Security;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;

import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemReader;


/**
 * The SecurityHelper class provides utilities for managing security aspects such as key
 * and trust managers.
 *
 * This class includes methods for creating and configuring security-related components
 * like SSLContext, SSLSocketFactory, and KeyManagerFactory. It is designed to centralize
 * and simplify the handling of security configurations required for SSL/TLS connections.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class SecurityHelper
{

    private final static String TLS_VERSION = "TLSv1.2";


    /**
     * Retrieves an instance of the KeyFactory for the default algorithm. This method is a
     * utility to obtain a KeyFactory which is a factory for converting keys into their
     * corresponding key specifications. It is used internally when working with key
     * conversions.
     *
     * @return An instance of KeyFactory.
     * @throws NoSuchAlgorithmException If no Provider supports a KeyFactorySpi
     *             implementation for the default algorithm.
     *
     * @AIGeneratedComment.
     */
    private static KeyFactory getKeyFactoryInstance() throws NoSuchAlgorithmException
    {
        return KeyFactory.getInstance("RSA");
    }


    /**
     * Generates a PrivateKey object from a PEM file. This method reads a PEM file,
     * extracts the private key information, and generates a PrivateKey object that can be
     * used in cryptographic operations. It is typically used to load a private key from
     * disk for use in establishing SSL/TLS connections.
     *
     * @return A PrivateKey object generated from the PEM file content.
     * @throws IOException If there is an I/O error reading the PEM file.
     * @throws InvalidKeySpecException If the specified key specification is inappropriate
     *             for this key factory to produce a private key.
     * @throws NoSuchAlgorithmException If no Provider supports a KeyFactorySpi
     *             implementation for the specified algorithm.
     *
     * @AIGeneratedComment.
     */
    private static PrivateKey createPrivateKeyFromPemFile() throws IOException, InvalidKeySpecException, NoSuchAlgorithmException
    {
        String exampleString1 = "-----BEGIN CERTIFICATE-----\r\n" + "MIICXwIBAAKBgQC+IDKp/FX41kh+eG4ij6TVn2ZFJ4OJtIUcpafM1bJN1WalkNWv\r\n"
                + "ajdwOX+tAt70guZb1qaZrEnY8UHIKm3UyepHYloNwjs47QH+yo3StgMwgCrrW+9s\r\n"
                + "+8GW9M800SLALczEBIz9cBFzV68lrC2Oi/GXQwlp7g/L0QJEjJSbCyVPbQIDAQAB\r\n"
                + "AoGBALxVOrql6ie3ZFJbS4XS0s6FupHwRV1oQ5+P/PtsB9cP+EEzimjcB5SUcIPa\r\n"
                + "Xy7IaBY7OAbr4q8StT3pwahSZ02evnJAYARcTt1jXGKe91obkE4u3QJtby9CFxfQ\r\n"
                + "ig/Wac9MKy9Y9oapuQKCP9/lycZCjf+3iTlyEc9XQ8yoUBoFAkEA7Wg2eQc/vQRB\r\n"
                + "Q7WniCeqUiXHelWucC549979UFfxbCfW2lC4zAJL3ylZkcr3jqJC+VgvaHyrYR0J\r\n"
                + "SJI8GPAHwwJBAM0ECib6Nz89Q++QyimufI7qQljb++cC4apGouH2H8dyQ1j4bJw+\r\n"
                + "cdJ46tQuABf25hvQZV5OiyjRq7Xx1SoFCQ8CQQDFxuyidQSHbfUE+F9iEVFV8D03\r\n"
                + "UAvrTvvd23oCpdDtPl9CLr9UzZDxj5wb1g/YVpse6HVOQZXwaGUkfRbt24FLAkEA\r\n"
                + "zOc1smEwqH72EFD5DRG8oiYWK7OqH+gsXT/9+bNBbdiQ4TJhcwOiRUbfBTP4mfsF\r\n"
                + "X1U4izobMa/lW5KZh0bDFwJBAJIr5yAFyv6E1/zTBnpO3L7rdAwLBb4sw5LgmA0J\r\n" + "C7l5mnGLGiekmjlUsAH6W2lAuXvdJ4kUcbX5NX5jw17xTpg=\r\n"
                + "-----END CERTIFICATE-----\r\n" + "";
        InputStream in = new ByteArrayInputStream(exampleString1.getBytes(StandardCharsets.UTF_8));
        /**
         * Initializes a PemReader to read PEM encoded data from an InputStream. This
         * reader is used to parse PEM formatted data such as private keys and
         * certificates from an input stream, which is often used when reading from files
         * or network sources.
         *
         * @AIGeneratedComment.
         */
        // Loads a privte key from the specified key file name
        final PemReader pemReader = new PemReader(new InputStreamReader(in));
        // Loads a privte key from the specified key file name
        final PemObject pemObject = pemReader.readPemObject();
        final byte[] pemContent = pemObject.getContent();
        /**
         * Creates an instance of PKCS8EncodedKeySpec with the provided PEM content. This
         * encoded key specification is used to reconstruct a private key from its PEM
         * encoded form which is typically read from a file or other external source.
         *
         * @AIGeneratedComment.
         */
        pemReader.close();
        final PKCS8EncodedKeySpec encodedKeySpec = new PKCS8EncodedKeySpec(pemContent);
        final KeyFactory keyFactory = getKeyFactoryInstance();
        final PrivateKey privateKey = keyFactory.generatePrivate(encodedKeySpec);
        return privateKey;
    }


    /**
     * Initializes a KeyManagerFactory with a client key password. This method is
     * responsible for setting up a KeyManagerFactory that will manage the key material
     * used in authenticating the client during SSL/TLS connections.
     *
     * @param clientKeyPassword The password used to access the client's key material.
     * @return A KeyManagerFactory initialized with the client's key material.
     *
     * @AIGeneratedComment.
     */
    private static KeyManagerFactory createKeyManagerFactory(final String clientKeyPassword)
            throws InvalidKeySpecException, NoSuchAlgorithmException, KeyStoreException, IOException, CertificateException, UnrecoverableKeyException
    {
        // Creates a key manager factory
        // Load and create the client certificate
        String exampleString = "-----BEGIN CERTIFICATE-----\r\n" + "MIICbzCCAdgCCQDcEhAQBuVzZTANBgkqhkiG9w0BAQsFADB7MQswCQYDVQQGEwJJ\r\n"
                + "TjELMAkGA1UECAwCTUgxDzANBgNVBAcMBk1VTUJBSTEjMCEGA1UECgwaQWxlcG8g\r\n"
                + "VGVjaG5vbG9naWVzIFB2dCBMdGQxDDAKBgNVBAsMA1JORDEbMBkGA1UEAwwSYWxl\r\n"
                + "cG9saWNzZXJ2ZXIub3JnMCAXDTE5MDMwNTEwMjY0NFoYDzIxMTkwMjA5MTAyNjQ0\r\n"
                + "WjB7MQswCQYDVQQGEwJJTjELMAkGA1UECAwCTUgxDzANBgNVBAcMBk1VTUJBSTEj\r\n"
                + "MCEGA1UECgwaQWxlcG8gVGVjaG5vbG9naWVzIFB2dCBMdGQxDDAKBgNVBAsMA1JO\r\n"
                + "RDEbMBkGA1UEAwwSYWxlcG9saWNzZXJ2ZXIub3JnMIGfMA0GCSqGSIb3DQEBAQUA\r\n"
                + "A4GNADCBiQKBgQC+IDKp/FX41kh+eG4ij6TVn2ZFJ4OJtIUcpafM1bJN1WalkNWv\r\n"
                + "ajdwOX+tAt70guZb1qaZrEnY8UHIKm3UyepHYloNwjs47QH+yo3StgMwgCrrW+9s\r\n"
                + "+8GW9M800SLALczEBIz9cBFzV68lrC2Oi/GXQwlp7g/L0QJEjJSbCyVPbQIDAQAB\r\n"
                + "MA0GCSqGSIb3DQEBCwUAA4GBAKKAkqHHxss3ysUaobFwJBk3P+2WP2Ll6Z9Z5zfp\r\n"
                + "elDkIP+KZ6V1+G30BBLSNa8IInYzIApRbcAEVZzxV6FArbpgRW/NrUvtkaQyLA/H\r\n"
                + "qfuugppEgChFnZYoHfLgHBwrAhb1r9EMyvEIXckFNsINmAxAFwvIJMPclhWE9SIa\r\n" + "Zf3u\r\n" + "-----END CERTIFICATE-----\r\n" + "";
        InputStream in = new ByteArrayInputStream(exampleString.getBytes(StandardCharsets.UTF_8));
        // Creates a trust manager factory
        // Load CA certificate
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        final X509Certificate clientCertificate = (X509Certificate) certificateFactory.generateCertificate(in);
        in.close();
        // Load the private client key
        final PrivateKey privateKey = createPrivateKeyFromPemFile();
        // Client key and certificate are sent to server
        final KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null, null);
        keyStore.setCertificateEntry("certificate", clientCertificate);
        keyStore.setKeyEntry("private-key", privateKey, clientKeyPassword.toCharArray(), new Certificate[]{clientCertificate});
        final KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        keyManagerFactory.init(keyStore, clientKeyPassword.toCharArray());
        return keyManagerFactory;
    }


    /**
     * Initializes and returns a TrustManagerFactory. This method is used internally to
     * create a TrustManagerFactory that will be used to manage the trust material when
     * setting up secure connections.
     *
     * @return A TrustManagerFactory initialized with the application's trust material.
     *
     * @AIGeneratedComment.
     */
    private static TrustManagerFactory createTrustManagerFactory()
            throws CertificateException, NoSuchAlgorithmException, IOException, KeyStoreException
    {
        String exampleString = "-----BEGIN CERTIFICATE-----\r\n" + "MIICbzCCAdgCCQDcEhAQBuVzZTANBgkqhkiG9w0BAQsFADB7MQswCQYDVQQGEwJJ\r\n"
                + "TjELMAkGA1UECAwCTUgxDzANBgNVBAcMBk1VTUJBSTEjMCEGA1UECgwaQWxlcG8g\r\n"
                + "VGVjaG5vbG9naWVzIFB2dCBMdGQxDDAKBgNVBAsMA1JORDEbMBkGA1UEAwwSYWxl\r\n"
                + "cG9saWNzZXJ2ZXIub3JnMCAXDTE5MDMwNTEwMjY0NFoYDzIxMTkwMjA5MTAyNjQ0\r\n"
                + "WjB7MQswCQYDVQQGEwJJTjELMAkGA1UECAwCTUgxDzANBgNVBAcMBk1VTUJBSTEj\r\n"
                + "MCEGA1UECgwaQWxlcG8gVGVjaG5vbG9naWVzIFB2dCBMdGQxDDAKBgNVBAsMA1JO\r\n"
                + "RDEbMBkGA1UEAwwSYWxlcG9saWNzZXJ2ZXIub3JnMIGfMA0GCSqGSIb3DQEBAQUA\r\n"
                + "A4GNADCBiQKBgQC+IDKp/FX41kh+eG4ij6TVn2ZFJ4OJtIUcpafM1bJN1WalkNWv\r\n"
                + "ajdwOX+tAt70guZb1qaZrEnY8UHIKm3UyepHYloNwjs47QH+yo3StgMwgCrrW+9s\r\n"
                + "+8GW9M800SLALczEBIz9cBFzV68lrC2Oi/GXQwlp7g/L0QJEjJSbCyVPbQIDAQAB\r\n"
                + "MA0GCSqGSIb3DQEBCwUAA4GBAKKAkqHHxss3ysUaobFwJBk3P+2WP2Ll6Z9Z5zfp\r\n"
                + "elDkIP+KZ6V1+G30BBLSNa8IInYzIApRbcAEVZzxV6FArbpgRW/NrUvtkaQyLA/H\r\n"
                + "qfuugppEgChFnZYoHfLgHBwrAhb1r9EMyvEIXckFNsINmAxAFwvIJMPclhWE9SIa\r\n" + "Zf3u\r\n" + "-----END CERTIFICATE-----\r\n" + "";
        InputStream in = new ByteArrayInputStream(exampleString.getBytes(StandardCharsets.UTF_8));
        // Creates a trust manager factory
        // Load CA certificate
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        final X509Certificate caCertificate = (X509Certificate) certificateFactory.generateCertificate(in);
        in.close();
        // CA certificate is used to authenticate server
        final KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null, null);
        keyStore.setCertificateEntry("ca-certificate", caCertificate);
        final TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStore);
        return trustManagerFactory;
    }


    /**
     * Constructs an SSLSocketFactory for use in creating SSL sockets. This factory
     * encapsulates the creation of SSL sockets with the necessary security configurations
     * and can be used throughout the application to ensure consistent security practices.
     *
     * @return An SSLSocketFactory that can be used to create SSL sockets.
     * @throws Exception If an error occurs during the creation of the socket factory.
     *
     * @AIGeneratedComment.
     */
    public static SSLSocketFactory createSocketFactory() throws Exception
    {
        // Creates a TLS socket factory with the given
        // CA certificate file, client certificate, client key
        // In this case, we are working without a client key password
        final String clientKeyPassword = "alepo123";
        try
        {
            Security.addProvider(new BouncyCastleProvider());
            final KeyManager[] keyManagers = createKeyManagerFactory(clientKeyPassword).getKeyManagers();
            final TrustManager[] trustManagers = createTrustManagerFactory().getTrustManagers();
            // Create the TLS socket factory for the desired TLS version
            final SSLContext context = SSLContext.getInstance(TLS_VERSION);
            context.init(keyManagers, trustManagers, new SecureRandom());
            // context.init(keyManagers, trustManagers, null);
            return context.getSocketFactory();
        }
        catch (Exception e)
        {
            throw new Exception("Cannot create the TLS socket factory.", e);
        }
    }


    /**
     * Creates an SSLContext that can be used to secure socket communication. This method
     * encapsulates the process of initializing an SSLContext with key and trust managers
     * that are required for establishing a secure connection.
     *
     * @return An initialized SSLContext ready for use.
     * @throws Exception If there is an error creating the SSLContext.
     *
     * @AIGeneratedComment.
     */
    public static SSLContext createSSLContext() throws Exception
    {
        // Creates a TLS socket factory with the given
        // CA certificate file, client certificate, client key
        // In this case, we are working without a client key password
        final String clientKeyPassword = "alepo123";
        try
        {
            Security.addProvider(new BouncyCastleProvider());
            final KeyManager[] keyManagers = createKeyManagerFactory(clientKeyPassword).getKeyManagers();
            final TrustManager[] trustManagers = createTrustManagerFactory().getTrustManagers();
            // Create the TLS socket factory for the desired TLS version
            final SSLContext context = SSLContext.getInstance(TLS_VERSION);
            context.init(keyManagers, trustManagers, new SecureRandom());
            // context.init(keyManagers, trustManagers, null);
            return context;
        }
        catch (Exception e)
        {
            throw new Exception("Cannot create the TLS socket factory.", e);
        }
    }
}