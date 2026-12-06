package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.common.collect.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1769y extends A implements E {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: com.google.common.collect.y$a */
    public static final class a extends A.c {
        public C1769y e() {
            return (C1769y) super.a();
        }

        public a f(Object obj, Object obj2) {
            super.d(obj, obj2);
            return this;
        }
    }

    C1769y(AbstractC1770z abstractC1770z, int i10) {
        super(abstractC1770z, i10);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException("Invalid key count " + i10);
        }
        AbstractC1770z.a aVarA = AbstractC1770z.a();
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            int i13 = objectInputStream.readInt();
            if (i13 <= 0) {
                throw new InvalidObjectException("Invalid value count " + i13);
            }
            AbstractC1768x.a aVarN = AbstractC1768x.n();
            for (int i14 = 0; i14 < i13; i14++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                aVarN.a(object2);
            }
            aVarA.f(object, aVarN.k());
            i11 += i13;
        }
        try {
            A.e.f23058a.b(this, aVarA.c());
            A.e.f23059b.a(this, i11);
        } catch (IllegalArgumentException e10) {
            throw ((InvalidObjectException) new InvalidObjectException(e10.getMessage()).initCause(e10));
        }
    }

    public static a u() {
        return new a();
    }

    static C1769y v(Collection collection, Comparator comparator) {
        if (collection.isEmpty()) {
            return x();
        }
        AbstractC1770z.a aVar = new AbstractC1770z.a(collection.size());
        Iterator it = collection.iterator();
        int size = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            AbstractC1768x.a aVar2 = (AbstractC1768x.a) entry.getValue();
            AbstractC1768x abstractC1768xK = comparator == null ? aVar2.k() : aVar2.l(comparator);
            aVar.f(key, abstractC1768xK);
            size += abstractC1768xK.size();
        }
        return new C1769y(aVar.c(), size);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        W.d(this, objectOutputStream);
    }

    public static C1769y x() {
        return r.f23210g;
    }

    @Override // com.google.common.collect.I
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public AbstractC1768x get(Object obj) {
        AbstractC1768x abstractC1768x = (AbstractC1768x) this.f23044e.get(obj);
        return abstractC1768x == null ? AbstractC1768x.w() : abstractC1768x;
    }
}
