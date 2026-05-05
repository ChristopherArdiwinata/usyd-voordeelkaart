package cw;

import androidx.annotation.NonNull;
import cw.f;

/* JADX INFO: compiled from: AutoValue_TokenResult.java */
/* JADX INFO: loaded from: classes4.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f22825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.b f22826c;

    /* JADX INFO: renamed from: cw.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_TokenResult.java */
    static final class C0309b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f22827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f22828b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.b f22829c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte f22830d;

        C0309b() {
        }

        @Override // cw.f.a
        public f a() {
            if (this.f22830d == 1) {
                return new b(this.f22827a, this.f22828b, this.f22829c);
            }
            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
        }

        @Override // cw.f.a
        public f.a b(f.b bVar) {
            this.f22829c = bVar;
            return this;
        }

        @Override // cw.f.a
        public f.a c(String str) {
            this.f22827a = str;
            return this;
        }

        @Override // cw.f.a
        public f.a d(long j11) {
            this.f22828b = j11;
            this.f22830d = (byte) (this.f22830d | 1);
            return this;
        }
    }

    @Override // cw.f
    public f.b b() {
        return this.f22826c;
    }

    @Override // cw.f
    public String c() {
        return this.f22824a;
    }

    @Override // cw.f
    @NonNull
    public long d() {
        return this.f22825b;
    }

    public boolean equals(Object obj) {
        f.b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            String str = this.f22824a;
            if (str != null ? str.equals(fVar.c()) : fVar.c() == null) {
                if (this.f22825b == fVar.d() && ((bVar = this.f22826c) != null ? bVar.equals(fVar.b()) : fVar.b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f22824a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j11 = this.f22825b;
        int i11 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        f.b bVar = this.f22826c;
        return i11 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f22824a + ", tokenExpirationTimestamp=" + this.f22825b + ", responseCode=" + this.f22826c + "}";
    }

    private b(String str, long j11, f.b bVar) {
        this.f22824a = str;
        this.f22825b = j11;
        this.f22826c = bVar;
    }
}
