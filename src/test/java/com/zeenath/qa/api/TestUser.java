package com.zeenath.qa.api;

/**
 * A test user. Each run gets a unique email, so tests never clash with old data.
 */
public record TestUser(String name, String email, String password) {

    public static TestUser random() {
        long id = System.nanoTime();
        return new TestUser("Zeenath QA", "zeenath.qa." + id + "@example.com", "Test@12345");
    }
}