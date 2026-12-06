package p101h2;

import Rb.m;
import android.webkit.JavascriptInterface;
import com.amazon.a.a.o.b.f;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.SentryThread;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f29291c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f29292d = "function parseForm(form){\n\n    var values = '';\n    for(var i=0 ; i< form.elements.length; i++){\n        values +=\n            form.elements[i].name +\n            '=' +\n            form.elements[i].value +\n            '|'\n    }\n    FormInterceptorInterface.processFormData(values);\n}\n\n\nfor(var i=0 ; i< document.forms.length ; i++){\n    parseForm(document.forms[i]);\n}";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f29294b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return b.f29292d;
        }

        private a() {
        }
    }

    public b(String expectedState, Function1 callback) {
        q.g(expectedState, "expectedState");
        q.g(callback, "callback");
        this.f29293a = expectedState;
        this.f29294b = callback;
    }

    @JavascriptInterface
    public final void processFormData(String formData) {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        q.g(formData, "formData");
        List listZ0 = m.z0(formData, new String[]{f.f17906c}, false, 0, 6, null);
        Iterator it = listZ0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!m.I((String) next, "id_token", false, 2, null));
        String str = (String) next;
        Iterator it2 = listZ0.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!m.I((String) next2, "code", false, 2, null));
        String str2 = (String) next2;
        Iterator it3 = listZ0.iterator();
        do {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
        } while (!m.I((String) next3, SentryThread.JsonKeys.STATE, false, 2, null));
        String str3 = (String) next3;
        Iterator it4 = listZ0.iterator();
        do {
            if (!it4.hasNext()) {
                next4 = null;
                break;
            }
            next4 = it4.next();
        } while (!m.I((String) next4, SentryBaseEvent.JsonKeys.USER, false, 2, null));
        String str4 = (String) next4;
        if (str3 == null || (str2 == null && str == null && str4 == null)) {
            this.f29294b.invoke(g.a.f29297a);
            return;
        }
        String strK0 = m.K0(str3, f.f17905b, null, 2, null);
        String strK1 = str2 != null ? m.K0(str2, f.f17905b, null, 2, null) : null;
        String strK2 = str != null ? m.K0(str, f.f17905b, null, 2, null) : null;
        String strK3 = str4 != null ? m.K0(str4, f.f17905b, null, 2, null) : null;
        if (!q.b(strK0, this.f29293a)) {
            this.f29294b.invoke(new g.b(new IllegalArgumentException("state does not match")));
            return;
        }
        Function1 function1 = this.f29294b;
        if (strK1 == null) {
            strK1 = "";
        }
        if (strK2 == null) {
            strK2 = "";
        }
        if (strK3 == null) {
            strK3 = "";
        }
        function1.invoke(new g.c(strK1, strK2, strK0, strK3));
    }
}
