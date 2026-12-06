package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 extends L {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f29717c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(p097gc.e primitive) {
        super(primitive, null);
        kotlin.jvm.internal.q.g(primitive, "primitive");
        this.f29717c = primitive.i() + "Array";
    }

    @Override // p097gc.e
    public String i() {
        return this.f29717c;
    }
}
