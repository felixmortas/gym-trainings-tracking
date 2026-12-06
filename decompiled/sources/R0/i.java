package R0;

import Q0.p;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.AbstractC2251l;
import p191o0.G;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
final class i implements p, a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6318i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SurfaceTexture f6319j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f6322m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f6310a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f6311b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f6312c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f6313d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final G f6314e = new G();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final G f6315f = new G();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f6316g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f6317h = new float[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile int f6320k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6321l = -1;

    private void h(byte[] bArr, int i10, long j10) {
        byte[] bArr2 = this.f6322m;
        int i11 = this.f6321l;
        this.f6322m = bArr;
        if (i10 == -1) {
            i10 = this.f6320k;
        }
        this.f6321l = i10;
        if (i11 == i10 && Arrays.equals(bArr2, this.f6322m)) {
            return;
        }
        byte[] bArr3 = this.f6322m;
        e eVarA = bArr3 != null ? f.a(bArr3, this.f6321l) : null;
        if (eVarA == null || !g.c(eVarA)) {
            eVarA = e.b(this.f6321l);
        }
        this.f6315f.a(j10, eVarA);
    }

    @Override // R0.a
    public void a(long j10, float[] fArr) {
        this.f6313d.e(j10, fArr);
    }

    public void c(float[] fArr, boolean z10) {
        GLES20.glClear(16384);
        try {
            AbstractC2251l.b();
        } catch (AbstractC2251l.a e10) {
            q.d("SceneRenderer", "Failed to draw a frame", e10);
        }
        if (this.f6310a.compareAndSet(true, false)) {
            ((SurfaceTexture) AbstractC2240a.e(this.f6319j)).updateTexImage();
            try {
                AbstractC2251l.b();
            } catch (AbstractC2251l.a e11) {
                q.d("SceneRenderer", "Failed to draw a frame", e11);
            }
            if (this.f6311b.compareAndSet(true, false)) {
                AbstractC2251l.k(this.f6316g);
            }
            long timestamp = this.f6319j.getTimestamp();
            Long l10 = (Long) this.f6314e.g(timestamp);
            if (l10 != null) {
                this.f6313d.c(this.f6316g, l10.longValue());
            }
            e eVar = (e) this.f6315f.j(timestamp);
            if (eVar != null) {
                this.f6312c.d(eVar);
            }
        }
        Matrix.multiplyMM(this.f6317h, 0, fArr, 0, this.f6316g, 0);
        this.f6312c.a(this.f6318i, this.f6317h, z10);
    }

    @Override // Q0.p
    public void d(long j10, long j11, C2212t c2212t, MediaFormat mediaFormat) {
        this.f6314e.a(j11, Long.valueOf(j10));
        h(c2212t.f31431y, c2212t.f31432z, j11);
    }

    @Override // R0.a
    public void e() {
        this.f6314e.c();
        this.f6313d.d();
        this.f6311b.set(true);
    }

    public SurfaceTexture f() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            AbstractC2251l.b();
            this.f6312c.b();
            AbstractC2251l.b();
            this.f6318i = AbstractC2251l.f();
        } catch (AbstractC2251l.a e10) {
            q.d("SceneRenderer", "Failed to initialize the renderer", e10);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f6318i);
        this.f6319j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: R0.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f6309a.f6310a.set(true);
            }
        });
        return this.f6319j;
    }

    public void g(int i10) {
        this.f6320k = i10;
    }
}
