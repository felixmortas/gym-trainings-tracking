package com.google.android.gms.internal.auth;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1573l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class f21308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC1582o1 f21309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AbstractC1582o1 f21310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AbstractC1582o1 f21311d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f21308a = cls;
        f21309b = j(false);
        f21310c = j(true);
        f21311d = new C1590r1();
    }

    public static AbstractC1582o1 a() {
        return f21309b;
    }

    public static AbstractC1582o1 b() {
        return f21310c;
    }

    public static AbstractC1582o1 c() {
        return f21311d;
    }

    static Object d(int i10, List list, C0 c10, Object obj, AbstractC1582o1 abstractC1582o1) {
        if (c10 == null) {
            return obj;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!c10.a()) {
                    obj = e(i10, iIntValue, obj, abstractC1582o1);
                    it.remove();
                }
            }
            return obj;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) list.get(i12);
            int iIntValue2 = num.intValue();
            if (c10.a()) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj = e(i10, iIntValue2, obj, abstractC1582o1);
            }
        }
        if (i11 == size) {
            return obj;
        }
        list.subList(i11, size).clear();
        return obj;
    }

    static Object e(int i10, int i11, Object obj, AbstractC1582o1 abstractC1582o1) {
        if (obj == null) {
            obj = abstractC1582o1.c();
        }
        abstractC1582o1.d(obj, i10, i11);
        return obj;
    }

    static void f(AbstractC1582o1 abstractC1582o1, Object obj, Object obj2) {
        abstractC1582o1.f(obj, abstractC1582o1.b(abstractC1582o1.a(obj), abstractC1582o1.a(obj2)));
    }

    public static void g(Class cls) {
        Class cls2;
        if (!B0.class.isAssignableFrom(cls) && (cls2 = f21308a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean h(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static void i(T0 t10, Object obj, Object obj2, long j10) {
        z1.p(obj, j10, T0.a(z1.f(obj, j10), z1.f(obj2, j10)));
    }

    private static AbstractC1582o1 j(boolean z10) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (AbstractC1582o1) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused2) {
            return null;
        }
    }
}
