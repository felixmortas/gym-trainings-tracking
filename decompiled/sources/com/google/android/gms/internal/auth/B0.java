package com.google.android.gms.internal.auth;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B0 extends AbstractC1539a0 {
    private static final Map zzb = new ConcurrentHashMap();
    protected C1585p1 zzc = C1585p1.a();

    static B0 b(Class cls) {
        Map map = zzb;
        B0 b10 = (B0) map.get(cls);
        if (b10 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                b10 = (B0) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (b10 != null) {
            return b10;
        }
        B0 b11 = (B0) ((B0) z1.e(cls)).i(6, null, null);
        if (b11 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, b11);
        return b11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r1 != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected static com.google.android.gms.internal.auth.B0 c(com.google.android.gms.internal.auth.B0 r3, byte[] r4) throws com.google.android.gms.internal.auth.G0 {
        /*
            int r0 = r4.length
            com.google.android.gms.internal.auth.u0 r1 = com.google.android.gms.internal.auth.C1598u0.f21348b
            r2 = 0
            com.google.android.gms.internal.auth.B0 r3 = j(r3, r4, r2, r0, r1)
            if (r3 == 0) goto L44
            r4 = 1
            r0 = 0
            java.lang.Object r1 = r3.i(r4, r0, r0)
            java.lang.Byte r1 = (java.lang.Byte) r1
            byte r1 = r1.byteValue()
            if (r1 != r4) goto L19
            goto L44
        L19:
            if (r1 == 0) goto L37
            com.google.android.gms.internal.auth.g1 r1 = com.google.android.gms.internal.auth.C1558g1.a()
            java.lang.Class r2 = r3.getClass()
            com.google.android.gms.internal.auth.j1 r1 = r1.b(r2)
            boolean r1 = r1.g(r3)
            if (r4 == r1) goto L2f
            r4 = r0
            goto L30
        L2f:
            r4 = r3
        L30:
            r2 = 2
            r3.i(r2, r4, r0)
            if (r1 == 0) goto L37
            goto L44
        L37:
            com.google.android.gms.internal.auth.n1 r4 = new com.google.android.gms.internal.auth.n1
            r4.<init>(r3)
            com.google.android.gms.internal.auth.G0 r4 = r4.a()
            r4.e(r3)
            throw r4
        L44:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.B0.c(com.google.android.gms.internal.auth.B0, byte[]):com.google.android.gms.internal.auth.B0");
    }

    protected static D0 e() {
        return C1561h1.c();
    }

    static Object f(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static Object g(Y0 y10, String str, Object[] objArr) {
        return new C1564i1(y10, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", objArr);
    }

    protected static void h(Class cls, B0 b10) {
        zzb.put(cls, b10);
    }

    private static B0 j(B0 b10, byte[] bArr, int i10, int i11, C1598u0 c1598u0) throws G0 {
        B0 b11 = (B0) b10.i(4, null, null);
        try {
            InterfaceC1567j1 interfaceC1567j1B = C1558g1.a().b(b11.getClass());
            interfaceC1567j1B.e(b11, bArr, 0, i11, new C1548d0(c1598u0));
            interfaceC1567j1B.c(b11);
            if (b11.zza == 0) {
                return b11;
            }
            throw new RuntimeException();
        } catch (G0 e10) {
            e10.e(b11);
            throw e10;
        } catch (C1579n1 e11) {
            G0 g0A = e11.a();
            g0A.e(b11);
            throw g0A;
        } catch (IOException e12) {
            if (e12.getCause() instanceof G0) {
                throw ((G0) e12.getCause());
            }
            G0 g10 = new G0(e12);
            g10.e(b11);
            throw g10;
        } catch (IndexOutOfBoundsException unused) {
            G0 g0F = G0.f();
            g0F.e(b11);
            throw g0F;
        }
    }

    @Override // com.google.android.gms.internal.auth.Z0
    public final /* synthetic */ Y0 a() {
        return (B0) i(6, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C1558g1.a().b(getClass()).d(this, (B0) obj);
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iB = C1558g1.a().b(getClass()).b(this);
        this.zza = iB;
        return iB;
    }

    protected abstract Object i(int i10, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.auth.Y0
    public final /* synthetic */ X0 l() {
        A0 a10 = (A0) i(5, null, null);
        a10.e(this);
        return a10;
    }

    public final String toString() {
        return AbstractC1540a1.a(this, super.toString());
    }
}
