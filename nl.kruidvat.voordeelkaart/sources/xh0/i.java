package xh0;

import xh0.o;

/* JADX INFO: loaded from: classes6.dex */
final class i extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f87486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f87487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f87488g;

    private i(b bVar) {
        super(bVar);
        this.f87486e = bVar.f87489e;
        this.f87487f = bVar.f87490f;
        this.f87488g = bVar.f87491g;
    }

    @Override // xh0.o
    protected byte[] d() {
        byte[] bArrD = super.d();
        ti0.g.c(this.f87486e, bArrD, 16);
        ti0.g.c(this.f87487f, bArrD, 20);
        ti0.g.c(this.f87488g, bArrD, 24);
        return bArrD;
    }

    protected int e() {
        return this.f87486e;
    }

    protected int f() {
        return this.f87487f;
    }

    protected int g() {
        return this.f87488g;
    }

    protected static class b extends o.a<b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f87489e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f87490f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f87491g;

        protected b() {
            super(1);
            this.f87489e = 0;
            this.f87490f = 0;
            this.f87491g = 0;
        }

        protected o l() {
            return new i(this);
        }

        protected b n(int i11) {
            this.f87489e = i11;
            return this;
        }

        protected b o(int i11) {
            this.f87490f = i11;
            return this;
        }

        protected b p(int i11) {
            this.f87491g = i11;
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
