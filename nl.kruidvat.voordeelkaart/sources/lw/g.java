package lw;

import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.util.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import pw.k;
import qw.h;

/* JADX INFO: compiled from: NetworkRequestMetricBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends com.google.firebase.perf.application.b implements ow.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final kw.a f48870i = kw.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ow.a> f48871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GaugeManager f48872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f48873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h.b f48874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WeakReference<ow.b> f48875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f48876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f48877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f48878h;

    private g(k kVar) {
        this(kVar, com.google.firebase.perf.application.a.b(), GaugeManager.getInstance());
    }

    public static g f(k kVar) {
        return new g(kVar);
    }

    private boolean s() {
        return this.f48874d.E();
    }

    private boolean u() {
        return this.f48874d.G();
    }

    private static boolean w(String str) {
        if (str.length() > 128) {
            return false;
        }
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt <= 31 || cCharAt > 127) {
                return false;
            }
        }
        return true;
    }

    public g A() {
        this.f48874d.L(h.e.GENERIC_CLIENT_ERROR);
        return this;
    }

    public g C(long j11) {
        this.f48874d.M(j11);
        return this;
    }

    public g D(long j11) {
        ow.a aVarPerfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f48875e);
        this.f48874d.H(j11);
        a(aVarPerfSession);
        if (aVarPerfSession.i()) {
            this.f48872b.collectGaugeMetricOnce(aVarPerfSession.g());
        }
        return this;
    }

    public g E(String str) {
        if (str == null) {
            this.f48874d.C();
            return this;
        }
        if (w(str)) {
            this.f48874d.N(str);
            return this;
        }
        f48870i.j("The content type of the response is not a valid content-type:" + str);
        return this;
    }

    public g H(long j11) {
        this.f48874d.O(j11);
        return this;
    }

    public g I(long j11) {
        this.f48874d.P(j11);
        return this;
    }

    public g J(long j11) {
        this.f48874d.Q(j11);
        if (SessionManager.getInstance().perfSession().i()) {
            this.f48872b.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().g());
        }
        return this;
    }

    public g K(long j11) {
        this.f48874d.R(j11);
        return this;
    }

    public g L(String str) {
        if (str != null) {
            this.f48874d.S(o.e(o.d(str), 2000));
        }
        return this;
    }

    public g Q(String str) {
        this.f48876f = str;
        return this;
    }

    @Override // ow.b
    public void a(ow.a aVar) {
        if (aVar == null) {
            f48870i.j("Unable to add new SessionId to the Network Trace. Continuing without it.");
        } else {
            if (!s() || u()) {
                return;
            }
            this.f48871a.add(aVar);
        }
    }

    public h e() {
        SessionManager.getInstance().unregisterForSessionUpdates(this.f48875e);
        unregisterForAppState();
        qw.k[] kVarArrE = ow.a.e(g());
        if (kVarArrE != null) {
            this.f48874d.B(Arrays.asList(kVarArrE));
        }
        h hVarBuild = this.f48874d.build();
        if (!nw.d.c(this.f48876f)) {
            f48870i.a("Dropping network request from a 'User-Agent' that is not allowed");
            return hVarBuild;
        }
        if (this.f48877g) {
            if (this.f48878h) {
                f48870i.a("This metric has already been queued for transmission.  Please create a new HttpMetric for each request/response");
            }
            return hVarBuild;
        }
        this.f48873c.w(hVarBuild, getAppState());
        this.f48877g = true;
        return hVarBuild;
    }

    List<ow.a> g() {
        List<ow.a> listUnmodifiableList;
        synchronized (this.f48871a) {
            try {
                ArrayList arrayList = new ArrayList();
                for (ow.a aVar : this.f48871a) {
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return listUnmodifiableList;
    }

    public long i() {
        return this.f48874d.D();
    }

    public boolean k() {
        return this.f48874d.F();
    }

    public g y(String str) {
        h.d dVar;
        if (str != null) {
            h.d dVar2 = h.d.HTTP_METHOD_UNKNOWN;
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            switch (upperCase) {
                case "OPTIONS":
                    dVar = h.d.OPTIONS;
                    break;
                case "GET":
                    dVar = h.d.GET;
                    break;
                case "PUT":
                    dVar = h.d.PUT;
                    break;
                case "HEAD":
                    dVar = h.d.HEAD;
                    break;
                case "POST":
                    dVar = h.d.POST;
                    break;
                case "PATCH":
                    dVar = h.d.PATCH;
                    break;
                case "TRACE":
                    dVar = h.d.TRACE;
                    break;
                case "CONNECT":
                    dVar = h.d.CONNECT;
                    break;
                case "DELETE":
                    dVar = h.d.DELETE;
                    break;
                default:
                    dVar = h.d.HTTP_METHOD_UNKNOWN;
                    break;
            }
            this.f48874d.J(dVar);
        }
        return this;
    }

    public g z(int i11) {
        this.f48874d.K(i11);
        return this;
    }

    public g(k kVar, com.google.firebase.perf.application.a aVar, GaugeManager gaugeManager) {
        super(aVar);
        this.f48874d = h.K0();
        this.f48875e = new WeakReference<>(this);
        this.f48873c = kVar;
        this.f48872b = gaugeManager;
        this.f48871a = Collections.synchronizedList(new ArrayList());
        registerForAppState();
    }
}
