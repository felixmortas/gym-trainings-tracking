package X;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final File a(Context context, String name) {
        q.g(context, "<this>");
        q.g(name, "name");
        return S.a.a(context, name + ".preferences_pb");
    }
}
