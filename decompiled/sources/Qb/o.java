package Qb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p306wb.AbstractC2399p;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class o extends n {

    public static final class a implements Iterable, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f6248a;

        public a(g gVar) {
            this.f6248a = gVar;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f6248a.iterator();
        }
    }

    static final class b extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f6249a = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj == null);
        }
    }

    public static Iterable g(g gVar) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        return new a(gVar);
    }

    public static boolean h(g gVar, Object obj) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        return n(gVar, obj) >= 0;
    }

    public static int i(g gVar) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        Iterator it = gVar.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            it.next();
            i10++;
            if (i10 < 0) {
                AbstractC2399p.s();
            }
        }
        return i10;
    }

    public static g j(g gVar, int i10) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        if (i10 >= 0) {
            if (i10 == 0) {
                return gVar;
            }
            return gVar instanceof c ? ((c) gVar).a(i10) : new Qb.b(gVar, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static g k(g gVar, Function1 predicate) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        kotlin.jvm.internal.q.g(predicate, "predicate");
        return new e(gVar, true, predicate);
    }

    public static final g l(g gVar, Function1 predicate) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        kotlin.jvm.internal.q.g(predicate, "predicate");
        return new e(gVar, false, predicate);
    }

    public static final g m(g gVar) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        g gVarL = l(gVar, b.f6249a);
        kotlin.jvm.internal.q.e(gVarL, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return gVarL;
    }

    public static final int n(g gVar, Object obj) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        int i10 = 0;
        for (Object obj2 : gVar) {
            if (i10 < 0) {
                AbstractC2399p.t();
            }
            if (kotlin.jvm.internal.q.b(obj, obj2)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final Appendable o(g gVar, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1 function1) throws IOException {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        kotlin.jvm.internal.q.g(buffer, "buffer");
        kotlin.jvm.internal.q.g(separator, "separator");
        kotlin.jvm.internal.q.g(prefix, "prefix");
        kotlin.jvm.internal.q.g(postfix, "postfix");
        kotlin.jvm.internal.q.g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (Object obj : gVar) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            Rb.m.a(buffer, obj, function1);
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final String p(g gVar, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1 function1) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        kotlin.jvm.internal.q.g(separator, "separator");
        kotlin.jvm.internal.q.g(prefix, "prefix");
        kotlin.jvm.internal.q.g(postfix, "postfix");
        kotlin.jvm.internal.q.g(truncated, "truncated");
        String string = ((StringBuilder) o(gVar, new StringBuilder(), separator, prefix, postfix, i10, truncated, function1)).toString();
        kotlin.jvm.internal.q.f(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String q(g gVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function2 = function1;
        return p(gVar, charSequence, charSequence2, charSequence3, i10, charSequence5, function2);
    }

    public static g r(g gVar, Function1 transform) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        kotlin.jvm.internal.q.g(transform, "transform");
        return new r(gVar, transform);
    }

    public static g s(g gVar, Function1 transform) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        kotlin.jvm.internal.q.g(transform, "transform");
        return m(new r(gVar, transform));
    }

    public static g t(g gVar, int i10) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        if (i10 >= 0) {
            if (i10 == 0) {
                return m.e();
            }
            return gVar instanceof c ? ((c) gVar).b(i10) : new q(gVar, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static Collection u(g gVar, Collection destination) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        kotlin.jvm.internal.q.g(destination, "destination");
        Iterator it = gVar.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    public static List v(g gVar) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        Iterator it = gVar.iterator();
        if (!it.hasNext()) {
            return AbstractC2399p.k();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC2399p.e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
