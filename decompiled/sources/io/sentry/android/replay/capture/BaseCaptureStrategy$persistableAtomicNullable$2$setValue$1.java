package io.sentry.android.replay.capture;

import Jb.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseCaptureStrategy$persistableAtomicNullable$2$setValue$1 extends r implements Function0 {
    final /* synthetic */ T $oldValue;
    final /* synthetic */ n $onChange;
    final /* synthetic */ String $propertyName;
    final /* synthetic */ T $value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCaptureStrategy$persistableAtomicNullable$2$setValue$1(n nVar, String str, T t10, T t11) {
        super(0);
        this.$onChange = nVar;
        this.$propertyName = str;
        this.$oldValue = t10;
        this.$value = t11;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m318invoke();
        return H.f36859a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m318invoke() {
        this.$onChange.invoke(this.$propertyName, this.$oldValue, this.$value);
    }
}
