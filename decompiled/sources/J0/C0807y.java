package J0;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: J0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0807y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicLong f4103h = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p230r0.k f4105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f4106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f4107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f4110g;

    public C0807y(long j10, p230r0.k kVar, long j11) {
        this(j10, kVar, kVar.f34931a, Collections.EMPTY_MAP, j11, 0L, 0L);
    }

    public static long a() {
        return f4103h.getAndIncrement();
    }

    public C0807y(long j10, p230r0.k kVar, Uri uri, Map map, long j11, long j12, long j13) {
        this.f4104a = j10;
        this.f4105b = kVar;
        this.f4106c = uri;
        this.f4107d = map;
        this.f4108e = j11;
        this.f4109f = j12;
        this.f4110g = j13;
    }
}
