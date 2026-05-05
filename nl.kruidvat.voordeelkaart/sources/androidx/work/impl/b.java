package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import bb.c;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import f70.k0;
import f70.o0;
import f70.p0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.p;
import ra.i0;
import sa.c1;
import sa.e1;
import sa.s;
import sa.u;
import xa.n;
import z30.t;

/* JADX INFO: compiled from: WorkManagerImplExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0085\u0001\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2<\b\u0002\u0010\u0010\u001a6\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fj\u0002`\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aE\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0018\u0010\u0019*j\u0010\u001a\"2\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f22\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f¨\u0006\u001b"}, d2 = {"Landroid/content/Context;", "context", "Landroidx/work/a;", "configuration", "Lbb/b;", "workTaskExecutor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Lxa/n;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lsa/s;", "processor", "Lkotlin/Function6;", "", "Lsa/u;", "Landroidx/work/impl/SchedulersCreator;", "schedulersCreator", "Lsa/e1;", "d", "(Landroid/content/Context;Landroidx/work/a;Lbb/b;Landroidx/work/impl/WorkDatabase;Lxa/n;Lsa/s;Lz30/t;)Lsa/e1;", "b", "(Landroid/content/Context;Landroidx/work/a;Lbb/b;Landroidx/work/impl/WorkDatabase;Lxa/n;Lsa/s;)Ljava/util/List;", "taskExecutor", "Lf70/o0;", "f", "(Lbb/b;)Lf70/o0;", "SchedulersCreator", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: WorkManagerImplExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends p implements t<Context, androidx.work.a, bb.b, WorkDatabase, n, s, List<? extends u>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f8718b = new a();

        a() {
            super(6, b.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
        }

        @Override // z30.t
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final List<u> j(Context p02, androidx.work.a p12, bb.b p22, WorkDatabase p32, n p42, s p52) {
            kotlin.jvm.internal.s.i(p02, "p0");
            kotlin.jvm.internal.s.i(p12, "p1");
            kotlin.jvm.internal.s.i(p22, "p2");
            kotlin.jvm.internal.s.i(p32, "p3");
            kotlin.jvm.internal.s.i(p42, "p4");
            kotlin.jvm.internal.s.i(p52, "p5");
            return b.b(p02, p12, p22, p32, p42, p52);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<u> b(Context context, androidx.work.a aVar, bb.b bVar, WorkDatabase workDatabase, n nVar, s sVar) {
        u uVarC = androidx.work.impl.a.c(context, workDatabase, aVar);
        kotlin.jvm.internal.s.h(uVarC, "createBestAvailableBackgroundScheduler(...)");
        return kotlin.collections.u.q(uVarC, new ta.b(context, aVar, nVar, sVar, new c1(sVar, bVar), bVar));
    }

    public static final e1 c(Context context, androidx.work.a configuration) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(configuration, "configuration");
        return e(context, configuration, null, null, null, null, null, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
    }

    public static final e1 d(Context context, androidx.work.a configuration, bb.b workTaskExecutor, WorkDatabase workDatabase, n trackers, s processor, t<? super Context, ? super androidx.work.a, ? super bb.b, ? super WorkDatabase, ? super n, ? super s, ? extends List<? extends u>> schedulersCreator) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(configuration, "configuration");
        kotlin.jvm.internal.s.i(workTaskExecutor, "workTaskExecutor");
        kotlin.jvm.internal.s.i(workDatabase, "workDatabase");
        kotlin.jvm.internal.s.i(trackers, "trackers");
        kotlin.jvm.internal.s.i(processor, "processor");
        kotlin.jvm.internal.s.i(schedulersCreator, "schedulersCreator");
        return new e1(context.getApplicationContext(), configuration, workTaskExecutor, workDatabase, schedulersCreator.j(context, configuration, workTaskExecutor, workDatabase, trackers, processor), processor, trackers);
    }

    public static /* synthetic */ e1 e(Context context, androidx.work.a aVar, bb.b bVar, WorkDatabase workDatabase, n nVar, s sVar, t tVar, int i11, Object obj) {
        n nVar2;
        if ((i11 & 4) != 0) {
            bVar = new c(aVar.getTaskExecutor());
        }
        bb.b bVar2 = bVar;
        if ((i11 & 8) != 0) {
            WorkDatabase.Companion companion = WorkDatabase.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.s.h(applicationContext, "getApplicationContext(...)");
            bb.a aVarC = bVar2.c();
            kotlin.jvm.internal.s.h(aVarC, "getSerialTaskExecutor(...)");
            workDatabase = companion.b(applicationContext, aVarC, aVar.getClock(), context.getResources().getBoolean(i0.f64895a));
        }
        if ((i11 & 16) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            kotlin.jvm.internal.s.h(applicationContext2, "getApplicationContext(...)");
            nVar2 = new n(applicationContext2, bVar2, null, null, null, null, 60, null);
        } else {
            nVar2 = nVar;
        }
        return d(context, aVar, bVar2, workDatabase, nVar2, (i11 & 32) != 0 ? new s(context.getApplicationContext(), aVar, bVar2, workDatabase) : sVar, (i11 & 64) != 0 ? a.f8718b : tVar);
    }

    public static final o0 f(bb.b taskExecutor) {
        kotlin.jvm.internal.s.i(taskExecutor, "taskExecutor");
        k0 k0VarB = taskExecutor.b();
        kotlin.jvm.internal.s.h(k0VarB, "getTaskCoroutineDispatcher(...)");
        return p0.a(k0VarB);
    }
}
