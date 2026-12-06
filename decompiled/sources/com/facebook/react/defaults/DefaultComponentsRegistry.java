package com.facebook.react.defaults;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.fabric.ComponentFactory;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public final class DefaultComponentsRegistry {
    public static final DefaultComponentsRegistry INSTANCE = new DefaultComponentsRegistry();

    static {
        DefaultSoLoader.Companion.maybeLoadSoLibrary();
    }

    private DefaultComponentsRegistry() {
    }

    @DoNotStrip
    public static final native void register(ComponentFactory componentFactory);
}
