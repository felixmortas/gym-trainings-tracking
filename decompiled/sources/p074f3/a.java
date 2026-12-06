package p074f3;

import java.util.Currency;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f27875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Currency f27876c;

    public a(String eventName, double d10, Currency currency) {
        q.g(eventName, "eventName");
        q.g(currency, "currency");
        this.f27874a = eventName;
        this.f27875b = d10;
        this.f27876c = currency;
    }

    public final double a() {
        return this.f27875b;
    }

    public final Currency b() {
        return this.f27876c;
    }

    public final String c() {
        return this.f27874a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return q.b(this.f27874a, aVar.f27874a) && Double.compare(this.f27875b, aVar.f27875b) == 0 && q.b(this.f27876c, aVar.f27876c);
    }

    public int hashCode() {
        return (((this.f27874a.hashCode() * 31) + Double.hashCode(this.f27875b)) * 31) + this.f27876c.hashCode();
    }

    public String toString() {
        return "InAppPurchase(eventName=" + this.f27874a + ", amount=" + this.f27875b + ", currency=" + this.f27876c + ')';
    }
}
