package L3;

import android.content.res.Resources;
import java.util.concurrent.Executor;
import p061e4.x;
import p285v3.n;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f4514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O3.a f4515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p143k4.a f4516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Executor f4517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private x f4518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p285v3.f f4519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private n f4520g;

    public void a(Resources resources, O3.a aVar, p143k4.a aVar2, Executor executor, x xVar, p285v3.f fVar, n nVar) {
        this.f4514a = resources;
        this.f4515b = aVar;
        this.f4516c = aVar2;
        this.f4517d = executor;
        this.f4518e = xVar;
        this.f4519f = fVar;
        this.f4520g = nVar;
    }

    protected e b(Resources resources, O3.a aVar, p143k4.a aVar2, Executor executor, x xVar, p285v3.f fVar) {
        return new e(resources, aVar, aVar2, executor, xVar, fVar);
    }

    public e c() {
        e eVarB = b(this.f4514a, this.f4515b, this.f4516c, this.f4517d, this.f4518e, this.f4519f);
        n nVar = this.f4520g;
        if (nVar != null) {
            eVarB.z0(((Boolean) nVar.get()).booleanValue());
        }
        return eVarB;
    }
}
