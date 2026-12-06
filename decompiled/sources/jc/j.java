package jc;

import ic.E;
import kc.B;
import kc.Z;
import kc.a0;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.N;
import p293vb.C2330h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p097gc.e f30604a = E.a("kotlinx.serialization.json.JsonUnquotedLiteral", p083fc.a.z(N.f30998a));

    public static final y a(Boolean bool) {
        return bool == null ? t.INSTANCE : new p(bool, false, null, 4, null);
    }

    public static final y b(Number number) {
        return number == null ? t.INSTANCE : new p(number, false, null, 4, null);
    }

    public static final y c(String str) {
        return str == null ? t.INSTANCE : new p(str, true, null, 4, null);
    }

    private static final Void d(i iVar, String str) {
        throw new IllegalArgumentException("Element " + K.b(iVar.getClass()) + " is not a " + str);
    }

    public static final Boolean e(y yVar) {
        kotlin.jvm.internal.q.g(yVar, "<this>");
        return a0.d(yVar.b());
    }

    public static final String f(y yVar) {
        kotlin.jvm.internal.q.g(yVar, "<this>");
        if (yVar instanceof t) {
            return null;
        }
        return yVar.b();
    }

    public static final double g(y yVar) {
        kotlin.jvm.internal.q.g(yVar, "<this>");
        return Double.parseDouble(yVar.b());
    }

    public static final Double h(y yVar) {
        kotlin.jvm.internal.q.g(yVar, "<this>");
        return Rb.m.i(yVar.b());
    }

    public static final float i(y yVar) {
        kotlin.jvm.internal.q.g(yVar, "<this>");
        return Float.parseFloat(yVar.b());
    }

    public static final Float j(y yVar) {
        kotlin.jvm.internal.q.g(yVar, "<this>");
        return Rb.m.j(yVar.b());
    }

    public static final int k(y yVar) {
        kotlin.jvm.internal.q.g(yVar, "<this>");
        try {
            long jM = new Z(yVar.b()).m();
            if (-2147483648L <= jM && jM <= 2147483647L) {
                return (int) jM;
            }
            throw new NumberFormatException(yVar.b() + " is not an Int");
        } catch (B e10) {
            throw new NumberFormatException(e10.getMessage());
        }
    }

    public static final Integer l(y yVar) {
        Long lValueOf;
        kotlin.jvm.internal.q.g(yVar, "<this>");
        try {
            lValueOf = Long.valueOf(new Z(yVar.b()).m());
        } catch (B unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
                return Integer.valueOf((int) jLongValue);
            }
        }
        return null;
    }

    public static final c m(i iVar) {
        kotlin.jvm.internal.q.g(iVar, "<this>");
        c cVar = iVar instanceof c ? (c) iVar : null;
        if (cVar != null) {
            return cVar;
        }
        d(iVar, "JsonArray");
        throw new C2330h();
    }

    public static final v n(i iVar) {
        kotlin.jvm.internal.q.g(iVar, "<this>");
        v vVar = iVar instanceof v ? (v) iVar : null;
        if (vVar != null) {
            return vVar;
        }
        d(iVar, "JsonObject");
        throw new C2330h();
    }

    public static final y o(i iVar) {
        kotlin.jvm.internal.q.g(iVar, "<this>");
        y yVar = iVar instanceof y ? (y) iVar : null;
        if (yVar != null) {
            return yVar;
        }
        d(iVar, "JsonPrimitive");
        throw new C2330h();
    }

    public static final p097gc.e p() {
        return f30604a;
    }

    public static final long q(y yVar) {
        kotlin.jvm.internal.q.g(yVar, "<this>");
        try {
            return new Z(yVar.b()).m();
        } catch (B e10) {
            throw new NumberFormatException(e10.getMessage());
        }
    }

    public static final Long r(y yVar) {
        kotlin.jvm.internal.q.g(yVar, "<this>");
        try {
            return Long.valueOf(new Z(yVar.b()).m());
        } catch (B unused) {
            return null;
        }
    }
}
