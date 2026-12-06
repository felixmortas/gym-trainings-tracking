package com.amazon.a.a.b;

import android.app.ActivityManager;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.os.StatFs;
import com.amazon.a.a.o.e;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class c implements Serializable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f17492A = "deviceDisplay";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final String f17493B = "deviceBrand";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final String f17494C = "deviceBoard";

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final String f17495D = "androidVersion";

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f17496E = "deviceModel";

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final String f17497F = "packageFilePath";

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final String f17498G = "packageName";

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final String f17499H = "packageVersionName";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.amazon.a.a.o.c f17500a = new com.amazon.a.a.o.c("CrashReport");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f17501b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f17502c = "([a-zA-Z0-9_.]+(Exception|Error))|(at\\s.*\\(.*\\))";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f17503d = "SHA1";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f17504e = "crashTime";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f17505f = "UTF-8";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f17506g = "crashId";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f17507h = "threadDump";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f17508i = "stackTrace";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f17509j = "threadAllocSize";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f17510k = "threadAllocCount";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f17511l = "nativeHeapFreeSize";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f17512m = "nativeHeapSize";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f17513n = "memLowThreshold";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f17514o = "memLowFlag";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f17515p = "availableInternalMemorySize";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f17516q = "totalInternalMemorySize";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f17517r = "deviceUser";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f17518s = "deviceType";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f17519t = "deviceTime";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f17520u = "deviceTags";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f17521v = "deviceProduct";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f17522w = "deviceManufacturer";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f17523x = "deviceId";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f17524y = "deviceHost";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f17525z = "deviceFingerPrint";

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final HashMap<String, String> f17526I = new LinkedHashMap();

    public c(Application application, Throwable th) {
        try {
            a(application, th);
        } catch (Throwable th2) {
            if (com.amazon.a.a.o.c.f17910b) {
                f17500a.b("Error collection crash report details", th2);
            }
        }
    }

    private void a(Application application, Throwable th) {
        b();
        a(application);
        c(application);
        a(th);
        e();
        f();
    }

    private void b() {
        this.f17526I.put(f17504e, new Date().toString());
    }

    private void c(Application application) {
        this.f17526I.put(f17496E, Build.MODEL);
        this.f17526I.put(f17495D, Build.VERSION.RELEASE);
        this.f17526I.put(f17494C, Build.BOARD);
        this.f17526I.put(f17493B, Build.BRAND);
        this.f17526I.put(f17492A, Build.DISPLAY);
        this.f17526I.put(f17525z, Build.FINGERPRINT);
        this.f17526I.put(f17524y, Build.HOST);
        this.f17526I.put(f17523x, Build.ID);
        this.f17526I.put(f17522w, Build.MANUFACTURER);
        this.f17526I.put(f17521v, Build.PRODUCT);
        this.f17526I.put(f17520u, Build.TAGS);
        this.f17526I.put(f17519t, Long.toString(Build.TIME));
        this.f17526I.put(f17518s, Build.TYPE);
        this.f17526I.put(f17517r, Build.USER);
        this.f17526I.put(f17516q, Long.toString(d()));
        this.f17526I.put(f17515p, Long.toString(c()));
        ActivityManager activityManager = (ActivityManager) application.getSystemService("activity");
        if (activityManager != null) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            this.f17526I.put(f17514o, Boolean.toString(memoryInfo.lowMemory));
            this.f17526I.put(f17513n, Long.toString(memoryInfo.threshold));
        }
        this.f17526I.put(f17512m, Long.toString(Debug.getNativeHeapSize()));
        this.f17526I.put(f17511l, Long.toString(Debug.getNativeHeapAllocatedSize()));
        this.f17526I.put(f17510k, Long.toString(Debug.getThreadAllocCount()));
        this.f17526I.put(f17509j, Long.toString(Debug.getThreadAllocSize()));
    }

    private long d() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
    }

    private void e() {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            Thread key = entry.getKey();
            StackTraceElement[] value = entry.getValue();
            sb2.append("Thread : " + key.getId());
            if (!e.a(key.getName())) {
                sb2.append("/" + key.getName());
            }
            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sb2.append("isAlive : " + key.isAlive() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sb2.append("isInterrupted : " + key.isInterrupted() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sb2.append("isDaemon : " + key.isDaemon() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            for (StackTraceElement stackTraceElement : value) {
                sb2.append("\tat " + stackTraceElement + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            sb2.append("\n\n");
        }
        this.f17526I.put(f17507h, sb2.toString());
    }

    private void f() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f17526I.get(f17498G));
            sb2.append(this.f17526I.get(f17499H));
            sb2.append(this.f17526I.get(f17495D));
            String str = this.f17526I.get(f17508i);
            if (str != null) {
                Matcher matcher = Pattern.compile(f17502c).matcher(str);
                while (matcher.find()) {
                    sb2.append(matcher.group());
                }
            }
            this.f17526I.put(f17506g, new BigInteger(MessageDigest.getInstance(f17503d).digest(sb2.toString().getBytes(f17505f))).abs().toString(16));
        } catch (Exception e10) {
            if (com.amazon.a.a.o.c.f17910b) {
                f17500a.b("Error capturing crash id", e10);
            }
        }
    }

    private PackageInfo b(Application application) {
        try {
            return application.getPackageManager().getPackageInfo(application.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e10) {
            if (!com.amazon.a.a.o.c.f17910b) {
                return null;
            }
            f17500a.b("Unable to fetch package info", e10);
            return null;
        }
    }

    private void a(Application application) {
        PackageInfo packageInfoB = b(application);
        if (packageInfoB == null) {
            return;
        }
        this.f17526I.put(f17499H, packageInfoB.versionName);
        this.f17526I.put(f17498G, packageInfoB.packageName);
        this.f17526I.put(f17497F, application.getFilesDir().getAbsolutePath());
    }

    private void a(Throwable th) {
        StringBuilder sb2 = new StringBuilder();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        sb2.append(stringWriter.toString());
        sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        Throwable cause = th.getCause();
        while (cause != null) {
            cause.printStackTrace(printWriter);
            sb2.append(stringWriter.toString());
            cause = cause.getCause();
            sb2.append("\n\n");
        }
        printWriter.close();
        this.f17526I.put(f17508i, sb2.toString());
    }

    public Map<String, String> a() {
        return this.f17526I;
    }

    private long c() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }
}
