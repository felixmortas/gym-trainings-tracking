package p286v4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import com.facebook.C1512z;
import com.facebook.M;
import java.lang.reflect.Method;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: renamed from: v4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2299b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f36532f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f36533g = C2299b.class.getCanonicalName();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile C2299b f36534h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f36535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f36536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f36537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f36538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f36539e;

    /* JADX INFO: renamed from: v4.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final C2299b a(C2299b c2299b) {
            c2299b.f36536b = System.currentTimeMillis();
            C2299b.f36534h = c2299b;
            return c2299b;
        }

        private final C2299b b(Context context) {
            C2299b c2299bC = c(context);
            if (c2299bC != null) {
                return c2299bC;
            }
            C2299b c2299bD = d(context);
            return c2299bD == null ? new C2299b() : c2299bD;
        }

        private final C2299b c(Context context) {
            Method methodM;
            Object objV;
            try {
                if (!g(context) || (methodM = Y.M("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", Context.class)) == null || (objV = Y.V(null, methodM, context)) == null) {
                    return null;
                }
                Method methodL = Y.L(objV.getClass(), "getId", new Class[0]);
                Method methodL2 = Y.L(objV.getClass(), "isLimitAdTrackingEnabled", new Class[0]);
                if (methodL != null && methodL2 != null) {
                    C2299b c2299b = new C2299b();
                    c2299b.f36535a = (String) Y.V(objV, methodL, new Object[0]);
                    Boolean bool = (Boolean) Y.V(objV, methodL2, new Object[0]);
                    c2299b.f36539e = bool != null ? bool.booleanValue() : false;
                    return c2299b;
                }
                return null;
            } catch (Exception e10) {
                Y.k0("android_id", e10);
                return null;
            }
        }

        private final C2299b d(Context context) {
            if (!g(context)) {
                return null;
            }
            c cVar = new c();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            try {
                try {
                    if (context.bindService(intent, cVar, 1)) {
                        C0641b c0641b = new C0641b(cVar.a());
                        C2299b c2299b = new C2299b();
                        c2299b.f36535a = c0641b.i0();
                        c2299b.f36539e = c0641b.l0();
                        return c2299b;
                    }
                } catch (Exception e10) {
                    Y.k0("android_id", e10);
                } finally {
                    context.unbindService(cVar);
                }
            } catch (SecurityException unused) {
            }
            return null;
        }

        private final String f(Context context) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getInstallerPackageName(context.getPackageName());
            }
            return null;
        }

        private final boolean g(Context context) {
            Method methodM = Y.M("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
            if (methodM == null) {
                return false;
            }
            Object objV = Y.V(null, methodM, context);
            return (objV instanceof Integer) && q.b(objV, 0);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x006c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:21:0x006e A[Catch: all -> 0x0033, Exception -> 0x0037, TryCatch #5 {Exception -> 0x0037, all -> 0x0033, blocks: (B:3:0x0010, B:5:0x001e, B:7:0x0022, B:14:0x003c, B:16:0x0057, B:18:0x0064, B:25:0x0083, B:27:0x0089, B:29:0x008e, B:31:0x0093, B:21:0x006e, B:23:0x007b, B:53:0x00f1, B:54:0x00f8), top: B:66:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x007b A[Catch: all -> 0x0033, Exception -> 0x0037, TryCatch #5 {Exception -> 0x0037, all -> 0x0033, blocks: (B:3:0x0010, B:5:0x001e, B:7:0x0022, B:14:0x003c, B:16:0x0057, B:18:0x0064, B:25:0x0083, B:27:0x0089, B:29:0x008e, B:31:0x0093, B:21:0x006e, B:23:0x007b, B:53:0x00f1, B:54:0x00f8), top: B:66:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x011c  */
        /* JADX WARN: Code duplicated, block: B:68:? A[SYNTHETIC] */
        public final C2299b e(Context context) throws Throwable {
            Exception exc;
            Cursor cursor;
            Throwable th;
            Uri uri;
            String str;
            Uri uri2;
            q.g(context, "context");
            C2299b c2299bB = b(context);
            Cursor cursor2 = null;
            try {
                if (q.b(Looper.myLooper(), Looper.getMainLooper())) {
                    throw new C1512z("getAttributionIdentifiers cannot be called on the main thread.");
                }
                C2299b c2299b = C2299b.f36534h;
                if (c2299b != null && System.currentTimeMillis() - c2299b.f36536b < 3600000) {
                    return c2299b;
                }
                String[] strArr = {"aid", "androidid", "limit_tracking"};
                ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
                ProviderInfo providerInfoResolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
                if (providerInfoResolveContentProvider != null) {
                    String str2 = providerInfoResolveContentProvider.packageName;
                    q.f(str2, "contentProviderInfo.packageName");
                    if (C2313p.a(context, str2)) {
                        uri2 = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
                    } else {
                        if (providerInfoResolveContentProvider2 != null) {
                            str = providerInfoResolveContentProvider2.packageName;
                            q.f(str, "wakizashiProviderInfo.packageName");
                            if (C2313p.a(context, str)) {
                                uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                            }
                        }
                        uri = null;
                    }
                    uri = uri2;
                } else {
                    if (providerInfoResolveContentProvider2 != null) {
                        str = providerInfoResolveContentProvider2.packageName;
                        q.f(str, "wakizashiProviderInfo.packageName");
                        if (C2313p.a(context, str)) {
                            uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                            uri = uri2;
                        }
                    }
                    uri = null;
                }
                String strF = f(context);
                if (strF != null) {
                    c2299bB.f36538d = strF;
                }
                if (uri == null) {
                    return a(c2299bB);
                }
                Cursor cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndex = cursorQuery.getColumnIndex("aid");
                            int columnIndex2 = cursorQuery.getColumnIndex("androidid");
                            int columnIndex3 = cursorQuery.getColumnIndex("limit_tracking");
                            c2299bB.f36537c = cursorQuery.getString(columnIndex);
                            if (columnIndex2 > 0 && columnIndex3 > 0 && c2299bB.h() == null) {
                                c2299bB.f36535a = cursorQuery.getString(columnIndex2);
                                c2299bB.f36539e = Boolean.parseBoolean(cursorQuery.getString(columnIndex3));
                            }
                            cursorQuery.close();
                            return a(c2299bB);
                        }
                    } catch (Exception e10) {
                        cursor = cursorQuery;
                        exc = e10;
                        try {
                            Y.l0(C2299b.f36533g, "Caught unexpected exception in getAttributionId(): " + exc);
                            if (cursor != null) {
                                cursor.close();
                            }
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            cursor2 = cursor;
                            if (cursor2 != null) {
                                throw th;
                            }
                            cursor2.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cursor2 = cursorQuery;
                        th = th;
                        if (cursor2 != null) {
                            throw th;
                        }
                        cursor2.close();
                        throw th;
                    }
                }
                C2299b c2299bA = a(c2299bB);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return c2299bA;
            } catch (Exception e11) {
                exc = e11;
                cursor = null;
            } catch (Throwable th4) {
                th = th4;
            }
        }

        public final boolean h(Context context) throws Throwable {
            q.g(context, "context");
            C2299b c2299bE = e(context);
            return c2299bE != null && c2299bE.l();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: v4.b$b, reason: collision with other inner class name */
    private static final class C0641b implements IInterface {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f36540b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IBinder f36541a;

        /* JADX INFO: renamed from: v4.b$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public C0641b(IBinder binder) {
            q.g(binder, "binder");
            this.f36541a = binder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f36541a;
        }

        public final String i0() {
            Parcel parcelObtain = Parcel.obtain();
            q.f(parcelObtain, "obtain()");
            Parcel parcelObtain2 = Parcel.obtain();
            q.f(parcelObtain2, "obtain()");
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f36541a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public final boolean l0() {
            Parcel parcelObtain = Parcel.obtain();
            q.f(parcelObtain, "obtain()");
            Parcel parcelObtain2 = Parcel.obtain();
            q.f(parcelObtain2, "obtain()");
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.f36541a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public static final C2299b k(Context context) {
        return f36532f.e(context);
    }

    public final String h() {
        if (M.J() && M.l()) {
            return this.f36535a;
        }
        return null;
    }

    public final String i() {
        return this.f36538d;
    }

    public final String j() {
        return this.f36537c;
    }

    public final boolean l() {
        return this.f36539e;
    }

    /* JADX INFO: renamed from: v4.b$c */
    private static final class c implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f36542a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BlockingQueue f36543b = new LinkedBlockingDeque();

        public final IBinder a() throws InterruptedException {
            if (!this.f36542a.compareAndSet(false, true)) {
                throw new IllegalStateException("Binder already consumed");
            }
            Object objTake = this.f36543b.take();
            q.f(objTake, "queue.take()");
            return (IBinder) objTake;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                try {
                    this.f36543b.put(iBinder);
                } catch (InterruptedException e10) {
                    Y.m0(C2299b.f36533g, "Service connection interrupted", e10);
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }
}
