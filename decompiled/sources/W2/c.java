package W2;

import Rb.j;
import Rb.m;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f8890a = new c();

    private c() {
    }

    public static final List a(View view) {
        if (A4.a.c(c.class)) {
            return null;
        }
        try {
            q.g(view, "view");
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroupJ = Z2.f.j(view);
            if (viewGroupJ != null) {
                for (View view2 : Z2.f.b(viewGroupJ)) {
                    if (view != view2) {
                        arrayList.addAll(f8890a.c(view2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            A4.a.b(th, c.class);
            return null;
        }
    }

    public static final List b(View view) {
        if (A4.a.c(c.class)) {
            return null;
        }
        try {
            q.g(view, "view");
            ArrayList<String> arrayList = new ArrayList();
            arrayList.add(Z2.f.i(view));
            Object tag = view.getTag();
            if (tag != null) {
                arrayList.add(tag.toString());
            }
            CharSequence contentDescription = view.getContentDescription();
            if (contentDescription != null) {
                arrayList.add(contentDescription.toString());
            }
            try {
                if (view.getId() != -1) {
                    String resourceName = view.getResources().getResourceName(view.getId());
                    q.f(resourceName, "resourceName");
                    String[] strArr = (String[]) new j("/").h(resourceName, 0).toArray(new String[0]);
                    if (strArr.length == 2) {
                        arrayList.add(strArr[1]);
                    }
                }
            } catch (Resources.NotFoundException unused) {
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : arrayList) {
                if (str.length() > 0 && str.length() <= 100) {
                    String lowerCase = str.toLowerCase();
                    q.f(lowerCase, "this as java.lang.String).toLowerCase()");
                    arrayList2.add(lowerCase);
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            A4.a.b(th, c.class);
            return null;
        }
    }

    private final List c(View view) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof EditText) {
                return arrayList;
            }
            if (view instanceof TextView) {
                String string = ((TextView) view).getText().toString();
                if (string.length() > 0 && string.length() < 100) {
                    String lowerCase = string.toLowerCase();
                    q.f(lowerCase, "this as java.lang.String).toLowerCase()");
                    arrayList.add(lowerCase);
                    return arrayList;
                }
            } else {
                Iterator it = Z2.f.b(view).iterator();
                while (it.hasNext()) {
                    arrayList.addAll(c((View) it.next()));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final boolean d(String str, List list) {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (m.N(str, (String) it.next(), false, 2, null)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    public static final boolean e(List indicators, List keys) {
        if (A4.a.c(c.class)) {
            return false;
        }
        try {
            q.g(indicators, "indicators");
            q.g(keys, "keys");
            Iterator it = indicators.iterator();
            while (it.hasNext()) {
                if (f8890a.d((String) it.next(), keys)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            A4.a.b(th, c.class);
            return false;
        }
    }

    public static final boolean f(String text, String rule) {
        if (A4.a.c(c.class)) {
            return false;
        }
        try {
            q.g(text, "text");
            q.g(rule, "rule");
            return new j(rule).d(text);
        } catch (Throwable th) {
            A4.a.b(th, c.class);
            return false;
        }
    }
}
