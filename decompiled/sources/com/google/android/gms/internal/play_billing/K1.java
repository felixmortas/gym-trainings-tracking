package com.google.android.gms.internal.play_billing;

import com.facebook.react.uimanager.ViewDefaults;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class K1 extends AbstractC1616b1 implements RandomAccess, N1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f21456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final K1 f21457e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f21458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21459c;

    static {
        int[] iArr = new int[0];
        f21456d = iArr;
        f21457e = new K1(iArr, 0, false);
    }

    private K1(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f21458b = iArr;
        this.f21459c = i10;
    }

    public static K1 e() {
        return f21457e;
    }

    private static int h(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    private final String i(int i10) {
        return "Index:" + i10 + ", Size:" + this.f21459c;
    }

    private final void l(int i10) {
        if (i10 < 0 || i10 >= this.f21459c) {
            throw new IndexOutOfBoundsException(i(i10));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.O1
    public final /* bridge */ /* synthetic */ O1 a(int i10) {
        if (i10 >= this.f21459c) {
            return new K1(i10 == 0 ? f21456d : Arrays.copyOf(this.f21458b, i10), this.f21459c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        b();
        if (i10 < 0 || i10 > (i11 = this.f21459c)) {
            throw new IndexOutOfBoundsException(i(i10));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f21458b;
        int length = iArr.length;
        if (i11 < length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[h(length)];
            System.arraycopy(this.f21458b, 0, iArr2, 0, i10);
            System.arraycopy(this.f21458b, i10, iArr2, i12, this.f21459c - i10);
            this.f21458b = iArr2;
        }
        this.f21458b[i10] = iIntValue;
        this.f21459c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1616b1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        byte[] bArr = P1.f21490b;
        collection.getClass();
        if (!(collection instanceof K1)) {
            return super.addAll(collection);
        }
        K1 k10 = (K1) collection;
        int i10 = k10.f21459c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f21459c;
        if (ViewDefaults.NUMBER_OF_LINES - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f21458b;
        if (i12 > iArr.length) {
            this.f21458b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(k10.f21458b, 0, this.f21458b, this.f21459c, k10.f21459c);
        this.f21459c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final int c(int i10) {
        l(i10);
        return this.f21458b[i10];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1616b1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K1)) {
            return super.equals(obj);
        }
        K1 k10 = (K1) obj;
        if (this.f21459c != k10.f21459c) {
            return false;
        }
        int[] iArr = k10.f21458b;
        for (int i10 = 0; i10 < this.f21459c; i10++) {
            if (this.f21458b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i10) {
        b();
        int i11 = this.f21459c;
        int length = this.f21458b.length;
        if (i11 == length) {
            int[] iArr = new int[h(length)];
            System.arraycopy(this.f21458b, 0, iArr, 0, this.f21459c);
            this.f21458b = iArr;
        }
        int[] iArr2 = this.f21458b;
        int i12 = this.f21459c;
        this.f21459c = i12 + 1;
        iArr2[i12] = i10;
    }

    final void g(int i10) {
        int length = this.f21458b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f21458b = new int[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = h(length);
        }
        this.f21458b = Arrays.copyOf(this.f21458b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        l(i10);
        return Integer.valueOf(this.f21458b[i10]);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1616b1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f21459c; i11++) {
            i10 = (i10 * 31) + this.f21458b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f21459c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f21458b[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1616b1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        b();
        l(i10);
        int[] iArr = this.f21458b;
        int i11 = iArr[i10];
        int i12 = this.f21459c;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f21459c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f21458b;
        System.arraycopy(iArr, i11, iArr, i10, this.f21459c - i11);
        this.f21459c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        b();
        l(i10);
        int[] iArr = this.f21458b;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21459c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        f(((Integer) obj).intValue());
        return true;
    }
}
