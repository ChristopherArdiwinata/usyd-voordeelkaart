package ra;

import com.adyen.threeds2.R;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WorkRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0010\b&\u0018\u0000 \u00102\u00020\u0001:\u0002\u000b\u000eB'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048G¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068G¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0015¨\u0006\u0017"}, d2 = {"Lra/q0;", "", "Ljava/util/UUID;", "id", "Lza/i0;", "workSpec", "", "", "tags", "<init>", "(Ljava/util/UUID;Lza/i0;Ljava/util/Set;)V", "a", "Ljava/util/UUID;", "()Ljava/util/UUID;", "b", "Lza/i0;", "d", "()Lza/i0;", "c", "Ljava/util/Set;", "()Ljava/util/Set;", "()Ljava/lang/String;", "stringId", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class q0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final UUID id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final za.i0 workSpec;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Set<String> tags;

    /* JADX INFO: compiled from: WorkRequest.kt */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\b\b&\u0018\u0000*\u0012\b\u0000\u0010\u0001*\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0000*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0019\b\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00028\u00002\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00028\u0001¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00028\u0001H ¢\u0006\u0004\b'\u0010&R\"\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010(\u001a\u0004\b)\u0010*R\"\u00101\u001a\u00020+8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010=\u001a\u0002078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R \u0010B\u001a\b\u0012\u0004\u0012\u00020\u001e0>8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010E\u001a\u00028\u00008 X \u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lra/q0$a;", "B", "Lra/q0;", "W", "", "Ljava/lang/Class;", "Landroidx/work/c;", "workerClass", "<init>", "(Ljava/lang/Class;)V", "Ljava/util/UUID;", "id", "k", "(Ljava/util/UUID;)Lra/q0$a;", "Lra/a;", "backoffPolicy", "", "backoffDelay", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "i", "(Lra/a;JLjava/util/concurrent/TimeUnit;)Lra/q0$a;", "Lra/d;", "constraints", "j", "(Lra/d;)Lra/q0$a;", "Landroidx/work/b;", "inputData", "m", "(Landroidx/work/b;)Lra/q0$a;", "", "tag", "a", "(Ljava/lang/String;)Lra/q0$a;", "duration", "l", "(JLjava/util/concurrent/TimeUnit;)Lra/q0$a;", "b", "()Lra/q0;", "c", "Ljava/lang/Class;", "getWorkerClass$work_runtime_release", "()Ljava/lang/Class;", "", "Z", "d", "()Z", "setBackoffCriteriaSet$work_runtime_release", "(Z)V", "backoffCriteriaSet", "Ljava/util/UUID;", "e", "()Ljava/util/UUID;", "setId$work_runtime_release", "(Ljava/util/UUID;)V", "Lza/i0;", "Lza/i0;", "h", "()Lza/i0;", "setWorkSpec$work_runtime_release", "(Lza/i0;)V", "workSpec", "", "Ljava/util/Set;", "f", "()Ljava/util/Set;", "tags", "g", "()Lra/q0$a;", "thisObject", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class a<B extends a<B, ?>, W extends q0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Class<? extends androidx.work.c> workerClass;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean backoffCriteriaSet;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private UUID id;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private za.i0 workSpec;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final Set<String> tags;

        public a(Class<? extends androidx.work.c> workerClass) {
            kotlin.jvm.internal.s.i(workerClass, "workerClass");
            this.workerClass = workerClass;
            UUID uuidRandomUUID = UUID.randomUUID();
            kotlin.jvm.internal.s.h(uuidRandomUUID, "randomUUID(...)");
            this.id = uuidRandomUUID;
            String string = this.id.toString();
            kotlin.jvm.internal.s.h(string, "toString(...)");
            String name = workerClass.getName();
            kotlin.jvm.internal.s.h(name, "getName(...)");
            this.workSpec = new za.i0(string, name);
            String name2 = workerClass.getName();
            kotlin.jvm.internal.s.h(name2, "getName(...)");
            this.tags = a1.g(name2);
        }

        public final B a(String tag) {
            kotlin.jvm.internal.s.i(tag, "tag");
            this.tags.add(tag);
            return (B) g();
        }

        public final W b() {
            W w11 = (W) c();
            d dVar = this.workSpec.constraints;
            boolean z11 = dVar.g() || dVar.getRequiresBatteryNotLow() || dVar.getRequiresCharging() || dVar.getRequiresDeviceIdle();
            za.i0 i0Var = this.workSpec;
            if (i0Var.expedited) {
                if (z11) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (i0Var.initialDelay > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            String traceTag = i0Var.getTraceTag();
            if (traceTag == null) {
                za.i0 i0Var2 = this.workSpec;
                i0Var2.u(q0.INSTANCE.b(i0Var2.workerClassName));
            } else if (traceTag.length() > 127) {
                this.workSpec.u(x60.r.r1(traceTag, 127));
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            kotlin.jvm.internal.s.h(uuidRandomUUID, "randomUUID(...)");
            k(uuidRandomUUID);
            return w11;
        }

        public abstract W c();

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getBackoffCriteriaSet() {
            return this.backoffCriteriaSet;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final UUID getId() {
            return this.id;
        }

        public final Set<String> f() {
            return this.tags;
        }

        public abstract B g();

        /* JADX INFO: renamed from: h, reason: from getter */
        public final za.i0 getWorkSpec() {
            return this.workSpec;
        }

        public final B i(ra.a backoffPolicy, long backoffDelay, TimeUnit timeUnit) {
            kotlin.jvm.internal.s.i(backoffPolicy, "backoffPolicy");
            kotlin.jvm.internal.s.i(timeUnit, "timeUnit");
            this.backoffCriteriaSet = true;
            za.i0 i0Var = this.workSpec;
            i0Var.backoffPolicy = backoffPolicy;
            i0Var.p(timeUnit.toMillis(backoffDelay));
            return (B) g();
        }

        public final B j(d constraints) {
            kotlin.jvm.internal.s.i(constraints, "constraints");
            this.workSpec.constraints = constraints;
            return (B) g();
        }

        public final B k(UUID id2) {
            kotlin.jvm.internal.s.i(id2, "id");
            this.id = id2;
            String string = id2.toString();
            kotlin.jvm.internal.s.h(string, "toString(...)");
            this.workSpec = new za.i0(string, this.workSpec);
            return (B) g();
        }

        public B l(long duration, TimeUnit timeUnit) {
            kotlin.jvm.internal.s.i(timeUnit, "timeUnit");
            this.workSpec.initialDelay = timeUnit.toMillis(duration);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.workSpec.initialDelay) {
                return (B) g();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        public final B m(androidx.work.b inputData) {
            kotlin.jvm.internal.s.i(inputData, "inputData");
            this.workSpec.input = inputData;
            return (B) g();
        }
    }

    /* JADX INFO: renamed from: ra.q0$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WorkRequest.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lra/q0$b;", "", "<init>", "()V", "", "workerClassName", "b", "(Ljava/lang/String;)Ljava/lang/String;", "", "DEFAULT_BACKOFF_DELAY_MILLIS", "J", "MAX_BACKOFF_MILLIS", "MIN_BACKOFF_MILLIS", "", "MAX_TRACE_SPAN_LENGTH", "I", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String workerClassName) {
            List listP0 = x60.r.P0(workerClassName, new String[]{"."}, false, 0, 6, null);
            String str = listP0.size() == 1 ? (String) listP0.get(0) : (String) kotlin.collections.u.E0(listP0);
            return str.length() <= 127 ? str : x60.r.r1(str, 127);
        }

        private Companion() {
        }
    }

    public q0(UUID id2, za.i0 workSpec, Set<String> tags) {
        kotlin.jvm.internal.s.i(id2, "id");
        kotlin.jvm.internal.s.i(workSpec, "workSpec");
        kotlin.jvm.internal.s.i(tags, "tags");
        this.id = id2;
        this.workSpec = workSpec;
        this.tags = tags;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public UUID getId() {
        return this.id;
    }

    public final String b() {
        String string = getId().toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    public final Set<String> c() {
        return this.tags;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final za.i0 getWorkSpec() {
        return this.workSpec;
    }
}
