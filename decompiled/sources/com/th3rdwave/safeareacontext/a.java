package com.th3rdwave.safeareacontext;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f27106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f27107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f27108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f27109d;

    public a(float f10, float f11, float f12, float f13) {
        this.f27106a = f10;
        this.f27107b = f11;
        this.f27108c = f12;
        this.f27109d = f13;
    }

    public final float a() {
        return this.f27108c;
    }

    public final float b() {
        return this.f27109d;
    }

    public final float c() {
        return this.f27107b;
    }

    public final float d() {
        return this.f27106a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f27106a, aVar.f27106a) == 0 && Float.compare(this.f27107b, aVar.f27107b) == 0 && Float.compare(this.f27108c, aVar.f27108c) == 0 && Float.compare(this.f27109d, aVar.f27109d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f27106a) * 31) + Float.hashCode(this.f27107b)) * 31) + Float.hashCode(this.f27108c)) * 31) + Float.hashCode(this.f27109d);
    }

    public String toString() {
        return "EdgeInsets(top=" + this.f27106a + ", right=" + this.f27107b + ", bottom=" + this.f27108c + ", left=" + this.f27109d + ")";
    }
}
