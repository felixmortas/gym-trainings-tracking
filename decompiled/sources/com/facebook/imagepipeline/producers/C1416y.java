package com.facebook.imagepipeline.producers;

import android.util.Pair;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1416y extends U {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p061e4.k f19978f;

    public C1416y(p061e4.k kVar, boolean z10, d0 d0Var) {
        super(d0Var, "EncodedCacheKeyMultiplexProducer", "multiplex_enc_cnt", z10);
        this.f19978f = kVar;
    }

    @Override // com.facebook.imagepipeline.producers.U
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public com.facebook.imagepipeline.image.h g(com.facebook.imagepipeline.image.h hVar) {
        return com.facebook.imagepipeline.image.h.b(hVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.producers.U
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Pair j(e0 e0Var) {
        return Pair.create(this.f19978f.d(e0Var.V(), e0Var.b()), e0Var.Y());
    }
}
