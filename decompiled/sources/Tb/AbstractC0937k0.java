package Tb;

import java.io.Closeable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Tb.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0937k0 extends G implements Closeable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7754c = new a(null);

    /* JADX INFO: renamed from: Tb.k0$a */
    public static final class a extends Ab.b {

        /* JADX INFO: renamed from: Tb.k0$a$a, reason: collision with other inner class name */
        static final class C0166a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0166a f7755a = new C0166a();

            C0166a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC0937k0 invoke(Ab.g.b bVar) {
                if (bVar instanceof AbstractC0937k0) {
                    return (AbstractC0937k0) bVar;
                }
                return null;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
            super(G.f7687b, C0166a.f7755a);
        }
    }
}
