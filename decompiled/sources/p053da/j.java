package p053da;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public static Object a(Object obj, String str) {
        try {
            return Class.forName(str).getDeclaredMethod("getNoop", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return obj;
        }
    }
}
