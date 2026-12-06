package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class K {

    private static class a extends AbstractC1748c {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        transient K6.r f23091g;

        a(Map map, K6.r rVar) {
            super(map);
            this.f23091g = (K6.r) K6.m.j(rVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.f23091g = (K6.r) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            z((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.f23091g);
            objectOutputStream.writeObject(s());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractC1749d
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public List t() {
            return (List) this.f23091g.get();
        }

        @Override // com.google.common.collect.AbstractC1749d, com.google.common.collect.AbstractC1751f
        Map d() {
            return v();
        }

        @Override // com.google.common.collect.AbstractC1749d, com.google.common.collect.AbstractC1751f
        Set f() {
            return w();
        }
    }

    static abstract class b extends AbstractCollection {
        b() {
        }

        abstract I b();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b().b(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return b().size();
        }
    }

    static boolean a(I i10, Object obj) {
        if (obj == i10) {
            return true;
        }
        if (obj instanceof I) {
            return i10.asMap().equals(((I) obj).asMap());
        }
        return false;
    }

    public static E b(Map map, K6.r rVar) {
        return new a(map, rVar);
    }
}
