package Y1;

/* JADX INFO: renamed from: Y1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1032a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9672b;

    public C1032a(String workSpecId, String prerequisiteId) {
        kotlin.jvm.internal.q.g(workSpecId, "workSpecId");
        kotlin.jvm.internal.q.g(prerequisiteId, "prerequisiteId");
        this.f9671a = workSpecId;
        this.f9672b = prerequisiteId;
    }

    public final String a() {
        return this.f9672b;
    }

    public final String b() {
        return this.f9671a;
    }
}
