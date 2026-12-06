package p096gb;

import java.util.Objects;
import p053da.o;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s f28768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f28770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f28771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f28772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f28773f;

    r() {
    }

    public q a() {
        o.a((this.f28768a == null && this.f28769b == null && this.f28770c == null && this.f28771d == null && this.f28772e == null && this.f28773f == null) ? false : true, "Instrument selector must contain selection criteria");
        return q.b(this.f28768a, this.f28769b, this.f28770c, this.f28771d, this.f28772e, this.f28773f);
    }

    public r b(String str) {
        Objects.requireNonNull(str, "name");
        this.f28769b = str;
        return this;
    }
}
