package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1680o0 extends AbstractC1665l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Unsafe f21757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long f21758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long f21759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final long f21760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final long f21761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final long f21762f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e10) {
                throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.google.android.gms.internal.play_billing.u0
                @Override // java.security.PrivilegedExceptionAction
                public final Object run() throws IllegalAccessException {
                    Unsafe unsafe2 = C1680o0.f21757a;
                    for (Field field : Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (Unsafe.class.isInstance(obj)) {
                            return (Unsafe) Unsafe.class.cast(obj);
                        }
                    }
                    throw new NoSuchFieldError("the Unsafe");
                }
            });
        }
        try {
            f21759c = unsafe.objectFieldOffset(AbstractC1690q0.class.getDeclaredField("c"));
            f21758b = unsafe.objectFieldOffset(AbstractC1690q0.class.getDeclaredField("b"));
            f21760d = unsafe.objectFieldOffset(AbstractC1690q0.class.getDeclaredField("a"));
            f21761e = unsafe.objectFieldOffset(C1685p0.class.getDeclaredField("a"));
            f21762f = unsafe.objectFieldOffset(C1685p0.class.getDeclaredField("b"));
            f21757a = unsafe;
        } catch (NoSuchFieldException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* synthetic */ C1680o0(AbstractC1714v0 abstractC1714v0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final C1650i0 a(AbstractC1690q0 abstractC1690q0, C1650i0 c1650i0) {
        C1650i0 c1650i1;
        do {
            c1650i1 = abstractC1690q0.f21780b;
            if (c1650i0 == c1650i1) {
                break;
            }
        } while (!e(abstractC1690q0, c1650i1, c1650i0));
        return c1650i1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final C1685p0 b(AbstractC1690q0 abstractC1690q0, C1685p0 c1685p0) {
        C1685p0 c1685p1;
        do {
            c1685p1 = abstractC1690q0.f21781c;
            if (c1685p0 == c1685p1) {
                break;
            }
        } while (!g(abstractC1690q0, c1685p1, c1685p0));
        return c1685p1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final void c(C1685p0 c1685p0, C1685p0 c1685p1) {
        f21757a.putObject(c1685p0, f21762f, c1685p1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    public final void d(C1685p0 c1685p0, Thread thread) {
        f21757a.putObject(c1685p0, f21761e, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final boolean e(AbstractC1690q0 abstractC1690q0, C1650i0 c1650i0, C1650i0 c1650i1) {
        return AbstractC1704t0.a(f21757a, abstractC1690q0, f21758b, c1650i0, c1650i1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final boolean f(AbstractC1690q0 abstractC1690q0, Object obj, Object obj2) {
        return AbstractC1704t0.a(f21757a, abstractC1690q0, f21760d, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1665l0
    final boolean g(AbstractC1690q0 abstractC1690q0, C1685p0 c1685p0, C1685p0 c1685p1) {
        return AbstractC1704t0.a(f21757a, abstractC1690q0, f21759c, c1685p0, c1685p1);
    }
}
