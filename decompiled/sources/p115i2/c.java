package p115i2;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC2192n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p101h2.g;
import p101h2.h;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"SetJavaScriptEnabled"})
public final class c extends DialogInterfaceOnCancelListenerC1186o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f29487c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h.a f29488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Function1 f29489b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(h.a authenticationAttempt) {
            q.g(authenticationAttempt, "authenticationAttempt");
            c cVar = new c();
            Bundle bundle = new Bundle();
            bundle.putParcelable("authenticationAttempt", authenticationAttempt);
            cVar.setArguments(bundle);
            return cVar;
        }

        private a() {
        }
    }

    /* synthetic */ class b extends AbstractC2192n implements Function1 {
        b(Object obj) {
            super(1, obj, c.class, "onCallback", "onCallback(Lcom/RNAppleAuthentication/SignInWithAppleResult;)V", 0);
        }

        public final void b(g p10) {
            q.g(p10, "p0");
            ((c) this.receiver).A(p10);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((g) obj);
            return H.f36859a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(g gVar) {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
        Function1 function1 = this.f29489b;
        if (function1 == null) {
            return;
        }
        function1.invoke(gVar);
    }

    private final WebView z() {
        View view = getView();
        if (view instanceof WebView) {
            return (WebView) view;
        }
        return null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        q.g(dialog, "dialog");
        super.onCancel(dialog);
        A(g.a.f29297a);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        h.a aVar = arguments != null ? (h.a) arguments.getParcelable("authenticationAttempt") : null;
        q.d(aVar);
        this.f29488a = aVar;
        setStyle(0, p101h2.c.f29295a);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        q.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        WebView webView = new WebView(requireContext());
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        h.a aVar = this.f29488a;
        h.a aVar2 = null;
        if (aVar == null) {
            q.v("authenticationAttempt");
            aVar = null;
        }
        webView.addJavascriptInterface(new p101h2.b(aVar.o(), new b(this)), "FormInterceptorInterface");
        h.a aVar3 = this.f29488a;
        if (aVar3 == null) {
            q.v("authenticationAttempt");
            aVar3 = null;
        }
        webView.setWebViewClient(new p115i2.b(aVar3, p101h2.b.f29291c.a()));
        if (bundle != null) {
            Bundle bundle2 = bundle.getBundle("webView");
            if (bundle2 != null) {
                webView.restoreState(bundle2);
            }
            return webView;
        }
        h.a aVar4 = this.f29488a;
        if (aVar4 == null) {
            q.v("authenticationAttempt");
        } else {
            aVar2 = aVar4;
        }
        webView.loadUrl(aVar2.d());
        return webView;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        q.g(outState, "outState");
        super.onSaveInstanceState(outState);
        Bundle bundle = new Bundle();
        WebView webViewZ = z();
        if (webViewZ != null) {
            webViewZ.saveState(bundle);
        }
        H h10 = H.f36859a;
        outState.putBundle("webView", bundle);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -1);
    }

    public final void y(Function1 callback) {
        q.g(callback, "callback");
        this.f29489b = callback;
    }
}
