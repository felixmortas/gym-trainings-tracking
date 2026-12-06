package com.revenuecat.purchases;

import ic.o0;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
final class CustomVariableDefinitionSerializer$descriptor$1 extends r implements Function1 {
    public static final CustomVariableDefinitionSerializer$descriptor$1 INSTANCE = new CustomVariableDefinitionSerializer$descriptor$1();

    CustomVariableDefinitionSerializer$descriptor$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((p097gc.a) obj);
        return H.f36859a;
    }

    public final void invoke(p097gc.a buildClassSerialDescriptor) {
        q.g(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        List listK = AbstractC2399p.k();
        o0 o0Var = o0.f29743a;
        buildClassSerialDescriptor.a("type", o0Var.getDescriptor(), listK, false);
        buildClassSerialDescriptor.a("default_value", o0Var.getDescriptor(), AbstractC2399p.k(), false);
    }
}
