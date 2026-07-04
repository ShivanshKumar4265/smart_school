package com.jmd.smart_school.utils.callbacks;

public interface InsertCallback {
    void onSuccess(long rowId);

    void onError(Exception e);
}
