package R7;

import Ab.d;
import com.onesignal.core.internal.http.impl.e;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public interface b {

    public static final class a {
        public static /* synthetic */ Object a(b bVar, String str, e eVar, d dVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
            }
            if ((i10 & 2) != 0) {
                eVar = null;
            }
            return bVar.a(str, eVar, dVar);
        }

        public static /* synthetic */ Object b(b bVar, String str, JSONObject jSONObject, e eVar, d dVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: post");
            }
            if ((i10 & 4) != 0) {
                eVar = null;
            }
            return bVar.e(str, jSONObject, eVar, dVar);
        }

        public static /* synthetic */ Object c(b bVar, String str, JSONObject jSONObject, e eVar, d dVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: put");
            }
            if ((i10 & 4) != 0) {
                eVar = null;
            }
            return bVar.b(str, jSONObject, eVar, dVar);
        }
    }

    Object a(String str, e eVar, d dVar);

    Object b(String str, JSONObject jSONObject, e eVar, d dVar);

    Object c(String str, e eVar, d dVar);

    Object d(String str, JSONObject jSONObject, e eVar, d dVar);

    Object e(String str, JSONObject jSONObject, e eVar, d dVar);
}
