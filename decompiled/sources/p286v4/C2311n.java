package p286v4;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o;
import com.facebook.C1512z;
import com.facebook.M;
import io.sentry.protocol.Message;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;

/* JADX INFO: renamed from: v4.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2311n extends DialogInterfaceOnCancelListenerC1186o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f36625b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Dialog f36626a;

    /* JADX INFO: renamed from: v4.n$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(C2311n this$0, Bundle bundle, C1512z c1512z) {
        q.g(this$0, "this$0");
        this$0.C(bundle, c1512z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(C2311n this$0, Bundle bundle, C1512z c1512z) {
        q.g(this$0, "this$0");
        this$0.D(bundle);
    }

    private final void C(Bundle bundle, C1512z c1512z) {
        AbstractActivityC1191u activity = getActivity();
        if (activity == null) {
            return;
        }
        Intent intent = activity.getIntent();
        q.f(intent, "fragmentActivity.intent");
        activity.setResult(c1512z == null ? -1 : 0, M.p(intent, bundle, c1512z));
        activity.finish();
    }

    private final void D(Bundle bundle) {
        AbstractActivityC1191u activity = getActivity();
        if (activity == null) {
            return;
        }
        Intent intent = new Intent();
        if (bundle == null) {
            bundle = new Bundle();
        }
        intent.putExtras(bundle);
        activity.setResult(-1, intent);
        activity.finish();
    }

    public final void E(Dialog dialog) {
        this.f36626a = dialog;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        q.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if ((this.f36626a instanceof d0) && isResumed()) {
            Dialog dialog = this.f36626a;
            q.e(dialog, "null cannot be cast to non-null type com.facebook.internal.WebDialog");
            ((d0) dialog).x();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        z();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f36626a;
        if (dialog != null) {
            q.e(dialog, "null cannot be cast to non-null type android.app.Dialog");
            return dialog;
        }
        C(null, null);
        setShowsDialog(false);
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        q.f(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Dialog dialog = this.f36626a;
        if (dialog instanceof d0) {
            q.e(dialog, "null cannot be cast to non-null type com.facebook.internal.WebDialog");
            ((d0) dialog).x();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void z() {
        AbstractActivityC1191u activity;
        d0 d0VarA;
        if (this.f36626a == null && (activity = getActivity()) != null) {
            Intent intent = activity.getIntent();
            q.f(intent, "intent");
            Bundle bundleA = M.A(intent);
            if (bundleA != null ? bundleA.getBoolean("is_fallback", false) : false) {
                String string = bundleA != null ? bundleA.getString("url") : null;
                if (Y.e0(string)) {
                    Y.l0("FacebookDialogFragment", "Cannot start a fallback WebDialog with an empty/missing 'url'");
                    activity.finish();
                    return;
                }
                N n10 = N.f30998a;
                String str = String.format("fb%s://bridge/", Arrays.copyOf(new Object[]{M.n()}, 1));
                q.f(str, "format(format, *args)");
                r.a aVar = r.f36639q;
                q.e(string, "null cannot be cast to non-null type kotlin.String");
                d0VarA = aVar.a(activity, string, str);
                d0VarA.B(new d0.d() { // from class: v4.m
                    @Override // v4.d0.d
                    public final void a(Bundle bundle, C1512z c1512z) {
                        C2311n.B(this.f36624a, bundle, c1512z);
                    }
                });
            } else {
                String string2 = bundleA != null ? bundleA.getString("action") : null;
                Bundle bundle = bundleA != null ? bundleA.getBundle(Message.JsonKeys.PARAMS) : null;
                if (Y.e0(string2)) {
                    Y.l0("FacebookDialogFragment", "Cannot start a WebDialog with an empty/missing 'actionName'");
                    activity.finish();
                    return;
                } else {
                    q.e(string2, "null cannot be cast to non-null type kotlin.String");
                    d0VarA = new d0.a(activity, string2, bundle).h(new d0.d() { // from class: v4.l
                        @Override // v4.d0.d
                        public final void a(Bundle bundle2, C1512z c1512z) {
                            C2311n.A(this.f36623a, bundle2, c1512z);
                        }
                    }).a();
                }
            }
            this.f36626a = d0VarA;
        }
    }
}
