package com.revenuecat.purchases.paywalls;

import Rb.m;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import p069ec.b;
import p083fc.a;
import p097gc.d;
import p097gc.e;
import p097gc.h;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class EmptyStringToNullSerializer implements b {
    public static final EmptyStringToNullSerializer INSTANCE = new EmptyStringToNullSerializer();
    private static final b delegate = a.p(a.z(N.f30998a));
    private static final e descriptor = h.a("EmptyStringToNullSerializer", d.i.f28812a);

    private EmptyStringToNullSerializer() {
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.a
    public String deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        String str = (String) delegate.deserialize(decoder);
        if (str == null || m.b0(str)) {
            return null;
        }
        return str;
    }

    @Override // p069ec.h
    public void serialize(f encoder, String str) {
        q.g(encoder, "encoder");
        if (str == null) {
            encoder.F("");
        } else {
            encoder.F(str);
        }
    }
}
