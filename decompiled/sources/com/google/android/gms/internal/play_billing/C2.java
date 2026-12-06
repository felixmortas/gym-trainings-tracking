package com.google.android.gms.internal.play_billing;

import com.facebook.react.views.text.internal.span.SetSpanOperation;
import io.sentry.SentryLockReason;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
abstract class C2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f21379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f21380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f21381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final B2 f21382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f21383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f21384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final long f21385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final boolean f21386h;

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    static {
        boolean z10;
        boolean z11;
        B2 b10;
        Unsafe unsafeL = l();
        f21379a = unsafeL;
        int i10 = AbstractC1621c1.f21687a;
        f21380b = Memory.class;
        Class cls = Long.TYPE;
        boolean zA = A(cls);
        f21381c = zA;
        Class cls2 = Integer.TYPE;
        boolean zA2 = A(cls2);
        B2 c1732z2 = null;
        if (unsafeL != null) {
            if (zA) {
                c1732z2 = new A2(unsafeL);
            } else if (zA2) {
                c1732z2 = new C1732z2(unsafeL);
            }
        }
        f21382d = c1732z2;
        if (c1732z2 == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls3 = c1732z2.f21373a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (b() == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } catch (Throwable th) {
                m(th);
            }
        }
        f21383e = z10;
        B2 b11 = f21382d;
        if (b11 == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls4 = b11.f21373a.getClass();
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
                m(th2);
                z11 = false;
            }
        }
        f21384f = z11;
        f21385g = E(byte[].class);
        E(boolean[].class);
        a(boolean[].class);
        E(int[].class);
        a(int[].class);
        E(long[].class);
        a(long[].class);
        E(float[].class);
        a(float[].class);
        E(double[].class);
        a(double[].class);
        E(Object[].class);
        a(Object[].class);
        Field fieldB = b();
        if (fieldB != null && (b10 = f21382d) != null) {
            b10.f21373a.objectFieldOffset(fieldB);
        }
        f21386h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    static boolean A(Class cls) {
        int i10 = AbstractC1621c1.f21687a;
        try {
            Class cls2 = f21380b;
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

    static boolean B(Object obj, long j10) {
        return f21382d.g(obj, j10);
    }

    static boolean C() {
        return f21384f;
    }

    static boolean D() {
        return f21383e;
    }

    private static int E(Class cls) {
        if (f21384f) {
            return f21382d.f21373a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int a(Class cls) {
        if (f21384f) {
            return f21382d.f21373a.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field b() {
        int i10 = AbstractC1621c1.f21687a;
        Field fieldC = c(Buffer.class, "effectiveDirectAddress");
        if (fieldC != null) {
            return fieldC;
        }
        Field fieldC2 = c(Buffer.class, SentryLockReason.JsonKeys.ADDRESS);
        if (fieldC2 == null || fieldC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldC2;
    }

    private static Field c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j10, byte b10) {
        Unsafe unsafe = f21382d.f21373a;
        long j11 = (-4) & j10;
        int i10 = unsafe.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        unsafe.putInt(obj, j11, ((255 & b10) << i11) | (i10 & (~(SetSpanOperation.SPAN_MAX_PRIORITY << i11))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j10, byte b10) {
        Unsafe unsafe = f21382d.f21373a;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        unsafe.putInt(obj, j11, ((255 & b10) << i10) | (unsafe.getInt(obj, j11) & (~(SetSpanOperation.SPAN_MAX_PRIORITY << i10))));
    }

    static double f(Object obj, long j10) {
        return f21382d.a(obj, j10);
    }

    static float g(Object obj, long j10) {
        return f21382d.b(obj, j10);
    }

    static int h(Object obj, long j10) {
        return f21382d.f21373a.getInt(obj, j10);
    }

    static long i(Object obj, long j10) {
        return f21382d.f21373a.getLong(obj, j10);
    }

    static Object j(Class cls) {
        try {
            return f21379a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    static Object k(Object obj, long j10) {
        return f21382d.f21373a.getObject(obj, j10);
    }

    static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C1728y2());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void m(Throwable th) {
        Logger.getLogger(C2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void r(Object obj, long j10, boolean z10) {
        f21382d.c(obj, j10, z10);
    }

    static void s(byte[] bArr, long j10, byte b10) {
        f21382d.d(bArr, f21385g + j10, b10);
    }

    static void t(Object obj, long j10, double d10) {
        f21382d.e(obj, j10, d10);
    }

    static void u(Object obj, long j10, float f10) {
        f21382d.f(obj, j10, f10);
    }

    static void v(Object obj, long j10, int i10) {
        f21382d.f21373a.putInt(obj, j10, i10);
    }

    static void w(Object obj, long j10, long j11) {
        f21382d.f21373a.putLong(obj, j10, j11);
    }

    static void x(Object obj, long j10, Object obj2) {
        f21382d.f21373a.putObject(obj, j10, obj2);
    }

    static /* bridge */ /* synthetic */ boolean y(Object obj, long j10) {
        return ((byte) ((f21382d.f21373a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & SetSpanOperation.SPAN_MAX_PRIORITY)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean z(Object obj, long j10) {
        return ((byte) ((f21382d.f21373a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & SetSpanOperation.SPAN_MAX_PRIORITY)) != 0;
    }
}
