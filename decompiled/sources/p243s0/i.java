package p243s0;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f35499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f35500f;

    public i(String str, long j10, long j11, long j12, File file) {
        this.f35495a = str;
        this.f35496b = j10;
        this.f35497c = j11;
        this.f35498d = file != null;
        this.f35499e = file;
        this.f35500f = j12;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        if (!this.f35495a.equals(iVar.f35495a)) {
            return this.f35495a.compareTo(iVar.f35495a);
        }
        long j10 = this.f35496b - iVar.f35496b;
        if (j10 == 0) {
            return 0;
        }
        return j10 < 0 ? -1 : 1;
    }

    public boolean b() {
        return !this.f35498d;
    }

    public boolean c() {
        return this.f35497c == -1;
    }

    public String toString() {
        return "[" + this.f35496b + ", " + this.f35497c + "]";
    }
}
