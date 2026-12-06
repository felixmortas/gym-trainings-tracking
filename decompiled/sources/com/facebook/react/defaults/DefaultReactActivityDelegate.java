package com.facebook.react.defaults;

import com.facebook.react.ReactActivity;
import com.facebook.react.ReactActivityDelegate;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public class DefaultReactActivityDelegate extends ReactActivityDelegate {
    private final boolean fabricEnabled;

    public /* synthetic */ DefaultReactActivityDelegate(ReactActivity reactActivity, String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactActivity, str, (i10 & 4) != 0 ? false : z10);
    }

    @Override // com.facebook.react.ReactActivityDelegate
    protected boolean isFabricEnabled() {
        return this.fabricEnabled;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultReactActivityDelegate(ReactActivity activity, String mainComponentName, boolean z10) {
        super(activity, mainComponentName);
        q.g(activity, "activity");
        q.g(mainComponentName, "mainComponentName");
        this.fabricEnabled = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultReactActivityDelegate(ReactActivity activity, String mainComponentName, boolean z10, boolean z11) {
        this(activity, mainComponentName, z10);
        q.g(activity, "activity");
        q.g(mainComponentName, "mainComponentName");
    }
}
