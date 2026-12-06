package tc;

import com.facebook.react.uimanager.ViewDefaults;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.B;
import nc.C;
import nc.D;
import nc.E;
import nc.F;
import nc.u;
import nc.v;
import nc.z;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f36065b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f36066a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j(z client) {
        q.g(client, "client");
        this.f36066a = client;
    }

    private final B a(D d10, String str) {
        String strV;
        u uVarQ;
        if (!this.f36066a.s() || (strV = D.V(d10, "Location", null, 2, null)) == null || (uVarQ = d10.j0().l().q(strV)) == null) {
            return null;
        }
        if (!q.b(uVarQ.r(), d10.j0().l().r()) && !this.f36066a.t()) {
            return null;
        }
        B.a aVarI = d10.j0().i();
        if (f.b(str)) {
            int iJ = d10.j();
            f fVar = f.f36051a;
            boolean z10 = fVar.d(str) || iJ == 308 || iJ == 307;
            if (!fVar.c(str) || iJ == 308 || iJ == 307) {
                aVarI.g(str, z10 ? d10.j0().a() : null);
            } else {
                aVarI.g("GET", null);
            }
            if (!z10) {
                aVarI.j("Transfer-Encoding");
                aVarI.j("Content-Length");
                aVarI.j("Content-Type");
            }
        }
        if (!oc.e.j(d10.j0().l(), uVarQ)) {
            aVarI.j("Authorization");
        }
        return aVarI.n(uVarQ).b();
    }

    private final B b(D d10, sc.c cVar) throws ProtocolException {
        sc.f fVarH;
        F fA = (cVar == null || (fVarH = cVar.h()) == null) ? null : fVarH.A();
        int iJ = d10.j();
        String strH = d10.j0().h();
        if (iJ != 307 && iJ != 308) {
            if (iJ == 401) {
                return this.f36066a.f().a(fA, d10);
            }
            if (iJ == 421) {
                C cA = d10.j0().a();
                if ((cA != null && cA.isOneShot()) || cVar == null || !cVar.l()) {
                    return null;
                }
                cVar.h().y();
                return d10.j0();
            }
            if (iJ == 503) {
                D dD0 = d10.d0();
                if ((dD0 == null || dD0.j() != 503) && f(d10, ViewDefaults.NUMBER_OF_LINES) == 0) {
                    return d10.j0();
                }
                return null;
            }
            if (iJ == 407) {
                q.d(fA);
                if (fA.b().type() == Proxy.Type.HTTP) {
                    return this.f36066a.E().a(fA, d10);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iJ == 408) {
                if (!this.f36066a.H()) {
                    return null;
                }
                C cA2 = d10.j0().a();
                if (cA2 != null && cA2.isOneShot()) {
                    return null;
                }
                D dD1 = d10.d0();
                if ((dD1 == null || dD1.j() != 408) && f(d10, 0) <= 0) {
                    return d10.j0();
                }
                return null;
            }
            switch (iJ) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        return a(d10, strH);
    }

    private final boolean c(IOException iOException, boolean z10) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return (iOException instanceof SocketTimeoutException) && !z10;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private final boolean d(IOException iOException, sc.e eVar, B b10, boolean z10) {
        if (this.f36066a.H()) {
            return !(z10 && e(iOException, b10)) && c(iOException, z10) && eVar.x();
        }
        return false;
    }

    private final boolean e(IOException iOException, B b10) {
        C cA = b10.a();
        return (cA != null && cA.isOneShot()) || (iOException instanceof FileNotFoundException);
    }

    private final int f(D d10, int i10) {
        String strV = D.V(d10, "Retry-After", null, 2, null);
        if (strV == null) {
            return i10;
        }
        if (!new Rb.j("\\d+").d(strV)) {
            return ViewDefaults.NUMBER_OF_LINES;
        }
        Integer numValueOf = Integer.valueOf(strV);
        q.f(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // nc.v
    public D intercept(v.a chain) {
        D dA;
        q.g(chain, "chain");
        g gVar = (g) chain;
        B bH = gVar.h();
        sc.e eVarD = gVar.d();
        List listK = AbstractC2399p.k();
        int i10 = 0;
        D d10 = null;
        while (true) {
            boolean z10 = true;
            while (true) {
                eVarD.j(bH, z10);
                try {
                    if (eVarD.f0()) {
                        throw new IOException("Canceled");
                    }
                    try {
                        dA = gVar.a(bH);
                    } catch (IOException e10) {
                        if (!d(e10, eVarD, bH, !(e10 instanceof vc.a))) {
                            throw oc.e.b0(e10, listK);
                        }
                        listK = AbstractC2399p.r0(listK, e10);
                        eVarD.k(true);
                        z10 = false;
                    } catch (sc.i e11) {
                        if (!d(e11.c(), eVarD, bH, false)) {
                            throw oc.e.b0(e11.b(), listK);
                        }
                        listK = AbstractC2399p.r0(listK, e11.b());
                        eVarD.k(true);
                        z10 = false;
                    }
                    eVarD.k(true);
                    z10 = false;
                } catch (Throwable th) {
                    eVarD.k(true);
                    throw th;
                }
            }
            if (d10 != null) {
                dA = dA.b0().o(d10.b0().b(null).c()).c();
            }
            d10 = dA;
            sc.c cVarP = eVarD.p();
            B b10 = b(d10, cVarP);
            if (b10 == null) {
                if (cVarP != null && cVarP.m()) {
                    eVarD.z();
                }
                eVarD.k(false);
                return d10;
            }
            C cA = b10.a();
            if (cA != null && cA.isOneShot()) {
                eVarD.k(false);
                return d10;
            }
            E eA = d10.a();
            if (eA != null) {
                oc.e.m(eA);
            }
            i10++;
            if (i10 > 20) {
                throw new ProtocolException("Too many follow-up requests: " + i10);
            }
            eVarD.k(true);
            bH = b10;
        }
    }
}
