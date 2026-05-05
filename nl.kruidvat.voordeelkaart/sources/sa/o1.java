package sa;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkerStoppedException;
import com.adyen.threeds2.R;
import f70.e2;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ra.o0;
import sa.o1;
import za.WorkGenerationalId;

/* JADX INFO: compiled from: WorkerWrapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002.(B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\rJ\u001d\u0010\u001f\u001a\u00020\u00152\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0!¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b&\u0010\rR\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0004\u0018\u0001078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010VR\u0014\u0010W\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00102R\u0014\u0010Z\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010YR\u0011\u0010]\u001a\u00020[8F¢\u0006\u0006\u001a\u0004\bS\u0010\\¨\u0006^"}, d2 = {"Lsa/o1;", "", "Lsa/o1$a;", "builder", "<init>", "(Lsa/o1$a;)V", "Lsa/o1$b;", "v", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/work/c$a;", "result", "", "r", "(Landroidx/work/c$a;)Z", "", "stopReason", "u", "(I)Z", "n", "A", "()Z", "", "workSpecId", "Ll30/j0;", "p", "(Ljava/lang/String;)V", "s", "t", "z", "", "tags", "k", "(Ljava/util/List;)Ljava/lang/String;", "Lcom/google/common/util/concurrent/f;", "q", "()Lcom/google/common/util/concurrent/f;", "o", "(I)V", "y", "Lza/i0;", "a", "Lza/i0;", "m", "()Lza/i0;", "workSpec", "Landroid/content/Context;", "b", "Landroid/content/Context;", "appContext", "c", "Ljava/lang/String;", "Landroidx/work/WorkerParameters$a;", "d", "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "Landroidx/work/c;", "e", "Landroidx/work/c;", "builderWorker", "Lbb/b;", "f", "Lbb/b;", "workTaskExecutor", "Landroidx/work/a;", "g", "Landroidx/work/a;", "configuration", "Lra/b;", "h", "Lra/b;", "clock", "Lya/a;", "i", "Lya/a;", "foregroundProcessor", "Landroidx/work/impl/WorkDatabase;", "j", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Lza/j0;", "Lza/j0;", "workSpecDao", "Lza/b;", "l", "Lza/b;", "dependencyDao", "Ljava/util/List;", "workDescription", "Lf70/a0;", "Lf70/a0;", "workerJob", "Lza/w;", "()Lza/w;", "workGenerationalId", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final za.i0 workSpec;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Context appContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String workSpecId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final WorkerParameters.a runtimeExtras;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final androidx.work.c builderWorker;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final bb.b workTaskExecutor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final androidx.work.a configuration;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final ra.b clock;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ya.a foregroundProcessor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final WorkDatabase workDatabase;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final za.j0 workSpecDao;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final za.b dependencyDao;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final List<String> tags;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final String workDescription;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final f70.a0 workerJob;

    /* JADX INFO: compiled from: WorkerWrapper.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u00100\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010.\u001a\u0004\b\u001d\u0010/R$\u00107\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u00108\u001a\u0004\b'\u00109\"\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lsa/o1$a;", "", "Landroid/content/Context;", "context", "Landroidx/work/a;", "configuration", "Lbb/b;", "workTaskExecutor", "Lya/a;", "foregroundProcessor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Lza/i0;", "workSpec", "", "", "tags", "<init>", "(Landroid/content/Context;Landroidx/work/a;Lbb/b;Lya/a;Landroidx/work/impl/WorkDatabase;Lza/i0;Ljava/util/List;)V", "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "k", "(Landroidx/work/WorkerParameters$a;)Lsa/o1$a;", "Lsa/o1;", "a", "()Lsa/o1;", "Landroidx/work/a;", "c", "()Landroidx/work/a;", "b", "Lbb/b;", "i", "()Lbb/b;", "Lya/a;", "d", "()Lya/a;", "Landroidx/work/impl/WorkDatabase;", "g", "()Landroidx/work/impl/WorkDatabase;", "e", "Lza/i0;", "h", "()Lza/i0;", "f", "Ljava/util/List;", "()Ljava/util/List;", "Landroid/content/Context;", "()Landroid/content/Context;", "appContext", "Landroidx/work/c;", "Landroidx/work/c;", "j", "()Landroidx/work/c;", "setWorker", "(Landroidx/work/c;)V", "worker", "Landroidx/work/WorkerParameters$a;", "()Landroidx/work/WorkerParameters$a;", "setRuntimeExtras", "(Landroidx/work/WorkerParameters$a;)V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final androidx.work.a configuration;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final bb.b workTaskExecutor;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final ya.a foregroundProcessor;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final WorkDatabase workDatabase;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final za.i0 workSpec;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final List<String> tags;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final Context appContext;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private androidx.work.c worker;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private WorkerParameters.a runtimeExtras;

        public a(Context context, androidx.work.a configuration, bb.b workTaskExecutor, ya.a foregroundProcessor, WorkDatabase workDatabase, za.i0 workSpec, List<String> tags) {
            kotlin.jvm.internal.s.i(context, "context");
            kotlin.jvm.internal.s.i(configuration, "configuration");
            kotlin.jvm.internal.s.i(workTaskExecutor, "workTaskExecutor");
            kotlin.jvm.internal.s.i(foregroundProcessor, "foregroundProcessor");
            kotlin.jvm.internal.s.i(workDatabase, "workDatabase");
            kotlin.jvm.internal.s.i(workSpec, "workSpec");
            kotlin.jvm.internal.s.i(tags, "tags");
            this.configuration = configuration;
            this.workTaskExecutor = workTaskExecutor;
            this.foregroundProcessor = foregroundProcessor;
            this.workDatabase = workDatabase;
            this.workSpec = workSpec;
            this.tags = tags;
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.s.h(applicationContext, "getApplicationContext(...)");
            this.appContext = applicationContext;
            this.runtimeExtras = new WorkerParameters.a();
        }

        public final o1 a() {
            return new o1(this);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Context getAppContext() {
            return this.appContext;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final androidx.work.a getConfiguration() {
            return this.configuration;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final ya.a getForegroundProcessor() {
            return this.foregroundProcessor;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final WorkerParameters.a getRuntimeExtras() {
            return this.runtimeExtras;
        }

        public final List<String> f() {
            return this.tags;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final WorkDatabase getWorkDatabase() {
            return this.workDatabase;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final za.i0 getWorkSpec() {
            return this.workSpec;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final bb.b getWorkTaskExecutor() {
            return this.workTaskExecutor;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final androidx.work.c getWorker() {
            return this.worker;
        }

        public final a k(WorkerParameters.a runtimeExtras) {
            if (runtimeExtras != null) {
                this.runtimeExtras = runtimeExtras;
            }
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WorkerWrapper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lsa/o1$b;", "", "<init>", "()V", "c", "a", "b", "Lsa/o1$b$a;", "Lsa/o1$b$b;", "Lsa/o1$b$c;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static abstract class b {

        /* JADX INFO: compiled from: WorkerWrapper.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lsa/o1$b$a;", "Lsa/o1$b;", "Landroidx/work/c$a;", "result", "<init>", "(Landroidx/work/c$a;)V", "a", "Landroidx/work/c$a;", "()Landroidx/work/c$a;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final c.a result;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c.a result) {
                super(null);
                kotlin.jvm.internal.s.i(result, "result");
                this.result = result;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final c.a getResult() {
                return this.result;
            }

            public /* synthetic */ a(c.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? new c.a.C0125a() : aVar);
            }
        }

        /* JADX INFO: renamed from: sa.o1$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WorkerWrapper.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lsa/o1$b$b;", "Lsa/o1$b;", "Landroidx/work/c$a;", "result", "<init>", "(Landroidx/work/c$a;)V", "a", "Landroidx/work/c$a;", "()Landroidx/work/c$a;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1045b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final c.a result;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1045b(c.a result) {
                super(null);
                kotlin.jvm.internal.s.i(result, "result");
                this.result = result;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final c.a getResult() {
                return this.result;
            }
        }

        /* JADX INFO: compiled from: WorkerWrapper.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lsa/o1$b$c;", "Lsa/o1$b;", "", "reason", "<init>", "(I)V", "a", "I", "()I", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final int reason;

            public c(int i11) {
                super(null);
                this.reason = i11;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getReason() {
                return this.reason;
            }

            public /* synthetic */ c(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
                this((i12 & 1) != 0 ? -256 : i11);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.WorkerWrapper$launch$1", f = "WorkerWrapper.kt", l = {R.styleable.AppCompatTheme_selectableItemBackgroundBorderless}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "", "<anonymous>", "(Lf70/o0;)Z"}, k = 3, mv = {2, 1, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67549a;

        /* JADX INFO: compiled from: WorkerWrapper.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.WorkerWrapper$launch$1$resolution$1", f = "WorkerWrapper.kt", l = {R.styleable.AppCompatTheme_selectableItemBackgroundBorderless}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Lsa/o1$b;", "<anonymous>", "(Lf70/o0;)Lsa/o1$b;"}, k = 3, mv = {2, 1, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super b>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f67551a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o1 f67552b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(o1 o1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f67552b = o1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f67552b, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super b> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f67551a;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                    return obj;
                }
                l30.v.b(obj);
                o1 o1Var = this.f67552b;
                this.f67551a = 1;
                Object objV = o1Var.v(this);
                return objV == objF ? objF : objV;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Boolean l(b bVar, o1 o1Var) {
            boolean zU;
            if (bVar instanceof b.C1045b) {
                zU = o1Var.r(((b.C1045b) bVar).getResult());
            } else if (bVar instanceof b.a) {
                o1Var.y(((b.a) bVar).getResult());
                zU = false;
            } else {
                if (!(bVar instanceof b.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                zU = o1Var.u(((b.c) bVar).getReason());
            }
            return Boolean.valueOf(zU);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return o1.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super Boolean> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            final b aVar;
            Object objF = q30.b.f();
            int i11 = this.f67549a;
            int i12 = 1;
            c.a aVar2 = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            try {
                if (i11 == 0) {
                    l30.v.b(obj);
                    f70.a0 a0Var = o1.this.workerJob;
                    a aVar3 = new a(o1.this, null);
                    this.f67549a = 1;
                    obj = f70.i.g(a0Var, aVar3, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                aVar = (b) obj;
            } catch (WorkerStoppedException e11) {
                aVar = new b.c(e11.getReason());
            } catch (CancellationException unused) {
                aVar = new b.a(aVar2, i12, objArr3 == true ? 1 : 0);
            } catch (Throwable th2) {
                ra.w.e().d(q1.f67569a, "Unexpected error in WorkerWrapper", th2);
                aVar = new b.a(objArr2 == true ? 1 : 0, i12, objArr == true ? 1 : 0);
            }
            WorkDatabase workDatabase = o1.this.workDatabase;
            final o1 o1Var = o1.this;
            Object objN = workDatabase.N(new Callable() { // from class: sa.p1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return o1.c.l(aVar, o1Var);
                }
            });
            kotlin.jvm.internal.s.h(objN, "runInTransaction(...)");
            return objN;
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.WorkerWrapper", f = "WorkerWrapper.kt", l = {299}, m = "runWorker")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f67553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f67554b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f67556d;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f67554b = obj;
            this.f67556d |= Integer.MIN_VALUE;
            return o1.this.v(this);
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.WorkerWrapper$runWorker$result$1", f = "WorkerWrapper.kt", l = {300, 311}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "Landroidx/work/c$a;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lf70/o0;)Landroidx/work/c$a;"}, k = 3, mv = {2, 1, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super c.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f67557a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.work.c f67559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ra.l f67560d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(androidx.work.c cVar, ra.l lVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f67559c = cVar;
            this.f67560d = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return o1.this.new e(this.f67559c, this.f67560d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super c.a> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            e eVar;
            Object objF = q30.b.f();
            int i11 = this.f67557a;
            if (i11 == 0) {
                l30.v.b(obj);
                Context context = o1.this.appContext;
                za.i0 workSpec = o1.this.getWorkSpec();
                androidx.work.c cVar = this.f67559c;
                ra.l lVar = this.f67560d;
                bb.b bVar = o1.this.workTaskExecutor;
                this.f67557a = 1;
                eVar = this;
                if (ab.b0.b(context, workSpec, cVar, lVar, bVar, eVar) != objF) {
                }
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            eVar = this;
            String str = q1.f67569a;
            o1 o1Var = o1.this;
            ra.w.e().a(str, "Starting work for " + o1Var.getWorkSpec().workerClassName);
            com.google.common.util.concurrent.f<c.a> fVarN = eVar.f67559c.n();
            kotlin.jvm.internal.s.h(fVarN, "startWork(...)");
            androidx.work.c cVar2 = eVar.f67559c;
            eVar.f67557a = 2;
            Object objD = q1.d(fVarN, cVar2, this);
            return objD == objF ? objF : objD;
        }
    }

    public o1(a builder) {
        kotlin.jvm.internal.s.i(builder, "builder");
        za.i0 workSpec = builder.getWorkSpec();
        this.workSpec = workSpec;
        this.appContext = builder.getAppContext();
        this.workSpecId = workSpec.id;
        this.runtimeExtras = builder.getRuntimeExtras();
        this.builderWorker = builder.getWorker();
        this.workTaskExecutor = builder.getWorkTaskExecutor();
        androidx.work.a configuration = builder.getConfiguration();
        this.configuration = configuration;
        this.clock = configuration.getClock();
        this.foregroundProcessor = builder.getForegroundProcessor();
        WorkDatabase workDatabase = builder.getWorkDatabase();
        this.workDatabase = workDatabase;
        this.workSpecDao = workDatabase.W();
        this.dependencyDao = workDatabase.R();
        List<String> listF = builder.f();
        this.tags = listF;
        this.workDescription = k(listF);
        this.workerJob = e2.b(null, 1, null);
    }

    private final boolean A() {
        Object objN = this.workDatabase.N(new Callable() { // from class: sa.n1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return o1.B(this.f67519a);
            }
        });
        kotlin.jvm.internal.s.h(objN, "runInTransaction(...)");
        return ((Boolean) objN).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean B(o1 o1Var) {
        boolean z11;
        if (o1Var.workSpecDao.g(o1Var.workSpecId) == o0.c.ENQUEUED) {
            o1Var.workSpecDao.h(o0.c.RUNNING, o1Var.workSpecId);
            o1Var.workSpecDao.z(o1Var.workSpecId);
            o1Var.workSpecDao.d(o1Var.workSpecId, -256);
            z11 = true;
        } else {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    private final String k(List<String> tags) {
        return "Work [ id=" + this.workSpecId + ", tags={ " + kotlin.collections.u.C0(tags, ",", null, null, 0, null, null, 62, null) + " } ]";
    }

    private final boolean n(c.a result) {
        if (result instanceof c.a.C0126c) {
            String str = q1.f67569a;
            ra.w.e().f(str, "Worker result SUCCESS for " + this.workDescription);
            return this.workSpec.o() ? t() : z(result);
        }
        if (result instanceof c.a.b) {
            String str2 = q1.f67569a;
            ra.w.e().f(str2, "Worker result RETRY for " + this.workDescription);
            return s(-256);
        }
        String str3 = q1.f67569a;
        ra.w.e().f(str3, "Worker result FAILURE for " + this.workDescription);
        if (this.workSpec.o()) {
            return t();
        }
        if (result == null) {
            result = new c.a.C0125a();
        }
        return y(result);
    }

    private final void p(String workSpecId) {
        List listT = kotlin.collections.u.t(workSpecId);
        while (!listT.isEmpty()) {
            String str = (String) kotlin.collections.u.N(listT);
            if (this.workSpecDao.g(str) != o0.c.CANCELLED) {
                this.workSpecDao.h(o0.c.FAILED, str);
            }
            listT.addAll(this.dependencyDao.a(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r(c.a result) {
        o0.c cVarG = this.workSpecDao.g(this.workSpecId);
        this.workDatabase.V().a(this.workSpecId);
        if (cVarG == null) {
            return false;
        }
        if (cVarG == o0.c.RUNNING) {
            return n(result);
        }
        if (cVarG.b()) {
            return false;
        }
        return s(-512);
    }

    private final boolean s(int stopReason) {
        this.workSpecDao.h(o0.c.ENQUEUED, this.workSpecId);
        this.workSpecDao.v(this.workSpecId, this.clock.a());
        this.workSpecDao.B(this.workSpecId, this.workSpec.getNextScheduleTimeOverrideGeneration());
        this.workSpecDao.q(this.workSpecId, -1L);
        this.workSpecDao.d(this.workSpecId, stopReason);
        return true;
    }

    private final boolean t() {
        this.workSpecDao.v(this.workSpecId, this.clock.a());
        this.workSpecDao.h(o0.c.ENQUEUED, this.workSpecId);
        this.workSpecDao.y(this.workSpecId);
        this.workSpecDao.B(this.workSpecId, this.workSpec.getNextScheduleTimeOverrideGeneration());
        this.workSpecDao.b(this.workSpecId);
        this.workSpecDao.q(this.workSpecId, -1L);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u(int stopReason) {
        if (kotlin.jvm.internal.s.e(this.workSpec.getBackOffOnSystemInterruptions(), Boolean.TRUE)) {
            String str = q1.f67569a;
            ra.w.e().a(str, "Worker " + this.workSpec.workerClassName + " was interrupted. Backing off.");
            s(stopReason);
            return true;
        }
        o0.c cVarG = this.workSpecDao.g(this.workSpecId);
        if (cVarG == null || cVarG.b()) {
            String str2 = q1.f67569a;
            ra.w.e().a(str2, "Status for " + this.workSpecId + " is " + cVarG + " ; not doing any work");
            return false;
        }
        String str3 = q1.f67569a;
        ra.w.e().a(str3, "Status for " + this.workSpecId + " is " + cVarG + "; not doing any work and rescheduling for later execution");
        this.workSpecDao.h(o0.c.ENQUEUED, this.workSpecId);
        this.workSpecDao.d(this.workSpecId, stopReason);
        this.workSpecDao.q(this.workSpecId, -1L);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(kotlin.coroutines.Continuation<? super sa.o1.b> r23) {
        /*
            Method dump skipped, instruction units count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sa.o1.v(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w(o1 o1Var) {
        za.i0 i0Var = o1Var.workSpec;
        if (i0Var.state != o0.c.ENQUEUED) {
            String str = q1.f67569a;
            ra.w.e().a(str, o1Var.workSpec.workerClassName + " is not in ENQUEUED state. Nothing more to do");
            return Boolean.TRUE;
        }
        if ((!i0Var.o() && !o1Var.workSpec.n()) || o1Var.clock.a() >= o1Var.workSpec.c()) {
            return Boolean.FALSE;
        }
        ra.w.e().a(q1.f67569a, "Delaying execution for " + o1Var.workSpec.workerClassName + " because it is being executed before schedule.");
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(androidx.work.c cVar, boolean z11, String str, o1 o1Var, Throwable th2) {
        if (th2 instanceof WorkerStoppedException) {
            cVar.o(((WorkerStoppedException) th2).getReason());
        }
        if (z11 && str != null) {
            o1Var.configuration.getTracer().b(str, o1Var.workSpec.hashCode());
        }
        return l30.j0.f45804a;
    }

    private final boolean z(c.a result) {
        this.workSpecDao.h(o0.c.SUCCEEDED, this.workSpecId);
        kotlin.jvm.internal.s.g(result, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
        androidx.work.b bVarE = ((c.a.C0126c) result).e();
        kotlin.jvm.internal.s.h(bVarE, "getOutputData(...)");
        this.workSpecDao.u(this.workSpecId, bVarE);
        long jA = this.clock.a();
        for (String str : this.dependencyDao.a(this.workSpecId)) {
            if (this.workSpecDao.g(str) == o0.c.BLOCKED && this.dependencyDao.b(str)) {
                String str2 = q1.f67569a;
                ra.w.e().f(str2, "Setting status to enqueued for " + str);
                this.workSpecDao.h(o0.c.ENQUEUED, str);
                this.workSpecDao.v(str, jA);
            }
        }
        return false;
    }

    public final WorkGenerationalId l() {
        return za.p1.a(this.workSpec);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final za.i0 getWorkSpec() {
        return this.workSpec;
    }

    public final void o(int stopReason) {
        this.workerJob.k(new WorkerStoppedException(stopReason));
    }

    public final com.google.common.util.concurrent.f<Boolean> q() {
        return ra.u.k(this.workTaskExecutor.b().plus(e2.b(null, 1, null)), null, new c(null), 2, null);
    }

    public final boolean y(c.a result) {
        kotlin.jvm.internal.s.i(result, "result");
        p(this.workSpecId);
        androidx.work.b bVarE = ((c.a.C0125a) result).e();
        kotlin.jvm.internal.s.h(bVarE, "getOutputData(...)");
        this.workSpecDao.B(this.workSpecId, this.workSpec.getNextScheduleTimeOverrideGeneration());
        this.workSpecDao.u(this.workSpecId, bVarE);
        return false;
    }
}
