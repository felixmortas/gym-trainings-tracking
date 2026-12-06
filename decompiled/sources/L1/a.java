package L1;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0098a f4422e = new C0098a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f4423f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f4424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f4425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lock f4426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FileChannel f4427d;

    /* JADX INFO: renamed from: L1.a$a, reason: collision with other inner class name */
    public static final class C0098a {
        public /* synthetic */ C0098a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Lock b(String str) {
            Lock lock;
            synchronized (a.f4423f) {
                try {
                    Map map = a.f4423f;
                    Object reentrantLock = map.get(str);
                    if (reentrantLock == null) {
                        reentrantLock = new ReentrantLock();
                        map.put(str, reentrantLock);
                    }
                    lock = (Lock) reentrantLock;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return lock;
        }

        private C0098a() {
        }
    }

    public a(String name, File lockDir, boolean z10) {
        q.g(name, "name");
        q.g(lockDir, "lockDir");
        this.f4424a = z10;
        File file = new File(lockDir, name + ".lck");
        this.f4425b = file;
        C0098a c0098a = f4422e;
        String absolutePath = file.getAbsolutePath();
        q.f(absolutePath, "lockFile.absolutePath");
        this.f4426c = c0098a.b(absolutePath);
    }

    public static /* synthetic */ void c(a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = aVar.f4424a;
        }
        aVar.b(z10);
    }

    public final void b(boolean z10) {
        this.f4426c.lock();
        if (z10) {
            try {
                File parentFile = this.f4425b.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(this.f4425b).getChannel();
                channel.lock();
                this.f4427d = channel;
            } catch (IOException e10) {
                this.f4427d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e10);
            }
        }
    }

    public final void d() {
        try {
            FileChannel fileChannel = this.f4427d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f4426c.unlock();
    }
}
