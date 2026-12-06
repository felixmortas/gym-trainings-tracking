package p205p1;

import com.google.common.collect.AbstractC1768x;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1768x f33582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f33584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f33585d;

    public e(List list, long j10, long j11) {
        this.f33582a = AbstractC1768x.r(list);
        this.f33583b = j10;
        this.f33584c = j11;
        long j12 = -9223372036854775807L;
        if (j10 != -9223372036854775807L && j11 != -9223372036854775807L) {
            j12 = j10 + j11;
        }
        this.f33585d = j12;
    }
}
