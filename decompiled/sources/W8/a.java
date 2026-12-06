package W8;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f9044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f9045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f9046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F7.b f9047d;

    public a(Map<String, String> identities, f properties, List<h> subscriptions, F7.b bVar) {
        q.g(identities, "identities");
        q.g(properties, "properties");
        q.g(subscriptions, "subscriptions");
        this.f9044a = identities;
        this.f9045b = properties;
        this.f9046c = subscriptions;
        this.f9047d = bVar;
    }

    public final Map a() {
        return this.f9044a;
    }

    public final f b() {
        return this.f9045b;
    }

    public final F7.b c() {
        return this.f9047d;
    }

    public final List d() {
        return this.f9046c;
    }

    public /* synthetic */ a(Map map, f fVar, List list, F7.b bVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, fVar, list, (i10 & 8) != 0 ? null : bVar);
    }
}
