package com.facebook.imagepipeline.image;

import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: loaded from: classes.dex */
public class l implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f19622d = d(ViewDefaults.NUMBER_OF_LINES, true, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f19624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f19625c;

    private l(int i10, boolean z10, boolean z11) {
        this.f19623a = i10;
        this.f19624b = z10;
        this.f19625c = z11;
    }

    public static m d(int i10, boolean z10, boolean z11) {
        return new l(i10, z10, z11);
    }

    @Override // com.facebook.imagepipeline.image.m
    public boolean a() {
        return this.f19625c;
    }

    @Override // com.facebook.imagepipeline.image.m
    public boolean b() {
        return this.f19624b;
    }

    @Override // com.facebook.imagepipeline.image.m
    public int c() {
        return this.f19623a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f19623a == lVar.f19623a && this.f19624b == lVar.f19624b && this.f19625c == lVar.f19625c;
    }

    public int hashCode() {
        return (this.f19623a ^ (this.f19624b ? 4194304 : 0)) ^ (this.f19625c ? 8388608 : 0);
    }
}
