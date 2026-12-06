package p145k6;

import Q5.a;
import Q5.f;
import S5.AbstractC0905q;
import p105h6.C;
import p105h6.m;
import p105h6.t;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f30809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f30810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f30811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f30812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a.g f30813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a.AbstractC0132a f30814f;

    static {
        a.g gVar = new a.g();
        f30813e = gVar;
        l lVar = new l();
        f30814f = lVar;
        f30809a = new a("LocationServices.API", lVar, gVar);
        f30810b = new C();
        f30811c = new p105h6.d();
        f30812d = new t();
    }

    public static m a(f fVar) {
        AbstractC0905q.b(fVar != null, "GoogleApiClient parameter is required.");
        m mVar = (m) fVar.h(f30813e);
        AbstractC0905q.o(mVar != null, "GoogleApiClient is not configured to use the LocationServices.API Api. Pass thisinto GoogleApiClient.Builder#addApi() to use this feature.");
        return mVar;
    }
}
