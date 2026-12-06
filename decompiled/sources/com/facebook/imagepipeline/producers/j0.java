package com.facebook.imagepipeline.producers;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f19860a;

    private final class a extends AbstractC1411t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j0 f19861c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(j0 j0Var, InterfaceC1406n consumer) {
            super(consumer);
            kotlin.jvm.internal.q.g(consumer, "consumer");
            this.f19861c = j0Var;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.h hVar, int i10) {
            p337z3.a aVarJ = null;
            try {
                if (com.facebook.imagepipeline.image.h.B0(hVar) && hVar != null) {
                    aVarJ = hVar.j();
                }
                o().b(aVarJ, i10);
            } finally {
                p337z3.a.o(aVarJ);
            }
        }
    }

    public j0(d0 inputProducer) {
        kotlin.jvm.internal.q.g(inputProducer, "inputProducer");
        this.f19860a = inputProducer;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n consumer, e0 context) {
        kotlin.jvm.internal.q.g(consumer, "consumer");
        kotlin.jvm.internal.q.g(context, "context");
        this.f19860a.a(new a(this, consumer), context);
    }
}
