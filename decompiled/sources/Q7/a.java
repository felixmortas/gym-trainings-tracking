package Q7;

import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: Q7.a$a, reason: collision with other inner class name */
    public enum EnumC0135a {
        Fire(2),
        Android(1),
        Huawei(13);

        private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());
        private final int value;

        EnumC0135a(int i10) {
            this.value = i10;
        }

        public final int b() {
            return this.value;
        }
    }

    public enum b {
        MISSING,
        OUTDATED,
        OK;

        private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());
    }

    boolean a();

    boolean b();

    EnumC0135a c();

    boolean d();

    boolean e();

    boolean f();

    boolean g();

    b h();
}
