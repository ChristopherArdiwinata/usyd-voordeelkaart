package i8;

import androidx.glance.appwidget.protobuf.q0;
import androidx.glance.appwidget.protobuf.w;
import androidx.glance.appwidget.protobuf.x0;
import androidx.glance.appwidget.protobuf.y;
import i8.f;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: LayoutProto.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends w<e, a> implements q0 {
    private static final e DEFAULT_INSTANCE;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int NEXT_INDEX_FIELD_NUMBER = 2;
    private static volatile x0<e> PARSER;
    private y.f<f> layout_ = w.s();
    private int nextIndex_;

    /* JADX INFO: compiled from: LayoutProto.java */
    public static final class a extends w.a<e, a> implements q0 {
        /* synthetic */ a(i8.a aVar) {
            this();
        }

        public a u(f.a aVar) {
            m();
            ((e) this.f7527b).P(aVar.build());
            return this;
        }

        public a v() {
            m();
            ((e) this.f7527b).Q();
            return this;
        }

        public int w() {
            return ((e) this.f7527b).U();
        }

        public a x(int i11) {
            m();
            ((e) this.f7527b).W(i11);
            return this;
        }

        private a() {
            super(e.DEFAULT_INSTANCE);
        }
    }

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        w.I(e.class, eVar);
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(f fVar) {
        fVar.getClass();
        R();
        this.layout_.add(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        this.layout_ = w.s();
    }

    private void R() {
        y.f<f> fVar = this.layout_;
        if (fVar.isModifiable()) {
            return;
        }
        this.layout_ = w.C(fVar);
    }

    public static e S() {
        return DEFAULT_INSTANCE;
    }

    public static e V(InputStream inputStream) throws IOException {
        return (e) w.G(DEFAULT_INSTANCE, inputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(int i11) {
        this.nextIndex_ = i11;
    }

    public List<f> T() {
        return this.layout_;
    }

    public int U() {
        return this.nextIndex_;
    }

    @Override // androidx.glance.appwidget.protobuf.w
    protected final Object r(w.f fVar, Object obj, Object obj2) {
        x0 bVar;
        i8.a aVar = null;
        switch (i8.a.f37162a[fVar.ordinal()]) {
            case 1:
                return new e();
            case 2:
                return new a(aVar);
            case 3:
                return w.E(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0004", new Object[]{"layout_", f.class, "nextIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                x0<e> x0Var = PARSER;
                if (x0Var != null) {
                    return x0Var;
                }
                synchronized (e.class) {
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
