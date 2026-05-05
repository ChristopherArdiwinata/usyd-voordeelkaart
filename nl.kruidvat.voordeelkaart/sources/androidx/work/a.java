package androidx.work;

import androidx.core.util.Consumer;
import com.adyen.threeds2.R;
import f70.e1;
import f70.t1;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import p30.h;
import ra.g;
import ra.j0;
import ra.k0;
import ra.l0;
import ra.n;
import ra.t0;
import ra.u0;
import ra.y;
import sa.d;

/* JADX INFO: compiled from: Configuration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Y2\u00020\u0001:\u0003\n\u0015\u0010B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u001b\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\n\u0010\u001aR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010&\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001f\u00102\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b\u001d\u00101R\u001f\u00105\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00101R\u001f\u00109\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b7\u00100\u001a\u0004\b8\u00101R\u001f\u0010;\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b*\u00100\u001a\u0004\b:\u00101R\u0019\u0010?\u001a\u0004\u0018\u00010<8\u0006¢\u0006\f\n\u0004\b4\u0010=\u001a\u0004\b\u0015\u0010>R\u001a\u0010D\u001a\u00020@8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010I\u001a\u00020E8G¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\b7\u0010HR\u0017\u0010J\u001a\u00020E8\u0006¢\u0006\f\n\u0004\b\u0012\u0010G\u001a\u0004\b3\u0010HR\u0017\u0010K\u001a\u00020E8\u0006¢\u0006\f\n\u0004\b:\u0010G\u001a\u0004\b(\u0010HR\u0017\u0010L\u001a\u00020E8\u0006¢\u0006\f\n\u0004\b\u001f\u0010G\u001a\u0004\b\u0010\u0010HR\u0017\u0010M\u001a\u00020E8G¢\u0006\f\n\u0004\b8\u0010G\u001a\u0004\b/\u0010HR\u0017\u0010O\u001a\u00020\u00068G¢\u0006\f\n\u0004\b\u0007\u0010N\u001a\u0004\bO\u0010\bR\u001a\u0010S\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\f\n\u0004\bP\u0010N\u0012\u0004\bQ\u0010RR\u0017\u0010X\u001a\u00020T8G¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bF\u0010W¨\u0006Z"}, d2 = {"Landroidx/work/a;", "", "Landroidx/work/a$a;", "builder", "<init>", "(Landroidx/work/a$a;)V", "", "s", "()Z", "Ljava/util/concurrent/Executor;", "a", "Ljava/util/concurrent/Executor;", "d", "()Ljava/util/concurrent/Executor;", "executor", "Lp30/h;", "b", "Lp30/h;", "o", "()Lp30/h;", "workerCoroutineContext", "c", "m", "taskExecutor", "Lra/b;", "Lra/b;", "()Lra/b;", "clock", "Lra/u0;", "e", "Lra/u0;", "q", "()Lra/u0;", "workerFactory", "Lra/n;", "f", "Lra/n;", "()Lra/n;", "inputMergerFactory", "Lra/j0;", "g", "Lra/j0;", "k", "()Lra/j0;", "runnableScheduler", "Landroidx/core/util/Consumer;", "", "h", "Landroidx/core/util/Consumer;", "()Landroidx/core/util/Consumer;", "initializationExceptionHandler", "i", "l", "schedulingExceptionHandler", "Lra/t0;", "j", "r", "workerInitializationExceptionHandler", "p", "workerExecutionExceptionHandler", "", "Ljava/lang/String;", "()Ljava/lang/String;", "defaultProcessName", "", "J", "getRemoteSessionTimeoutMillis", "()J", "remoteSessionTimeoutMillis", "", "n", "I", "()I", "minimumLoggingLevel", "minJobSchedulerId", "maxJobSchedulerId", "contentUriTriggerWorkersLimit", "maxSchedulerLimit", "Z", "isUsingDefaultTaskExecutor", "t", "isMarkingJobsAsImportantWhileForeground$annotations", "()V", "isMarkingJobsAsImportantWhileForeground", "Lra/l0;", "u", "Lra/l0;", "()Lra/l0;", "tracer", "v", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Executor executor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h workerCoroutineContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Executor taskExecutor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ra.b clock;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final u0 workerFactory;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final n inputMergerFactory;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final j0 runnableScheduler;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Consumer<Throwable> initializationExceptionHandler;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Consumer<Throwable> schedulingExceptionHandler;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Consumer<t0> workerInitializationExceptionHandler;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Consumer<t0> workerExecutionExceptionHandler;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final String defaultProcessName;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final long remoteSessionTimeoutMillis;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final int minimumLoggingLevel;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int minJobSchedulerId;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int maxJobSchedulerId;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int contentUriTriggerWorkersLimit;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int maxSchedulerLimit;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final boolean isUsingDefaultTaskExecutor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final boolean isMarkingJobsAsImportantWhileForeground;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final l0 tracer;

    /* JADX INFO: renamed from: androidx.work.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Configuration.kt */
    @Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\r\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010(\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\b\u001a\u0004\b&\u0010\n\"\u0004\b'\u0010\fR$\u0010/\u001a\u0004\u0018\u00010)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b\u000f\u0010,\"\u0004\b-\u0010.R$\u00106\u001a\u0004\u0018\u0001008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R*\u0010>\u001a\n\u0012\u0004\u0012\u000208\u0018\u0001078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b*\u0010;\"\u0004\b<\u0010=R*\u0010B\u001a\n\u0012\u0004\u0012\u000208\u0018\u0001078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b?\u0010:\u001a\u0004\b@\u0010;\"\u0004\bA\u0010=R*\u0010G\u001a\n\u0012\u0004\u0012\u00020C\u0018\u0001078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bD\u0010:\u001a\u0004\bE\u0010;\"\u0004\bF\u0010=R*\u0010K\u001a\n\u0012\u0004\u0012\u00020C\u0018\u0001078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bH\u0010:\u001a\u0004\bI\u0010;\"\u0004\bJ\u0010=R$\u0010R\u001a\u0004\u0018\u00010L8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\b\u001f\u0010O\"\u0004\bP\u0010QR\"\u0010Y\u001a\u00020S8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bT\u0010V\"\u0004\bW\u0010XR\"\u0010_\u001a\u00020Z8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010[\u001a\u0004\b9\u0010\\\"\u0004\b]\u0010^R\"\u0010a\u001a\u00020Z8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b@\u0010[\u001a\u0004\bM\u0010\\\"\u0004\b`\u0010^R\"\u0010c\u001a\u00020Z8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010[\u001a\u0004\bD\u0010\\\"\u0004\bb\u0010^R\"\u0010f\u001a\u00020Z8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bd\u0010[\u001a\u0004\bH\u0010\\\"\u0004\be\u0010^R\"\u0010h\u001a\u00020Z8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010[\u001a\u0004\b\u0017\u0010\\\"\u0004\bg\u0010^R\"\u0010n\u001a\u00020i8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bI\u0010j\u001a\u0004\b?\u0010k\"\u0004\bl\u0010mR$\u0010t\u001a\u0004\u0018\u00010o8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010p\u001a\u0004\bd\u0010q\"\u0004\br\u0010s¨\u0006u"}, d2 = {"Landroidx/work/a$a;", "", "<init>", "()V", "Landroidx/work/a;", "a", "()Landroidx/work/a;", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "e", "()Ljava/util/concurrent/Executor;", "setExecutor$work_runtime_release", "(Ljava/util/concurrent/Executor;)V", "executor", "Lp30/h;", "b", "Lp30/h;", "r", "()Lp30/h;", "setWorkerContext$work_runtime_release", "(Lp30/h;)V", "workerContext", "Lra/u0;", "c", "Lra/u0;", "t", "()Lra/u0;", "setWorkerFactory$work_runtime_release", "(Lra/u0;)V", "workerFactory", "Lra/n;", "d", "Lra/n;", "g", "()Lra/n;", "setInputMergerFactory$work_runtime_release", "(Lra/n;)V", "inputMergerFactory", "p", "setTaskExecutor$work_runtime_release", "taskExecutor", "Lra/b;", "f", "Lra/b;", "()Lra/b;", "setClock$work_runtime_release", "(Lra/b;)V", "clock", "Lra/j0;", "Lra/j0;", "n", "()Lra/j0;", "setRunnableScheduler$work_runtime_release", "(Lra/j0;)V", "runnableScheduler", "Landroidx/core/util/Consumer;", "", "h", "Landroidx/core/util/Consumer;", "()Landroidx/core/util/Consumer;", "setInitializationExceptionHandler$work_runtime_release", "(Landroidx/core/util/Consumer;)V", "initializationExceptionHandler", "i", "o", "setSchedulingExceptionHandler$work_runtime_release", "schedulingExceptionHandler", "Lra/t0;", "j", "u", "setWorkerInitializationExceptionHandler$work_runtime_release", "workerInitializationExceptionHandler", "k", "s", "setWorkerExecutionExceptionHandler$work_runtime_release", "workerExecutionExceptionHandler", "", "l", "Ljava/lang/String;", "()Ljava/lang/String;", "setDefaultProcessName$work_runtime_release", "(Ljava/lang/String;)V", "defaultProcessName", "", "m", "J", "()J", "setRemoteSessionTimeoutMillis$work_runtime_release", "(J)V", "remoteSessionTimeoutMillis", "", "I", "()I", "setLoggingLevel$work_runtime_release", "(I)V", "loggingLevel", "setMinJobSchedulerId$work_runtime_release", "minJobSchedulerId", "setMaxJobSchedulerId$work_runtime_release", "maxJobSchedulerId", "q", "setMaxSchedulerLimit$work_runtime_release", "maxSchedulerLimit", "setContentUriTriggerWorkersLimit$work_runtime_release", "contentUriTriggerWorkersLimit", "", "Z", "()Z", "setMarkJobsAsImportantWhileForeground$work_runtime_release", "(Z)V", "markJobsAsImportantWhileForeground", "Lra/l0;", "Lra/l0;", "()Lra/l0;", "setTracer$work_runtime_release", "(Lra/l0;)V", "tracer", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0123a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private Executor executor;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private h workerContext;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private u0 workerFactory;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private n inputMergerFactory;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private Executor taskExecutor;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private ra.b clock;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private j0 runnableScheduler;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private Consumer<Throwable> initializationExceptionHandler;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private Consumer<Throwable> schedulingExceptionHandler;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private Consumer<t0> workerInitializationExceptionHandler;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private Consumer<t0> workerExecutionExceptionHandler;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private String defaultProcessName;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private int minJobSchedulerId;

        /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
        private l0 tracer;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private long remoteSessionTimeoutMillis = 600000;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private int loggingLevel = 4;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private int maxJobSchedulerId = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private int maxSchedulerLimit = 20;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private int contentUriTriggerWorkersLimit = 8;

        /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
        private boolean markJobsAsImportantWhileForeground = true;

        public final a a() {
            return new a(this);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ra.b getClock() {
            return this.clock;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getContentUriTriggerWorkersLimit() {
            return this.contentUriTriggerWorkersLimit;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDefaultProcessName() {
            return this.defaultProcessName;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Executor getExecutor() {
            return this.executor;
        }

        public final Consumer<Throwable> f() {
            return this.initializationExceptionHandler;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final n getInputMergerFactory() {
            return this.inputMergerFactory;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getLoggingLevel() {
            return this.loggingLevel;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getMarkJobsAsImportantWhileForeground() {
            return this.markJobsAsImportantWhileForeground;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getMaxJobSchedulerId() {
            return this.maxJobSchedulerId;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getMaxSchedulerLimit() {
            return this.maxSchedulerLimit;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final int getMinJobSchedulerId() {
            return this.minJobSchedulerId;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final long getRemoteSessionTimeoutMillis() {
            return this.remoteSessionTimeoutMillis;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final j0 getRunnableScheduler() {
            return this.runnableScheduler;
        }

        public final Consumer<Throwable> o() {
            return this.schedulingExceptionHandler;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final Executor getTaskExecutor() {
            return this.taskExecutor;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final l0 getTracer() {
            return this.tracer;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final h getWorkerContext() {
            return this.workerContext;
        }

        public final Consumer<t0> s() {
            return this.workerExecutionExceptionHandler;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final u0 getWorkerFactory() {
            return this.workerFactory;
        }

        public final Consumer<t0> u() {
            return this.workerInitializationExceptionHandler;
        }
    }

    /* JADX INFO: compiled from: Configuration.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Landroidx/work/a$c;", "", "Landroidx/work/a;", "a", "()Landroidx/work/a;", "workManagerConfiguration", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface c {
        a a();
    }

    public a(C0123a builder) {
        s.i(builder, "builder");
        h workerContext = builder.getWorkerContext();
        Executor executor = builder.getExecutor();
        if (executor == null) {
            executor = workerContext != null ? ra.c.d(workerContext) : null;
            if (executor == null) {
                executor = ra.c.e(false);
            }
        }
        this.executor = executor;
        this.workerCoroutineContext = workerContext == null ? builder.getExecutor() != null ? t1.b(executor) : e1.a() : workerContext;
        this.isUsingDefaultTaskExecutor = builder.getTaskExecutor() == null;
        Executor taskExecutor = builder.getTaskExecutor();
        this.taskExecutor = taskExecutor == null ? ra.c.e(true) : taskExecutor;
        ra.b clock = builder.getClock();
        this.clock = clock == null ? new k0() : clock;
        u0 workerFactory = builder.getWorkerFactory();
        this.workerFactory = workerFactory == null ? g.f64893a : workerFactory;
        n inputMergerFactory = builder.getInputMergerFactory();
        this.inputMergerFactory = inputMergerFactory == null ? y.f64953a : inputMergerFactory;
        j0 runnableScheduler = builder.getRunnableScheduler();
        this.runnableScheduler = runnableScheduler == null ? new d() : runnableScheduler;
        this.minimumLoggingLevel = builder.getLoggingLevel();
        this.minJobSchedulerId = builder.getMinJobSchedulerId();
        this.maxJobSchedulerId = builder.getMaxJobSchedulerId();
        this.maxSchedulerLimit = builder.getMaxSchedulerLimit();
        this.initializationExceptionHandler = builder.f();
        this.schedulingExceptionHandler = builder.o();
        this.workerInitializationExceptionHandler = builder.u();
        this.workerExecutionExceptionHandler = builder.s();
        this.defaultProcessName = builder.getDefaultProcessName();
        this.remoteSessionTimeoutMillis = builder.getRemoteSessionTimeoutMillis();
        this.contentUriTriggerWorkersLimit = builder.getContentUriTriggerWorkersLimit();
        this.isMarkingJobsAsImportantWhileForeground = builder.getMarkJobsAsImportantWhileForeground();
        l0 tracer = builder.getTracer();
        this.tracer = tracer == null ? ra.c.f() : tracer;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ra.b getClock() {
        return this.clock;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getContentUriTriggerWorkersLimit() {
        return this.contentUriTriggerWorkersLimit;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDefaultProcessName() {
        return this.defaultProcessName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Executor getExecutor() {
        return this.executor;
    }

    public final Consumer<Throwable> e() {
        return this.initializationExceptionHandler;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final n getInputMergerFactory() {
        return this.inputMergerFactory;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getMaxJobSchedulerId() {
        return this.maxJobSchedulerId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getMaxSchedulerLimit() {
        return this.maxSchedulerLimit;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getMinJobSchedulerId() {
        return this.minJobSchedulerId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getMinimumLoggingLevel() {
        return this.minimumLoggingLevel;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final j0 getRunnableScheduler() {
        return this.runnableScheduler;
    }

    public final Consumer<Throwable> l() {
        return this.schedulingExceptionHandler;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Executor getTaskExecutor() {
        return this.taskExecutor;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final l0 getTracer() {
        return this.tracer;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final h getWorkerCoroutineContext() {
        return this.workerCoroutineContext;
    }

    public final Consumer<t0> p() {
        return this.workerExecutionExceptionHandler;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final u0 getWorkerFactory() {
        return this.workerFactory;
    }

    public final Consumer<t0> r() {
        return this.workerInitializationExceptionHandler;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getIsMarkingJobsAsImportantWhileForeground() {
        return this.isMarkingJobsAsImportantWhileForeground;
    }
}
