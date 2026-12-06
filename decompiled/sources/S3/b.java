package S3;

import android.R;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import com.facebook.drawee.drawable.q;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final q f6921t = q.f19524h;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final q f6922u = q.f19525i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f6923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f6926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q f6927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f6928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private q f6929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Drawable f6930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private q f6931i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f6932j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private q f6933k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private q f6934l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Matrix f6935m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private PointF f6936n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorFilter f6937o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f6938p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f6939q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f6940r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private e f6941s;

    public b(Resources resources) {
        this.f6923a = resources;
        t();
    }

    private void K() {
        List list = this.f6939q;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                k.g((Drawable) it.next());
            }
        }
    }

    private void t() {
        this.f6924b = 300;
        this.f6925c = 0.0f;
        this.f6926d = null;
        q qVar = f6921t;
        this.f6927e = qVar;
        this.f6928f = null;
        this.f6929g = qVar;
        this.f6930h = null;
        this.f6931i = qVar;
        this.f6932j = null;
        this.f6933k = qVar;
        this.f6934l = f6922u;
        this.f6935m = null;
        this.f6936n = null;
        this.f6937o = null;
        this.f6938p = null;
        this.f6939q = null;
        this.f6940r = null;
        this.f6941s = null;
    }

    public static b u(Resources resources) {
        return new b(resources);
    }

    public b A(q qVar) {
        this.f6931i = qVar;
        return this;
    }

    public b B(Drawable drawable) {
        if (drawable == null) {
            this.f6939q = null;
            return this;
        }
        this.f6939q = Arrays.asList(drawable);
        return this;
    }

    public b C(Drawable drawable) {
        this.f6926d = drawable;
        return this;
    }

    public b D(q qVar) {
        this.f6927e = qVar;
        return this;
    }

    public b E(Drawable drawable) {
        if (drawable == null) {
            this.f6940r = null;
            return this;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawable);
        this.f6940r = stateListDrawable;
        return this;
    }

    public b F(Drawable drawable) {
        this.f6932j = drawable;
        return this;
    }

    public b G(q qVar) {
        this.f6933k = qVar;
        return this;
    }

    public b H(Drawable drawable) {
        this.f6928f = drawable;
        return this;
    }

    public b I(q qVar) {
        this.f6929g = qVar;
        return this;
    }

    public b J(e eVar) {
        this.f6941s = eVar;
        return this;
    }

    public a a() {
        K();
        return new a(this);
    }

    public ColorFilter b() {
        return this.f6937o;
    }

    public PointF c() {
        return this.f6936n;
    }

    public q d() {
        return this.f6934l;
    }

    public Drawable e() {
        return this.f6938p;
    }

    public float f() {
        return this.f6925c;
    }

    public int g() {
        return this.f6924b;
    }

    public Drawable h() {
        return this.f6930h;
    }

    public q i() {
        return this.f6931i;
    }

    public List j() {
        return this.f6939q;
    }

    public Drawable k() {
        return this.f6926d;
    }

    public q l() {
        return this.f6927e;
    }

    public Drawable m() {
        return this.f6940r;
    }

    public Drawable n() {
        return this.f6932j;
    }

    public q o() {
        return this.f6933k;
    }

    public Resources p() {
        return this.f6923a;
    }

    public Drawable q() {
        return this.f6928f;
    }

    public q r() {
        return this.f6929g;
    }

    public e s() {
        return this.f6941s;
    }

    public b v(q qVar) {
        this.f6934l = qVar;
        this.f6935m = null;
        return this;
    }

    public b w(Drawable drawable) {
        this.f6938p = drawable;
        return this;
    }

    public b x(float f10) {
        this.f6925c = f10;
        return this;
    }

    public b y(int i10) {
        this.f6924b = i10;
        return this;
    }

    public b z(Drawable drawable) {
        this.f6930h = drawable;
        return this;
    }
}
