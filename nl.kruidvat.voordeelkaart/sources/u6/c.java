package u6;

import t6.g;

/* JADX INFO: compiled from: BarrierReference.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends t6.e {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private g.c f75261q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f75262r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private w6.a f75263s0;

    /* JADX INFO: compiled from: BarrierReference.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f75264a;

        static {
            int[] iArr = new int[g.c.values().length];
            f75264a = iArr;
            try {
                iArr[g.c.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75264a[g.c.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f75264a[g.c.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f75264a[g.c.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f75264a[g.c.TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f75264a[g.c.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public c(t6.g gVar) {
        super(gVar, g.d.BARRIER);
    }

    @Override // t6.a
    public t6.a J(int i11) {
        this.f75262r0 = i11;
        return this;
    }

    @Override // t6.a
    public t6.a K(Object obj) {
        J(this.f71252m0.e(obj));
        return this;
    }

    @Override // t6.e, t6.a, t6.f
    public void apply() {
        u0();
        int i11 = a.f75264a[this.f75261q0.ordinal()];
        int i12 = 3;
        if (i11 == 3 || i11 == 4) {
            i12 = 1;
        } else if (i11 == 5) {
            i12 = 2;
        } else if (i11 != 6) {
            i12 = 0;
        }
        this.f75263s0.H1(i12);
        this.f75263s0.I1(this.f75262r0);
    }

    @Override // t6.e
    public w6.j u0() {
        if (this.f75263s0 == null) {
            this.f75263s0 = new w6.a();
        }
        return this.f75263s0;
    }

    public void w0(g.c cVar) {
        this.f75261q0 = cVar;
    }
}
