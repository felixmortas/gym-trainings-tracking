package p096gb;

import java.util.StringJoiner;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q {
    q() {
    }

    public static r a() {
        return new r();
    }

    static q b(s sVar, String str, String str2, String str3, String str4, String str5) {
        return new C2020c(sVar, str, str2, str3, str4, str5);
    }

    public abstract String c();

    public abstract s d();

    public abstract String e();

    public abstract String f();

    public abstract String g();

    public abstract String h();

    public final String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "InstrumentSelector{", "}");
        if (d() != null) {
            stringJoiner.add("instrumentType=" + d());
        }
        if (c() != null) {
            stringJoiner.add("instrumentName=" + c());
        }
        if (e() != null) {
            stringJoiner.add("instrumentUnit=" + e());
        }
        if (f() != null) {
            stringJoiner.add("meterName=" + f());
        }
        if (h() != null) {
            stringJoiner.add("meterVersion=" + h());
        }
        if (g() != null) {
            stringJoiner.add("meterSchemaUrl=" + g());
        }
        return stringJoiner.toString();
    }
}
