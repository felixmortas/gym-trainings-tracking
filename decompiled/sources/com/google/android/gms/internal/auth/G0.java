package com.google.android.gms.internal.auth;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class G0 extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Y0 f21111a;

    public G0(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f21111a = null;
    }

    static G0 a() {
        return new G0("Protocol message contained an invalid tag (zero).");
    }

    static G0 b() {
        return new G0("Protocol message had invalid UTF-8.");
    }

    static G0 c() {
        return new G0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static G0 d() {
        return new G0("Failed to parse the message.");
    }

    static G0 f() {
        return new G0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final G0 e(Y0 y10) {
        this.f21111a = y10;
        return this;
    }

    public G0(String str) {
        super(str);
        this.f21111a = null;
    }
}
