package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1561h1 extends AbstractC1542b0 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C1561h1 f21224d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f21225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21226c;

    static {
        C1561h1 c1561h1 = new C1561h1(new Object[0], 0);
        f21224d = c1561h1;
        c1561h1.k();
    }

    private C1561h1(Object[] objArr, int i10) {
        this.f21225b = objArr;
        this.f21226c = i10;
    }

    public static C1561h1 c() {
        return f21224d;
    }

    private final String e(int i10) {
        return "Index:" + i10 + ", Size:" + this.f21226c;
    }

    private final void f(int i10) {
        if (i10 < 0 || i10 >= this.f21226c) {
            throw new IndexOutOfBoundsException(e(i10));
        }
    }

    @Override // com.google.android.gms.internal.auth.D0
    public final /* bridge */ /* synthetic */ D0 a(int i10) {
        if (i10 >= this.f21226c) {
            return new C1561h1(Arrays.copyOf(this.f21225b, i10), this.f21226c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f21226c)) {
            throw new IndexOutOfBoundsException(e(i10));
        }
        Object[] objArr = this.f21225b;
        if (i11 < objArr.length) {
            System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
        } else {
            Object[] objArr2 = new Object[((i11 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i10);
            System.arraycopy(this.f21225b, i10, objArr2, i10 + 1, this.f21226c - i10);
            this.f21225b = objArr2;
        }
        this.f21225b[i10] = obj;
        this.f21226c++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        f(i10);
        return this.f21225b[i10];
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1542b0, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        b();
        f(i10);
        Object[] objArr = this.f21225b;
        Object obj = objArr[i10];
        int i11 = this.f21226c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f21226c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        b();
        f(i10);
        Object[] objArr = this.f21225b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21226c;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1542b0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        int i10 = this.f21226c;
        Object[] objArr = this.f21225b;
        if (i10 == objArr.length) {
            this.f21225b = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f21225b;
        int i11 = this.f21226c;
        this.f21226c = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
