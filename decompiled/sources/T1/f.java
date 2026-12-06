package T1;

import android.app.Notification;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Notification f7585c;

    public f(int i10, Notification notification, int i11) {
        this.f7583a = i10;
        this.f7585c = notification;
        this.f7584b = i11;
    }

    public int a() {
        return this.f7584b;
    }

    public Notification b() {
        return this.f7585c;
    }

    public int c() {
        return this.f7583a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f7583a == fVar.f7583a && this.f7584b == fVar.f7584b) {
            return this.f7585c.equals(fVar.f7585c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f7583a * 31) + this.f7584b) * 31) + this.f7585c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f7583a + ", mForegroundServiceType=" + this.f7584b + ", mNotification=" + this.f7585c + '}';
    }
}
