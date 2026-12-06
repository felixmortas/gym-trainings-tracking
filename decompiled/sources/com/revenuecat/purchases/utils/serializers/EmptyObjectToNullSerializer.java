package com.revenuecat.purchases.utils.serializers;

import jc.h;
import jc.i;
import jc.v;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.g;
import p097gc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class EmptyObjectToNullSerializer<T> implements b {
    private final b delegate;
    private final e descriptor;
    private final boolean resilient;

    public EmptyObjectToNullSerializer(b delegate, boolean z10) {
        q.g(delegate, "delegate");
        this.delegate = delegate;
        this.resilient = z10;
        this.descriptor = delegate.getDescriptor();
    }

    @Override // p069ec.a
    public T deserialize(p111hc.e decoder) {
        q.g(decoder, "decoder");
        h hVar = decoder instanceof h ? (h) decoder : null;
        if (hVar == null) {
            return (T) this.delegate.deserialize(decoder);
        }
        i iVarG = hVar.g();
        if (!(iVarG instanceof v) || ((v) iVarG).isEmpty()) {
            return null;
        }
        if (!this.resilient) {
            return (T) hVar.d().c(this.delegate, iVarG);
        }
        try {
            return (T) hVar.d().c(this.delegate, iVarG);
        } catch (g unused) {
            return null;
        }
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public e getDescriptor() {
        return this.descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, T t10) {
        q.g(encoder, "encoder");
        if (t10 != null) {
            this.delegate.serialize(encoder, t10);
        }
    }

    public /* synthetic */ EmptyObjectToNullSerializer(b bVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i10 & 2) != 0 ? true : z10);
    }
}
