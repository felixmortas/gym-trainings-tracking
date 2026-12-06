package com.oblador.keychain;

import Ab.d;
import Bb.b;
import Wb.AbstractC1026f;
import Wb.InterfaceC1024d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
@f(c = "com.oblador.keychain.DataStorePrefsStorage$prefsData$1", f = "DataStorePrefsStorage.kt", l = {35}, m = "invokeSuspend")
final class DataStorePrefsStorage$prefsData$1 extends l implements Function1 {
    int label;
    final /* synthetic */ DataStorePrefsStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DataStorePrefsStorage$prefsData$1(DataStorePrefsStorage dataStorePrefsStorage, d dVar) {
        super(1, dVar);
        this.this$0 = dataStorePrefsStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final d create(d dVar) {
        return new DataStorePrefsStorage$prefsData$1(this.this$0, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(d dVar) {
        return ((DataStorePrefsStorage$prefsData$1) create(dVar)).invokeSuspend(H.f36859a);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Object objE = b.e();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return obj;
        }
        s.b(obj);
        InterfaceC1024d data = this.this$0.prefs.getData();
        this.label = 1;
        Object objM = AbstractC1026f.m(data, this);
        return objM == objE ? objE : objM;
    }
}
