package qw;

import com.google.protobuf.b0;
import com.google.protobuf.e1;
import com.google.protobuf.n0;
import com.google.protobuf.o0;
import com.google.protobuf.v0;
import com.google.protobuf.y;
import com.google.protobuf.z1;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TraceMetric.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends y<m, b> implements v0 {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 4;
    public static final int COUNTERS_FIELD_NUMBER = 6;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 8;
    private static final m DEFAULT_INSTANCE;
    public static final int DURATION_US_FIELD_NUMBER = 5;
    public static final int IS_AUTO_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile e1<m> PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 9;
    public static final int SUBTRACES_FIELD_NUMBER = 7;
    private int bitField0_;
    private long clientStartTimeUs_;
    private long durationUs_;
    private boolean isAuto_;
    private o0<String, Long> counters_ = o0.e();
    private o0<String, String> customAttributes_ = o0.e();
    private String name_ = "";
    private b0.i<m> subtraces_ = y.z();
    private b0.i<k> perfSessions_ = y.z();

    /* JADX INFO: compiled from: TraceMetric.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f63831a;

        static {
            int[] iArr = new int[y.f.values().length];
            f63831a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63831a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63831a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63831a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f63831a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f63831a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f63831a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: TraceMetric.java */
    public static final class b extends y.a<m, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B(Iterable<? extends k> iterable) {
            s();
            ((m) this.f20557b).j0(iterable);
            return this;
        }

        public b C(Iterable<? extends m> iterable) {
            s();
            ((m) this.f20557b).k0(iterable);
            return this;
        }

        public b D(k kVar) {
            s();
            ((m) this.f20557b).l0(kVar);
            return this;
        }

        public b E(m mVar) {
            s();
            ((m) this.f20557b).m0(mVar);
            return this;
        }

        public b F(Map<String, Long> map) {
            s();
            ((m) this.f20557b).v0().putAll(map);
            return this;
        }

        public b G(Map<String, String> map) {
            s();
            ((m) this.f20557b).w0().putAll(map);
            return this;
        }

        public b H(String str, long j11) {
            str.getClass();
            s();
            ((m) this.f20557b).v0().put(str, Long.valueOf(j11));
            return this;
        }

        public b J(String str, String str2) {
            str.getClass();
            str2.getClass();
            s();
            ((m) this.f20557b).w0().put(str, str2);
            return this;
        }

        public b K(long j11) {
            s();
            ((m) this.f20557b).G0(j11);
            return this;
        }

        public b L(long j11) {
            s();
            ((m) this.f20557b).H0(j11);
            return this;
        }

        public b M(String str) {
            s();
            ((m) this.f20557b).I0(str);
            return this;
        }

        private b() {
            super(m.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: TraceMetric.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n0<String, Long> f63832a = n0.d(z1.b.STRING, "", z1.b.INT64, 0L);
    }

    /* JADX INFO: compiled from: TraceMetric.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n0<String, String> f63833a;

        static {
            z1.b bVar = z1.b.STRING;
            f63833a = n0.d(bVar, "", bVar, "");
        }
    }

    static {
        m mVar = new m();
        DEFAULT_INSTANCE = mVar;
        y.U(m.class, mVar);
    }

    private m() {
    }

    private o0<String, Long> B0() {
        return this.counters_;
    }

    private o0<String, String> C0() {
        return this.customAttributes_;
    }

    private o0<String, Long> D0() {
        if (!this.counters_.m()) {
            this.counters_ = this.counters_.p();
        }
        return this.counters_;
    }

    private o0<String, String> E0() {
        if (!this.customAttributes_.m()) {
            this.customAttributes_ = this.customAttributes_.p();
        }
        return this.customAttributes_;
    }

    public static b F0() {
        return DEFAULT_INSTANCE.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0(long j11) {
        this.bitField0_ |= 4;
        this.clientStartTimeUs_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0(long j11) {
        this.bitField0_ |= 8;
        this.durationUs_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I0(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(Iterable<? extends k> iterable) {
        o0();
        com.google.protobuf.a.f(iterable, this.perfSessions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(Iterable<? extends m> iterable) {
        p0();
        com.google.protobuf.a.f(iterable, this.subtraces_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(k kVar) {
        kVar.getClass();
        o0();
        this.perfSessions_.add(kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(m mVar) {
        mVar.getClass();
        p0();
        this.subtraces_.add(mVar);
    }

    private void o0() {
        b0.i<k> iVar = this.perfSessions_;
        if (iVar.isModifiable()) {
            return;
        }
        this.perfSessions_ = y.K(iVar);
    }

    private void p0() {
        b0.i<m> iVar = this.subtraces_;
        if (iVar.isModifiable()) {
            return;
        }
        this.subtraces_ = y.K(iVar);
    }

    public static m t0() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Long> v0() {
        return D0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> w0() {
        return E0();
    }

    public boolean A0() {
        return (this.bitField0_ & 4) != 0;
    }

    public boolean n0(String str) {
        str.getClass();
        return C0().containsKey(str);
    }

    public int q0() {
        return B0().size();
    }

    public Map<String, Long> r0() {
        return Collections.unmodifiableMap(B0());
    }

    public Map<String, String> s0() {
        return Collections.unmodifiableMap(C0());
    }

    public long u0() {
        return this.durationUs_;
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f63831a[fVar.ordinal()]) {
            case 1:
                return new m();
            case 2:
                return new b(aVar);
            case 3:
                return y.M(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0002\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u00062\u0007\u001b\b2\t\u001b", new Object[]{"bitField0_", "name_", "isAuto_", "clientStartTimeUs_", "durationUs_", "counters_", c.f63832a, "subtraces_", m.class, "customAttributes_", d.f63833a, "perfSessions_", k.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<m> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (m.class) {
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

    public String x0() {
        return this.name_;
    }

    public List<k> y0() {
        return this.perfSessions_;
    }

    public List<m> z0() {
        return this.subtraces_;
    }
}
