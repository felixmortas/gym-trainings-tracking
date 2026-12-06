package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class V extends AbstractC1149c implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final V f13228d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f13229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13230c;

    static {
        V v10 = new V(new Object[0], 0);
        f13228d = v10;
        v10.v();
    }

    private V(Object[] objArr, int i10) {
        this.f13229b = objArr;
        this.f13230c = i10;
    }

    private static Object[] c(int i10) {
        return new Object[i10];
    }

    public static V e() {
        return f13228d;
    }

    private void f(int i10) {
        if (i10 < 0 || i10 >= this.f13230c) {
            throw new IndexOutOfBoundsException(g(i10));
        }
    }

    private String g(int i10) {
        return "Index:" + i10 + ", Size:" + this.f13230c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1149c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        b();
        int i10 = this.f13230c;
        Object[] objArr = this.f13229b;
        if (i10 == objArr.length) {
            this.f13229b = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f13229b;
        int i11 = this.f13230c;
        this.f13230c = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        f(i10);
        return this.f13229b[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1166u.b
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public V b0(int i10) {
        if (i10 >= this.f13230c) {
            return new V(Arrays.copyOf(this.f13229b, i10), this.f13230c);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1149c, java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        b();
        f(i10);
        Object[] objArr = this.f13229b;
        Object obj = objArr[i10];
        int i11 = this.f13230c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f13230c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        b();
        f(i10);
        Object[] objArr = this.f13229b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f13230c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        int i11;
        b();
        if (i10 >= 0 && i10 <= (i11 = this.f13230c)) {
            Object[] objArr = this.f13229b;
            if (i11 < objArr.length) {
                System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
            } else {
                Object[] objArrC = c(((i11 * 3) / 2) + 1);
                System.arraycopy(this.f13229b, 0, objArrC, 0, i10);
                System.arraycopy(this.f13229b, i10, objArrC, i10 + 1, this.f13230c - i10);
                this.f13229b = objArrC;
            }
            this.f13229b[i10] = obj;
            this.f13230c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(g(i10));
    }
}
