package tc;

import Cc.C0714e;
import Cc.C0717h;
import Rb.m;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.q;
import nc.C2238h;
import nc.D;
import nc.n;
import nc.t;
import nc.u;
import p306wb.L;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C0717h f36049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C0717h f36050b;

    static {
        C0717h.a aVar = C0717h.f1452d;
        f36049a = aVar.d("\"\\");
        f36050b = aVar.d("\t ,=");
    }

    public static final List a(t tVar, String headerName) {
        q.g(tVar, "<this>");
        q.g(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = tVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (m.x(headerName, tVar.c(i10), true)) {
                try {
                    c(new C0714e().N(tVar.i(i10)), arrayList);
                } catch (EOFException e10) {
                    xc.j.f38346a.g().k("Unable to parse challenge", 5, e10);
                }
            }
        }
        return arrayList;
    }

    public static final boolean b(D d10) {
        q.g(d10, "<this>");
        if (q.b(d10.j0().h(), "HEAD")) {
            return false;
        }
        int iJ = d10.j();
        return (((iJ >= 100 && iJ < 200) || iJ == 204 || iJ == 304) && oc.e.v(d10) == -1 && !m.x("chunked", D.V(d10, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc A[EDGE_INSN: B:59:0x00bc->B:48:0x00bc BREAK  A[LOOP:2: B:22:0x0073->B:47:0x00ba], SYNTHETIC] */
    private static final void c(C0714e c0714e, List list) throws EOFException {
        String strE;
        while (true) {
            String strE2 = null;
            while (true) {
                if (strE2 == null) {
                    g(c0714e);
                    strE2 = e(c0714e);
                    if (strE2 == null) {
                        return;
                    }
                }
                boolean zG = g(c0714e);
                String strE3 = e(c0714e);
                if (strE3 == null) {
                    if (c0714e.F0()) {
                        list.add(new C2238h(strE2, L.h()));
                        return;
                    }
                    return;
                }
                int iL = oc.e.L(c0714e, (byte) 61);
                boolean zG2 = g(c0714e);
                if (zG || !(zG2 || c0714e.F0())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iL2 = iL + oc.e.L(c0714e, (byte) 61);
                    while (true) {
                        if (strE3 != null) {
                            if (iL2 != 0) {
                                break;
                                break;
                            }
                            if (iL2 <= 1) {
                                return;
                            }
                            if (h(c0714e, (byte) 34)) {
                                strE = d(c0714e);
                            } else {
                                strE = e(c0714e);
                            }
                            if (strE != null) {
                                return;
                            }
                            if (g(c0714e)) {
                            }
                            strE3 = null;
                        } else {
                            strE3 = e(c0714e);
                            if (!g(c0714e)) {
                                iL2 = oc.e.L(c0714e, (byte) 61);
                                if (iL2 != 0) {
                                    break;
                                }
                                if (iL2 <= 1 || g(c0714e)) {
                                    return;
                                }
                                if (h(c0714e, (byte) 34)) {
                                    strE = d(c0714e);
                                } else {
                                    strE = e(c0714e);
                                }
                                if (strE != null || ((String) linkedHashMap.put(strE3, strE)) != null) {
                                    return;
                                }
                                if (g(c0714e) && !c0714e.F0()) {
                                    return;
                                } else {
                                    strE3 = null;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    list.add(new C2238h(strE2, linkedHashMap));
                    strE2 = strE3;
                } else {
                    Map mapSingletonMap = Collections.singletonMap(null, strE3 + m.A(com.amazon.a.a.o.b.f.f17905b, iL));
                    q.f(mapSingletonMap, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
                    list.add(new C2238h(strE2, mapSingletonMap));
                }
            }
        }
    }

    private static final String d(C0714e c0714e) throws EOFException {
        if (c0714e.readByte() != 34) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C0714e c0714e2 = new C0714e();
        while (true) {
            long jD1 = c0714e.d1(f36049a);
            if (jD1 == -1) {
                return null;
            }
            if (c0714e.X(jD1) == 34) {
                c0714e2.J0(c0714e, jD1);
                c0714e.readByte();
                return c0714e2.c1();
            }
            if (c0714e.W0() == jD1 + 1) {
                return null;
            }
            c0714e2.J0(c0714e, jD1);
            c0714e.readByte();
            c0714e2.J0(c0714e, 1L);
        }
    }

    private static final String e(C0714e c0714e) {
        long jD1 = c0714e.d1(f36050b);
        if (jD1 == -1) {
            jD1 = c0714e.W0();
        }
        if (jD1 != 0) {
            return c0714e.s0(jD1);
        }
        return null;
    }

    public static final void f(n nVar, u url, t headers) {
        q.g(nVar, "<this>");
        q.g(url, "url");
        q.g(headers, "headers");
        if (nVar == n.f32944b) {
            return;
        }
        List listE = nc.m.f32920j.e(url, headers);
        if (listE.isEmpty()) {
            return;
        }
        nVar.saveFromResponse(url, listE);
    }

    private static final boolean g(C0714e c0714e) throws EOFException {
        boolean z10 = false;
        while (!c0714e.F0()) {
            byte bX = c0714e.X(0L);
            if (bX == 44) {
                c0714e.readByte();
                z10 = true;
            } else {
                if (bX != 32 && bX != 9) {
                    break;
                }
                c0714e.readByte();
            }
        }
        return z10;
    }

    private static final boolean h(C0714e c0714e, byte b10) {
        return !c0714e.F0() && c0714e.X(0L) == b10;
    }
}
