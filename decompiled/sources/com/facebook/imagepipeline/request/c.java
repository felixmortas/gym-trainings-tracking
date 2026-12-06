package com.facebook.imagepipeline.request;

import android.net.Uri;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p075f4.f;
import p075f4.g;
import p075f4.h;
import p089g4.C2016u;
import p089g4.EnumC2010n;
import p169m4.e;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Set f19996t = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e f20010n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f20014r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f19997a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b.c f19998b = b.c.FULL_FETCH;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19999c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f20000d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f20001e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p075f4.d f20002f = p075f4.d.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.EnumC0358b f20003g = b.EnumC0358b.DEFAULT;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20004h = C2016u.J().a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20005i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f20006j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f f20007k = f.HIGH;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private d f20008l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Boolean f20009m = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private p075f4.b f20011o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Boolean f20012p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private EnumC2010n f20013q = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f20015s = null;

    public static class a extends RuntimeException {
        public a(String str) {
            super("Invalid request builder: " + str);
        }
    }

    private c() {
    }

    private c B(int i10) {
        this.f19999c = i10;
        if (this.f20003g != b.EnumC0358b.DYNAMIC) {
            this.f20015s = null;
        }
        return this;
    }

    public static c b(b bVar) {
        return x(bVar.getSourceUri()).F(bVar.getImageDecodeOptions()).z(bVar.getBytesRange()).A(bVar.getCacheChoice()).H(bVar.getLocalThumbnailPreviewsEnabled()).G(bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ()).I(bVar.getLowestPermittedRequestLevel()).B(bVar.getCachesDisabled()).J(bVar.getPostprocessor()).K(bVar.getProgressiveRenderingEnabled()).M(bVar.getPriority()).N(bVar.getResizeOptions()).L(bVar.getRequestListener()).P(bVar.getRotationOptions()).Q(bVar.shouldDecodePrefetches()).C(bVar.getDelayMs()).D(bVar.getDiskCacheId()).E(bVar.getDownsampleOverride()).O(bVar.getResizingAllowedOverride());
    }

    public static boolean s(Uri uri) {
        Set set = f19996t;
        if (set != null && uri != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equals(uri.getScheme())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static c x(Uri uri) {
        return new c().R(uri);
    }

    public c A(b.EnumC0358b enumC0358b) {
        this.f20003g = enumC0358b;
        return this;
    }

    public c C(int i10) {
        this.f20014r = i10;
        return this;
    }

    public c D(String str) {
        this.f20015s = str;
        return this;
    }

    public c E(EnumC2010n enumC2010n) {
        this.f20013q = enumC2010n;
        return this;
    }

    public c F(p075f4.d dVar) {
        this.f20002f = dVar;
        return this;
    }

    public c G(boolean z10) {
        this.f20006j = z10;
        return this;
    }

    public c H(boolean z10) {
        this.f20005i = z10;
        return this;
    }

    public c I(b.c cVar) {
        this.f19998b = cVar;
        return this;
    }

    public c J(d dVar) {
        this.f20008l = dVar;
        return this;
    }

    public c K(boolean z10) {
        this.f20004h = z10;
        return this;
    }

    public c L(e eVar) {
        this.f20010n = eVar;
        return this;
    }

    public c M(f fVar) {
        this.f20007k = fVar;
        return this;
    }

    public c N(g gVar) {
        this.f20000d = gVar;
        return this;
    }

    public c O(Boolean bool) {
        this.f20012p = bool;
        return this;
    }

    public c P(h hVar) {
        this.f20001e = hVar;
        return this;
    }

    public c Q(Boolean bool) {
        this.f20009m = bool;
        return this;
    }

    public c R(Uri uri) {
        k.g(uri);
        this.f19997a = uri;
        return this;
    }

    public Boolean S() {
        return this.f20009m;
    }

    protected void T() {
        Uri uri = this.f19997a;
        if (uri == null) {
            throw new a("Source must be set!");
        }
        if (D3.f.n(uri)) {
            if (!this.f19997a.isAbsolute()) {
                throw new a("Resource URI path must be absolute.");
            }
            if (this.f19997a.getPath().isEmpty()) {
                throw new a("Resource URI must not be empty");
            }
            try {
                Integer.parseInt(this.f19997a.getPath().substring(1));
            } catch (NumberFormatException unused) {
                throw new a("Resource URI path must be a resource id.");
            }
        }
        if (D3.f.i(this.f19997a) && !this.f19997a.isAbsolute()) {
            throw new a("Asset URI path must be absolute.");
        }
    }

    public b a() {
        T();
        return new b(this);
    }

    public p075f4.b c() {
        return this.f20011o;
    }

    public b.EnumC0358b d() {
        return this.f20003g;
    }

    public int e() {
        return this.f19999c;
    }

    public int f() {
        return this.f20014r;
    }

    public String g() {
        return this.f20015s;
    }

    public EnumC2010n h() {
        return this.f20013q;
    }

    public p075f4.d i() {
        return this.f20002f;
    }

    public boolean j() {
        return this.f20006j;
    }

    public b.c k() {
        return this.f19998b;
    }

    public d l() {
        return this.f20008l;
    }

    public e m() {
        return this.f20010n;
    }

    public f n() {
        return this.f20007k;
    }

    public g o() {
        return this.f20000d;
    }

    public Boolean p() {
        return this.f20012p;
    }

    public h q() {
        return this.f20001e;
    }

    public Uri r() {
        return this.f19997a;
    }

    public boolean t() {
        if ((this.f19999c & 48) == 0) {
            return D3.f.o(this.f19997a) || s(this.f19997a);
        }
        return false;
    }

    public boolean u() {
        return this.f20005i;
    }

    public boolean v() {
        return (this.f19999c & 15) == 0;
    }

    public boolean w() {
        return this.f20004h;
    }

    public c y(boolean z10) {
        return z10 ? P(h.c()) : P(h.e());
    }

    public c z(p075f4.b bVar) {
        this.f20011o = bVar;
        return this;
    }
}
