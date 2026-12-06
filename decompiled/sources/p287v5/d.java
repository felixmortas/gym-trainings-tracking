package p287v5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f36780c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f36781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f36782b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f36783a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f36784b = new ArrayList();

        a() {
        }

        public d a() {
            return new d(this.f36783a, Collections.unmodifiableList(this.f36784b));
        }

        public a b(List list) {
            this.f36784b = list;
            return this;
        }

        public a c(String str) {
            this.f36783a = str;
            return this;
        }
    }

    d(String str, List list) {
        this.f36781a = str;
        this.f36782b = list;
    }

    public static a c() {
        return new a();
    }

    public List a() {
        return this.f36782b;
    }

    public String b() {
        return this.f36781a;
    }
}
