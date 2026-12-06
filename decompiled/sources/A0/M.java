package A0;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class M extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p230r0.k f117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f120d;

    public M(p230r0.k kVar, Uri uri, Map map, long j10, Throwable th) {
        super(th);
        this.f117a = kVar;
        this.f118b = uri;
        this.f119c = map;
        this.f120d = j10;
    }
}
