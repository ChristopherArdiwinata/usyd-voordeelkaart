package pp;

import java.util.Arrays;
import pp.p;

/* JADX INFO: compiled from: AutoValue_TransportContext.java */
/* JADX INFO: loaded from: classes4.dex */
final class d extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f61830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f61831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final np.f f61832c;

    /* JADX INFO: compiled from: AutoValue_TransportContext.java */
    static final class b extends p.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f61833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f61834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private np.f f61835c;

        b() {
        }

        @Override // pp.p.a
        public p a() {
            String str = "";
            if (this.f61833a == null) {
                str = " backendName";
            }
            if (this.f61835c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new d(this.f61833a, this.f61834b, this.f61835c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // pp.p.a
        public p.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f61833a = str;
            return this;
        }

        @Override // pp.p.a
        public p.a c(byte[] bArr) {
            this.f61834b = bArr;
            return this;
        }

        @Override // pp.p.a
        public p.a d(np.f fVar) {
            if (fVar == null) {
                throw new NullPointerException("Null priority");
            }
            this.f61835c = fVar;
            return this;
        }
    }

    @Override // pp.p
    public String b() {
        return this.f61830a;
    }

    @Override // pp.p
    public byte[] c() {
        return this.f61831b;
    }

    @Override // pp.p
    public np.f d() {
        return this.f61832c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f61830a.equals(pVar.b())) {
                if (Arrays.equals(this.f61831b, pVar instanceof d ? ((d) pVar).f61831b : pVar.c()) && this.f61832c.equals(pVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f61830a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f61831b)) * 1000003) ^ this.f61832c.hashCode();
    }

    private d(String str, byte[] bArr, np.f fVar) {
        this.f61830a = str;
        this.f61831b = bArr;
        this.f61832c = fVar;
    }
}
