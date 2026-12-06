package L3;

import android.content.Context;
import java.util.Set;
import p089g4.C2015t;
import p089g4.x;
import p285v3.n;

/* JADX INFO: loaded from: classes.dex */
public class g implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2015t f4510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f4511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f4512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f4513e;

    public g(Context context, b bVar) {
        this(context, x.l(), bVar);
    }

    @Override // p285v3.n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f get() {
        return new f(this.f4509a, this.f4511c, this.f4510b, this.f4512d, this.f4513e).K(null);
    }

    public g(Context context, x xVar, b bVar) {
        this(context, xVar, null, null, bVar);
    }

    public g(Context context, x xVar, Set set, Set set2, b bVar) {
        this.f4509a = context;
        C2015t c2015tJ = xVar.j();
        this.f4510b = c2015tJ;
        if (bVar != null && bVar.d() != null) {
            this.f4511c = bVar.d();
        } else {
            this.f4511c = new h();
        }
        this.f4511c.a(context.getResources(), O3.a.b(), xVar.b(context), p259t3.f.v(), c2015tJ.q(), bVar != null ? bVar.a() : null, bVar != null ? bVar.b() : null);
        this.f4512d = set;
        this.f4513e = set2;
        if (bVar != null) {
            bVar.c();
        }
    }
}
