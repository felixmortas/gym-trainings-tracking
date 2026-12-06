package com.revenuecat.purchases.blockstore;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p197o6.InterfaceC2260f;

/* JADX INFO: loaded from: classes2.dex */
final class BlockstoreHelper$sam$com_google_android_gms_tasks_OnSuccessListener$0 implements InterfaceC2260f {
    private final /* synthetic */ Function1 function;

    BlockstoreHelper$sam$com_google_android_gms_tasks_OnSuccessListener$0(Function1 function) {
        q.g(function, "function");
        this.function = function;
    }

    @Override // p197o6.InterfaceC2260f
    public final /* synthetic */ void onSuccess(Object obj) {
        this.function.invoke(obj);
    }
}
