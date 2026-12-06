package p230r0;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class h extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34924a;

    public h(int i10) {
        this.f34924a = i10;
    }

    public static boolean a(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof h) && ((h) cause).f34924a == 2008) {
                return true;
            }
        }
        return false;
    }

    public h(Throwable th, int i10) {
        super(th);
        this.f34924a = i10;
    }

    public h(String str, int i10) {
        super(str);
        this.f34924a = i10;
    }

    public h(String str, Throwable th, int i10) {
        super(str, th);
        this.f34924a = i10;
    }
}
