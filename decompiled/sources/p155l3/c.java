package p155l3;

import A4.a;
import Z2.f;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f31790a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f31791b = AbstractC2399p.n(Switch.class, Spinner.class, DatePicker.class, TimePicker.class, RadioGroup.class, RatingBar.class, EditText.class, AdapterView.class);

    private c() {
    }

    public static final List a(View view) {
        if (a.c(c.class)) {
            return null;
        }
        try {
            q.g(view, "view");
            ArrayList arrayList = new ArrayList();
            Iterator it = f31791b.iterator();
            while (it.hasNext()) {
                if (((Class) it.next()).isInstance(view)) {
                    return arrayList;
                }
            }
            if (view.isClickable()) {
                arrayList.add(view);
            }
            Iterator it2 = f.b(view).iterator();
            while (it2.hasNext()) {
                arrayList.addAll(a((View) it2.next()));
            }
            return arrayList;
        } catch (Throwable th) {
            a.b(th, c.class);
            return null;
        }
    }

    public static final JSONObject b(View view, View clickedView) {
        if (a.c(c.class)) {
            return null;
        }
        try {
            q.g(view, "view");
            q.g(clickedView, "clickedView");
            JSONObject jSONObject = new JSONObject();
            if (view == clickedView) {
                try {
                    jSONObject.put("is_interacted", true);
                } catch (JSONException unused) {
                }
            }
            e(view, jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator it = f.b(view).iterator();
            while (it.hasNext()) {
                jSONArray.put(b((View) it.next(), clickedView));
            }
            jSONObject.put("childviews", jSONArray);
            return jSONObject;
        } catch (Throwable th) {
            a.b(th, c.class);
            return null;
        }
    }

    private final List c(View view) {
        if (a.c(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (View view2 : f.b(view)) {
                String strK = f.k(view2);
                if (strK.length() > 0) {
                    arrayList.add(strK);
                }
                arrayList.addAll(c(view2));
            }
            return arrayList;
        } catch (Throwable th) {
            a.b(th, this);
            return null;
        }
    }

    public static final String d(View hostView) {
        if (a.c(c.class)) {
            return null;
        }
        try {
            q.g(hostView, "hostView");
            String strK = f.k(hostView);
            if (strK.length() > 0) {
                return strK;
            }
            String strJoin = TextUtils.join(" ", f31790a.c(hostView));
            q.f(strJoin, "join(\" \", childrenText)");
            return strJoin;
        } catch (Throwable th) {
            a.b(th, c.class);
            return null;
        }
    }

    public static final void e(View view, JSONObject json) {
        if (a.c(c.class)) {
            return;
        }
        try {
            q.g(view, "view");
            q.g(json, "json");
            try {
                String strK = f.k(view);
                String strI = f.i(view);
                json.put("classname", view.getClass().getSimpleName());
                json.put("classtypebitmask", f.c(view));
                if (strK.length() > 0) {
                    json.put("text", strK);
                }
                if (strI.length() > 0) {
                    json.put("hint", strI);
                }
                if (view instanceof EditText) {
                    json.put("inputtype", ((EditText) view).getInputType());
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            a.b(th, c.class);
        }
    }
}
