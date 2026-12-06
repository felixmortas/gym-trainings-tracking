package F4;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.Fragment;
import io.sentry.SentryBaseEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public class z extends Fragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f2603f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0767v.e f2605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0767v f2606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p070f.c f2607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f2608e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractActivityC1191u f2610b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AbstractActivityC1191u abstractActivityC1191u) {
            super(1);
            this.f2610b = abstractActivityC1191u;
        }

        public final void a(p070f.a result) {
            kotlin.jvm.internal.q.g(result, "result");
            if (result.j() == -1) {
                z.this.C().N(C0767v.f2546m.b(), result.j(), result.d());
            } else {
                this.f2610b.finish();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((p070f.a) obj);
            return p293vb.H.f36859a;
        }
    }

    public static final class c implements C0767v.a {
        c() {
        }

        @Override // F4.C0767v.a
        public void a() {
            z.this.L();
        }

        @Override // F4.C0767v.a
        public void b() {
            z.this.E();
        }
    }

    private final Function1 D(AbstractActivityC1191u abstractActivityC1191u) {
        return new b(abstractActivityC1191u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        View view = this.f2608e;
        if (view == null) {
            kotlin.jvm.internal.q.v("progressBar");
            view = null;
        }
        view.setVisibility(8);
        J();
    }

    private final void F(Activity activity) {
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity == null) {
            return;
        }
        this.f2604a = callingActivity.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(z this$0, C0767v.f outcome) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        kotlin.jvm.internal.q.g(outcome, "outcome");
        this$0.I(outcome);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(Function1 tmp0, p070f.a aVar) {
        kotlin.jvm.internal.q.g(tmp0, "$tmp0");
        tmp0.invoke(aVar);
    }

    private final void I(C0767v.f fVar) {
        this.f2605b = null;
        int i10 = fVar.f2584a == C0767v.f.a.CANCEL ? 0 : -1;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.facebook.LoginFragment:Result", fVar);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        AbstractActivityC1191u activity = getActivity();
        if (!isAdded() || activity == null) {
            return;
        }
        activity.setResult(i10, intent);
        activity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L() {
        View view = this.f2608e;
        if (view == null) {
            kotlin.jvm.internal.q.v("progressBar");
            view = null;
        }
        view.setVisibility(0);
        K();
    }

    public final p070f.c A() {
        p070f.c cVar = this.f2607d;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.q.v("launcher");
        return null;
    }

    protected int B() {
        return p233r3.d.f35102c;
    }

    public final C0767v C() {
        C0767v c0767v = this.f2606c;
        if (c0767v != null) {
            return c0767v;
        }
        kotlin.jvm.internal.q.v("loginClient");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        C().N(i10, i11, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Bundle bundleExtra;
        super.onCreate(bundle);
        C0767v c0767vZ = bundle != null ? (C0767v) bundle.getParcelable("loginClient") : null;
        if (c0767vZ != null) {
            c0767vZ.P(this);
        } else {
            c0767vZ = z();
        }
        this.f2606c = c0767vZ;
        C().Q(new C0767v.d() { // from class: F4.x
            @Override // F4.C0767v.d
            public final void a(C0767v.f fVar) {
                z.G(this.f2601a, fVar);
            }
        });
        AbstractActivityC1191u activity = getActivity();
        if (activity == null) {
            return;
        }
        F(activity);
        Intent intent = activity.getIntent();
        if (intent != null && (bundleExtra = intent.getBundleExtra("com.facebook.LoginFragment:Request")) != null) {
            this.f2605b = (C0767v.e) bundleExtra.getParcelable(SentryBaseEvent.JsonKeys.REQUEST);
        }
        p084g.h hVar = new p084g.h();
        final Function1 function1D = D(activity);
        p070f.c cVarRegisterForActivityResult = registerForActivityResult(hVar, new p070f.b() { // from class: F4.y
            @Override // p070f.b
            public final void a(Object obj) {
                z.H(function1D, (p070f.a) obj);
            }
        });
        kotlin.jvm.internal.q.f(cVarRegisterForActivityResult, "registerForActivityResul…andlerCallback(activity))");
        this.f2607d = cVarRegisterForActivityResult;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.q.g(inflater, "inflater");
        View viewInflate = inflater.inflate(B(), viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(p233r3.c.f35097d);
        kotlin.jvm.internal.q.f(viewFindViewById, "view.findViewById<View>(…in_fragment_progress_bar)");
        this.f2608e = viewFindViewById;
        C().O(new c());
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C().v();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        View view = getView();
        View viewFindViewById = view != null ? view.findViewById(p233r3.c.f35097d) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f2604a != null) {
            C().R(this.f2605b);
            return;
        }
        Log.e("LoginFragment", "Cannot call LoginFragment with a null calling package. This can occur if the launchMode of the caller is singleInstance.");
        AbstractActivityC1191u activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.q.g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putParcelable("loginClient", C());
    }

    protected C0767v z() {
        return new C0767v(this);
    }

    protected void J() {
    }

    protected void K() {
    }
}
