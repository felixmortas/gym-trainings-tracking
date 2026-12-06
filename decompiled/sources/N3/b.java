package N3;

import W3.e;
import W3.i;
import W3.j;
import W3.n;
import com.facebook.drawee.drawable.F;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public class b extends W3.a implements Closeable, F {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C3.b f5140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j f5141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f5142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i f5143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f5144g;

    public b(C3.b bVar, j jVar, i iVar) {
        this(bVar, jVar, iVar, true);
    }

    private void M(j jVar, long j10) {
        jVar.R(false);
        jVar.L(j10);
        a0(jVar, n.INVISIBLE);
    }

    private void Y(j jVar, e eVar) {
        jVar.H(eVar);
        this.f5142e.a(jVar, eVar);
        i iVar = this.f5143f;
        if (iVar != null) {
            iVar.a(jVar, eVar);
        }
    }

    private void a0(j jVar, n nVar) {
        this.f5142e.b(jVar, nVar);
        i iVar = this.f5143f;
        if (iVar != null) {
            iVar.b(jVar, nVar);
        }
    }

    public void V(j jVar, long j10) {
        jVar.R(true);
        jVar.Q(j10);
        a0(jVar, n.VISIBLE);
    }

    public void X() {
        this.f5141d.w();
    }

    @Override // W3.a, W3.b
    public void a(String str, Object obj, W3.b.a aVar) {
        long jNow = this.f5140c.now();
        j jVar = this.f5141d;
        jVar.x();
        jVar.D(jNow);
        jVar.B(str);
        jVar.y(obj);
        jVar.F(aVar);
        Y(jVar, e.REQUESTED);
        if (this.f5144g) {
            V(jVar, jNow);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        X();
    }

    @Override // W3.a, W3.b
    public void i(String str, Throwable th, W3.b.a aVar) {
        long jNow = this.f5140c.now();
        j jVar = this.f5141d;
        jVar.F(aVar);
        jVar.z(jNow);
        jVar.B(str);
        jVar.E(th);
        Y(jVar, e.ERROR);
        M(jVar, jNow);
    }

    @Override // com.facebook.drawee.drawable.F
    public void j(boolean z10) {
        if (z10) {
            V(this.f5141d, this.f5140c.now());
        } else {
            M(this.f5141d, this.f5140c.now());
        }
    }

    @Override // W3.a, W3.b
    public void k(String str, W3.b.a aVar) {
        long jNow = this.f5140c.now();
        j jVar = this.f5141d;
        jVar.F(aVar);
        jVar.B(str);
        Y(jVar, e.RELEASED);
        if (this.f5144g) {
            M(jVar, jNow);
        }
    }

    @Override // W3.a, W3.b
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void b(String str, com.facebook.imagepipeline.image.j jVar, W3.b.a aVar) {
        long jNow = this.f5140c.now();
        j jVar2 = this.f5141d;
        jVar2.F(aVar);
        jVar2.A(jNow);
        jVar2.J(jNow);
        jVar2.B(str);
        jVar2.G(jVar);
        Y(jVar2, e.SUCCESS);
    }

    @Override // W3.a, W3.b
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onIntermediateImageSet(String str, com.facebook.imagepipeline.image.j jVar) {
        long jNow = this.f5140c.now();
        j jVar2 = this.f5141d;
        jVar2.C(jNow);
        jVar2.B(str);
        jVar2.G(jVar);
        Y(jVar2, e.INTERMEDIATE_AVAILABLE);
    }

    public b(C3.b bVar, j jVar, i iVar, boolean z10) {
        this.f5143f = null;
        this.f5140c = bVar;
        this.f5141d = jVar;
        this.f5142e = iVar;
        this.f5144g = z10;
    }

    @Override // com.facebook.drawee.drawable.F
    public void onDraw() {
    }
}
