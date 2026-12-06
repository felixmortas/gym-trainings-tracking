package Qb;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k {

    public static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2 f6245a;

        public a(Function2 function2) {
            this.f6245a = function2;
        }

        @Override // Qb.g
        public Iterator iterator() {
            return k.a(this.f6245a);
        }
    }

    public static final Iterator a(Function2 block) {
        kotlin.jvm.internal.q.g(block, "block");
        h hVar = new h();
        hVar.m(Bb.b.a(block, hVar, hVar));
        return hVar;
    }

    public static g b(Function2 block) {
        kotlin.jvm.internal.q.g(block, "block");
        return new a(block);
    }
}
