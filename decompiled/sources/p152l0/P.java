package p152l0;

/* JADX INFO: loaded from: classes.dex */
public final class P extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31242a;

    public P(Throwable th, long j10) {
        super(th);
        this.f31242a = j10;
    }

    public static P a(Exception exc) {
        return b(exc, -9223372036854775807L);
    }

    public static P b(Exception exc, long j10) {
        return exc instanceof P ? (P) exc : new P(exc, j10);
    }
}
