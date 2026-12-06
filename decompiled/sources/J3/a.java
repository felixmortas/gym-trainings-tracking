package J3;

import Rb.m;
import android.graphics.Bitmap;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Build;
import com.facebook.M;
import io.sentry.protocol.Device;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.q;
import org.json.JSONObject;
import p224q7.c;
import p224q7.e;
import p224q7.h;
import p263t7.b;
import p286v4.A;
import p286v4.C2319w;
import p286v4.Q;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4150a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f4151b = a.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashMap f4152c = new HashMap();

    /* JADX INFO: renamed from: J3.a$a, reason: collision with other inner class name */
    public static final class C0088a implements NsdManager.RegistrationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4154b;

        C0088a(String str, String str2) {
            this.f4153a = str;
            this.f4154b = str2;
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onRegistrationFailed(NsdServiceInfo serviceInfo, int i10) {
            q.g(serviceInfo, "serviceInfo");
            a.a(this.f4154b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceRegistered(NsdServiceInfo NsdServiceInfo) {
            q.g(NsdServiceInfo, "NsdServiceInfo");
            if (q.b(this.f4153a, NsdServiceInfo.getServiceName())) {
                return;
            }
            a.a(this.f4154b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceUnregistered(NsdServiceInfo serviceInfo) {
            q.g(serviceInfo, "serviceInfo");
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onUnregistrationFailed(NsdServiceInfo serviceInfo, int i10) {
            q.g(serviceInfo, "serviceInfo");
        }
    }

    private a() {
    }

    public static final void a(String str) {
        if (A4.a.c(a.class)) {
            return;
        }
        try {
            f4150a.b(str);
        } catch (Throwable th) {
            A4.a.b(th, a.class);
        }
    }

    private final void b(String str) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            NsdManager.RegistrationListener registrationListener = (NsdManager.RegistrationListener) f4152c.get(str);
            if (registrationListener != null) {
                Object systemService = M.m().getSystemService("servicediscovery");
                q.e(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
                try {
                    ((NsdManager) systemService).unregisterService(registrationListener);
                } catch (IllegalArgumentException e10) {
                    Y.k0(f4151b, e10);
                }
                f4152c.remove(str);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public static final Bitmap c(String str) {
        if (A4.a.c(a.class)) {
            return null;
        }
        try {
            EnumMap enumMap = new EnumMap(c.class);
            enumMap.put(c.MARGIN, 2);
            try {
                b bVarA = new e().a(str, p224q7.a.QR_CODE, 200, 200, enumMap);
                int iF = bVarA.f();
                int iG = bVarA.g();
                int[] iArr = new int[iF * iG];
                for (int i10 = 0; i10 < iF; i10++) {
                    int i11 = i10 * iG;
                    for (int i12 = 0; i12 < iG; i12++) {
                        iArr[i11 + i12] = bVarA.e(i12, i10) ? -16777216 : -1;
                    }
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iG, iF, Bitmap.Config.ARGB_8888);
                try {
                    bitmapCreateBitmap.setPixels(iArr, 0, iG, 0, 0, iG, iF);
                    return bitmapCreateBitmap;
                } catch (h unused) {
                    return bitmapCreateBitmap;
                }
            } catch (h unused2) {
                return null;
            }
        } catch (Throwable th) {
            A4.a.b(th, a.class);
            return null;
        }
    }

    public static final String d(Map map) {
        if (A4.a.c(a.class)) {
            return null;
        }
        if (map == null) {
            try {
                map = new HashMap();
            } catch (Throwable th) {
                A4.a.b(th, a.class);
                return null;
            }
        }
        String DEVICE = Build.DEVICE;
        q.f(DEVICE, "DEVICE");
        map.put(Device.TYPE, DEVICE);
        String MODEL = Build.MODEL;
        q.f(MODEL, "MODEL");
        map.put(Device.JsonKeys.MODEL, MODEL);
        String string = new JSONObject(map).toString();
        q.f(string, "JSONObject(deviceInfo as Map<*, *>).toString()");
        return string;
    }

    public static final boolean e() {
        if (A4.a.c(a.class)) {
            return false;
        }
        try {
            C2319w c2319wF = A.f(M.n());
            return c2319wF != null && c2319wF.x().contains(Q.Enabled);
        } catch (Throwable th) {
            A4.a.b(th, a.class);
            return false;
        }
    }

    public static final boolean f(String str) {
        if (A4.a.c(a.class)) {
            return false;
        }
        try {
            if (e()) {
                return f4150a.g(str);
            }
            return false;
        } catch (Throwable th) {
            A4.a.b(th, a.class);
            return false;
        }
    }

    private final boolean g(String str) {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            HashMap map = f4152c;
            if (map.containsKey(str)) {
                return true;
            }
            String str2 = "fbsdk_" + ("android-" + m.D(M.E(), com.amazon.a.a.o.c.a.b.f17916a, '|', false, 4, null)) + '_' + str;
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceType("_fb._tcp.");
            nsdServiceInfo.setServiceName(str2);
            nsdServiceInfo.setPort(80);
            Object systemService = M.m().getSystemService("servicediscovery");
            q.e(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
            C0088a c0088a = new C0088a(str2, str);
            map.put(str, c0088a);
            ((NsdManager) systemService).registerService(nsdServiceInfo, 1, c0088a);
            return true;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }
}
