package p193o2;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f33268b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f33269a = new ArrayList();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h a(ReadableArray readableArray) {
            if (readableArray == null) {
                return null;
            }
            h hVar = new h();
            int size = readableArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                ReadableMap map = readableArray.getMap(i10);
                if (map != null) {
                    hVar.a().add(g.f33259e.e(map));
                }
            }
            return hVar;
        }

        private a() {
        }
    }

    public final ArrayList a() {
        return this.f33269a;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        return q.b(this.f33269a, ((h) obj).f33269a);
    }
}
