package p029c0;

import android.text.Editable;
import androidx.emoji2.text.o;

/* JADX INFO: loaded from: classes.dex */
final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f17074a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Editable.Factory f17075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class f17076c;

    private b() {
        try {
            f17076c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f17075b == null) {
            synchronized (f17074a) {
                try {
                    if (f17075b == null) {
                        f17075b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17075b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f17076c;
        return cls != null ? o.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
