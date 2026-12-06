package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1752g extends AbstractC1753h {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    transient int f23176g;

    private C1752g() {
        this(12, 3);
    }

    public static C1752g E() {
        return new C1752g();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f23176g = 3;
        int iC = W.c(objectInputStream);
        z(C1758m.r());
        W.b(this, objectInputStream, iC);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        W.d(this, objectOutputStream);
    }

    @Override // com.google.common.collect.AbstractC1748c
    /* JADX INFO: renamed from: D */
    public /* bridge */ /* synthetic */ List get(Object obj) {
        return super.get(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractC1749d
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public List t() {
        return new ArrayList(this.f23176g);
    }

    @Override // com.google.common.collect.AbstractC1749d, com.google.common.collect.AbstractC1751f, com.google.common.collect.I
    public /* bridge */ /* synthetic */ Collection a() {
        return super.a();
    }

    @Override // com.google.common.collect.AbstractC1748c, com.google.common.collect.AbstractC1751f, com.google.common.collect.I
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.AbstractC1751f, com.google.common.collect.I
    public /* bridge */ /* synthetic */ boolean b(Object obj, Object obj2) {
        return super.b(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractC1751f
    public /* bridge */ /* synthetic */ boolean c(Object obj) {
        return super.c(obj);
    }

    @Override // com.google.common.collect.AbstractC1749d, com.google.common.collect.I
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.AbstractC1748c, com.google.common.collect.AbstractC1751f
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.AbstractC1751f
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.AbstractC1751f
    public /* bridge */ /* synthetic */ Set i() {
        return super.i();
    }

    @Override // com.google.common.collect.AbstractC1751f
    public /* bridge */ /* synthetic */ boolean j(Object obj, Iterable iterable) {
        return super.j(obj, iterable);
    }

    @Override // com.google.common.collect.AbstractC1748c, com.google.common.collect.AbstractC1749d, com.google.common.collect.I
    public /* bridge */ /* synthetic */ boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractC1751f, com.google.common.collect.I
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractC1749d, com.google.common.collect.I
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.AbstractC1751f
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.AbstractC1749d, com.google.common.collect.AbstractC1751f, com.google.common.collect.I
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    private C1752g(int i10, int i11) {
        super(P.c(i10));
        AbstractC1756k.b(i11, "expectedValuesPerKey");
        this.f23176g = i11;
    }
}
