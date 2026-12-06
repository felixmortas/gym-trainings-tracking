package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    CharSequence f12845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IconCompat f12846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f12847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f12848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f12849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f12850f;

    static class a {
        static Person a(s sVar) {
            return new Person.Builder().setName(sVar.c()).setIcon(sVar.a() != null ? sVar.a().n() : null).setUri(sVar.d()).setKey(sVar.b()).setBot(sVar.e()).setImportant(sVar.f()).build();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        CharSequence f12851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        IconCompat f12852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f12853c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f12854d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f12855e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f12856f;

        public s a() {
            return new s(this);
        }

        public b b(boolean z10) {
            this.f12855e = z10;
            return this;
        }

        public b c(IconCompat iconCompat) {
            this.f12852b = iconCompat;
            return this;
        }

        public b d(boolean z10) {
            this.f12856f = z10;
            return this;
        }

        public b e(String str) {
            this.f12854d = str;
            return this;
        }

        public b f(CharSequence charSequence) {
            this.f12851a = charSequence;
            return this;
        }

        public b g(String str) {
            this.f12853c = str;
            return this;
        }
    }

    s(b bVar) {
        this.f12845a = bVar.f12851a;
        this.f12846b = bVar.f12852b;
        this.f12847c = bVar.f12853c;
        this.f12848d = bVar.f12854d;
        this.f12849e = bVar.f12855e;
        this.f12850f = bVar.f12856f;
    }

    public IconCompat a() {
        return this.f12846b;
    }

    public String b() {
        return this.f12848d;
    }

    public CharSequence c() {
        return this.f12845a;
    }

    public String d() {
        return this.f12847c;
    }

    public boolean e() {
        return this.f12849e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        String strB = b();
        String strB2 = sVar.b();
        if (strB == null && strB2 == null) {
            return Objects.equals(Objects.toString(c()), Objects.toString(sVar.c())) && Objects.equals(d(), sVar.d()) && Boolean.valueOf(e()).equals(Boolean.valueOf(sVar.e())) && Boolean.valueOf(f()).equals(Boolean.valueOf(sVar.f()));
        }
        return Objects.equals(strB, strB2);
    }

    public boolean f() {
        return this.f12850f;
    }

    public String g() {
        String str = this.f12847c;
        if (str != null) {
            return str;
        }
        if (this.f12845a == null) {
            return "";
        }
        return "name:" + ((Object) this.f12845a);
    }

    public Person h() {
        return a.a(this);
    }

    public int hashCode() {
        String strB = b();
        return strB != null ? strB.hashCode() : Objects.hash(c(), d(), Boolean.valueOf(e()), Boolean.valueOf(f()));
    }

    public Bundle i() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f12845a);
        IconCompat iconCompat = this.f12846b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.m() : null);
        bundle.putString("uri", this.f12847c);
        bundle.putString(SubscriberAttributeKt.JSON_NAME_KEY, this.f12848d);
        bundle.putBoolean("isBot", this.f12849e);
        bundle.putBoolean("isImportant", this.f12850f);
        return bundle;
    }
}
