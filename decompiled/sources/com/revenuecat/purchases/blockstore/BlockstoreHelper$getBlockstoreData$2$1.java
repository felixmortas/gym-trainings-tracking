package com.revenuecat.purchases.blockstore;

import Ab.d;
import M5.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class BlockstoreHelper$getBlockstoreData$2$1 extends r implements Function1 {
    final /* synthetic */ d $cont;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BlockstoreHelper$getBlockstoreData$2$1(d dVar) {
        super(1);
        this.$cont = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((e) obj);
        return H.f36859a;
    }

    public final void invoke(e eVar) {
        d dVar = this.$cont;
        vb.r.a aVar = p293vb.r.f36884b;
        dVar.resumeWith(p293vb.r.b(eVar.d()));
    }
}
