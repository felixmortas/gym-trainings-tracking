package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1677n2 extends AbstractC1616b1 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object[] f21748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C1677n2 f21749e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f21750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21751c;

    static {
        Object[] objArr = new Object[0];
        f21748d = objArr;
        f21749e = new C1677n2(objArr, 0, false);
    }

    private C1677n2(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f21750b = objArr;
        this.f21751c = i10;
    }

    public static C1677n2 c() {
        return f21749e;
    }

    private static int f(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    private final String g(int i10) {
        return "Index:" + i10 + ", Size:" + this.f21751c;
    }

    private final void h(int i10) {
        if (i10 < 0 || i10 >= this.f21751c) {
            throw new IndexOutOfBoundsException(g(i10));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O1
    public final /* bridge */ /* synthetic */ O1 a(int i10) {
        if (i10 >= this.f21751c) {
            return new C1677n2(i10 == 0 ? f21748d : Arrays.copyOf(this.f21750b, i10), this.f21751c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f21751c)) {
            throw new IndexOutOfBoundsException(g(i10));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f21750b;
        int length = objArr.length;
        if (i11 < length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[f(length)];
            System.arraycopy(this.f21750b, 0, objArr2, 0, i10);
            System.arraycopy(this.f21750b, i10, objArr2, i12, this.f21751c - i10);
            this.f21750b = objArr2;
        }
        this.f21750b[i10] = obj;
        this.f21751c++;
        ((AbstractList) this).modCount++;
    }

    final void e(int i10) {
        int length = this.f21750b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f21750b = new Object[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = f(length);
        }
        this.f21750b = Arrays.copyOf(this.f21750b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        h(i10);
        return this.f21750b[i10];
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1616b1, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        b();
        h(i10);
        Object[] objArr = this.f21750b;
        Object obj = objArr[i10];
        int i11 = this.f21751c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f21751c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        b();
        h(i10);
        Object[] objArr = this.f21750b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21751c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        int i10 = this.f21751c;
        int length = this.f21750b.length;
        if (i10 == length) {
            this.f21750b = Arrays.copyOf(this.f21750b, f(length));
        }
        Object[] objArr = this.f21750b;
        int i11 = this.f21751c;
        this.f21751c = i11 + 1;
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
