package com.revenuecat.purchases.storage;

import Tb.Q;
import com.revenuecat.purchases.InternalRevenueCatAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
@InternalRevenueCatAPI
public final class KeyedDeferredValueStore<H, T> {
    private final Map<H, Q> deferred;
    private final Object lock;

    /* JADX WARN: Illegal instructions before constructor call */
    public KeyedDeferredValueStore() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(defaultConstructorMarker, 1, defaultConstructorMarker);
    }

    private final Q forgettingFailure(H h10, Function0 function0) {
        Q q10 = (Q) function0.invoke();
        q10.M(new KeyedDeferredValueStore$forgettingFailure$1$1(this, h10));
        return q10;
    }

    public final Map<H, Q> getDeferred() {
        return this.deferred;
    }

    public final Q getOrPut(H h10, Function0 task) {
        Q qForgettingFailure;
        q.g(task, "task");
        synchronized (this.lock) {
            qForgettingFailure = this.deferred.get(h10);
            if (qForgettingFailure == null) {
                qForgettingFailure = forgettingFailure(h10, task);
                this.deferred.put(h10, qForgettingFailure);
            }
        }
        return qForgettingFailure;
    }

    public KeyedDeferredValueStore(Object lock) {
        q.g(lock, "lock");
        this.lock = lock;
        this.deferred = new LinkedHashMap();
    }

    public /* synthetic */ KeyedDeferredValueStore(Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new Object() { // from class: com.revenuecat.purchases.storage.KeyedDeferredValueStore.1
        } : obj);
    }
}
