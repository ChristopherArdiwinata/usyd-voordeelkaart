package ww;

import android.content.Context;
import android.os.Process;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import ww.w;

/* JADX INFO: compiled from: ProcessDataManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u00122\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010!\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b\u001d\u0010 R\u001a\u0010&\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010(\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b'\u0010 R\u001b\u0010+\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u001f\u001a\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lww/a0;", "Lww/w;", "Landroid/content/Context;", "appContext", "Lww/y0;", "uuidGenerator", "<init>", "(Landroid/content/Context;Lww/y0;)V", "", "Lww/c0;", "j", "()Ljava/util/List;", "processDetails", "Lww/v;", "processData", "", "n", "(Lww/c0;Lww/v;)Z", "", "", "processDataMap", "e", "(Ljava/util/Map;)Z", "b", "Ll30/j0;", "d", "()V", "c", "(Ljava/util/Map;)Ljava/util/Map;", "a", "Landroid/content/Context;", "Ll30/m;", "()Ljava/lang/String;", "myProcessName", "", "I", "k", "()I", "myPid", "m", "myUuid", "l", "()Lww/c0;", "myProcessDetails", "f", "Z", "hasGeneratedSession", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context appContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l30.m myProcessName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int myPid;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l30.m myUuid;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l30.m myProcessDetails;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean hasGeneratedSession;

    @Inject
    public a0(Context appContext, final y0 uuidGenerator) {
        kotlin.jvm.internal.s.i(appContext, "appContext");
        kotlin.jvm.internal.s.i(uuidGenerator, "uuidGenerator");
        this.appContext = appContext;
        this.myProcessName = l30.n.b(new z30.a() { // from class: ww.x
            @Override // z30.a
            public final Object invoke() {
                return a0.p(this.f84911a);
            }
        });
        this.myPid = Process.myPid();
        this.myUuid = l30.n.b(new z30.a() { // from class: ww.y
            @Override // z30.a
            public final Object invoke() {
                return a0.q(uuidGenerator);
            }
        });
        this.myProcessDetails = l30.n.b(new z30.a() { // from class: ww.z
            @Override // z30.a
            public final Object invoke() {
                return a0.o(this.f84914a);
            }
        });
    }

    private final List<ProcessDetails> j() {
        return d0.f84774a.a(this.appContext);
    }

    private final ProcessDetails l() {
        return (ProcessDetails) this.myProcessDetails.getValue();
    }

    private final boolean n(ProcessDetails processDetails, ProcessData processData) {
        return kotlin.jvm.internal.s.e(a(), processDetails.getProcessName()) ? (processDetails.getPid() == processData.getPid() && kotlin.jvm.internal.s.e(m(), processData.getUuid())) ? false : true : processDetails.getPid() != processData.getPid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProcessDetails o(a0 a0Var) {
        return d0.f84774a.b(a0Var.appContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String p(a0 a0Var) {
        return a0Var.l().getProcessName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String q(y0 y0Var) {
        String string = y0Var.next().toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    @Override // ww.w
    public String a() {
        return (String) this.myProcessName.getValue();
    }

    @Override // ww.w
    public boolean b(Map<String, ProcessData> processDataMap) {
        kotlin.jvm.internal.s.i(processDataMap, "processDataMap");
        ProcessData processData = processDataMap.get(a());
        return (processData != null && processData.getPid() == getMyPid() && kotlin.jvm.internal.s.e(processData.getUuid(), m())) ? false : true;
    }

    @Override // ww.w
    public Map<String, ProcessData> c(Map<String, ProcessData> processDataMap) {
        Map mapW;
        if (processDataMap != null && (mapW = kotlin.collections.r0.w(processDataMap)) != null) {
            mapW.put(a(), new ProcessData(Process.myPid(), m()));
            Map<String, ProcessData> mapU = kotlin.collections.r0.u(mapW);
            if (mapU != null) {
                return mapU;
            }
        }
        return kotlin.collections.r0.f(l30.z.a(a(), new ProcessData(Process.myPid(), m())));
    }

    @Override // ww.w
    public void d() {
        this.hasGeneratedSession = true;
    }

    @Override // ww.w
    public boolean e(Map<String, ProcessData> processDataMap) {
        kotlin.jvm.internal.s.i(processDataMap, "processDataMap");
        if (this.hasGeneratedSession) {
            return false;
        }
        List<ProcessDetails> listJ = j();
        ArrayList<l30.s> arrayList = new ArrayList();
        for (ProcessDetails processDetails : listJ) {
            ProcessData processData = processDataMap.get(processDetails.getProcessName());
            l30.s sVar = processData != null ? new l30.s(processDetails, processData) : null;
            if (sVar != null) {
                arrayList.add(sVar);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        for (l30.s sVar2 : arrayList) {
            if (!n((ProcessDetails) sVar2.a(), (ProcessData) sVar2.b())) {
                return false;
            }
        }
        return true;
    }

    @Override // ww.w
    public Map<String, ProcessData> f() {
        return w.a.a(this);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public int getMyPid() {
        return this.myPid;
    }

    public String m() {
        return (String) this.myUuid.getValue();
    }
}
