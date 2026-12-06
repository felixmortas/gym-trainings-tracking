package M0;

import java.util.Objects;
import p152l0.C2212t;
import p205p1.l;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
public interface g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f4657a = new a();

    class a implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p205p1.h f4658b = new p205p1.h();

        a() {
        }

        @Override // M0.g
        public boolean a(C2212t c2212t) {
            String str = c2212t.f31420n;
            return this.f4658b.a(c2212t) || Objects.equals(str, "application/cea-608") || Objects.equals(str, "application/x-mp4-cea-608") || Objects.equals(str, "application/cea-708");
        }

        @Override // M0.g
        public l b(C2212t c2212t) {
            String str = c2212t.f31420n;
            if (str != null) {
                switch (str) {
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new p218q1.a(str, c2212t.f31401G, 16000L);
                    case "application/cea-708":
                        return new p218q1.c(c2212t.f31401G, c2212t.f31423q);
                }
            }
            if (!this.f4658b.a(c2212t)) {
                throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
            }
            s sVarC = this.f4658b.c(c2212t);
            return new b(sVarC.getClass().getSimpleName() + "Decoder", sVarC);
        }
    }

    boolean a(C2212t c2212t);

    l b(C2212t c2212t);
}
