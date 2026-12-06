package p319xb;

import com.amazon.a.a.o.c.a.b;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;
import p306wb.U;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Externalizable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f38308c = new a(null);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Collection f38309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f38310b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public h(Collection collection, int i10) {
        q.g(collection, "collection");
        this.f38309a = collection;
        this.f38310b = i10;
    }

    private final Object readResolve() {
        return this.f38309a;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput input) throws IOException {
        Collection collectionA;
        q.g(input, "input");
        byte b10 = input.readByte();
        int i10 = b10 & 1;
        if ((b10 & (-2)) != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) b10) + b.f17916a);
        }
        int i11 = input.readInt();
        if (i11 < 0) {
            throw new InvalidObjectException("Illegal size value: " + i11 + b.f17916a);
        }
        int i12 = 0;
        if (i10 == 0) {
            List listD = AbstractC2399p.d(i11);
            while (i12 < i11) {
                listD.add(input.readObject());
                i12++;
            }
            collectionA = AbstractC2399p.a(listD);
        } else {
            if (i10 != 1) {
                throw new InvalidObjectException("Unsupported collection type tag: " + i10 + b.f17916a);
            }
            Set setC = U.c(i11);
            while (i12 < i11) {
                setC.add(input.readObject());
                i12++;
            }
            collectionA = U.a(setC);
        }
        this.f38309a = collectionA;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput output) throws IOException {
        q.g(output, "output");
        output.writeByte(this.f38310b);
        output.writeInt(this.f38309a.size());
        Iterator it = this.f38309a.iterator();
        while (it.hasNext()) {
            output.writeObject(it.next());
        }
    }
}
