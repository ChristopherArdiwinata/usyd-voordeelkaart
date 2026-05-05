package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.util.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mw.e;
import pw.k;

/* JADX INFO: loaded from: classes4.dex */
public class Trace extends com.google.firebase.perf.application.b implements Parcelable, ow.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<ow.b> f19934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Trace f19935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final GaugeManager f19936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f19937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, com.google.firebase.perf.metrics.a> f19938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, String> f19939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<ow.a> f19940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<Trace> f19941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final k f19942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.firebase.perf.util.a f19943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private l f19944k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private l f19945l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final kw.a f19931m = kw.a.e();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map<String, Trace> f19932n = new ConcurrentHashMap();

    @Keep
    public static final Parcelable.Creator<Trace> CREATOR = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final Parcelable.Creator<Trace> f19933o = new b();

    class a implements Parcelable.Creator<Trace> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Trace createFromParcel(@NonNull Parcel parcel) {
            return new Trace(parcel, false, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Trace[] newArray(int i11) {
            return new Trace[i11];
        }
    }

    class b implements Parcelable.Creator<Trace> {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, true, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Trace[] newArray(int i11) {
            return new Trace[i11];
        }
    }

    /* synthetic */ Trace(Parcel parcel, boolean z11, a aVar) {
        this(parcel, z11);
    }

    @NonNull
    private com.google.firebase.perf.metrics.a C(@NonNull String str) {
        com.google.firebase.perf.metrics.a aVar = this.f19938e.get(str);
        if (aVar != null) {
            return aVar;
        }
        com.google.firebase.perf.metrics.a aVar2 = new com.google.firebase.perf.metrics.a(str);
        this.f19938e.put(str, aVar2);
        return aVar2;
    }

    private void D(l lVar) {
        if (this.f19941h.isEmpty()) {
            return;
        }
        Trace trace = this.f19941h.get(this.f19941h.size() - 1);
        if (trace.f19945l == null) {
            trace.f19945l = lVar;
        }
    }

    private void e(@NonNull String str, @NonNull String str2) {
        if (A()) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Trace '%s' has been stopped", this.f19937d));
        }
        if (!this.f19939f.containsKey(str) && this.f19939f.size() >= 5) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Exceeds max limit of number of attributes - %d", 5));
        }
        e.d(str, str2);
    }

    @NonNull
    public static Trace f(@NonNull String str) {
        return new Trace(str);
    }

    boolean A() {
        return this.f19945l != null;
    }

    @Override // ow.b
    public void a(ow.a aVar) {
        if (aVar == null) {
            f19931m.j("Unable to add new SessionId to the Trace. Continuing without it.");
        } else {
            if (!y() || A()) {
                return;
            }
            this.f19940g.add(aVar);
        }
    }

    @Override // android.os.Parcelable
    @Keep
    public int describeContents() {
        return 0;
    }

    protected void finalize() throws Throwable {
        try {
            if (z()) {
                f19931m.k("Trace '%s' is started but not stopped when it is destructed!", this.f19937d);
                incrementTsnsCount(1);
            }
        } finally {
            super.finalize();
        }
    }

    @NonNull
    Map<String, com.google.firebase.perf.metrics.a> g() {
        return this.f19938e;
    }

    @Keep
    public String getAttribute(@NonNull String str) {
        return this.f19939f.get(str);
    }

    @NonNull
    @Keep
    public Map<String, String> getAttributes() {
        return new HashMap(this.f19939f);
    }

    @Keep
    public long getLongMetric(@NonNull String str) {
        com.google.firebase.perf.metrics.a aVar = str != null ? this.f19938e.get(str.trim()) : null;
        if (aVar == null) {
            return 0L;
        }
        return aVar.a();
    }

    l i() {
        return this.f19945l;
    }

    @Keep
    public void incrementMetric(@NonNull String str, long j11) {
        String strE = e.e(str);
        if (strE != null) {
            f19931m.d("Cannot increment metric '%s'. Metric name is invalid.(%s)", str, strE);
            return;
        }
        if (!y()) {
            f19931m.k("Cannot increment metric '%s' for trace '%s' because it's not started", str, this.f19937d);
        } else {
            if (A()) {
                f19931m.k("Cannot increment metric '%s' for trace '%s' because it's been stopped", str, this.f19937d);
                return;
            }
            com.google.firebase.perf.metrics.a aVarC = C(str.trim());
            aVarC.f(j11);
            f19931m.b("Incrementing metric '%s' to %d on trace '%s'", str, Long.valueOf(aVarC.a()), this.f19937d);
        }
    }

    @NonNull
    public String k() {
        return this.f19937d;
    }

    @Keep
    public void putAttribute(@NonNull String str, @NonNull String str2) {
        boolean z11;
        try {
            str = str.trim();
            str2 = str2.trim();
            e(str, str2);
            f19931m.b("Setting attribute '%s' to '%s' on trace '%s'", str, str2, this.f19937d);
            z11 = true;
        } catch (Exception e11) {
            f19931m.d("Can not set attribute '%s' with value '%s' (%s)", str, str2, e11.getMessage());
            z11 = false;
        }
        if (z11) {
            this.f19939f.put(str, str2);
        }
    }

    @Keep
    public void putMetric(@NonNull String str, long j11) {
        String strE = e.e(str);
        if (strE != null) {
            f19931m.d("Cannot set value for metric '%s'. Metric name is invalid.(%s)", str, strE);
            return;
        }
        if (!y()) {
            f19931m.k("Cannot set value for metric '%s' for trace '%s' because it's not started", str, this.f19937d);
        } else if (A()) {
            f19931m.k("Cannot set value for metric '%s' for trace '%s' because it's been stopped", str, this.f19937d);
        } else {
            C(str.trim()).g(j11);
            f19931m.b("Setting metric '%s' to '%s' on trace '%s'", str, Long.valueOf(j11), this.f19937d);
        }
    }

    @Keep
    public void removeAttribute(@NonNull String str) {
        if (A()) {
            f19931m.c("Can't remove a attribute from a Trace that's stopped.");
        } else {
            this.f19939f.remove(str);
        }
    }

    List<ow.a> s() {
        List<ow.a> listUnmodifiableList;
        synchronized (this.f19940g) {
            try {
                ArrayList arrayList = new ArrayList();
                for (ow.a aVar : this.f19940g) {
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

    @Keep
    public void start() {
        if (!com.google.firebase.perf.config.a.g().K()) {
            f19931m.a("Trace feature is disabled.");
            return;
        }
        String strF = e.f(this.f19937d);
        if (strF != null) {
            f19931m.d("Cannot start trace '%s'. Trace name is invalid.(%s)", this.f19937d, strF);
            return;
        }
        if (this.f19944k != null) {
            f19931m.d("Trace '%s' has already started, should not start again!", this.f19937d);
            return;
        }
        this.f19944k = this.f19943j.a();
        registerForAppState();
        ow.a aVarPerfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f19934a);
        a(aVarPerfSession);
        if (aVarPerfSession.i()) {
            this.f19936c.collectGaugeMetricOnce(aVarPerfSession.g());
        }
    }

    @Keep
    public void stop() {
        if (!y()) {
            f19931m.d("Trace '%s' has not been started so unable to stop!", this.f19937d);
            return;
        }
        if (A()) {
            f19931m.d("Trace '%s' has already stopped, should not stop again!", this.f19937d);
            return;
        }
        SessionManager.getInstance().unregisterForSessionUpdates(this.f19934a);
        unregisterForAppState();
        l lVarA = this.f19943j.a();
        this.f19945l = lVarA;
        if (this.f19935b == null) {
            D(lVarA);
            if (this.f19937d.isEmpty()) {
                f19931m.c("Trace name is empty, no log is sent to server");
                return;
            }
            this.f19942i.x(new com.google.firebase.perf.metrics.b(this).a(), getAppState());
            if (SessionManager.getInstance().perfSession().i()) {
                this.f19936c.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().g());
            }
        }
    }

    l u() {
        return this.f19944k;
    }

    @NonNull
    List<Trace> w() {
        return this.f19941h;
    }

    @Override // android.os.Parcelable
    @Keep
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeParcelable(this.f19935b, 0);
        parcel.writeString(this.f19937d);
        parcel.writeList(this.f19941h);
        parcel.writeMap(this.f19938e);
        parcel.writeParcelable(this.f19944k, 0);
        parcel.writeParcelable(this.f19945l, 0);
        synchronized (this.f19940g) {
            parcel.writeList(this.f19940g);
        }
    }

    boolean y() {
        return this.f19944k != null;
    }

    boolean z() {
        return y() && !A();
    }

    private Trace(@NonNull String str) {
        this(str, k.k(), new com.google.firebase.perf.util.a(), com.google.firebase.perf.application.a.b(), GaugeManager.getInstance());
    }

    public Trace(@NonNull String str, @NonNull k kVar, @NonNull com.google.firebase.perf.util.a aVar, @NonNull com.google.firebase.perf.application.a aVar2) {
        this(str, kVar, aVar, aVar2, GaugeManager.getInstance());
    }

    public Trace(@NonNull String str, @NonNull k kVar, @NonNull com.google.firebase.perf.util.a aVar, @NonNull com.google.firebase.perf.application.a aVar2, @NonNull GaugeManager gaugeManager) {
        super(aVar2);
        this.f19934a = new WeakReference<>(this);
        this.f19935b = null;
        this.f19937d = str.trim();
        this.f19941h = new ArrayList();
        this.f19938e = new ConcurrentHashMap();
        this.f19939f = new ConcurrentHashMap();
        this.f19943j = aVar;
        this.f19942i = kVar;
        this.f19940g = Collections.synchronizedList(new ArrayList());
        this.f19936c = gaugeManager;
    }

    private Trace(@NonNull Parcel parcel, boolean z11) {
        super(z11 ? null : com.google.firebase.perf.application.a.b());
        this.f19934a = new WeakReference<>(this);
        this.f19935b = (Trace) parcel.readParcelable(Trace.class.getClassLoader());
        this.f19937d = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.f19941h = arrayList;
        parcel.readList(arrayList, Trace.class.getClassLoader());
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f19938e = concurrentHashMap;
        this.f19939f = new ConcurrentHashMap();
        parcel.readMap(concurrentHashMap, com.google.firebase.perf.metrics.a.class.getClassLoader());
        this.f19944k = (l) parcel.readParcelable(l.class.getClassLoader());
        this.f19945l = (l) parcel.readParcelable(l.class.getClassLoader());
        List<ow.a> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        this.f19940g = listSynchronizedList;
        parcel.readList(listSynchronizedList, ow.a.class.getClassLoader());
        if (z11) {
            this.f19942i = null;
            this.f19943j = null;
            this.f19936c = null;
        } else {
            this.f19942i = k.k();
            this.f19943j = new com.google.firebase.perf.util.a();
            this.f19936c = GaugeManager.getInstance();
        }
    }
}
