package com.google.firebase.perf.session.gauges;

import android.content.Context;
import androidx.annotation.Keep;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import mu.t;
import qw.g;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class GaugeManager {
    private static final long APPROX_NUMBER_OF_DATA_POINTS_PER_GAUGE_METRIC = 20;
    private static final long INVALID_GAUGE_COLLECTION_FREQUENCY = -1;
    private static final long TIME_TO_WAIT_BEFORE_FLUSHING_GAUGES_QUEUE_MS = 20;
    private qw.d applicationProcessState;
    private final com.google.firebase.perf.config.a configResolver;
    private final t<c> cpuGaugeCollector;
    private ScheduledFuture gaugeManagerDataCollectionJob;
    private final t<ScheduledExecutorService> gaugeManagerExecutor;
    private i gaugeMetadataManager;
    private final t<l> memoryGaugeCollector;
    private String sessionId;
    private final pw.k transportManager;
    private static final kw.a logger = kw.a.e();
    private static final GaugeManager instance = new GaugeManager();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19962a;

        static {
            int[] iArr = new int[qw.d.values().length];
            f19962a = iArr;
            try {
                iArr[qw.d.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19962a[qw.d.FOREGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private GaugeManager() {
        this(new t(new yv.b() { // from class: com.google.firebase.perf.session.gauges.f
            @Override // yv.b
            public final Object get() {
                return Executors.newSingleThreadScheduledExecutor();
            }
        }), pw.k.k(), com.google.firebase.perf.config.a.g(), null, new t(new yv.b() { // from class: com.google.firebase.perf.session.gauges.g
            @Override // yv.b
            public final Object get() {
                return GaugeManager.c();
            }
        }), new t(new yv.b() { // from class: com.google.firebase.perf.session.gauges.h
            @Override // yv.b
            public final Object get() {
                return GaugeManager.b();
            }
        }));
    }

    public static /* synthetic */ l b() {
        return new l();
    }

    public static /* synthetic */ c c() {
        return new c();
    }

    private long getCpuGaugeCollectionFrequencyMs(qw.d dVar) {
        int i11 = a.f19962a[dVar.ordinal()];
        long jZ = i11 != 1 ? i11 != 2 ? -1L : this.configResolver.z() : this.configResolver.y();
        return c.f(jZ) ? INVALID_GAUGE_COLLECTION_FREQUENCY : jZ;
    }

    private qw.f getGaugeMetadata() {
        return qw.f.f0().B(this.gaugeMetadataManager.a()).C(this.gaugeMetadataManager.b()).D(this.gaugeMetadataManager.c()).build();
    }

    public static synchronized GaugeManager getInstance() {
        return instance;
    }

    private long getMemoryGaugeCollectionFrequencyMs(qw.d dVar) {
        int i11 = a.f19962a[dVar.ordinal()];
        long jC = i11 != 1 ? i11 != 2 ? -1L : this.configResolver.C() : this.configResolver.B();
        return l.e(jC) ? INVALID_GAUGE_COLLECTION_FREQUENCY : jC;
    }

    private boolean startCollectingCpuMetrics(long j11, com.google.firebase.perf.util.l lVar) {
        if (j11 == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.a("Invalid Cpu Metrics collection frequency. Did not collect Cpu Metrics.");
            return false;
        }
        this.cpuGaugeCollector.get().i(j11, lVar);
        return true;
    }

    private boolean startCollectingMemoryMetrics(long j11, com.google.firebase.perf.util.l lVar) {
        if (j11 == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.a("Invalid Memory Metrics collection frequency. Did not collect Memory Metrics.");
            return false;
        }
        this.memoryGaugeCollector.get().h(j11, lVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncFlush(String str, qw.d dVar) {
        g.b bVarO0 = qw.g.o0();
        while (!this.cpuGaugeCollector.get().f19969a.isEmpty()) {
            bVarO0.C(this.cpuGaugeCollector.get().f19969a.poll());
        }
        while (!this.memoryGaugeCollector.get().f19992b.isEmpty()) {
            bVarO0.B(this.memoryGaugeCollector.get().f19992b.poll());
        }
        bVarO0.E(str);
        this.transportManager.v(bVarO0.build(), dVar);
    }

    public void collectGaugeMetricOnce(com.google.firebase.perf.util.l lVar) {
        collectGaugeMetricOnce(this.cpuGaugeCollector.get(), this.memoryGaugeCollector.get(), lVar);
    }

    public void initializeGaugeMetadataManager(Context context) {
        this.gaugeMetadataManager = new i(context);
    }

    public boolean logGaugeMetadata(String str, qw.d dVar) {
        if (this.gaugeMetadataManager == null) {
            return false;
        }
        this.transportManager.v(qw.g.o0().E(str).D(getGaugeMetadata()).build(), dVar);
        return true;
    }

    public void startCollectingGauges(ow.a aVar, final qw.d dVar) {
        if (this.sessionId != null) {
            stopCollectingGauges();
        }
        long jStartCollectingGauges = startCollectingGauges(dVar, aVar.g());
        if (jStartCollectingGauges == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.j("Invalid gauge collection frequency. Unable to start collecting Gauges.");
            return;
        }
        final String strU = aVar.u();
        this.sessionId = strU;
        this.applicationProcessState = dVar;
        try {
            long j11 = jStartCollectingGauges * 20;
            this.gaugeManagerDataCollectionJob = this.gaugeManagerExecutor.get().scheduleAtFixedRate(new Runnable() { // from class: com.google.firebase.perf.session.gauges.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19978a.syncFlush(strU, dVar);
                }
            }, j11, j11, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e11) {
            logger.j("Unable to start collecting Gauges: " + e11.getMessage());
        }
    }

    public void stopCollectingGauges() {
        final String str = this.sessionId;
        if (str == null) {
            return;
        }
        final qw.d dVar = this.applicationProcessState;
        this.cpuGaugeCollector.get().j();
        this.memoryGaugeCollector.get().i();
        ScheduledFuture scheduledFuture = this.gaugeManagerDataCollectionJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.gaugeManagerExecutor.get().schedule(new Runnable() { // from class: com.google.firebase.perf.session.gauges.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f19975a.syncFlush(str, dVar);
            }
        }, 20L, TimeUnit.MILLISECONDS);
        this.sessionId = null;
        this.applicationProcessState = qw.d.APPLICATION_PROCESS_STATE_UNKNOWN;
    }

    private static void collectGaugeMetricOnce(c cVar, l lVar, com.google.firebase.perf.util.l lVar2) {
        cVar.c(lVar2);
        lVar.c(lVar2);
    }

    GaugeManager(t<ScheduledExecutorService> tVar, pw.k kVar, com.google.firebase.perf.config.a aVar, i iVar, t<c> tVar2, t<l> tVar3) {
        this.gaugeManagerDataCollectionJob = null;
        this.sessionId = null;
        this.applicationProcessState = qw.d.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.gaugeManagerExecutor = tVar;
        this.transportManager = kVar;
        this.configResolver = aVar;
        this.gaugeMetadataManager = iVar;
        this.cpuGaugeCollector = tVar2;
        this.memoryGaugeCollector = tVar3;
    }

    private long startCollectingGauges(qw.d dVar, com.google.firebase.perf.util.l lVar) {
        long cpuGaugeCollectionFrequencyMs = getCpuGaugeCollectionFrequencyMs(dVar);
        if (!startCollectingCpuMetrics(cpuGaugeCollectionFrequencyMs, lVar)) {
            cpuGaugeCollectionFrequencyMs = -1;
        }
        long memoryGaugeCollectionFrequencyMs = getMemoryGaugeCollectionFrequencyMs(dVar);
        return startCollectingMemoryMetrics(memoryGaugeCollectionFrequencyMs, lVar) ? cpuGaugeCollectionFrequencyMs == INVALID_GAUGE_COLLECTION_FREQUENCY ? memoryGaugeCollectionFrequencyMs : Math.min(cpuGaugeCollectionFrequencyMs, memoryGaugeCollectionFrequencyMs) : cpuGaugeCollectionFrequencyMs;
    }
}
