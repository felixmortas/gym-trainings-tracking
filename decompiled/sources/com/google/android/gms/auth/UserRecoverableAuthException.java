package com.google.android.gms.auth;

import android.content.Intent;
import com.google.android.gms.common.annotation.KeepName;

/* JADX INFO: loaded from: classes2.dex */
@KeepName
public class UserRecoverableAuthException extends G5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Intent f20783a;

    public UserRecoverableAuthException(String str, Intent intent) {
        super(str);
        this.f20783a = intent;
    }

    public Intent a() {
        Intent intent = this.f20783a;
        if (intent == null) {
            return null;
        }
        return new Intent(intent);
    }
}
