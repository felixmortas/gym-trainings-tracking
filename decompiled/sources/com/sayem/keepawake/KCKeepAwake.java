package com.sayem.keepawake;

import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: loaded from: classes2.dex */
public class KCKeepAwake extends NativeKCKeepAwakeSpec {
    private final a delegate;

    public KCKeepAwake(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.delegate = new a(reactApplicationContext);
    }

    @Override // com.sayem.keepawake.NativeKCKeepAwakeSpec
    public void activate() {
        this.delegate.a();
    }

    @Override // com.sayem.keepawake.NativeKCKeepAwakeSpec
    public void deactivate() {
        this.delegate.b();
    }

    @Override // com.sayem.keepawake.NativeKCKeepAwakeSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NativeKCKeepAwakeSpec.NAME;
    }
}
