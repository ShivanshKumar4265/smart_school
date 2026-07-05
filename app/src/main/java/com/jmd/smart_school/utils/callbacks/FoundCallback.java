package com.jmd.smart_school.utils.callbacks;

public interface FoundCallback<T> {
    void onFound(T results);
    void onError(Exception e);
}
