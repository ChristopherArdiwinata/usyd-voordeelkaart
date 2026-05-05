package ih0;

import org.bouncycastle.asn1.t;

/* JADX INFO: loaded from: classes6.dex */
class b {

    static class a implements cg0.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final cg0.j f38431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f38432b;

        a(cg0.j jVar, int i11) {
            this.f38431a = jVar;
            this.f38432b = i11;
        }

        @Override // cg0.j
        public int a(byte[] bArr, int i11) {
            byte[] bArr2 = new byte[this.f38431a.d()];
            this.f38431a.a(bArr2, 0);
            System.arraycopy(bArr2, 0, bArr, i11, this.f38432b);
            return this.f38432b;
        }

        @Override // cg0.j
        public void b(byte b11) {
            this.f38431a.b(b11);
        }

        @Override // cg0.j
        public String c() {
            return this.f38431a.c() + "/" + (this.f38432b * 8);
        }

        @Override // cg0.j
        public int d() {
            return this.f38432b;
        }

        @Override // cg0.j
        public void reset() {
            this.f38431a.reset();
        }

        @Override // cg0.j
        public void update(byte[] bArr, int i11, int i12) {
            this.f38431a.update(bArr, i11, i12);
        }
    }

    private static cg0.j a(t tVar) {
        if (tVar.o(qf0.a.f63120c)) {
            return new eg0.g();
        }
        if (tVar.o(qf0.a.f63154t)) {
            return new eg0.l(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + tVar);
    }

    private static cg0.j b(t tVar, int i11) {
        cg0.j jVarA = a(tVar);
        return (qf0.a.f63154t.o(tVar) || jVarA.d() != i11) ? new a(jVarA, i11) : jVarA;
    }

    static cg0.j c(e eVar) {
        return b(eVar.b(), eVar.d());
    }

    static cg0.j d(n nVar) {
        return b(nVar.b(), nVar.d());
    }
}
