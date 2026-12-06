package U2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.Log;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import io.sentry.SentryOptions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static HashSet f8186i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Canvas f8187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f8188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private U2.g f8189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0172h f8190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Stack f8191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Stack f8192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Stack f8193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private U2.b.q f8194h = null;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f8196b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f8197c;

        static {
            int[] iArr = new int[U2.g.E.d.values().length];
            f8197c = iArr;
            try {
                iArr[U2.g.E.d.Miter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8197c[U2.g.E.d.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8197c[U2.g.E.d.Bevel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[U2.g.E.c.values().length];
            f8196b = iArr2;
            try {
                iArr2[U2.g.E.c.Butt.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8196b[U2.g.E.c.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8196b[U2.g.E.c.Square.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[U2.e.a.values().length];
            f8195a = iArr3;
            try {
                iArr3[U2.e.a.xMidYMin.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8195a[U2.e.a.xMidYMid.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8195a[U2.e.a.xMidYMax.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8195a[U2.e.a.xMaxYMin.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8195a[U2.e.a.xMaxYMid.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8195a[U2.e.a.xMaxYMax.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f8195a[U2.e.a.xMinYMid.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f8195a[U2.e.a.xMinYMax.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    private class b implements U2.g.InterfaceC0989x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f8199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f8200c;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f8205h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f8198a = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f8201d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8202e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f8203f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f8204g = -1;

        b(U2.g.C0988w c0988w) {
            if (c0988w == null) {
                return;
            }
            c0988w.h(this);
            if (this.f8205h) {
                this.f8201d.b((c) this.f8198a.get(this.f8204g));
                this.f8198a.set(this.f8204g, this.f8201d);
                this.f8205h = false;
            }
            c cVar = this.f8201d;
            if (cVar != null) {
                this.f8198a.add(cVar);
            }
        }

        @Override // U2.g.InterfaceC0989x
        public void a(float f10, float f11, float f12, float f13) {
            this.f8201d.a(f10, f11);
            this.f8198a.add(this.f8201d);
            this.f8201d = h.this.new c(f12, f13, f12 - f10, f13 - f11);
            this.f8205h = false;
        }

        @Override // U2.g.InterfaceC0989x
        public void b(float f10, float f11) {
            if (this.f8205h) {
                this.f8201d.b((c) this.f8198a.get(this.f8204g));
                this.f8198a.set(this.f8204g, this.f8201d);
                this.f8205h = false;
            }
            c cVar = this.f8201d;
            if (cVar != null) {
                this.f8198a.add(cVar);
            }
            this.f8199b = f10;
            this.f8200c = f11;
            this.f8201d = h.this.new c(f10, f11, 0.0f, 0.0f);
            this.f8204g = this.f8198a.size();
        }

        @Override // U2.g.InterfaceC0989x
        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            if (this.f8203f || this.f8202e) {
                this.f8201d.a(f10, f11);
                this.f8198a.add(this.f8201d);
                this.f8202e = false;
            }
            this.f8201d = h.this.new c(f14, f15, f14 - f12, f15 - f13);
            this.f8205h = false;
        }

        @Override // U2.g.InterfaceC0989x
        public void close() {
            this.f8198a.add(this.f8201d);
            e(this.f8199b, this.f8200c);
            this.f8205h = true;
        }

        @Override // U2.g.InterfaceC0989x
        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            this.f8202e = true;
            this.f8203f = false;
            c cVar = this.f8201d;
            h.h(cVar.f8207a, cVar.f8208b, f10, f11, f12, z10, z11, f13, f14, this);
            this.f8203f = true;
            this.f8205h = false;
        }

        @Override // U2.g.InterfaceC0989x
        public void e(float f10, float f11) {
            this.f8201d.a(f10, f11);
            this.f8198a.add(this.f8201d);
            h hVar = h.this;
            c cVar = this.f8201d;
            this.f8201d = hVar.new c(f10, f11, f10 - cVar.f8207a, f11 - cVar.f8208b);
            this.f8205h = false;
        }

        List f() {
            return this.f8198a;
        }
    }

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f8207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f8208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f8209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f8210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f8211e = false;

        c(float f10, float f11, float f12, float f13) {
            this.f8209c = 0.0f;
            this.f8210d = 0.0f;
            this.f8207a = f10;
            this.f8208b = f11;
            double dSqrt = Math.sqrt((f12 * f12) + (f13 * f13));
            if (dSqrt != 0.0d) {
                this.f8209c = (float) (((double) f12) / dSqrt);
                this.f8210d = (float) (((double) f13) / dSqrt);
            }
        }

        void a(float f10, float f11) {
            float f12 = f10 - this.f8207a;
            float f13 = f11 - this.f8208b;
            double dSqrt = Math.sqrt((f12 * f12) + (f13 * f13));
            if (dSqrt != 0.0d) {
                f12 = (float) (((double) f12) / dSqrt);
                f13 = (float) (((double) f13) / dSqrt);
            }
            float f14 = this.f8209c;
            if (f12 != (-f14) || f13 != (-this.f8210d)) {
                this.f8209c = f14 + f12;
                this.f8210d += f13;
            } else {
                this.f8211e = true;
                this.f8209c = -f13;
                this.f8210d = f12;
            }
        }

        void b(c cVar) {
            float f10 = cVar.f8209c;
            float f11 = this.f8209c;
            if (f10 == (-f11)) {
                float f12 = cVar.f8210d;
                if (f12 == (-this.f8210d)) {
                    this.f8211e = true;
                    this.f8209c = -f12;
                    this.f8210d = cVar.f8209c;
                    return;
                }
            }
            this.f8209c = f11 + f10;
            this.f8210d += cVar.f8210d;
        }

        public String toString() {
            return "(" + this.f8207a + com.amazon.a.a.o.b.f.f17904a + this.f8208b + " " + this.f8209c + com.amazon.a.a.o.b.f.f17904a + this.f8210d + ")";
        }
    }

    private class d implements U2.g.InterfaceC0989x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Path f8213a = new Path();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f8214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f8215c;

        d(U2.g.C0988w c0988w) {
            if (c0988w == null) {
                return;
            }
            c0988w.h(this);
        }

        @Override // U2.g.InterfaceC0989x
        public void a(float f10, float f11, float f12, float f13) {
            this.f8213a.quadTo(f10, f11, f12, f13);
            this.f8214b = f12;
            this.f8215c = f13;
        }

        @Override // U2.g.InterfaceC0989x
        public void b(float f10, float f11) {
            this.f8213a.moveTo(f10, f11);
            this.f8214b = f10;
            this.f8215c = f11;
        }

        @Override // U2.g.InterfaceC0989x
        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            this.f8213a.cubicTo(f10, f11, f12, f13, f14, f15);
            this.f8214b = f14;
            this.f8215c = f15;
        }

        @Override // U2.g.InterfaceC0989x
        public void close() {
            this.f8213a.close();
        }

        @Override // U2.g.InterfaceC0989x
        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            h.h(this.f8214b, this.f8215c, f10, f11, f12, z10, z11, f13, f14, this);
            this.f8214b = f13;
            this.f8215c = f14;
        }

        @Override // U2.g.InterfaceC0989x
        public void e(float f10, float f11) {
            this.f8213a.lineTo(f10, f11);
            this.f8214b = f10;
            this.f8215c = f11;
        }

        Path f() {
            return this.f8213a;
        }
    }

    private class e extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Path f8217e;

        e(Path path, float f10, float f11) {
            super(f10, f11);
            this.f8217e = path;
        }

        @Override // U2.h.f, U2.h.j
        public void b(String str) {
            String str2;
            if (h.this.Y0()) {
                if (h.this.f8190d.f8227b) {
                    str2 = str;
                    h.this.f8187a.drawTextOnPath(str2, this.f8217e, this.f8219b, this.f8220c, h.this.f8190d.f8229d);
                } else {
                    str2 = str;
                }
                if (h.this.f8190d.f8228c) {
                    h.this.f8187a.drawTextOnPath(str2, this.f8217e, this.f8219b, this.f8220c, h.this.f8190d.f8230e);
                }
            } else {
                str2 = str;
            }
            this.f8219b += h.this.f8190d.f8229d.measureText(str2);
        }
    }

    private class f extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f8219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f8220c;

        f(float f10, float f11) {
            super(h.this, null);
            this.f8219b = f10;
            this.f8220c = f11;
        }

        @Override // U2.h.j
        public void b(String str) {
            h.y("TextSequence render", new Object[0]);
            if (h.this.Y0()) {
                if (h.this.f8190d.f8227b) {
                    h.this.f8187a.drawText(str, this.f8219b, this.f8220c, h.this.f8190d.f8229d);
                }
                if (h.this.f8190d.f8228c) {
                    h.this.f8187a.drawText(str, this.f8219b, this.f8220c, h.this.f8190d.f8230e);
                }
            }
            this.f8219b += h.this.f8190d.f8229d.measureText(str);
        }
    }

    private class g extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f8222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f8223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Path f8224d;

        g(float f10, float f11, Path path) {
            super(h.this, null);
            this.f8222b = f10;
            this.f8223c = f11;
            this.f8224d = path;
        }

        @Override // U2.h.j
        public boolean a(U2.g.Y y10) {
            if (!(y10 instanceof U2.g.Z)) {
                return true;
            }
            h.Z0("Using <textPath> elements in a clip path is not supported.", new Object[0]);
            return false;
        }

        @Override // U2.h.j
        public void b(String str) {
            String str2;
            if (h.this.Y0()) {
                Path path = new Path();
                str2 = str;
                h.this.f8190d.f8229d.getTextPath(str2, 0, str.length(), this.f8222b, this.f8223c, path);
                this.f8224d.addPath(path);
            } else {
                str2 = str;
            }
            this.f8222b += h.this.f8190d.f8229d.measureText(str2);
        }
    }

    private class i extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f8235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f8236c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        RectF f8237d;

        i(float f10, float f11) {
            super(h.this, null);
            this.f8237d = new RectF();
            this.f8235b = f10;
            this.f8236c = f11;
        }

        @Override // U2.h.j
        public boolean a(U2.g.Y y10) {
            if (!(y10 instanceof U2.g.Z)) {
                return true;
            }
            U2.g.Z z10 = (U2.g.Z) y10;
            U2.g.N n10 = y10.f8076a.n(z10.f8089o);
            if (n10 == null) {
                h.F("TextPath path reference '%s' not found", z10.f8089o);
                return false;
            }
            U2.g.C0987v c0987v = (U2.g.C0987v) n10;
            Path pathF = h.this.new d(c0987v.f8171o).f();
            Matrix matrix = c0987v.f8143n;
            if (matrix != null) {
                pathF.transform(matrix);
            }
            RectF rectF = new RectF();
            pathF.computeBounds(rectF, true);
            this.f8237d.union(rectF);
            return false;
        }

        @Override // U2.h.j
        public void b(String str) {
            if (h.this.Y0()) {
                Rect rect = new Rect();
                h.this.f8190d.f8229d.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.f8235b, this.f8236c);
                this.f8237d.union(rectF);
            }
            this.f8235b += h.this.f8190d.f8229d.measureText(str);
        }
    }

    private abstract class j {
        private j() {
        }

        public boolean a(U2.g.Y y10) {
            return true;
        }

        public abstract void b(String str);

        /* synthetic */ j(h hVar, a aVar) {
            this();
        }
    }

    h(Canvas canvas, float f10) {
        this.f8187a = canvas;
        this.f8188b = f10;
    }

    private boolean A() {
        Boolean bool = this.f8190d.f8226a.f7976A;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private void A0(U2.g.N n10) {
        if (n10 instanceof U2.g.InterfaceC0985t) {
            return;
        }
        S0();
        u(n10);
        if (n10 instanceof U2.g.F) {
            x0((U2.g.F) n10);
        } else if (n10 instanceof U2.g.e0) {
            E0((U2.g.e0) n10);
        } else if (n10 instanceof U2.g.S) {
            B0((U2.g.S) n10);
        } else if (n10 instanceof U2.g.C0978m) {
            q0((U2.g.C0978m) n10);
        } else if (n10 instanceof U2.g.C0980o) {
            r0((U2.g.C0980o) n10);
        } else if (n10 instanceof U2.g.C0987v) {
            t0((U2.g.C0987v) n10);
        } else if (n10 instanceof U2.g.B) {
            w0((U2.g.B) n10);
        } else if (n10 instanceof U2.g.C0970d) {
            o0((U2.g.C0970d) n10);
        } else if (n10 instanceof U2.g.C0974i) {
            p0((U2.g.C0974i) n10);
        } else if (n10 instanceof U2.g.C0982q) {
            s0((U2.g.C0982q) n10);
        } else if (n10 instanceof U2.g.A) {
            v0((U2.g.A) n10);
        } else if (n10 instanceof U2.g.C0991z) {
            u0((U2.g.C0991z) n10);
        } else if (n10 instanceof U2.g.W) {
            D0((U2.g.W) n10);
        }
        R0();
    }

    private void B(U2.g.K k10, Path path) {
        U2.g.O o10 = this.f8190d.f8226a.f7990b;
        if (o10 instanceof U2.g.C0986u) {
            U2.g.N n10 = this.f8189c.n(((U2.g.C0986u) o10).f8169a);
            if (n10 instanceof U2.g.C0990y) {
                L(k10, path, (U2.g.C0990y) n10);
                return;
            }
        }
        this.f8187a.drawPath(path, this.f8190d.f8229d);
    }

    private void B0(U2.g.S s10) {
        y("Switch render", new Object[0]);
        W0(this.f8190d, s10);
        if (A()) {
            Matrix matrix = s10.f8144o;
            if (matrix != null) {
                this.f8187a.concat(matrix);
            }
            p(s10);
            boolean zM0 = m0();
            K0(s10);
            if (zM0) {
                j0(s10);
            }
            U0(s10);
        }
    }

    private void C(Path path) {
        C0172h c0172h = this.f8190d;
        if (c0172h.f8226a.f7987S != U2.g.E.i.NonScalingStroke) {
            this.f8187a.drawPath(path, c0172h.f8230e);
            return;
        }
        Matrix matrix = this.f8187a.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        this.f8187a.setMatrix(new Matrix());
        Shader shader = this.f8190d.f8230e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        this.f8187a.drawPath(path2, this.f8190d.f8230e);
        this.f8187a.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    private void C0(U2.g.T t10, U2.g.C0968b c0968b) {
        y("Symbol render", new Object[0]);
        if (c0968b.f8099c == 0.0f || c0968b.f8100d == 0.0f) {
            return;
        }
        U2.e eVar = t10.f8078o;
        if (eVar == null) {
            eVar = U2.e.f7933e;
        }
        W0(this.f8190d, t10);
        C0172h c0172h = this.f8190d;
        c0172h.f8231f = c0968b;
        if (!c0172h.f8226a.f8010v.booleanValue()) {
            U2.g.C0968b c0968b2 = this.f8190d.f8231f;
            O0(c0968b2.f8097a, c0968b2.f8098b, c0968b2.f8099c, c0968b2.f8100d);
        }
        U2.g.C0968b c0968b3 = t10.f8084p;
        if (c0968b3 != null) {
            this.f8187a.concat(o(this.f8190d.f8231f, c0968b3, eVar));
            this.f8190d.f8232g = t10.f8084p;
        } else {
            Canvas canvas = this.f8187a;
            U2.g.C0968b c0968b4 = this.f8190d.f8231f;
            canvas.translate(c0968b4.f8097a, c0968b4.f8098b);
        }
        boolean zM0 = m0();
        F0(t10, true);
        if (zM0) {
            j0(t10);
        }
        U0(t10);
    }

    private float D(float f10, float f11, float f12, float f13) {
        return (f10 * f12) + (f11 * f13);
    }

    private void D0(U2.g.W w10) {
        y("Text render", new Object[0]);
        W0(this.f8190d, w10);
        if (A()) {
            Matrix matrix = w10.f8088s;
            if (matrix != null) {
                this.f8187a.concat(matrix);
            }
            List list = w10.f8093o;
            float fG = 0.0f;
            float f10 = (list == null || list.size() == 0) ? 0.0f : ((U2.g.C0981p) w10.f8093o.get(0)).f(this);
            List list2 = w10.f8094p;
            float fG2 = (list2 == null || list2.size() == 0) ? 0.0f : ((U2.g.C0981p) w10.f8094p.get(0)).g(this);
            List list3 = w10.f8095q;
            float f11 = (list3 == null || list3.size() == 0) ? 0.0f : ((U2.g.C0981p) w10.f8095q.get(0)).f(this);
            List list4 = w10.f8096r;
            if (list4 != null && list4.size() != 0) {
                fG = ((U2.g.C0981p) w10.f8096r.get(0)).g(this);
            }
            U2.g.E.f fVarO = O();
            if (fVarO != U2.g.E.f.Start) {
                float fN = n(w10);
                if (fVarO == U2.g.E.f.Middle) {
                    fN /= 2.0f;
                }
                f10 -= fN;
            }
            if (w10.f8066h == null) {
                i iVar = new i(f10, fG2);
                E(w10, iVar);
                RectF rectF = iVar.f8237d;
                w10.f8066h = new U2.g.C0968b(rectF.left, rectF.top, rectF.width(), iVar.f8237d.height());
            }
            U0(w10);
            r(w10);
            p(w10);
            boolean zM0 = m0();
            E(w10, new f(f10 + f11, fG2 + fG));
            if (zM0) {
                j0(w10);
            }
        }
    }

    private void E(U2.g.Y y10, j jVar) {
        if (A()) {
            Iterator it = y10.f8055i.iterator();
            boolean z10 = true;
            while (it.hasNext()) {
                U2.g.N n10 = (U2.g.N) it.next();
                if (n10 instanceof U2.g.c0) {
                    jVar.b(T0(((U2.g.c0) n10).f8105c, z10, !it.hasNext()));
                } else {
                    l0(n10, jVar);
                }
                z10 = false;
            }
        }
    }

    private void E0(U2.g.e0 e0Var) {
        y("Use render", new Object[0]);
        U2.g.C0981p c0981p = e0Var.f8124s;
        if (c0981p == null || !c0981p.j()) {
            U2.g.C0981p c0981p2 = e0Var.f8125t;
            if (c0981p2 == null || !c0981p2.j()) {
                W0(this.f8190d, e0Var);
                if (A()) {
                    U2.g.N n10 = e0Var.f8076a.n(e0Var.f8121p);
                    if (n10 == null) {
                        F("Use reference '%s' not found", e0Var.f8121p);
                        return;
                    }
                    Matrix matrix = e0Var.f8144o;
                    if (matrix != null) {
                        this.f8187a.concat(matrix);
                    }
                    U2.g.C0981p c0981p3 = e0Var.f8122q;
                    float f10 = c0981p3 != null ? c0981p3.f(this) : 0.0f;
                    U2.g.C0981p c0981p4 = e0Var.f8123r;
                    this.f8187a.translate(f10, c0981p4 != null ? c0981p4.g(this) : 0.0f);
                    p(e0Var);
                    boolean zM0 = m0();
                    i0(e0Var);
                    if (n10 instanceof U2.g.F) {
                        U2.g.C0968b c0968bF0 = f0(null, null, e0Var.f8124s, e0Var.f8125t);
                        S0();
                        y0((U2.g.F) n10, c0968bF0);
                        R0();
                    } else if (n10 instanceof U2.g.T) {
                        U2.g.C0981p c0981p5 = e0Var.f8124s;
                        if (c0981p5 == null) {
                            c0981p5 = new U2.g.C0981p(100.0f, U2.g.d0.percent);
                        }
                        U2.g.C0981p c0981p6 = e0Var.f8125t;
                        if (c0981p6 == null) {
                            c0981p6 = new U2.g.C0981p(100.0f, U2.g.d0.percent);
                        }
                        U2.g.C0968b c0968bF1 = f0(null, null, c0981p5, c0981p6);
                        S0();
                        C0((U2.g.T) n10, c0968bF1);
                        R0();
                    } else {
                        A0(n10);
                    }
                    h0();
                    if (zM0) {
                        j0(e0Var);
                    }
                    U0(e0Var);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(String str, Object... objArr) {
        Log.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    private void F0(U2.g.J j10, boolean z10) {
        if (z10) {
            i0(j10);
        }
        Iterator it = j10.a().iterator();
        while (it.hasNext()) {
            A0((U2.g.N) it.next());
        }
        if (z10) {
            h0();
        }
    }

    private void G(U2.g.Y y10, StringBuilder sb2) {
        Iterator it = y10.f8055i.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            U2.g.N n10 = (U2.g.N) it.next();
            if (n10 instanceof U2.g.Y) {
                G((U2.g.Y) n10, sb2);
            } else if (n10 instanceof U2.g.c0) {
                sb2.append(T0(((U2.g.c0) n10).f8105c, z10, !it.hasNext()));
            }
            z10 = false;
        }
    }

    private void H(U2.g.AbstractC0975j abstractC0975j, String str) {
        U2.g.N n10 = abstractC0975j.f8076a.n(str);
        if (n10 == null) {
            Z0("Gradient reference '%s' not found", str);
            return;
        }
        if (!(n10 instanceof U2.g.AbstractC0975j)) {
            F("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (n10 == abstractC0975j) {
            F("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        U2.g.AbstractC0975j abstractC0975j2 = (U2.g.AbstractC0975j) n10;
        if (abstractC0975j.f8135i == null) {
            abstractC0975j.f8135i = abstractC0975j2.f8135i;
        }
        if (abstractC0975j.f8136j == null) {
            abstractC0975j.f8136j = abstractC0975j2.f8136j;
        }
        if (abstractC0975j.f8137k == null) {
            abstractC0975j.f8137k = abstractC0975j2.f8137k;
        }
        if (abstractC0975j.f8134h.isEmpty()) {
            abstractC0975j.f8134h = abstractC0975j2.f8134h;
        }
        try {
            if (abstractC0975j instanceof U2.g.M) {
                I((U2.g.M) abstractC0975j, (U2.g.M) n10);
            } else {
                J((U2.g.Q) abstractC0975j, (U2.g.Q) n10);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = abstractC0975j2.f8138l;
        if (str2 != null) {
            H(abstractC0975j, str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0101, code lost:
    
        if (r7 != 8) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void H0(U2.g.C0983r r12, U2.h.c r13) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U2.h.H0(U2.g$r, U2.h$c):void");
    }

    private void I(U2.g.M m10, U2.g.M m11) {
        if (m10.f8072m == null) {
            m10.f8072m = m11.f8072m;
        }
        if (m10.f8073n == null) {
            m10.f8073n = m11.f8073n;
        }
        if (m10.f8074o == null) {
            m10.f8074o = m11.f8074o;
        }
        if (m10.f8075p == null) {
            m10.f8075p = m11.f8075p;
        }
    }

    private void I0(U2.g.AbstractC0977l abstractC0977l) {
        U2.g.C0983r c0983r;
        U2.g.C0983r c0983r2;
        U2.g.C0983r c0983r3;
        List listK;
        int size;
        U2.g.E e10 = this.f8190d.f8226a;
        String str = e10.f8012x;
        if (str == null && e10.f8013y == null && e10.f8014z == null) {
            return;
        }
        if (str == null) {
            c0983r = null;
        } else {
            U2.g.N n10 = abstractC0977l.f8076a.n(str);
            if (n10 != null) {
                c0983r = (U2.g.C0983r) n10;
            } else {
                F("Marker reference '%s' not found", this.f8190d.f8226a.f8012x);
                c0983r = null;
            }
        }
        String str2 = this.f8190d.f8226a.f8013y;
        if (str2 == null) {
            c0983r2 = null;
        } else {
            U2.g.N n11 = abstractC0977l.f8076a.n(str2);
            if (n11 != null) {
                c0983r2 = (U2.g.C0983r) n11;
            } else {
                F("Marker reference '%s' not found", this.f8190d.f8226a.f8013y);
                c0983r2 = null;
            }
        }
        String str3 = this.f8190d.f8226a.f8014z;
        if (str3 == null) {
            c0983r3 = null;
        } else {
            U2.g.N n12 = abstractC0977l.f8076a.n(str3);
            if (n12 != null) {
                c0983r3 = (U2.g.C0983r) n12;
            } else {
                F("Marker reference '%s' not found", this.f8190d.f8226a.f8014z);
                c0983r3 = null;
            }
        }
        if (abstractC0977l instanceof U2.g.C0987v) {
            listK = new b(((U2.g.C0987v) abstractC0977l).f8171o).f();
        } else {
            listK = abstractC0977l instanceof U2.g.C0982q ? k((U2.g.C0982q) abstractC0977l) : l((U2.g.C0991z) abstractC0977l);
        }
        if (listK == null || (size = listK.size()) == 0) {
            return;
        }
        U2.g.E e11 = this.f8190d.f8226a;
        e11.f8014z = null;
        e11.f8013y = null;
        e11.f8012x = null;
        if (c0983r != null) {
            H0(c0983r, (c) listK.get(0));
        }
        if (c0983r2 != null && listK.size() > 2) {
            c cVarN0 = (c) listK.get(0);
            c cVar = (c) listK.get(1);
            int i10 = 1;
            while (i10 < size - 1) {
                i10++;
                c cVar2 = (c) listK.get(i10);
                cVarN0 = cVar.f8211e ? n0(cVarN0, cVar, cVar2) : cVar;
                H0(c0983r2, cVarN0);
                cVar = cVar2;
            }
        }
        if (c0983r3 != null) {
            H0(c0983r3, (c) listK.get(size - 1));
        }
    }

    private void J(U2.g.Q q10, U2.g.Q q11) {
        if (q10.f8079m == null) {
            q10.f8079m = q11.f8079m;
        }
        if (q10.f8080n == null) {
            q10.f8080n = q11.f8080n;
        }
        if (q10.f8081o == null) {
            q10.f8081o = q11.f8081o;
        }
        if (q10.f8082p == null) {
            q10.f8082p = q11.f8082p;
        }
        if (q10.f8083q == null) {
            q10.f8083q = q11.f8083q;
        }
    }

    private void J0(U2.g.C0984s c0984s, U2.g.K k10, U2.g.C0968b c0968b) {
        float f10;
        float fG;
        y("Mask render", new Object[0]);
        Boolean bool = c0984s.f8163o;
        if (bool == null || !bool.booleanValue()) {
            U2.g.C0981p c0981p = c0984s.f8167s;
            float fE = c0981p != null ? c0981p.e(this, 1.0f) : 1.2f;
            U2.g.C0981p c0981p2 = c0984s.f8168t;
            float fE2 = c0981p2 != null ? c0981p2.e(this, 1.0f) : 1.2f;
            f10 = fE * c0968b.f8099c;
            fG = fE2 * c0968b.f8100d;
        } else {
            U2.g.C0981p c0981p3 = c0984s.f8167s;
            f10 = c0981p3 != null ? c0981p3.f(this) : c0968b.f8099c;
            U2.g.C0981p c0981p4 = c0984s.f8168t;
            fG = c0981p4 != null ? c0981p4.g(this) : c0968b.f8100d;
        }
        if (f10 == 0.0f || fG == 0.0f) {
            return;
        }
        S0();
        C0172h c0172hM = M(c0984s);
        this.f8190d = c0172hM;
        c0172hM.f8226a.f8001m = Float.valueOf(1.0f);
        boolean zM0 = m0();
        this.f8187a.save();
        Boolean bool2 = c0984s.f8164p;
        if (bool2 != null && !bool2.booleanValue()) {
            this.f8187a.translate(c0968b.f8097a, c0968b.f8098b);
            this.f8187a.scale(c0968b.f8099c, c0968b.f8100d);
        }
        F0(c0984s, false);
        this.f8187a.restore();
        if (zM0) {
            k0(k10, c0968b);
        }
        R0();
    }

    private void K(U2.g.C0990y c0990y, String str) {
        U2.g.N n10 = c0990y.f8076a.n(str);
        if (n10 == null) {
            Z0("Pattern reference '%s' not found", str);
            return;
        }
        if (!(n10 instanceof U2.g.C0990y)) {
            F("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (n10 == c0990y) {
            F("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        U2.g.C0990y c0990y2 = (U2.g.C0990y) n10;
        if (c0990y.f8177q == null) {
            c0990y.f8177q = c0990y2.f8177q;
        }
        if (c0990y.f8178r == null) {
            c0990y.f8178r = c0990y2.f8178r;
        }
        if (c0990y.f8179s == null) {
            c0990y.f8179s = c0990y2.f8179s;
        }
        if (c0990y.f8180t == null) {
            c0990y.f8180t = c0990y2.f8180t;
        }
        if (c0990y.f8181u == null) {
            c0990y.f8181u = c0990y2.f8181u;
        }
        if (c0990y.f8182v == null) {
            c0990y.f8182v = c0990y2.f8182v;
        }
        if (c0990y.f8183w == null) {
            c0990y.f8183w = c0990y2.f8183w;
        }
        if (c0990y.f8055i.isEmpty()) {
            c0990y.f8055i = c0990y2.f8055i;
        }
        if (c0990y.f8084p == null) {
            c0990y.f8084p = c0990y2.f8084p;
        }
        if (c0990y.f8078o == null) {
            c0990y.f8078o = c0990y2.f8078o;
        }
        String str2 = c0990y2.f8184x;
        if (str2 != null) {
            K(c0990y, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void K0(U2.g.S s10) {
        Set setB;
        String language = Locale.getDefault().getLanguage();
        U2.g.g();
        for (U2.g.N n10 : s10.a()) {
            if (n10 instanceof U2.g.G) {
                U2.g.G g10 = (U2.g.G) n10;
                if (g10.c() == null && ((setB = g10.b()) == null || (!setB.isEmpty() && setB.contains(language)))) {
                    Set setG = g10.g();
                    if (setG != null) {
                        if (f8186i == null) {
                            V();
                        }
                        if (setG.isEmpty() || !f8186i.containsAll(setG)) {
                        }
                    }
                    Set setM = g10.m();
                    if (setM != null) {
                        setM.isEmpty();
                    } else {
                        Set setN = g10.n();
                        if (setN == null) {
                            A0(n10);
                            return;
                        }
                        setN.isEmpty();
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0160  */
    private void L(U2.g.K k10, Path path, U2.g.C0990y c0990y) {
        float f10;
        float fG;
        float fG2;
        float f11;
        boolean z10;
        boolean z11;
        Boolean bool = c0990y.f8177q;
        boolean z12 = bool != null && bool.booleanValue();
        String str = c0990y.f8184x;
        if (str != null) {
            K(c0990y, str);
        }
        if (z12) {
            U2.g.C0981p c0981p = c0990y.f8180t;
            f10 = c0981p != null ? c0981p.f(this) : 0.0f;
            U2.g.C0981p c0981p2 = c0990y.f8181u;
            fG2 = c0981p2 != null ? c0981p2.g(this) : 0.0f;
            U2.g.C0981p c0981p3 = c0990y.f8182v;
            f11 = c0981p3 != null ? c0981p3.f(this) : 0.0f;
            U2.g.C0981p c0981p4 = c0990y.f8183w;
            fG = c0981p4 != null ? c0981p4.g(this) : 0.0f;
        } else {
            U2.g.C0981p c0981p5 = c0990y.f8180t;
            float fE = c0981p5 != null ? c0981p5.e(this, 1.0f) : 0.0f;
            U2.g.C0981p c0981p6 = c0990y.f8181u;
            float fE2 = c0981p6 != null ? c0981p6.e(this, 1.0f) : 0.0f;
            U2.g.C0981p c0981p7 = c0990y.f8182v;
            float fE3 = c0981p7 != null ? c0981p7.e(this, 1.0f) : 0.0f;
            U2.g.C0981p c0981p8 = c0990y.f8183w;
            float fE4 = c0981p8 != null ? c0981p8.e(this, 1.0f) : 0.0f;
            U2.g.C0968b c0968b = k10.f8066h;
            float f12 = c0968b.f8097a;
            float f13 = c0968b.f8099c;
            f10 = (fE * f13) + f12;
            float f14 = c0968b.f8098b;
            float f15 = c0968b.f8100d;
            float f16 = fE3 * f13;
            fG = fE4 * f15;
            fG2 = (fE2 * f15) + f14;
            f11 = f16;
        }
        if (f11 == 0.0f || fG == 0.0f) {
            return;
        }
        U2.e eVar = c0990y.f8078o;
        if (eVar == null) {
            eVar = U2.e.f7933e;
        }
        S0();
        this.f8187a.clipPath(path);
        C0172h c0172h = new C0172h();
        V0(c0172h, U2.g.E.a());
        c0172h.f8226a.f8010v = Boolean.FALSE;
        this.f8190d = N(c0990y, c0172h);
        U2.g.C0968b c0968b2 = k10.f8066h;
        Matrix matrix = c0990y.f8179s;
        if (matrix != null) {
            this.f8187a.concat(matrix);
            Matrix matrix2 = new Matrix();
            if (c0990y.f8179s.invert(matrix2)) {
                U2.g.C0968b c0968b3 = k10.f8066h;
                float f17 = c0968b3.f8097a;
                float f18 = c0968b3.f8098b;
                float fB = c0968b3.b();
                z10 = false;
                U2.g.C0968b c0968b4 = k10.f8066h;
                z11 = true;
                float f19 = c0968b4.f8098b;
                float fB2 = c0968b4.b();
                float fC = k10.f8066h.c();
                U2.g.C0968b c0968b5 = k10.f8066h;
                float[] fArr = {f17, f18, fB, f19, fB2, fC, c0968b5.f8097a, c0968b5.c()};
                matrix2.mapPoints(fArr);
                float f20 = fArr[0];
                float f21 = fArr[1];
                RectF rectF = new RectF(f20, f21, f20, f21);
                for (int i10 = 2; i10 <= 6; i10 += 2) {
                    float f22 = fArr[i10];
                    if (f22 < rectF.left) {
                        rectF.left = f22;
                    }
                    if (f22 > rectF.right) {
                        rectF.right = f22;
                    }
                    float f23 = fArr[i10 + 1];
                    if (f23 < rectF.top) {
                        rectF.top = f23;
                    }
                    if (f23 > rectF.bottom) {
                        rectF.bottom = f23;
                    }
                }
                float f24 = rectF.left;
                float f25 = rectF.top;
                c0968b2 = new U2.g.C0968b(f24, f25, rectF.right - f24, rectF.bottom - f25);
            } else {
                z10 = false;
                z11 = true;
            }
        } else {
            z10 = false;
            z11 = true;
        }
        float fFloor = f10 + (((float) Math.floor((c0968b2.f8097a - f10) / f11)) * f11);
        float fB3 = c0968b2.b();
        float fC2 = c0968b2.c();
        U2.g.C0968b c0968b6 = new U2.g.C0968b(0.0f, 0.0f, f11, fG);
        boolean zM0 = m0();
        for (float fFloor2 = fG2 + (((float) Math.floor((c0968b2.f8098b - fG2) / fG)) * fG); fFloor2 < fC2; fFloor2 += fG) {
            float f26 = fFloor;
            while (f26 < fB3) {
                c0968b6.f8097a = f26;
                c0968b6.f8098b = fFloor2;
                S0();
                if (!this.f8190d.f8226a.f8010v.booleanValue()) {
                    O0(c0968b6.f8097a, c0968b6.f8098b, c0968b6.f8099c, c0968b6.f8100d);
                }
                U2.g.C0968b c0968b7 = c0990y.f8084p;
                if (c0968b7 != null) {
                    this.f8187a.concat(o(c0968b6, c0968b7, eVar));
                } else {
                    Boolean bool2 = c0990y.f8178r;
                    boolean z13 = (bool2 == null || bool2.booleanValue()) ? z11 : z10;
                    this.f8187a.translate(f26, fFloor2);
                    if (!z13) {
                        Canvas canvas = this.f8187a;
                        U2.g.C0968b c0968b8 = k10.f8066h;
                        canvas.scale(c0968b8.f8099c, c0968b8.f8100d);
                    }
                }
                Iterator it = c0990y.f8055i.iterator();
                while (it.hasNext()) {
                    A0((U2.g.N) it.next());
                }
                R0();
                f26 += f11;
                fB3 = fB3;
            }
        }
        if (zM0) {
            j0(c0990y);
        }
        R0();
    }

    private void L0(U2.g.Z z10) {
        y("TextPath render", new Object[0]);
        W0(this.f8190d, z10);
        if (A() && Y0()) {
            U2.g.N n10 = z10.f8076a.n(z10.f8089o);
            if (n10 == null) {
                F("TextPath reference '%s' not found", z10.f8089o);
                return;
            }
            U2.g.C0987v c0987v = (U2.g.C0987v) n10;
            Path pathF = new d(c0987v.f8171o).f();
            Matrix matrix = c0987v.f8143n;
            if (matrix != null) {
                pathF.transform(matrix);
            }
            PathMeasure pathMeasure = new PathMeasure(pathF, false);
            U2.g.C0981p c0981p = z10.f8090p;
            float fE = c0981p != null ? c0981p.e(this, pathMeasure.getLength()) : 0.0f;
            U2.g.E.f fVarO = O();
            if (fVarO != U2.g.E.f.Start) {
                float fN = n(z10);
                if (fVarO == U2.g.E.f.Middle) {
                    fN /= 2.0f;
                }
                fE -= fN;
            }
            r((U2.g.K) z10.e());
            boolean zM0 = m0();
            E(z10, new e(pathF, fE, 0.0f));
            if (zM0) {
                j0(z10);
            }
        }
    }

    private C0172h M(U2.g.N n10) {
        C0172h c0172h = new C0172h();
        V0(c0172h, U2.g.E.a());
        return N(n10, c0172h);
    }

    private boolean M0() {
        return this.f8190d.f8226a.f8001m.floatValue() < 1.0f || this.f8190d.f8226a.f7982G != null;
    }

    private C0172h N(U2.g.N n10, C0172h c0172h) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (n10 instanceof U2.g.L) {
                arrayList.add(0, (U2.g.L) n10);
            }
            Object obj = n10.f8077b;
            if (obj == null) {
                break;
            }
            n10 = (U2.g.N) obj;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            W0(c0172h, (U2.g.L) it.next());
        }
        C0172h c0172h2 = this.f8190d;
        c0172h.f8232g = c0172h2.f8232g;
        c0172h.f8231f = c0172h2.f8231f;
        return c0172h;
    }

    private void N0() {
        this.f8190d = new C0172h();
        this.f8191e = new Stack();
        V0(this.f8190d, U2.g.E.a());
        C0172h c0172h = this.f8190d;
        c0172h.f8231f = null;
        c0172h.f8233h = false;
        this.f8191e.push(new C0172h(c0172h));
        this.f8193g = new Stack();
        this.f8192f = new Stack();
    }

    private U2.g.E.f O() {
        U2.g.E.f fVar;
        U2.g.E e10 = this.f8190d.f8226a;
        if (e10.f8008t == U2.g.E.h.LTR || (fVar = e10.f8009u) == U2.g.E.f.Middle) {
            return e10.f8009u;
        }
        U2.g.E.f fVar2 = U2.g.E.f.Start;
        return fVar == fVar2 ? U2.g.E.f.End : fVar2;
    }

    private void O0(float f10, float f11, float f12, float f13) {
        float f14 = f12 + f10;
        float fG = f13 + f11;
        U2.g.C0969c c0969c = this.f8190d.f8226a.f8011w;
        if (c0969c != null) {
            f10 += c0969c.f8104d.f(this);
            f11 += this.f8190d.f8226a.f8011w.f8101a.g(this);
            f14 -= this.f8190d.f8226a.f8011w.f8102b.f(this);
            fG -= this.f8190d.f8226a.f8011w.f8103c.g(this);
        }
        this.f8187a.clipRect(f10, f11, f14, fG);
    }

    private Path.FillType P() {
        U2.g.E.a aVar = this.f8190d.f8226a.f7981F;
        return (aVar == null || aVar != U2.g.E.a.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    private void P0(C0172h c0172h, boolean z10, U2.g.O o10) {
        int i10;
        U2.g.E e10 = c0172h.f8226a;
        float fFloatValue = (z10 ? e10.f7992d : e10.f7994f).floatValue();
        if (o10 instanceof U2.g.C0972f) {
            i10 = ((U2.g.C0972f) o10).f8128a;
        } else if (!(o10 instanceof U2.g.C0171g)) {
            return;
        } else {
            i10 = c0172h.f8226a.f8002n.f8128a;
        }
        int iX = x(i10, fFloatValue);
        if (z10) {
            c0172h.f8229d.setColor(iX);
        } else {
            c0172h.f8230e.setColor(iX);
        }
    }

    private void Q0(boolean z10, U2.g.C c10) {
        if (z10) {
            if (W(c10.f8069e, 2147483648L)) {
                C0172h c0172h = this.f8190d;
                U2.g.E e10 = c0172h.f8226a;
                U2.g.O o10 = c10.f8069e.f7983H;
                e10.f7990b = o10;
                c0172h.f8227b = o10 != null;
            }
            if (W(c10.f8069e, 4294967296L)) {
                this.f8190d.f8226a.f7992d = c10.f8069e.f7984I;
            }
            if (W(c10.f8069e, 6442450944L)) {
                C0172h c0172h2 = this.f8190d;
                P0(c0172h2, z10, c0172h2.f8226a.f7990b);
                return;
            }
            return;
        }
        if (W(c10.f8069e, 2147483648L)) {
            C0172h c0172h3 = this.f8190d;
            U2.g.E e11 = c0172h3.f8226a;
            U2.g.O o11 = c10.f8069e.f7983H;
            e11.f7993e = o11;
            c0172h3.f8228c = o11 != null;
        }
        if (W(c10.f8069e, 4294967296L)) {
            this.f8190d.f8226a.f7994f = c10.f8069e.f7984I;
        }
        if (W(c10.f8069e, 6442450944L)) {
            C0172h c0172h4 = this.f8190d;
            P0(c0172h4, z10, c0172h4.f8226a.f7993e);
        }
    }

    private void R0() {
        this.f8187a.restore();
        this.f8190d = (C0172h) this.f8191e.pop();
    }

    private void S0() {
        this.f8187a.save();
        this.f8191e.push(this.f8190d);
        this.f8190d = new C0172h(this.f8190d);
    }

    private String T0(String str, boolean z10, boolean z11) {
        if (this.f8190d.f8233h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z10) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z11) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    private Path.FillType U() {
        U2.g.E.a aVar = this.f8190d.f8226a.f7991c;
        return (aVar == null || aVar != U2.g.E.a.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    private void U0(U2.g.K k10) {
        if (k10.f8077b == null || k10.f8066h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (((Matrix) this.f8193g.peek()).invert(matrix)) {
            U2.g.C0968b c0968b = k10.f8066h;
            float f10 = c0968b.f8097a;
            float f11 = c0968b.f8098b;
            float fB = c0968b.b();
            U2.g.C0968b c0968b2 = k10.f8066h;
            float f12 = c0968b2.f8098b;
            float fB2 = c0968b2.b();
            float fC = k10.f8066h.c();
            U2.g.C0968b c0968b3 = k10.f8066h;
            float[] fArr = {f10, f11, fB, f12, fB2, fC, c0968b3.f8097a, c0968b3.c()};
            matrix.preConcat(this.f8187a.getMatrix());
            matrix.mapPoints(fArr);
            float f13 = fArr[0];
            float f14 = fArr[1];
            RectF rectF = new RectF(f13, f14, f13, f14);
            for (int i10 = 2; i10 <= 6; i10 += 2) {
                float f15 = fArr[i10];
                if (f15 < rectF.left) {
                    rectF.left = f15;
                }
                if (f15 > rectF.right) {
                    rectF.right = f15;
                }
                float f16 = fArr[i10 + 1];
                if (f16 < rectF.top) {
                    rectF.top = f16;
                }
                if (f16 > rectF.bottom) {
                    rectF.bottom = f16;
                }
            }
            U2.g.K k11 = (U2.g.K) this.f8192f.peek();
            U2.g.C0968b c0968b4 = k11.f8066h;
            if (c0968b4 == null) {
                k11.f8066h = U2.g.C0968b.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
            } else {
                c0968b4.d(U2.g.C0968b.a(rectF.left, rectF.top, rectF.right, rectF.bottom));
            }
        }
    }

    private static synchronized void V() {
        HashSet hashSet = new HashSet();
        f8186i = hashSet;
        hashSet.add("Structure");
        f8186i.add("BasicStructure");
        f8186i.add("ConditionalProcessing");
        f8186i.add("Image");
        f8186i.add("Style");
        f8186i.add("ViewportAttribute");
        f8186i.add("Shape");
        f8186i.add("BasicText");
        f8186i.add("PaintAttribute");
        f8186i.add("BasicPaintAttribute");
        f8186i.add("OpacityAttribute");
        f8186i.add("BasicGraphicsAttribute");
        f8186i.add("Marker");
        f8186i.add("Gradient");
        f8186i.add("Pattern");
        f8186i.add("Clip");
        f8186i.add("BasicClip");
        f8186i.add("Mask");
        f8186i.add("View");
    }

    private void V0(C0172h c0172h, U2.g.E e10) {
        if (W(e10, 4096L)) {
            c0172h.f8226a.f8002n = e10.f8002n;
        }
        if (W(e10, 2048L)) {
            c0172h.f8226a.f8001m = e10.f8001m;
        }
        if (W(e10, 1L)) {
            c0172h.f8226a.f7990b = e10.f7990b;
            U2.g.O o10 = e10.f7990b;
            c0172h.f8227b = (o10 == null || o10 == U2.g.C0972f.f8127c) ? false : true;
        }
        if (W(e10, 4L)) {
            c0172h.f8226a.f7992d = e10.f7992d;
        }
        if (W(e10, 6149L)) {
            P0(c0172h, true, c0172h.f8226a.f7990b);
        }
        if (W(e10, 2L)) {
            c0172h.f8226a.f7991c = e10.f7991c;
        }
        if (W(e10, 8L)) {
            c0172h.f8226a.f7993e = e10.f7993e;
            U2.g.O o11 = e10.f7993e;
            c0172h.f8228c = (o11 == null || o11 == U2.g.C0972f.f8127c) ? false : true;
        }
        if (W(e10, 16L)) {
            c0172h.f8226a.f7994f = e10.f7994f;
        }
        if (W(e10, 6168L)) {
            P0(c0172h, false, c0172h.f8226a.f7993e);
        }
        if (W(e10, 34359738368L)) {
            c0172h.f8226a.f7987S = e10.f7987S;
        }
        if (W(e10, 32L)) {
            U2.g.E e11 = c0172h.f8226a;
            U2.g.C0981p c0981p = e10.f7995g;
            e11.f7995g = c0981p;
            c0172h.f8230e.setStrokeWidth(c0981p.c(this));
        }
        if (W(e10, 64L)) {
            c0172h.f8226a.f7996h = e10.f7996h;
            int i10 = a.f8196b[e10.f7996h.ordinal()];
            if (i10 == 1) {
                c0172h.f8230e.setStrokeCap(Paint.Cap.BUTT);
            } else if (i10 == 2) {
                c0172h.f8230e.setStrokeCap(Paint.Cap.ROUND);
            } else if (i10 == 3) {
                c0172h.f8230e.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (W(e10, 128L)) {
            c0172h.f8226a.f7997i = e10.f7997i;
            int i11 = a.f8197c[e10.f7997i.ordinal()];
            if (i11 == 1) {
                c0172h.f8230e.setStrokeJoin(Paint.Join.MITER);
            } else if (i11 == 2) {
                c0172h.f8230e.setStrokeJoin(Paint.Join.ROUND);
            } else if (i11 == 3) {
                c0172h.f8230e.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (W(e10, 256L)) {
            c0172h.f8226a.f7998j = e10.f7998j;
            c0172h.f8230e.setStrokeMiter(e10.f7998j.floatValue());
        }
        if (W(e10, 512L)) {
            c0172h.f8226a.f7999k = e10.f7999k;
        }
        if (W(e10, 1024L)) {
            c0172h.f8226a.f8000l = e10.f8000l;
        }
        Typeface typefaceT = null;
        if (W(e10, 1536L)) {
            U2.g.C0981p[] c0981pArr = c0172h.f8226a.f7999k;
            if (c0981pArr == null) {
                c0172h.f8230e.setPathEffect(null);
            } else {
                int length = c0981pArr.length;
                int i12 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i12];
                float f10 = 0.0f;
                for (int i13 = 0; i13 < i12; i13++) {
                    float fC = c0172h.f8226a.f7999k[i13 % length].c(this);
                    fArr[i13] = fC;
                    f10 += fC;
                }
                if (f10 == 0.0f) {
                    c0172h.f8230e.setPathEffect(null);
                } else {
                    float fC2 = c0172h.f8226a.f8000l.c(this);
                    if (fC2 < 0.0f) {
                        fC2 = (fC2 % f10) + f10;
                    }
                    c0172h.f8230e.setPathEffect(new DashPathEffect(fArr, fC2));
                }
            }
        }
        if (W(e10, 16384L)) {
            float fQ = Q();
            c0172h.f8226a.f8004p = e10.f8004p;
            c0172h.f8229d.setTextSize(e10.f8004p.e(this, fQ));
            c0172h.f8230e.setTextSize(e10.f8004p.e(this, fQ));
        }
        if (W(e10, 8192L)) {
            c0172h.f8226a.f8003o = e10.f8003o;
        }
        if (W(e10, 32768L)) {
            if (e10.f8005q.intValue() == -1 && c0172h.f8226a.f8005q.intValue() > 100) {
                U2.g.E e12 = c0172h.f8226a;
                e12.f8005q = Integer.valueOf(e12.f8005q.intValue() - 100);
            } else if (e10.f8005q.intValue() != 1 || c0172h.f8226a.f8005q.intValue() >= 900) {
                c0172h.f8226a.f8005q = e10.f8005q;
            } else {
                U2.g.E e13 = c0172h.f8226a;
                e13.f8005q = Integer.valueOf(e13.f8005q.intValue() + 100);
            }
        }
        if (W(e10, 65536L)) {
            c0172h.f8226a.f8006r = e10.f8006r;
        }
        if (W(e10, 106496L)) {
            if (c0172h.f8226a.f8003o != null && this.f8189c != null) {
                U2.g.g();
                for (String str : c0172h.f8226a.f8003o) {
                    U2.g.E e14 = c0172h.f8226a;
                    typefaceT = t(str, e14.f8005q, e14.f8006r);
                    if (typefaceT != null) {
                        break;
                    }
                }
            }
            if (typefaceT == null) {
                U2.g.E e15 = c0172h.f8226a;
                typefaceT = t("serif", e15.f8005q, e15.f8006r);
            }
            c0172h.f8229d.setTypeface(typefaceT);
            c0172h.f8230e.setTypeface(typefaceT);
        }
        if (W(e10, 131072L)) {
            c0172h.f8226a.f8007s = e10.f8007s;
            Paint paint = c0172h.f8229d;
            U2.g.E.EnumC0170g enumC0170g = e10.f8007s;
            U2.g.E.EnumC0170g enumC0170g2 = U2.g.E.EnumC0170g.LineThrough;
            paint.setStrikeThruText(enumC0170g == enumC0170g2);
            Paint paint2 = c0172h.f8229d;
            U2.g.E.EnumC0170g enumC0170g3 = e10.f8007s;
            U2.g.E.EnumC0170g enumC0170g4 = U2.g.E.EnumC0170g.Underline;
            paint2.setUnderlineText(enumC0170g3 == enumC0170g4);
            c0172h.f8230e.setStrikeThruText(e10.f8007s == enumC0170g2);
            c0172h.f8230e.setUnderlineText(e10.f8007s == enumC0170g4);
        }
        if (W(e10, 68719476736L)) {
            c0172h.f8226a.f8008t = e10.f8008t;
        }
        if (W(e10, 262144L)) {
            c0172h.f8226a.f8009u = e10.f8009u;
        }
        if (W(e10, 524288L)) {
            c0172h.f8226a.f8010v = e10.f8010v;
        }
        if (W(e10, 2097152L)) {
            c0172h.f8226a.f8012x = e10.f8012x;
        }
        if (W(e10, 4194304L)) {
            c0172h.f8226a.f8013y = e10.f8013y;
        }
        if (W(e10, 8388608L)) {
            c0172h.f8226a.f8014z = e10.f8014z;
        }
        if (W(e10, 16777216L)) {
            c0172h.f8226a.f7976A = e10.f7976A;
        }
        if (W(e10, 33554432L)) {
            c0172h.f8226a.f7977B = e10.f7977B;
        }
        if (W(e10, SentryOptions.MAX_EVENT_SIZE_BYTES)) {
            c0172h.f8226a.f8011w = e10.f8011w;
        }
        if (W(e10, 268435456L)) {
            c0172h.f8226a.f7980E = e10.f7980E;
        }
        if (W(e10, 536870912L)) {
            c0172h.f8226a.f7981F = e10.f7981F;
        }
        if (W(e10, 1073741824L)) {
            c0172h.f8226a.f7982G = e10.f7982G;
        }
        if (W(e10, 67108864L)) {
            c0172h.f8226a.f7978C = e10.f7978C;
        }
        if (W(e10, 134217728L)) {
            c0172h.f8226a.f7979D = e10.f7979D;
        }
        if (W(e10, 8589934592L)) {
            c0172h.f8226a.f7985Q = e10.f7985Q;
        }
        if (W(e10, 17179869184L)) {
            c0172h.f8226a.f7986R = e10.f7986R;
        }
        if (W(e10, 137438953472L)) {
            c0172h.f8226a.f7988T = e10.f7988T;
        }
    }

    private boolean W(U2.g.E e10, long j10) {
        return (e10.f7989a & j10) != 0;
    }

    private void W0(C0172h c0172h, U2.g.L l10) {
        c0172h.f8226a.b(l10.f8077b == null);
        U2.g.E e10 = l10.f8069e;
        if (e10 != null) {
            V0(c0172h, e10);
        }
        if (this.f8189c.j()) {
            for (U2.b.p pVar : this.f8189c.d()) {
                if (U2.b.l(this.f8194h, pVar.f7912a, l10)) {
                    V0(c0172h, pVar.f7913b);
                }
            }
        }
        U2.g.E e11 = l10.f8070f;
        if (e11 != null) {
            V0(c0172h, e11);
        }
    }

    private void X(boolean z10, U2.g.C0968b c0968b, U2.g.M m10) {
        float fE;
        float f10;
        float fE2;
        float f11;
        String str = m10.f8138l;
        if (str != null) {
            H(m10, str);
        }
        Boolean bool = m10.f8135i;
        int i10 = 0;
        boolean z11 = bool != null && bool.booleanValue();
        C0172h c0172h = this.f8190d;
        Paint paint = z10 ? c0172h.f8229d : c0172h.f8230e;
        if (z11) {
            U2.g.C0968b c0968bS = S();
            U2.g.C0981p c0981p = m10.f8072m;
            float f12 = c0981p != null ? c0981p.f(this) : 0.0f;
            U2.g.C0981p c0981p2 = m10.f8073n;
            fE = c0981p2 != null ? c0981p2.g(this) : 0.0f;
            U2.g.C0981p c0981p3 = m10.f8074o;
            float f13 = c0981p3 != null ? c0981p3.f(this) : c0968bS.f8099c;
            U2.g.C0981p c0981p4 = m10.f8075p;
            f11 = f13;
            f10 = f12;
            fE2 = c0981p4 != null ? c0981p4.g(this) : 0.0f;
        } else {
            U2.g.C0981p c0981p5 = m10.f8072m;
            float fE3 = c0981p5 != null ? c0981p5.e(this, 1.0f) : 0.0f;
            U2.g.C0981p c0981p6 = m10.f8073n;
            fE = c0981p6 != null ? c0981p6.e(this, 1.0f) : 0.0f;
            U2.g.C0981p c0981p7 = m10.f8074o;
            float fE4 = c0981p7 != null ? c0981p7.e(this, 1.0f) : 1.0f;
            U2.g.C0981p c0981p8 = m10.f8075p;
            f10 = fE3;
            fE2 = c0981p8 != null ? c0981p8.e(this, 1.0f) : 0.0f;
            f11 = fE4;
        }
        float f14 = fE;
        S0();
        this.f8190d = M(m10);
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(c0968b.f8097a, c0968b.f8098b);
            matrix.preScale(c0968b.f8099c, c0968b.f8100d);
        }
        Matrix matrix2 = m10.f8136j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = m10.f8134h.size();
        if (size == 0) {
            R0();
            if (z10) {
                this.f8190d.f8227b = false;
                return;
            } else {
                this.f8190d.f8228c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator it = m10.f8134h.iterator();
        float f15 = -1.0f;
        while (it.hasNext()) {
            U2.g.D d10 = (U2.g.D) ((U2.g.N) it.next());
            Float f16 = d10.f7975h;
            float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
            if (i10 == 0 || fFloatValue >= f15) {
                fArr[i10] = fFloatValue;
                f15 = fFloatValue;
            } else {
                fArr[i10] = f15;
            }
            S0();
            W0(this.f8190d, d10);
            U2.g.E e10 = this.f8190d.f8226a;
            U2.g.C0972f c0972f = (U2.g.C0972f) e10.f7978C;
            if (c0972f == null) {
                c0972f = U2.g.C0972f.f8126b;
            }
            iArr[i10] = x(c0972f.f8128a, e10.f7979D.floatValue());
            i10++;
            R0();
        }
        if ((f10 == f11 && f14 == fE2) || size == 1) {
            R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        U2.g.EnumC0976k enumC0976k = m10.f8137k;
        if (enumC0976k != null) {
            if (enumC0976k == U2.g.EnumC0976k.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (enumC0976k == U2.g.EnumC0976k.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        R0();
        LinearGradient linearGradient = new LinearGradient(f10, f14, f11, fE2, iArr, fArr, tileMode2);
        linearGradient.setLocalMatrix(matrix);
        paint.setShader(linearGradient);
        paint.setAlpha(w(this.f8190d.f8226a.f7992d.floatValue()));
    }

    private void X0() {
        int iX;
        U2.g.E e10 = this.f8190d.f8226a;
        U2.g.O o10 = e10.f7985Q;
        if (o10 instanceof U2.g.C0972f) {
            iX = ((U2.g.C0972f) o10).f8128a;
        } else if (!(o10 instanceof U2.g.C0171g)) {
            return;
        } else {
            iX = e10.f8002n.f8128a;
        }
        Float f10 = e10.f7986R;
        if (f10 != null) {
            iX = x(iX, f10.floatValue());
        }
        this.f8187a.drawColor(iX);
    }

    private Path Y(U2.g.C0970d c0970d) {
        U2.g.C0981p c0981p = c0970d.f8107o;
        float f10 = c0981p != null ? c0981p.f(this) : 0.0f;
        U2.g.C0981p c0981p2 = c0970d.f8108p;
        float fG = c0981p2 != null ? c0981p2.g(this) : 0.0f;
        float fC = c0970d.f8109q.c(this);
        float f11 = f10 - fC;
        float f12 = fG - fC;
        float f13 = f10 + fC;
        float f14 = fG + fC;
        if (c0970d.f8066h == null) {
            float f15 = 2.0f * fC;
            c0970d.f8066h = new U2.g.C0968b(f11, f12, f15, f15);
        }
        float f16 = fC * 0.5522848f;
        Path path = new Path();
        path.moveTo(f10, f12);
        float f17 = f10 + f16;
        float f18 = fG - f16;
        path.cubicTo(f17, f12, f13, f18, f13, fG);
        float f19 = fG + f16;
        path.cubicTo(f13, f19, f17, f14, f10, f14);
        float f20 = f10 - f16;
        path.cubicTo(f20, f14, f11, f19, f11, fG);
        path.cubicTo(f11, f18, f20, f12, f10, f12);
        path.close();
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Y0() {
        Boolean bool = this.f8190d.f8226a.f7977B;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private Path Z(U2.g.C0974i c0974i) {
        U2.g.C0981p c0981p = c0974i.f8130o;
        float f10 = c0981p != null ? c0981p.f(this) : 0.0f;
        U2.g.C0981p c0981p2 = c0974i.f8131p;
        float fG = c0981p2 != null ? c0981p2.g(this) : 0.0f;
        float f11 = c0974i.f8132q.f(this);
        float fG2 = c0974i.f8133r.g(this);
        float f12 = f10 - f11;
        float f13 = fG - fG2;
        float f14 = f10 + f11;
        float f15 = fG + fG2;
        if (c0974i.f8066h == null) {
            c0974i.f8066h = new U2.g.C0968b(f12, f13, f11 * 2.0f, 2.0f * fG2);
        }
        float f16 = f11 * 0.5522848f;
        float f17 = fG2 * 0.5522848f;
        Path path = new Path();
        path.moveTo(f10, f13);
        float f18 = f10 + f16;
        float f19 = fG - f17;
        path.cubicTo(f18, f13, f14, f19, f14, fG);
        float f20 = fG + f17;
        path.cubicTo(f14, f20, f18, f15, f10, f15);
        float f21 = f10 - f16;
        path.cubicTo(f21, f15, f12, f20, f12, fG);
        path.cubicTo(f12, f19, f21, f13, f10, f13);
        path.close();
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Z0(String str, Object... objArr) {
        Log.w("SVGAndroidRenderer", String.format(str, objArr));
    }

    private Path a0(U2.g.C0982q c0982q) {
        U2.g.C0981p c0981p = c0982q.f8153o;
        float f10 = c0981p == null ? 0.0f : c0981p.f(this);
        U2.g.C0981p c0981p2 = c0982q.f8154p;
        float fG = c0981p2 == null ? 0.0f : c0981p2.g(this);
        U2.g.C0981p c0981p3 = c0982q.f8155q;
        float f11 = c0981p3 == null ? 0.0f : c0981p3.f(this);
        U2.g.C0981p c0981p4 = c0982q.f8156r;
        float fG2 = c0981p4 != null ? c0981p4.g(this) : 0.0f;
        if (c0982q.f8066h == null) {
            c0982q.f8066h = new U2.g.C0968b(Math.min(f10, f11), Math.min(fG, fG2), Math.abs(f11 - f10), Math.abs(fG2 - fG));
        }
        Path path = new Path();
        path.moveTo(f10, fG);
        path.lineTo(f11, fG2);
        return path;
    }

    private Path b0(U2.g.C0991z c0991z) {
        Path path = new Path();
        float[] fArr = c0991z.f8185o;
        path.moveTo(fArr[0], fArr[1]);
        int i10 = 2;
        while (true) {
            float[] fArr2 = c0991z.f8185o;
            if (i10 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i10], fArr2[i10 + 1]);
            i10 += 2;
        }
        if (c0991z instanceof U2.g.A) {
            path.close();
        }
        if (c0991z.f8066h == null) {
            c0991z.f8066h = m(path);
        }
        return path;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    private Path c0(U2.g.B b10) {
        float f10;
        float fG;
        float fMin;
        U2.g.C0981p c0981p;
        float f11;
        U2.g.C0981p c0981p2;
        float fG2;
        float f12;
        float fG3;
        float f13;
        float f14;
        Path path;
        U2.g.C0981p c0981p3 = b10.f7973s;
        if (c0981p3 == null && b10.f7974t == null) {
            f10 = 0.0f;
        } else {
            if (c0981p3 != null) {
                if (b10.f7974t == null) {
                    f10 = c0981p3.f(this);
                } else {
                    f10 = c0981p3.f(this);
                    fG = b10.f7974t.g(this);
                }
                fMin = Math.min(f10, b10.f7971q.f(this) / 2.0f);
                float fMin2 = Math.min(fG, b10.f7972r.g(this) / 2.0f);
                c0981p = b10.f7969o;
                if (c0981p != null) {
                    f11 = c0981p.f(this);
                } else {
                    f11 = 0.0f;
                }
                c0981p2 = b10.f7970p;
                if (c0981p2 != null) {
                    fG2 = c0981p2.g(this);
                } else {
                    fG2 = 0.0f;
                }
                f12 = b10.f7971q.f(this);
                fG3 = b10.f7972r.g(this);
                if (b10.f8066h == null) {
                    b10.f8066h = new U2.g.C0968b(f11, fG2, f12, fG3);
                }
                f13 = f12 + f11;
                f14 = fG2 + fG3;
                path = new Path();
                if (fMin != 0.0f || fMin2 == 0.0f) {
                    path.moveTo(f11, fG2);
                    path.lineTo(f13, fG2);
                    path.lineTo(f13, f14);
                    path.lineTo(f11, f14);
                    path.lineTo(f11, fG2);
                } else {
                    float f15 = fMin * 0.5522848f;
                    float f16 = 0.5522848f * fMin2;
                    float f17 = fG2 + fMin2;
                    path.moveTo(f11, f17);
                    float f18 = f17 - f16;
                    float f19 = f11 + fMin;
                    float f20 = f19 - f15;
                    path.cubicTo(f11, f18, f20, fG2, f19, fG2);
                    float f21 = f13 - fMin;
                    path.lineTo(f21, fG2);
                    float f22 = f21 + f15;
                    path.cubicTo(f22, fG2, f13, f18, f13, f17);
                    float f23 = f14 - fMin2;
                    path.lineTo(f13, f23);
                    float f24 = f23 + f16;
                    path.cubicTo(f13, f24, f22, f14, f21, f14);
                    path.lineTo(f19, f14);
                    float f25 = f11;
                    path.cubicTo(f20, f14, f25, f24, f11, f23);
                    path.lineTo(f25, f17);
                }
                path.close();
                return path;
            }
            f10 = b10.f7974t.g(this);
        }
        fG = f10;
        fMin = Math.min(f10, b10.f7971q.f(this) / 2.0f);
        float fMin3 = Math.min(fG, b10.f7972r.g(this) / 2.0f);
        c0981p = b10.f7969o;
        if (c0981p != null) {
            f11 = c0981p.f(this);
        } else {
            f11 = 0.0f;
        }
        c0981p2 = b10.f7970p;
        if (c0981p2 != null) {
            fG2 = c0981p2.g(this);
        } else {
            fG2 = 0.0f;
        }
        f12 = b10.f7971q.f(this);
        fG3 = b10.f7972r.g(this);
        if (b10.f8066h == null) {
            b10.f8066h = new U2.g.C0968b(f11, fG2, f12, fG3);
        }
        f13 = f12 + f11;
        f14 = fG2 + fG3;
        path = new Path();
        if (fMin != 0.0f) {
            path.moveTo(f11, fG2);
            path.lineTo(f13, fG2);
            path.lineTo(f13, f14);
            path.lineTo(f11, f14);
            path.lineTo(f11, fG2);
        } else {
            path.moveTo(f11, fG2);
            path.lineTo(f13, fG2);
            path.lineTo(f13, f14);
            path.lineTo(f11, f14);
            path.lineTo(f11, fG2);
        }
        path.close();
        return path;
    }

    private Path d0(U2.g.W w10) {
        List list = w10.f8093o;
        float fG = 0.0f;
        float f10 = (list == null || list.size() == 0) ? 0.0f : ((U2.g.C0981p) w10.f8093o.get(0)).f(this);
        List list2 = w10.f8094p;
        float fG2 = (list2 == null || list2.size() == 0) ? 0.0f : ((U2.g.C0981p) w10.f8094p.get(0)).g(this);
        List list3 = w10.f8095q;
        float f11 = (list3 == null || list3.size() == 0) ? 0.0f : ((U2.g.C0981p) w10.f8095q.get(0)).f(this);
        List list4 = w10.f8096r;
        if (list4 != null && list4.size() != 0) {
            fG = ((U2.g.C0981p) w10.f8096r.get(0)).g(this);
        }
        if (this.f8190d.f8226a.f8009u != U2.g.E.f.Start) {
            float fN = n(w10);
            if (this.f8190d.f8226a.f8009u == U2.g.E.f.Middle) {
                fN /= 2.0f;
            }
            f10 -= fN;
        }
        if (w10.f8066h == null) {
            i iVar = new i(f10, fG2);
            E(w10, iVar);
            RectF rectF = iVar.f8237d;
            w10.f8066h = new U2.g.C0968b(rectF.left, rectF.top, rectF.width(), iVar.f8237d.height());
        }
        Path path = new Path();
        E(w10, new g(f10 + f11, fG2 + fG, path));
        return path;
    }

    private void e0(boolean z10, U2.g.C0968b c0968b, U2.g.Q q10) {
        float f10;
        float fE;
        float f11;
        String str = q10.f8138l;
        if (str != null) {
            H(q10, str);
        }
        Boolean bool = q10.f8135i;
        int i10 = 0;
        boolean z11 = bool != null && bool.booleanValue();
        C0172h c0172h = this.f8190d;
        Paint paint = z10 ? c0172h.f8229d : c0172h.f8230e;
        if (z11) {
            U2.g.C0981p c0981p = new U2.g.C0981p(50.0f, U2.g.d0.percent);
            U2.g.C0981p c0981p2 = q10.f8079m;
            float f12 = c0981p2 != null ? c0981p2.f(this) : c0981p.f(this);
            U2.g.C0981p c0981p3 = q10.f8080n;
            float fG = c0981p3 != null ? c0981p3.g(this) : c0981p.g(this);
            U2.g.C0981p c0981p4 = q10.f8081o;
            fE = c0981p4 != null ? c0981p4.c(this) : c0981p.c(this);
            f10 = f12;
            f11 = fG;
        } else {
            U2.g.C0981p c0981p5 = q10.f8079m;
            float fE2 = c0981p5 != null ? c0981p5.e(this, 1.0f) : 0.5f;
            U2.g.C0981p c0981p6 = q10.f8080n;
            float fE3 = c0981p6 != null ? c0981p6.e(this, 1.0f) : 0.5f;
            U2.g.C0981p c0981p7 = q10.f8081o;
            f10 = fE2;
            fE = c0981p7 != null ? c0981p7.e(this, 1.0f) : 0.5f;
            f11 = fE3;
        }
        S0();
        this.f8190d = M(q10);
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(c0968b.f8097a, c0968b.f8098b);
            matrix.preScale(c0968b.f8099c, c0968b.f8100d);
        }
        Matrix matrix2 = q10.f8136j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = q10.f8134h.size();
        if (size == 0) {
            R0();
            if (z10) {
                this.f8190d.f8227b = false;
                return;
            } else {
                this.f8190d.f8228c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator it = q10.f8134h.iterator();
        float f13 = -1.0f;
        while (it.hasNext()) {
            U2.g.D d10 = (U2.g.D) ((U2.g.N) it.next());
            Float f14 = d10.f7975h;
            float fFloatValue = f14 != null ? f14.floatValue() : 0.0f;
            if (i10 == 0 || fFloatValue >= f13) {
                fArr[i10] = fFloatValue;
                f13 = fFloatValue;
            } else {
                fArr[i10] = f13;
            }
            S0();
            W0(this.f8190d, d10);
            U2.g.E e10 = this.f8190d.f8226a;
            U2.g.C0972f c0972f = (U2.g.C0972f) e10.f7978C;
            if (c0972f == null) {
                c0972f = U2.g.C0972f.f8126b;
            }
            iArr[i10] = x(c0972f.f8128a, e10.f7979D.floatValue());
            i10++;
            R0();
        }
        if (fE == 0.0f || size == 1) {
            R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        U2.g.EnumC0976k enumC0976k = q10.f8137k;
        if (enumC0976k != null) {
            if (enumC0976k == U2.g.EnumC0976k.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (enumC0976k == U2.g.EnumC0976k.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        R0();
        RadialGradient radialGradient = new RadialGradient(f10, f11, fE, iArr, fArr, tileMode2);
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        paint.setAlpha(w(this.f8190d.f8226a.f7992d.floatValue()));
    }

    private U2.g.C0968b f0(U2.g.C0981p c0981p, U2.g.C0981p c0981p2, U2.g.C0981p c0981p3, U2.g.C0981p c0981p4) {
        float f10 = c0981p != null ? c0981p.f(this) : 0.0f;
        float fG = c0981p2 != null ? c0981p2.g(this) : 0.0f;
        U2.g.C0968b c0968bS = S();
        return new U2.g.C0968b(f10, fG, c0981p3 != null ? c0981p3.f(this) : c0968bS.f8099c, c0981p4 != null ? c0981p4.g(this) : c0968bS.f8100d);
    }

    private Path g0(U2.g.K k10, boolean z10) {
        Path pathD0;
        Path pathJ;
        this.f8191e.push(this.f8190d);
        C0172h c0172h = new C0172h(this.f8190d);
        this.f8190d = c0172h;
        W0(c0172h, k10);
        if (!A() || !Y0()) {
            this.f8190d = (C0172h) this.f8191e.pop();
            return null;
        }
        if (k10 instanceof U2.g.e0) {
            if (!z10) {
                F("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            U2.g.e0 e0Var = (U2.g.e0) k10;
            U2.g.N n10 = k10.f8076a.n(e0Var.f8121p);
            if (n10 == null) {
                F("Use reference '%s' not found", e0Var.f8121p);
                this.f8190d = (C0172h) this.f8191e.pop();
                return null;
            }
            if (!(n10 instanceof U2.g.K)) {
                this.f8190d = (C0172h) this.f8191e.pop();
                return null;
            }
            pathD0 = g0((U2.g.K) n10, false);
            if (pathD0 == null) {
                return null;
            }
            if (e0Var.f8066h == null) {
                e0Var.f8066h = m(pathD0);
            }
            Matrix matrix = e0Var.f8144o;
            if (matrix != null) {
                pathD0.transform(matrix);
            }
        } else if (k10 instanceof U2.g.AbstractC0977l) {
            U2.g.AbstractC0977l abstractC0977l = (U2.g.AbstractC0977l) k10;
            if (k10 instanceof U2.g.C0987v) {
                pathD0 = new d(((U2.g.C0987v) k10).f8171o).f();
                if (k10.f8066h == null) {
                    k10.f8066h = m(pathD0);
                }
            } else if (k10 instanceof U2.g.B) {
                pathD0 = c0((U2.g.B) k10);
            } else if (k10 instanceof U2.g.C0970d) {
                pathD0 = Y((U2.g.C0970d) k10);
            } else if (k10 instanceof U2.g.C0974i) {
                pathD0 = Z((U2.g.C0974i) k10);
            } else {
                pathD0 = k10 instanceof U2.g.C0991z ? b0((U2.g.C0991z) k10) : null;
            }
            if (pathD0 == null) {
                return null;
            }
            if (abstractC0977l.f8066h == null) {
                abstractC0977l.f8066h = m(pathD0);
            }
            Matrix matrix2 = abstractC0977l.f8143n;
            if (matrix2 != null) {
                pathD0.transform(matrix2);
            }
            pathD0.setFillType(P());
        } else {
            if (!(k10 instanceof U2.g.W)) {
                F("Invalid %s element found in clipPath definition", k10.o());
                return null;
            }
            U2.g.W w10 = (U2.g.W) k10;
            pathD0 = d0(w10);
            if (pathD0 == null) {
                return null;
            }
            Matrix matrix3 = w10.f8088s;
            if (matrix3 != null) {
                pathD0.transform(matrix3);
            }
            pathD0.setFillType(P());
        }
        if (this.f8190d.f8226a.f7980E != null && (pathJ = j(k10, k10.f8066h)) != null) {
            pathD0.op(pathJ, Path.Op.INTERSECT);
        }
        this.f8190d = (C0172h) this.f8191e.pop();
        return pathD0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(float f10, float f11, float f12, float f13, float f14, boolean z10, boolean z11, float f15, float f16, U2.g.InterfaceC0989x interfaceC0989x) {
        if (f10 == f15 && f11 == f16) {
            return;
        }
        if (f12 == 0.0f || f13 == 0.0f) {
            interfaceC0989x.e(f15, f16);
            return;
        }
        float fAbs = Math.abs(f12);
        float fAbs2 = Math.abs(f13);
        double radians = Math.toRadians(((double) f14) % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d10 = ((double) (f10 - f15)) / 2.0d;
        double d11 = ((double) (f11 - f16)) / 2.0d;
        double d12 = (dCos * d10) + (dSin * d11);
        double d13 = ((-dSin) * d10) + (dCos * d11);
        double d14 = fAbs * fAbs;
        double d15 = fAbs2 * fAbs2;
        double d16 = d12 * d12;
        double d17 = d13 * d13;
        double d18 = (d16 / d14) + (d17 / d15);
        if (d18 > 0.99999d) {
            double dSqrt = Math.sqrt(d18) * 1.00001d;
            fAbs = (float) (((double) fAbs) * dSqrt);
            fAbs2 = (float) (dSqrt * ((double) fAbs2));
            d14 = fAbs * fAbs;
            d15 = fAbs2 * fAbs2;
        }
        double d19 = z10 == z11 ? -1.0d : 1.0d;
        double d20 = d14 * d15;
        double d21 = d14 * d17;
        double d22 = d15 * d16;
        double d23 = ((d20 - d21) - d22) / (d21 + d22);
        if (d23 < 0.0d) {
            d23 = 0.0d;
        }
        double dSqrt2 = d19 * Math.sqrt(d23);
        double d24 = fAbs;
        double d25 = fAbs2;
        double d26 = ((d24 * d13) / d25) * dSqrt2;
        double d27 = (-((d25 * d12) / d24)) * dSqrt2;
        double d28 = (((double) (f10 + f15)) / 2.0d) + ((dCos * d26) - (dSin * d27));
        double d29 = (((double) (f11 + f16)) / 2.0d) + (dSin * d26) + (dCos * d27);
        double d30 = (d12 - d26) / d24;
        double d31 = (d13 - d27) / d25;
        double d32 = ((-d12) - d26) / d24;
        double d33 = ((-d13) - d27) / d25;
        double d34 = (d30 * d30) + (d31 * d31);
        double dAcos = (d31 < 0.0d ? -1.0d : 1.0d) * Math.acos(d30 / Math.sqrt(d34));
        double dV = ((d30 * d33) - (d31 * d32) < 0.0d ? -1.0d : 1.0d) * v(((d30 * d32) + (d31 * d33)) / Math.sqrt(d34 * ((d32 * d32) + (d33 * d33))));
        if (!z11 && dV > 0.0d) {
            dV -= 6.283185307179586d;
        } else if (z11 && dV < 0.0d) {
            dV += 6.283185307179586d;
        }
        float[] fArrI = i(dAcos % 6.283185307179586d, dV % 6.283185307179586d);
        Matrix matrix = new Matrix();
        matrix.postScale(fAbs, fAbs2);
        matrix.postRotate(f14);
        matrix.postTranslate((float) d28, (float) d29);
        matrix.mapPoints(fArrI);
        fArrI[fArrI.length - 2] = f15;
        fArrI[fArrI.length - 1] = f16;
        for (int i10 = 0; i10 < fArrI.length; i10 += 6) {
            interfaceC0989x.c(fArrI[i10], fArrI[i10 + 1], fArrI[i10 + 2], fArrI[i10 + 3], fArrI[i10 + 4], fArrI[i10 + 5]);
        }
    }

    private void h0() {
        this.f8192f.pop();
        this.f8193g.pop();
    }

    private static float[] i(double d10, double d11) {
        int iCeil = (int) Math.ceil((Math.abs(d11) * 2.0d) / 3.141592653589793d);
        double d12 = d11 / ((double) iCeil);
        double d13 = d12 / 2.0d;
        double dSin = (Math.sin(d13) * 1.3333333333333333d) / (Math.cos(d13) + 1.0d);
        float[] fArr = new float[iCeil * 6];
        int i10 = 0;
        int i11 = 0;
        while (i10 < iCeil) {
            double d14 = d10 + (((double) i10) * d12);
            double dCos = Math.cos(d14);
            double dSin2 = Math.sin(d14);
            float[] fArr2 = fArr;
            fArr2[i11] = (float) (dCos - (dSin * dSin2));
            fArr2[i11 + 1] = (float) (dSin2 + (dCos * dSin));
            double d15 = d14 + d12;
            double dCos2 = Math.cos(d15);
            double dSin3 = Math.sin(d15);
            fArr2[i11 + 2] = (float) ((dSin * dSin3) + dCos2);
            fArr2[i11 + 3] = (float) (dSin3 - (dSin * dCos2));
            int i12 = i11 + 5;
            fArr2[i11 + 4] = (float) dCos2;
            i11 += 6;
            fArr2[i12] = (float) dSin3;
            i10++;
            fArr = fArr2;
            iCeil = iCeil;
        }
        return fArr;
    }

    private void i0(U2.g.J j10) {
        this.f8192f.push(j10);
        this.f8193g.push(this.f8187a.getMatrix());
    }

    private Path j(U2.g.K k10, U2.g.C0968b c0968b) {
        Path pathG0;
        U2.g.N n10 = k10.f8076a.n(this.f8190d.f8226a.f7980E);
        if (n10 == null) {
            F("ClipPath reference '%s' not found", this.f8190d.f8226a.f7980E);
            return null;
        }
        U2.g.C0971e c0971e = (U2.g.C0971e) n10;
        this.f8191e.push(this.f8190d);
        this.f8190d = M(c0971e);
        Boolean bool = c0971e.f8120p;
        boolean z10 = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z10) {
            matrix.preTranslate(c0968b.f8097a, c0968b.f8098b);
            matrix.preScale(c0968b.f8099c, c0968b.f8100d);
        }
        Matrix matrix2 = c0971e.f8144o;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (U2.g.N n11 : c0971e.f8055i) {
            if ((n11 instanceof U2.g.K) && (pathG0 = g0((U2.g.K) n11, true)) != null) {
                path.op(pathG0, Path.Op.UNION);
            }
        }
        if (this.f8190d.f8226a.f7980E != null) {
            if (c0971e.f8066h == null) {
                c0971e.f8066h = m(path);
            }
            Path pathJ = j(c0971e, c0971e.f8066h);
            if (pathJ != null) {
                path.op(pathJ, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.f8190d = (C0172h) this.f8191e.pop();
        return path;
    }

    private void j0(U2.g.K k10) {
        k0(k10, k10.f8066h);
    }

    private List k(U2.g.C0982q c0982q) {
        U2.g.C0981p c0981p = c0982q.f8153o;
        float f10 = c0981p != null ? c0981p.f(this) : 0.0f;
        U2.g.C0981p c0981p2 = c0982q.f8154p;
        float fG = c0981p2 != null ? c0981p2.g(this) : 0.0f;
        U2.g.C0981p c0981p3 = c0982q.f8155q;
        float f11 = c0981p3 != null ? c0981p3.f(this) : 0.0f;
        U2.g.C0981p c0981p4 = c0982q.f8156r;
        float fG2 = c0981p4 != null ? c0981p4.g(this) : 0.0f;
        ArrayList arrayList = new ArrayList(2);
        float f12 = f11 - f10;
        float f13 = fG2 - fG;
        arrayList.add(new c(f10, fG, f12, f13));
        arrayList.add(new c(f11, fG2, f12, f13));
        return arrayList;
    }

    private void k0(U2.g.K k10, U2.g.C0968b c0968b) {
        if (this.f8190d.f8226a.f7982G != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            this.f8187a.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            this.f8187a.saveLayer(null, paint2, 31);
            U2.g.C0984s c0984s = (U2.g.C0984s) this.f8189c.n(this.f8190d.f8226a.f7982G);
            J0(c0984s, k10, c0968b);
            this.f8187a.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            this.f8187a.saveLayer(null, paint3, 31);
            J0(c0984s, k10, c0968b);
            this.f8187a.restore();
            this.f8187a.restore();
        }
        R0();
    }

    private List l(U2.g.C0991z c0991z) {
        int length = c0991z.f8185o.length;
        int i10 = 2;
        if (length < 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        float[] fArr = c0991z.f8185o;
        c cVar = new c(fArr[0], fArr[1], 0.0f, 0.0f);
        float f10 = 0.0f;
        float f11 = 0.0f;
        while (i10 < length) {
            float[] fArr2 = c0991z.f8185o;
            float f12 = fArr2[i10];
            float f13 = fArr2[i10 + 1];
            cVar.a(f12, f13);
            arrayList.add(cVar);
            i10 += 2;
            cVar = new c(f12, f13, f12 - cVar.f8207a, f13 - cVar.f8208b);
            f10 = f12;
            f11 = f13;
        }
        if (!(c0991z instanceof U2.g.A)) {
            arrayList.add(cVar);
            return arrayList;
        }
        float[] fArr3 = c0991z.f8185o;
        float f14 = fArr3[0];
        if (f10 != f14) {
            float f15 = fArr3[1];
            if (f11 != f15) {
                cVar.a(f14, f15);
                arrayList.add(cVar);
                c cVar2 = new c(f14, f15, f14 - cVar.f8207a, f15 - cVar.f8208b);
                cVar2.b((c) arrayList.get(0));
                arrayList.add(cVar2);
                arrayList.set(0, cVar2);
            }
        }
        return arrayList;
    }

    private void l0(U2.g.N n10, j jVar) {
        float f10;
        float fG;
        float f11;
        U2.g.E.f fVarO;
        if (jVar.a((U2.g.Y) n10)) {
            if (n10 instanceof U2.g.Z) {
                S0();
                L0((U2.g.Z) n10);
                R0();
                return;
            }
            if (!(n10 instanceof U2.g.V)) {
                if (n10 instanceof U2.g.U) {
                    S0();
                    U2.g.U u10 = (U2.g.U) n10;
                    W0(this.f8190d, u10);
                    if (A()) {
                        r((U2.g.K) u10.e());
                        U2.g.N n11 = n10.f8076a.n(u10.f8085o);
                        if (n11 == null || !(n11 instanceof U2.g.Y)) {
                            F("Tref reference '%s' not found", u10.f8085o);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            G((U2.g.Y) n11, sb2);
                            if (sb2.length() > 0) {
                                jVar.b(sb2.toString());
                            }
                        }
                    }
                    R0();
                    return;
                }
                return;
            }
            y("TSpan render", new Object[0]);
            S0();
            U2.g.V v10 = (U2.g.V) n10;
            W0(this.f8190d, v10);
            if (A()) {
                List list = v10.f8093o;
                boolean z10 = list != null && list.size() > 0;
                boolean z11 = jVar instanceof f;
                float fG2 = 0.0f;
                if (z11) {
                    float f12 = !z10 ? ((f) jVar).f8219b : ((U2.g.C0981p) v10.f8093o.get(0)).f(this);
                    List list2 = v10.f8094p;
                    fG = (list2 == null || list2.size() == 0) ? ((f) jVar).f8220c : ((U2.g.C0981p) v10.f8094p.get(0)).g(this);
                    List list3 = v10.f8095q;
                    f11 = (list3 == null || list3.size() == 0) ? 0.0f : ((U2.g.C0981p) v10.f8095q.get(0)).f(this);
                    List list4 = v10.f8096r;
                    if (list4 != null && list4.size() != 0) {
                        fG2 = ((U2.g.C0981p) v10.f8096r.get(0)).g(this);
                    }
                    f10 = fG2;
                    fG2 = f12;
                } else {
                    f10 = 0.0f;
                    fG = 0.0f;
                    f11 = 0.0f;
                }
                if (z10 && (fVarO = O()) != U2.g.E.f.Start) {
                    float fN = n(v10);
                    if (fVarO == U2.g.E.f.Middle) {
                        fN /= 2.0f;
                    }
                    fG2 -= fN;
                }
                r((U2.g.K) v10.e());
                if (z11) {
                    f fVar = (f) jVar;
                    fVar.f8219b = fG2 + f11;
                    fVar.f8220c = fG + f10;
                }
                boolean zM0 = m0();
                E(v10, jVar);
                if (zM0) {
                    j0(v10);
                }
            }
            R0();
        }
    }

    private U2.g.C0968b m(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new U2.g.C0968b(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    private boolean m0() {
        U2.g.N n10;
        if (!M0()) {
            return false;
        }
        this.f8187a.saveLayerAlpha(null, w(this.f8190d.f8226a.f8001m.floatValue()), 31);
        this.f8191e.push(this.f8190d);
        C0172h c0172h = new C0172h(this.f8190d);
        this.f8190d = c0172h;
        String str = c0172h.f8226a.f7982G;
        if (str != null && ((n10 = this.f8189c.n(str)) == null || !(n10 instanceof U2.g.C0984s))) {
            F("Mask reference '%s' not found", this.f8190d.f8226a.f7982G);
            this.f8190d.f8226a.f7982G = null;
        }
        return true;
    }

    private float n(U2.g.Y y10) {
        k kVar = new k(this, null);
        E(y10, kVar);
        return kVar.f8240b;
    }

    private c n0(c cVar, c cVar2, c cVar3) {
        float fD = D(cVar2.f8209c, cVar2.f8210d, cVar2.f8207a - cVar.f8207a, cVar2.f8208b - cVar.f8208b);
        if (fD == 0.0f) {
            fD = D(cVar2.f8209c, cVar2.f8210d, cVar3.f8207a - cVar2.f8207a, cVar3.f8208b - cVar2.f8208b);
        }
        if (fD > 0.0f || (fD == 0.0f && (cVar2.f8209c > 0.0f || cVar2.f8210d >= 0.0f))) {
            return cVar2;
        }
        cVar2.f8209c = -cVar2.f8209c;
        cVar2.f8210d = -cVar2.f8210d;
        return cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r12 != 8) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.Matrix o(U2.g.C0968b r10, U2.g.C0968b r11, U2.e r12) {
        /*
            r9 = this;
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r12 == 0) goto L9d
            U2.e$a r1 = r12.a()
            if (r1 != 0) goto Lf
            goto L9d
        Lf:
            float r1 = r10.f8099c
            float r2 = r11.f8099c
            float r1 = r1 / r2
            float r2 = r10.f8100d
            float r3 = r11.f8100d
            float r2 = r2 / r3
            float r3 = r11.f8097a
            float r3 = -r3
            float r4 = r11.f8098b
            float r4 = -r4
            U2.e r5 = U2.e.f7932d
            boolean r5 = r12.equals(r5)
            if (r5 == 0) goto L35
            float r11 = r10.f8097a
            float r10 = r10.f8098b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r2)
            r0.preTranslate(r3, r4)
            return r0
        L35:
            U2.e$b r5 = r12.b()
            U2.e$b r6 = U2.e.b.slice
            if (r5 != r6) goto L42
            float r1 = java.lang.Math.max(r1, r2)
            goto L46
        L42:
            float r1 = java.lang.Math.min(r1, r2)
        L46:
            float r2 = r10.f8099c
            float r2 = r2 / r1
            float r5 = r10.f8100d
            float r5 = r5 / r1
            int[] r6 = U2.h.a.f8195a
            U2.e$a r7 = r12.a()
            int r7 = r7.ordinal()
            r7 = r6[r7]
            r8 = 1073741824(0x40000000, float:2.0)
            switch(r7) {
                case 1: goto L63;
                case 2: goto L63;
                case 3: goto L63;
                case 4: goto L5e;
                case 5: goto L5e;
                case 6: goto L5e;
                default: goto L5d;
            }
        L5d:
            goto L68
        L5e:
            float r7 = r11.f8099c
            float r7 = r7 - r2
        L61:
            float r3 = r3 - r7
            goto L68
        L63:
            float r7 = r11.f8099c
            float r7 = r7 - r2
            float r7 = r7 / r8
            goto L61
        L68:
            U2.e$a r12 = r12.a()
            int r12 = r12.ordinal()
            r12 = r6[r12]
            r2 = 2
            if (r12 == r2) goto L8b
            r2 = 3
            if (r12 == r2) goto L86
            r2 = 5
            if (r12 == r2) goto L8b
            r2 = 6
            if (r12 == r2) goto L86
            r2 = 7
            if (r12 == r2) goto L8b
            r2 = 8
            if (r12 == r2) goto L86
            goto L90
        L86:
            float r11 = r11.f8100d
            float r11 = r11 - r5
        L89:
            float r4 = r4 - r11
            goto L90
        L8b:
            float r11 = r11.f8100d
            float r11 = r11 - r5
            float r11 = r11 / r8
            goto L89
        L90:
            float r11 = r10.f8097a
            float r10 = r10.f8098b
            r0.preTranslate(r11, r10)
            r0.preScale(r1, r1)
            r0.preTranslate(r3, r4)
        L9d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: U2.h.o(U2.g$b, U2.g$b, U2.e):android.graphics.Matrix");
    }

    private void o0(U2.g.C0970d c0970d) {
        y("Circle render", new Object[0]);
        U2.g.C0981p c0981p = c0970d.f8109q;
        if (c0981p == null || c0981p.j()) {
            return;
        }
        W0(this.f8190d, c0970d);
        if (A() && Y0()) {
            Matrix matrix = c0970d.f8143n;
            if (matrix != null) {
                this.f8187a.concat(matrix);
            }
            Path pathY = Y(c0970d);
            U0(c0970d);
            r(c0970d);
            p(c0970d);
            boolean zM0 = m0();
            if (this.f8190d.f8227b) {
                B(c0970d, pathY);
            }
            if (this.f8190d.f8228c) {
                C(pathY);
            }
            if (zM0) {
                j0(c0970d);
            }
        }
    }

    private void p(U2.g.K k10) {
        q(k10, k10.f8066h);
    }

    private void p0(U2.g.C0974i c0974i) {
        y("Ellipse render", new Object[0]);
        U2.g.C0981p c0981p = c0974i.f8132q;
        if (c0981p == null || c0974i.f8133r == null || c0981p.j() || c0974i.f8133r.j()) {
            return;
        }
        W0(this.f8190d, c0974i);
        if (A() && Y0()) {
            Matrix matrix = c0974i.f8143n;
            if (matrix != null) {
                this.f8187a.concat(matrix);
            }
            Path pathZ = Z(c0974i);
            U0(c0974i);
            r(c0974i);
            p(c0974i);
            boolean zM0 = m0();
            if (this.f8190d.f8227b) {
                B(c0974i, pathZ);
            }
            if (this.f8190d.f8228c) {
                C(pathZ);
            }
            if (zM0) {
                j0(c0974i);
            }
        }
    }

    private void q(U2.g.K k10, U2.g.C0968b c0968b) {
        Path pathJ;
        if (this.f8190d.f8226a.f7980E == null || (pathJ = j(k10, c0968b)) == null) {
            return;
        }
        this.f8187a.clipPath(pathJ);
    }

    private void q0(U2.g.C0978m c0978m) {
        y("Group render", new Object[0]);
        W0(this.f8190d, c0978m);
        if (A()) {
            Matrix matrix = c0978m.f8144o;
            if (matrix != null) {
                this.f8187a.concat(matrix);
            }
            p(c0978m);
            boolean zM0 = m0();
            F0(c0978m, true);
            if (zM0) {
                j0(c0978m);
            }
            U0(c0978m);
        }
    }

    private void r(U2.g.K k10) {
        U2.g.O o10 = this.f8190d.f8226a.f7990b;
        if (o10 instanceof U2.g.C0986u) {
            z(true, k10.f8066h, (U2.g.C0986u) o10);
        }
        U2.g.O o11 = this.f8190d.f8226a.f7993e;
        if (o11 instanceof U2.g.C0986u) {
            z(false, k10.f8066h, (U2.g.C0986u) o11);
        }
    }

    private void r0(U2.g.C0980o c0980o) {
        U2.g.C0981p c0981p;
        String str;
        y("Image render", new Object[0]);
        U2.g.C0981p c0981p2 = c0980o.f8148s;
        if (c0981p2 == null || c0981p2.j() || (c0981p = c0980o.f8149t) == null || c0981p.j() || (str = c0980o.f8145p) == null) {
            return;
        }
        U2.e eVar = c0980o.f8078o;
        if (eVar == null) {
            eVar = U2.e.f7933e;
        }
        Bitmap bitmapS = s(str);
        if (bitmapS == null) {
            U2.g.g();
            return;
        }
        U2.g.C0968b c0968b = new U2.g.C0968b(0.0f, 0.0f, bitmapS.getWidth(), bitmapS.getHeight());
        W0(this.f8190d, c0980o);
        if (A() && Y0()) {
            Matrix matrix = c0980o.f8150u;
            if (matrix != null) {
                this.f8187a.concat(matrix);
            }
            U2.g.C0981p c0981p3 = c0980o.f8146q;
            float f10 = c0981p3 != null ? c0981p3.f(this) : 0.0f;
            U2.g.C0981p c0981p4 = c0980o.f8147r;
            this.f8190d.f8231f = new U2.g.C0968b(f10, c0981p4 != null ? c0981p4.g(this) : 0.0f, c0980o.f8148s.f(this), c0980o.f8149t.f(this));
            if (!this.f8190d.f8226a.f8010v.booleanValue()) {
                U2.g.C0968b c0968b2 = this.f8190d.f8231f;
                O0(c0968b2.f8097a, c0968b2.f8098b, c0968b2.f8099c, c0968b2.f8100d);
            }
            c0980o.f8066h = this.f8190d.f8231f;
            U0(c0980o);
            p(c0980o);
            boolean zM0 = m0();
            X0();
            this.f8187a.save();
            this.f8187a.concat(o(this.f8190d.f8231f, c0968b, eVar));
            this.f8187a.drawBitmap(bitmapS, 0.0f, 0.0f, new Paint(this.f8190d.f8226a.f7988T != U2.g.E.e.optimizeSpeed ? 2 : 0));
            this.f8187a.restore();
            if (zM0) {
                j0(c0980o);
            }
        }
    }

    private Bitmap s(String str) {
        int iIndexOf;
        if (!str.startsWith("data:") || str.length() < 14 || (iIndexOf = str.indexOf(44)) < 12 || !";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e10) {
            Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", e10);
            return null;
        }
    }

    private void s0(U2.g.C0982q c0982q) {
        y("Line render", new Object[0]);
        W0(this.f8190d, c0982q);
        if (A() && Y0() && this.f8190d.f8228c) {
            Matrix matrix = c0982q.f8143n;
            if (matrix != null) {
                this.f8187a.concat(matrix);
            }
            Path pathA0 = a0(c0982q);
            U0(c0982q);
            r(c0982q);
            p(c0982q);
            boolean zM0 = m0();
            C(pathA0);
            I0(c0982q);
            if (zM0) {
                j0(c0982q);
            }
        }
    }

    private Typeface t(String str, Integer num, U2.g.E.b bVar) {
        int i10;
        boolean z10 = bVar == U2.g.E.b.Italic;
        if (num.intValue() > 500) {
            i10 = z10 ? 3 : 1;
        } else {
            i10 = z10 ? 2 : 0;
        }
        str.getClass();
        switch (str) {
            case "sans-serif":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            case "monospace":
                return Typeface.create(Typeface.MONOSPACE, i10);
            case "fantasy":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            case "serif":
                return Typeface.create(Typeface.SERIF, i10);
            case "cursive":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            default:
                return null;
        }
    }

    private void t0(U2.g.C0987v c0987v) {
        y("Path render", new Object[0]);
        if (c0987v.f8171o == null) {
            return;
        }
        W0(this.f8190d, c0987v);
        if (A() && Y0()) {
            C0172h c0172h = this.f8190d;
            if (c0172h.f8228c || c0172h.f8227b) {
                Matrix matrix = c0987v.f8143n;
                if (matrix != null) {
                    this.f8187a.concat(matrix);
                }
                Path pathF = new d(c0987v.f8171o).f();
                if (c0987v.f8066h == null) {
                    c0987v.f8066h = m(pathF);
                }
                U0(c0987v);
                r(c0987v);
                p(c0987v);
                boolean zM0 = m0();
                if (this.f8190d.f8227b) {
                    pathF.setFillType(U());
                    B(c0987v, pathF);
                }
                if (this.f8190d.f8228c) {
                    C(pathF);
                }
                I0(c0987v);
                if (zM0) {
                    j0(c0987v);
                }
            }
        }
    }

    private void u(U2.g.N n10) {
        Boolean bool;
        if ((n10 instanceof U2.g.L) && (bool = ((U2.g.L) n10).f8068d) != null) {
            this.f8190d.f8233h = bool.booleanValue();
        }
    }

    private void u0(U2.g.C0991z c0991z) {
        y("PolyLine render", new Object[0]);
        W0(this.f8190d, c0991z);
        if (A() && Y0()) {
            C0172h c0172h = this.f8190d;
            if (c0172h.f8228c || c0172h.f8227b) {
                Matrix matrix = c0991z.f8143n;
                if (matrix != null) {
                    this.f8187a.concat(matrix);
                }
                if (c0991z.f8185o.length < 2) {
                    return;
                }
                Path pathB0 = b0(c0991z);
                U0(c0991z);
                pathB0.setFillType(U());
                r(c0991z);
                p(c0991z);
                boolean zM0 = m0();
                if (this.f8190d.f8227b) {
                    B(c0991z, pathB0);
                }
                if (this.f8190d.f8228c) {
                    C(pathB0);
                }
                I0(c0991z);
                if (zM0) {
                    j0(c0991z);
                }
            }
        }
    }

    private static double v(double d10) {
        if (d10 < -1.0d) {
            return 3.141592653589793d;
        }
        if (d10 > 1.0d) {
            return 0.0d;
        }
        return Math.acos(d10);
    }

    private void v0(U2.g.A a10) {
        y("Polygon render", new Object[0]);
        W0(this.f8190d, a10);
        if (A() && Y0()) {
            C0172h c0172h = this.f8190d;
            if (c0172h.f8228c || c0172h.f8227b) {
                Matrix matrix = a10.f8143n;
                if (matrix != null) {
                    this.f8187a.concat(matrix);
                }
                if (a10.f8185o.length < 2) {
                    return;
                }
                Path pathB0 = b0(a10);
                U0(a10);
                r(a10);
                p(a10);
                boolean zM0 = m0();
                if (this.f8190d.f8227b) {
                    B(a10, pathB0);
                }
                if (this.f8190d.f8228c) {
                    C(pathB0);
                }
                I0(a10);
                if (zM0) {
                    j0(a10);
                }
            }
        }
    }

    private static int w(float f10) {
        int i10 = (int) (f10 * 256.0f);
        if (i10 < 0) {
            return 0;
        }
        return i10 > 255 ? SetSpanOperation.SPAN_MAX_PRIORITY : i10;
    }

    private void w0(U2.g.B b10) {
        y("Rect render", new Object[0]);
        U2.g.C0981p c0981p = b10.f7971q;
        if (c0981p == null || b10.f7972r == null || c0981p.j() || b10.f7972r.j()) {
            return;
        }
        W0(this.f8190d, b10);
        if (A() && Y0()) {
            Matrix matrix = b10.f8143n;
            if (matrix != null) {
                this.f8187a.concat(matrix);
            }
            Path pathC0 = c0(b10);
            U0(b10);
            r(b10);
            p(b10);
            boolean zM0 = m0();
            if (this.f8190d.f8227b) {
                B(b10, pathC0);
            }
            if (this.f8190d.f8228c) {
                C(pathC0);
            }
            if (zM0) {
                j0(b10);
            }
        }
    }

    private static int x(int i10, float f10) {
        int i11 = SetSpanOperation.SPAN_MAX_PRIORITY;
        int iRound = Math.round(((i10 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY) * f10);
        if (iRound < 0) {
            i11 = 0;
        } else if (iRound <= 255) {
            i11 = iRound;
        }
        return (i10 & 16777215) | (i11 << 24);
    }

    private void x0(U2.g.F f10) {
        z0(f10, f0(f10.f8050q, f10.f8051r, f10.f8052s, f10.f8053t), f10.f8084p, f10.f8078o);
    }

    private void y0(U2.g.F f10, U2.g.C0968b c0968b) {
        z0(f10, c0968b, f10.f8084p, f10.f8078o);
    }

    private void z(boolean z10, U2.g.C0968b c0968b, U2.g.C0986u c0986u) {
        U2.g.N n10 = this.f8189c.n(c0986u.f8169a);
        if (n10 == null) {
            F("%s reference '%s' not found", z10 ? "Fill" : "Stroke", c0986u.f8169a);
            U2.g.O o10 = c0986u.f8170b;
            if (o10 != null) {
                P0(this.f8190d, z10, o10);
                return;
            } else if (z10) {
                this.f8190d.f8227b = false;
                return;
            } else {
                this.f8190d.f8228c = false;
                return;
            }
        }
        if (n10 instanceof U2.g.M) {
            X(z10, c0968b, (U2.g.M) n10);
        } else if (n10 instanceof U2.g.Q) {
            e0(z10, c0968b, (U2.g.Q) n10);
        } else if (n10 instanceof U2.g.C) {
            Q0(z10, (U2.g.C) n10);
        }
    }

    private void z0(U2.g.F f10, U2.g.C0968b c0968b, U2.g.C0968b c0968b2, U2.e eVar) {
        y("Svg render", new Object[0]);
        if (c0968b.f8099c == 0.0f || c0968b.f8100d == 0.0f) {
            return;
        }
        if (eVar == null && (eVar = f10.f8078o) == null) {
            eVar = U2.e.f7933e;
        }
        W0(this.f8190d, f10);
        if (A()) {
            C0172h c0172h = this.f8190d;
            c0172h.f8231f = c0968b;
            if (!c0172h.f8226a.f8010v.booleanValue()) {
                U2.g.C0968b c0968b3 = this.f8190d.f8231f;
                O0(c0968b3.f8097a, c0968b3.f8098b, c0968b3.f8099c, c0968b3.f8100d);
            }
            q(f10, this.f8190d.f8231f);
            if (c0968b2 != null) {
                this.f8187a.concat(o(this.f8190d.f8231f, c0968b2, eVar));
                this.f8190d.f8232g = f10.f8084p;
            } else {
                Canvas canvas = this.f8187a;
                U2.g.C0968b c0968b4 = this.f8190d.f8231f;
                canvas.translate(c0968b4.f8097a, c0968b4.f8098b);
            }
            boolean zM0 = m0();
            X0();
            F0(f10, true);
            if (zM0) {
                j0(f10);
            }
            U0(f10);
        }
    }

    void G0(U2.g gVar, U2.f fVar) {
        U2.g.C0968b c0968b;
        U2.e eVar;
        if (fVar == null) {
            throw new NullPointerException("renderOptions shouldn't be null");
        }
        this.f8189c = gVar;
        U2.g.F fI = gVar.i();
        if (fI == null) {
            Z0("Nothing to render. Document is empty.", new Object[0]);
            return;
        }
        if (fVar.d()) {
            U2.g.L lF = this.f8189c.f(fVar.f7960e);
            if (lF == null || !(lF instanceof U2.g.f0)) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" not found.", fVar.f7960e));
                return;
            }
            U2.g.f0 f0Var = (U2.g.f0) lF;
            c0968b = f0Var.f8084p;
            if (c0968b == null) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" is missing a viewBox attribute.", fVar.f7960e));
                return;
            }
            eVar = f0Var.f8078o;
        } else {
            c0968b = fVar.e() ? fVar.f7959d : fI.f8084p;
            eVar = fVar.b() ? fVar.f7957b : fI.f8078o;
        }
        if (fVar.a()) {
            gVar.a(fVar.f7956a);
        }
        if (fVar.c()) {
            U2.b.q qVar = new U2.b.q();
            this.f8194h = qVar;
            qVar.f7915a = gVar.f(fVar.f7958c);
        }
        N0();
        u(fI);
        S0();
        U2.g.C0968b c0968b2 = new U2.g.C0968b(fVar.f7961f);
        U2.g.C0981p c0981p = fI.f8052s;
        if (c0981p != null) {
            c0968b2.f8099c = c0981p.e(this, c0968b2.f8099c);
        }
        U2.g.C0981p c0981p2 = fI.f8053t;
        if (c0981p2 != null) {
            c0968b2.f8100d = c0981p2.e(this, c0968b2.f8100d);
        }
        z0(fI, c0968b2, c0968b, eVar);
        R0();
        if (fVar.a()) {
            gVar.b();
        }
    }

    float Q() {
        return this.f8190d.f8229d.getTextSize();
    }

    float R() {
        return this.f8190d.f8229d.getTextSize() / 2.0f;
    }

    U2.g.C0968b S() {
        C0172h c0172h = this.f8190d;
        U2.g.C0968b c0968b = c0172h.f8232g;
        return c0968b != null ? c0968b : c0172h.f8231f;
    }

    float T() {
        return this.f8188b;
    }

    private class k extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f8240b;

        private k() {
            super(h.this, null);
            this.f8240b = 0.0f;
        }

        @Override // U2.h.j
        public void b(String str) {
            this.f8240b += h.this.f8190d.f8229d.measureText(str);
        }

        /* synthetic */ k(h hVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: U2.h$h, reason: collision with other inner class name */
    private class C0172h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        U2.g.E f8226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f8227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f8228c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Paint f8229d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f8230e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        U2.g.C0968b f8231f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        U2.g.C0968b f8232g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f8233h;

        C0172h() {
            Paint paint = new Paint();
            this.f8229d = paint;
            paint.setFlags(193);
            this.f8229d.setHinting(0);
            this.f8229d.setStyle(Paint.Style.FILL);
            Paint paint2 = this.f8229d;
            Typeface typeface = Typeface.DEFAULT;
            paint2.setTypeface(typeface);
            Paint paint3 = new Paint();
            this.f8230e = paint3;
            paint3.setFlags(193);
            this.f8230e.setHinting(0);
            this.f8230e.setStyle(Paint.Style.STROKE);
            this.f8230e.setTypeface(typeface);
            this.f8226a = U2.g.E.a();
        }

        C0172h(C0172h c0172h) {
            this.f8227b = c0172h.f8227b;
            this.f8228c = c0172h.f8228c;
            this.f8229d = new Paint(c0172h.f8229d);
            this.f8230e = new Paint(c0172h.f8230e);
            U2.g.C0968b c0968b = c0172h.f8231f;
            if (c0968b != null) {
                this.f8231f = new U2.g.C0968b(c0968b);
            }
            U2.g.C0968b c0968b2 = c0172h.f8232g;
            if (c0968b2 != null) {
                this.f8232g = new U2.g.C0968b(c0968b2);
            }
            this.f8233h = c0172h.f8233h;
            try {
                this.f8226a = (U2.g.E) c0172h.f8226a.clone();
            } catch (CloneNotSupportedException e10) {
                Log.e("SVGAndroidRenderer", "Unexpected clone error", e10);
                this.f8226a = U2.g.E.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void y(String str, Object... objArr) {
    }
}
