package A3;

import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p285v3.p;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f468i = TimeUnit.MINUTES.toMillis(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile File f470b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile File f472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f473e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile StatFs f469a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile StatFs f471c = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f475g = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Lock f474f = new ReentrantLock();

    /* JADX INFO: renamed from: A3.a$a, reason: collision with other inner class name */
    public enum EnumC0006a {
        INTERNAL,
        EXTERNAL
    }

    protected a() {
    }

    protected static StatFs a(String str) {
        return new StatFs(str);
    }

    private void b() {
        if (this.f475g) {
            return;
        }
        this.f474f.lock();
        try {
            if (!this.f475g) {
                this.f470b = Environment.getDataDirectory();
                this.f472d = Environment.getExternalStorageDirectory();
                g();
                this.f475g = true;
            }
        } finally {
            this.f474f.unlock();
        }
    }

    public static synchronized a d() {
        try {
            if (f467h == null) {
                f467h = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f467h;
    }

    private void e() {
        if (this.f474f.tryLock()) {
            try {
                if (SystemClock.uptimeMillis() - this.f473e > f468i) {
                    g();
                }
            } finally {
                this.f474f.unlock();
            }
        }
    }

    private void g() {
        this.f469a = h(this.f469a, this.f470b);
        this.f471c = h(this.f471c, this.f472d);
        this.f473e = SystemClock.uptimeMillis();
    }

    private StatFs h(StatFs statFs, File file) {
        if (file != null && file.exists()) {
            try {
                if (statFs == null) {
                    return a(file.getAbsolutePath());
                }
                statFs.restat(file.getAbsolutePath());
                return statFs;
            } catch (IllegalArgumentException unused) {
            } catch (Throwable th) {
                throw p.a(th);
            }
        }
        return null;
    }

    public long c(EnumC0006a enumC0006a) {
        b();
        e();
        StatFs statFs = enumC0006a == EnumC0006a.INTERNAL ? this.f469a : this.f471c;
        if (statFs != null) {
            return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        }
        return 0L;
    }

    public boolean f(EnumC0006a enumC0006a, long j10) {
        b();
        long jC = c(enumC0006a);
        return jC <= 0 || jC < j10;
    }
}
