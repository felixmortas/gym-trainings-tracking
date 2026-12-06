package J9;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final ViewGroup a(View view) {
        q.g(view, "<this>");
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            return (ViewGroup) parent;
        }
        return null;
    }

    public static final View b(View view) {
        q.g(view, "<this>");
        ViewGroup viewGroupA = a(view);
        if (viewGroupA != null) {
            viewGroupA.endViewTransition(view);
            viewGroupA.removeView(view);
        }
        view.setVisibility(0);
        return view;
    }
}
