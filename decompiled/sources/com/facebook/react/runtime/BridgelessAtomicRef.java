package com.facebook.react.runtime;

import android.annotation.SuppressLint;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class BridgelessAtomicRef<T> {
    private volatile String failureMessage;
    T mInitialValue;
    volatile T mValue;
    private volatile State state;

    interface Provider<T> {
        T get();
    }

    enum State {
        Init,
        Creating,
        Success,
        Failure
    }

    public BridgelessAtomicRef(T t10) {
        this.mValue = t10;
        this.mInitialValue = t10;
        this.state = State.Init;
        this.failureMessage = "";
    }

    public synchronized T get() {
        return (T) p273u4.a.c(this.mValue);
    }

    public synchronized T getAndReset() {
        T t10;
        t10 = get();
        reset();
        return t10;
    }

    public synchronized T getNullable() {
        return this.mValue;
    }

    @SuppressLint({"CatchGeneralException"})
    public T getOrCreate(Provider<T> provider) {
        boolean z10;
        T t10;
        T t11;
        synchronized (this) {
            try {
                State state = this.state;
                State state2 = State.Success;
                if (state == state2) {
                    return get();
                }
                if (this.state == State.Failure) {
                    throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.failureMessage);
                }
                State state3 = this.state;
                State state4 = State.Creating;
                boolean z11 = false;
                if (state3 != state4) {
                    this.state = state4;
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    try {
                        this.mValue = provider.get();
                        synchronized (this) {
                            this.state = state2;
                            notifyAll();
                            t10 = get();
                        }
                        return t10;
                    } catch (RuntimeException e10) {
                        synchronized (this) {
                            this.state = State.Failure;
                            this.failureMessage = Objects.toString(e10.getMessage(), "null");
                            notifyAll();
                            throw new RuntimeException("BridgelessAtomicRef: Failed to create object.", e10);
                        }
                    }
                }
                synchronized (this) {
                    while (this.state == State.Creating) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            z11 = true;
                        }
                    }
                    if (z11) {
                        Thread.currentThread().interrupt();
                    }
                    if (this.state == State.Failure) {
                        throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.failureMessage);
                    }
                    t11 = get();
                }
                return t11;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void reset() {
        this.mValue = this.mInitialValue;
        this.state = State.Init;
        this.failureMessage = "";
    }

    public BridgelessAtomicRef() {
        this(null);
    }
}
