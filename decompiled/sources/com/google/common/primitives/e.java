package com.google.common.primitives;

import K6.m;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final e f23237d = new e(new int[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f23238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f23239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23240c;

    private e(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    public static e a(int[] iArr) {
        return iArr.length == 0 ? f23237d : new e(Arrays.copyOf(iArr, iArr.length));
    }

    private boolean d() {
        return this.f23239b > 0 || this.f23240c < this.f23238a.length;
    }

    public static e f() {
        return f23237d;
    }

    public int b(int i10) {
        m.h(i10, e());
        return this.f23238a[this.f23239b + i10];
    }

    public boolean c() {
        return this.f23240c == this.f23239b;
    }

    public int e() {
        return this.f23240c - this.f23239b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (e() != eVar.e()) {
            return false;
        }
        for (int i10 = 0; i10 < e(); i10++) {
            if (b(i10) != eVar.b(i10)) {
                return false;
            }
        }
        return true;
    }

    public int[] g() {
        return Arrays.copyOfRange(this.f23238a, this.f23239b, this.f23240c);
    }

    public e h() {
        return d() ? new e(g()) : this;
    }

    public int hashCode() {
        int iH = 1;
        for (int i10 = this.f23239b; i10 < this.f23240c; i10++) {
            iH = (iH * 31) + f.h(this.f23238a[i10]);
        }
        return iH;
    }

    Object readResolve() {
        return c() ? f23237d : this;
    }

    public String toString() {
        if (c()) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(e() * 5);
        sb2.append('[');
        sb2.append(this.f23238a[this.f23239b]);
        int i10 = this.f23239b;
        while (true) {
            i10++;
            if (i10 >= this.f23240c) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(this.f23238a[i10]);
        }
    }

    Object writeReplace() {
        return h();
    }

    private e(int[] iArr, int i10, int i11) {
        this.f23238a = iArr;
        this.f23239b = i10;
        this.f23240c = i11;
    }
}
