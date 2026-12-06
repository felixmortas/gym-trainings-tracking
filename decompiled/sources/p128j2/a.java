package p128j2;

/* JADX INFO: loaded from: classes.dex */
public enum a {
    ARM32(0),
    ARM64(1),
    X86(2),
    X86_64(3),
    RISCV64(4),
    NONE(5);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30380a;

    a(int i10) {
        this.f30380a = i10;
    }

    public static a b(int i10) {
        for (a aVar : values()) {
            if (aVar.f30380a == i10) {
                return aVar;
            }
        }
        return NONE;
    }
}
