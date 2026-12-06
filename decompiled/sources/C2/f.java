package C2;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class f extends d {

    class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f1303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1304b;

        a(Context context, String str) {
            this.f1303a = context;
            this.f1304b = str;
        }

        @Override // C2.d.a
        public File a() {
            File cacheDir = this.f1303a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f1304b != null ? new File(cacheDir, this.f1304b) : cacheDir;
        }
    }

    public f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public f(Context context, String str, long j10) {
        super(new a(context, str), j10);
    }
}
