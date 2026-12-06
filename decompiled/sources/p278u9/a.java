package p278u9;

import android.widget.EditText;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.q;
import p161l9.e;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f36230a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static WeakReference f36231b;

    private a() {
    }

    public final void a() {
        EditText editText;
        WeakReference weakReference = f36231b;
        if (weakReference == null || (editText = (EditText) weakReference.get()) == null) {
            return;
        }
        e.e(editText);
    }

    public final EditText b() {
        WeakReference weakReference = f36231b;
        if (weakReference != null) {
            return (EditText) weakReference.get();
        }
        return null;
    }

    public final void c(EditText textInput) {
        q.g(textInput, "textInput");
        f36231b = new WeakReference(textInput);
    }
}
