package qw;

import com.google.protobuf.b0;
import com.google.protobuf.e1;
import com.google.protobuf.n0;
import com.google.protobuf.o0;
import com.google.protobuf.v0;
import com.google.protobuf.y;
import com.google.protobuf.z1;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;

/* JADX INFO: compiled from: NetworkRequestMetric.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends y<h, b> implements v0 {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 7;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 12;
    private static final h DEFAULT_INSTANCE;
    public static final int HTTP_METHOD_FIELD_NUMBER = 2;
    public static final int HTTP_RESPONSE_CODE_FIELD_NUMBER = 5;
    public static final int NETWORK_CLIENT_ERROR_REASON_FIELD_NUMBER = 11;
    private static volatile e1<h> PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 13;
    public static final int REQUEST_PAYLOAD_BYTES_FIELD_NUMBER = 3;
    public static final int RESPONSE_CONTENT_TYPE_FIELD_NUMBER = 6;
    public static final int RESPONSE_PAYLOAD_BYTES_FIELD_NUMBER = 4;
    public static final int TIME_TO_REQUEST_COMPLETED_US_FIELD_NUMBER = 8;
    public static final int TIME_TO_RESPONSE_COMPLETED_US_FIELD_NUMBER = 10;
    public static final int TIME_TO_RESPONSE_INITIATED_US_FIELD_NUMBER = 9;
    public static final int URL_FIELD_NUMBER = 1;
    private int bitField0_;
    private long clientStartTimeUs_;
    private int httpMethod_;
    private int httpResponseCode_;
    private int networkClientErrorReason_;
    private long requestPayloadBytes_;
    private long responsePayloadBytes_;
    private long timeToRequestCompletedUs_;
    private long timeToResponseCompletedUs_;
    private long timeToResponseInitiatedUs_;
    private o0<String, String> customAttributes_ = o0.e();
    private String url_ = "";
    private String responseContentType_ = "";
    private b0.i<k> perfSessions_ = y.z();

    /* JADX INFO: compiled from: NetworkRequestMetric.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f63824a;

        static {
            int[] iArr = new int[y.f.values().length];
            f63824a = iArr;
            try {
                iArr[y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63824a[y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63824a[y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63824a[y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f63824a[y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f63824a[y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f63824a[y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: NetworkRequestMetric.java */
    public static final class b extends y.a<h, b> implements v0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b B(Iterable<? extends k> iterable) {
            s();
            ((h) this.f20557b).n0(iterable);
            return this;
        }

        public b C() {
            s();
            ((h) this.f20557b).o0();
            return this;
        }

        public long D() {
            return ((h) this.f20557b).A0();
        }

        public boolean E() {
            return ((h) this.f20557b).C0();
        }

        public boolean F() {
            return ((h) this.f20557b).E0();
        }

        public boolean G() {
            return ((h) this.f20557b).I0();
        }

        public b H(long j11) {
            s();
            ((h) this.f20557b).L0(j11);
            return this;
        }

        public b J(d dVar) {
            s();
            ((h) this.f20557b).M0(dVar);
            return this;
        }

        public b K(int i11) {
            s();
            ((h) this.f20557b).N0(i11);
            return this;
        }

        public b L(e eVar) {
            s();
            ((h) this.f20557b).O0(eVar);
            return this;
        }

        public b M(long j11) {
            s();
            ((h) this.f20557b).P0(j11);
            return this;
        }

        public b N(String str) {
            s();
            ((h) this.f20557b).Q0(str);
            return this;
        }

        public b O(long j11) {
            s();
            ((h) this.f20557b).R0(j11);
            return this;
        }

        public b P(long j11) {
            s();
            ((h) this.f20557b).S0(j11);
            return this;
        }

        public b Q(long j11) {
            s();
            ((h) this.f20557b).T0(j11);
            return this;
        }

        public b R(long j11) {
            s();
            ((h) this.f20557b).U0(j11);
            return this;
        }

        public b S(String str) {
            s();
            ((h) this.f20557b).V0(str);
            return this;
        }

        private b() {
            super(h.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: NetworkRequestMetric.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n0<String, String> f63825a;

        static {
            z1.b bVar = z1.b.STRING;
            f63825a = n0.d(bVar, "", bVar, "");
        }
    }

    /* JADX INFO: compiled from: NetworkRequestMetric.java */
    public enum d implements b0.c {
        HTTP_METHOD_UNKNOWN(0),
        GET(1),
        PUT(2),
        POST(3),
        DELETE(4),
        HEAD(5),
        PATCH(6),
        OPTIONS(7),
        TRACE(8),
        CONNECT(9);

        public static final int CONNECT_VALUE = 9;
        public static final int DELETE_VALUE = 4;
        public static final int GET_VALUE = 1;
        public static final int HEAD_VALUE = 5;
        public static final int HTTP_METHOD_UNKNOWN_VALUE = 0;
        public static final int OPTIONS_VALUE = 7;
        public static final int PATCH_VALUE = 6;
        public static final int POST_VALUE = 3;
        public static final int PUT_VALUE = 2;
        public static final int TRACE_VALUE = 8;
        private static final b0.d<d> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: NetworkRequestMetric.java */
        class a implements b0.d<d> {
            a() {
            }

            @Override // com.google.protobuf.b0.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d findValueByNumber(int i11) {
                return d.b(i11);
            }
        }

        /* JADX INFO: compiled from: NetworkRequestMetric.java */
        private static final class b implements b0.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final b0.e f63826a = new b();

            private b() {
            }

            @Override // com.google.protobuf.b0.e
            public boolean isInRange(int i11) {
                return d.b(i11) != null;
            }
        }

        d(int i11) {
            this.value = i11;
        }

        public static d b(int i11) {
            switch (i11) {
                case 0:
                    return HTTP_METHOD_UNKNOWN;
                case 1:
                    return GET;
                case 2:
                    return PUT;
                case 3:
                    return POST;
                case 4:
                    return DELETE;
                case 5:
                    return HEAD;
                case 6:
                    return PATCH;
                case 7:
                    return OPTIONS;
                case 8:
                    return TRACE;
                case 9:
                    return CONNECT;
                default:
                    return null;
            }
        }

        public static b0.e c() {
            return b.f63826a;
        }

        @Override // com.google.protobuf.b0.c
        public final int getNumber() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: NetworkRequestMetric.java */
    public enum e implements b0.c {
        NETWORK_CLIENT_ERROR_REASON_UNKNOWN(0),
        GENERIC_CLIENT_ERROR(1);

        public static final int GENERIC_CLIENT_ERROR_VALUE = 1;
        public static final int NETWORK_CLIENT_ERROR_REASON_UNKNOWN_VALUE = 0;
        private static final b0.d<e> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: NetworkRequestMetric.java */
        class a implements b0.d<e> {
            a() {
            }

            @Override // com.google.protobuf.b0.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e findValueByNumber(int i11) {
                return e.b(i11);
            }
        }

        /* JADX INFO: compiled from: NetworkRequestMetric.java */
        private static final class b implements b0.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final b0.e f63827a = new b();

            private b() {
            }

            @Override // com.google.protobuf.b0.e
            public boolean isInRange(int i11) {
                return e.b(i11) != null;
            }
        }

        e(int i11) {
            this.value = i11;
        }

        public static e b(int i11) {
            if (i11 == 0) {
                return NETWORK_CLIENT_ERROR_REASON_UNKNOWN;
            }
            if (i11 != 1) {
                return null;
            }
            return GENERIC_CLIENT_ERROR;
        }

        public static b0.e c() {
            return b.f63827a;
        }

        @Override // com.google.protobuf.b0.c
        public final int getNumber() {
            return this.value;
        }
    }

    static {
        h hVar = new h();
        DEFAULT_INSTANCE = hVar;
        y.U(h.class, hVar);
    }

    private h() {
    }

    public static b K0() {
        return DEFAULT_INSTANCE.t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0(long j11) {
        this.bitField0_ |= 128;
        this.clientStartTimeUs_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0(d dVar) {
        this.httpMethod_ = dVar.getNumber();
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N0(int i11) {
        this.bitField0_ |= 32;
        this.httpResponseCode_ = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O0(e eVar) {
        this.networkClientErrorReason_ = eVar.getNumber();
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0(long j11) {
        this.bitField0_ |= 4;
        this.requestPayloadBytes_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q0(String str) {
        str.getClass();
        this.bitField0_ |= 64;
        this.responseContentType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R0(long j11) {
        this.bitField0_ |= 8;
        this.responsePayloadBytes_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S0(long j11) {
        this.bitField0_ |= 256;
        this.timeToRequestCompletedUs_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T0(long j11) {
        this.bitField0_ |= WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        this.timeToResponseCompletedUs_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U0(long j11) {
        this.bitField0_ |= 512;
        this.timeToResponseInitiatedUs_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.url_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(Iterable<? extends k> iterable) {
        p0();
        com.google.protobuf.a.f(iterable, this.perfSessions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0() {
        this.bitField0_ &= -65;
        this.responseContentType_ = r0().w0();
    }

    private void p0() {
        b0.i<k> iVar = this.perfSessions_;
        if (iVar.isModifiable()) {
            return;
        }
        this.perfSessions_ = y.K(iVar);
    }

    public static h r0() {
        return DEFAULT_INSTANCE;
    }

    public long A0() {
        return this.timeToResponseInitiatedUs_;
    }

    public String B0() {
        return this.url_;
    }

    public boolean C0() {
        return (this.bitField0_ & 128) != 0;
    }

    public boolean D0() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean E0() {
        return (this.bitField0_ & 32) != 0;
    }

    public boolean F0() {
        return (this.bitField0_ & 4) != 0;
    }

    public boolean G0() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean H0() {
        return (this.bitField0_ & 256) != 0;
    }

    public boolean I0() {
        return (this.bitField0_ & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0;
    }

    public boolean J0() {
        return (this.bitField0_ & 512) != 0;
    }

    public long q0() {
        return this.clientStartTimeUs_;
    }

    public d s0() {
        d dVarB = d.b(this.httpMethod_);
        return dVarB == null ? d.HTTP_METHOD_UNKNOWN : dVarB;
    }

    public int t0() {
        return this.httpResponseCode_;
    }

    public List<k> u0() {
        return this.perfSessions_;
    }

    public long v0() {
        return this.requestPayloadBytes_;
    }

    public String w0() {
        return this.responseContentType_;
    }

    @Override // com.google.protobuf.y
    protected final Object x(y.f fVar, Object obj, Object obj2) {
        e1 bVar;
        a aVar = null;
        switch (a.f63824a[fVar.ordinal()]) {
            case 1:
                return new h();
            case 2:
                return new b(aVar);
            case 3:
                return y.M(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\r\r\u0001\u0001\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005င\u0005\u0006ဈ\u0006\u0007ဂ\u0007\bဂ\b\tဂ\t\nဂ\n\u000b᠌\u0004\f2\r\u001b", new Object[]{"bitField0_", "url_", "httpMethod_", d.c(), "requestPayloadBytes_", "responsePayloadBytes_", "httpResponseCode_", "responseContentType_", "clientStartTimeUs_", "timeToRequestCompletedUs_", "timeToResponseInitiatedUs_", "timeToResponseCompletedUs_", "networkClientErrorReason_", e.c(), "customAttributes_", c.f63825a, "perfSessions_", k.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                e1<h> e1Var = PARSER;
                if (e1Var != null) {
                    return e1Var;
                }
                synchronized (h.class) {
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

    public long x0() {
        return this.responsePayloadBytes_;
    }

    public long y0() {
        return this.timeToRequestCompletedUs_;
    }

    public long z0() {
        return this.timeToResponseCompletedUs_;
    }
}
