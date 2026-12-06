package p200o9;

import Jb.q;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.views.view.ReactViewGroup;
import io.sentry.protocol.SentryThread;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p148k9.a;
import p148k9.b;
import p148k9.d;
import p161l9.e;
import p161l9.f;
import p161l9.h;
import p161l9.i;
import p161l9.k;
import p278u9.c;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f33427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReactViewGroup f33428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ThemedReactContext f33429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f33430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EditText f33431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f33432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextWatcher f33433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Function0 f33434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View.OnLayoutChangeListener f33435i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Function1 f33436j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final q f33437k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalFocusChangeListener f33438l;

    public g(View view, ReactViewGroup eventPropagationView, ThemedReactContext themedReactContext) {
        kotlin.jvm.internal.q.g(view, "view");
        kotlin.jvm.internal.q.g(eventPropagationView, "eventPropagationView");
        this.f33427a = view;
        this.f33428b = eventPropagationView;
        this.f33429c = themedReactContext;
        this.f33430d = UIManagerHelper.getSurfaceId(eventPropagationView);
        this.f33432f = h.a();
        this.f33435i = new View.OnLayoutChangeListener() { // from class: o9.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                g.j(this.f33421a, view2, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        };
        this.f33436j = new Function1() { // from class: o9.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g.m(this.f33422a, (String) obj);
            }
        };
        this.f33437k = new q() { // from class: o9.d
            @Override // Jb.q
            public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return g.k(this.f33423a, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Double) obj3).doubleValue(), ((Double) obj4).doubleValue(), ((Double) obj5).doubleValue(), ((Double) obj6).doubleValue());
            }
        };
        ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener = new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: o9.e
            @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
            public final void onGlobalFocusChanged(View view2, View view3) {
                g.h(this.f33424a, view2, view3);
            }
        };
        this.f33438l = onGlobalFocusChangeListener;
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
    }

    private final void g(b bVar) {
        if (kotlin.jvm.internal.q.b(bVar, this.f33432f)) {
            return;
        }
        this.f33432f = bVar;
        i.a(this.f33429c, this.f33428b.getId(), new a(this.f33430d, this.f33428b.getId(), bVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(g gVar, View view, View view2) {
        View viewC = null;
        if (view2 == null || view != null) {
            EditText editText = gVar.f33431e;
            if (editText != null) {
                editText.removeOnLayoutChangeListener(gVar.f33435i);
            }
            final EditText editText2 = gVar.f33431e;
            if (editText2 != null) {
                final TextWatcher textWatcher = gVar.f33433g;
                editText2.post(new Runnable() { // from class: o9.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.i(textWatcher, editText2);
                    }
                });
            }
            Function0 function0 = gVar.f33434h;
            if (function0 != null) {
                function0.invoke();
            }
            gVar.f33431e = null;
        }
        if (view2 instanceof EditText) {
            EditText editText3 = (EditText) view2;
            gVar.f33431e = editText3;
            editText3.addOnLayoutChangeListener(gVar.f33435i);
            gVar.l();
            gVar.f33433g = e.d(editText3, gVar.f33436j);
            gVar.f33434h = e.b(editText3, gVar.f33437k);
            p278u9.a.f36230a.c(editText3);
            c cVar = c.f36233a;
            p291v9.i iVarE = cVar.e(view2);
            if (iVarE != null) {
                viewC = iVarE;
            } else {
                ThemedReactContext themedReactContext = gVar.f33429c;
                if (themedReactContext != null) {
                    viewC = h.c(themedReactContext);
                }
            }
            List listH = cVar.h(viewC);
            int iIndexOf = listH.indexOf(view2);
            ThemedReactContext themedReactContext2 = gVar.f33429c;
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt(SentryThread.JsonKeys.CURRENT, iIndexOf);
            writableMapCreateMap.putInt("count", listH.size());
            H h10 = H.f36859a;
            kotlin.jvm.internal.q.f(writableMapCreateMap, "apply(...)");
            i.b(themedReactContext2, "KeyboardController::focusDidSet", writableMapCreateMap);
        }
        if (view2 == null) {
            gVar.g(h.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(TextWatcher textWatcher, EditText editText) {
        if (textWatcher != null) {
            editText.removeTextChangedListener(textWatcher);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(g gVar, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        gVar.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H k(g gVar, int i10, int i11, double d10, double d11, double d12, double d13) {
        EditText editText = gVar.f33431e;
        if (editText == null) {
            return H.f36859a;
        }
        gVar.l();
        i.a(gVar.f33429c, gVar.f33428b.getId(), new p148k9.c(gVar.f33430d, gVar.f33428b.getId(), new d(editText.getId(), d10, d11, d12, d13, i10, i11)));
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H m(g gVar, String text) {
        kotlin.jvm.internal.q.g(text, "text");
        gVar.l();
        i.a(gVar.f33429c, gVar.f33428b.getId(), new p148k9.e(gVar.f33430d, gVar.f33428b.getId(), text));
        return H.f36859a;
    }

    public final void f() {
        this.f33427a.getViewTreeObserver().removeOnGlobalFocusChangeListener(this.f33438l);
    }

    public final void l() {
        EditText editText = this.f33431e;
        if (editText == null) {
            return;
        }
        int[] iArrB = k.b(editText);
        g(new b(f.a(editText.getX()), f.a(editText.getY()), f.a(editText.getWidth()), f.a(editText.getHeight()), f.a(iArrB[0]), f.a(iArrB[1]), editText.getId(), e.g(editText)));
    }
}
