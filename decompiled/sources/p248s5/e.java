package p248s5;

import A5.C0690g;
import A5.C0691h;
import A5.C0692i;
import A5.C0693j;
import A5.InterfaceC0687d;
import A5.N;
import A5.V;
import android.content.Context;
import javax.inject.Provider;
import p261t5.j;
import p261t5.l;
import p274u5.c;
import p274u5.d;
import p326y5.g;
import p326y5.i;
import p339z5.s;
import p339z5.w;

/* JADX INFO: loaded from: classes2.dex */
final class e extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Provider f35625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Provider f35626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Provider f35627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Provider f35628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Provider f35629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Provider f35630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Provider f35631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Provider f35632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Provider f35633i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Provider f35634j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Provider f35635k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Provider f35636l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Provider f35637m;

    private static final class b implements u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f35638a;

        private b() {
        }

        @Override // s5.u.a
        public u a() {
            d.a(this.f35638a, Context.class);
            return new e(this.f35638a);
        }

        @Override // s5.u.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b b(Context context) {
            this.f35638a = (Context) d.b(context);
            return this;
        }
    }

    public static u.a d() {
        return new b();
    }

    private void i(Context context) {
        this.f35625a = p274u5.a.a(k.a());
        p274u5.b bVarA = c.a(context);
        this.f35626b = bVarA;
        j jVarA = j.a(bVarA, C5.c.a(), C5.d.a());
        this.f35627c = jVarA;
        this.f35628d = p274u5.a.a(l.a(this.f35626b, jVarA));
        this.f35629e = V.a(this.f35626b, C0690g.a(), C0692i.a());
        this.f35630f = p274u5.a.a(C0691h.a(this.f35626b));
        this.f35631g = p274u5.a.a(N.a(C5.c.a(), C5.d.a(), C0693j.a(), this.f35629e, this.f35630f));
        g gVarB = g.b(C5.c.a());
        this.f35632h = gVarB;
        i iVarA = i.a(this.f35626b, this.f35631g, gVarB, C5.d.a());
        this.f35633i = iVarA;
        Provider provider = this.f35625a;
        Provider provider2 = this.f35628d;
        Provider provider3 = this.f35631g;
        this.f35634j = p326y5.d.a(provider, provider2, iVarA, provider3, provider3);
        Provider provider4 = this.f35626b;
        Provider provider5 = this.f35628d;
        Provider provider6 = this.f35631g;
        this.f35635k = s.a(provider4, provider5, provider6, this.f35633i, this.f35625a, provider6, C5.c.a(), C5.d.a(), this.f35631g);
        Provider provider7 = this.f35625a;
        Provider provider8 = this.f35631g;
        this.f35636l = w.a(provider7, provider8, this.f35633i, provider8);
        this.f35637m = p274u5.a.a(v.a(C5.c.a(), C5.d.a(), this.f35634j, this.f35635k, this.f35636l));
    }

    @Override // p248s5.u
    InterfaceC0687d a() {
        return (InterfaceC0687d) this.f35631g.get();
    }

    @Override // p248s5.u
    t b() {
        return (t) this.f35637m.get();
    }

    private e(Context context) {
        i(context);
    }
}
