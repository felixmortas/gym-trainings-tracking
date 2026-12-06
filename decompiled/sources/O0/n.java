package O0;

import J0.C0807y;
import android.net.Uri;
import java.io.InputStream;
import java.util.Map;
import p191o0.AbstractC2240a;
import p191o0.N;
import p230r0.A;

/* JADX INFO: loaded from: classes.dex */
public final class n implements l.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p230r0.k f5358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A f5360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f5361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Object f5362f;

    public interface a {
        Object a(Uri uri, InputStream inputStream);
    }

    public n(p230r0.g gVar, Uri uri, int i10, a aVar) {
        this(gVar, new r0.k.b().i(uri).b(1).a(), i10, aVar);
    }

    public static Object f(p230r0.g gVar, a aVar, Uri uri, int i10) {
        n nVar = new n(gVar, uri, i10, aVar);
        nVar.load();
        return AbstractC2240a.e(nVar.d());
    }

    public long a() {
        return this.f5360d.o();
    }

    public Map c() {
        return this.f5360d.q();
    }

    public final Object d() {
        return this.f5362f;
    }

    public Uri e() {
        return this.f5360d.p();
    }

    @Override // O0.l.e
    public final void load() {
        this.f5360d.r();
        p230r0.i iVar = new p230r0.i(this.f5360d, this.f5358b);
        try {
            iVar.b();
            this.f5362f = this.f5361e.a((Uri) AbstractC2240a.e(this.f5360d.l()), iVar);
        } finally {
            N.m(iVar);
        }
    }

    public n(p230r0.g gVar, p230r0.k kVar, int i10, a aVar) {
        this.f5360d = new A(gVar);
        this.f5358b = kVar;
        this.f5359c = i10;
        this.f5361e = aVar;
        this.f5357a = C0807y.a();
    }

    @Override // O0.l.e
    public final void b() {
    }
}
