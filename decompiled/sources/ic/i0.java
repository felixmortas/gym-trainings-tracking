package ic;

import Rb.AbstractC0864a;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C2181c;
import kotlin.jvm.internal.C2182d;
import kotlin.jvm.internal.C2184f;
import kotlin.jvm.internal.C2188j;
import kotlin.jvm.internal.C2189k;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f29726a = p306wb.L.k(p293vb.w.a(kotlin.jvm.internal.K.b(String.class), p083fc.a.z(kotlin.jvm.internal.N.f30998a)), p293vb.w.a(kotlin.jvm.internal.K.b(Character.TYPE), p083fc.a.t(C2184f.f31004a)), p293vb.w.a(kotlin.jvm.internal.K.b(char[].class), p083fc.a.c()), p293vb.w.a(kotlin.jvm.internal.K.b(Double.TYPE), p083fc.a.u(C2188j.f31013a)), p293vb.w.a(kotlin.jvm.internal.K.b(double[].class), p083fc.a.d()), p293vb.w.a(kotlin.jvm.internal.K.b(Float.TYPE), p083fc.a.v(C2189k.f31014a)), p293vb.w.a(kotlin.jvm.internal.K.b(float[].class), p083fc.a.e()), p293vb.w.a(kotlin.jvm.internal.K.b(Long.TYPE), p083fc.a.x(kotlin.jvm.internal.s.f31016a)), p293vb.w.a(kotlin.jvm.internal.K.b(long[].class), p083fc.a.h()), p293vb.w.a(kotlin.jvm.internal.K.b(p293vb.B.class), p083fc.a.C(p293vb.B.f36848b)), p293vb.w.a(kotlin.jvm.internal.K.b(p293vb.C.class), p083fc.a.n()), p293vb.w.a(kotlin.jvm.internal.K.b(Integer.TYPE), p083fc.a.w(kotlin.jvm.internal.p.f31015a)), p293vb.w.a(kotlin.jvm.internal.K.b(int[].class), p083fc.a.f()), p293vb.w.a(kotlin.jvm.internal.K.b(p293vb.z.class), p083fc.a.B(p293vb.z.f36903b)), p293vb.w.a(kotlin.jvm.internal.K.b(p293vb.A.class), p083fc.a.m()), p293vb.w.a(kotlin.jvm.internal.K.b(Short.TYPE), p083fc.a.y(kotlin.jvm.internal.M.f30997a)), p293vb.w.a(kotlin.jvm.internal.K.b(short[].class), p083fc.a.k()), p293vb.w.a(kotlin.jvm.internal.K.b(p293vb.E.class), p083fc.a.D(p293vb.E.f36854b)), p293vb.w.a(kotlin.jvm.internal.K.b(p293vb.F.class), p083fc.a.o()), p293vb.w.a(kotlin.jvm.internal.K.b(Byte.TYPE), p083fc.a.s(C2182d.f31002a)), p293vb.w.a(kotlin.jvm.internal.K.b(byte[].class), p083fc.a.b()), p293vb.w.a(kotlin.jvm.internal.K.b(p293vb.x.class), p083fc.a.A(p293vb.x.f36898b)), p293vb.w.a(kotlin.jvm.internal.K.b(p293vb.y.class), p083fc.a.l()), p293vb.w.a(kotlin.jvm.internal.K.b(Boolean.TYPE), p083fc.a.r(C2181c.f31001a)), p293vb.w.a(kotlin.jvm.internal.K.b(boolean[].class), p083fc.a.a()), p293vb.w.a(kotlin.jvm.internal.K.b(p293vb.H.class), p083fc.a.E(p293vb.H.f36859a)), p293vb.w.a(kotlin.jvm.internal.K.b(Void.class), p083fc.a.j()), p293vb.w.a(kotlin.jvm.internal.K.b(Sb.a.class), p083fc.a.q(Sb.a.f7295b)));

    public static final p097gc.e a(String serialName, p097gc.d kind) {
        kotlin.jvm.internal.q.g(serialName, "serialName");
        kotlin.jvm.internal.q.g(kind, "kind");
        c(serialName);
        return new h0(serialName, kind);
    }

    private static final String b(String str) {
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        char cCharAt = str.charAt(0);
        sb2.append((Object) (Character.isLowerCase(cCharAt) ? AbstractC0864a.f(cCharAt) : String.valueOf(cCharAt)));
        String strSubstring = str.substring(1);
        kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    private static final void c(String str) {
        Iterator it = f29726a.keySet().iterator();
        while (it.hasNext()) {
            String strD = ((Pb.c) it.next()).d();
            kotlin.jvm.internal.q.d(strD);
            String strB = b(strD);
            if (Rb.m.x(str, "kotlin." + strB, true) || Rb.m.x(str, strB, true)) {
                throw new IllegalArgumentException(Rb.m.f("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + str + " there already exist " + b(strB) + "Serializer.\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
    }
}
