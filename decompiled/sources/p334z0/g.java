package p334z0;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f39005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f39006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f39007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f39008e;

    public g(String str, long j10, List list, List list2) {
        this(str, j10, list, list2, null);
    }

    public int a(int i10) {
        int size = this.f39006c.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((a) this.f39006c.get(i11)).f38960b == i10) {
                return i11;
            }
        }
        return -1;
    }

    public g(String str, long j10, List list, List list2, e eVar) {
        this.f39004a = str;
        this.f39005b = j10;
        this.f39006c = Collections.unmodifiableList(list);
        this.f39007d = Collections.unmodifiableList(list2);
        this.f39008e = eVar;
    }
}
