package io.pmelo.kv;

import java.util.Optional;

public interface KeyValueStore {
    Optional<String> get(String key);

    void put(String key, String value);

    void delete(String key);

    void beginTransaction();

    void commit();

    void rollback();
}
