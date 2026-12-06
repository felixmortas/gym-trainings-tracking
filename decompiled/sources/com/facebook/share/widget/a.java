package com.facebook.share.widget;

import R4.f;
import R4.h;
import R4.m;
import S4.g;
import V2.P;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.InterfaceC1508v;
import java.util.ArrayList;
import java.util.List;
import p286v4.AbstractC2308k;
import p286v4.B;
import p286v4.C2298a;
import p286v4.C2302e;
import p286v4.C2307j;
import p286v4.InterfaceC2305h;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f20460o = C2302e.c.Message.b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f20461n;

    private class b extends AbstractC2308k.b {

        /* JADX INFO: renamed from: com.facebook.share.widget.a$b$a, reason: collision with other inner class name */
        class C0363a implements C2307j.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2298a f20463a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ S4.e f20464b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f20465c;

            C0363a(C2298a c2298a, S4.e eVar, boolean z10) {
                this.f20463a = c2298a;
                this.f20464b = eVar;
                this.f20465c = z10;
            }

            @Override // p286v4.C2307j.a
            public Bundle a() {
                return R4.d.c(this.f20463a.c(), this.f20464b, this.f20465c);
            }

            @Override // p286v4.C2307j.a
            public Bundle getParameters() {
                return f.g(this.f20463a.c(), this.f20464b, this.f20465c);
            }
        }

        private b() {
            super();
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(S4.e eVar, boolean z10) {
            return eVar != null && a.y(eVar.getClass());
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2298a b(S4.e eVar) {
            h.m(eVar);
            C2298a c2298aE = a.this.e();
            boolean zR = a.this.r();
            a.A(a.this.f(), eVar, c2298aE);
            C2307j.k(c2298aE, new C0363a(c2298aE, eVar, zR), a.z(eVar.getClass()));
            return c2298aE;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Activity activity) {
        int i10 = f20460o;
        super(activity, i10);
        this.f20461n = false;
        m.y(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void A(Context context, S4.e eVar, C2298a c2298a) {
        String str;
        InterfaceC2305h interfaceC2305hZ = z(eVar.getClass());
        if (interfaceC2305hZ == R4.e.MESSAGE_DIALOG) {
            str = "status";
        } else if (interfaceC2305hZ == R4.e.MESSENGER_GENERIC_TEMPLATE) {
            str = "GenericTemplate";
        } else {
            str = interfaceC2305hZ == R4.e.MESSENGER_MEDIA_TEMPLATE ? "MediaTemplate" : "unknown";
        }
        P p10 = new P(context);
        Bundle bundle = new Bundle();
        bundle.putString("fb_share_dialog_content_type", str);
        bundle.putString("fb_share_dialog_content_uuid", c2298a.c().toString());
        bundle.putString("fb_share_dialog_content_page_id", eVar.j());
        p10.g("fb_messenger_share_dialog_show", bundle);
    }

    public static boolean y(Class cls) {
        InterfaceC2305h interfaceC2305hZ = z(cls);
        return interfaceC2305hZ != null && C2307j.b(interfaceC2305hZ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InterfaceC2305h z(Class cls) {
        if (g.class.isAssignableFrom(cls)) {
            return R4.e.MESSAGE_DIALOG;
        }
        return null;
    }

    @Override // com.facebook.share.widget.e, p286v4.AbstractC2308k
    protected C2298a e() {
        return new C2298a(h());
    }

    @Override // com.facebook.share.widget.e, p286v4.AbstractC2308k
    protected List g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b());
        return arrayList;
    }

    @Override // com.facebook.share.widget.e, p286v4.AbstractC2308k
    protected void k(C2302e c2302e, InterfaceC1508v interfaceC1508v) {
        m.w(h(), c2302e, interfaceC1508v);
    }

    @Override // com.facebook.share.widget.e
    public boolean r() {
        return this.f20461n;
    }

    @Override // com.facebook.share.widget.e
    public void t(boolean z10) {
        this.f20461n = z10;
    }

    a(Activity activity, int i10) {
        super(activity, i10);
        this.f20461n = false;
        m.y(i10);
    }

    a(Fragment fragment, int i10) {
        this(new B(fragment), i10);
    }

    a(android.app.Fragment fragment, int i10) {
        this(new B(fragment), i10);
    }

    private a(B b10, int i10) {
        super(b10, i10);
        this.f20461n = false;
        m.y(i10);
    }
}
