package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
abstract class W {

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Field f23119a;

        void a(Object obj, int i10) {
            try {
                this.f23119a.set(obj, Integer.valueOf(i10));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        void b(Object obj, Object obj2) {
            try {
                this.f23119a.set(obj, obj2);
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        private b(Field field) {
            this.f23119a = field;
            field.setAccessible(true);
        }
    }

    static b a(Class cls, String str) {
        try {
            return new b(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e10) {
            throw new AssertionError(e10);
        }
    }

    static void b(I i10, ObjectInputStream objectInputStream, int i11) throws IOException {
        for (int i12 = 0; i12 < i11; i12++) {
            Collection collection = i10.get(objectInputStream.readObject());
            int i13 = objectInputStream.readInt();
            for (int i14 = 0; i14 < i13; i14++) {
                collection.add(objectInputStream.readObject());
            }
        }
    }

    static int c(ObjectInputStream objectInputStream) {
        return objectInputStream.readInt();
    }

    static void d(I i10, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(i10.asMap().size());
        for (Map.Entry entry : i10.asMap().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            Iterator it = ((Collection) entry.getValue()).iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }
}
