package cx;

import com.google.protobuf.b0;
import com.google.protobuf.e1;
import com.google.protobuf.y;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ArrayValue.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.protobuf.y<a, b> implements cx.b {
    private static final a DEFAULT_INSTANCE;
    private static volatile e1<a> PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private b0.i<x> values_ = com.google.protobuf.y.z();

    /* JADX INFO: renamed from: cx.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayValue.java */
    static /* synthetic */ class C0310a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22841a;

        static {
            int[] iArr = new int[y.f.values().length];
            f22841a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22841a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22841a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22841a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22841a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22841a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22841a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: ArrayValue.java */
    public static final class b extends y.a<a, b> implements cx.b {
        /* synthetic */ b(C0310a c0310a) {
            this();
        }

        public b B(Iterable<? extends x> iterable) {
            s();
            ((a) this.f20557b).d0(iterable);
            return this;
        }

        public b C(x xVar) {
            s();
            ((a) this.f20557b).e0(xVar);
            return this;
        }

        public x D(int i11) {
            return ((a) this.f20557b).h0(i11);
        }

        public int E() {
            return ((a) this.f20557b).i0();
        }

        public b F(int i11) {
            s();
            ((a) this.f20557b).k0(i11);
            return this;
        }

        @Override // cx.b
        public List<x> getValuesList() {
            return Collections.unmodifiableList(((a) this.f20557b).getValuesList());
        }

        private b() {
            super(a.DEFAULT_INSTANCE);
        }
    }

    static {
        a aVar = new a();
        DEFAULT_INSTANCE = aVar;
        com.google.protobuf.y.U(a.class, aVar);
    }

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(Iterable<? extends x> iterable) {
        f0();
        com.google.protobuf.a.f(iterable, this.values_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(x xVar) {
        xVar.getClass();
        f0();
        this.values_.add(xVar);
    }

    private void f0() {
        b0.i<x> iVar = this.values_;
        if (iVar.isModifiable()) {
            return;
        }
        this.values_ = com.google.protobuf.y.K(iVar);
    }

    public static a g0() {
        return DEFAULT_INSTANCE;
    }

    public static b j0() {
        return DEFAULT_INSTANCE.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(int i11) {
        f0();
        this.values_.remove(i11);
    }

    @Override // cx.b
    public List<x> getValuesList() {
        return this.values_;
    }

    public x h0(int i11) {
        return this.values_.get(i11);
    }

    public int i0() {
        return this.values_.size();
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        C0310a c0310a = null;
        switch (C0310a.f22841a[fVar.ordinal()]) {
            case 1:
                return new a();
            case 2:
                return new b(c0310a);
            case 3:
                return com.google.protobuf.y.M(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", x.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<a> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (a.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new y.b(DEFAULT_INSTANCE);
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
