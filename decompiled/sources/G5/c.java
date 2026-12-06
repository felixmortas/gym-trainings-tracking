package G5;

import android.content.Intent;
import com.google.android.gms.auth.UserRecoverableAuthException;

/* JADX INFO: loaded from: classes2.dex */
public class c extends UserRecoverableAuthException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3030b;

    c(int i10, String str, Intent intent) {
        super(str, intent);
        this.f3030b = i10;
    }
}
