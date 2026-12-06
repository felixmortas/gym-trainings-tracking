package mc;

import android.graphics.Color;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f32279a;

    public d(Bundle bundle) {
        this.f32279a = bundle;
    }

    public Integer a() {
        if (this.f32279a.containsKey("lightColor")) {
            return Integer.valueOf(Color.parseColor(this.f32279a.getString("lightColor")));
        }
        return null;
    }
}
