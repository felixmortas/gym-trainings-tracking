package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class H0 extends AbstractC1542b0 implements RandomAccess, I0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final H0 f21113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I0 f21114d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f21115b;

    static {
        H0 h10 = new H0(10);
        f21113c = h10;
        h10.k();
        f21114d = h10;
    }

    public H0(int i10) {
        this.f21115b = new ArrayList(i10);
    }

    private static String e(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof AbstractC1584p0 ? ((AbstractC1584p0) obj).q(E0.f21106b) : E0.h((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.auth.D0
    public final /* bridge */ /* synthetic */ D0 a(int i10) {
        if (i10 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i10);
        arrayList.addAll(this.f21115b);
        return new H0(arrayList);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        b();
        this.f21115b.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1542b0, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection collection) {
        b();
        if (collection instanceof I0) {
            collection = ((I0) collection).d();
        }
        boolean zAddAll = this.f21115b.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String get(int i10) {
        Object obj = this.f21115b.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC1584p0) {
            AbstractC1584p0 abstractC1584p0 = (AbstractC1584p0) obj;
            String strQ = abstractC1584p0.q(E0.f21106b);
            if (abstractC1584p0.i()) {
                this.f21115b.set(i10, strQ);
            }
            return strQ;
        }
        byte[] bArr = (byte[]) obj;
        String strH = E0.h(bArr);
        if (E0.i(bArr)) {
            this.f21115b.set(i10, strH);
        }
        return strH;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1542b0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        b();
        this.f21115b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.I0
    public final List d() {
        return Collections.unmodifiableList(this.f21115b);
    }

    @Override // com.google.android.gms.internal.auth.I0
    public final I0 o() {
        return j() ? new u1(this) : this;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1542b0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        b();
        Object objRemove = this.f21115b.remove(i10);
        ((AbstractList) this).modCount++;
        return e(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        b();
        return e(this.f21115b.set(i10, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21115b.size();
    }

    private H0(ArrayList arrayList) {
        this.f21115b = arrayList;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1542b0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
