package ic;

import p293vb.C2330h;

/* JADX INFO: renamed from: ic.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2039c {
    public static final Void a(Pb.c subClass, Pb.c baseClass) {
        kotlin.jvm.internal.q.g(subClass, "subClass");
        kotlin.jvm.internal.q.g(baseClass, "baseClass");
        String strD = subClass.d();
        if (strD == null) {
            strD = String.valueOf(subClass);
        }
        b(strD, baseClass);
        throw new C2330h();
    }

    public static final Void b(String str, Pb.c baseClass) {
        String str2;
        kotlin.jvm.internal.q.g(baseClass, "baseClass");
        String str3 = "in the polymorphic scope of '" + baseClass.d() + '\'';
        if (str == null) {
            str2 = "Class discriminator was missing and no default serializers were registered " + str3 + com.amazon.a.a.o.c.a.b.f17916a;
        } else {
            str2 = "Serializer for subclass '" + str + "' is not found " + str3 + ".\nCheck if class with serial name '" + str + "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '" + str + "' has to be '@Serializable', and the base class '" + baseClass.d() + "' has to be sealed and '@Serializable'.";
        }
        throw new p069ec.g(str2);
    }
}
