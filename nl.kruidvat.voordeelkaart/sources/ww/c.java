package ww;

import java.io.IOException;

/* JADX INFO: compiled from: AutoSessionEventEncoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements hv.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hv.a f84734a = new c();

    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    private static final class a implements gv.c<AndroidApplicationInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f84735a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f84736b = gv.b.d("packageName");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f84737c = gv.b.d("versionName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f84738d = gv.b.d("appBuildVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f84739e = gv.b.d("deviceManufacturer");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f84740f = gv.b.d("currentProcessDetails");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f84741g = gv.b.d("appProcessDetails");

        private a() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(AndroidApplicationInfo androidApplicationInfo, gv.d dVar) throws IOException {
            dVar.a(f84736b, androidApplicationInfo.getPackageName());
            dVar.a(f84737c, androidApplicationInfo.getVersionName());
            dVar.a(f84738d, androidApplicationInfo.getAppBuildVersion());
            dVar.a(f84739e, androidApplicationInfo.getDeviceManufacturer());
            dVar.a(f84740f, androidApplicationInfo.getCurrentProcessDetails());
            dVar.a(f84741g, androidApplicationInfo.b());
        }
    }

    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    private static final class b implements gv.c<ApplicationInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f84742a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f84743b = gv.b.d("appId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f84744c = gv.b.d("deviceModel");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f84745d = gv.b.d("sessionSdkVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f84746e = gv.b.d("osVersion");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f84747f = gv.b.d("logEnvironment");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f84748g = gv.b.d("androidAppInfo");

        private b() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ApplicationInfo applicationInfo, gv.d dVar) throws IOException {
            dVar.a(f84743b, applicationInfo.getAppId());
            dVar.a(f84744c, applicationInfo.getDeviceModel());
            dVar.a(f84745d, applicationInfo.getSessionSdkVersion());
            dVar.a(f84746e, applicationInfo.getOsVersion());
            dVar.a(f84747f, applicationInfo.getLogEnvironment());
            dVar.a(f84748g, applicationInfo.getAndroidAppInfo());
        }
    }

    /* JADX INFO: renamed from: ww.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    private static final class C1258c implements gv.c<DataCollectionStatus> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C1258c f84749a = new C1258c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f84750b = gv.b.d("performance");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f84751c = gv.b.d("crashlytics");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f84752d = gv.b.d("sessionSamplingRate");

        private C1258c() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(DataCollectionStatus dataCollectionStatus, gv.d dVar) throws IOException {
            dVar.a(f84750b, dataCollectionStatus.getPerformance());
            dVar.a(f84751c, dataCollectionStatus.getCrashlytics());
            dVar.b(f84752d, dataCollectionStatus.getSessionSamplingRate());
        }
    }

    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    private static final class d implements gv.c<ProcessDetails> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f84753a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f84754b = gv.b.d("processName");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f84755c = gv.b.d("pid");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f84756d = gv.b.d("importance");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f84757e = gv.b.d("defaultProcess");

        private d() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ProcessDetails processDetails, gv.d dVar) throws IOException {
            dVar.a(f84754b, processDetails.getProcessName());
            dVar.d(f84755c, processDetails.getPid());
            dVar.d(f84756d, processDetails.getImportance());
            dVar.e(f84757e, processDetails.getIsDefaultProcess());
        }
    }

    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    private static final class e implements gv.c<SessionEvent> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f84758a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f84759b = gv.b.d("eventType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f84760c = gv.b.d("sessionData");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f84761d = gv.b.d("applicationInfo");

        private e() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(SessionEvent sessionEvent, gv.d dVar) throws IOException {
            dVar.a(f84759b, sessionEvent.getEventType());
            dVar.a(f84760c, sessionEvent.getSessionData());
            dVar.a(f84761d, sessionEvent.getApplicationInfo());
        }
    }

    /* JADX INFO: compiled from: AutoSessionEventEncoder.java */
    private static final class f implements gv.c<SessionInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f84762a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final gv.b f84763b = gv.b.d("sessionId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final gv.b f84764c = gv.b.d("firstSessionId");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.b f84765d = gv.b.d("sessionIndex");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final gv.b f84766e = gv.b.d("eventTimestampUs");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final gv.b f84767f = gv.b.d("dataCollectionStatus");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final gv.b f84768g = gv.b.d("firebaseInstallationId");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final gv.b f84769h = gv.b.d("firebaseAuthenticationToken");

        private f() {
        }

        @Override // gv.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(SessionInfo sessionInfo, gv.d dVar) throws IOException {
            dVar.a(f84763b, sessionInfo.getSessionId());
            dVar.a(f84764c, sessionInfo.getFirstSessionId());
            dVar.d(f84765d, sessionInfo.getSessionIndex());
            dVar.c(f84766e, sessionInfo.getEventTimestampUs());
            dVar.a(f84767f, sessionInfo.getDataCollectionStatus());
            dVar.a(f84768g, sessionInfo.getFirebaseInstallationId());
            dVar.a(f84769h, sessionInfo.getFirebaseAuthenticationToken());
        }
    }

    private c() {
    }

    @Override // hv.a
    public void a(hv.b<?> bVar) {
        bVar.a(SessionEvent.class, e.f84758a);
        bVar.a(SessionInfo.class, f.f84762a);
        bVar.a(DataCollectionStatus.class, C1258c.f84749a);
        bVar.a(ApplicationInfo.class, b.f84742a);
        bVar.a(AndroidApplicationInfo.class, a.f84735a);
        bVar.a(ProcessDetails.class, d.f84753a);
    }
}
