package com.facebook.react.uimanager;

import com.facebook.react.common.ClearableSynchronizedPool;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
public final class YogaNodePool {
    public static final YogaNodePool INSTANCE = new YogaNodePool();
    private static final Lazy pool$delegate = p293vb.k.b(p293vb.n.SYNCHRONIZED, new Function0() { // from class: com.facebook.react.uimanager.O
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return YogaNodePool.pool_delegate$lambda$0();
        }
    });

    private YogaNodePool() {
    }

    public static final ClearableSynchronizedPool<com.facebook.yoga.r> get() {
        return INSTANCE.getPool();
    }

    private final ClearableSynchronizedPool<com.facebook.yoga.r> getPool() {
        return (ClearableSynchronizedPool) pool$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClearableSynchronizedPool pool_delegate$lambda$0() {
        return new ClearableSynchronizedPool(1024);
    }
}
