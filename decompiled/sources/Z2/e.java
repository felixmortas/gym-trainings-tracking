package Z2;

import android.util.Log;
import java.lang.reflect.Method;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f10075a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f10076b = e.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class f10077c;

    private e() {
    }

    public static final void a() {
        d("UnityFacebookSDKPlugin", "CaptureViewHierarchy", "");
    }

    private final Class b() throws ClassNotFoundException {
        Class<?> cls = Class.forName("com.unity3d.player.UnityPlayer");
        q.f(cls, "forName(UNITY_PLAYER_CLASS)");
        return cls;
    }

    public static final void c(String str) {
        d("UnityFacebookSDKPlugin", "OnReceiveMapping", str);
    }

    public static final void d(String str, String str2, String str3) {
        try {
            if (f10077c == null) {
                f10077c = f10075a.b();
            }
            Class cls = f10077c;
            Class cls2 = null;
            if (cls == null) {
                q.v("unityPlayer");
                cls = null;
            }
            Method method = cls.getMethod("UnitySendMessage", String.class, String.class, String.class);
            Class cls3 = f10077c;
            if (cls3 == null) {
                q.v("unityPlayer");
            } else {
                cls2 = cls3;
            }
            method.invoke(cls2, str, str2, str3);
        } catch (Exception e10) {
            Log.e(f10076b, "Failed to send message to Unity", e10);
        }
    }
}
