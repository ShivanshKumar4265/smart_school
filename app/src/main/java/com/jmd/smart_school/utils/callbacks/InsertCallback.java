package com.jmd.smart_school.utils.callbacks;

public interface InsertCallback<T> {
    void onSuccess(T results);

    void onError(Exception e);
}
