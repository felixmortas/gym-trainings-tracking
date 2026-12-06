package p243s0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.common.collect.B;
import com.google.common.collect.c0;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p191o0.AbstractC2240a;
import p191o0.C2241b;
import p191o0.N;
import p217q0.d;

/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f35508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f35509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f35510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseBooleanArray f35511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f35512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f35513f;

    private static final class a implements c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String[] f35514e = {"id", SubscriberAttributeKt.JSON_NAME_KEY, "metadata"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p217q0.b f35515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray f35516b = new SparseArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f35517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f35518d;

        public a(p217q0.b bVar) {
            this.f35515a = bVar;
        }

        private void a(SQLiteDatabase sQLiteDatabase, j jVar) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            k.r(jVar.c(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(jVar.f35501a));
            contentValues.put(SubscriberAttributeKt.JSON_NAME_KEY, jVar.f35502b);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow((String) AbstractC2240a.e(this.f35518d), null, contentValues);
        }

        private static void b(p217q0.b bVar, String str) throws p217q0.a {
            try {
                String strF = f(str);
                SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    d.c(writableDatabase, 1, str);
                    d(writableDatabase, strF);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e10) {
                throw new p217q0.a(e10);
            }
        }

        private void c(SQLiteDatabase sQLiteDatabase, int i10) {
            sQLiteDatabase.delete((String) AbstractC2240a.e(this.f35518d), "id = ?", new String[]{Integer.toString(i10)});
        }

        private static void d(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        private Cursor e() {
            return this.f35515a.getReadableDatabase().query((String) AbstractC2240a.e(this.f35518d), f35514e, null, null, null, null, null);
        }

        private static String f(String str) {
            return "ExoPlayerCacheIndex" + str;
        }

        private void g(SQLiteDatabase sQLiteDatabase) throws p217q0.a {
            d.d(sQLiteDatabase, 1, (String) AbstractC2240a.e(this.f35517c), 1);
            d(sQLiteDatabase, (String) AbstractC2240a.e(this.f35518d));
            sQLiteDatabase.execSQL("CREATE TABLE " + this.f35518d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        }

        @Override // s0.k.c
        public void p() throws p217q0.a {
            b(this.f35515a, (String) AbstractC2240a.e(this.f35517c));
        }

        @Override // s0.k.c
        public void q(j jVar) {
            this.f35516b.put(jVar.f35501a, jVar);
        }

        @Override // s0.k.c
        public boolean r() throws p217q0.a {
            try {
                return d.b(this.f35515a.getReadableDatabase(), 1, (String) AbstractC2240a.e(this.f35517c)) != -1;
            } catch (SQLException e10) {
                throw new p217q0.a(e10);
            }
        }

        @Override // s0.k.c
        public void s(HashMap map) throws p217q0.a {
            if (this.f35516b.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f35515a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i10 = 0; i10 < this.f35516b.size(); i10++) {
                    try {
                        j jVar = (j) this.f35516b.valueAt(i10);
                        if (jVar == null) {
                            c(writableDatabase, this.f35516b.keyAt(i10));
                        } else {
                            a(writableDatabase, jVar);
                        }
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.f35516b.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e10) {
                throw new p217q0.a(e10);
            }
        }

        @Override // s0.k.c
        public void t(long j10) {
            String hexString = Long.toHexString(j10);
            this.f35517c = hexString;
            this.f35518d = f(hexString);
        }

        @Override // s0.k.c
        public void u(j jVar, boolean z10) {
            if (z10) {
                this.f35516b.delete(jVar.f35501a);
            } else {
                this.f35516b.put(jVar.f35501a, null);
            }
        }

        @Override // s0.k.c
        public void v(HashMap map) throws p217q0.a {
            try {
                SQLiteDatabase writableDatabase = this.f35515a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    g(writableDatabase);
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        a(writableDatabase, (j) it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f35516b.clear();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e10) {
                throw new p217q0.a(e10);
            }
        }

        @Override // s0.k.c
        public void w(HashMap map, SparseArray sparseArray) throws p217q0.a {
            AbstractC2240a.g(this.f35516b.size() == 0);
            try {
                if (d.b(this.f35515a.getReadableDatabase(), 1, (String) AbstractC2240a.e(this.f35517c)) != 1) {
                    SQLiteDatabase writableDatabase = this.f35515a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        g(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor cursorE = e();
                while (cursorE.moveToNext()) {
                    try {
                        j jVar = new j(cursorE.getInt(0), (String) AbstractC2240a.e(cursorE.getString(1)), k.o(new DataInputStream(new ByteArrayInputStream(cursorE.getBlob(2)))));
                        map.put(jVar.f35502b, jVar);
                        sparseArray.put(jVar.f35501a, jVar.f35502b);
                    } catch (Throwable th2) {
                        if (cursorE != null) {
                            try {
                                cursorE.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                cursorE.close();
            } catch (SQLiteException e10) {
                map.clear();
                sparseArray.clear();
                throw new p217q0.a(e10);
            }
        }
    }

    private interface c {
        void p();

        void q(j jVar);

        boolean r();

        void s(HashMap map);

        void t(long j10);

        void u(j jVar, boolean z10);

        void v(HashMap map);

        void w(HashMap map, SparseArray sparseArray);
    }

    public k(p217q0.b bVar, File file, byte[] bArr, boolean z10, boolean z11) {
        AbstractC2240a.g((bVar == null && file == null) ? false : true);
        this.f35508a = new HashMap();
        this.f35509b = new SparseArray();
        this.f35510c = new SparseBooleanArray();
        this.f35511d = new SparseBooleanArray();
        a aVar = bVar != null ? new a(bVar) : null;
        b bVar2 = file != null ? new b(new File(file, "cached_content_index.exi"), bArr, z10) : null;
        if (aVar == null || (bVar2 != null && z11)) {
            this.f35512e = (c) N.i(bVar2);
            this.f35513f = aVar;
        } else {
            this.f35512e = aVar;
            this.f35513f = bVar2;
        }
    }

    private j c(String str) {
        int iJ = j(this.f35509b);
        j jVar = new j(iJ, str);
        this.f35508a.put(str, jVar);
        this.f35509b.put(iJ, str);
        this.f35511d.put(iJ, true);
        this.f35512e.q(jVar);
        return jVar;
    }

    static int j(SparseArray sparseArray) {
        int size = sparseArray.size();
        int i10 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i10 < size && i10 == sparseArray.keyAt(i10)) {
            i10++;
        }
        return i10;
    }

    public static boolean m(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static n o(DataInputStream dataInputStream) throws IOException {
        int i10 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            String utf = dataInputStream.readUTF();
            int i12 = dataInputStream.readInt();
            if (i12 < 0) {
                throw new IOException("Invalid value size: " + i12);
            }
            int iMin = Math.min(i12, 10485760);
            byte[] bArrCopyOf = N.f33114f;
            int i13 = 0;
            while (i13 != i12) {
                int i14 = i13 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i14);
                dataInputStream.readFully(bArrCopyOf, i13, iMin);
                iMin = Math.min(i12 - i14, 10485760);
                i13 = i14;
            }
            map.put(utf, bArrCopyOf);
        }
        return new n(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(n nVar, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry> setH = nVar.h();
        dataOutputStream.writeInt(setH.size());
        for (Map.Entry entry : setH) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    public void d(String str, m mVar) {
        j jVarK = k(str);
        if (jVarK.b(mVar)) {
            this.f35512e.q(jVarK);
        }
    }

    public int e(String str) {
        return k(str).f35501a;
    }

    public j f(String str) {
        return (j) this.f35508a.get(str);
    }

    public Collection g() {
        return Collections.unmodifiableCollection(this.f35508a.values());
    }

    public l h(String str) {
        j jVarF = f(str);
        return jVarF != null ? jVarF.c() : n.f35528c;
    }

    public String i(int i10) {
        return (String) this.f35509b.get(i10);
    }

    public j k(String str) {
        j jVar = (j) this.f35508a.get(str);
        return jVar == null ? c(str) : jVar;
    }

    public void l(long j10) {
        c cVar;
        this.f35512e.t(j10);
        c cVar2 = this.f35513f;
        if (cVar2 != null) {
            cVar2.t(j10);
        }
        if (this.f35512e.r() || (cVar = this.f35513f) == null || !cVar.r()) {
            this.f35512e.w(this.f35508a, this.f35509b);
        } else {
            this.f35513f.w(this.f35508a, this.f35509b);
            this.f35512e.v(this.f35508a);
        }
        c cVar3 = this.f35513f;
        if (cVar3 != null) {
            cVar3.p();
            this.f35513f = null;
        }
    }

    public void n(String str) {
        j jVar = (j) this.f35508a.get(str);
        if (jVar != null && jVar.f() && jVar.h()) {
            this.f35508a.remove(str);
            int i10 = jVar.f35501a;
            boolean z10 = this.f35511d.get(i10);
            this.f35512e.u(jVar, z10);
            if (z10) {
                this.f35509b.remove(i10);
                this.f35511d.delete(i10);
            } else {
                this.f35509b.put(i10, null);
                this.f35510c.put(i10, true);
            }
        }
    }

    public void p() {
        c0 it = B.q(this.f35508a.keySet()).iterator();
        while (it.hasNext()) {
            n((String) it.next());
        }
    }

    public void q() {
        this.f35512e.s(this.f35508a);
        int size = this.f35510c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f35509b.remove(this.f35510c.keyAt(i10));
        }
        this.f35510c.clear();
        this.f35511d.clear();
    }

    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f35519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f35520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SecretKeySpec f35521c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SecureRandom f35522d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final C2241b f35523e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f35524f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private q f35525g;

        public b(File file, byte[] bArr, boolean z10) {
            Cipher cipher;
            SecretKeySpec secretKeySpec;
            AbstractC2240a.g((bArr == null && z10) ? false : true);
            if (bArr != null) {
                AbstractC2240a.a(bArr.length == 16);
                try {
                    cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e10) {
                    throw new IllegalStateException(e10);
                }
            } else {
                AbstractC2240a.a(!z10);
                cipher = null;
                secretKeySpec = null;
            }
            this.f35519a = z10;
            this.f35520b = cipher;
            this.f35521c = secretKeySpec;
            this.f35522d = z10 ? new SecureRandom() : null;
            this.f35523e = new C2241b(file);
        }

        private int a(j jVar, int i10) {
            int i11;
            int iHashCode;
            int iHashCode2 = (jVar.f35501a * 31) + jVar.f35502b.hashCode();
            if (i10 < 2) {
                long jB = l.b(jVar.c());
                i11 = iHashCode2 * 31;
                iHashCode = (int) (jB ^ (jB >>> 32));
            } else {
                i11 = iHashCode2 * 31;
                iHashCode = jVar.c().hashCode();
            }
            return i11 + iHashCode;
        }

        private j b(int i10, DataInputStream dataInputStream) throws IOException {
            n nVarO;
            int i11 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i10 < 2) {
                long j10 = dataInputStream.readLong();
                m mVar = new m();
                m.g(mVar, j10);
                nVarO = n.f35528c.g(mVar);
            } else {
                nVarO = k.o(dataInputStream);
            }
            return new j(i11, utf, nVarO);
        }

        private boolean c(HashMap map, SparseArray sparseArray) throws Throwable {
            if (!this.f35523e.c()) {
                return true;
            }
            DataInputStream dataInputStream = null;
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f35523e.d());
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    int i10 = dataInputStream2.readInt();
                    if (i10 >= 0 && i10 <= 2) {
                        if ((dataInputStream2.readInt() & 1) != 0) {
                            if (this.f35520b == null) {
                                N.m(dataInputStream2);
                                return false;
                            }
                            byte[] bArr = new byte[16];
                            dataInputStream2.readFully(bArr);
                            try {
                                this.f35520b.init(2, (Key) N.i(this.f35521c), new IvParameterSpec(bArr));
                                dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f35520b));
                            } catch (InvalidAlgorithmParameterException e10) {
                                e = e10;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e11) {
                                e = e11;
                                throw new IllegalStateException(e);
                            }
                        } else if (this.f35519a) {
                            this.f35524f = true;
                        }
                        int i11 = dataInputStream2.readInt();
                        int iA = 0;
                        for (int i12 = 0; i12 < i11; i12++) {
                            j jVarB = b(i10, dataInputStream2);
                            map.put(jVarB.f35502b, jVarB);
                            sparseArray.put(jVarB.f35501a, jVarB.f35502b);
                            iA += a(jVarB, i10);
                        }
                        int i13 = dataInputStream2.readInt();
                        boolean z10 = dataInputStream2.read() == -1;
                        if (i13 == iA && z10) {
                            N.m(dataInputStream2);
                            return true;
                        }
                        N.m(dataInputStream2);
                        return false;
                    }
                    N.m(dataInputStream2);
                    return false;
                } catch (IOException unused) {
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        N.m(dataInputStream);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        N.m(dataInputStream);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private void d(j jVar, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(jVar.f35501a);
            dataOutputStream.writeUTF(jVar.f35502b);
            k.r(jVar.c(), dataOutputStream);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void e(HashMap map) throws Throwable {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream outputStreamF = this.f35523e.f();
                q qVar = this.f35525g;
                if (qVar == null) {
                    this.f35525g = new q(outputStreamF);
                } else {
                    qVar.a(outputStreamF);
                }
                q qVar2 = this.f35525g;
                DataOutputStream dataOutputStream2 = new DataOutputStream(qVar2);
                try {
                    dataOutputStream2.writeInt(2);
                    int iA = 0;
                    dataOutputStream2.writeInt(this.f35519a ? 1 : 0);
                    if (this.f35519a) {
                        byte[] bArr = new byte[16];
                        ((SecureRandom) N.i(this.f35522d)).nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            ((Cipher) N.i(this.f35520b)).init(1, (Key) N.i(this.f35521c), new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(qVar2, this.f35520b));
                        } catch (InvalidAlgorithmParameterException e10) {
                            e = e10;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e11) {
                            e = e11;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream2.writeInt(map.size());
                    for (j jVar : map.values()) {
                        d(jVar, dataOutputStream2);
                        iA += a(jVar, 2);
                    }
                    dataOutputStream2.writeInt(iA);
                    this.f35523e.b(dataOutputStream2);
                    N.m(null);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    N.m(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // s0.k.c
        public void p() {
            this.f35523e.a();
        }

        @Override // s0.k.c
        public void q(j jVar) {
            this.f35524f = true;
        }

        @Override // s0.k.c
        public boolean r() {
            return this.f35523e.c();
        }

        @Override // s0.k.c
        public void s(HashMap map) throws Throwable {
            if (this.f35524f) {
                v(map);
            }
        }

        @Override // s0.k.c
        public void u(j jVar, boolean z10) {
            this.f35524f = true;
        }

        @Override // s0.k.c
        public void v(HashMap map) throws Throwable {
            e(map);
            this.f35524f = false;
        }

        @Override // s0.k.c
        public void w(HashMap map, SparseArray sparseArray) {
            AbstractC2240a.g(!this.f35524f);
            if (c(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.f35523e.a();
        }

        @Override // s0.k.c
        public void t(long j10) {
        }
    }
}
