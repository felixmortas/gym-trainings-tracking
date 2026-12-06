package com.google.android.gms.internal.play_billing;

import com.facebook.react.uimanager.ViewDefaults;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class J1 extends AbstractC1611a1 {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected C1720w2 zzc = C1720w2.c();

    private static final boolean i(J1 j10, boolean z10) {
        byte bByteValue = ((Byte) j10.j(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zH = C1672m2.a().b(j10.getClass()).h(j10);
        if (z10) {
            j10.j(2, true != zH ? null : j10, null);
        }
        return zH;
    }

    private final int k(InterfaceC1687p2 interfaceC1687p2) {
        return C1672m2.a().b(getClass()).b(this);
    }

    private static J1 l(J1 j10, byte[] bArr, int i10, int i11, C1731z1 c1731z1) throws R1 {
        if (i11 == 0) {
            return j10;
        }
        J1 j1R = j10.r();
        try {
            InterfaceC1687p2 interfaceC1687p2B = C1672m2.a().b(j1R.getClass());
            interfaceC1687p2B.g(j1R, bArr, 0, i11, new C1626d1(c1731z1));
            interfaceC1687p2B.d(j1R);
            return j1R;
        } catch (R1 e10) {
            throw e10;
        } catch (C1711u2 e11) {
            throw e11.a();
        } catch (IOException e12) {
            if (e12.getCause() instanceof R1) {
                throw ((R1) e12.getCause());
            }
            throw new R1(e12);
        } catch (IndexOutOfBoundsException unused) {
            throw new R1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    static J1 q(Class cls) {
        Map map = zzb;
        J1 j10 = (J1) map.get(cls);
        if (j10 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                j10 = (J1) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (j10 != null) {
            return j10;
        }
        J1 j11 = (J1) ((J1) C2.j(cls)).j(6, null, null);
        if (j11 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, j11);
        return j11;
    }

    protected static J1 s(J1 j10, byte[] bArr, C1731z1 c1731z1) throws R1 {
        J1 j1L = l(j10, bArr, 0, bArr.length, c1731z1);
        if (j1L == null || i(j1L, true)) {
            return j1L;
        }
        throw new C1711u2(j1L).a();
    }

    protected static N1 t() {
        return K1.e();
    }

    protected static O1 u() {
        return C1677n2.c();
    }

    static Object v(Method method, Object obj, Object... objArr) {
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

    protected static Object w(InterfaceC1637f2 interfaceC1637f2, String str, Object[] objArr) {
        return new C1682o2(interfaceC1637f2, str, objArr);
    }

    protected static void z(Class cls, J1 j10) {
        j10.y();
        zzb.put(cls, j10);
    }

    final void A(int i10) {
        this.zzd = (this.zzd & androidx.customview.widget.a.INVALID_ID) | ViewDefaults.NUMBER_OF_LINES;
    }

    final boolean B() {
        return (this.zzd & androidx.customview.widget.a.INVALID_ID) != 0;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1642g2
    public final /* synthetic */ InterfaceC1637f2 a() {
        return (J1) j(6, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1637f2
    public final /* synthetic */ InterfaceC1632e2 b() {
        return (H1) j(5, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1637f2
    public final int c() {
        if (B()) {
            int iK = k(null);
            if (iK >= 0) {
                return iK;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iK);
        }
        int i10 = this.zzd & ViewDefaults.NUMBER_OF_LINES;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iK2 = k(null);
        if (iK2 >= 0) {
            this.zzd = (this.zzd & androidx.customview.widget.a.INVALID_ID) | iK2;
            return iK2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iK2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1637f2
    public final void e(AbstractC1715v1 abstractC1715v1) {
        C1672m2.a().b(getClass()).c(this, C1719w1.K(abstractC1715v1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C1672m2.a().b(getClass()).f(this, (J1) obj);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1611a1
    final int g(InterfaceC1687p2 interfaceC1687p2) {
        if (B()) {
            int iB = interfaceC1687p2.b(this);
            if (iB >= 0) {
                return iB;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iB);
        }
        int i10 = this.zzd & ViewDefaults.NUMBER_OF_LINES;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iB2 = interfaceC1687p2.b(this);
        if (iB2 >= 0) {
            this.zzd = (this.zzd & androidx.customview.widget.a.INVALID_ID) | iB2;
            return iB2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iB2);
    }

    public final int hashCode() {
        if (B()) {
            return m();
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iM = m();
        this.zza = iM;
        return iM;
    }

    protected abstract Object j(int i10, Object obj, Object obj2);

    final int m() {
        return C1672m2.a().b(getClass()).a(this);
    }

    public final boolean n() {
        return i(this, true);
    }

    protected final H1 o() {
        return (H1) j(5, null, null);
    }

    public final H1 p() {
        H1 h10 = (H1) j(5, null, null);
        h10.h(this);
        return h10;
    }

    final J1 r() {
        return (J1) j(4, null, null);
    }

    public final String toString() {
        return AbstractC1647h2.a(this, super.toString());
    }

    protected final void x() {
        C1672m2.a().b(getClass()).d(this);
        y();
    }

    final void y() {
        this.zzd &= ViewDefaults.NUMBER_OF_LINES;
    }
}
