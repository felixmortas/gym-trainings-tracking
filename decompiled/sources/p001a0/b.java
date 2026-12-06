package p001a0;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.AbstractC1099b0;
import com.facebook.react.uimanager.ViewProps;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements a0.a.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final s f10149m = new g("translationX");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final s f10150n = new h("translationY");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final s f10151o = new i("translationZ");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final s f10152p = new j(ViewProps.SCALE_X);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final s f10153q = new k(ViewProps.SCALE_Y);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final s f10154r = new l(ViewProps.ROTATION);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final s f10155s = new m("rotationX");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final s f10156t = new n("rotationY");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final s f10157u = new o("x");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final s f10158v = new a("y");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final s f10159w = new C0210b("z");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final s f10160x = new c(ViewHierarchyNode.JsonKeys.ALPHA);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final s f10161y = new d("scrollX");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final s f10162z = new e("scrollY");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final p001a0.d f10167e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f10163a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f10164b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f10165c = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f10168f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f10169g = Float.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f10170h = -Float.MAX_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f10171i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ArrayList f10173k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ArrayList f10174l = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f10166d = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f10172j = 1.0f;

    static class a extends s {
        a(String str) {
            super(str, null);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getY();
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setY(f10);
        }
    }

    /* JADX INFO: renamed from: a0.b$b, reason: collision with other inner class name */
    static class C0210b extends s {
        C0210b(String str) {
            super(str, null);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return AbstractC1099b0.M(view);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            AbstractC1099b0.J0(view, f10);
        }
    }

    static class c extends s {
        c(String str) {
            super(str, null);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getAlpha();
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setAlpha(f10);
        }
    }

    static class d extends s {
        d(String str) {
            super(str, null);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScrollX();
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setScrollX((int) f10);
        }
    }

    static class e extends s {
        e(String str) {
            super(str, null);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScrollY();
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setScrollY((int) f10);
        }
    }

    class f extends p001a0.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p001a0.e f10175b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, p001a0.e eVar) {
            super(str);
            this.f10175b = eVar;
        }

        @Override // p001a0.d
        public float a(Object obj) {
            return this.f10175b.a();
        }

        @Override // p001a0.d
        public void b(Object obj, float f10) {
            this.f10175b.b(f10);
        }
    }

    static class g extends s {
        g(String str) {
            super(str, null);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getTranslationX();
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setTranslationX(f10);
        }
    }

    static class h extends s {
        h(String str) {
            super(str, null);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getTranslationY();
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setTranslationY(f10);
        }
    }

    static class i extends s {
        i(String str) {
            super(str, null);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return AbstractC1099b0.J(view);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            AbstractC1099b0.H0(view, f10);
        }
    }

    static class j extends s {
        j(String str) {
            super(str, null);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScaleX();
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setScaleX(f10);
        }
    }

    static class k extends s {
        k(String str) {
            super(str, null);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScaleY();
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setScaleY(f10);
        }
    }

    static class l extends s {
        l(String str) {
            super(str, null);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotation();
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setRotation(f10);
        }
    }

    static class m extends s {
        m(String str) {
            super(str, null);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotationX();
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setRotationX(f10);
        }
    }

    static class n extends s {
        n(String str) {
            super(str, null);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotationY();
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setRotationY(f10);
        }
    }

    static class o extends s {
        o(String str) {
            super(str, null);
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getX();
        }

        @Override // p001a0.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f10) {
            view.setX(f10);
        }
    }

    static class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f10177a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f10178b;

        p() {
        }
    }

    public interface q {
        void a(b bVar, boolean z10, float f10, float f11);
    }

    public interface r {
        void a(b bVar, float f10, float f11);
    }

    public static abstract class s extends p001a0.d {
        /* synthetic */ s(String str, g gVar) {
            this(str);
        }

        private s(String str) {
            super(str);
        }
    }

    b(p001a0.e eVar) {
        this.f10167e = new f("FloatValueHolder", eVar);
    }

    private void e(boolean z10) {
        this.f10168f = false;
        p001a0.a.d().g(this);
        this.f10171i = 0L;
        this.f10165c = false;
        for (int i10 = 0; i10 < this.f10173k.size(); i10++) {
            if (this.f10173k.get(i10) != null) {
                ((q) this.f10173k.get(i10)).a(this, z10, this.f10164b, this.f10163a);
            }
        }
        i(this.f10173k);
    }

    private float f() {
        return this.f10167e.a(this.f10166d);
    }

    private static void i(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    private void r() {
        if (this.f10168f) {
            return;
        }
        this.f10168f = true;
        if (!this.f10165c) {
            this.f10164b = f();
        }
        float f10 = this.f10164b;
        if (f10 > this.f10169g || f10 < this.f10170h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        p001a0.a.d().a(this, 0L);
    }

    @Override // a0.a.b
    public boolean a(long j10) {
        long j11 = this.f10171i;
        if (j11 == 0) {
            this.f10171i = j10;
            m(this.f10164b);
            return false;
        }
        this.f10171i = j10;
        boolean zS = s(j10 - j11);
        float fMin = Math.min(this.f10164b, this.f10169g);
        this.f10164b = fMin;
        float fMax = Math.max(fMin, this.f10170h);
        this.f10164b = fMax;
        m(fMax);
        if (zS) {
            e(false);
        }
        return zS;
    }

    public b b(q qVar) {
        if (!this.f10173k.contains(qVar)) {
            this.f10173k.add(qVar);
        }
        return this;
    }

    public b c(r rVar) {
        if (h()) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!this.f10174l.contains(rVar)) {
            this.f10174l.add(rVar);
        }
        return this;
    }

    public void d() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.f10168f) {
            e(true);
        }
    }

    float g() {
        return this.f10172j * 0.75f;
    }

    public boolean h() {
        return this.f10168f;
    }

    public b j(float f10) {
        this.f10169g = f10;
        return this;
    }

    public b k(float f10) {
        this.f10170h = f10;
        return this;
    }

    public b l(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.f10172j = f10;
        p(f10 * 0.75f);
        return this;
    }

    void m(float f10) {
        this.f10167e.b(this.f10166d, f10);
        for (int i10 = 0; i10 < this.f10174l.size(); i10++) {
            if (this.f10174l.get(i10) != null) {
                ((r) this.f10174l.get(i10)).a(this, this.f10164b, this.f10163a);
            }
        }
        i(this.f10174l);
    }

    public b n(float f10) {
        this.f10164b = f10;
        this.f10165c = true;
        return this;
    }

    public b o(float f10) {
        this.f10163a = f10;
        return this;
    }

    abstract void p(float f10);

    public void q() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f10168f) {
            return;
        }
        r();
    }

    abstract boolean s(long j10);
}
