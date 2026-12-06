package com.onesignal.core.activities;

import Tb.AbstractC0932i;
import Tb.J;
import Wb.AbstractC1026f;
import Wb.G;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.AbstractC1212p;
import androidx.lifecycle.K;
import androidx.lifecycle.L;
import androidx.lifecycle.N;
import kotlin.Lazy;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class PermissionsActivity extends ComponentActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lazy f23780a = new K(kotlin.jvm.internal.K.b(com.onesignal.core.internal.permissions.g.class), new f(this), new e(this), new g(null, this));

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f23782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f23783c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f23785e;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f23783c = obj;
            this.f23785e |= androidx.customview.widget.a.INVALID_ID;
            return PermissionsActivity.this.v(null, this);
        }
    }

    static final class b extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23786a;

        static final class a extends l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23788a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ boolean f23789b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ PermissionsActivity f23790c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(PermissionsActivity permissionsActivity, Ab.d dVar) {
                super(2, dVar);
                this.f23790c = permissionsActivity;
            }

            public final Object a(boolean z10, Ab.d dVar) {
                return ((a) create(Boolean.valueOf(z10), dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Object obj, Ab.d dVar) {
                a aVar = new a(this.f23790c, dVar);
                aVar.f23789b = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((Boolean) obj).booleanValue(), (Ab.d) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Bb.b.e();
                if (this.f23788a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                if (this.f23789b) {
                    this.f23790c.t();
                }
                return H.f36859a;
            }
        }

        b(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return PermissionsActivity.this.new b(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((b) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f23786a;
            if (i10 == 0) {
                s.b(obj);
                G gN = PermissionsActivity.this.u().n();
                a aVar = new a(PermissionsActivity.this, null);
                this.f23786a = 1;
                if (AbstractC1026f.f(gN, aVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return H.f36859a;
        }
    }

    static final class c extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23791a;

        c(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return PermissionsActivity.this.new c(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((c) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f23791a;
            if (i10 == 0) {
                s.b(obj);
                if (PermissionsActivity.this.u().k() == null) {
                    PermissionsActivity permissionsActivity = PermissionsActivity.this;
                    Bundle extras = permissionsActivity.getIntent().getExtras();
                    this.f23791a = 1;
                    if (permissionsActivity.v(extras, this) == objE) {
                        return objE;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return H.f36859a;
        }
    }

    static final class d extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23793a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Intent f23795c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Intent intent, Ab.d dVar) {
            super(2, dVar);
            this.f23795c = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return PermissionsActivity.this.new d(this.f23795c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((d) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f23793a;
            if (i10 == 0) {
                s.b(obj);
                PermissionsActivity permissionsActivity = PermissionsActivity.this;
                Bundle extras = this.f23795c.getExtras();
                this.f23793a = 1;
                if (permissionsActivity.v(extras, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return H.f36859a;
        }
    }

    public static final class e extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f23796a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ComponentActivity componentActivity) {
            super(0);
            this.f23796a = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final L.b invoke() {
            L.b defaultViewModelProviderFactory = this.f23796a.getDefaultViewModelProviderFactory();
            q.f(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public static final class f extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f23797a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ComponentActivity componentActivity) {
            super(0);
            this.f23797a = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final N invoke() {
            N viewModelStore = this.f23797a.getViewModelStore();
            q.f(viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    public static final class g extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f23798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f23799b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.f23798a = function0;
            this.f23799b = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p113i0.a invoke() {
            p113i0.a aVar;
            Function0 function0 = this.f23798a;
            if (function0 != null && (aVar = (p113i0.a) function0.invoke()) != null) {
                return aVar;
            }
            p113i0.a defaultViewModelCreationExtras = this.f23799b.getDefaultViewModelCreationExtras();
            q.f(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        finish();
        overridePendingTransition(com.onesignal.core.a.f23778a, com.onesignal.core.a.f23779b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.onesignal.core.internal.permissions.g u() {
        return (com.onesignal.core.internal.permissions.g) this.f23780a.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(Bundle bundle, Ab.d dVar) {
        a aVar;
        String string;
        PermissionsActivity permissionsActivity;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f23785e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f23785e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object objO = aVar.f23783c;
        Object objE = Bb.b.e();
        int i11 = aVar.f23785e;
        if (i11 == 0) {
            s.b(objO);
            if (bundle != null) {
                x(bundle);
                String string2 = bundle.getString("INTENT_EXTRA_PERMISSION_TYPE");
                string = bundle.getString("INTENT_EXTRA_ANDROID_PERMISSION_STRING");
                com.onesignal.core.internal.permissions.g gVarU = u();
                aVar.f23781a = this;
                aVar.f23782b = string;
                aVar.f23785e = 1;
                objO = gVarU.o(this, string2, string, aVar);
                if (objO == objE) {
                    return objE;
                }
                permissionsActivity = this;
            }
            return H.f36859a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        string = (String) aVar.f23782b;
        permissionsActivity = (PermissionsActivity) aVar.f23781a;
        s.b(objO);
        if (!((Boolean) objO).booleanValue()) {
            permissionsActivity.t();
        } else if (string != null) {
            permissionsActivity.w(string);
        }
        return H.f36859a;
    }

    private final void w(String str) {
        if (u().s()) {
            u().q(androidx.core.app.b.x(this, str));
            androidx.core.app.b.u(this, new String[]{str}, 2);
        }
    }

    private final void x(Bundle bundle) {
        q.d(bundle);
        String string = bundle.getString("INTENT_EXTRA_CALLBACK_CLASS");
        try {
            Class.forName(string);
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Could not find callback class for PermissionActivity: " + string);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getExtras() == null) {
            t();
        } else {
            AbstractC0932i.d(AbstractC1212p.a(this), null, null, new b(null), 3, null);
            AbstractC0932i.d(AbstractC1212p.a(this), null, null, new c(null), 3, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        q.g(intent, "intent");
        super.onNewIntent(intent);
        AbstractC0932i.d(AbstractC1212p.a(this), null, null, new d(intent, null), 3, null);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        u().r();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] permissions, int[] grantResults) {
        q.g(permissions, "permissions");
        q.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i10, permissions, grantResults);
        if (i10 == 2) {
            u().p(permissions, grantResults, permissions.length == 0 ? false : androidx.core.app.b.x(this, permissions[0]));
        }
    }
}
