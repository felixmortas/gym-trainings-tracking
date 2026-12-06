package com.google.android.gms.internal.auth;

import com.facebook.react.views.text.internal.span.SetSpanOperation;
import io.sentry.SentryLockReason;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
abstract class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f21363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f21364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f21365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final y1 f21366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f21367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f21368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final boolean f21369g;

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    static {
        boolean z10;
        boolean z11;
        y1 y1Var;
        Unsafe unsafeG = g();
        f21363a = unsafeG;
        f21364b = AbstractC1545c0.a();
        Class cls = Long.TYPE;
        boolean zS = s(cls);
        f21365c = zS;
        Class cls2 = Integer.TYPE;
        boolean zS2 = s(cls2);
        y1 w1Var = null;
        if (unsafeG != null) {
            if (zS) {
                w1Var = new x1(unsafeG);
            } else if (zS2) {
                w1Var = new w1(unsafeG);
            }
        }
        f21366d = w1Var;
        if (w1Var == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls3 = w1Var.f21359a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (y() == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } catch (Throwable th) {
                h(th);
            }
        }
        f21367e = z10;
        y1 y1Var2 = f21366d;
        if (y1Var2 == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls4 = y1Var2.f21359a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z11 = true;
            } catch (Throwable th2) {
                h(th2);
                z11 = false;
            }
        }
        f21368f = z11;
        w(byte[].class);
        w(boolean[].class);
        x(boolean[].class);
        w(int[].class);
        x(int[].class);
        w(long[].class);
        x(long[].class);
        w(float[].class);
        x(float[].class);
        w(double[].class);
        x(double[].class);
        w(Object[].class);
        x(Object[].class);
        Field fieldY = y();
        if (fieldY != null && (y1Var = f21366d) != null) {
            y1Var.k(fieldY);
        }
        f21369g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    static double a(Object obj, long j10) {
        return f21366d.a(obj, j10);
    }

    static float b(Object obj, long j10) {
        return f21366d.b(obj, j10);
    }

    static int c(Object obj, long j10) {
        return f21366d.i(obj, j10);
    }

    static long d(Object obj, long j10) {
        return f21366d.j(obj, j10);
    }

    static Object e(Class cls) {
        try {
            return f21363a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    static Object f(Object obj, long j10) {
        return f21366d.l(obj, j10);
    }

    static Unsafe g() {
        try {
            return (Unsafe) AccessController.doPrivileged(new v1());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void h(Throwable th) {
        Logger.getLogger(z1.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static /* synthetic */ void i(Object obj, long j10, boolean z10) {
        long j11 = (-4) & j10;
        y1 y1Var = f21366d;
        int i10 = y1Var.i(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        y1Var.m(obj, j11, ((z10 ? 1 : 0) << i11) | ((~(SetSpanOperation.SPAN_MAX_PRIORITY << i11)) & i10));
    }

    static /* synthetic */ void j(Object obj, long j10, boolean z10) {
        long j11 = (-4) & j10;
        y1 y1Var = f21366d;
        int i10 = (((int) j10) & 3) << 3;
        y1Var.m(obj, j11, ((z10 ? 1 : 0) << i10) | ((~(SetSpanOperation.SPAN_MAX_PRIORITY << i10)) & y1Var.i(obj, j11)));
    }

    static void k(Object obj, long j10, boolean z10) {
        f21366d.c(obj, j10, z10);
    }

    static void l(Object obj, long j10, double d10) {
        f21366d.d(obj, j10, d10);
    }

    static void m(Object obj, long j10, float f10) {
        f21366d.e(obj, j10, f10);
    }

    static void n(Object obj, long j10, int i10) {
        f21366d.m(obj, j10, i10);
    }

    static void o(Object obj, long j10, long j11) {
        f21366d.n(obj, j10, j11);
    }

    static void p(Object obj, long j10, Object obj2) {
        f21366d.o(obj, j10, obj2);
    }

    static /* bridge */ /* synthetic */ boolean q(Object obj, long j10) {
        return ((byte) ((f21366d.i(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & SetSpanOperation.SPAN_MAX_PRIORITY)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean r(Object obj, long j10) {
        return ((byte) ((f21366d.i(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & SetSpanOperation.SPAN_MAX_PRIORITY)) != 0;
    }

    static boolean s(Class cls) {
        int i10 = AbstractC1545c0.f21205a;
        try {
            Class cls2 = f21364b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static boolean t(Object obj, long j10) {
        return f21366d.f(obj, j10);
    }

    static boolean u() {
        return f21368f;
    }

    static boolean v() {
        return f21367e;
    }

    private static int w(Class cls) {
        if (f21368f) {
            return f21366d.g(cls);
        }
        return -1;
    }

    private static int x(Class cls) {
        if (f21368f) {
            return f21366d.h(cls);
        }
        return -1;
    }

    private static Field y() {
        int i10 = AbstractC1545c0.f21205a;
        Field fieldZ = z(Buffer.class, "effectiveDirectAddress");
        if (fieldZ != null) {
            return fieldZ;
        }
        Field fieldZ2 = z(Buffer.class, SentryLockReason.JsonKeys.ADDRESS);
        if (fieldZ2 == null || fieldZ2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZ2;
    }

    private static Field z(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
