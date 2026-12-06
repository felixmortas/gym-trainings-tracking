package U7;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f8473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f8474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f8475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f8476d;

    public a(b result, Map<String, String> map, List<? extends f> list, Integer num) {
        q.g(result, "result");
        this.f8473a = result;
        this.f8474b = map;
        this.f8475c = list;
        this.f8476d = num;
    }

    public final Map a() {
        return this.f8474b;
    }

    public final List b() {
        return this.f8475c;
    }

    public final b c() {
        return this.f8473a;
    }

    public final Integer d() {
        return this.f8476d;
    }

    public /* synthetic */ a(b bVar, Map map, List list, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i10 & 2) != 0 ? null : map, (i10 & 4) != 0 ? null : list, (i10 & 8) != 0 ? null : num);
    }
}
