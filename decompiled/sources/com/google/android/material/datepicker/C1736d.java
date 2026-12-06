package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.material.datepicker.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1736d implements C1733a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0371d f22312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f22313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final InterfaceC0371d f22310c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final InterfaceC0371d f22311d = new b();
    public static final Parcelable.Creator<C1736d> CREATOR = new c();

    /* JADX INFO: renamed from: com.google.android.material.datepicker.d$a */
    class a implements InterfaceC0371d {
        a() {
        }

        @Override // com.google.android.material.datepicker.C1736d.InterfaceC0371d
        public boolean a(List list, long j10) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1733a.c cVar = (C1733a.c) it.next();
                if (cVar != null && cVar.g(j10)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.datepicker.C1736d.InterfaceC0371d
        public int getId() {
            return 1;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.d$b */
    class b implements InterfaceC0371d {
        b() {
        }

        @Override // com.google.android.material.datepicker.C1736d.InterfaceC0371d
        public boolean a(List list, long j10) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1733a.c cVar = (C1733a.c) it.next();
                if (cVar != null && !cVar.g(j10)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.material.datepicker.C1736d.InterfaceC0371d
        public int getId() {
            return 2;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.d$c */
    class c implements Parcelable.Creator {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1736d createFromParcel(Parcel parcel) {
            ArrayList arrayList = parcel.readArrayList(C1733a.c.class.getClassLoader());
            int i10 = parcel.readInt();
            InterfaceC0371d interfaceC0371d = (i10 != 2 && i10 == 1) ? C1736d.f22310c : C1736d.f22311d;
            return new C1736d((List) L.g.g(arrayList), interfaceC0371d, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1736d[] newArray(int i10) {
            return new C1736d[i10];
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.d$d, reason: collision with other inner class name */
    private interface InterfaceC0371d {
        boolean a(List list, long j10);

        int getId();
    }

    /* synthetic */ C1736d(List list, InterfaceC0371d interfaceC0371d, a aVar) {
        this(list, interfaceC0371d);
    }

    public static C1733a.c o(List list) {
        return new C1736d(list, f22311d);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1736d)) {
            return false;
        }
        C1736d c1736d = (C1736d) obj;
        return this.f22313b.equals(c1736d.f22313b) && this.f22312a.getId() == c1736d.f22312a.getId();
    }

    @Override // com.google.android.material.datepicker.C1733a.c
    public boolean g(long j10) {
        return this.f22312a.a(this.f22313b, j10);
    }

    public int hashCode() {
        return this.f22313b.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeList(this.f22313b);
        parcel.writeInt(this.f22312a.getId());
    }

    private C1736d(List list, InterfaceC0371d interfaceC0371d) {
        this.f22313b = list;
        this.f22312a = interfaceC0371d;
    }
}
