package com.swmansion.rnscreens.utils;

/* JADX INFO: loaded from: classes2.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f27069b;

    public b(int i10, boolean z10) {
        this.f27068a = i10;
        this.f27069b = z10;
    }

    public final int a() {
        return this.f27068a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f27068a == bVar.f27068a && this.f27069b == bVar.f27069b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f27068a) * 31) + Boolean.hashCode(this.f27069b);
    }

    public String toString() {
        return "CacheKey(fontSize=" + this.f27068a + ", isTitleEmpty=" + this.f27069b + ")";
    }
}
