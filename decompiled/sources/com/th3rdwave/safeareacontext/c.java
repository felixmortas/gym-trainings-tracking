package com.th3rdwave.safeareacontext;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f27113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f27114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f27115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f27116d;

    public c(float f10, float f11, float f12, float f13) {
        this.f27113a = f10;
        this.f27114b = f11;
        this.f27115c = f12;
        this.f27116d = f13;
    }

    public final float a() {
        return this.f27116d;
    }

    public final float b() {
        return this.f27115c;
    }

    public final float c() {
        return this.f27113a;
    }

    public final float d() {
        return this.f27114b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f27113a, cVar.f27113a) == 0 && Float.compare(this.f27114b, cVar.f27114b) == 0 && Float.compare(this.f27115c, cVar.f27115c) == 0 && Float.compare(this.f27116d, cVar.f27116d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f27113a) * 31) + Float.hashCode(this.f27114b)) * 31) + Float.hashCode(this.f27115c)) * 31) + Float.hashCode(this.f27116d);
    }

    public String toString() {
        return "Rect(x=" + this.f27113a + ", y=" + this.f27114b + ", width=" + this.f27115c + ", height=" + this.f27116d + ")";
    }
}
