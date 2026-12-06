package p130j4;

import android.graphics.ColorSpace;
import com.facebook.imagepipeline.image.e;
import com.facebook.imagepipeline.image.h;
import com.facebook.imagepipeline.image.l;
import com.facebook.imagepipeline.image.m;
import java.io.InputStream;
import java.util.Map;
import p019b4.c;
import p195o4.d;
import p285v3.k;
import p285v3.n;
import p285v3.o;

/* JADX INFO: loaded from: classes.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f30513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f30514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f30515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f30516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f30517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f30518f;

    class a implements c {
        a() {
        }

        @Override // p130j4.c
        public com.facebook.imagepipeline.image.d decode(h hVar, int i10, m mVar, p075f4.d dVar) {
            ColorSpace colorSpaceO;
            c cVarM = hVar.M();
            if (((Boolean) b.this.f30516d.get()).booleanValue()) {
                colorSpaceO = dVar.f28039k;
                if (colorSpaceO == null) {
                    colorSpaceO = hVar.o();
                }
            } else {
                colorSpaceO = dVar.f28039k;
            }
            ColorSpace colorSpace = colorSpaceO;
            if (cVarM == p019b4.b.f16848b) {
                return b.this.d(hVar, i10, mVar, dVar, colorSpace);
            }
            if (cVarM == p019b4.b.f16850d) {
                return b.this.c(hVar, i10, mVar, dVar);
            }
            if (cVarM == p019b4.b.f16857k) {
                return b.this.b(hVar, i10, mVar, dVar);
            }
            if (cVarM != c.f16862d) {
                return b.this.e(hVar, dVar);
            }
            throw new p130j4.a("unknown image format", hVar);
        }
    }

    public b(c cVar, c cVar2, d dVar) {
        this(cVar, cVar2, dVar, null);
    }

    public com.facebook.imagepipeline.image.d b(h hVar, int i10, m mVar, p075f4.d dVar) {
        c cVar;
        return (dVar.f28035g || (cVar = this.f30514b) == null) ? e(hVar, dVar) : cVar.decode(hVar, i10, mVar, dVar);
    }

    public com.facebook.imagepipeline.image.d c(h hVar, int i10, m mVar, p075f4.d dVar) {
        c cVar;
        if (hVar.getWidth() == -1 || hVar.getHeight() == -1) {
            throw new p130j4.a("image width or height is incorrect", hVar);
        }
        return (dVar.f28035g || (cVar = this.f30513a) == null) ? e(hVar, dVar) : cVar.decode(hVar, i10, mVar, dVar);
    }

    public e d(h hVar, int i10, m mVar, p075f4.d dVar, ColorSpace colorSpace) {
        p337z3.a aVarA = this.f30515c.a(hVar, dVar.f28036h, null, i10, colorSpace);
        try {
            p247s4.b.a(null, aVarA);
            k.g(aVarA);
            e eVarN1 = e.n1(aVarA, mVar, hVar.H0(), hVar.p0());
            eVarN1.putExtra("is_rounded", false);
            return eVarN1;
        } finally {
            p337z3.a.o(aVarA);
        }
    }

    @Override // p130j4.c
    public com.facebook.imagepipeline.image.d decode(h hVar, int i10, m mVar, p075f4.d dVar) {
        InputStream inputStreamV;
        c cVar;
        c cVar2 = dVar.f28038j;
        if (cVar2 != null) {
            return cVar2.decode(hVar, i10, mVar, dVar);
        }
        c cVarM = hVar.M();
        if ((cVarM == null || cVarM == c.f16862d) && (inputStreamV = hVar.V()) != null) {
            cVarM = p019b4.e.d(inputStreamV);
            hVar.p1(cVarM);
        }
        Map map = this.f30518f;
        return (map == null || (cVar = (c) map.get(cVarM)) == null) ? this.f30517e.decode(hVar, i10, mVar, dVar) : cVar.decode(hVar, i10, mVar, dVar);
    }

    public e e(h hVar, p075f4.d dVar) {
        p337z3.a aVarB = this.f30515c.b(hVar, dVar.f28036h, null, dVar.f28039k);
        try {
            p247s4.b.a(null, aVarB);
            k.g(aVarB);
            e eVarN1 = e.n1(aVarB, l.f19622d, hVar.H0(), hVar.p0());
            eVarN1.putExtra("is_rounded", false);
            return eVarN1;
        } finally {
            p337z3.a.o(aVarB);
        }
    }

    public b(c cVar, c cVar2, d dVar, Map map) {
        this.f30517e = new a();
        this.f30513a = cVar;
        this.f30514b = cVar2;
        this.f30515c = dVar;
        this.f30518f = map;
        this.f30516d = o.f36429b;
    }
}
