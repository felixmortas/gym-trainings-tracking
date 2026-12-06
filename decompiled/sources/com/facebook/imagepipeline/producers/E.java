package com.facebook.imagepipeline.producers;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class E implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f19695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0 f19696b;

    public E(h0 h0Var, g0 g0Var) {
        this.f19695a = h0Var;
        this.f19696b = g0Var;
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void b(e0 context, String str, boolean z10) {
        kotlin.jvm.internal.q.g(context, "context");
        h0 h0Var = this.f19695a;
        if (h0Var != null) {
            h0Var.onUltimateProducerReached(context.getId(), str, z10);
        }
        g0 g0Var = this.f19696b;
        if (g0Var != null) {
            g0Var.b(context, str, z10);
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void c(e0 context, String str, Map map) {
        kotlin.jvm.internal.q.g(context, "context");
        h0 h0Var = this.f19695a;
        if (h0Var != null) {
            h0Var.onProducerFinishWithCancellation(context.getId(), str, map);
        }
        g0 g0Var = this.f19696b;
        if (g0Var != null) {
            g0Var.c(context, str, map);
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void d(e0 context, String str) {
        kotlin.jvm.internal.q.g(context, "context");
        h0 h0Var = this.f19695a;
        if (h0Var != null) {
            h0Var.onProducerStart(context.getId(), str);
        }
        g0 g0Var = this.f19696b;
        if (g0Var != null) {
            g0Var.d(context, str);
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public boolean f(e0 context, String str) {
        kotlin.jvm.internal.q.g(context, "context");
        h0 h0Var = this.f19695a;
        Boolean boolValueOf = h0Var != null ? Boolean.valueOf(h0Var.requiresExtraMap(context.getId())) : null;
        if (!kotlin.jvm.internal.q.b(boolValueOf, Boolean.TRUE)) {
            g0 g0Var = this.f19696b;
            boolValueOf = g0Var != null ? Boolean.valueOf(g0Var.f(context, str)) : null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void h(e0 context, String str, String str2) {
        kotlin.jvm.internal.q.g(context, "context");
        h0 h0Var = this.f19695a;
        if (h0Var != null) {
            h0Var.onProducerEvent(context.getId(), str, str2);
        }
        g0 g0Var = this.f19696b;
        if (g0Var != null) {
            g0Var.h(context, str, str2);
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void j(e0 context, String str, Map map) {
        kotlin.jvm.internal.q.g(context, "context");
        h0 h0Var = this.f19695a;
        if (h0Var != null) {
            h0Var.onProducerFinishWithSuccess(context.getId(), str, map);
        }
        g0 g0Var = this.f19696b;
        if (g0Var != null) {
            g0Var.j(context, str, map);
        }
    }

    @Override // com.facebook.imagepipeline.producers.g0
    public void k(e0 context, String str, Throwable th, Map map) {
        kotlin.jvm.internal.q.g(context, "context");
        h0 h0Var = this.f19695a;
        if (h0Var != null) {
            h0Var.onProducerFinishWithFailure(context.getId(), str, th, map);
        }
        g0 g0Var = this.f19696b;
        if (g0Var != null) {
            g0Var.k(context, str, th, map);
        }
    }
}
