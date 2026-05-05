package io.grpc;

import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: compiled from: Attributes.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final IdentityHashMap<c<?>, Object> f38625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f38626c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IdentityHashMap<c<?>, Object> f38627a;

    /* JADX INFO: compiled from: Attributes.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f38628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IdentityHashMap<c<?>, Object> f38629b;

        private IdentityHashMap<c<?>, Object> b(int i11) {
            if (this.f38629b == null) {
                this.f38629b = new IdentityHashMap<>(i11);
            }
            return this.f38629b;
        }

        public a a() {
            if (this.f38629b != null) {
                for (Map.Entry entry : this.f38628a.f38627a.entrySet()) {
                    if (!this.f38629b.containsKey(entry.getKey())) {
                        this.f38629b.put((c) entry.getKey(), entry.getValue());
                    }
                }
                this.f38628a = new a(this.f38629b);
                this.f38629b = null;
            }
            return this.f38628a;
        }

        public <T> b c(c<T> cVar) {
            if (this.f38628a.f38627a.containsKey(cVar)) {
                IdentityHashMap identityHashMap = new IdentityHashMap(this.f38628a.f38627a);
                identityHashMap.remove(cVar);
                this.f38628a = new a(identityHashMap);
            }
            IdentityHashMap<c<?>, Object> identityHashMap2 = this.f38629b;
            if (identityHashMap2 != null) {
                identityHashMap2.remove(cVar);
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <T> b d(c<T> cVar, T t11) {
            b(1).put(cVar, t11);
            return this;
        }

        private b(a aVar) {
            this.f38628a = aVar;
        }
    }

    /* JADX INFO: compiled from: Attributes.java */
    public static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38630a;

        private c(String str) {
            this.f38630a = str;
        }

        public static <T> c<T> a(String str) {
            return new c<>(str);
        }

        public String toString() {
            return this.f38630a;
        }
    }

    static {
        IdentityHashMap<c<?>, Object> identityHashMap = new IdentityHashMap<>();
        f38625b = identityHashMap;
        f38626c = new a(identityHashMap);
    }

    public static b c() {
        return new b();
    }

    public <T> T b(c<T> cVar) {
        return (T) this.f38627a.get(cVar);
    }

    public b d() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f38627a.size() != aVar.f38627a.size()) {
            return false;
        }
        for (Map.Entry<c<?>, Object> entry : this.f38627a.entrySet()) {
            if (!aVar.f38627a.containsKey(entry.getKey()) || !ct.k.a(entry.getValue(), aVar.f38627a.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iB = 0;
        for (Map.Entry<c<?>, Object> entry : this.f38627a.entrySet()) {
            iB += ct.k.b(entry.getKey(), entry.getValue());
        }
        return iB;
    }

    public String toString() {
        return this.f38627a.toString();
    }

    private a(IdentityHashMap<c<?>, Object> identityHashMap) {
        this.f38627a = identityHashMap;
    }
}
