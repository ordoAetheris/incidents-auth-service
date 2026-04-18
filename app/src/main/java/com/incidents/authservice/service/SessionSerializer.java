package com.incidents.authservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.io.*;

/**
 * BUG: Deserializes untrusted data via ObjectInputStream.
 * Crafted payload with nested collections → exponential object creation → OOM.
 * Even without malicious payload: Java Serialization is slow and allocates heavily.
 */
@Service
public class SessionSerializer {
    private static final Logger log = LoggerFactory.getLogger(SessionSerializer.class);

    public byte[] serialize(Object session) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             ObjectOutputStream oos = new ObjectOutputStream(baos)) {
            oos.writeObject(session);
            return baos.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException("Serialize failed", e);
        }
    }

    // BUG: deserialize untrusted data — no ObjectInputFilter, no whitelist
    public Object deserialize(byte[] data) {
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data))) {
            return ois.readObject(); // UNSAFE: can instantiate ANY class
        } catch (Exception e) {
            throw new RuntimeException("Deserialize failed", e);
        }
    }
}
