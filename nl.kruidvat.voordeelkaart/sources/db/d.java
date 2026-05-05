package db;

import android.content.Context;
import com.adyen.threeds2.R;
import db.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t0;
import l30.j0;
import x60.r;

/* JADX INFO: compiled from: PayKitAnalytics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 *2\u00020\u0001:\u000302\u0018BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000e\"\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u0015J\r\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u0015J\u0015\u0010 \u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u0004\u0018\u00010\u000f2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J-\u0010*\u001a\u00060)R\u00020\u00002\u0006\u0010&\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010\"2\b\u0010(\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b*\u0010+J\u0019\u0010.\u001a\u00060)R\u00020\u00002\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00105R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0014\u00106\u001a\u0004\b7\u00108R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00109R\"\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130;0:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010<R\u001c\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000f0:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010<R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010DR\u0016\u0010H\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010G¨\u0006I"}, d2 = {"Ldb/d;", "", "Landroid/content/Context;", "context", "Ldb/b;", "options", "Lub/b;", "cashAppLogger", "Lgb/b;", "sqLiteHelper", "Lfb/b;", "entriesDataSource", "Ldb/a;", "logger", "", "Leb/b;", "initialDeliveryHandlers", "<init>", "(Landroid/content/Context;Ldb/b;Lub/b;Lgb/b;Lfb/b;Ldb/a;[Leb/b;)V", "Ll30/j0;", "e", "()V", "d", "h", "c", "", "blocking", "o", "(Z)V", "n", "m", "handler", "j", "(Leb/b;)V", "", "deliverableType", "f", "(Ljava/lang/String;)Leb/b;", "type", "content", "metaData", "Ldb/d$c;", "l", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ldb/d$c;", "Leb/a;", "deliverable", "k", "(Leb/a;)Ldb/d$c;", "a", "Landroid/content/Context;", "b", "Ldb/b;", "Lub/b;", "Lgb/b;", "Lfb/b;", "g", "()Lfb/b;", "Ldb/a;", "", "Ljava/util/concurrent/FutureTask;", "Ljava/util/List;", "deliveryTasks", "deliveryHandlers", "Ljava/util/concurrent/ExecutorService;", "i", "Ljava/util/concurrent/ExecutorService;", "executor", "Ljava/util/concurrent/ScheduledExecutorService;", "Ljava/util/concurrent/ScheduledExecutorService;", "scheduler", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "shouldShutdown", "analytics-core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AnalyticsOptions options;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ub.b cashAppLogger;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final gb.b sqLiteHelper;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final fb.b entriesDataSource;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final a logger;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<FutureTask<j0>> deliveryTasks;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private List<eb.b> deliveryHandlers;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ExecutorService executor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private ScheduledExecutorService scheduler;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private AtomicBoolean shouldShutdown;

    /* JADX INFO: compiled from: PayKitAnalytics.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ldb/d$b;", "Ljava/util/concurrent/FutureTask;", "Ll30/j0;", "Lfb/b;", "dataSource", "", "Leb/b;", "handlers", "Ldb/a;", "logger", "<init>", "(Lfb/b;Ljava/util/List;Ldb/a;)V", "analytics-core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b extends FutureTask<j0> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(fb.b dataSource, List<? extends eb.b> handlers, a logger) {
            super(new eb.d(dataSource, handlers, logger));
            s.i(dataSource, "dataSource");
            s.i(handlers, "handlers");
            s.i(logger, "logger");
        }
    }

    /* JADX INFO: compiled from: PayKitAnalytics.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ldb/d$c;", "Ljava/util/concurrent/FutureTask;", "", "", "type", "content", "metaData", "<init>", "(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "analytics-core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class c extends FutureTask<Long> {
        public c(final String str, final String str2, final String str3) {
            super(new Callable() { // from class: db.e
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return d.c.b(str, str2, dVar, str3);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Long b(String str, String str2, d this$0, String str3) {
            s.i(this$0, "this$0");
            if (str == null || str2 == null) {
                a.b(this$0.logger, "PayKitAnalytics", "All deliverable must provide not null values for type and content.", null, 4, null);
                return null;
            }
            long jG = this$0.getEntriesDataSource().g(str, str2, str3);
            if (jG > 0) {
                a aVar = this$0.logger;
                t0 t0Var = t0.f45130a;
                String str4 = String.format("%s scheduled for delivery. id: %d", Arrays.copyOf(new Object[]{str, Long.valueOf(jG)}, 2));
                s.h(str4, "format(format, *args)");
                aVar.c("PayKitAnalytics", str4);
                return Long.valueOf(jG);
            }
            a aVar2 = this$0.logger;
            t0 t0Var2 = t0.f45130a;
            String str5 = String.format("%s NOT scheduled for delivery!", Arrays.copyOf(new Object[]{str}, 1));
            s.h(str5, "format(format, *args)");
            a.b(aVar2, "PayKitAnalytics", str5, null, 4, null);
            return null;
        }
    }

    public d(Context context, AnalyticsOptions options, ub.b cashAppLogger, gb.b sqLiteHelper, fb.b entriesDataSource, a logger, eb.b... initialDeliveryHandlers) {
        s.i(context, "context");
        s.i(options, "options");
        s.i(cashAppLogger, "cashAppLogger");
        s.i(sqLiteHelper, "sqLiteHelper");
        s.i(entriesDataSource, "entriesDataSource");
        s.i(logger, "logger");
        s.i(initialDeliveryHandlers, "initialDeliveryHandlers");
        this.context = context;
        this.options = options;
        this.cashAppLogger = cashAppLogger;
        this.sqLiteHelper = sqLiteHelper;
        this.entriesDataSource = entriesDataSource;
        this.logger = logger;
        this.deliveryTasks = new ArrayList();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(initialDeliveryHandlers.length);
        for (eb.b bVar : initialDeliveryHandlers) {
            arrayList.add(bVar);
            j(bVar);
            arrayList2.add(j0.f45804a);
        }
        this.deliveryHandlers = arrayList;
        this.shouldShutdown = new AtomicBoolean(false);
        this.entriesDataSource.i();
        d();
        e();
        this.logger.c("PayKitAnalytics", "Initialization completed.");
    }

    private final void c() {
        Iterator<FutureTask<j0>> it = this.deliveryTasks.iterator();
        while (it.hasNext()) {
            FutureTask<j0> next = it.next();
            if (next.isCancelled() || next.isDone()) {
                this.logger.c("PayKitAnalytics", "Removing task from queue: " + next + " (canceled=" + next.isCancelled() + ", done=" + next.isDone() + ")");
                it.remove();
            }
        }
    }

    private final void d() {
        j0 j0Var;
        ExecutorService executorService = this.executor;
        if (executorService != null) {
            if (executorService.isTerminated() | executorService.isShutdown()) {
                this.logger.d("PayKitAnalytics", "Recreating executor service after previous one was found to be shutdown.");
                this.executor = Executors.newSingleThreadExecutor();
            }
            j0Var = j0.f45804a;
        } else {
            j0Var = null;
        }
        if (j0Var == null) {
            this.logger.c("PayKitAnalytics", "Creating executor service.");
            this.executor = Executors.newSingleThreadExecutor();
        }
    }

    private final void e() {
        j0 j0Var;
        ScheduledExecutorService scheduledExecutorService = this.scheduler;
        if (scheduledExecutorService != null) {
            if (scheduledExecutorService.isTerminated() | scheduledExecutorService.isShutdown()) {
                this.logger.d("PayKitAnalytics", "Recreating scheduler service after previous one was found to be shutdown.");
                h();
            }
            j0Var = j0.f45804a;
        } else {
            j0Var = null;
        }
        if (j0Var == null) {
            this.logger.c("PayKitAnalytics", "Creating scheduler service.");
            h();
        }
    }

    private final void h() {
        this.shouldShutdown.set(false);
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        a aVar = this.logger;
        String str = String.format(Locale.US, "Initializing scheduled executor service | delay:%ds, interval:%ds", Arrays.copyOf(new Object[]{Long.valueOf(y60.b.z(this.options.getDelay())), Long.valueOf(y60.b.z(this.options.getInterval()))}, 2));
        s.h(str, "format(locale, this, *args)");
        aVar.c("PayKitAnalytics", str);
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new Runnable() { // from class: db.c
            @Override // java.lang.Runnable
            public final void run() {
                d.i(this.f23758a);
            }
        }, y60.b.z(this.options.getDelay()), y60.b.z(this.options.getInterval()), TimeUnit.SECONDS);
        this.scheduler = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(d this$0) {
        s.i(this$0, "this$0");
        if (this$0.shouldShutdown.compareAndSet(true, false)) {
            this$0.n();
        } else {
            this$0.o(false);
        }
    }

    private final void n() {
        ExecutorService executorService = this.executor;
        if (executorService != null) {
            executorService.shutdown();
            this.logger.c("PayKitAnalytics", "Executor service shutdown.");
        }
        ScheduledExecutorService scheduledExecutorService = this.scheduler;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
            this.logger.c("PayKitAnalytics", "Scheduled executor service shutdown.");
        }
        if (!this.deliveryTasks.isEmpty()) {
            this.deliveryTasks.clear();
            this.logger.c("PayKitAnalytics", "FutureTask list cleared.");
        }
        this.sqLiteHelper.close();
        this.logger.c("PayKitAnalytics", "Shutdown completed.");
    }

    private final synchronized void o(boolean blocking) {
        this.logger.c("PayKitAnalytics", "startDelivery(" + blocking + ")");
        d();
        c();
        b bVar = new b(this.entriesDataSource, this.deliveryHandlers, this.logger);
        this.deliveryTasks.add(bVar);
        ExecutorService executorService = this.executor;
        s.f(executorService);
        executorService.execute(bVar);
        if (blocking) {
            try {
                bVar.get();
            } catch (InterruptedException unused) {
                this.logger.d("PayKitAnalytics", "Blocking Delivery task interrupted");
            } catch (ExecutionException unused2) {
                this.logger.d("PayKitAnalytics", "Could not execute blocking delivery task");
            }
        }
    }

    public final eb.b f(String deliverableType) {
        Object next;
        Iterator<T> it = this.deliveryHandlers.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (r.H(((eb.b) next).c(), deliverableType, true)) {
                break;
            }
        }
        return (eb.b) next;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final fb.b getEntriesDataSource() {
        return this.entriesDataSource;
    }

    public final synchronized void j(eb.b handler) {
        try {
            s.i(handler, "handler");
            eb.b bVarF = f(handler.c());
            if (bVarF == null) {
                handler.f(this.entriesDataSource, this.logger);
                this.deliveryHandlers.add(handler);
                a aVar = this.logger;
                String str = String.format(Locale.US, "Registering %s as delivery handler for %s", Arrays.copyOf(new Object[]{handler.getClass().getSimpleName(), handler.c()}, 2));
                s.h(str, "format(locale, this, *args)");
                aVar.c("PayKitAnalytics", str);
            } else {
                a aVar2 = this.logger;
                String str2 = String.format(Locale.US, "Handler for %s deliverable is already registered: %s", Arrays.copyOf(new Object[]{handler.c(), bVarF.getClass()}, 2));
                s.h(str2, "format(locale, this, *args)");
                aVar2.d("PayKitAnalytics", str2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized c k(eb.a deliverable) {
        s.i(deliverable, "deliverable");
        return l(deliverable.getType(), deliverable.getContent(), deliverable.a());
    }

    public final synchronized c l(String type, String content, String metaData) {
        c cVar;
        s.i(type, "type");
        e();
        d();
        eb.b bVarF = f(type);
        if (bVarF == null || !r.H(bVarF.c(), type, true)) {
            String str = "No registered handler for deliverable of type: " + type;
            a.b(this.logger, "PayKitAnalytics", str, null, 4, null);
            throw new IllegalArgumentException(str);
        }
        this.logger.c("PayKitAnalytics", "Scheduling " + type + " for delivery --- " + content);
        cVar = new c(type, content, metaData);
        ExecutorService executorService = this.executor;
        s.f(executorService);
        executorService.execute(cVar);
        return cVar;
    }

    public final void m() {
        this.shouldShutdown.set(true);
        this.logger.c("PayKitAnalytics", "Scheduled shutdown.");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ d(Context context, AnalyticsOptions analyticsOptions, ub.b bVar, gb.b bVar2, fb.b bVar3, a aVar, eb.b[] bVarArr, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        gb.b bVar4 = (i11 & 8) != 0 ? new gb.b(context, analyticsOptions) : bVar2;
        this(context, analyticsOptions, bVar, bVar4, (i11 & 16) != 0 ? new gb.a(bVar4, analyticsOptions, bVar, null, 8, null) : bVar3, (i11 & 32) != 0 ? new a(analyticsOptions, bVar) : aVar, bVarArr);
    }
}
