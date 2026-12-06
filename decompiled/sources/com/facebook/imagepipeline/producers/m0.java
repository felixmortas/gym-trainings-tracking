package com.facebook.imagepipeline.producers;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class m0 extends p259t3.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1406n f19894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g0 f19895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e0 f19896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f19897e;

    public m0(InterfaceC1406n consumer, g0 producerListener, e0 producerContext, String producerName) {
        kotlin.jvm.internal.q.g(consumer, "consumer");
        kotlin.jvm.internal.q.g(producerListener, "producerListener");
        kotlin.jvm.internal.q.g(producerContext, "producerContext");
        kotlin.jvm.internal.q.g(producerName, "producerName");
        this.f19894b = consumer;
        this.f19895c = producerListener;
        this.f19896d = producerContext;
        this.f19897e = producerName;
        producerListener.d(producerContext, producerName);
    }

    @Override // p259t3.e
    protected void d() {
        g0 g0Var = this.f19895c;
        e0 e0Var = this.f19896d;
        String str = this.f19897e;
        g0Var.c(e0Var, str, g0Var.f(e0Var, str) ? g() : null);
        this.f19894b.a();
    }

    @Override // p259t3.e
    protected void e(Exception e10) {
        kotlin.jvm.internal.q.g(e10, "e");
        g0 g0Var = this.f19895c;
        e0 e0Var = this.f19896d;
        String str = this.f19897e;
        g0Var.k(e0Var, str, e10, g0Var.f(e0Var, str) ? h(e10) : null);
        this.f19894b.onFailure(e10);
    }

    @Override // p259t3.e
    protected void f(Object obj) {
        g0 g0Var = this.f19895c;
        e0 e0Var = this.f19896d;
        String str = this.f19897e;
        g0Var.j(e0Var, str, g0Var.f(e0Var, str) ? i(obj) : null);
        this.f19894b.b(obj, 1);
    }

    protected Map g() {
        return null;
    }

    protected Map h(Exception exc) {
        return null;
    }

    protected Map i(Object obj) {
        return null;
    }
}
