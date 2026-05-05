package com.google.firebase.remoteconfig.internal;

/* JADX INFO: compiled from: FirebaseRemoteConfigInfoImpl.java */
/* JADX INFO: loaded from: classes4.dex */
public class v implements sw.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final sw.i f20196c;

    /* JADX INFO: compiled from: FirebaseRemoteConfigInfoImpl.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f20197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f20198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private sw.i f20199c;

        public v a() {
            return new v(this.f20197a, this.f20198b, this.f20199c);
        }

        b b(sw.i iVar) {
            this.f20199c = iVar;
            return this;
        }

        b c(int i11) {
            this.f20198b = i11;
            return this;
        }

        public b d(long j11) {
            this.f20197a = j11;
            return this;
        }

        private b() {
        }
    }

    static b b() {
        return new b();
    }

    @Override // sw.h
    public int a() {
        return this.f20195b;
    }

    private v(long j11, int i11, sw.i iVar) {
        this.f20194a = j11;
        this.f20195b = i11;
        this.f20196c = iVar;
    }
}
