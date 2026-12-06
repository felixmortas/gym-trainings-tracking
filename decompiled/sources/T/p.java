package T;

import Tb.InterfaceC0957v;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    public static final class a extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Function2 f7487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0957v f7488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v f7489c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Ab.g f7490d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function2 transform, InterfaceC0957v ack, v vVar, Ab.g callerContext) {
            super(null);
            kotlin.jvm.internal.q.g(transform, "transform");
            kotlin.jvm.internal.q.g(ack, "ack");
            kotlin.jvm.internal.q.g(callerContext, "callerContext");
            this.f7487a = transform;
            this.f7488b = ack;
            this.f7489c = vVar;
            this.f7490d = callerContext;
        }

        public final InterfaceC0957v a() {
            return this.f7488b;
        }

        public final Ab.g b() {
            return this.f7490d;
        }

        public v c() {
            return this.f7489c;
        }

        public final Function2 d() {
            return this.f7487a;
        }
    }

    public /* synthetic */ p(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private p() {
    }
}
