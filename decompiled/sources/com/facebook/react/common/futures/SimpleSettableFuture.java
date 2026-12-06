package com.facebook.react.common.futures;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class SimpleSettableFuture<T> implements Future<T> {
    private Exception exception;
    private final CountDownLatch readyLatch = new CountDownLatch(1);
    private T result;

    private final void checkNotSet() {
        if (this.readyLatch.getCount() == 0) {
            throw new RuntimeException("Result has already been set!");
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        this.readyLatch.await();
        if (this.exception == null) {
            return this.result;
        }
        throw new ExecutionException(this.exception);
    }

    public final T getOrThrow() {
        try {
            return get();
        } catch (InterruptedException e10) {
            throw new RuntimeException(e10);
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.readyLatch.getCount() == 0;
    }

    public final void set(T t10) {
        checkNotSet();
        this.result = t10;
        this.readyLatch.countDown();
    }

    public final void setException(Exception exception) {
        q.g(exception, "exception");
        checkNotSet();
        this.exception = exception;
        this.readyLatch.countDown();
    }

    public final T getOrThrow(long j10, TimeUnit unit) {
        q.g(unit, "unit");
        try {
            return get(j10, unit);
        } catch (InterruptedException e10) {
            throw new RuntimeException(e10);
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException e12) {
            throw new RuntimeException(e12);
        }
    }

    @Override // java.util.concurrent.Future
    public T get(long j10, TimeUnit unit) throws ExecutionException, TimeoutException {
        q.g(unit, "unit");
        if (this.readyLatch.await(j10, unit)) {
            if (this.exception == null) {
                return this.result;
            }
            throw new ExecutionException(this.exception);
        }
        throw new TimeoutException("Timed out waiting for result");
    }
}
