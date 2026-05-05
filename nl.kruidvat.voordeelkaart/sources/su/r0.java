package su;

import android.app.ApplicationExitInfo;
import android.content.Context;
import androidx.annotation.NonNull;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;
import uu.EventMetadata;
import vu.f0;

/* JADX INFO: compiled from: SessionReportingCoordinator.java */
/* JADX INFO: loaded from: classes4.dex */
public class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f69569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yu.e f69570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zu.b f69571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final uu.f f69572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final uu.o f69573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i0 f69574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final tu.i f69575g;

    r0(z zVar, yu.e eVar, zu.b bVar, uu.f fVar, uu.o oVar, i0 i0Var, tu.i iVar) {
        this.f69569a = zVar;
        this.f69570b = eVar;
        this.f69571c = bVar;
        this.f69572d = fVar;
        this.f69573e = oVar;
        this.f69574f = i0Var;
        this.f69575g = iVar;
    }

    public static /* synthetic */ void a(r0 r0Var, f0.e.d dVar, EventMetadata eventMetadata, boolean z11) {
        r0Var.getClass();
        pu.g.f().b("disk worker: log non-fatal event to persistence");
        r0Var.f69570b.w(dVar, eventMetadata.getSessionId(), z11);
    }

    private f0.e.d d(f0.e.d dVar, uu.f fVar, uu.o oVar) {
        return e(dVar, fVar, oVar, Collections.EMPTY_MAP);
    }

    private f0.e.d e(f0.e.d dVar, uu.f fVar, uu.o oVar, Map<String, String> map) {
        f0.e.d.b bVarH = dVar.h();
        String strC = fVar.c();
        if (strC != null) {
            bVarH.d(f0.e.d.AbstractC1222d.a().b(strC).a());
        } else {
            pu.g.f().i("No log data to include with this event.");
        }
        List<f0.c> listO = o(oVar.f(map));
        List<f0.c> listO2 = o(oVar.g());
        if (!listO.isEmpty() || !listO2.isEmpty()) {
            bVarH.b(dVar.b().i().e(listO).g(listO2).a());
        }
        return bVarH.a();
    }

    private f0.e.d f(f0.e.d dVar, Map<String, String> map) {
        return g(e(dVar, this.f69572d, this.f69573e, map), this.f69573e);
    }

    private f0.e.d g(f0.e.d dVar, uu.o oVar) {
        List<f0.e.d.AbstractC1223e> listH = oVar.h();
        if (listH.isEmpty()) {
            return dVar;
        }
        f0.e.d.b bVarH = dVar.h();
        bVarH.e(f0.e.d.f.a().b(listH).a());
        return bVarH.a();
    }

    private static f0.a h(ApplicationExitInfo applicationExitInfo) {
        String strI = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strI = i(traceInputStream);
            }
        } catch (IOException e11) {
            pu.g.f().k("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e11);
        }
        return f0.a.a().c(applicationExitInfo.getImportance()).e(applicationExitInfo.getProcessName()).g(applicationExitInfo.getReason()).i(applicationExitInfo.getTimestamp()).d(applicationExitInfo.getPid()).f(applicationExitInfo.getPss()).h(applicationExitInfo.getRss()).j(strI).a();
    }

    public static String i(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bArr = new byte[8192];
            } finally {
            }
        } catch (Throwable th2) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
        while (true) {
            int i11 = bufferedInputStream.read(bArr);
            if (i11 == -1) {
                String string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                byteArrayOutputStream.close();
                bufferedInputStream.close();
                return string;
            }
            byteArrayOutputStream.write(bArr, 0, i11);
            bufferedInputStream.close();
            throw th2;
        }
    }

    public static r0 j(Context context, i0 i0Var, yu.g gVar, a aVar, uu.f fVar, uu.o oVar, bv.d dVar, av.j jVar, n0 n0Var, m mVar, tu.i iVar) {
        return new r0(new z(context, i0Var, aVar, dVar, jVar), new yu.e(gVar, jVar, mVar), zu.b.b(context, jVar, n0Var), fVar, oVar, i0Var, iVar);
    }

    private a0 k(a0 a0Var) {
        if (a0Var.b().h() != null && a0Var.b().g() != null) {
            return a0Var;
        }
        FirebaseInstallationId firebaseInstallationIdD = this.f69574f.d(true);
        return a0.a(a0Var.b().t(firebaseInstallationIdD.getFid()).s(firebaseInstallationIdD.getAuthToken()), a0Var.d(), a0Var.c());
    }

    private ApplicationExitInfo n(String str, List<ApplicationExitInfo> list) {
        long jQ = this.f69570b.q(str);
        Iterator<ApplicationExitInfo> it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoA = ab.i.a(it.next());
            if (applicationExitInfoA.getTimestamp() < jQ) {
                return null;
            }
            if (applicationExitInfoA.getReason() == 6) {
                return applicationExitInfoA;
            }
        }
        return null;
    }

    @NonNull
    private static List<f0.c> o(@NonNull Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(f0.c.a().b(entry.getKey()).c(entry.getValue()).a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: su.q0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((f0.c) obj).b().compareTo(((f0.c) obj2).b());
            }
        });
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s(@NonNull sr.j<a0> jVar) {
        if (!jVar.p()) {
            pu.g.f().l("Crashlytics report could not be enqueued to DataTransport", jVar.k());
            return false;
        }
        a0 a0VarL = jVar.l();
        pu.g.f().b("Crashlytics report successfully enqueued to DataTransport: " + a0VarL.d());
        File fileC = a0VarL.c();
        if (fileC.delete()) {
            pu.g.f().b("Deleted report file: " + fileC.getPath());
            return true;
        }
        pu.g.f().k("Crashlytics could not delete report file: " + fileC.getPath());
        return true;
    }

    private void t(@NonNull Throwable th2, @NonNull Thread thread, @NonNull String str, @NonNull final EventMetadata eventMetadata, boolean z11) {
        final boolean zEquals = str.equals("crash");
        final f0.e.d dVarF = f(this.f69569a.d(th2, thread, str, eventMetadata.getTimestamp(), 4, 8, z11), eventMetadata.a());
        if (z11) {
            this.f69570b.w(dVarF, eventMetadata.getSessionId(), zEquals);
        } else {
            this.f69575g.diskWrite.d(new Runnable() { // from class: su.o0
                @Override // java.lang.Runnable
                public final void run() {
                    r0.a(this.f69523a, dVarF, eventMetadata, zEquals);
                }
            });
        }
    }

    public void l(@NonNull String str, @NonNull List<l0> list, f0.a aVar) {
        pu.g.f().b("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator<l0> it = list.iterator();
        while (it.hasNext()) {
            f0.d.b bVarA = it.next().a();
            if (bVarA != null) {
                arrayList.add(bVarA);
            }
        }
        this.f69570b.l(str, f0.d.a().b(Collections.unmodifiableList(arrayList)).a(), aVar);
    }

    public void m(long j11, String str) {
        this.f69570b.k(str, j11);
    }

    public boolean p() {
        return this.f69570b.r();
    }

    public SortedSet<String> q() {
        return this.f69570b.p();
    }

    public void r(@NonNull String str, long j11) {
        this.f69570b.x(this.f69569a.e(str, j11));
    }

    public void u(@NonNull Throwable th2, @NonNull Thread thread, @NonNull String str, long j11) {
        pu.g.f().i("Persisting fatal event for session " + str);
        t(th2, thread, "crash", new EventMetadata(str, j11), true);
    }

    public void v(@NonNull Throwable th2, @NonNull Thread thread, @NonNull EventMetadata eventMetadata) {
        pu.g.f().i("Persisting non-fatal event for session " + eventMetadata.getSessionId());
        t(th2, thread, "error", eventMetadata, false);
    }

    public void w(String str, List<ApplicationExitInfo> list, uu.f fVar, uu.o oVar) {
        ApplicationExitInfo applicationExitInfoN = n(str, list);
        if (applicationExitInfoN == null) {
            pu.g.f().i("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        f0.e.d dVarC = this.f69569a.c(h(applicationExitInfoN));
        pu.g.f().b("Persisting anr for session " + str);
        this.f69570b.w(g(d(dVarC, fVar, oVar), oVar), str, true);
    }

    public void x() {
        this.f69570b.i();
    }

    public sr.j<Void> y(@NonNull Executor executor) {
        return z(executor, null);
    }

    public sr.j<Void> z(@NonNull Executor executor, String str) {
        List<a0> listU = this.f69570b.u();
        ArrayList arrayList = new ArrayList();
        for (a0 a0Var : listU) {
            if (str == null || str.equals(a0Var.d())) {
                arrayList.add(this.f69571c.c(k(a0Var), str != null).i(executor, new sr.c() { // from class: su.p0
                    @Override // sr.c
                    public final Object a(sr.j jVar) {
                        return Boolean.valueOf(this.f69563a.s(jVar));
                    }
                }));
            }
        }
        return sr.m.g(arrayList);
    }
}
