package p137jb;

import com.facebook.hermes.intl.Constants;
import java.util.HashMap;
import java.util.Map;
import p096gb.InterfaceC2019b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f30555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f30556b;

    static {
        HashMap map = new HashMap();
        f30555a = map;
        map.put(Constants.COLLATION_DEFAULT, InterfaceC2019b.c());
        map.put("sum", InterfaceC2019b.f());
        map.put("last_value", InterfaceC2019b.e());
        map.put("drop", InterfaceC2019b.a());
        map.put("explicit_bucket_histogram", InterfaceC2019b.g());
        map.put("base2_exponential_bucket_histogram", InterfaceC2019b.d());
        HashMap map2 = new HashMap();
        f30556b = map2;
        map2.put(InterfaceC2019b.c().getClass(), Constants.COLLATION_DEFAULT);
        map2.put(InterfaceC2019b.f().getClass(), "sum");
        map2.put(InterfaceC2019b.e().getClass(), "last_value");
        map2.put(InterfaceC2019b.a().getClass(), "drop");
        map2.put(InterfaceC2019b.g().getClass(), "explicit_bucket_histogram");
        map2.put(InterfaceC2019b.d().getClass(), "base2_exponential_bucket_histogram");
    }

    public static String a(InterfaceC2019b interfaceC2019b) {
        String str = (String) f30556b.get(interfaceC2019b.getClass());
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Unrecognized aggregation " + interfaceC2019b.getClass().getName());
    }
}
