package p050d7;

/* JADX INFO: loaded from: classes2.dex */
public interface j {

    public enum a {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f27501a;

        a(int i10) {
            this.f27501a = i10;
        }

        public int b() {
            return this.f27501a;
        }
    }

    a b(String str);
}
