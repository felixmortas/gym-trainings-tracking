package p287v5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p248s5.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f36754e = new C0644a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f36755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f36756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f36757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f36758d;

    /* JADX INFO: renamed from: v5.a$a, reason: collision with other inner class name */
    public static final class C0644a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f f36759a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f36760b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f36761c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f36762d = "";

        C0644a() {
        }

        public C0644a a(d dVar) {
            this.f36760b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.f36759a, Collections.unmodifiableList(this.f36760b), this.f36761c, this.f36762d);
        }

        public C0644a c(String str) {
            this.f36762d = str;
            return this;
        }

        public C0644a d(b bVar) {
            this.f36761c = bVar;
            return this;
        }

        public C0644a e(f fVar) {
            this.f36759a = fVar;
            return this;
        }
    }

    a(f fVar, List list, b bVar, String str) {
        this.f36755a = fVar;
        this.f36756b = list;
        this.f36757c = bVar;
        this.f36758d = str;
    }

    public static C0644a e() {
        return new C0644a();
    }

    public String a() {
        return this.f36758d;
    }

    public b b() {
        return this.f36757c;
    }

    public List c() {
        return this.f36756b;
    }

    public f d() {
        return this.f36755a;
    }

    public byte[] f() {
        return l.a(this);
    }
}
