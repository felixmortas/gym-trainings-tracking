package R0;

import android.opengl.GLES20;
import android.util.Log;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import p191o0.AbstractC2251l;
import p191o0.C2250k;

/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f6291j = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float[] f6292k = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f6293l = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f6294m = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float[] f6295n = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f6297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f6298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C2250k f6299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6304i;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f6305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final FloatBuffer f6306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final FloatBuffer f6307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f6308d;

        public a(e.b bVar) {
            this.f6305a = bVar.a();
            this.f6306b = AbstractC2251l.e(bVar.f6289c);
            this.f6307c = AbstractC2251l.e(bVar.f6290d);
            int i10 = bVar.f6288b;
            if (i10 == 1) {
                this.f6308d = 5;
            } else if (i10 != 2) {
                this.f6308d = 4;
            } else {
                this.f6308d = 6;
            }
        }
    }

    g() {
    }

    public static boolean c(e eVar) {
        e.a aVar = eVar.f6282a;
        e.a aVar2 = eVar.f6283b;
        return aVar.b() == 1 && aVar.a(0).f6287a == 0 && aVar2.b() == 1 && aVar2.a(0).f6287a == 0;
    }

    public void a(int i10, float[] fArr, boolean z10) {
        float[] fArr2;
        a aVar = z10 ? this.f6298c : this.f6297b;
        if (aVar == null) {
            return;
        }
        int i11 = this.f6296a;
        if (i11 == 1) {
            fArr2 = z10 ? f6293l : f6292k;
        } else if (i11 == 2) {
            fArr2 = z10 ? f6295n : f6294m;
        } else {
            fArr2 = f6291j;
        }
        GLES20.glUniformMatrix3fv(this.f6301f, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.f6300e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniform1i(this.f6304i, 0);
        try {
            AbstractC2251l.b();
        } catch (AbstractC2251l.a e10) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e10);
        }
        GLES20.glVertexAttribPointer(this.f6302g, 3, 5126, false, 12, (Buffer) aVar.f6306b);
        try {
            AbstractC2251l.b();
        } catch (AbstractC2251l.a e11) {
            Log.e("ProjectionRenderer", "Failed to load position data", e11);
        }
        GLES20.glVertexAttribPointer(this.f6303h, 2, 5126, false, 8, (Buffer) aVar.f6307c);
        try {
            AbstractC2251l.b();
        } catch (AbstractC2251l.a e12) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e12);
        }
        GLES20.glDrawArrays(aVar.f6308d, 0, aVar.f6305a);
        try {
            AbstractC2251l.b();
        } catch (AbstractC2251l.a e13) {
            Log.e("ProjectionRenderer", "Failed to render", e13);
        }
    }

    public void b() {
        try {
            C2250k c2250k = new C2250k("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f6299d = c2250k;
            this.f6300e = c2250k.j("uMvpMatrix");
            this.f6301f = this.f6299d.j("uTexMatrix");
            this.f6302g = this.f6299d.e("aPosition");
            this.f6303h = this.f6299d.e("aTexCoords");
            this.f6304i = this.f6299d.j("uTexture");
        } catch (AbstractC2251l.a e10) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e10);
        }
    }

    public void d(e eVar) {
        if (c(eVar)) {
            this.f6296a = eVar.f6284c;
            a aVar = new a(eVar.f6282a.a(0));
            this.f6297b = aVar;
            if (!eVar.f6285d) {
                aVar = new a(eVar.f6283b.a(0));
            }
            this.f6298c = aVar;
        }
    }
}
