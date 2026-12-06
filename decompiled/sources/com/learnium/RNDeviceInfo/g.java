package com.learnium.RNDeviceInfo;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import io.sentry.protocol.OperatingSystem;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Class f23615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Class f23616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Class f23617h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f23618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f23619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f23620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ExecutorService f23621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f23622e;

    /* JADX INFO: Access modifiers changed from: private */
    class a implements InvocationHandler {

        /* JADX INFO: renamed from: com.learnium.RNDeviceInfo.g$a$a, reason: collision with other inner class name */
        class RunnableC0388a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f23624a;

            RunnableC0388a(int i10) {
                this.f23624a = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.d(this.f23624a);
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            try {
                Log.d("InstallReferrerState", "OK");
                String str = (String) g.f23617h.getMethod("getInstallReferrer", new Class[0]).invoke(g.f23615f.getMethod("getInstallReferrer", new Class[0]).invoke(g.this.f23619b, new Object[0]), new Object[0]);
                SharedPreferences.Editor editorEdit = g.this.f23618a.edit();
                editorEdit.putString("installReferrer", str);
                editorEdit.apply();
                g.f23615f.getMethod("endConnection", new Class[0]).invoke(g.this.f23619b, new Object[0]);
            } catch (Exception e10) {
                System.err.println("RNInstallReferrerClient exception. getInstallReferrer will be unavailable: " + e10.getMessage());
                e10.printStackTrace(System.err);
            }
        }

        public void c() {
            Log.d("RNInstallReferrerClient", "InstallReferrerService disconnected");
        }

        public void d(int i10) {
            if (i10 == 0) {
                g.this.f23621d.execute(new Runnable() { // from class: com.learnium.RNDeviceInfo.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23614a.b();
                    }
                });
            } else if (i10 == 1) {
                Log.d("InstallReferrerState", "SERVICE_UNAVAILABLE");
            } else {
                if (i10 != 2) {
                    return;
                }
                Log.d("InstallReferrerState", "FEATURE_NOT_SUPPORTED");
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            String name = method.getName();
            try {
                if (name.equals("onInstallReferrerSetupFinished") && objArr != null) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof Integer) {
                        g.this.f23622e.post(new RunnableC0388a(((Integer) obj2).intValue()));
                        return null;
                    }
                }
                if (!name.equals("onInstallReferrerServiceDisconnected")) {
                    return null;
                }
                g.this.f23622e.post(new b());
                return null;
            } catch (Exception e10) {
                throw new RuntimeException("unexpected invocation exception: " + e10.getMessage());
            }
        }

        private a() {
        }
    }

    static {
        try {
            f23615f = InstallReferrerClient.class;
            f23616g = InstallReferrerStateListener.class;
            f23617h = ReferrerDetails.class;
        } catch (Exception unused) {
            System.err.println("RNInstallReferrerClient exception. 'installreferrer' APIs are unavailable.");
        }
    }

    g(final Context context) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.f23621d = executorServiceNewSingleThreadExecutor;
        this.f23622e = new Handler(Looper.getMainLooper());
        this.f23618a = context.getSharedPreferences("react-native-device-info", 0);
        if (f23615f == null || f23616g == null || f23617h == null) {
            return;
        }
        executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: com.learnium.RNDeviceInfo.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f23612a.h(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Context context) {
        try {
            Object objInvoke = f23615f.getMethod("newBuilder", Context.class).invoke(null, context);
            this.f23619b = objInvoke.getClass().getMethod(OperatingSystem.JsonKeys.BUILD, new Class[0]).invoke(objInvoke, new Object[0]);
            this.f23620c = Proxy.newProxyInstance(f23616g.getClassLoader(), new Class[]{f23616g}, new a());
            f23615f.getMethod("startConnection", f23616g).invoke(this.f23619b, this.f23620c);
        } catch (Exception e10) {
            System.err.println("RNInstallReferrerClient exception. getInstallReferrer will be unavailable: " + e10.getMessage());
            e10.printStackTrace(System.err);
        }
    }
}
