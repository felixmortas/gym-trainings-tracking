package Rb;

import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.jvm.functions.Function1;
import p306wb.AbstractC2384a;
import p306wb.AbstractC2386c;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matcher f6545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f6546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f6547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f6548d;

    public static final class a extends AbstractC2386c {
        a() {
        }

        @Override // p306wb.AbstractC2384a
        public int b() {
            return i.this.e().groupCount() + 1;
        }

        public /* bridge */ boolean c(String str) {
            return super.contains(str);
        }

        @Override // p306wb.AbstractC2384a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return c((String) obj);
            }
            return false;
        }

        @Override // p306wb.AbstractC2386c, java.util.List
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String get(int i10) {
            String strGroup = i.this.e().group(i10);
            return strGroup == null ? "" : strGroup;
        }

        public /* bridge */ int f(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int g(String str) {
            return super.lastIndexOf(str);
        }

        @Override // p306wb.AbstractC2386c, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return f((String) obj);
            }
            return -1;
        }

        @Override // p306wb.AbstractC2386c, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return g((String) obj);
            }
            return -1;
        }
    }

    public static final class b extends AbstractC2384a implements g {

        static final class a extends kotlin.jvm.internal.r implements Function1 {
            a() {
                super(1);
            }

            public final f a(int i10) {
                return b.this.e(i10);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return a(((Number) obj).intValue());
            }
        }

        b() {
        }

        @Override // p306wb.AbstractC2384a
        public int b() {
            return i.this.e().groupCount() + 1;
        }

        public /* bridge */ boolean c(f fVar) {
            return super.contains(fVar);
        }

        @Override // p306wb.AbstractC2384a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof f) {
                return c((f) obj);
            }
            return false;
        }

        public f e(int i10) {
            Ob.g gVarH = k.h(i.this.e(), i10);
            if (gVarH.b().intValue() < 0) {
                return null;
            }
            String strGroup = i.this.e().group(i10);
            kotlin.jvm.internal.q.f(strGroup, "group(...)");
            return new f(strGroup, gVarH);
        }

        @Override // p306wb.AbstractC2384a, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return Qb.j.r(AbstractC2399p.T(AbstractC2399p.l(this)), new a()).iterator();
        }
    }

    public i(Matcher matcher, CharSequence input) {
        kotlin.jvm.internal.q.g(matcher, "matcher");
        kotlin.jvm.internal.q.g(input, "input");
        this.f6545a = matcher;
        this.f6546b = input;
        this.f6547c = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MatchResult e() {
        return this.f6545a;
    }

    @Override // Rb.h
    public h.b a() {
        return h.a.a(this);
    }

    @Override // Rb.h
    public List b() {
        if (this.f6548d == null) {
            this.f6548d = new a();
        }
        List list = this.f6548d;
        kotlin.jvm.internal.q.d(list);
        return list;
    }

    @Override // Rb.h
    public Ob.g c() {
        return k.g(e());
    }

    @Override // Rb.h
    public String getValue() {
        String strGroup = e().group();
        kotlin.jvm.internal.q.f(strGroup, "group(...)");
        return strGroup;
    }

    @Override // Rb.h
    public h next() {
        int iEnd = e().end() + (e().end() == e().start() ? 1 : 0);
        if (iEnd > this.f6546b.length()) {
            return null;
        }
        Matcher matcher = this.f6545a.pattern().matcher(this.f6546b);
        kotlin.jvm.internal.q.f(matcher, "matcher(...)");
        return k.e(matcher, iEnd, this.f6546b);
    }
}
