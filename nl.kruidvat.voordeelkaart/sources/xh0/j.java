package xh0;

import xh0.o;

/* JADX INFO: loaded from: classes6.dex */
final class j extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f87492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f87493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f87494g;

    private j(b bVar) {
        super(bVar);
        this.f87492e = bVar.f87495e;
        this.f87493f = bVar.f87496f;
        this.f87494g = bVar.f87497g;
    }

    @Override // xh0.o
    protected byte[] d() {
        byte[] bArrD = super.d();
        ti0.g.c(this.f87492e, bArrD, 16);
        ti0.g.c(this.f87493f, bArrD, 20);
        ti0.g.c(this.f87494g, bArrD, 24);
        return bArrD;
    }

    protected int e() {
        return this.f87493f;
    }

    protected int f() {
        return this.f87494g;
    }

    protected int g() {
        return this.f87492e;
    }

    protected static class b extends o.a<b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f87495e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f87496f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f87497g;

        protected b() {
            super(0);
            this.f87495e = 0;
            this.f87496f = 0;
            this.f87497g = 0;
        }

        protected o l() {
            return new j(this);
        }

        protected b n(int i11) {
            this.f87496f = i11;
            return this;
        }

        protected b o(int i11) {
            this.f87497g = i11;
            return this;
        }

        protected b p(int i11) {
            this.f87495e = i11;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // xh0.o.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public b e() {
            return this;
        }
    }
}
