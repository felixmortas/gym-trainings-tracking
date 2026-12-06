package com.facebook.imagepipeline.image;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f19620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f19621e;

    public k(int i10, int i11, int i12, m mVar, Map map) {
        this.f19617a = i10;
        this.f19618b = i11;
        this.f19619c = i12;
        this.f19620d = mVar;
        this.f19621e = map;
    }

    @Override // com.facebook.imagepipeline.image.i, V3.a
    public Map getExtras() {
        return this.f19621e;
    }

    @Override // com.facebook.imagepipeline.image.j
    public int getHeight() {
        return this.f19618b;
    }

    @Override // com.facebook.imagepipeline.image.j
    public int getWidth() {
        return this.f19617a;
    }
}
