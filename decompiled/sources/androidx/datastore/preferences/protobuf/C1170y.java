package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1170y extends AbstractC1149c implements InterfaceC1171z, RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C1170y f13509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final InterfaceC1171z f13510d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f13511b;

    static {
        C1170y c1170y = new C1170y();
        f13509c = c1170y;
        c1170y.v();
        f13510d = c1170y;
    }

    public C1170y() {
        this(10);
    }

    private static String e(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof AbstractC1152f ? ((AbstractC1152f) obj).y() : AbstractC1166u.i((byte[]) obj);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1171z
    public List M() {
        return Collections.unmodifiableList(this.f13511b);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1149c, androidx.datastore.preferences.protobuf.AbstractC1166u.b
    public /* bridge */ /* synthetic */ boolean X() {
        return super.X();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1149c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i10, String str) {
        b();
        this.f13511b.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1149c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        b();
        this.f13511b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1171z
    public void d0(AbstractC1152f abstractC1152f) {
        b();
        this.f13511b.add(abstractC1152f);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1149c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        Object obj = this.f13511b.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC1152f) {
            AbstractC1152f abstractC1152f = (AbstractC1152f) obj;
            String strY = abstractC1152f.y();
            if (abstractC1152f.n()) {
                this.f13511b.set(i10, strY);
            }
            return strY;
        }
        byte[] bArr = (byte[]) obj;
        String strI = AbstractC1166u.i(bArr);
        if (AbstractC1166u.g(bArr)) {
            this.f13511b.set(i10, strI);
        }
        return strI;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1166u.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C1170y b0(int i10) {
        if (i10 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i10);
        arrayList.addAll(this.f13511b);
        return new C1170y(arrayList);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1149c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public String remove(int i10) {
        b();
        Object objRemove = this.f13511b.remove(i10);
        ((AbstractList) this).modCount++;
        return e(objRemove);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1149c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public String set(int i10, String str) {
        b();
        return e(this.f13511b.set(i10, str));
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1171z
    public InterfaceC1171z i0() {
        return X() ? new i0(this) : this;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1171z
    public Object j0(int i10) {
        return this.f13511b.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1149c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1149c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f13511b.size();
    }

    public C1170y(int i10) {
        this(new ArrayList(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1149c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1149c, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        b();
        if (collection instanceof InterfaceC1171z) {
            collection = ((InterfaceC1171z) collection).M();
        }
        boolean zAddAll = this.f13511b.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1149c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    private C1170y(ArrayList arrayList) {
        this.f13511b = arrayList;
    }
}
