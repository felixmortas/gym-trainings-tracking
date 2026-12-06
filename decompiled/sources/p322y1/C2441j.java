package p322y1;

import android.util.SparseArray;
import com.google.common.collect.AbstractC1768x;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import io.sentry.SentryLockReason;
import java.util.ArrayList;
import java.util.List;
import p152l0.C2212t;
import p191o0.AbstractC2244e;
import p191o0.B;

/* JADX INFO: renamed from: y1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2441j implements K.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f38597b;

    public C2441j(int i10) {
        this(i10, AbstractC1768x.w());
    }

    private F c(K.b bVar) {
        return new F(e(bVar));
    }

    private M d(K.b bVar) {
        return new M(e(bVar));
    }

    private List e(K.b bVar) {
        String str;
        int i10;
        if (f(32)) {
            return this.f38597b;
        }
        B b10 = new B(bVar.f38517e);
        List arrayList = this.f38597b;
        while (b10.a() > 0) {
            int iH = b10.H();
            int iF = b10.f() + b10.H();
            if (iH == 134) {
                arrayList = new ArrayList();
                int iH2 = b10.H() & 31;
                for (int i11 = 0; i11 < iH2; i11++) {
                    String strE = b10.E(3);
                    int iH3 = b10.H();
                    boolean z10 = (iH3 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0;
                    if (z10) {
                        i10 = iH3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte bH = (byte) b10.H();
                    b10.V(1);
                    arrayList.add(new C2212t.b().o0(str).e0(strE).L(i10).b0(z10 ? AbstractC2244e.b((bH & 64) != 0) : null).K());
                }
            }
            b10.U(iF);
        }
        return arrayList;
    }

    private boolean f(int i10) {
        return (i10 & this.f38596a) != 0;
    }

    @Override // y1.K.c
    public SparseArray a() {
        return new SparseArray();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0057  */
    @Override // y1.K.c
    public K b(int i10, K.b bVar) {
        if (i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                return new y(new t(bVar.f38514b, bVar.a()));
            }
            if (i10 == 21) {
                return new y(new r());
            }
            if (i10 == 27) {
                if (f(4)) {
                    return null;
                }
                return new y(new p(c(bVar), f(1), f(8)));
            }
            if (i10 == 36) {
                return new y(new q(c(bVar)));
            }
            if (i10 == 45) {
                return new y(new u());
            }
            if (i10 == 89) {
                return new y(new C2443l(bVar.f38516d));
            }
            if (i10 == 172) {
                return new y(new C2437f(bVar.f38514b, bVar.a()));
            }
            if (i10 == 257) {
                return new E(new x("application/vnd.dvb.ait"));
            }
            if (i10 != 138) {
                if (i10 == 139) {
                    return new y(new C2442k(bVar.f38514b, bVar.a(), 5408));
                }
                switch (i10) {
                    case SentryLockReason.ANY /* 15 */:
                        if (f(2)) {
                            return null;
                        }
                        return new y(new C2440i(false, bVar.f38514b, bVar.a()));
                    case 16:
                        return new y(new o(d(bVar)));
                    case 17:
                        if (f(2)) {
                            return null;
                        }
                        return new y(new s(bVar.f38514b, bVar.a()));
                    default:
                        switch (i10) {
                            case CipherStorageKeystoreAesGcm.IV.TAG_LENGTH /* 128 */:
                                break;
                            case 129:
                                return new y(new C2434c(bVar.f38514b, bVar.a()));
                            case 130:
                                if (!f(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i10) {
                                    case 134:
                                        if (f(16)) {
                                            return null;
                                        }
                                        return new E(new x("application/x-scte35"));
                                    case 135:
                                        return new y(new C2434c(bVar.f38514b, bVar.a()));
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new y(new C2442k(bVar.f38514b, bVar.a(), 4096));
        }
        return new y(new n(d(bVar)));
    }

    public C2441j(int i10, List list) {
        this.f38596a = i10;
        this.f38597b = list;
    }
}
