package io.pmelo.kv;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class InMemoryKeyValueStoreTest {
    private final KeyValueStore store = new InMemoryKeyValueStore();

    @Test
    void putAndGetReturnsStoredValue() {
        store.put("language", "java");

        assertThat(store.get("language")).hasValue("java");
    }

    @Test
    void getReturnsEmptyForMissingKey() {
        assertThat(store.get("missing")).isEmpty();
    }

    @Test
    void putOverridesExistingValue() {
        store.put("language", "java");
        store.put("language", "kotlin");

        assertThat(store.get("language")).hasValue("kotlin");
    }

    @Test
    void deleteRemovesExistingKey() {
        store.put("language", "java");
        store.delete("language");

        assertThat(store.get("language")).isEmpty();
    }

    @Test
    void rollbackDiscardsChangesMadeInsideTransaction() {
        store.put("framework", "spring");

        store.beginTransaction();
        store.put("framework", "micronaut");
        store.delete("framework");
        store.rollback();

        assertThat(store.get("framework")).hasValue("spring");
    }

    @Test
    void commitPersistsChangesMadeInsideTransaction() {
        store.beginTransaction();
        store.put("database", "postgres");
        store.commit();

        assertThat(store.get("database")).hasValue("postgres");
    }

    @Test
    void nestedTransactionsExposeInnerChangesAfterInnerCommitOnlyToOuterTransaction() {
        store.put("region", "eu-west-1");

        store.beginTransaction();
        store.put("region", "us-east-1");

        store.beginTransaction();
        store.put("region", "ap-southeast-1");
        store.commit();

        assertThat(store.get("region")).hasValue("ap-southeast-1");

        store.rollback();

        assertThat(store.get("region")).hasValue("eu-west-1");
    }

    @Test
    void deletingMissingKeyIsANoOp() {
        store.delete("missing");

        assertThat(store.get("missing")).isEmpty();
    }
}
