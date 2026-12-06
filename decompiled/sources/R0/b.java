package R0;

import J0.D;
import androidx.media3.exoplayer.AbstractC1217d;
import androidx.media3.exoplayer.u0;
import java.nio.ByteBuffer;
import p152l0.C2212t;
import p191o0.B;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractC1217d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p269u0.f f6266r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final B f6267s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f6268t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private a f6269u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f6270v;

    public b() {
        super(6);
        this.f6266r = new p269u0.f(1);
        this.f6267s = new B();
    }

    private float[] p0(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f6267s.S(byteBuffer.array(), byteBuffer.limit());
        this.f6267s.U(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i10 = 0; i10 < 3; i10++) {
            fArr[i10] = Float.intBitsToFloat(this.f6267s.u());
        }
        return fArr;
    }

    private void q0() {
        a aVar = this.f6269u;
        if (aVar != null) {
            aVar.e();
        }
    }

    @Override // androidx.media3.exoplayer.u0
    public int a(C2212t c2212t) {
        return "application/x-camera-motion".equals(c2212t.f31420n) ? u0.s(4) : u0.s(0);
    }

    @Override // androidx.media3.exoplayer.t0
    public boolean b() {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void b0() {
        q0();
    }

    @Override // androidx.media3.exoplayer.t0
    public boolean c() {
        return j();
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void e0(long j10, boolean z10) {
        this.f6270v = Long.MIN_VALUE;
        q0();
    }

    @Override // androidx.media3.exoplayer.t0, androidx.media3.exoplayer.u0
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.t0
    public void h(long j10, long j11) {
        while (!j() && this.f6270v < 100000 + j10) {
            this.f6266r.g();
            if (m0(V(), this.f6266r, 0) != -4 || this.f6266r.k()) {
                return;
            }
            long j12 = this.f6266r.f36091f;
            this.f6270v = j12;
            boolean z10 = j12 < X();
            if (this.f6269u != null && !z10) {
                this.f6266r.s();
                float[] fArrP0 = p0((ByteBuffer) N.i(this.f6266r.f36089d));
                if (fArrP0 != null) {
                    ((a) N.i(this.f6269u)).a(this.f6270v - this.f6268t, fArrP0);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d
    protected void k0(C2212t[] c2212tArr, long j10, long j11, D.b bVar) {
        this.f6268t = j11;
    }

    @Override // androidx.media3.exoplayer.AbstractC1217d, androidx.media3.exoplayer.r0.b
    public void v(int i10, Object obj) {
        if (i10 == 8) {
            this.f6269u = (a) obj;
        } else {
            super.v(i10, obj);
        }
    }
}
