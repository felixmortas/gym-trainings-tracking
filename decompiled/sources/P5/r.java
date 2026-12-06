package P5;

import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Intent f5777a;

    public r(String str, Intent intent) {
        super(str);
        this.f5777a = intent;
    }

    public Intent a() {
        return new Intent(this.f5777a);
    }
}
