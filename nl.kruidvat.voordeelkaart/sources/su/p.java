package su;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.adjust.sdk.Constants;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Thread;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import su.b0;
import uu.EventMetadata;
import vu.f0;
import vu.g0;

/* JADX INFO: compiled from: CrashlyticsController.java */
/* JADX INFO: loaded from: classes4.dex */
class p {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final FilenameFilter f69527t = new FilenameFilter() { // from class: su.o
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".ae");
        }
    };

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Charset f69528u = Charset.forName(Constants.ENCODING);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f69529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f69530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y f69531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final uu.o f69532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final tu.i f69533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i0 f69534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final yu.g f69535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final su.a f69536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final uu.f f69537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final pu.a f69538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final qu.a f69539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final m f69540l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final r0 f69541m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b0 f69542n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private av.j f69543o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final sr.k<Boolean> f69544p = new sr.k<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final sr.k<Boolean> f69545q = new sr.k<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final sr.k<Void> f69546r = new sr.k<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final AtomicBoolean f69547s = new AtomicBoolean(false);

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class a implements b0.a {
        a() {
        }

        @Override // su.b0.a
        public void a(@NonNull av.j jVar, @NonNull Thread thread, @NonNull Throwable th2) throws Throwable {
            p.this.G(jVar, thread, th2);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class b implements Callable<sr.j<Void>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f69549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Throwable f69550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Thread f69551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ av.j f69552d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f69553e;

        /* JADX INFO: compiled from: CrashlyticsController.java */
        class a implements sr.i<av.d, Void> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f69555a;

            a(String str) {
                this.f69555a = str;
            }

            @Override // sr.i
            @NonNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public sr.j<Void> a(av.d dVar) throws Exception {
                if (dVar != null) {
                    return sr.m.h(p.this.L(), p.this.f69541m.z(p.this.f69533e.common, b.this.f69553e ? this.f69555a : null));
                }
                pu.g.f().k("Received null app settings, cannot send reports at crash time.");
                return sr.m.f(null);
            }
        }

        b(long j11, Throwable th2, Thread thread, av.j jVar, boolean z11) {
            this.f69549a = j11;
            this.f69550b = th2;
            this.f69551c = thread;
            this.f69552d = jVar;
            this.f69553e = z11;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public sr.j<Void> call() throws Exception {
            long jE = p.E(this.f69549a);
            String strA = p.this.A();
            if (strA == null) {
                pu.g.f().d("Tried to write a fatal exception while no session was open.");
                return sr.m.f(null);
            }
            p.this.f69531c.a();
            p.this.f69541m.u(this.f69550b, this.f69551c, strA, jE);
            p.this.v(this.f69549a);
            p.this.s(this.f69552d);
            p.this.u(new h().c(), Boolean.valueOf(this.f69553e));
            return !p.this.f69530b.d() ? sr.m.f(null) : this.f69552d.a().q(p.this.f69533e.common, new a(strA));
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class c implements sr.i<Void, Boolean> {
        c() {
        }

        @Override // sr.i
        @NonNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public sr.j<Boolean> a(Void r12) throws Exception {
            return sr.m.f(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class d implements sr.i<Boolean, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ sr.j f69558a;

        /* JADX INFO: compiled from: CrashlyticsController.java */
        class a implements sr.i<av.d, Void> {
            a() {
            }

            @Override // sr.i
            @NonNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public sr.j<Void> a(av.d dVar) throws Exception {
                if (dVar == null) {
                    pu.g.f().k("Received null app settings at app startup. Cannot send cached reports");
                    return sr.m.f(null);
                }
                p.this.L();
                p.this.f69541m.y(p.this.f69533e.common);
                p.this.f69546r.e(null);
                return sr.m.f(null);
            }
        }

        d(sr.j jVar) {
            this.f69558a = jVar;
        }

        @Override // sr.i
        @NonNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public sr.j<Void> a(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                pu.g.f().b("Sending cached crash reports...");
                p.this.f69530b.c(bool.booleanValue());
                return this.f69558a.q(p.this.f69533e.common, new a());
            }
            pu.g.f().i("Deleting cached crash reports...");
            p.q(p.this.J());
            p.this.f69541m.x();
            p.this.f69546r.e(null);
            return sr.m.f(null);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class e implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f69561a;

        e(long j11) {
            this.f69561a = j11;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong("timestamp", this.f69561a);
            p.this.f69539k.a("_ae", bundle);
            return null;
        }
    }

    p(Context context, i0 i0Var, d0 d0Var, yu.g gVar, y yVar, su.a aVar, uu.o oVar, uu.f fVar, r0 r0Var, pu.a aVar2, qu.a aVar3, m mVar, tu.i iVar) {
        this.f69529a = context;
        this.f69534f = i0Var;
        this.f69530b = d0Var;
        this.f69535g = gVar;
        this.f69531c = yVar;
        this.f69536h = aVar;
        this.f69532d = oVar;
        this.f69537i = fVar;
        this.f69538j = aVar2;
        this.f69539k = aVar3;
        this.f69540l = mVar;
        this.f69541m = r0Var;
        this.f69533e = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String A() {
        SortedSet<String> sortedSetQ = this.f69541m.q();
        if (sortedSetQ.isEmpty()) {
            return null;
        }
        return sortedSetQ.first();
    }

    private static long B() {
        return E(System.currentTimeMillis());
    }

    @NonNull
    static List<l0> C(pu.h hVar, String str, yu.g gVar, byte[] bArr) {
        File fileQ = gVar.q(str, "user-data");
        File fileQ2 = gVar.q(str, "keys");
        File fileQ3 = gVar.q(str, "rollouts-state");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new g("logs_file", "logs", bArr));
        arrayList.add(new g0("crash_meta_file", "metadata", hVar.d()));
        arrayList.add(new g0("session_meta_file", "session", hVar.g()));
        arrayList.add(new g0("app_meta_file", "app", hVar.e()));
        arrayList.add(new g0("device_meta_file", "device", hVar.a()));
        arrayList.add(new g0("os_meta_file", "os", hVar.f()));
        arrayList.add(N(hVar));
        arrayList.add(new g0("user_meta_file", "user", fileQ));
        arrayList.add(new g0("keys_file", "keys", fileQ2));
        arrayList.add(new g0("rollouts_file", "rollouts", fileQ3));
        return arrayList;
    }

    private InputStream D(String str) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader != null) {
            return classLoader.getResourceAsStream(str);
        }
        pu.g.f().k("Couldn't get Class Loader");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long E(long j11) {
        return j11 / 1000;
    }

    private sr.j<Void> K(long j11) {
        if (z()) {
            pu.g.f().k("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return sr.m.f(null);
        }
        pu.g.f().b("Logging app exception event to Firebase Analytics");
        return sr.m.c(new ScheduledThreadPoolExecutor(1), new e(j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public sr.j<Void> L() {
        ArrayList arrayList = new ArrayList();
        for (File file : J()) {
            try {
                arrayList.add(K(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                pu.g.f().k("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return sr.m.g(arrayList);
    }

    private static boolean M(String str, File file, f0.a aVar) {
        if (file == null || !file.exists()) {
            pu.g.f().k("No minidump data found for session " + str);
        }
        if (aVar == null) {
            pu.g.f().g("No Tombstones data found for session " + str);
        }
        return (file == null || !file.exists()) && aVar == null;
    }

    private static l0 N(pu.h hVar) {
        File fileC = hVar.c();
        return (fileC == null || !fileC.exists()) ? new g("minidump_file", "minidump", new byte[]{0}) : new g0("minidump_file", "minidump", fileC);
    }

    private static byte[] P(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private sr.j<Boolean> T() {
        if (this.f69530b.d()) {
            pu.g.f().b("Automatic data collection is enabled. Allowing upload.");
            this.f69544p.e(Boolean.FALSE);
            return sr.m.f(Boolean.TRUE);
        }
        pu.g.f().b("Automatic data collection is disabled.");
        pu.g.f().i("Notifying that unsent reports are available.");
        this.f69544p.e(Boolean.TRUE);
        sr.j<TContinuationResult> jVarR = this.f69530b.j().r(new c());
        pu.g.f().b("Waiting for send/deleteUnsentReports to be called.");
        return tu.b.b(jVarR, this.f69545q.a());
    }

    private void U(String str) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 30) {
            pu.g.f().i("ANR feature enabled, but device is API " + i11);
            return;
        }
        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f69529a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.f69541m.w(str, historicalProcessExitReasons, new uu.f(this.f69535g, str), uu.o.j(str, this.f69535g, this.f69533e));
        } else {
            pu.g.f().i("No ApplicationExitInfo available. Session: " + str);
        }
    }

    private static g0.a n(i0 i0Var, su.a aVar) {
        return g0.a.b(i0Var.f(), aVar.f69455f, aVar.f69456g, i0Var.a().c(), e0.b(aVar.f69453d).c(), aVar.f69457h);
    }

    private static g0.b o(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return g0.b.c(i.k(), Build.MODEL, Runtime.getRuntime().availableProcessors(), i.b(context), ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize()), i.x(), i.l(), Build.MANUFACTURER, Build.PRODUCT);
    }

    private static g0.c p() {
        return g0.c.a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, i.y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void t(boolean z11, av.j jVar, boolean z12) {
        String str;
        tu.i.c();
        ArrayList arrayList = new ArrayList(this.f69541m.q());
        if (arrayList.size() <= z11) {
            pu.g.f().i("No open sessions to be closed.");
            return;
        }
        String str2 = (String) arrayList.get(z11 ? 1 : 0);
        if (z12 && jVar.b().f9269b.f9277b) {
            U(str2);
        } else {
            pu.g.f().i("ANR feature disabled.");
        }
        if (z12 && this.f69538j.d(str2)) {
            x(str2);
        }
        if (z11 != 0) {
            str = (String) arrayList.get(0);
        } else {
            this.f69540l.e(null);
            str = null;
        }
        this.f69541m.m(B(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(String str, Boolean bool) {
        long jB = B();
        pu.g.f().b("Opening a new session with ID " + str);
        this.f69538j.c(str, String.format(Locale.US, "Crashlytics Android SDK/%s", x.l()), jB, vu.g0.b(n(this.f69534f, this.f69536h), p(), o(this.f69529a)));
        if (bool.booleanValue() && str != null) {
            this.f69532d.m(str);
        }
        this.f69537i.e(str);
        this.f69540l.e(str);
        this.f69541m.r(str, jB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(long j11) {
        try {
            if (this.f69535g.g(".ae" + j11).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e11) {
            pu.g.f().l("Could not create app exception marker file.", e11);
        }
    }

    private void x(String str) {
        pu.g.f().i("Finalizing native report for session " + str);
        pu.h hVarA = this.f69538j.a(str);
        File fileC = hVarA.c();
        f0.a aVarB = hVarA.b();
        if (M(str, fileC, aVarB)) {
            pu.g.f().k("No native core present");
            return;
        }
        long jLastModified = fileC.lastModified();
        uu.f fVar = new uu.f(this.f69535g, str);
        File fileK = this.f69535g.k(str);
        if (!fileK.isDirectory()) {
            pu.g.f().k("Couldn't create directory to store native session files, aborting.");
            return;
        }
        v(jLastModified);
        List<l0> listC = C(hVarA, str, this.f69535g, fVar.b());
        m0.b(fileK, listC);
        pu.g.f().b("CrashlyticsController#finalizePreviousNativeSession");
        this.f69541m.l(str, listC, aVarB);
        fVar.a();
    }

    private static boolean z() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    String F() throws IOException {
        String strR = i.r(this.f69529a);
        if (strR != null) {
            pu.g.f().b("Read version control info from string resource");
            return Base64.encodeToString(strR.getBytes(f69528u), 0);
        }
        InputStream inputStreamD = D("META-INF/version-control-info.textproto");
        if (inputStreamD == null) {
            if (inputStreamD != null) {
                inputStreamD.close();
            }
            pu.g.f().g("No version control information found");
            return null;
        }
        try {
            pu.g.f().b("Read version control info from file");
            String strEncodeToString = Base64.encodeToString(P(inputStreamD), 0);
            inputStreamD.close();
            return strEncodeToString;
        } catch (Throwable th2) {
            try {
                inputStreamD.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    void G(@NonNull av.j jVar, @NonNull Thread thread, @NonNull Throwable th2) throws Throwable {
        H(jVar, thread, th2, false);
    }

    synchronized void H(@NonNull av.j jVar, @NonNull Thread thread, @NonNull Throwable th2, boolean z11) throws Throwable {
        Throwable th3;
        try {
            try {
                pu.g.f().b("Handling uncaught exception \"" + th2 + "\" from thread " + thread.getName());
                if (!z11) {
                    try {
                        xw.a.b();
                    } catch (Throwable th4) {
                        th3 = th4;
                        throw th3;
                    }
                }
                sr.j jVarE = this.f69533e.common.e(new b(System.currentTimeMillis(), th2, thread, jVar, z11));
                if (!z11) {
                    try {
                        u0.b(jVarE);
                    } catch (TimeoutException unused) {
                        pu.g.f().d("Cannot send reports. Timed out while fetching settings.");
                    } catch (Exception e11) {
                        pu.g.f().e("Error handling uncaught exception", e11);
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                th3 = th;
                throw th3;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    boolean I() {
        b0 b0Var = this.f69542n;
        return b0Var != null && b0Var.a();
    }

    List<File> J() {
        return this.f69535g.h(f69527t);
    }

    void O(final String str) {
        this.f69533e.common.d(new Runnable() { // from class: su.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f69519a.u(str, Boolean.FALSE);
            }
        });
    }

    void Q() {
        try {
            String strF = F();
            if (strF != null) {
                R("com.crashlytics.version-control-info", strF);
                pu.g.f().g("Saved version control info");
            }
        } catch (IOException e11) {
            pu.g.f().l("Unable to save version control info", e11);
        }
    }

    void R(String str, String str2) {
        try {
            this.f69532d.l(str, str2);
        } catch (IllegalArgumentException e11) {
            Context context = this.f69529a;
            if (context != null && i.v(context)) {
                throw e11;
            }
            pu.g.f().d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    void S(sr.j<av.d> jVar) {
        if (this.f69541m.p()) {
            pu.g.f().i("Crash reports are available to be sent.");
            T().q(this.f69533e.common, new d(jVar));
        } else {
            pu.g.f().i("No crash reports are available to be sent.");
            this.f69544p.e(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V(@NonNull Thread thread, @NonNull Throwable th2, @NonNull Map<String, String> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (I()) {
            return;
        }
        long jE = E(jCurrentTimeMillis);
        String strA = A();
        if (strA == null) {
            pu.g.f().k("Tried to write a non-fatal exception while no session was open.");
        } else {
            this.f69541m.v(th2, thread, new EventMetadata(strA, jE, map));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W(long j11, String str) {
        if (I()) {
            return;
        }
        this.f69537i.g(j11, str);
    }

    boolean r() {
        tu.i.c();
        if (!this.f69531c.c()) {
            String strA = A();
            return strA != null && this.f69538j.d(strA);
        }
        pu.g.f().i("Found previous crash marker.");
        this.f69531c.d();
        return true;
    }

    void s(av.j jVar) {
        t(false, jVar, false);
    }

    void w(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, av.j jVar) {
        this.f69543o = jVar;
        O(str);
        b0 b0Var = new b0(new a(), jVar, uncaughtExceptionHandler, this.f69538j);
        this.f69542n = b0Var;
        Thread.setDefaultUncaughtExceptionHandler(b0Var);
    }

    boolean y(av.j jVar) {
        tu.i.c();
        if (I()) {
            pu.g.f().k("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        pu.g.f().i("Finalizing previously open sessions.");
        try {
            t(true, jVar, true);
            pu.g.f().i("Closed all previously open sessions.");
            return true;
        } catch (Exception e11) {
            pu.g.f().e("Unable to finalize previously open sessions.", e11);
            return false;
        }
    }
}
