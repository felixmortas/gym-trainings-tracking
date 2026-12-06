package com.facebook.imagepipeline.producers;

/* JADX INFO: loaded from: classes.dex */
public final class F extends E implements p169m4.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p169m4.e f19697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p169m4.d f19698d;

    public F(p169m4.e eVar, p169m4.d dVar) {
        super(eVar, dVar);
        this.f19697c = eVar;
        this.f19698d = dVar;
    }

    @Override // p169m4.d
    public void a(e0 producerContext) {
        kotlin.jvm.internal.q.g(producerContext, "producerContext");
        p169m4.e eVar = this.f19697c;
        if (eVar != null) {
            eVar.onRequestStart(producerContext.V(), producerContext.b(), producerContext.getId(), producerContext.X());
        }
        p169m4.d dVar = this.f19698d;
        if (dVar != null) {
            dVar.a(producerContext);
        }
    }

    @Override // p169m4.d
    public void e(e0 producerContext) {
        kotlin.jvm.internal.q.g(producerContext, "producerContext");
        p169m4.e eVar = this.f19697c;
        if (eVar != null) {
            eVar.onRequestSuccess(producerContext.V(), producerContext.getId(), producerContext.X());
        }
        p169m4.d dVar = this.f19698d;
        if (dVar != null) {
            dVar.e(producerContext);
        }
    }

    @Override // p169m4.d
    public void g(e0 producerContext) {
        kotlin.jvm.internal.q.g(producerContext, "producerContext");
        p169m4.e eVar = this.f19697c;
        if (eVar != null) {
            eVar.onRequestCancellation(producerContext.getId());
        }
        p169m4.d dVar = this.f19698d;
        if (dVar != null) {
            dVar.g(producerContext);
        }
    }

    @Override // p169m4.d
    public void i(e0 producerContext, Throwable th) {
        kotlin.jvm.internal.q.g(producerContext, "producerContext");
        p169m4.e eVar = this.f19697c;
        if (eVar != null) {
            eVar.onRequestFailure(producerContext.V(), producerContext.getId(), th, producerContext.X());
        }
        p169m4.d dVar = this.f19698d;
        if (dVar != null) {
            dVar.i(producerContext, th);
        }
    }
}
