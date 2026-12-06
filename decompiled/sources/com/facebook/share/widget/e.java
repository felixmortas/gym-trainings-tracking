package com.facebook.share.widget;

import R4.i;
import R4.j;
import R4.m;
import R4.o;
import S4.k;
import S4.l;
import S4.n;
import V2.P;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.C1378a;
import com.facebook.InterfaceC1508v;
import com.facebook.M;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p286v4.AbstractC2308k;
import p286v4.B;
import p286v4.C2298a;
import p286v4.C2302e;
import p286v4.C2307j;
import p286v4.InterfaceC2305h;
import p286v4.K;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public class e extends AbstractC2308k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f20472k = new b(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f20473l = e.class.getSimpleName();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f20474m = C2302e.c.Share.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20476i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f20477j;

    private final class a extends AbstractC2308k.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f20478c;

        /* JADX INFO: renamed from: com.facebook.share.widget.e$a$a, reason: collision with other inner class name */
        public static final class C0364a implements C2307j.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2298a f20480a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ S4.e f20481b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f20482c;

            C0364a(C2298a c2298a, S4.e eVar, boolean z10) {
                this.f20480a = c2298a;
                this.f20481b = eVar;
                this.f20482c = z10;
            }

            @Override // p286v4.C2307j.a
            public Bundle a() {
                return R4.d.c(this.f20480a.c(), this.f20481b, this.f20482c);
            }

            @Override // p286v4.C2307j.a
            public Bundle getParameters() {
                return R4.f.g(this.f20480a.c(), this.f20481b, this.f20482c);
            }
        }

        public a() {
            super();
            this.f20478c = d.NATIVE;
        }

        @Override // p286v4.AbstractC2308k.b
        public Object c() {
            return this.f20478c;
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(S4.e content, boolean z10) {
            q.g(content, "content");
            return (content instanceof S4.d) && e.f20472k.d(content.getClass());
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2298a b(S4.e content) {
            q.g(content, "content");
            R4.h.n(content);
            C2298a c2298aE = e.this.e();
            boolean zR = e.this.r();
            InterfaceC2305h interfaceC2305hG = e.f20472k.g(content.getClass());
            if (interfaceC2305hG == null) {
                return null;
            }
            C2307j.k(c2298aE, new C0364a(c2298aE, content, zR), interfaceC2305hG);
            return c2298aE;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(Class cls) {
            InterfaceC2305h interfaceC2305hG = g(cls);
            return interfaceC2305hG != null && C2307j.b(interfaceC2305hG);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean e(S4.e eVar) {
            return f(eVar.getClass());
        }

        private final boolean f(Class cls) {
            if (S4.g.class.isAssignableFrom(cls)) {
                return true;
            }
            return k.class.isAssignableFrom(cls) && C1378a.f19351l.g();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final InterfaceC2305h g(Class cls) {
            if (S4.g.class.isAssignableFrom(cls)) {
                return i.SHARE_DIALOG;
            }
            if (k.class.isAssignableFrom(cls)) {
                return i.PHOTOS;
            }
            if (n.class.isAssignableFrom(cls)) {
                return i.VIDEO;
            }
            if (S4.i.class.isAssignableFrom(cls)) {
                return i.MULTIMEDIA;
            }
            if (S4.d.class.isAssignableFrom(cls)) {
                return R4.a.SHARE_CAMERA_EFFECT;
            }
            if (l.class.isAssignableFrom(cls)) {
                return R4.n.SHARE_STORY_ASSET;
            }
            return null;
        }

        private b() {
        }
    }

    private final class c extends AbstractC2308k.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f20483c;

        public c() {
            super();
            this.f20483c = d.FEED;
        }

        @Override // p286v4.AbstractC2308k.b
        public Object c() {
            return this.f20483c;
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(S4.e content, boolean z10) {
            q.g(content, "content");
            return (content instanceof S4.g) || (content instanceof j);
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2298a b(S4.e content) {
            Bundle bundleE;
            q.g(content, "content");
            e eVar = e.this;
            eVar.s(eVar.f(), content, d.FEED);
            C2298a c2298aE = e.this.e();
            if (content instanceof S4.g) {
                R4.h.p(content);
                bundleE = o.f((S4.g) content);
            } else {
                if (!(content instanceof j)) {
                    return null;
                }
                bundleE = o.e((j) content);
            }
            C2307j.m(c2298aE, "feed", bundleE);
            return c2298aE;
        }
    }

    public enum d {
        AUTOMATIC,
        NATIVE,
        WEB,
        FEED
    }

    /* JADX INFO: renamed from: com.facebook.share.widget.e$e, reason: collision with other inner class name */
    private final class C0365e extends AbstractC2308k.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f20490c;

        /* JADX INFO: renamed from: com.facebook.share.widget.e$e$a */
        public static final class a implements C2307j.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2298a f20492a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ S4.e f20493b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f20494c;

            a(C2298a c2298a, S4.e eVar, boolean z10) {
                this.f20492a = c2298a;
                this.f20493b = eVar;
                this.f20494c = z10;
            }

            @Override // p286v4.C2307j.a
            public Bundle a() {
                return R4.d.c(this.f20492a.c(), this.f20493b, this.f20494c);
            }

            @Override // p286v4.C2307j.a
            public Bundle getParameters() {
                return R4.f.g(this.f20492a.c(), this.f20493b, this.f20494c);
            }
        }

        public C0365e() {
            super();
            this.f20490c = d.NATIVE;
        }

        @Override // p286v4.AbstractC2308k.b
        public Object c() {
            return this.f20490c;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0041  */
        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(S4.e content, boolean z10) {
            boolean zB;
            String strZ;
            q.g(content, "content");
            if (!(content instanceof S4.d) && !(content instanceof l)) {
                if (z10) {
                    zB = true;
                } else {
                    zB = content.x() != null ? C2307j.b(i.HASHTAG) : true;
                    if ((content instanceof S4.g) && (strZ = ((S4.g) content).z()) != null && strZ.length() != 0) {
                        if (zB && C2307j.b(i.LINK_SHARE_QUOTES)) {
                            zB = true;
                        } else {
                            zB = false;
                        }
                    }
                }
                if (zB && e.f20472k.d(content.getClass())) {
                    return true;
                }
            }
            return false;
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2298a b(S4.e content) {
            q.g(content, "content");
            e eVar = e.this;
            eVar.s(eVar.f(), content, d.NATIVE);
            R4.h.n(content);
            C2298a c2298aE = e.this.e();
            boolean zR = e.this.r();
            InterfaceC2305h interfaceC2305hG = e.f20472k.g(content.getClass());
            if (interfaceC2305hG == null) {
                return null;
            }
            C2307j.k(c2298aE, new a(c2298aE, content, zR), interfaceC2305hG);
            return c2298aE;
        }
    }

    private final class f extends AbstractC2308k.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f20495c;

        public static final class a implements C2307j.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2298a f20497a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ S4.e f20498b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f20499c;

            a(C2298a c2298a, S4.e eVar, boolean z10) {
                this.f20497a = c2298a;
                this.f20498b = eVar;
                this.f20499c = z10;
            }

            @Override // p286v4.C2307j.a
            public Bundle a() {
                return R4.d.c(this.f20497a.c(), this.f20498b, this.f20499c);
            }

            @Override // p286v4.C2307j.a
            public Bundle getParameters() {
                return R4.f.g(this.f20497a.c(), this.f20498b, this.f20499c);
            }
        }

        public f() {
            super();
            this.f20495c = d.NATIVE;
        }

        @Override // p286v4.AbstractC2308k.b
        public Object c() {
            return this.f20495c;
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(S4.e content, boolean z10) {
            q.g(content, "content");
            return (content instanceof l) && e.f20472k.d(content.getClass());
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C2298a b(S4.e content) {
            q.g(content, "content");
            R4.h.o(content);
            C2298a c2298aE = e.this.e();
            boolean zR = e.this.r();
            InterfaceC2305h interfaceC2305hG = e.f20472k.g(content.getClass());
            if (interfaceC2305hG == null) {
                return null;
            }
            C2307j.k(c2298aE, new a(c2298aE, content, zR), interfaceC2305hG);
            return c2298aE;
        }
    }

    private final class g extends AbstractC2308k.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f20500c;

        public g() {
            super();
            this.f20500c = d.WEB;
        }

        private final k e(k kVar, UUID uuid) {
            k.a aVarR = new k.a().r(kVar);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = kVar.z().size();
            for (int i10 = 0; i10 < size; i10++) {
                S4.j jVarD = (S4.j) kVar.z().get(i10);
                Bitmap bitmapO = jVarD.o();
                if (bitmapO != null) {
                    K.a aVarD = K.d(uuid, bitmapO);
                    jVarD = new S4.j.a().i(jVarD).m(Uri.parse(aVarD.b())).k(null).d();
                    arrayList2.add(aVarD);
                }
                arrayList.add(jVarD);
            }
            aVarR.s(arrayList);
            K.a(arrayList2);
            return aVarR.p();
        }

        private final String g(S4.e eVar) {
            if ((eVar instanceof S4.g) || (eVar instanceof k)) {
                return "share";
            }
            return null;
        }

        @Override // p286v4.AbstractC2308k.b
        public Object c() {
            return this.f20500c;
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(S4.e content, boolean z10) {
            q.g(content, "content");
            return e.f20472k.e(content);
        }

        @Override // p286v4.AbstractC2308k.b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public C2298a b(S4.e content) {
            Bundle bundleC;
            q.g(content, "content");
            e eVar = e.this;
            eVar.s(eVar.f(), content, d.WEB);
            C2298a c2298aE = e.this.e();
            R4.h.p(content);
            if (content instanceof S4.g) {
                bundleC = o.b((S4.g) content);
            } else {
                if (!(content instanceof k)) {
                    return null;
                }
                bundleC = o.c(e((k) content, c2298aE.c()));
            }
            C2307j.m(c2298aE, g(content), bundleC);
            return c2298aE;
        }
    }

    public /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20502a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.AUTOMATIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.WEB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20502a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(Activity activity) {
        this(activity, f20474m);
        q.g(activity, "activity");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(Context context, S4.e eVar, d dVar) {
        String str;
        if (this.f20476i) {
            dVar = d.AUTOMATIC;
        }
        int i10 = h.f20502a[dVar.ordinal()];
        String str2 = "unknown";
        if (i10 == 1) {
            str = "automatic";
        } else if (i10 != 2) {
            str = i10 != 3 ? "unknown" : SentryStackFrame.JsonKeys.NATIVE;
        } else {
            str = "web";
        }
        InterfaceC2305h interfaceC2305hG = f20472k.g(eVar.getClass());
        if (interfaceC2305hG == i.SHARE_DIALOG) {
            str2 = "status";
        } else if (interfaceC2305hG == i.PHOTOS) {
            str2 = "photo";
        } else if (interfaceC2305hG == i.VIDEO) {
            str2 = RRWebVideoEvent.EVENT_TAG;
        }
        P pA = P.f8611b.a(context, M.n());
        Bundle bundle = new Bundle();
        bundle.putString("fb_share_dialog_show", str);
        bundle.putString("fb_share_dialog_content_type", str2);
        pA.g("fb_share_dialog_show", bundle);
    }

    @Override // p286v4.AbstractC2308k
    protected C2298a e() {
        return new C2298a(h(), null, 2, null);
    }

    @Override // p286v4.AbstractC2308k
    protected List g() {
        return this.f20477j;
    }

    @Override // p286v4.AbstractC2308k
    protected void k(C2302e callbackManager, InterfaceC1508v callback) {
        q.g(callbackManager, "callbackManager");
        q.g(callback, "callback");
        m.w(h(), callbackManager, callback);
    }

    public boolean q(S4.e content, d mode) {
        q.g(content, "content");
        q.g(mode, "mode");
        Object obj = mode;
        if (mode == d.AUTOMATIC) {
            obj = AbstractC2308k.f36615g;
        }
        return c(content, obj);
    }

    public boolean r() {
        return this.f20475h;
    }

    public void t(boolean z10) {
        this.f20475h = z10;
    }

    public void u(S4.e content, d mode) {
        q.g(content, "content");
        q.g(mode, "mode");
        boolean z10 = mode == d.AUTOMATIC;
        this.f20476i = z10;
        Object obj = mode;
        if (z10) {
            obj = AbstractC2308k.f36615g;
        }
        n(content, obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Activity activity, int i10) {
        super(activity, i10);
        q.g(activity, "activity");
        this.f20476i = true;
        this.f20477j = AbstractC2399p.g(new C0365e(), new c(), new g(), new a(), new f());
        m.y(i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(Fragment fragment, int i10) {
        this(new B(fragment), i10);
        q.g(fragment, "fragment");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(android.app.Fragment fragment, int i10) {
        this(new B(fragment), i10);
        q.g(fragment, "fragment");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(B fragmentWrapper, int i10) {
        super(fragmentWrapper, i10);
        q.g(fragmentWrapper, "fragmentWrapper");
        this.f20476i = true;
        this.f20477j = AbstractC2399p.g(new C0365e(), new c(), new g(), new a(), new f());
        m.y(i10);
    }
}
