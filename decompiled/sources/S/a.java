package S;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final File a(Context context, String fileName) {
        q.g(context, "<this>");
        q.g(fileName, "fileName");
        return new File(context.getApplicationContext().getFilesDir(), "datastore/" + fileName);
    }
}
