package p103h4;

import F3.c;
import com.facebook.imagepipeline.producers.d0;
import com.facebook.imagepipeline.producers.l0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p103h4.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f29368j = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(d0 producer, l0 settableProducerContext, p169m4.d listener) {
            q.g(producer, "producer");
            q.g(settableProducerContext, "settableProducerContext");
            q.g(listener, "listener");
            return new d(producer, settableProducerContext, listener, null);
        }

        private a() {
        }
    }

    public /* synthetic */ d(d0 d0Var, l0 l0Var, p169m4.d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(d0Var, l0Var, dVar);
    }

    private d(d0 d0Var, l0 l0Var, p169m4.d dVar) {
        super(d0Var, l0Var, dVar);
    }
}
