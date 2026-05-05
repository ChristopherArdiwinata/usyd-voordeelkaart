package qw;

import com.google.protobuf.e1;
import com.google.protobuf.y;
import qw.c;

/* JADX INFO: compiled from: PerfMetric.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends y<i, b> implements j {
    public static final int APPLICATION_INFO_FIELD_NUMBER = 1;
    private static final i DEFAULT_INSTANCE;
    public static final int GAUGE_METRIC_FIELD_NUMBER = 4;
    public static final int NETWORK_REQUEST_METRIC_FIELD_NUMBER = 3;
    private static volatile e1<i> PARSER = null;
    public static final int TRACE_METRIC_FIELD_NUMBER = 2;
    public static final int TRANSPORT_INFO_FIELD_NUMBER = 5;
    private c applicationInfo_;
    private int bitField0_;
    private g gaugeMetric_;
    private h networkRequestMetric_;
    private m traceMetric_;
    private n transportInfo_;

    /* JADX INFO: compiled from: PerfMetric.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f63828a;

        static {
            int[] iArr = new int[y.f.values().length];
            f63828a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63828a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63828a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63828a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f63828a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f63828a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f63828a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: PerfMetric.java */
    public static final class b extends y.a<i, b> implements j {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B(c.b bVar) {
            s();
            ((i) this.f20557b).h0(bVar.build());
            return this;
        }

        public b C(g gVar) {
            s();
            ((i) this.f20557b).i0(gVar);
            return this;
        }

        public b D(h hVar) {
            s();
            ((i) this.f20557b).j0(hVar);
            return this;
        }

        public b E(m mVar) {
            s();
            ((i) this.f20557b).k0(mVar);
            return this;
        }

        @Override // qw.j
        public boolean a() {
            return ((i) this.f20557b).a();
        }

        @Override // qw.j
        public boolean b() {
            return ((i) this.f20557b).b();
        }

        @Override // qw.j
        public h c() {
            return ((i) this.f20557b).c();
        }

        @Override // qw.j
        public boolean e() {
            return ((i) this.f20557b).e();
        }

        @Override // qw.j
        public m i() {
            return ((i) this.f20557b).i();
        }

        @Override // qw.j
        public g j() {
            return ((i) this.f20557b).j();
        }

        private b() {
            super(i.DEFAULT_INSTANCE);
        }
    }

    static {
        i iVar = new i();
        DEFAULT_INSTANCE = iVar;
        y.U(i.class, iVar);
    }

    private i() {
    }

    public static b g0() {
        return DEFAULT_INSTANCE.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(c cVar) {
        cVar.getClass();
        this.applicationInfo_ = cVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(g gVar) {
        gVar.getClass();
        this.gaugeMetric_ = gVar;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(h hVar) {
        hVar.getClass();
        this.networkRequestMetric_ = hVar;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(m mVar) {
        mVar.getClass();
        this.traceMetric_ = mVar;
        this.bitField0_ |= 2;
    }

    @Override // qw.j
    public boolean a() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // qw.j
    public boolean b() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // qw.j
    public h c() {
        h hVar = this.networkRequestMetric_;
        return hVar == null ? h.r0() : hVar;
    }

    @Override // qw.j
    public boolean e() {
        return (this.bitField0_ & 2) != 0;
    }

    public c e0() {
        c cVar = this.applicationInfo_;
        return cVar == null ? c.g0() : cVar;
    }

    public boolean f0() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // qw.j
    public m i() {
        m mVar = this.traceMetric_;
        return mVar == null ? m.t0() : mVar;
    }

    @Override // qw.j
    public g j() {
        g gVar = this.gaugeMetric_;
        return gVar == null ? g.k0() : gVar;
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f63828a[fVar.ordinal()]) {
            case 1:
                return new i();
            case 2:
                return new b(aVar);
            case 3:
                return y.M(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"bitField0_", "applicationInfo_", "traceMetric_", "networkRequestMetric_", "gaugeMetric_", "transportInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<i> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (i.class) {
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
