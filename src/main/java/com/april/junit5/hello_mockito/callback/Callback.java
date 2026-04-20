package com.april.junit5.hello_mockito.callback;

public interface Callback {
    void onSuccess(String message);
    void onFailure(Exception exception);
}