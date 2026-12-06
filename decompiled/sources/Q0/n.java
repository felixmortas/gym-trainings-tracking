package Q0;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p191o0.AbstractC2251l;
import p191o0.C2250k;

/* JADX INFO: loaded from: classes.dex */
public final class n extends GLSurfaceView implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f6033b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f6034a;

    private static final class a implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final float[] f6035j = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final float[] f6036k = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final float[] f6037l = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String[] f6038m = {"y_tex", "u_tex", "v_tex"};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final FloatBuffer f6039n = AbstractC2251l.e(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final GLSurfaceView f6040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f6041b = new int[3];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f6042c = new int[3];

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f6043d = new int[3];

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f6044e = new int[3];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final AtomicReference f6045f = new AtomicReference();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final FloatBuffer[] f6046g = new FloatBuffer[3];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private C2250k f6047h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f6048i;

        public a(GLSurfaceView gLSurfaceView) {
            this.f6040a = gLSurfaceView;
            for (int i10 = 0; i10 < 3; i10++) {
                int[] iArr = this.f6043d;
                this.f6044e[i10] = -1;
                iArr[i10] = -1;
            }
        }

        private void b() {
            try {
                GLES20.glGenTextures(3, this.f6041b, 0);
                for (int i10 = 0; i10 < 3; i10++) {
                    GLES20.glUniform1i(this.f6047h.j(f6038m[i10]), i10);
                    GLES20.glActiveTexture(33984 + i10);
                    AbstractC2251l.a(3553, this.f6041b[i10], 9729);
                }
                AbstractC2251l.b();
            } catch (AbstractC2251l.a e10) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures", e10);
            }
        }

        public void a(p269u0.i iVar) {
            android.support.v4.media.session.b.a(this.f6045f.getAndSet(iVar));
            this.f6040a.requestRender();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            android.support.v4.media.session.b.a(this.f6045f.getAndSet(null));
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            try {
                C2250k c2250k = new C2250k("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
                this.f6047h = c2250k;
                GLES20.glVertexAttribPointer(c2250k.e("in_pos"), 2, 5126, false, 0, (Buffer) f6039n);
                this.f6042c[0] = this.f6047h.e("in_tc_y");
                this.f6042c[1] = this.f6047h.e("in_tc_u");
                this.f6042c[2] = this.f6047h.e("in_tc_v");
                this.f6048i = this.f6047h.j("mColorConversion");
                AbstractC2251l.b();
                b();
                AbstractC2251l.b();
            } catch (AbstractC2251l.a e10) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures and program", e10);
            }
        }
    }

    public n(Context context) {
        this(context, null);
    }

    public void setOutputBuffer(p269u0.i iVar) {
        this.f6034a.a(iVar);
    }

    public n(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(this);
        this.f6034a = aVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setRenderMode(0);
    }

    @Deprecated
    public o getVideoDecoderOutputBufferRenderer() {
        return this;
    }
}
