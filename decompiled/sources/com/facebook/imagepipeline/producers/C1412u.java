package com.facebook.imagepipeline.producers;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1412u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1412u f19961a = new C1412u();

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.u$a */
    public static final class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    private C1412u() {
    }

    public static final p061e4.j a(com.facebook.imagepipeline.request.b imageRequest, p061e4.j jVar, p061e4.j jVar2, Map map) {
        String diskCacheId;
        kotlin.jvm.internal.q.g(imageRequest, "imageRequest");
        if (imageRequest.getCacheChoice() == com.facebook.imagepipeline.request.b.EnumC0358b.SMALL) {
            return jVar;
        }
        if (imageRequest.getCacheChoice() == com.facebook.imagepipeline.request.b.EnumC0358b.DEFAULT) {
            return jVar2;
        }
        if (imageRequest.getCacheChoice() != com.facebook.imagepipeline.request.b.EnumC0358b.DYNAMIC || map == null || (diskCacheId = imageRequest.getDiskCacheId()) == null) {
            return null;
        }
        return (p061e4.j) map.get(diskCacheId);
    }
}
