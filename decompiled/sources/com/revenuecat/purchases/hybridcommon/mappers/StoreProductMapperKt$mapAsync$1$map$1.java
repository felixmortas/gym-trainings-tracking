package com.revenuecat.purchases.hybridcommon.mappers;

import Ab.d;
import Bb.b;
import Tb.J;
import com.revenuecat.purchases.models.StoreProduct;
import java.util.List;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
@f(c = "com.revenuecat.purchases.hybridcommon.mappers.StoreProductMapperKt$mapAsync$1$map$1", f = "StoreProductMapper.kt", l = {}, m = "invokeSuspend")
final class StoreProductMapperKt$mapAsync$1$map$1 extends l implements Function2 {
    final /* synthetic */ List<StoreProduct> $this_mapAsync;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    StoreProductMapperKt$mapAsync$1$map$1(List<? extends StoreProduct> list, d dVar) {
        super(2, dVar);
        this.$this_mapAsync = list;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final d create(Object obj, d dVar) {
        return new StoreProductMapperKt$mapAsync$1$map$1(this.$this_mapAsync, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(J j10, d dVar) {
        return ((StoreProductMapperKt$mapAsync$1$map$1) create(j10, dVar)).invokeSuspend(H.f36859a);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        b.e();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        s.b(obj);
        return StoreProductMapperKt.map((List<? extends StoreProduct>) this.$this_mapAsync);
    }
}
