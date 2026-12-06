package p096gb;

import java.util.StringJoiner;
import p215pb.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class M {
    M() {
    }

    public static N a() {
        return new N();
    }

    static M b(String str, String str2, InterfaceC2019b interfaceC2019b, b bVar, int i10) {
        return new C2021d(str, str2, interfaceC2019b, bVar, i10);
    }

    public abstract InterfaceC2019b c();

    abstract b d();

    public abstract int e();

    public abstract String f();

    public abstract String g();

    public final String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "View{", "}");
        if (g() != null) {
            stringJoiner.add("name=" + g());
        }
        if (f() != null) {
            stringJoiner.add("description=" + f());
        }
        stringJoiner.add("aggregation=" + c());
        stringJoiner.add("attributesProcessor=" + d());
        stringJoiner.add("cardinalityLimit=" + e());
        return stringJoiner.toString();
    }
}
