package L3;

import android.content.Context;
import java.util.Set;
import p061e4.k;
import p089g4.C2015t;

/* JADX INFO: loaded from: classes.dex */
public class f extends P3.b {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C2015t f4505t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final h f4506u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private p285v3.f f4507v;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4508a;

        static {
            int[] iArr = new int[P3.b.c.values().length];
            f4508a = iArr;
            try {
                iArr[P3.b.c.FULL_FETCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4508a[P3.b.c.DISK_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4508a[P3.b.c.BITMAP_MEMORY_CACHE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public f(Context context, h hVar, C2015t c2015t, Set set, Set set2) {
        super(context, set, set2);
        this.f4505t = c2015t;
        this.f4506u = hVar;
    }

    public static com.facebook.imagepipeline.request.b.c F(P3.b.c cVar) {
        int i10 = a.f4508a[cVar.ordinal()];
        if (i10 == 1) {
            return com.facebook.imagepipeline.request.b.c.FULL_FETCH;
        }
        if (i10 == 2) {
            return com.facebook.imagepipeline.request.b.c.DISK_CACHE;
        }
        if (i10 == 3) {
            return com.facebook.imagepipeline.request.b.c.BITMAP_MEMORY_CACHE;
        }
        throw new RuntimeException("Cache level" + cVar + "is not supported. ");
    }

    private p194o3.d G() {
        com.facebook.imagepipeline.request.b bVar = (com.facebook.imagepipeline.request.b) l();
        k kVarR = this.f4505t.r();
        if (kVarR == null || bVar == null) {
            return null;
        }
        return bVar.getPostprocessor() != null ? kVarR.c(bVar, d()) : kVarR.a(bVar, d());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P3.b
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public F3.c g(U3.a aVar, String str, com.facebook.imagepipeline.request.b bVar, Object obj, P3.b.c cVar) {
        return this.f4505t.m(bVar, obj, F(cVar), I(aVar), str);
    }

    protected p169m4.e I(U3.a aVar) {
        if (aVar instanceof e) {
            return ((e) aVar).o0();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // P3.b
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public e v() {
        if (p221q4.b.d()) {
            p221q4.b.a("PipelineDraweeControllerBuilder#obtainController");
        }
        try {
            U3.a aVarN = n();
            String strC = P3.b.c();
            e eVarC = aVarN instanceof e ? (e) aVarN : this.f4506u.c();
            eVarC.q0(w(eVarC, strC), strC, G(), d(), this.f4507v);
            eVarC.r0(null, this);
            return eVarC;
        } finally {
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
        }
    }

    public f K(W3.g gVar) {
        return (f) p();
    }
}
