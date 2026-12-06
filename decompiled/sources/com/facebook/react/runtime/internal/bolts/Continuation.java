package com.facebook.react.runtime.internal.bolts;

/* JADX INFO: loaded from: classes.dex */
public interface Continuation<TTaskResult, TContinuationResult> {
    TContinuationResult then(Task<TTaskResult> task);
}
