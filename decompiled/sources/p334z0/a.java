package p334z0;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f38959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f38961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f38962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f38963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f38964f;

    public a(long j10, int i10, List list, List list2, List list3, List list4) {
        this.f38959a = j10;
        this.f38960b = i10;
        this.f38961c = Collections.unmodifiableList(list);
        this.f38962d = Collections.unmodifiableList(list2);
        this.f38963e = Collections.unmodifiableList(list3);
        this.f38964f = Collections.unmodifiableList(list4);
    }
}
