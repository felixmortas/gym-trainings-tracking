package mc;

import android.os.Bundle;
import app.notifee.core.interfaces.MethodCallResult;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class m implements com.google.common.util.concurrent.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f32291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MethodCallResult f32292b;

    public m(List list, MethodCallResult methodCallResult) {
        this.f32291a = list;
        this.f32292b = methodCallResult;
    }

    @Override // com.google.common.util.concurrent.i
    public void onFailure(Throwable th) {
        this.f32292b.onComplete(new Exception(th), this.f32291a);
    }

    @Override // com.google.common.util.concurrent.i
    public void onSuccess(Object obj) {
        for (v vVar : (List) obj) {
            Bundle bundle = new Bundle();
            bundle.putBundle("notification", q.b(vVar.f32304b));
            bundle.putBundle("trigger", q.b(vVar.f32305c));
            this.f32291a.add(bundle);
        }
        this.f32292b.onComplete(null, this.f32291a);
    }
}
