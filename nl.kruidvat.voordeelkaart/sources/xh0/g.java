package xh0;

import xh0.o;

/* JADX INFO: loaded from: classes6.dex */
final class g extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f87479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f87480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f87481g;

    private g(b bVar) {
        super(bVar);
        this.f87479e = 0;
        this.f87480f = bVar.f87482e;
        this.f87481g = bVar.f87483f;
    }

    @Override // xh0.o
    protected byte[] d() {
        byte[] bArrD = super.d();
        ti0.g.c(this.f87479e, bArrD, 16);
        ti0.g.c(this.f87480f, bArrD, 20);
        ti0.g.c(this.f87481g, bArrD, 24);
        return bArrD;
    }

    protected int e() {
        return this.f87480f;
    }

    protected int f() {
        return this.f87481g;
    }

    protected static class b extends o.a<b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f87482e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f87483f;

        protected b() {
            super(2);
            this.f87482e = 0;
            this.f87483f = 0;
        }

        protected o k() {
            return new g(this);
        }

        protected b m(int i11) {
            this.f87482e = i11;
            return this;
        }

        protected b n(int i11) {
            this.f87483f = i11;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // xh0.o.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public b e() {
            return this;
        }
    }
}
