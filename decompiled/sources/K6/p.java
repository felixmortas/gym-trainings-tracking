package K6;

import com.facebook.react.uimanager.ViewDefaults;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K6.c f4299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f4301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4302d;

    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ K6.c f4303a;

        /* JADX INFO: renamed from: K6.p$a$a, reason: collision with other inner class name */
        class C0097a extends b {
            C0097a(p pVar, CharSequence charSequence) {
                super(pVar, charSequence);
            }

            @Override // K6.p.b
            int g(int i10) {
                return i10 + 1;
            }

            @Override // K6.p.b
            int h(int i10) {
                return a.this.f4303a.c(this.f4305c, i10);
            }
        }

        a(K6.c cVar) {
            this.f4303a = cVar;
        }

        @Override // K6.p.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(p pVar, CharSequence charSequence) {
            return new C0097a(pVar, charSequence);
        }
    }

    private static abstract class b extends K6.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final CharSequence f4305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final K6.c f4306d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f4307e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f4308f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f4309g;

        protected b(p pVar, CharSequence charSequence) {
            this.f4306d = pVar.f4299a;
            this.f4307e = pVar.f4300b;
            this.f4309g = pVar.f4302d;
            this.f4305c = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // K6.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public String b() {
            int i10 = this.f4308f;
            while (true) {
                int i11 = this.f4308f;
                if (i11 == -1) {
                    return (String) d();
                }
                int iH = h(i11);
                if (iH == -1) {
                    iH = this.f4305c.length();
                    this.f4308f = -1;
                } else {
                    this.f4308f = g(iH);
                }
                int i12 = this.f4308f;
                if (i12 == i10) {
                    int i13 = i12 + 1;
                    this.f4308f = i13;
                    if (i13 > this.f4305c.length()) {
                        this.f4308f = -1;
                    }
                } else {
                    while (i10 < iH && this.f4306d.e(this.f4305c.charAt(i10))) {
                        i10++;
                    }
                    while (iH > i10 && this.f4306d.e(this.f4305c.charAt(iH - 1))) {
                        iH--;
                    }
                    if (!this.f4307e || i10 != iH) {
                        int i14 = this.f4309g;
                        if (i14 == 1) {
                            iH = this.f4305c.length();
                            this.f4308f = -1;
                            while (iH > i10 && this.f4306d.e(this.f4305c.charAt(iH - 1))) {
                                iH--;
                            }
                        } else {
                            this.f4309g = i14 - 1;
                        }
                        return this.f4305c.subSequence(i10, iH).toString();
                    }
                    i10 = this.f4308f;
                }
            }
        }

        abstract int g(int i10);

        abstract int h(int i10);
    }

    private interface c {
        Iterator a(p pVar, CharSequence charSequence);
    }

    private p(c cVar) {
        this(cVar, false, K6.c.f(), ViewDefaults.NUMBER_OF_LINES);
    }

    public static p d(char c10) {
        return e(K6.c.d(c10));
    }

    public static p e(K6.c cVar) {
        m.j(cVar);
        return new p(new a(cVar));
    }

    private Iterator g(CharSequence charSequence) {
        return this.f4301c.a(this, charSequence);
    }

    public List f(CharSequence charSequence) {
        m.j(charSequence);
        Iterator itG = g(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itG.hasNext()) {
            arrayList.add((String) itG.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    private p(c cVar, boolean z10, K6.c cVar2, int i10) {
        this.f4301c = cVar;
        this.f4300b = z10;
        this.f4299a = cVar2;
        this.f4302d = i10;
    }
}
