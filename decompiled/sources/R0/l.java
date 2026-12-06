package R0;

import Q0.p;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p191o0.AbstractC2240a;
import p191o0.AbstractC2251l;

/* JADX INFO: loaded from: classes.dex */
public final class l extends GLSurfaceView {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f6326m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList f6327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SensorManager f6328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Sensor f6329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f6330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f6331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m f6332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f6333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SurfaceTexture f6334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Surface f6335i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6336j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6337k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f6338l;

    final class a implements GLSurfaceView.Renderer, m.a, d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f6339a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float[] f6342d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float[] f6343e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float[] f6344f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f6345g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f6346h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float[] f6340b = new float[16];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float[] f6341c = new float[16];

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float[] f6347i = new float[16];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final float[] f6348j = new float[16];

        public a(i iVar) {
            float[] fArr = new float[16];
            this.f6342d = fArr;
            float[] fArr2 = new float[16];
            this.f6343e = fArr2;
            float[] fArr3 = new float[16];
            this.f6344f = fArr3;
            this.f6339a = iVar;
            AbstractC2251l.k(fArr);
            AbstractC2251l.k(fArr2);
            AbstractC2251l.k(fArr3);
            this.f6346h = 3.1415927f;
        }

        private float c(float f10) {
            if (f10 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d);
            }
            return 90.0f;
        }

        private void d() {
            Matrix.setRotateM(this.f6343e, 0, -this.f6345g, (float) Math.cos(this.f6346h), (float) Math.sin(this.f6346h), 0.0f);
        }

        @Override // R0.d.a
        public synchronized void a(float[] fArr, float f10) {
            float[] fArr2 = this.f6342d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f6346h = -f10;
            d();
        }

        @Override // R0.m.a
        public synchronized void b(PointF pointF) {
            this.f6345g = pointF.y;
            d();
            Matrix.setRotateM(this.f6344f, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f6348j, 0, this.f6342d, 0, this.f6344f, 0);
                Matrix.multiplyMM(this.f6347i, 0, this.f6343e, 0, this.f6348j, 0);
            }
            Matrix.multiplyMM(this.f6341c, 0, this.f6340b, 0, this.f6347i, 0);
            this.f6339a.c(this.f6341c, false);
        }

        @Override // R0.m.a
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return l.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
            float f10 = i10 / i11;
            Matrix.perspectiveM(this.f6340b, 0, c(f10), f10, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            l.this.e(this.f6339a.f());
        }
    }

    public interface b {
        void B(Surface surface);

        void D(Surface surface);
    }

    public l(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(l lVar) {
        Surface surface = lVar.f6335i;
        if (surface != null) {
            Iterator it = lVar.f6327a.iterator();
            while (it.hasNext()) {
                ((b) it.next()).B(surface);
            }
        }
        f(lVar.f6334h, surface);
        lVar.f6334h = null;
        lVar.f6335i = null;
    }

    public static /* synthetic */ void b(l lVar, SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = lVar.f6334h;
        Surface surface = lVar.f6335i;
        Surface surface2 = new Surface(surfaceTexture);
        lVar.f6334h = surfaceTexture;
        lVar.f6335i = surface2;
        Iterator it = lVar.f6327a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).D(surface2);
        }
        f(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(final SurfaceTexture surfaceTexture) {
        this.f6331e.post(new Runnable() { // from class: R0.k
            @Override // java.lang.Runnable
            public final void run() {
                l.b(this.f6324a, surfaceTexture);
            }
        });
    }

    private static void f(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    private void h() {
        boolean z10 = this.f6336j && this.f6337k;
        Sensor sensor = this.f6329c;
        if (sensor == null || z10 == this.f6338l) {
            return;
        }
        if (z10) {
            this.f6328b.registerListener(this.f6330d, sensor, 0);
        } else {
            this.f6328b.unregisterListener(this.f6330d);
        }
        this.f6338l = z10;
    }

    public void d(b bVar) {
        this.f6327a.add(bVar);
    }

    public void g(b bVar) {
        this.f6327a.remove(bVar);
    }

    public R0.a getCameraMotionListener() {
        return this.f6333g;
    }

    public p getVideoFrameMetadataListener() {
        return this.f6333g;
    }

    public Surface getVideoSurface() {
        return this.f6335i;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f6331e.post(new Runnable() { // from class: R0.j
            @Override // java.lang.Runnable
            public final void run() {
                l.a(this.f6323a);
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f6337k = false;
        h();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f6337k = true;
        h();
    }

    public void setDefaultStereoMode(int i10) {
        this.f6333g.g(i10);
    }

    public void setUseSensorRotation(boolean z10) {
        this.f6336j = z10;
        h();
    }

    public l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6327a = new CopyOnWriteArrayList();
        this.f6331e = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) AbstractC2240a.e(context.getSystemService("sensor"));
        this.f6328b = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f6329c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        i iVar = new i();
        this.f6333g = iVar;
        a aVar = new a(iVar);
        m mVar = new m(context, aVar, 25.0f);
        this.f6332f = mVar;
        this.f6330d = new d(((WindowManager) AbstractC2240a.e((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), mVar, aVar);
        this.f6336j = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(mVar);
    }
}
