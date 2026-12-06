package com.revenuecat.purchases.hybridcommon.mappers;

import Ab.d;
import Bb.b;
import Tb.J;
import com.revenuecat.purchases.CustomerInfo;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
@f(c = "com.revenuecat.purchases.hybridcommon.mappers.CustomerInfoMapperKt$mapAsync$1$map$1", f = "CustomerInfoMapper.kt", l = {}, m = "invokeSuspend")
final class CustomerInfoMapperKt$mapAsync$1$map$1 extends l implements Function2 {
    final /* synthetic */ CustomerInfo $this_mapAsync;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CustomerInfoMapperKt$mapAsync$1$map$1(CustomerInfo customerInfo, d dVar) {
        super(2, dVar);
        this.$this_mapAsync = customerInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final d create(Object obj, d dVar) {
        return new CustomerInfoMapperKt$mapAsync$1$map$1(this.$this_mapAsync, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(J j10, d dVar) {
        return ((CustomerInfoMapperKt$mapAsync$1$map$1) create(j10, dVar)).invokeSuspend(H.f36859a);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        b.e();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        s.b(obj);
        return CustomerInfoMapperKt.map(this.$this_mapAsync);
    }
}
