package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1167v extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private J f13492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13493b;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v$a */
    public static class a extends C1167v {
        private static final long serialVersionUID = 3283890091615336259L;

        public a(String str) {
            super(str);
        }
    }

    public C1167v(String str) {
        super(str);
        this.f13492a = null;
    }

    static C1167v b() {
        return new C1167v("Protocol message end-group tag did not match expected tag.");
    }

    static C1167v c() {
        return new C1167v("Protocol message contained an invalid tag (zero).");
    }

    static C1167v d() {
        return new C1167v("Protocol message had invalid UTF-8.");
    }

    static a e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    static C1167v f() {
        return new C1167v("CodedInputStream encountered a malformed varint.");
    }

    static C1167v g() {
        return new C1167v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static C1167v h() {
        return new C1167v("Failed to parse the message.");
    }

    static C1167v i() {
        return new C1167v("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    static C1167v l() {
        return new C1167v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    static C1167v m() {
        return new C1167v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    boolean a() {
        return this.f13493b;
    }

    void j() {
        this.f13493b = true;
    }

    public C1167v k(J j10) {
        this.f13492a = j10;
        return this;
    }

    public C1167v(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f13492a = null;
    }
}
