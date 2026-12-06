package p166m1;

import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.google.common.collect.AbstractC1768x;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import p086g1.a;
import p086g1.e;
import p086g1.i;
import p086g1.k;
import p086g1.n;
import p152l0.A;
import p152l0.C2212t;
import p191o0.B;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
abstract class j {
    private static e a(int i10, B b10) {
        int iQ = b10.q();
        if (b10.q() == 1684108385) {
            b10.V(8);
            String strC = b10.C(iQ - 16);
            return new e("und", strC, strC);
        }
        q.h("MetadataUtil", "Failed to parse comment attribute: " + a.a(i10));
        return null;
    }

    private static a b(B b10) {
        String str;
        int iQ = b10.q();
        if (b10.q() != 1684108385) {
            q.h("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iB = a.b(b10.q());
        if (iB == 13) {
            str = "image/jpeg";
        } else {
            str = iB == 14 ? "image/png" : null;
        }
        if (str == null) {
            q.h("MetadataUtil", "Unrecognized cover art flags: " + iB);
            return null;
        }
        b10.V(4);
        int i10 = iQ - 16;
        byte[] bArr = new byte[i10];
        b10.l(bArr, 0, i10);
        return new a(str, null, 3, bArr);
    }

    public static A.b c(B b10) {
        int iF = b10.f() + b10.q();
        int iQ = b10.q();
        int i10 = (iQ >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY;
        try {
            if (i10 == 169 || i10 == 253) {
                int i11 = 16777215 & iQ;
                if (i11 == 6516084) {
                    e eVarA = a(iQ, b10);
                    b10.U(iF);
                    return eVarA;
                }
                if (i11 == 7233901 || i11 == 7631467) {
                    n nVarJ = j(iQ, "TIT2", b10);
                    b10.U(iF);
                    return nVarJ;
                }
                if (i11 == 6516589 || i11 == 7828084) {
                    n nVarJ2 = j(iQ, "TCOM", b10);
                    b10.U(iF);
                    return nVarJ2;
                }
                if (i11 == 6578553) {
                    n nVarJ3 = j(iQ, "TDRC", b10);
                    b10.U(iF);
                    return nVarJ3;
                }
                if (i11 == 4280916) {
                    n nVarJ4 = j(iQ, "TPE1", b10);
                    b10.U(iF);
                    return nVarJ4;
                }
                if (i11 == 7630703) {
                    n nVarJ5 = j(iQ, "TSSE", b10);
                    b10.U(iF);
                    return nVarJ5;
                }
                if (i11 == 6384738) {
                    n nVarJ6 = j(iQ, "TALB", b10);
                    b10.U(iF);
                    return nVarJ6;
                }
                if (i11 == 7108978) {
                    n nVarJ7 = j(iQ, "USLT", b10);
                    b10.U(iF);
                    return nVarJ7;
                }
                if (i11 == 6776174) {
                    n nVarJ8 = j(iQ, "TCON", b10);
                    b10.U(iF);
                    return nVarJ8;
                }
                if (i11 == 6779504) {
                    n nVarJ9 = j(iQ, "TIT1", b10);
                    b10.U(iF);
                    return nVarJ9;
                }
            } else {
                if (iQ == 1735291493) {
                    n nVarI = i(b10);
                    b10.U(iF);
                    return nVarI;
                }
                if (iQ == 1684632427) {
                    n nVarD = d(iQ, "TPOS", b10);
                    b10.U(iF);
                    return nVarD;
                }
                if (iQ == 1953655662) {
                    n nVarD2 = d(iQ, "TRCK", b10);
                    b10.U(iF);
                    return nVarD2;
                }
                if (iQ == 1953329263) {
                    i iVarF = f(iQ, "TBPM", b10, true, false);
                    b10.U(iF);
                    return iVarF;
                }
                if (iQ == 1668311404) {
                    i iVarF2 = f(iQ, "TCMP", b10, true, true);
                    b10.U(iF);
                    return iVarF2;
                }
                if (iQ == 1668249202) {
                    a aVarB = b(b10);
                    b10.U(iF);
                    return aVarB;
                }
                if (iQ == 1631670868) {
                    n nVarJ10 = j(iQ, "TPE2", b10);
                    b10.U(iF);
                    return nVarJ10;
                }
                if (iQ == 1936682605) {
                    n nVarJ11 = j(iQ, "TSOT", b10);
                    b10.U(iF);
                    return nVarJ11;
                }
                if (iQ == 1936679276) {
                    n nVarJ12 = j(iQ, "TSOA", b10);
                    b10.U(iF);
                    return nVarJ12;
                }
                if (iQ == 1936679282) {
                    n nVarJ13 = j(iQ, "TSOP", b10);
                    b10.U(iF);
                    return nVarJ13;
                }
                if (iQ == 1936679265) {
                    n nVarJ14 = j(iQ, "TSO2", b10);
                    b10.U(iF);
                    return nVarJ14;
                }
                if (iQ == 1936679791) {
                    n nVarJ15 = j(iQ, "TSOC", b10);
                    b10.U(iF);
                    return nVarJ15;
                }
                if (iQ == 1920233063) {
                    i iVarF3 = f(iQ, "ITUNESADVISORY", b10, false, false);
                    b10.U(iF);
                    return iVarF3;
                }
                if (iQ == 1885823344) {
                    i iVarF4 = f(iQ, "ITUNESGAPLESS", b10, false, true);
                    b10.U(iF);
                    return iVarF4;
                }
                if (iQ == 1936683886) {
                    n nVarJ16 = j(iQ, "TVSHOWSORT", b10);
                    b10.U(iF);
                    return nVarJ16;
                }
                if (iQ == 1953919848) {
                    n nVarJ17 = j(iQ, "TVSHOW", b10);
                    b10.U(iF);
                    return nVarJ17;
                }
                if (iQ == 757935405) {
                    i iVarG = g(b10, iF);
                    b10.U(iF);
                    return iVarG;
                }
            }
            q.b("MetadataUtil", "Skipped unknown metadata entry: " + a.a(iQ));
            b10.U(iF);
            return null;
        } catch (Throwable th) {
            b10.U(iF);
            throw th;
        }
    }

    private static n d(int i10, String str, B b10) {
        int iQ = b10.q();
        if (b10.q() == 1684108385 && iQ >= 22) {
            b10.V(10);
            int iN = b10.N();
            if (iN > 0) {
                String str2 = "" + iN;
                int iN2 = b10.N();
                if (iN2 > 0) {
                    str2 = str2 + "/" + iN2;
                }
                return new n(str, null, AbstractC1768x.x(str2));
            }
        }
        q.h("MetadataUtil", "Failed to parse index/count attribute: " + a.a(i10));
        return null;
    }

    private static int e(B b10) {
        int iQ = b10.q();
        if (b10.q() == 1684108385) {
            b10.V(8);
            int i10 = iQ - 16;
            if (i10 == 1) {
                return b10.H();
            }
            if (i10 == 2) {
                return b10.N();
            }
            if (i10 == 3) {
                return b10.K();
            }
            if (i10 == 4 && (b10.j() & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0) {
                return b10.L();
            }
        }
        q.h("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    private static i f(int i10, String str, B b10, boolean z10, boolean z11) {
        int iE = e(b10);
        if (z11) {
            iE = Math.min(1, iE);
        }
        if (iE >= 0) {
            return z10 ? new n(str, null, AbstractC1768x.x(Integer.toString(iE))) : new e("und", str, Integer.toString(iE));
        }
        q.h("MetadataUtil", "Failed to parse uint8 attribute: " + a.a(i10));
        return null;
    }

    private static i g(B b10, int i10) {
        String strC = null;
        String strC2 = null;
        int i11 = -1;
        int i12 = -1;
        while (b10.f() < i10) {
            int iF = b10.f();
            int iQ = b10.q();
            int iQ2 = b10.q();
            b10.V(4);
            if (iQ2 == 1835360622) {
                strC = b10.C(iQ - 12);
            } else if (iQ2 == 1851878757) {
                strC2 = b10.C(iQ - 12);
            } else {
                if (iQ2 == 1684108385) {
                    i11 = iF;
                    i12 = iQ;
                }
                b10.V(iQ - 12);
            }
        }
        if (strC == null || strC2 == null || i11 == -1) {
            return null;
        }
        b10.U(i11);
        b10.V(16);
        return new k(strC, strC2, b10.C(i12 - 16));
    }

    public static p204p0.a h(B b10, int i10, String str) {
        while (true) {
            int iF = b10.f();
            if (iF >= i10) {
                return null;
            }
            int iQ = b10.q();
            if (b10.q() == 1684108385) {
                int iQ2 = b10.q();
                int iQ3 = b10.q();
                int i11 = iQ - 16;
                byte[] bArr = new byte[i11];
                b10.l(bArr, 0, i11);
                return new p204p0.a(str, bArr, iQ3, iQ2);
            }
            b10.U(iF + iQ);
        }
    }

    private static n i(B b10) {
        String strA = p086g1.j.a(e(b10) - 1);
        if (strA != null) {
            return new n("TCON", null, AbstractC1768x.x(strA));
        }
        q.h("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    private static n j(int i10, String str, B b10) {
        int iQ = b10.q();
        if (b10.q() == 1684108385) {
            b10.V(8);
            return new n(str, null, AbstractC1768x.x(b10.C(iQ - 16)));
        }
        q.h("MetadataUtil", "Failed to parse text attribute: " + a.a(i10));
        return null;
    }

    public static void k(int i10, S0.B b10, C2212t.b bVar) {
        if (i10 == 1 && b10.a()) {
            bVar.V(b10.f6568a).W(b10.f6569b);
        }
    }

    public static void l(int i10, A a10, C2212t.b bVar, A... aArr) {
        A a11 = new A(new A.b[0]);
        if (a10 != null) {
            for (int i11 = 0; i11 < a10.w(); i11++) {
                A.b bVarV = a10.v(i11);
                if (bVarV instanceof p204p0.a) {
                    p204p0.a aVar = (p204p0.a) bVarV;
                    if (!aVar.f33525a.equals("com.android.capture.fps")) {
                        a11 = a11.d(aVar);
                    } else if (i10 == 2) {
                        a11 = a11.d(aVar);
                    }
                }
            }
        }
        for (A a12 : aArr) {
            a11 = a11.j(a12);
        }
        if (a11.w() > 0) {
            bVar.h0(a11);
        }
    }
}
