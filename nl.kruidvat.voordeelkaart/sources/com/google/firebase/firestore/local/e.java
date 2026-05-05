package com.google.firebase.firestore.local;

import java.util.Comparator;

/* JADX INFO: compiled from: DocumentReference.java */
/* JADX INFO: loaded from: classes4.dex */
class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Comparator<e> f19135c = new Comparator() { // from class: com.google.firebase.firestore.local.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return e.b((e) obj, (e) obj2);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Comparator<e> f19136d = new Comparator() { // from class: com.google.firebase.firestore.local.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return e.a((e) obj, (e) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pv.k f19137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19138b;

    public e(pv.k kVar, int i11) {
        this.f19137a = kVar;
        this.f19138b = i11;
    }

    public static /* synthetic */ int a(e eVar, e eVar2) {
        int iCompare = Integer.compare(eVar.f19138b, eVar2.f19138b);
        return iCompare != 0 ? iCompare : eVar.f19137a.compareTo(eVar2.f19137a);
    }

    public static /* synthetic */ int b(e eVar, e eVar2) {
        int iCompareTo = eVar.f19137a.compareTo(eVar2.f19137a);
        return iCompareTo != 0 ? iCompareTo : Integer.compare(eVar.f19138b, eVar2.f19138b);
    }

    int c() {
        return this.f19138b;
    }

    pv.k d() {
        return this.f19137a;
    }
}
