package Q5;

import P5.C0840d;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends UnsupportedOperationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0840d f6192a;

    public l(C0840d c0840d) {
        this.f6192a = c0840d;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.f6192a));
    }
}
