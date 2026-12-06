package Q5;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public class b extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Status f6157a;

    public b(Status status) {
        super(status.j() + ": " + (status.o() != null ? status.o() : ""));
        this.f6157a = status;
    }

    public Status a() {
        return this.f6157a;
    }

    public int b() {
        return this.f6157a.j();
    }
}
