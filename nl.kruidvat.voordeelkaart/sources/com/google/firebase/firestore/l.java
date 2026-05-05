package com.google.firebase.firestore;

import androidx.annotation.NonNull;
import com.adyen.checkout.components.core.Address;
import java.util.Objects;

/* JADX INFO: compiled from: FirebaseFirestoreSettings.java */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f19084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f19085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f19086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f19087e;

    /* JADX INFO: compiled from: FirebaseFirestoreSettings.java */
    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private r f19092e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f19093f = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f19088a = "firestore.googleapis.com";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f19089b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f19090c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f19091d = 104857600;

        @NonNull
        public l f() {
            if (this.f19089b || !this.f19088a.equals("firestore.googleapis.com")) {
                return new l(this);
            }
            throw new IllegalStateException("You can't set the 'sslEnabled' setting unless you also set a non-default 'host'.");
        }
    }

    public r a() {
        return this.f19087e;
    }

    @Deprecated
    public long b() {
        r rVar = this.f19087e;
        if (rVar == null) {
            return this.f19086d;
        }
        if (rVar instanceof v) {
            return ((v) rVar).a();
        }
        s sVar = (s) rVar;
        if (sVar.a() instanceof u) {
            return ((u) sVar.a()).a();
        }
        return -1L;
    }

    @NonNull
    public String c() {
        return this.f19083a;
    }

    @Deprecated
    public boolean d() {
        r rVar = this.f19087e;
        return rVar != null ? rVar instanceof v : this.f19085c;
    }

    public boolean e() {
        return this.f19084b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f19084b == lVar.f19084b && this.f19085c == lVar.f19085c && this.f19086d == lVar.f19086d && this.f19083a.equals(lVar.f19083a)) {
            return Objects.equals(this.f19087e, lVar.f19087e);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((this.f19083a.hashCode() * 31) + (this.f19084b ? 1 : 0)) * 31) + (this.f19085c ? 1 : 0)) * 31;
        long j11 = this.f19086d;
        int i11 = (iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        r rVar = this.f19087e;
        return i11 + (rVar != null ? rVar.hashCode() : 0);
    }

    @NonNull
    public String toString() {
        if (("FirebaseFirestoreSettings{host=" + this.f19083a + ", sslEnabled=" + this.f19084b + ", persistenceEnabled=" + this.f19085c + ", cacheSizeBytes=" + this.f19086d + ", cacheSettings=" + this.f19087e) == null) {
            return Address.ADDRESS_NULL_PLACEHOLDER;
        }
        return this.f19087e.toString() + "}";
    }

    private l(b bVar) {
        this.f19083a = bVar.f19088a;
        this.f19084b = bVar.f19089b;
        this.f19085c = bVar.f19090c;
        this.f19086d = bVar.f19091d;
        this.f19087e = bVar.f19092e;
    }
}
