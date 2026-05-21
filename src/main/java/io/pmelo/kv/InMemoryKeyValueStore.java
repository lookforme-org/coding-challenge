package io.pmelo.kv;

import java.util.Optional;

public class InMemoryKeyValueStore implements KeyValueStore {
    @Override
    public Optional<String> get(String key) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void put(String key, String value) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void delete(String key) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void beginTransaction() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void commit() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void rollback() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
