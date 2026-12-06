package p293vb;

import Db.b;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: vb.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2328f {
    public static void a(Throwable th, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        q.g(th, "<this>");
        q.g(exception, "exception");
        if (th != exception) {
            b.f1625a.a(th, exception);
        }
    }

    public static String b(Throwable th) {
        q.g(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        q.f(string, "toString(...)");
        return string;
    }
}
