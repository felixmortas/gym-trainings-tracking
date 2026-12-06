package S5;

import android.accounts.Account;
import android.view.View;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: S5.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0893e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Account f7130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f7131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f7132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f7133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f7134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View f7135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f7136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f7137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p158l6.a f7138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Integer f7139j;

    /* JADX INFO: renamed from: S5.e$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Account f7140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p242s.b f7141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f7142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f7143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p158l6.a f7144e = p158l6.a.f31815j;

        public C0893e a() {
            return new C0893e(this.f7140a, this.f7141b, null, 0, null, this.f7142c, this.f7143d, this.f7144e, false);
        }

        public a b(String str) {
            this.f7142c = str;
            return this;
        }

        public final a c(Collection collection) {
            if (this.f7141b == null) {
                this.f7141b = new p242s.b();
            }
            this.f7141b.addAll(collection);
            return this;
        }

        public final a d(Account account) {
            this.f7140a = account;
            return this;
        }

        public final a e(String str) {
            this.f7143d = str;
            return this;
        }
    }

    public C0893e(Account account, Set set, Map map, int i10, View view, String str, String str2, p158l6.a aVar, boolean z10) {
        this.f7130a = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f7131b = setUnmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.f7133d = map;
        this.f7135f = view;
        this.f7134e = i10;
        this.f7136g = str;
        this.f7137h = str2;
        this.f7138i = aVar == null ? p158l6.a.f31815j : aVar;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
        this.f7132c = Collections.unmodifiableSet(hashSet);
    }

    public Account a() {
        return this.f7130a;
    }

    public String b() {
        Account account = this.f7130a;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    public Account c() {
        Account account = this.f7130a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    public Set d() {
        return this.f7132c;
    }

    public Set e(Q5.a aVar) {
        android.support.v4.media.session.b.a(this.f7133d.get(aVar));
        return this.f7131b;
    }

    public String f() {
        return this.f7136g;
    }

    public Set g() {
        return this.f7131b;
    }

    public final p158l6.a h() {
        return this.f7138i;
    }

    public final Integer i() {
        return this.f7139j;
    }

    public final String j() {
        return this.f7137h;
    }

    public final Map k() {
        return this.f7133d;
    }

    public final void l(Integer num) {
        this.f7139j = num;
    }
}
