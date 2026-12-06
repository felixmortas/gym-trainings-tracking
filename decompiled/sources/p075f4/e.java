package p075f4;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.facebook.react.uimanager.ViewDefaults;
import p130j4.c;
import p247s4.a;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28041a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28042b = ViewDefaults.NUMBER_OF_LINES;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f28043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f28044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f28045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f28046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f28047g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Bitmap.Config f28048h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Bitmap.Config f28049i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f28050j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorSpace f28051k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f28052l;

    public e() {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.f28048h = config;
        this.f28049i = config;
    }

    public d a() {
        return new d(this);
    }

    public Bitmap.Config b() {
        return this.f28049i;
    }

    public Bitmap.Config c() {
        return this.f28048h;
    }

    public a d() {
        return null;
    }

    public ColorSpace e() {
        return this.f28051k;
    }

    public c f() {
        return this.f28050j;
    }

    public boolean g() {
        return this.f28046f;
    }

    public boolean h() {
        return this.f28043c;
    }

    public boolean i() {
        return this.f28052l;
    }

    public boolean j() {
        return this.f28047g;
    }

    public int k() {
        return this.f28042b;
    }

    public int l() {
        return this.f28041a;
    }

    public boolean m() {
        return this.f28045e;
    }

    public boolean n() {
        return this.f28044d;
    }
}
