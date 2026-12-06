package p181n3;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p181n3.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f32462b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f32463a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(File file) {
            q.g(file, "file");
            return new b(file, null);
        }

        public final b b(File file) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (file != null) {
                return new b(file, defaultConstructorMarker);
            }
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ b(File file, DefaultConstructorMarker defaultConstructorMarker) {
        this(file);
    }

    public static final b b(File file) {
        return f32462b.a(file);
    }

    public static final b c(File file) {
        return f32462b.b(file);
    }

    @Override // p181n3.a
    public InputStream a() {
        return new FileInputStream(this.f32463a);
    }

    public final File d() {
        return this.f32463a;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        return q.b(this.f32463a, ((b) obj).f32463a);
    }

    public int hashCode() {
        return this.f32463a.hashCode();
    }

    @Override // p181n3.a
    public long size() {
        return this.f32463a.length();
    }

    private b(File file) {
        this.f32463a = file;
    }
}
