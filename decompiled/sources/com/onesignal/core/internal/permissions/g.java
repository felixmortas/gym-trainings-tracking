package com.onesignal.core.internal.permissions;

import Tb.AbstractC0932i;
import Tb.J;
import Tb.U;
import Wb.AbstractC1026f;
import Wb.G;
import Wb.r;
import android.app.Activity;
import androidx.lifecycle.I;
import kotlin.Lazy;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.k;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends I {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f24092l = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f24093d = k.a(e.f24113a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lazy f24094e = k.a(d.f24112a);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r f24095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final G f24096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final r f24097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final G f24098i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f24099j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f24100k;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24103c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f24104d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f24106f;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24104d = obj;
            this.f24106f |= androidx.customview.widget.a.INVALID_ID;
            return g.this.o(null, null, null, this);
        }
    }

    static final class c extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String[] f24108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int[] f24109c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g f24110d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f24111e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String[] strArr, int[] iArr, g gVar, boolean z10, Ab.d dVar) {
            super(2, dVar);
            this.f24108b = strArr;
            this.f24109c = iArr;
            this.f24110d = gVar;
            this.f24111e = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new c(this.f24108b, this.f24109c, this.f24110d, this.f24111e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((c) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            Object objE = Bb.b.e();
            int i10 = this.f24107a;
            if (i10 == 0) {
                s.b(obj);
                this.f24107a = 1;
                if (U.a(500L, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            String[] strArr = this.f24108b;
            boolean zT = false;
            if (strArr.length == 0) {
                z10 = false;
            } else {
                String str = strArr[0];
                int[] iArr = this.f24109c;
                boolean z11 = !(iArr.length == 0) && iArr[0] == 0;
                if (z11) {
                    this.f24110d.l().h("OneSignal", "USER_RESOLVED_PERMISSION_" + str, kotlin.coroutines.jvm.internal.b.a(true));
                } else {
                    zT = this.f24110d.t(str, this.f24111e);
                }
                this.f24110d.l().h("OneSignal", "PROMPTED_PERMISSION_" + str, kotlin.coroutines.jvm.internal.b.a(true));
                z10 = zT;
                zT = z11;
            }
            this.f24110d.j(zT, z10);
            this.f24110d.f24095f.setValue(kotlin.coroutines.jvm.internal.b.a(true));
            return H.f36859a;
        }
    }

    static final class d extends kotlin.jvm.internal.r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f24112a = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final W7.a invoke() {
            return (W7.a) com.onesignal.f.f24271a.f().l(W7.a.class);
        }
    }

    static final class e extends kotlin.jvm.internal.r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f24113a = new e();

        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.core.internal.permissions.impl.a invoke() {
            return (com.onesignal.core.internal.permissions.impl.a) com.onesignal.f.f24271a.f().l(com.onesignal.core.internal.permissions.impl.a.class);
        }
    }

    public g() {
        Boolean bool = Boolean.FALSE;
        r rVarA = Wb.I.a(bool);
        this.f24095f = rVarA;
        this.f24096g = AbstractC1026f.a(rVarA);
        r rVarA2 = Wb.I.a(bool);
        this.f24097h = rVarA2;
        this.f24098i = AbstractC1026f.a(rVarA2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(boolean z10, boolean z11) {
        H h10;
        String str = this.f24099j;
        if (str != null) {
            f.a aVarD = m().d(str);
            if (aVarD == null) {
                throw new RuntimeException("Missing handler for permissionRequestType: " + str);
            }
            if (z10) {
                aVarD.a();
            } else {
                aVarD.d(z11);
            }
            h10 = H.f36859a;
        } else {
            h10 = null;
        }
        if (h10 == null) {
            com.onesignal.debug.internal.logging.a.f("PermissionsViewModel: Cannot resolve callback because permissionRequestType is null. Ending permission flow.", null, 2, null);
            this.f24095f.setValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final W7.a l() {
        return (W7.a) this.f24094e.getValue();
    }

    private final com.onesignal.core.internal.permissions.impl.a m() {
        return (com.onesignal.core.internal.permissions.impl.a) this.f24093d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean t(String str, boolean z10) {
        if (!m().e()) {
            return false;
        }
        String str2 = "USER_RESOLVED_PERMISSION_" + str;
        boolean zF = m().f();
        if (zF && !z10) {
            l().h("OneSignal", str2, Boolean.TRUE);
            return false;
        }
        Boolean bool = Boolean.FALSE;
        Boolean boolB = l().b("OneSignal", "PROMPTED_PERMISSION_" + str, bool);
        if ((boolB != null ? boolB.booleanValue() : false) && !zF && !z10) {
            l().h("OneSignal", str2, Boolean.TRUE);
            return true;
        }
        Boolean boolB2 = l().b("OneSignal", str2, bool);
        if (boolB2 != null) {
            return boolB2.booleanValue();
        }
        return false;
    }

    @Override // androidx.lifecycle.I
    protected void d() {
        super.d();
    }

    public final String k() {
        return this.f24099j;
    }

    public final G n() {
        return this.f24096g;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(Activity activity, String str, String str2, Ab.d dVar) {
        b bVar;
        g gVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f24106f;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f24106f = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object objI = bVar.f24104d;
        Object objE = Bb.b.e();
        int i11 = bVar.f24106f;
        if (i11 == 0) {
            s.b(objI);
            bVar.f24101a = this;
            bVar.f24102b = str;
            bVar.f24103c = str2;
            bVar.f24106f = 1;
            objI = com.onesignal.f.i(activity, bVar);
            if (objI == objE) {
                return objE;
            }
            gVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) bVar.f24103c;
            str = (String) bVar.f24102b;
            gVar = (g) bVar.f24101a;
            s.b(objI);
        }
        if (!((Boolean) objI).booleanValue()) {
            gVar.f24095f.setValue(kotlin.coroutines.jvm.internal.b.a(true));
            return kotlin.coroutines.jvm.internal.b.a(false);
        }
        if (str == null || str2 == null) {
            gVar.f24095f.setValue(kotlin.coroutines.jvm.internal.b.a(true));
            return kotlin.coroutines.jvm.internal.b.a(false);
        }
        gVar.f24099j = str;
        gVar.f24100k = str2;
        return kotlin.coroutines.jvm.internal.b.a(true);
    }

    public final void p(String[] permissions, int[] grantResults, boolean z10) {
        q.g(permissions, "permissions");
        q.g(grantResults, "grantResults");
        this.f24097h.setValue(Boolean.FALSE);
        AbstractC0932i.d(androidx.lifecycle.J.a(this), null, null, new c(permissions, grantResults, this, z10, null), 3, null);
    }

    public final void q(boolean z10) {
        m().g(z10);
    }

    public final void r() {
        this.f24097h.setValue(Boolean.FALSE);
    }

    public final boolean s() {
        if (((Boolean) this.f24097h.getValue()).booleanValue()) {
            return false;
        }
        this.f24097h.setValue(Boolean.TRUE);
        return true;
    }
}
