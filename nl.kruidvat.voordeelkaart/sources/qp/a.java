package qp;

import java.util.Arrays;
import qp.f;

/* JADX INFO: compiled from: AutoValue_BackendRequest.java */
/* JADX INFO: loaded from: classes4.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable<pp.i> f63565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f63566b;

    /* JADX INFO: compiled from: AutoValue_BackendRequest.java */
    static final class b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable<pp.i> f63567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f63568b;

        b() {
        }

        @Override // qp.f.a
        public f a() {
            String str = "";
            if (this.f63567a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.f63567a, this.f63568b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // qp.f.a
        public f.a b(Iterable<pp.i> iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f63567a = iterable;
            return this;
        }

        @Override // qp.f.a
        public f.a c(byte[] bArr) {
            this.f63568b = bArr;
            return this;
        }
    }

    @Override // qp.f
    public Iterable<pp.i> b() {
        return this.f63565a;
    }

    @Override // qp.f
    public byte[] c() {
        return this.f63566b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f63565a.equals(fVar.b())) {
                if (Arrays.equals(this.f63566b, fVar instanceof a ? ((a) fVar).f63566b : fVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f63565a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f63566b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f63565a + ", extras=" + Arrays.toString(this.f63566b) + "}";
    }

    private a(Iterable<pp.i> iterable, byte[] bArr) {
        this.f63565a = iterable;
        this.f63566b = bArr;
    }
}
