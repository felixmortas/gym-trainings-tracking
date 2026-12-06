package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1411t extends AbstractC1395c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1406n f19955b;

    public AbstractC1411t(InterfaceC1406n consumer) {
        kotlin.jvm.internal.q.g(consumer, "consumer");
        this.f19955b = consumer;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1395c
    protected void f() {
        this.f19955b.a();
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1395c
    protected void g(Throwable t10) {
        kotlin.jvm.internal.q.g(t10, "t");
        this.f19955b.onFailure(t10);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1395c
    protected void i(float f10) {
        this.f19955b.c(f10);
    }

    public final InterfaceC1406n o() {
        return this.f19955b;
    }
}
