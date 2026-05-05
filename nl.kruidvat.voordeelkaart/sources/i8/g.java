package i8;

import androidx.glance.appwidget.protobuf.q0;
import androidx.glance.appwidget.protobuf.w;
import androidx.glance.appwidget.protobuf.x0;
import androidx.glance.appwidget.protobuf.y;

/* JADX INFO: compiled from: LayoutProto.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends w<g, a> implements q0 {
    public static final int CHILDREN_FIELD_NUMBER = 7;
    private static final g DEFAULT_INSTANCE;
    public static final int HASACTION_FIELD_NUMBER = 9;
    public static final int HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER = 11;
    public static final int HAS_IMAGE_DESCRIPTION_FIELD_NUMBER = 10;
    public static final int HEIGHT_FIELD_NUMBER = 3;
    public static final int HORIZONTAL_ALIGNMENT_FIELD_NUMBER = 4;
    public static final int IDENTITY_FIELD_NUMBER = 8;
    public static final int IMAGE_SCALE_FIELD_NUMBER = 6;
    private static volatile x0<g> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int VERTICAL_ALIGNMENT_FIELD_NUMBER = 5;
    public static final int WIDTH_FIELD_NUMBER = 2;
    private y.f<g> children_ = w.s();
    private boolean hasAction_;
    private boolean hasImageColorFilter_;
    private boolean hasImageDescription_;
    private int height_;
    private int horizontalAlignment_;
    private int identity_;
    private int imageScale_;
    private int type_;
    private int verticalAlignment_;
    private int width_;

    /* JADX INFO: compiled from: LayoutProto.java */
    public static final class a extends w.a<g, a> implements q0 {
        /* synthetic */ a(i8.a aVar) {
            this();
        }

        public a B(i iVar) {
            m();
            ((g) this.f7527b).g0(iVar);
            return this;
        }

        public a C(b bVar) {
            m();
            ((g) this.f7527b).h0(bVar);
            return this;
        }

        public a D(h hVar) {
            m();
            ((g) this.f7527b).i0(hVar);
            return this;
        }

        public a E(j jVar) {
            m();
            ((g) this.f7527b).j0(jVar);
            return this;
        }

        public a F(c cVar) {
            m();
            ((g) this.f7527b).k0(cVar);
            return this;
        }

        public a u(Iterable<? extends g> iterable) {
            m();
            ((g) this.f7527b).X(iterable);
            return this;
        }

        public a v(boolean z11) {
            m();
            ((g) this.f7527b).b0(z11);
            return this;
        }

        public a w(boolean z11) {
            m();
            ((g) this.f7527b).c0(z11);
            return this;
        }

        public a x(boolean z11) {
            m();
            ((g) this.f7527b).d0(z11);
            return this;
        }

        public a y(c cVar) {
            m();
            ((g) this.f7527b).e0(cVar);
            return this;
        }

        public a z(d dVar) {
            m();
            ((g) this.f7527b).f0(dVar);
            return this;
        }

        private a() {
            super(g.DEFAULT_INSTANCE);
        }
    }

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        w.I(g.class, gVar);
    }

    private g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(Iterable<? extends g> iterable) {
        Y();
        androidx.glance.appwidget.protobuf.a.b(iterable, this.children_);
    }

    private void Y() {
        y.f<g> fVar = this.children_;
        if (fVar.isModifiable()) {
            return;
        }
        this.children_ = w.C(fVar);
    }

    public static g Z() {
        return DEFAULT_INSTANCE;
    }

    public static a a0() {
        return DEFAULT_INSTANCE.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(boolean z11) {
        this.hasAction_ = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(boolean z11) {
        this.hasImageColorFilter_ = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(boolean z11) {
        this.hasImageDescription_ = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(c cVar) {
        this.height_ = cVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(d dVar) {
        this.horizontalAlignment_ = dVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(i iVar) {
        this.identity_ = iVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(b bVar) {
        this.imageScale_ = bVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(h hVar) {
        this.type_ = hVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(j jVar) {
        this.verticalAlignment_ = jVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(c cVar) {
        this.width_ = cVar.getNumber();
    }

    @Override // androidx.glance.appwidget.protobuf.w
    protected final Object r(w.f fVar, Object obj, Object obj2) {
        x0 bVar;
        i8.a aVar = null;
        switch (i8.a.f37162a[fVar.ordinal()]) {
            case 1:
                return new g();
            case 2:
                return new a(aVar);
            case 3:
                return w.E(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0000\u0001\u000b\u000b\u0000\u0001\u0000\u0001\f\u0002\f\u0003\f\u0004\f\u0005\f\u0006\f\u0007\u001b\b\f\t\u0007\n\u0007\u000b\u0007", new Object[]{"type_", "width_", "height_", "horizontalAlignment_", "verticalAlignment_", "imageScale_", "children_", g.class, "identity_", "hasAction_", "hasImageDescription_", "hasImageColorFilter_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                x0<g> x0Var = PARSER;
                if (x0Var != null) {
                    return x0Var;
                }
                synchronized (g.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new w.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
