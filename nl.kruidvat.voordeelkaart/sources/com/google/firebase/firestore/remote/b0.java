package com.google.firebase.firestore.remote;

import androidx.annotation.NonNull;
import com.google.firebase.firestore.remote.d0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: TestingHooks.java */
/* JADX INFO: loaded from: classes4.dex */
final class b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b0 f19436b = new b0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList<AtomicReference<c>> f19437a = new CopyOnWriteArrayList<>();

    /* JADX INFO: compiled from: TestingHooks.java */
    static abstract class a {
        a() {
        }

        static a d(BloomFilter bloomFilter, boolean z11, int i11, int i12, int i13) {
            return new k(bloomFilter, z11, i11, i12, i13);
        }

        static a e(BloomFilter bloomFilter, d0.b bVar, uv.a aVar) {
            cx.d dVarB = aVar.b();
            if (dVarB == null) {
                return null;
            }
            return d(bloomFilter, bVar == d0.b.SUCCESS, dVarB.c0(), dVarB.Y().Y().size(), dVarB.Y().c0());
        }

        abstract boolean a();

        abstract int b();

        abstract BloomFilter c();

        abstract int f();

        abstract int g();
    }

    /* JADX INFO: compiled from: TestingHooks.java */
    static abstract class b {
        b() {
        }

        static b b(int i11, int i12, String str, String str2, a aVar) {
            return new l(i11, i12, str, str2, aVar);
        }

        static b e(int i11, uv.a aVar, pv.f fVar, BloomFilter bloomFilter, d0.b bVar) {
            return b(i11, aVar.a(), fVar.d(), fVar.c(), a.e(bloomFilter, bVar, aVar));
        }

        abstract a a();

        abstract String c();

        abstract int d();

        abstract int f();

        abstract String g();
    }

    /* JADX INFO: compiled from: TestingHooks.java */
    interface c {
        void a(@NonNull b bVar);
    }

    private b0() {
    }

    @NonNull
    static b0 a() {
        return f19436b;
    }

    void b(@NonNull b bVar) {
        Iterator<AtomicReference<c>> it = this.f19437a.iterator();
        while (it.hasNext()) {
            c cVar = it.next().get();
            if (cVar != null) {
                cVar.a(bVar);
            }
        }
    }
}
