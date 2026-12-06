package com.facebook.react.uimanager;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
public final class ReactYogaConfigProvider {
    public static final ReactYogaConfigProvider INSTANCE = new ReactYogaConfigProvider();
    private static final Lazy yogaConfig$delegate = p293vb.k.b(p293vb.n.NONE, new Function0() { // from class: com.facebook.react.uimanager.G
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ReactYogaConfigProvider.yogaConfig_delegate$lambda$0();
        }
    });

    private ReactYogaConfigProvider() {
    }

    public static final com.facebook.yoga.c get() {
        return INSTANCE.getYogaConfig();
    }

    private final com.facebook.yoga.c getYogaConfig() {
        Object value = yogaConfig$delegate.getValue();
        kotlin.jvm.internal.q.f(value, "getValue(...)");
        return (com.facebook.yoga.c) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.facebook.yoga.c yogaConfig_delegate$lambda$0() {
        com.facebook.yoga.c cVarA = com.facebook.yoga.d.a();
        cVarA.b(0.0f);
        cVarA.a(com.facebook.yoga.k.ALL);
        return cVarA;
    }
}
