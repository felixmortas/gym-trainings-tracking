package p278u9;

import Ob.e;
import Ob.k;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.q;
import p291v9.i;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f36233a = new c();

    private c() {
    }

    private final EditText b(View view, int i10) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return null;
        }
        int iIndexOfChild = viewGroup.indexOfChild(view);
        int i11 = i10 > 0 ? iIndexOfChild + 1 : iIndexOfChild - 1;
        int childCount = i10 > 0 ? viewGroup.getChildCount() : -1;
        while (i11 != childCount) {
            View childAt = viewGroup.getChildAt(i11);
            q.d(childAt);
            EditText editTextD = d(childAt, i10);
            if (editTextD != null) {
                return editTextD;
            }
            i11 += i10;
        }
        if (viewGroup instanceof i) {
            return null;
        }
        return b(viewGroup, i10);
    }

    private final EditText c(ViewGroup viewGroup, int i10) {
        int childCount = viewGroup.getChildCount();
        e eVarQ = i10 > 0 ? k.q(0, childCount) : k.m(childCount - 1, 0);
        int iE = eVarQ.e();
        int iF = eVarQ.f();
        int iG = eVarQ.g();
        if ((iG <= 0 || iE > iF) && (iG >= 0 || iF > iE)) {
            return null;
        }
        while (true) {
            View childAt = viewGroup.getChildAt(iE);
            q.d(childAt);
            EditText editTextD = d(childAt, i10);
            if (editTextD != null) {
                return editTextD;
            }
            if (iE == iF) {
                return null;
            }
            iE += iG;
        }
    }

    private final EditText d(View view, int i10) {
        if (j(view)) {
            q.e(view, "null cannot be cast to non-null type android.widget.EditText");
            return (EditText) view;
        }
        if (!(view instanceof ViewGroup) || (view instanceof i)) {
            return null;
        }
        return c((ViewGroup) view, i10);
    }

    private final EditText f(View view) {
        return b(view, 1);
    }

    private final EditText g(View view) {
        return b(view, -1);
    }

    private static final void i(List list, View view) {
        if (f36233a.j(view)) {
            q.e(view, "null cannot be cast to non-null type android.widget.EditText");
            list.add((EditText) view);
        } else {
            if (!(view instanceof ViewGroup) || (view instanceof i)) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                i(list, viewGroup.getChildAt(i10));
            }
        }
    }

    private final boolean j(View view) {
        return (view instanceof EditText) && ((EditText) view).isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(EditText editText) {
        p161l9.e.e(editText);
    }

    public final i e(View view) {
        for (ViewParent parent = view != null ? view.getParent() : null; parent != null; parent = parent.getParent()) {
            if (parent instanceof i) {
                return (i) parent;
            }
        }
        return null;
    }

    public final List h(View view) {
        ArrayList arrayList = new ArrayList();
        if (!(view instanceof i)) {
            i(arrayList, view);
            return arrayList;
        }
        i iVar = (i) view;
        int childCount = iVar.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            i(arrayList, iVar.getChildAt(i10));
        }
        return arrayList;
    }

    public final void k(String direction, View view) {
        q.g(direction, "direction");
        q.g(view, "view");
        final EditText editTextF = q.b(direction, "next") ? f(view) : g(view);
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: u9.b
            @Override // java.lang.Runnable
            public final void run() {
                c.l(editTextF);
            }
        });
    }
}
