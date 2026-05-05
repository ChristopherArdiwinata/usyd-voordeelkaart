package com.google.protobuf;

import com.google.protobuf.z1;
import java.io.IOException;

/* JADX INFO: compiled from: MapEntryLite.java */
/* JADX INFO: loaded from: classes4.dex */
public class n0<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f20433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f20434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f20435c;

    /* JADX INFO: compiled from: MapEntryLite.java */
    static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z1.b f20436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f20437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final z1.b f20438c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V f20439d;

        public a(z1.b bVar, K k11, z1.b bVar2, V v11) {
            this.f20436a = bVar;
            this.f20437b = k11;
            this.f20438c = bVar2;
            this.f20439d = v11;
        }
    }

    private n0(z1.b bVar, K k11, z1.b bVar2, V v11) {
        this.f20433a = new a<>(bVar, k11, bVar2, v11);
        this.f20434b = k11;
        this.f20435c = v11;
    }

    static <K, V> int b(a<K, V> aVar, K k11, V v11) {
        return u.d(aVar.f20436a, 1, k11) + u.d(aVar.f20438c, 2, v11);
    }

    public static <K, V> n0<K, V> d(z1.b bVar, K k11, z1.b bVar2, V v11) {
        return new n0<>(bVar, k11, bVar2, v11);
    }

    static <K, V> void e(CodedOutputStream codedOutputStream, a<K, V> aVar, K k11, V v11) throws IOException {
        u.A(codedOutputStream, aVar.f20436a, 1, k11);
        u.A(codedOutputStream, aVar.f20438c, 2, v11);
    }

    public int a(int i11, K k11, V v11) {
        return CodedOutputStream.V(i11) + CodedOutputStream.D(b(this.f20433a, k11, v11));
    }

    a<K, V> c() {
        return this.f20433a;
    }
}
