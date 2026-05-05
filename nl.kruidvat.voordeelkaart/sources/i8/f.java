package i8;

import androidx.glance.appwidget.protobuf.q0;
import androidx.glance.appwidget.protobuf.w;
import androidx.glance.appwidget.protobuf.x0;

/* JADX INFO: compiled from: LayoutProto.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends w<f, a> implements q0 {
    private static final f DEFAULT_INSTANCE;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int LAYOUT_INDEX_FIELD_NUMBER = 2;
    private static volatile x0<f> PARSER;
    private int bitField0_;
    private int layoutIndex_;
    private g layout_;

    /* JADX INFO: compiled from: LayoutProto.java */
    public static final class a extends w.a<f, a> implements q0 {
        /* synthetic */ a(i8.a aVar) {
            this();
        }

        public a u(g gVar) {
            m();
            ((f) this.f7527b).R(gVar);
            return this;
        }

        public a v(int i11) {
            m();
            ((f) this.f7527b).S(i11);
            return this;
        }

        private a() {
            super(f.DEFAULT_INSTANCE);
        }
    }

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        w.I(f.class, fVar);
    }

    private f() {
    }

    public static a Q() {
        return DEFAULT_INSTANCE.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(g gVar) {
        gVar.getClass();
        this.layout_ = gVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(int i11) {
        this.layoutIndex_ = i11;
    }

    public g O() {
        g gVar = this.layout_;
        return gVar == null ? g.Z() : gVar;
    }

    public int P() {
        return this.layoutIndex_;
    }

    @Override // androidx.glance.appwidget.protobuf.w
    protected final Object r(w.f fVar, Object obj, Object obj2) {
        x0 bVar;
        i8.a aVar = null;
        switch (i8.a.f37162a[fVar.ordinal()]) {
            case 1:
                return new f();
            case 2:
                return new a(aVar);
            case 3:
                return w.E(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"bitField0_", "layout_", "layoutIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                x0<f> x0Var = PARSER;
                if (x0Var != null) {
                    return x0Var;
                }
                synchronized (f.class) {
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
