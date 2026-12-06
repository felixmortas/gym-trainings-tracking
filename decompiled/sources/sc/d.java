package sc;

import java.io.IOException;
import java.net.Socket;
import java.util.List;
import kotlin.jvm.internal.q;
import nc.C2231a;
import nc.F;
import nc.r;
import nc.u;
import nc.z;
import p293vb.H;
import vc.n;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f35735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2231a f35736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f35737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f35738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j.b f35739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j f35740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f35741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f35742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f35743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private F f35744j;

    public d(g connectionPool, C2231a address, e call, r eventListener) {
        q.g(connectionPool, "connectionPool");
        q.g(address, "address");
        q.g(call, "call");
        q.g(eventListener, "eventListener");
        this.f35735a = connectionPool;
        this.f35736b = address;
        this.f35737c = call;
        this.f35738d = eventListener;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x012c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0146  */
    /* JADX WARN: Code duplicated, block: B:76:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final f b(int i10, int i11, int i12, int i13, boolean z10) throws IOException {
        List listA;
        f fVar;
        Socket socketW;
        if (this.f35737c.f0()) {
            throw new IOException("Canceled");
        }
        f fVarM = this.f35737c.m();
        if (fVarM != null) {
            synchronized (fVarM) {
                try {
                    socketW = (fVarM.p() || !g(fVarM.A().a().l())) ? this.f35737c.w() : null;
                    H h10 = H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f35737c.m() != null) {
                if (socketW == null) {
                    return fVarM;
                }
                throw new IllegalStateException("Check failed.");
            }
            if (socketW != null) {
                oc.e.n(socketW);
            }
            this.f35738d.l(this.f35737c, fVarM);
        }
        this.f35741g = 0;
        this.f35742h = 0;
        this.f35743i = 0;
        if (this.f35735a.a(this.f35736b, this.f35737c, null, false)) {
            f fVarM2 = this.f35737c.m();
            q.d(fVarM2);
            this.f35738d.k(this.f35737c, fVarM2);
            return fVarM2;
        }
        F fC = this.f35744j;
        try {
            if (fC == null) {
                j.b bVar = this.f35739e;
                if (bVar != null) {
                    q.d(bVar);
                    if (bVar.b()) {
                        j.b bVar2 = this.f35739e;
                        q.d(bVar2);
                        fC = bVar2.c();
                    }
                    fVar = new f(this.f35735a, fC);
                    this.f35737c.y(fVar);
                    fVar.f(i10, i11, i12, i13, z10, this.f35737c, this.f35738d);
                    this.f35737c.y(null);
                    this.f35737c.l().u().a(fVar.A());
                    if (this.f35735a.a(this.f35736b, this.f35737c, listA, true)) {
                        f fVarM3 = this.f35737c.m();
                        q.d(fVarM3);
                        this.f35744j = fC;
                        oc.e.n(fVar.E());
                        this.f35738d.k(this.f35737c, fVarM3);
                        return fVarM3;
                    }
                    synchronized (fVar) {
                        this.f35735a.f(fVar);
                        this.f35737c.c(fVar);
                        H h11 = H.f36859a;
                    }
                    this.f35738d.k(this.f35737c, fVar);
                    return fVar;
                }
                j jVar = this.f35740f;
                if (jVar == null) {
                    jVar = new j(this.f35736b, this.f35737c.l().u(), this.f35737c, this.f35738d);
                    this.f35740f = jVar;
                }
                j.b bVarC = jVar.c();
                this.f35739e = bVarC;
                listA = bVarC.a();
                if (this.f35737c.f0()) {
                    throw new IOException("Canceled");
                }
                if (this.f35735a.a(this.f35736b, this.f35737c, listA, false)) {
                    f fVarM4 = this.f35737c.m();
                    q.d(fVarM4);
                    this.f35738d.k(this.f35737c, fVarM4);
                    return fVarM4;
                }
                fC = bVarC.c();
                fVar = new f(this.f35735a, fC);
                this.f35737c.y(fVar);
                fVar.f(i10, i11, i12, i13, z10, this.f35737c, this.f35738d);
                this.f35737c.y(null);
                this.f35737c.l().u().a(fVar.A());
                if (this.f35735a.a(this.f35736b, this.f35737c, listA, true)) {
                    f fVarM5 = this.f35737c.m();
                    q.d(fVarM5);
                    this.f35744j = fC;
                    oc.e.n(fVar.E());
                    this.f35738d.k(this.f35737c, fVarM5);
                    return fVarM5;
                }
                synchronized (fVar) {
                    this.f35735a.f(fVar);
                    this.f35737c.c(fVar);
                    H h12 = H.f36859a;
                    this.f35738d.k(this.f35737c, fVar);
                    return fVar;
                }
            }
            q.d(fC);
            this.f35744j = null;
            fVar.f(i10, i11, i12, i13, z10, this.f35737c, this.f35738d);
            this.f35737c.y(null);
            this.f35737c.l().u().a(fVar.A());
            if (this.f35735a.a(this.f35736b, this.f35737c, listA, true)) {
                f fVarM6 = this.f35737c.m();
                q.d(fVarM6);
                this.f35744j = fC;
                oc.e.n(fVar.E());
                this.f35738d.k(this.f35737c, fVarM6);
                return fVarM6;
            }
            synchronized (fVar) {
                this.f35735a.f(fVar);
                this.f35737c.c(fVar);
                H h13 = H.f36859a;
                this.f35738d.k(this.f35737c, fVar);
                return fVar;
            }
        } catch (Throwable th2) {
            this.f35737c.y(null);
            throw th2;
        }
        listA = null;
        fVar = new f(this.f35735a, fC);
        this.f35737c.y(fVar);
    }

    private final f c(int i10, int i11, int i12, int i13, boolean z10, boolean z11) throws IOException {
        while (true) {
            f fVarB = b(i10, i11, i12, i13, z10);
            boolean z12 = z10;
            int i14 = i13;
            int i15 = i12;
            int i16 = i11;
            int i17 = i10;
            if (fVarB.u(z11)) {
                return fVarB;
            }
            fVarB.z();
            if (this.f35744j == null) {
                j.b bVar = this.f35739e;
                if (bVar != null ? bVar.b() : true) {
                    continue;
                } else {
                    j jVar = this.f35740f;
                    if (!(jVar != null ? jVar.a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
            i10 = i17;
            i11 = i16;
            i12 = i15;
            i13 = i14;
            z10 = z12;
        }
    }

    private final F f() {
        f fVarM;
        if (this.f35741g > 1 || this.f35742h > 1 || this.f35743i > 0 || (fVarM = this.f35737c.m()) == null) {
            return null;
        }
        synchronized (fVarM) {
            if (fVarM.q() != 0) {
                return null;
            }
            if (oc.e.j(fVarM.A().a().l(), this.f35736b.l())) {
                return fVarM.A();
            }
            return null;
        }
    }

    public final tc.d a(z client, tc.g chain) {
        q.g(client, "client");
        q.g(chain, "chain");
        try {
            try {
                return c(chain.e(), chain.g(), chain.j(), client.B(), client.H(), !q.b(chain.h().h(), "GET")).w(client, chain);
            } catch (IOException e10) {
                e = e10;
                IOException iOException = e;
                h(iOException);
                throw new i(iOException);
            } catch (i e11) {
                e = e11;
                i iVar = e;
                h(iVar.c());
                throw iVar;
            }
        } catch (IOException e12) {
            e = e12;
        } catch (i e13) {
            e = e13;
        }
    }

    public final C2231a d() {
        return this.f35736b;
    }

    public final boolean e() {
        j jVar;
        if (this.f35741g == 0 && this.f35742h == 0 && this.f35743i == 0) {
            return false;
        }
        if (this.f35744j != null) {
            return true;
        }
        F f10 = f();
        if (f10 != null) {
            this.f35744j = f10;
            return true;
        }
        j.b bVar = this.f35739e;
        if ((bVar == null || !bVar.b()) && (jVar = this.f35740f) != null) {
            return jVar.a();
        }
        return true;
    }

    public final boolean g(u url) {
        q.g(url, "url");
        u uVarL = this.f35736b.l();
        return url.n() == uVarL.n() && q.b(url.i(), uVarL.i());
    }

    public final void h(IOException e10) {
        q.g(e10, "e");
        this.f35744j = null;
        if ((e10 instanceof n) && ((n) e10).f37105a == vc.b.REFUSED_STREAM) {
            this.f35741g++;
        } else if (e10 instanceof vc.a) {
            this.f35742h++;
        } else {
            this.f35743i++;
        }
    }
}
