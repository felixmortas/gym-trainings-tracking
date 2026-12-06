package p243s0;

import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class s extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f35549g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f35550h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f35551i = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    private s(String str, long j10, long j11, long j12, File file) {
        super(str, j10, j11, j12, file);
    }

    public static s f(File file, long j10, long j11, k kVar) {
        String strI;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            file = l(file, kVar);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        File file2 = file;
        Matcher matcher = f35551i.matcher(name);
        if (!matcher.matches() || (strI = kVar.i(Integer.parseInt((String) AbstractC2240a.e(matcher.group(1))))) == null) {
            return null;
        }
        if (j10 == -1) {
            j10 = file2.length();
        }
        long j12 = j10;
        if (j12 == 0) {
            return null;
        }
        return new s(strI, Long.parseLong((String) AbstractC2240a.e(matcher.group(2))), j12, j11 == -9223372036854775807L ? Long.parseLong((String) AbstractC2240a.e(matcher.group(3))) : j11, file2);
    }

    public static s g(File file, long j10, k kVar) {
        return f(file, j10, -9223372036854775807L, kVar);
    }

    public static s h(String str, long j10, long j11) {
        return new s(str, j10, j11, -9223372036854775807L, null);
    }

    public static s i(String str, long j10) {
        return new s(str, j10, -1L, -9223372036854775807L, null);
    }

    public static File k(File file, int i10, long j10, long j11) {
        return new File(file, i10 + "." + j10 + "." + j11 + ".v3.exo");
    }

    private static File l(File file, k kVar) {
        String strZ1;
        String name = file.getName();
        Matcher matcher = f35550h.matcher(name);
        if (matcher.matches()) {
            strZ1 = N.z1((String) AbstractC2240a.e(matcher.group(1)));
        } else {
            matcher = f35549g.matcher(name);
            strZ1 = matcher.matches() ? (String) AbstractC2240a.e(matcher.group(1)) : null;
        }
        if (strZ1 == null) {
            return null;
        }
        File fileK = k((File) AbstractC2240a.i(file.getParentFile()), kVar.e(strZ1), Long.parseLong((String) AbstractC2240a.e(matcher.group(2))), Long.parseLong((String) AbstractC2240a.e(matcher.group(3))));
        if (file.renameTo(fileK)) {
            return fileK;
        }
        return null;
    }

    public s e(File file, long j10) {
        AbstractC2240a.g(this.f35498d);
        return new s(this.f35495a, this.f35496b, this.f35497c, j10, file);
    }
}
