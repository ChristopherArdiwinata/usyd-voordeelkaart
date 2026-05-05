package pp;

import pp.o;

/* JADX INFO: compiled from: AutoValue_SendRequest.java */
/* JADX INFO: loaded from: classes4.dex */
final class c extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f61820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f61821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final np.d<?> f61822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final np.h<?, byte[]> f61823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final np.c f61824e;

    /* JADX INFO: compiled from: AutoValue_SendRequest.java */
    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p f61825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f61826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private np.d<?> f61827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private np.h<?, byte[]> f61828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private np.c f61829e;

        b() {
        }

        @Override // pp.o.a
        public o a() {
            String str = "";
            if (this.f61825a == null) {
                str = " transportContext";
            }
            if (this.f61826b == null) {
                str = str + " transportName";
            }
            if (this.f61827c == null) {
                str = str + " event";
            }
            if (this.f61828d == null) {
                str = str + " transformer";
            }
            if (this.f61829e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f61825a, this.f61826b, this.f61827c, this.f61828d, this.f61829e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // pp.o.a
        o.a b(np.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f61829e = cVar;
            return this;
        }

        @Override // pp.o.a
        o.a c(np.d<?> dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f61827c = dVar;
            return this;
        }

        @Override // pp.o.a
        o.a d(np.h<?, byte[]> hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f61828d = hVar;
            return this;
        }

        @Override // pp.o.a
        public o.a e(p pVar) {
            if (pVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f61825a = pVar;
            return this;
        }

        @Override // pp.o.a
        public o.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f61826b = str;
            return this;
        }
    }

    @Override // pp.o
    public np.c b() {
        return this.f61824e;
    }

    @Override // pp.o
    np.d<?> c() {
        return this.f61822c;
    }

    @Override // pp.o
    np.h<?, byte[]> e() {
        return this.f61823d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f61820a.equals(oVar.f()) && this.f61821b.equals(oVar.g()) && this.f61822c.equals(oVar.c()) && this.f61823d.equals(oVar.e()) && this.f61824e.equals(oVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // pp.o
    public p f() {
        return this.f61820a;
    }

    @Override // pp.o
    public String g() {
        return this.f61821b;
    }

    public int hashCode() {
        return ((((((((this.f61820a.hashCode() ^ 1000003) * 1000003) ^ this.f61821b.hashCode()) * 1000003) ^ this.f61822c.hashCode()) * 1000003) ^ this.f61823d.hashCode()) * 1000003) ^ this.f61824e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f61820a + ", transportName=" + this.f61821b + ", event=" + this.f61822c + ", transformer=" + this.f61823d + ", encoding=" + this.f61824e + "}";
    }

    private c(p pVar, String str, np.d<?> dVar, np.h<?, byte[]> hVar, np.c cVar) {
        this.f61820a = pVar;
        this.f61821b = str;
        this.f61822c = dVar;
        this.f61823d = hVar;
        this.f61824e = cVar;
    }
}
