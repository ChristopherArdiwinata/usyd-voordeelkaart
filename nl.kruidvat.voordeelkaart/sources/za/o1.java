package za;

import ab.NetworkRequestCompat;
import androidx.work.b;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ra.o0;
import za.i0;

/* JADX INFO: compiled from: WorkSpecDao_Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 Q2\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n0\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001a2\u0006\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u001dJ\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001a2\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\u001dJ\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u001a2\u0006\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\u001dJ\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110\u001a2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00110\u001aH\u0016¢\u0006\u0004\b-\u0010.J\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00110\u001a2\u0006\u0010/\u001a\u00020)H\u0016¢\u0006\u0004\b0\u0010,J\u0015\u00101\u001a\b\u0012\u0004\u0012\u00020\u00110\u001aH\u0016¢\u0006\u0004\b1\u0010.J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110\u001aH\u0016¢\u0006\u0004\b2\u0010.J\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\u00110\u001a2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020)H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010<\u001a\u00020)2\u0006\u0010;\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b@\u0010:J\u001f\u0010B\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010A\u001a\u00020\u000fH\u0016¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010D\u001a\u000203H\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\bG\u0010?J\u0017\u0010H\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\bH\u0010?J\u001f\u0010J\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010I\u001a\u00020)H\u0016¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010L\u001a\u000203H\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020)H\u0016¢\u0006\u0004\bO\u00108J\u001f\u0010Q\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010P\u001a\u00020)H\u0016¢\u0006\u0004\bQ\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010RR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00110S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010TR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00110V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010W¨\u0006Y"}, d2 = {"Lza/o1;", "Lza/j0;", "Lu9/t;", "__db", "<init>", "(Lu9/t;)V", "Lfa/b;", "_connection", "Lf2/a;", "", "", "_map", "Ll30/j0;", "i0", "(Lfa/b;Lf2/a;)V", "Landroidx/work/b;", "g0", "Lza/i0;", "workSpec", "j", "(Lza/i0;)V", "p", "id", "i", "(Ljava/lang/String;)Lza/i0;", "name", "", "Lza/i0$b;", "r", "(Ljava/lang/String;)Ljava/util/List;", "Lra/o0$c;", "g", "(Ljava/lang/String;)Lra/o0$c;", "Lza/i0$c;", "m", "l", "f", "Li70/g;", "", "s", "()Li70/g;", "", "schedulerLimit", "t", "(I)Ljava/util/List;", "x", "()Ljava/util/List;", "maxLimit", "n", "e", "w", "", "startingAt", "c", "(J)Ljava/util/List;", "A", "()I", "a", "(Ljava/lang/String;)V", "state", "h", "(Lra/o0$c;Ljava/lang/String;)I", "k", "(Ljava/lang/String;)I", "b", "output", "u", "(Ljava/lang/String;Landroidx/work/b;)V", "enqueueTime", "v", "(Ljava/lang/String;J)V", "z", "y", "overrideGeneration", "B", "(Ljava/lang/String;I)V", "startTime", "q", "(Ljava/lang/String;J)I", "o", "stopReason", "d", "Lu9/t;", "Lu9/f;", "Lu9/f;", "__insertAdapterOfWorkSpec", "Lu9/e;", "Lu9/e;", "__updateAdapterOfWorkSpec", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o1 implements j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final u9.t __db;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u9.f<i0> __insertAdapterOfWorkSpec;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final u9.e<i0> __updateAdapterOfWorkSpec;

    /* JADX INFO: compiled from: WorkSpecDao_Impl.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"za/o1$a", "Lu9/f;", "Lza/i0;", "", "b", "()Ljava/lang/String;", "Lfa/d;", "statement", "entity", "Ll30/j0;", "d", "(Lfa/d;Lza/i0;)V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends u9.f<i0> {
        a() {
        }

        @Override // u9.f
        protected String b() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`backoff_on_system_interruptions`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // u9.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(fa.d statement, i0 entity) {
            kotlin.jvm.internal.s.i(statement, "statement");
            kotlin.jvm.internal.s.i(entity, "entity");
            statement.T(1, entity.id);
            statement.q(2, w1.k(entity.state));
            statement.T(3, entity.workerClassName);
            statement.T(4, entity.inputMergerClassName);
            b.Companion companion = androidx.work.b.INSTANCE;
            statement.t(5, companion.e(entity.input));
            statement.t(6, companion.e(entity.output));
            statement.q(7, entity.initialDelay);
            statement.q(8, entity.intervalDuration);
            statement.q(9, entity.flexDuration);
            statement.q(10, entity.runAttemptCount);
            statement.q(11, w1.a(entity.backoffPolicy));
            statement.q(12, entity.backoffDelayDuration);
            statement.q(13, entity.lastEnqueueTime);
            statement.q(14, entity.minimumRetentionDuration);
            statement.q(15, entity.scheduleRequestedAt);
            statement.q(16, entity.expedited ? 1L : 0L);
            statement.q(17, w1.i(entity.outOfQuotaPolicy));
            statement.q(18, entity.getPeriodCount());
            statement.q(19, entity.getGeneration());
            statement.q(20, entity.getNextScheduleTimeOverride());
            statement.q(21, entity.getNextScheduleTimeOverrideGeneration());
            statement.q(22, entity.getStopReason());
            String traceTag = entity.getTraceTag();
            if (traceTag == null) {
                statement.v(23);
            } else {
                statement.T(23, traceTag);
            }
            Boolean backOffOnSystemInterruptions = entity.getBackOffOnSystemInterruptions();
            if ((backOffOnSystemInterruptions != null ? Integer.valueOf(backOffOnSystemInterruptions.booleanValue() ? 1 : 0) : null) == null) {
                statement.v(24);
            } else {
                statement.q(24, r0.intValue());
            }
            ra.d dVar = entity.constraints;
            statement.q(25, w1.h(dVar.getRequiredNetworkType()));
            statement.t(26, w1.c(dVar.getRequiredNetworkRequestCompat()));
            statement.q(27, dVar.getRequiresCharging() ? 1L : 0L);
            statement.q(28, dVar.getRequiresDeviceIdle() ? 1L : 0L);
            statement.q(29, dVar.getRequiresBatteryNotLow() ? 1L : 0L);
            statement.q(30, dVar.getRequiresStorageNotLow() ? 1L : 0L);
            statement.q(31, dVar.getContentTriggerUpdateDelayMillis());
            statement.q(32, dVar.getContentTriggerMaxDelayMillis());
            statement.t(33, w1.j(dVar.c()));
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"za/o1$b", "Lu9/e;", "Lza/i0;", "", "b", "()Ljava/lang/String;", "Lfa/d;", "statement", "entity", "Ll30/j0;", "d", "(Lfa/d;Lza/i0;)V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends u9.e<i0> {
        b() {
        }

        @Override // u9.e
        protected String b() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`backoff_on_system_interruptions` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // u9.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(fa.d statement, i0 entity) {
            kotlin.jvm.internal.s.i(statement, "statement");
            kotlin.jvm.internal.s.i(entity, "entity");
            statement.T(1, entity.id);
            statement.q(2, w1.k(entity.state));
            statement.T(3, entity.workerClassName);
            statement.T(4, entity.inputMergerClassName);
            b.Companion companion = androidx.work.b.INSTANCE;
            statement.t(5, companion.e(entity.input));
            statement.t(6, companion.e(entity.output));
            statement.q(7, entity.initialDelay);
            statement.q(8, entity.intervalDuration);
            statement.q(9, entity.flexDuration);
            statement.q(10, entity.runAttemptCount);
            statement.q(11, w1.a(entity.backoffPolicy));
            statement.q(12, entity.backoffDelayDuration);
            statement.q(13, entity.lastEnqueueTime);
            statement.q(14, entity.minimumRetentionDuration);
            statement.q(15, entity.scheduleRequestedAt);
            statement.q(16, entity.expedited ? 1L : 0L);
            statement.q(17, w1.i(entity.outOfQuotaPolicy));
            statement.q(18, entity.getPeriodCount());
            statement.q(19, entity.getGeneration());
            statement.q(20, entity.getNextScheduleTimeOverride());
            statement.q(21, entity.getNextScheduleTimeOverrideGeneration());
            statement.q(22, entity.getStopReason());
            String traceTag = entity.getTraceTag();
            if (traceTag == null) {
                statement.v(23);
            } else {
                statement.T(23, traceTag);
            }
            Boolean backOffOnSystemInterruptions = entity.getBackOffOnSystemInterruptions();
            if ((backOffOnSystemInterruptions != null ? Integer.valueOf(backOffOnSystemInterruptions.booleanValue() ? 1 : 0) : null) == null) {
                statement.v(24);
            } else {
                statement.q(24, r0.intValue());
            }
            ra.d dVar = entity.constraints;
            statement.q(25, w1.h(dVar.getRequiredNetworkType()));
            statement.t(26, w1.c(dVar.getRequiredNetworkRequestCompat()));
            statement.q(27, dVar.getRequiresCharging() ? 1L : 0L);
            statement.q(28, dVar.getRequiresDeviceIdle() ? 1L : 0L);
            statement.q(29, dVar.getRequiresBatteryNotLow() ? 1L : 0L);
            statement.q(30, dVar.getRequiresStorageNotLow() ? 1L : 0L);
            statement.q(31, dVar.getContentTriggerUpdateDelayMillis());
            statement.q(32, dVar.getContentTriggerMaxDelayMillis());
            statement.t(33, w1.j(dVar.c()));
            statement.T(34, entity.id);
        }
    }

    /* JADX INFO: renamed from: za.o1$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WorkSpecDao_Impl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lza/o1$c;", "", "<init>", "()V", "", "Lg40/d;", "a", "()Ljava/util/List;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<g40.d<?>> a() {
            return kotlin.collections.u.n();
        }

        private Companion() {
        }
    }

    public o1(u9.t __db) {
        kotlin.jvm.internal.s.i(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfWorkSpec = new a();
        this.__updateAdapterOfWorkSpec = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int A0(String str, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.T(1, str2);
            dVarP1.K1();
            return aa.k.a(_connection);
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B0(o1 o1Var, i0 i0Var, fa.b _connection) throws Exception {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        o1Var.__insertAdapterOfWorkSpec.c(_connection, i0Var);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int C0(String str, long j11, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.q(1, j11);
            dVarP1.T(2, str2);
            dVarP1.K1();
            return aa.k.a(_connection);
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int D0(String str, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.K1();
            return aa.k.a(_connection);
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E0(String str, String str2, int i11, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.T(1, str2);
            dVarP1.q(2, i11);
            dVarP1.K1();
            dVarP1.close();
            return l30.j0.f45804a;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int F0(String str, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.T(1, str2);
            dVarP1.K1();
            return aa.k.a(_connection);
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int G0(String str, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.T(1, str2);
            dVarP1.K1();
            return aa.k.a(_connection);
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H0(String str, long j11, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.q(1, j11);
            dVarP1.T(2, str2);
            dVarP1.K1();
            dVarP1.close();
            return l30.j0.f45804a;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I0(String str, androidx.work.b bVar, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.t(1, androidx.work.b.INSTANCE.e(bVar));
            dVarP1.T(2, str2);
            dVarP1.K1();
            dVarP1.close();
            return l30.j0.f45804a;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int J0(String str, o0.c cVar, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.q(1, w1.k(cVar));
            dVarP1.T(2, str2);
            dVarP1.K1();
            return aa.k.a(_connection);
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K0(String str, int i11, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.q(1, i11);
            dVarP1.T(2, str2);
            dVarP1.K1();
            dVarP1.close();
            return l30.j0.f45804a;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L0(o1 o1Var, i0 i0Var, fa.b _connection) throws Exception {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        o1Var.__updateAdapterOfWorkSpec.c(_connection, i0Var);
        return l30.j0.f45804a;
    }

    private final void g0(final fa.b _connection, f2.a<String, List<androidx.work.b>> _map) {
        Set<String> setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.getSize() > 999) {
            aa.i.a(_map, true, new z30.l() { // from class: za.u0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return o1.h0(this.f92259a, _connection, (f2.a) obj);
                }
            });
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        aa.p.a(sb2, setKeySet.size());
        sb2.append(")");
        String string = sb2.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        fa.d dVarP1 = _connection.P1(string);
        Iterator<String> it = setKeySet.iterator();
        int i11 = 1;
        while (it.hasNext()) {
            dVarP1.T(i11, it.next());
            i11++;
        }
        try {
            int iC = aa.l.c(dVarP1, "work_spec_id");
            if (iC == -1) {
                return;
            }
            while (dVarP1.K1()) {
                List<androidx.work.b> list = _map.get(dVarP1.s1(iC));
                if (list != null) {
                    list.add(androidx.work.b.INSTANCE.a(dVarP1.getBlob(0)));
                }
            }
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h0(o1 o1Var, fa.b bVar, f2.a _tmpMap) {
        kotlin.jvm.internal.s.i(_tmpMap, "_tmpMap");
        o1Var.g0(bVar, _tmpMap);
        return l30.j0.f45804a;
    }

    private final void i0(final fa.b _connection, f2.a<String, List<String>> _map) {
        Set<String> setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.getSize() > 999) {
            aa.i.a(_map, true, new z30.l() { // from class: za.w0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return o1.j0(this.f92270a, _connection, (f2.a) obj);
                }
            });
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        aa.p.a(sb2, setKeySet.size());
        sb2.append(")");
        String string = sb2.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        fa.d dVarP1 = _connection.P1(string);
        Iterator<String> it = setKeySet.iterator();
        int i11 = 1;
        while (it.hasNext()) {
            dVarP1.T(i11, it.next());
            i11++;
        }
        try {
            int iC = aa.l.c(dVarP1, "work_spec_id");
            if (iC == -1) {
                return;
            }
            while (dVarP1.K1()) {
                List<String> list = _map.get(dVarP1.s1(iC));
                if (list != null) {
                    list.add(dVarP1.s1(0));
                }
            }
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j0(o1 o1Var, fa.b bVar, f2.a _tmpMap) {
        kotlin.jvm.internal.s.i(_tmpMap, "_tmpMap");
        o1Var.i0(bVar, _tmpMap);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int k0(String str, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            return dVarP1.K1() ? (int) dVarP1.getLong(0) : 0;
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l0(String str, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.T(1, str2);
            dVarP1.K1();
            dVarP1.close();
            return l30.j0.f45804a;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List m0(String str, int i11, fa.b _connection) {
        int i12;
        Integer numValueOf;
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.q(1, i11);
            int iD = aa.l.d(dVarP1, "id");
            int iD2 = aa.l.d(dVarP1, "state");
            int iD3 = aa.l.d(dVarP1, "worker_class_name");
            int iD4 = aa.l.d(dVarP1, "input_merger_class_name");
            int iD5 = aa.l.d(dVarP1, "input");
            int iD6 = aa.l.d(dVarP1, "output");
            int iD7 = aa.l.d(dVarP1, "initial_delay");
            int iD8 = aa.l.d(dVarP1, "interval_duration");
            int iD9 = aa.l.d(dVarP1, "flex_duration");
            int iD10 = aa.l.d(dVarP1, "run_attempt_count");
            int iD11 = aa.l.d(dVarP1, "backoff_policy");
            int iD12 = aa.l.d(dVarP1, "backoff_delay_duration");
            int iD13 = aa.l.d(dVarP1, "last_enqueue_time");
            int iD14 = aa.l.d(dVarP1, "minimum_retention_duration");
            int iD15 = aa.l.d(dVarP1, "schedule_requested_at");
            int iD16 = aa.l.d(dVarP1, "run_in_foreground");
            int iD17 = aa.l.d(dVarP1, "out_of_quota_policy");
            int iD18 = aa.l.d(dVarP1, "period_count");
            int iD19 = aa.l.d(dVarP1, "generation");
            int iD20 = aa.l.d(dVarP1, "next_schedule_time_override");
            int iD21 = aa.l.d(dVarP1, "next_schedule_time_override_generation");
            int iD22 = aa.l.d(dVarP1, "stop_reason");
            int iD23 = aa.l.d(dVarP1, "trace_tag");
            int iD24 = aa.l.d(dVarP1, "backoff_on_system_interruptions");
            int iD25 = aa.l.d(dVarP1, "required_network_type");
            int iD26 = aa.l.d(dVarP1, "required_network_request");
            int iD27 = aa.l.d(dVarP1, "requires_charging");
            int iD28 = aa.l.d(dVarP1, "requires_device_idle");
            int iD29 = aa.l.d(dVarP1, "requires_battery_not_low");
            int iD30 = aa.l.d(dVarP1, "requires_storage_not_low");
            int iD31 = aa.l.d(dVarP1, "trigger_content_update_delay");
            int iD32 = aa.l.d(dVarP1, "trigger_max_content_delay");
            int iD33 = aa.l.d(dVarP1, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (dVarP1.K1()) {
                String strS1 = dVarP1.s1(iD);
                int i13 = iD13;
                int i14 = iD14;
                o0.c cVarG = w1.g((int) dVarP1.getLong(iD2));
                String strS12 = dVarP1.s1(iD3);
                String strS13 = dVarP1.s1(iD4);
                byte[] blob = dVarP1.getBlob(iD5);
                b.Companion companion = androidx.work.b.INSTANCE;
                androidx.work.b bVarA = companion.a(blob);
                androidx.work.b bVarA2 = companion.a(dVarP1.getBlob(iD6));
                long j11 = dVarP1.getLong(iD7);
                long j12 = dVarP1.getLong(iD8);
                long j13 = dVarP1.getLong(iD9);
                int i15 = (int) dVarP1.getLong(iD10);
                int i16 = iD;
                int i17 = iD2;
                ra.a aVarD = w1.d((int) dVarP1.getLong(iD11));
                long j14 = dVarP1.getLong(iD12);
                long j15 = dVarP1.getLong(i13);
                long j16 = dVarP1.getLong(i14);
                int i18 = iD15;
                long j17 = dVarP1.getLong(i18);
                iD15 = i18;
                int i19 = iD16;
                int i21 = iD3;
                boolean z11 = ((int) dVarP1.getLong(i19)) != 0;
                int i22 = iD17;
                int i23 = iD4;
                ra.f0 f0VarF = w1.f((int) dVarP1.getLong(i22));
                int i24 = iD18;
                int i25 = (int) dVarP1.getLong(i24);
                int i26 = iD19;
                int i27 = (int) dVarP1.getLong(i26);
                int i28 = iD20;
                long j18 = dVarP1.getLong(i28);
                int i29 = iD21;
                int i31 = (int) dVarP1.getLong(i29);
                iD21 = i29;
                int i32 = iD22;
                int i33 = (int) dVarP1.getLong(i32);
                int i34 = iD23;
                Boolean boolValueOf = null;
                String strS14 = dVarP1.isNull(i34) ? null : dVarP1.s1(i34);
                int i35 = iD24;
                if (dVarP1.isNull(i35)) {
                    i12 = i34;
                    iD22 = i32;
                    numValueOf = null;
                } else {
                    i12 = i34;
                    iD22 = i32;
                    numValueOf = Integer.valueOf((int) dVarP1.getLong(i35));
                }
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                Boolean bool = boolValueOf;
                int i36 = iD25;
                ra.x xVarE = w1.e((int) dVarP1.getLong(i36));
                int i37 = iD26;
                NetworkRequestCompat networkRequestCompatL = w1.l(dVarP1.getBlob(i37));
                int i38 = iD27;
                boolean z12 = ((int) dVarP1.getLong(i38)) != 0;
                int i39 = iD28;
                boolean z13 = ((int) dVarP1.getLong(i39)) != 0;
                int i41 = iD29;
                boolean z14 = ((int) dVarP1.getLong(i41)) != 0;
                iD29 = i41;
                int i42 = iD30;
                int i43 = iD31;
                int i44 = iD32;
                iD31 = i43;
                int i45 = iD33;
                arrayList.add(new i0(strS1, cVarG, strS12, strS13, bVarA, bVarA2, j11, j12, j13, new ra.d(networkRequestCompatL, xVarE, z12, z13, z14, ((int) dVarP1.getLong(i42)) != 0, dVarP1.getLong(i43), dVarP1.getLong(i44), w1.b(dVarP1.getBlob(i45))), i15, aVarD, j14, j15, j16, j17, z11, f0VarF, i25, i27, j18, i31, i33, strS14, bool));
                iD28 = i39;
                iD4 = i23;
                iD17 = i22;
                iD18 = i24;
                iD19 = i26;
                iD20 = i28;
                iD23 = i12;
                iD24 = i35;
                iD25 = i36;
                iD26 = i37;
                iD27 = i38;
                iD33 = i45;
                iD32 = i44;
                iD30 = i42;
                iD = i16;
                iD13 = i13;
                iD14 = i14;
                iD2 = i17;
                iD3 = i21;
                iD16 = i19;
            }
            dVarP1.close();
            return arrayList;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n0(String str, int i11, fa.b _connection) {
        int i12;
        Integer numValueOf;
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.q(1, i11);
            int iD = aa.l.d(dVarP1, "id");
            int iD2 = aa.l.d(dVarP1, "state");
            int iD3 = aa.l.d(dVarP1, "worker_class_name");
            int iD4 = aa.l.d(dVarP1, "input_merger_class_name");
            int iD5 = aa.l.d(dVarP1, "input");
            int iD6 = aa.l.d(dVarP1, "output");
            int iD7 = aa.l.d(dVarP1, "initial_delay");
            int iD8 = aa.l.d(dVarP1, "interval_duration");
            int iD9 = aa.l.d(dVarP1, "flex_duration");
            int iD10 = aa.l.d(dVarP1, "run_attempt_count");
            int iD11 = aa.l.d(dVarP1, "backoff_policy");
            int iD12 = aa.l.d(dVarP1, "backoff_delay_duration");
            int iD13 = aa.l.d(dVarP1, "last_enqueue_time");
            int iD14 = aa.l.d(dVarP1, "minimum_retention_duration");
            int iD15 = aa.l.d(dVarP1, "schedule_requested_at");
            int iD16 = aa.l.d(dVarP1, "run_in_foreground");
            int iD17 = aa.l.d(dVarP1, "out_of_quota_policy");
            int iD18 = aa.l.d(dVarP1, "period_count");
            int iD19 = aa.l.d(dVarP1, "generation");
            int iD20 = aa.l.d(dVarP1, "next_schedule_time_override");
            int iD21 = aa.l.d(dVarP1, "next_schedule_time_override_generation");
            int iD22 = aa.l.d(dVarP1, "stop_reason");
            int iD23 = aa.l.d(dVarP1, "trace_tag");
            int iD24 = aa.l.d(dVarP1, "backoff_on_system_interruptions");
            int iD25 = aa.l.d(dVarP1, "required_network_type");
            int iD26 = aa.l.d(dVarP1, "required_network_request");
            int iD27 = aa.l.d(dVarP1, "requires_charging");
            int iD28 = aa.l.d(dVarP1, "requires_device_idle");
            int iD29 = aa.l.d(dVarP1, "requires_battery_not_low");
            int iD30 = aa.l.d(dVarP1, "requires_storage_not_low");
            int iD31 = aa.l.d(dVarP1, "trigger_content_update_delay");
            int iD32 = aa.l.d(dVarP1, "trigger_max_content_delay");
            int iD33 = aa.l.d(dVarP1, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (dVarP1.K1()) {
                String strS1 = dVarP1.s1(iD);
                int i13 = iD13;
                int i14 = iD14;
                o0.c cVarG = w1.g((int) dVarP1.getLong(iD2));
                String strS12 = dVarP1.s1(iD3);
                String strS13 = dVarP1.s1(iD4);
                byte[] blob = dVarP1.getBlob(iD5);
                b.Companion companion = androidx.work.b.INSTANCE;
                androidx.work.b bVarA = companion.a(blob);
                androidx.work.b bVarA2 = companion.a(dVarP1.getBlob(iD6));
                long j11 = dVarP1.getLong(iD7);
                long j12 = dVarP1.getLong(iD8);
                long j13 = dVarP1.getLong(iD9);
                int i15 = (int) dVarP1.getLong(iD10);
                int i16 = iD;
                int i17 = iD2;
                ra.a aVarD = w1.d((int) dVarP1.getLong(iD11));
                long j14 = dVarP1.getLong(iD12);
                long j15 = dVarP1.getLong(i13);
                long j16 = dVarP1.getLong(i14);
                int i18 = iD15;
                long j17 = dVarP1.getLong(i18);
                iD15 = i18;
                int i19 = iD16;
                int i21 = iD3;
                boolean z11 = ((int) dVarP1.getLong(i19)) != 0;
                int i22 = iD17;
                int i23 = iD4;
                ra.f0 f0VarF = w1.f((int) dVarP1.getLong(i22));
                int i24 = iD18;
                int i25 = (int) dVarP1.getLong(i24);
                int i26 = iD19;
                int i27 = (int) dVarP1.getLong(i26);
                int i28 = iD20;
                long j18 = dVarP1.getLong(i28);
                int i29 = iD21;
                int i31 = (int) dVarP1.getLong(i29);
                iD21 = i29;
                int i32 = iD22;
                int i33 = (int) dVarP1.getLong(i32);
                int i34 = iD23;
                Boolean boolValueOf = null;
                String strS14 = dVarP1.isNull(i34) ? null : dVarP1.s1(i34);
                int i35 = iD24;
                if (dVarP1.isNull(i35)) {
                    i12 = i34;
                    iD22 = i32;
                    numValueOf = null;
                } else {
                    i12 = i34;
                    iD22 = i32;
                    numValueOf = Integer.valueOf((int) dVarP1.getLong(i35));
                }
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                Boolean bool = boolValueOf;
                int i36 = iD25;
                ra.x xVarE = w1.e((int) dVarP1.getLong(i36));
                int i37 = iD26;
                NetworkRequestCompat networkRequestCompatL = w1.l(dVarP1.getBlob(i37));
                int i38 = iD27;
                boolean z12 = ((int) dVarP1.getLong(i38)) != 0;
                int i39 = iD28;
                boolean z13 = ((int) dVarP1.getLong(i39)) != 0;
                int i41 = iD29;
                boolean z14 = ((int) dVarP1.getLong(i41)) != 0;
                iD29 = i41;
                int i42 = iD30;
                int i43 = iD31;
                int i44 = iD32;
                iD31 = i43;
                int i45 = iD33;
                arrayList.add(new i0(strS1, cVarG, strS12, strS13, bVarA, bVarA2, j11, j12, j13, new ra.d(networkRequestCompatL, xVarE, z12, z13, z14, ((int) dVarP1.getLong(i42)) != 0, dVarP1.getLong(i43), dVarP1.getLong(i44), w1.b(dVarP1.getBlob(i45))), i15, aVarD, j14, j15, j16, j17, z11, f0VarF, i25, i27, j18, i31, i33, strS14, bool));
                iD28 = i39;
                iD4 = i23;
                iD17 = i22;
                iD18 = i24;
                iD19 = i26;
                iD20 = i28;
                iD23 = i12;
                iD24 = i35;
                iD25 = i36;
                iD26 = i37;
                iD27 = i38;
                iD33 = i45;
                iD32 = i44;
                iD30 = i42;
                iD = i16;
                iD13 = i13;
                iD14 = i14;
                iD2 = i17;
                iD3 = i21;
                iD16 = i19;
            }
            dVarP1.close();
            return arrayList;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List o0(String str, fa.b _connection) {
        int i11;
        int i12;
        Integer numValueOf;
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            int iD = aa.l.d(dVarP1, "id");
            int iD2 = aa.l.d(dVarP1, "state");
            int iD3 = aa.l.d(dVarP1, "worker_class_name");
            int iD4 = aa.l.d(dVarP1, "input_merger_class_name");
            int iD5 = aa.l.d(dVarP1, "input");
            int iD6 = aa.l.d(dVarP1, "output");
            int iD7 = aa.l.d(dVarP1, "initial_delay");
            int iD8 = aa.l.d(dVarP1, "interval_duration");
            int iD9 = aa.l.d(dVarP1, "flex_duration");
            int iD10 = aa.l.d(dVarP1, "run_attempt_count");
            int iD11 = aa.l.d(dVarP1, "backoff_policy");
            int iD12 = aa.l.d(dVarP1, "backoff_delay_duration");
            int iD13 = aa.l.d(dVarP1, "last_enqueue_time");
            int iD14 = aa.l.d(dVarP1, "minimum_retention_duration");
            int iD15 = aa.l.d(dVarP1, "schedule_requested_at");
            int iD16 = aa.l.d(dVarP1, "run_in_foreground");
            int iD17 = aa.l.d(dVarP1, "out_of_quota_policy");
            int iD18 = aa.l.d(dVarP1, "period_count");
            int iD19 = aa.l.d(dVarP1, "generation");
            int iD20 = aa.l.d(dVarP1, "next_schedule_time_override");
            int iD21 = aa.l.d(dVarP1, "next_schedule_time_override_generation");
            int iD22 = aa.l.d(dVarP1, "stop_reason");
            int iD23 = aa.l.d(dVarP1, "trace_tag");
            int iD24 = aa.l.d(dVarP1, "backoff_on_system_interruptions");
            int iD25 = aa.l.d(dVarP1, "required_network_type");
            int iD26 = aa.l.d(dVarP1, "required_network_request");
            int iD27 = aa.l.d(dVarP1, "requires_charging");
            int iD28 = aa.l.d(dVarP1, "requires_device_idle");
            int iD29 = aa.l.d(dVarP1, "requires_battery_not_low");
            int iD30 = aa.l.d(dVarP1, "requires_storage_not_low");
            int iD31 = aa.l.d(dVarP1, "trigger_content_update_delay");
            int iD32 = aa.l.d(dVarP1, "trigger_max_content_delay");
            int iD33 = aa.l.d(dVarP1, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (dVarP1.K1()) {
                String strS1 = dVarP1.s1(iD);
                int i13 = iD14;
                ArrayList arrayList2 = arrayList;
                o0.c cVarG = w1.g((int) dVarP1.getLong(iD2));
                String strS12 = dVarP1.s1(iD3);
                String strS13 = dVarP1.s1(iD4);
                byte[] blob = dVarP1.getBlob(iD5);
                b.Companion companion = androidx.work.b.INSTANCE;
                androidx.work.b bVarA = companion.a(blob);
                androidx.work.b bVarA2 = companion.a(dVarP1.getBlob(iD6));
                long j11 = dVarP1.getLong(iD7);
                long j12 = dVarP1.getLong(iD8);
                long j13 = dVarP1.getLong(iD9);
                int i14 = (int) dVarP1.getLong(iD10);
                int i15 = iD2;
                int i16 = iD3;
                ra.a aVarD = w1.d((int) dVarP1.getLong(iD11));
                long j14 = dVarP1.getLong(iD12);
                long j15 = dVarP1.getLong(iD13);
                long j16 = dVarP1.getLong(i13);
                int i17 = iD15;
                long j17 = dVarP1.getLong(i17);
                int i18 = iD;
                int i19 = iD16;
                boolean z11 = ((int) dVarP1.getLong(i19)) != 0;
                int i21 = iD17;
                int i22 = iD4;
                ra.f0 f0VarF = w1.f((int) dVarP1.getLong(i21));
                int i23 = iD18;
                int i24 = iD5;
                int i25 = (int) dVarP1.getLong(i23);
                int i26 = iD19;
                int i27 = (int) dVarP1.getLong(i26);
                int i28 = iD20;
                long j18 = dVarP1.getLong(i28);
                int i29 = iD21;
                int i31 = (int) dVarP1.getLong(i29);
                int i32 = iD22;
                int i33 = (int) dVarP1.getLong(i32);
                int i34 = iD23;
                Boolean boolValueOf = null;
                String strS14 = dVarP1.isNull(i34) ? null : dVarP1.s1(i34);
                int i35 = iD24;
                if (dVarP1.isNull(i35)) {
                    i11 = i31;
                    i12 = i32;
                    numValueOf = null;
                } else {
                    i11 = i31;
                    i12 = i32;
                    numValueOf = Integer.valueOf((int) dVarP1.getLong(i35));
                }
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                int i36 = iD25;
                Boolean bool = boolValueOf;
                ra.x xVarE = w1.e((int) dVarP1.getLong(i36));
                int i37 = iD26;
                NetworkRequestCompat networkRequestCompatL = w1.l(dVarP1.getBlob(i37));
                iD25 = i36;
                iD26 = i37;
                int i38 = iD27;
                boolean z12 = ((int) dVarP1.getLong(i38)) != 0;
                iD27 = i38;
                int i39 = iD28;
                boolean z13 = ((int) dVarP1.getLong(i39)) != 0;
                int i41 = iD29;
                boolean z14 = ((int) dVarP1.getLong(i41)) != 0;
                iD29 = i41;
                int i42 = iD30;
                int i43 = iD31;
                int i44 = iD32;
                int i45 = iD33;
                iD33 = i45;
                arrayList2.add(new i0(strS1, cVarG, strS12, strS13, bVarA, bVarA2, j11, j12, j13, new ra.d(networkRequestCompatL, xVarE, z12, z13, z14, ((int) dVarP1.getLong(i42)) != 0, dVarP1.getLong(i43), dVarP1.getLong(i44), w1.b(dVarP1.getBlob(i45))), i14, aVarD, j14, j15, j16, j17, z11, f0VarF, i25, i27, j18, i11, i33, strS14, bool));
                iD30 = i42;
                iD4 = i22;
                iD17 = i21;
                iD19 = i26;
                iD22 = i12;
                iD24 = i35;
                iD31 = i43;
                iD32 = i44;
                iD2 = i15;
                iD14 = i13;
                iD3 = i16;
                arrayList = arrayList2;
                iD = i18;
                iD15 = i17;
                iD16 = i19;
                iD20 = i28;
                iD21 = i29;
                iD23 = i34;
                iD28 = i39;
                iD5 = i24;
                iD18 = i23;
            }
            ArrayList arrayList3 = arrayList;
            dVarP1.close();
            return arrayList3;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p0(String str, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.T(1, str2);
            ArrayList arrayList = new ArrayList();
            while (dVarP1.K1()) {
                arrayList.add(androidx.work.b.INSTANCE.a(dVarP1.getBlob(0)));
            }
            return arrayList;
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List q0(String str, long j11, fa.b _connection) {
        int i11;
        Integer numValueOf;
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.q(1, j11);
            int iD = aa.l.d(dVarP1, "id");
            int iD2 = aa.l.d(dVarP1, "state");
            int iD3 = aa.l.d(dVarP1, "worker_class_name");
            int iD4 = aa.l.d(dVarP1, "input_merger_class_name");
            int iD5 = aa.l.d(dVarP1, "input");
            int iD6 = aa.l.d(dVarP1, "output");
            int iD7 = aa.l.d(dVarP1, "initial_delay");
            int iD8 = aa.l.d(dVarP1, "interval_duration");
            int iD9 = aa.l.d(dVarP1, "flex_duration");
            int iD10 = aa.l.d(dVarP1, "run_attempt_count");
            int iD11 = aa.l.d(dVarP1, "backoff_policy");
            int iD12 = aa.l.d(dVarP1, "backoff_delay_duration");
            int iD13 = aa.l.d(dVarP1, "last_enqueue_time");
            int iD14 = aa.l.d(dVarP1, "minimum_retention_duration");
            int iD15 = aa.l.d(dVarP1, "schedule_requested_at");
            int iD16 = aa.l.d(dVarP1, "run_in_foreground");
            int iD17 = aa.l.d(dVarP1, "out_of_quota_policy");
            int iD18 = aa.l.d(dVarP1, "period_count");
            int iD19 = aa.l.d(dVarP1, "generation");
            int iD20 = aa.l.d(dVarP1, "next_schedule_time_override");
            int iD21 = aa.l.d(dVarP1, "next_schedule_time_override_generation");
            int iD22 = aa.l.d(dVarP1, "stop_reason");
            int iD23 = aa.l.d(dVarP1, "trace_tag");
            int iD24 = aa.l.d(dVarP1, "backoff_on_system_interruptions");
            int iD25 = aa.l.d(dVarP1, "required_network_type");
            int iD26 = aa.l.d(dVarP1, "required_network_request");
            int iD27 = aa.l.d(dVarP1, "requires_charging");
            int iD28 = aa.l.d(dVarP1, "requires_device_idle");
            int iD29 = aa.l.d(dVarP1, "requires_battery_not_low");
            int iD30 = aa.l.d(dVarP1, "requires_storage_not_low");
            int iD31 = aa.l.d(dVarP1, "trigger_content_update_delay");
            int iD32 = aa.l.d(dVarP1, "trigger_max_content_delay");
            int iD33 = aa.l.d(dVarP1, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (dVarP1.K1()) {
                String strS1 = dVarP1.s1(iD);
                int i12 = iD13;
                int i13 = iD14;
                o0.c cVarG = w1.g((int) dVarP1.getLong(iD2));
                String strS12 = dVarP1.s1(iD3);
                String strS13 = dVarP1.s1(iD4);
                byte[] blob = dVarP1.getBlob(iD5);
                b.Companion companion = androidx.work.b.INSTANCE;
                androidx.work.b bVarA = companion.a(blob);
                androidx.work.b bVarA2 = companion.a(dVarP1.getBlob(iD6));
                long j12 = dVarP1.getLong(iD7);
                long j13 = dVarP1.getLong(iD8);
                long j14 = dVarP1.getLong(iD9);
                int i14 = (int) dVarP1.getLong(iD10);
                int i15 = iD;
                int i16 = iD2;
                ra.a aVarD = w1.d((int) dVarP1.getLong(iD11));
                long j15 = dVarP1.getLong(iD12);
                long j16 = dVarP1.getLong(i12);
                long j17 = dVarP1.getLong(i13);
                int i17 = iD15;
                long j18 = dVarP1.getLong(i17);
                iD15 = i17;
                int i18 = iD16;
                int i19 = iD3;
                boolean z11 = ((int) dVarP1.getLong(i18)) != 0;
                int i21 = iD17;
                int i22 = iD4;
                ra.f0 f0VarF = w1.f((int) dVarP1.getLong(i21));
                int i23 = iD18;
                int i24 = (int) dVarP1.getLong(i23);
                int i25 = iD19;
                int i26 = (int) dVarP1.getLong(i25);
                int i27 = iD20;
                long j19 = dVarP1.getLong(i27);
                int i28 = iD21;
                int i29 = (int) dVarP1.getLong(i28);
                iD21 = i28;
                int i31 = iD22;
                int i32 = (int) dVarP1.getLong(i31);
                int i33 = iD23;
                Boolean boolValueOf = null;
                String strS14 = dVarP1.isNull(i33) ? null : dVarP1.s1(i33);
                int i34 = iD24;
                if (dVarP1.isNull(i34)) {
                    i11 = i33;
                    iD22 = i31;
                    numValueOf = null;
                } else {
                    i11 = i33;
                    iD22 = i31;
                    numValueOf = Integer.valueOf((int) dVarP1.getLong(i34));
                }
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                Boolean bool = boolValueOf;
                int i35 = iD25;
                ra.x xVarE = w1.e((int) dVarP1.getLong(i35));
                int i36 = iD26;
                NetworkRequestCompat networkRequestCompatL = w1.l(dVarP1.getBlob(i36));
                int i37 = iD27;
                boolean z12 = ((int) dVarP1.getLong(i37)) != 0;
                int i38 = iD28;
                boolean z13 = ((int) dVarP1.getLong(i38)) != 0;
                int i39 = iD29;
                boolean z14 = ((int) dVarP1.getLong(i39)) != 0;
                iD29 = i39;
                int i41 = iD30;
                int i42 = iD31;
                int i43 = iD32;
                iD31 = i42;
                int i44 = iD33;
                arrayList.add(new i0(strS1, cVarG, strS12, strS13, bVarA, bVarA2, j12, j13, j14, new ra.d(networkRequestCompatL, xVarE, z12, z13, z14, ((int) dVarP1.getLong(i41)) != 0, dVarP1.getLong(i42), dVarP1.getLong(i43), w1.b(dVarP1.getBlob(i44))), i14, aVarD, j15, j16, j17, j18, z11, f0VarF, i24, i26, j19, i29, i32, strS14, bool));
                iD4 = i22;
                iD17 = i21;
                iD18 = i23;
                iD19 = i25;
                iD20 = i27;
                iD23 = i11;
                iD24 = i34;
                iD25 = i35;
                iD26 = i36;
                iD27 = i37;
                iD28 = i38;
                iD33 = i44;
                iD32 = i43;
                iD30 = i41;
                iD = i15;
                iD13 = i12;
                iD14 = i13;
                iD2 = i16;
                iD3 = i19;
                iD16 = i18;
            }
            dVarP1.close();
            return arrayList;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r0(String str, fa.b _connection) {
        int i11;
        int i12;
        Integer numValueOf;
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            int iD = aa.l.d(dVarP1, "id");
            int iD2 = aa.l.d(dVarP1, "state");
            int iD3 = aa.l.d(dVarP1, "worker_class_name");
            int iD4 = aa.l.d(dVarP1, "input_merger_class_name");
            int iD5 = aa.l.d(dVarP1, "input");
            int iD6 = aa.l.d(dVarP1, "output");
            int iD7 = aa.l.d(dVarP1, "initial_delay");
            int iD8 = aa.l.d(dVarP1, "interval_duration");
            int iD9 = aa.l.d(dVarP1, "flex_duration");
            int iD10 = aa.l.d(dVarP1, "run_attempt_count");
            int iD11 = aa.l.d(dVarP1, "backoff_policy");
            int iD12 = aa.l.d(dVarP1, "backoff_delay_duration");
            int iD13 = aa.l.d(dVarP1, "last_enqueue_time");
            int iD14 = aa.l.d(dVarP1, "minimum_retention_duration");
            int iD15 = aa.l.d(dVarP1, "schedule_requested_at");
            int iD16 = aa.l.d(dVarP1, "run_in_foreground");
            int iD17 = aa.l.d(dVarP1, "out_of_quota_policy");
            int iD18 = aa.l.d(dVarP1, "period_count");
            int iD19 = aa.l.d(dVarP1, "generation");
            int iD20 = aa.l.d(dVarP1, "next_schedule_time_override");
            int iD21 = aa.l.d(dVarP1, "next_schedule_time_override_generation");
            int iD22 = aa.l.d(dVarP1, "stop_reason");
            int iD23 = aa.l.d(dVarP1, "trace_tag");
            int iD24 = aa.l.d(dVarP1, "backoff_on_system_interruptions");
            int iD25 = aa.l.d(dVarP1, "required_network_type");
            int iD26 = aa.l.d(dVarP1, "required_network_request");
            int iD27 = aa.l.d(dVarP1, "requires_charging");
            int iD28 = aa.l.d(dVarP1, "requires_device_idle");
            int iD29 = aa.l.d(dVarP1, "requires_battery_not_low");
            int iD30 = aa.l.d(dVarP1, "requires_storage_not_low");
            int iD31 = aa.l.d(dVarP1, "trigger_content_update_delay");
            int iD32 = aa.l.d(dVarP1, "trigger_max_content_delay");
            int iD33 = aa.l.d(dVarP1, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (dVarP1.K1()) {
                String strS1 = dVarP1.s1(iD);
                int i13 = iD14;
                ArrayList arrayList2 = arrayList;
                o0.c cVarG = w1.g((int) dVarP1.getLong(iD2));
                String strS12 = dVarP1.s1(iD3);
                String strS13 = dVarP1.s1(iD4);
                byte[] blob = dVarP1.getBlob(iD5);
                b.Companion companion = androidx.work.b.INSTANCE;
                androidx.work.b bVarA = companion.a(blob);
                androidx.work.b bVarA2 = companion.a(dVarP1.getBlob(iD6));
                long j11 = dVarP1.getLong(iD7);
                long j12 = dVarP1.getLong(iD8);
                long j13 = dVarP1.getLong(iD9);
                int i14 = (int) dVarP1.getLong(iD10);
                int i15 = iD2;
                int i16 = iD3;
                ra.a aVarD = w1.d((int) dVarP1.getLong(iD11));
                long j14 = dVarP1.getLong(iD12);
                long j15 = dVarP1.getLong(iD13);
                long j16 = dVarP1.getLong(i13);
                int i17 = iD15;
                long j17 = dVarP1.getLong(i17);
                int i18 = iD;
                int i19 = iD16;
                boolean z11 = ((int) dVarP1.getLong(i19)) != 0;
                int i21 = iD17;
                int i22 = iD4;
                ra.f0 f0VarF = w1.f((int) dVarP1.getLong(i21));
                int i23 = iD18;
                int i24 = iD5;
                int i25 = (int) dVarP1.getLong(i23);
                int i26 = iD19;
                int i27 = (int) dVarP1.getLong(i26);
                int i28 = iD20;
                long j18 = dVarP1.getLong(i28);
                int i29 = iD21;
                int i31 = (int) dVarP1.getLong(i29);
                int i32 = iD22;
                int i33 = (int) dVarP1.getLong(i32);
                int i34 = iD23;
                Boolean boolValueOf = null;
                String strS14 = dVarP1.isNull(i34) ? null : dVarP1.s1(i34);
                int i35 = iD24;
                if (dVarP1.isNull(i35)) {
                    i11 = i31;
                    i12 = i32;
                    numValueOf = null;
                } else {
                    i11 = i31;
                    i12 = i32;
                    numValueOf = Integer.valueOf((int) dVarP1.getLong(i35));
                }
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                int i36 = iD25;
                Boolean bool = boolValueOf;
                ra.x xVarE = w1.e((int) dVarP1.getLong(i36));
                int i37 = iD26;
                NetworkRequestCompat networkRequestCompatL = w1.l(dVarP1.getBlob(i37));
                iD25 = i36;
                iD26 = i37;
                int i38 = iD27;
                boolean z12 = ((int) dVarP1.getLong(i38)) != 0;
                iD27 = i38;
                int i39 = iD28;
                boolean z13 = ((int) dVarP1.getLong(i39)) != 0;
                int i41 = iD29;
                boolean z14 = ((int) dVarP1.getLong(i41)) != 0;
                iD29 = i41;
                int i42 = iD30;
                int i43 = iD31;
                int i44 = iD32;
                int i45 = iD33;
                iD33 = i45;
                arrayList2.add(new i0(strS1, cVarG, strS12, strS13, bVarA, bVarA2, j11, j12, j13, new ra.d(networkRequestCompatL, xVarE, z12, z13, z14, ((int) dVarP1.getLong(i42)) != 0, dVarP1.getLong(i43), dVarP1.getLong(i44), w1.b(dVarP1.getBlob(i45))), i14, aVarD, j14, j15, j16, j17, z11, f0VarF, i25, i27, j18, i11, i33, strS14, bool));
                iD30 = i42;
                iD4 = i22;
                iD17 = i21;
                iD19 = i26;
                iD22 = i12;
                iD24 = i35;
                iD31 = i43;
                iD32 = i44;
                iD2 = i15;
                iD14 = i13;
                iD3 = i16;
                arrayList = arrayList2;
                iD = i18;
                iD15 = i17;
                iD16 = i19;
                iD20 = i28;
                iD21 = i29;
                iD23 = i34;
                iD28 = i39;
                iD5 = i24;
                iD18 = i23;
            }
            ArrayList arrayList3 = arrayList;
            dVarP1.close();
            return arrayList3;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s0(String str, fa.b _connection) {
        int i11;
        int i12;
        Integer numValueOf;
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            int iD = aa.l.d(dVarP1, "id");
            int iD2 = aa.l.d(dVarP1, "state");
            int iD3 = aa.l.d(dVarP1, "worker_class_name");
            int iD4 = aa.l.d(dVarP1, "input_merger_class_name");
            int iD5 = aa.l.d(dVarP1, "input");
            int iD6 = aa.l.d(dVarP1, "output");
            int iD7 = aa.l.d(dVarP1, "initial_delay");
            int iD8 = aa.l.d(dVarP1, "interval_duration");
            int iD9 = aa.l.d(dVarP1, "flex_duration");
            int iD10 = aa.l.d(dVarP1, "run_attempt_count");
            int iD11 = aa.l.d(dVarP1, "backoff_policy");
            int iD12 = aa.l.d(dVarP1, "backoff_delay_duration");
            int iD13 = aa.l.d(dVarP1, "last_enqueue_time");
            int iD14 = aa.l.d(dVarP1, "minimum_retention_duration");
            int iD15 = aa.l.d(dVarP1, "schedule_requested_at");
            int iD16 = aa.l.d(dVarP1, "run_in_foreground");
            int iD17 = aa.l.d(dVarP1, "out_of_quota_policy");
            int iD18 = aa.l.d(dVarP1, "period_count");
            int iD19 = aa.l.d(dVarP1, "generation");
            int iD20 = aa.l.d(dVarP1, "next_schedule_time_override");
            int iD21 = aa.l.d(dVarP1, "next_schedule_time_override_generation");
            int iD22 = aa.l.d(dVarP1, "stop_reason");
            int iD23 = aa.l.d(dVarP1, "trace_tag");
            int iD24 = aa.l.d(dVarP1, "backoff_on_system_interruptions");
            int iD25 = aa.l.d(dVarP1, "required_network_type");
            int iD26 = aa.l.d(dVarP1, "required_network_request");
            int iD27 = aa.l.d(dVarP1, "requires_charging");
            int iD28 = aa.l.d(dVarP1, "requires_device_idle");
            int iD29 = aa.l.d(dVarP1, "requires_battery_not_low");
            int iD30 = aa.l.d(dVarP1, "requires_storage_not_low");
            int iD31 = aa.l.d(dVarP1, "trigger_content_update_delay");
            int iD32 = aa.l.d(dVarP1, "trigger_max_content_delay");
            int iD33 = aa.l.d(dVarP1, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (dVarP1.K1()) {
                String strS1 = dVarP1.s1(iD);
                int i13 = iD14;
                ArrayList arrayList2 = arrayList;
                o0.c cVarG = w1.g((int) dVarP1.getLong(iD2));
                String strS12 = dVarP1.s1(iD3);
                String strS13 = dVarP1.s1(iD4);
                byte[] blob = dVarP1.getBlob(iD5);
                b.Companion companion = androidx.work.b.INSTANCE;
                androidx.work.b bVarA = companion.a(blob);
                androidx.work.b bVarA2 = companion.a(dVarP1.getBlob(iD6));
                long j11 = dVarP1.getLong(iD7);
                long j12 = dVarP1.getLong(iD8);
                long j13 = dVarP1.getLong(iD9);
                int i14 = (int) dVarP1.getLong(iD10);
                int i15 = iD2;
                int i16 = iD3;
                ra.a aVarD = w1.d((int) dVarP1.getLong(iD11));
                long j14 = dVarP1.getLong(iD12);
                long j15 = dVarP1.getLong(iD13);
                long j16 = dVarP1.getLong(i13);
                int i17 = iD15;
                long j17 = dVarP1.getLong(i17);
                int i18 = iD;
                int i19 = iD16;
                boolean z11 = ((int) dVarP1.getLong(i19)) != 0;
                int i21 = iD17;
                int i22 = iD4;
                ra.f0 f0VarF = w1.f((int) dVarP1.getLong(i21));
                int i23 = iD18;
                int i24 = iD5;
                int i25 = (int) dVarP1.getLong(i23);
                int i26 = iD19;
                int i27 = (int) dVarP1.getLong(i26);
                int i28 = iD20;
                long j18 = dVarP1.getLong(i28);
                int i29 = iD21;
                int i31 = (int) dVarP1.getLong(i29);
                int i32 = iD22;
                int i33 = (int) dVarP1.getLong(i32);
                int i34 = iD23;
                Boolean boolValueOf = null;
                String strS14 = dVarP1.isNull(i34) ? null : dVarP1.s1(i34);
                int i35 = iD24;
                if (dVarP1.isNull(i35)) {
                    i11 = i31;
                    i12 = i32;
                    numValueOf = null;
                } else {
                    i11 = i31;
                    i12 = i32;
                    numValueOf = Integer.valueOf((int) dVarP1.getLong(i35));
                }
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                int i36 = iD25;
                Boolean bool = boolValueOf;
                ra.x xVarE = w1.e((int) dVarP1.getLong(i36));
                int i37 = iD26;
                NetworkRequestCompat networkRequestCompatL = w1.l(dVarP1.getBlob(i37));
                iD25 = i36;
                iD26 = i37;
                int i38 = iD27;
                boolean z12 = ((int) dVarP1.getLong(i38)) != 0;
                iD27 = i38;
                int i39 = iD28;
                boolean z13 = ((int) dVarP1.getLong(i39)) != 0;
                int i41 = iD29;
                boolean z14 = ((int) dVarP1.getLong(i41)) != 0;
                iD29 = i41;
                int i42 = iD30;
                int i43 = iD31;
                int i44 = iD32;
                int i45 = iD33;
                iD33 = i45;
                arrayList2.add(new i0(strS1, cVarG, strS12, strS13, bVarA, bVarA2, j11, j12, j13, new ra.d(networkRequestCompatL, xVarE, z12, z13, z14, ((int) dVarP1.getLong(i42)) != 0, dVarP1.getLong(i43), dVarP1.getLong(i44), w1.b(dVarP1.getBlob(i45))), i14, aVarD, j14, j15, j16, j17, z11, f0VarF, i25, i27, j18, i11, i33, strS14, bool));
                iD30 = i42;
                iD4 = i22;
                iD17 = i21;
                iD19 = i26;
                iD22 = i12;
                iD24 = i35;
                iD31 = i43;
                iD32 = i44;
                iD2 = i15;
                iD14 = i13;
                iD3 = i16;
                arrayList = arrayList2;
                iD = i18;
                iD15 = i17;
                iD16 = i19;
                iD20 = i28;
                iD21 = i29;
                iD23 = i34;
                iD28 = i39;
                iD5 = i24;
                iD18 = i23;
            }
            ArrayList arrayList3 = arrayList;
            dVarP1.close();
            return arrayList3;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.c t0(String str, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.T(1, str2);
            o0.c cVarG = null;
            if (dVarP1.K1()) {
                Integer numValueOf = dVarP1.isNull(0) ? null : Integer.valueOf((int) dVarP1.getLong(0));
                if (numValueOf != null) {
                    cVarG = w1.g(numValueOf.intValue());
                }
            }
            return cVarG;
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List u0(String str, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.T(1, str2);
            ArrayList arrayList = new ArrayList();
            while (dVarP1.K1()) {
                arrayList.add(dVarP1.s1(0));
            }
            return arrayList;
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 v0(String str, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.T(1, str2);
            int iD = aa.l.d(dVarP1, "id");
            int iD2 = aa.l.d(dVarP1, "state");
            int iD3 = aa.l.d(dVarP1, "worker_class_name");
            int iD4 = aa.l.d(dVarP1, "input_merger_class_name");
            int iD5 = aa.l.d(dVarP1, "input");
            int iD6 = aa.l.d(dVarP1, "output");
            int iD7 = aa.l.d(dVarP1, "initial_delay");
            int iD8 = aa.l.d(dVarP1, "interval_duration");
            int iD9 = aa.l.d(dVarP1, "flex_duration");
            int iD10 = aa.l.d(dVarP1, "run_attempt_count");
            int iD11 = aa.l.d(dVarP1, "backoff_policy");
            int iD12 = aa.l.d(dVarP1, "backoff_delay_duration");
            int iD13 = aa.l.d(dVarP1, "last_enqueue_time");
            int iD14 = aa.l.d(dVarP1, "minimum_retention_duration");
            int iD15 = aa.l.d(dVarP1, "schedule_requested_at");
            int iD16 = aa.l.d(dVarP1, "run_in_foreground");
            int iD17 = aa.l.d(dVarP1, "out_of_quota_policy");
            int iD18 = aa.l.d(dVarP1, "period_count");
            int iD19 = aa.l.d(dVarP1, "generation");
            int iD20 = aa.l.d(dVarP1, "next_schedule_time_override");
            int iD21 = aa.l.d(dVarP1, "next_schedule_time_override_generation");
            int iD22 = aa.l.d(dVarP1, "stop_reason");
            int iD23 = aa.l.d(dVarP1, "trace_tag");
            int iD24 = aa.l.d(dVarP1, "backoff_on_system_interruptions");
            int iD25 = aa.l.d(dVarP1, "required_network_type");
            int iD26 = aa.l.d(dVarP1, "required_network_request");
            int iD27 = aa.l.d(dVarP1, "requires_charging");
            int iD28 = aa.l.d(dVarP1, "requires_device_idle");
            int iD29 = aa.l.d(dVarP1, "requires_battery_not_low");
            int iD30 = aa.l.d(dVarP1, "requires_storage_not_low");
            int iD31 = aa.l.d(dVarP1, "trigger_content_update_delay");
            int iD32 = aa.l.d(dVarP1, "trigger_max_content_delay");
            int iD33 = aa.l.d(dVarP1, "content_uri_triggers");
            i0 i0Var = null;
            Boolean boolValueOf = null;
            if (dVarP1.K1()) {
                String strS1 = dVarP1.s1(iD);
                o0.c cVarG = w1.g((int) dVarP1.getLong(iD2));
                String strS12 = dVarP1.s1(iD3);
                String strS13 = dVarP1.s1(iD4);
                byte[] blob = dVarP1.getBlob(iD5);
                b.Companion companion = androidx.work.b.INSTANCE;
                androidx.work.b bVarA = companion.a(blob);
                androidx.work.b bVarA2 = companion.a(dVarP1.getBlob(iD6));
                long j11 = dVarP1.getLong(iD7);
                long j12 = dVarP1.getLong(iD8);
                long j13 = dVarP1.getLong(iD9);
                int i11 = (int) dVarP1.getLong(iD10);
                ra.a aVarD = w1.d((int) dVarP1.getLong(iD11));
                long j14 = dVarP1.getLong(iD12);
                long j15 = dVarP1.getLong(iD13);
                long j16 = dVarP1.getLong(iD14);
                long j17 = dVarP1.getLong(iD15);
                boolean z11 = ((int) dVarP1.getLong(iD16)) != 0;
                ra.f0 f0VarF = w1.f((int) dVarP1.getLong(iD17));
                int i12 = (int) dVarP1.getLong(iD18);
                int i13 = (int) dVarP1.getLong(iD19);
                long j18 = dVarP1.getLong(iD20);
                int i14 = (int) dVarP1.getLong(iD21);
                int i15 = (int) dVarP1.getLong(iD22);
                String strS14 = dVarP1.isNull(iD23) ? null : dVarP1.s1(iD23);
                Integer numValueOf = dVarP1.isNull(iD24) ? null : Integer.valueOf((int) dVarP1.getLong(iD24));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                i0Var = new i0(strS1, cVarG, strS12, strS13, bVarA, bVarA2, j11, j12, j13, new ra.d(w1.l(dVarP1.getBlob(iD26)), w1.e((int) dVarP1.getLong(iD25)), ((int) dVarP1.getLong(iD27)) != 0, ((int) dVarP1.getLong(iD28)) != 0, ((int) dVarP1.getLong(iD29)) != 0, ((int) dVarP1.getLong(iD30)) != 0, dVarP1.getLong(iD31), dVarP1.getLong(iD32), w1.b(dVarP1.getBlob(iD33))), i11, aVarD, j14, j15, j16, j17, z11, f0VarF, i12, i13, j18, i14, i15, strS14, boolValueOf);
            }
            dVarP1.close();
            return i0Var;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List w0(String str, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.T(1, str2);
            ArrayList arrayList = new ArrayList();
            while (dVarP1.K1()) {
                arrayList.add(new i0.IdAndState(dVarP1.s1(0), w1.g((int) dVarP1.getLong(1))));
            }
            return arrayList;
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List x0(String str, String str2, o1 o1Var, fa.b _connection) {
        int i11;
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        int i12 = 1;
        try {
            dVarP1.T(1, str2);
            f2.a<String, List<String>> aVar = new f2.a<>();
            f2.a<String, List<androidx.work.b>> aVar2 = new f2.a<>();
            while (true) {
                i11 = 0;
                if (!dVarP1.K1()) {
                    break;
                }
                String strS1 = dVarP1.s1(0);
                if (!aVar.containsKey(strS1)) {
                    aVar.put(strS1, new ArrayList());
                }
                String strS12 = dVarP1.s1(0);
                if (!aVar2.containsKey(strS12)) {
                    aVar2.put(strS12, new ArrayList());
                }
            }
            dVarP1.reset();
            o1Var.i0(_connection, aVar);
            o1Var.g0(_connection, aVar2);
            ArrayList arrayList = new ArrayList();
            while (dVarP1.K1()) {
                String strS13 = dVarP1.s1(i11);
                o0.c cVarG = w1.g((int) dVarP1.getLong(i12));
                androidx.work.b bVarA = androidx.work.b.INSTANCE.a(dVarP1.getBlob(2));
                int i13 = (int) dVarP1.getLong(3);
                int i14 = (int) dVarP1.getLong(4);
                long j11 = dVarP1.getLong(14);
                long j12 = dVarP1.getLong(15);
                long j13 = dVarP1.getLong(16);
                f2.a<String, List<String>> aVar3 = aVar;
                ra.a aVarD = w1.d((int) dVarP1.getLong(17));
                long j14 = dVarP1.getLong(18);
                long j15 = dVarP1.getLong(19);
                int i15 = (int) dVarP1.getLong(20);
                long j16 = dVarP1.getLong(21);
                int i16 = (int) dVarP1.getLong(22);
                ra.d dVar = new ra.d(w1.l(dVarP1.getBlob(6)), w1.e((int) dVarP1.getLong(5)), ((int) dVarP1.getLong(7)) != 0, ((int) dVarP1.getLong(8)) != 0, ((int) dVarP1.getLong(9)) != 0, ((int) dVarP1.getLong(10)) != 0, dVarP1.getLong(11), dVarP1.getLong(12), w1.b(dVarP1.getBlob(13)));
                Object objJ = kotlin.collections.r0.j(aVar3, dVarP1.s1(0));
                kotlin.jvm.internal.s.h(objJ, "getValue(...)");
                Object objJ2 = kotlin.collections.r0.j(aVar2, dVarP1.s1(0));
                kotlin.jvm.internal.s.h(objJ2, "getValue(...)");
                arrayList.add(new i0.WorkInfoPojo(strS13, cVarG, bVarA, j11, j12, j13, dVar, i13, aVarD, j14, j15, i15, i14, j16, i16, (List) objJ, (List) objJ2));
                aVar = aVar3;
                i11 = 0;
                i12 = 1;
            }
            dVarP1.close();
            return arrayList;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y0(String str, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            boolean z11 = false;
            if (dVarP1.K1()) {
                if (((int) dVarP1.getLong(0)) != 0) {
                    z11 = true;
                }
            }
            return z11;
        } finally {
            dVarP1.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z0(String str, String str2, fa.b _connection) {
        kotlin.jvm.internal.s.i(_connection, "_connection");
        fa.d dVarP1 = _connection.P1(str);
        try {
            dVarP1.T(1, str2);
            dVarP1.K1();
            dVarP1.close();
            return l30.j0.f45804a;
        } catch (Throwable th2) {
            dVarP1.close();
            throw th2;
        }
    }

    @Override // za.j0
    public int A() {
        final String str = "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)";
        return ((Number) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.i1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(o1.k0(str, (fa.b) obj));
            }
        })).intValue();
    }

    @Override // za.j0
    public void B(final String id2, final int overrideGeneration) {
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
        aa.a.c(this.__db, false, true, new z30.l() { // from class: za.z0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.E0(str, id2, overrideGeneration, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public void a(final String id2) {
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "DELETE FROM workspec WHERE id=?";
        aa.a.c(this.__db, false, true, new z30.l() { // from class: za.j1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.l0(str, id2, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public void b(final String id2) {
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        aa.a.c(this.__db, false, true, new z30.l() { // from class: za.b1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.z0(str, id2, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public List<i0> c(final long startingAt) {
        final String str = "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC";
        return (List) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.d1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.q0(str, startingAt, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public void d(final String id2, final int stopReason) {
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "UPDATE workspec SET stop_reason=? WHERE id=?";
        aa.a.c(this.__db, false, true, new z30.l() { // from class: za.h1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.K0(str, stopReason, id2, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public List<i0> e() {
        final String str = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1";
        return (List) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.l0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.s0(str, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public List<String> f(final String name) {
        kotlin.jvm.internal.s.i(name, "name");
        final String str = "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)";
        return (List) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.s0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.u0(str, name, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public o0.c g(final String id2) {
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "SELECT state FROM workspec WHERE id=?";
        return (o0.c) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.r0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.t0(str, id2, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public int h(final o0.c state, final String id2) {
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "UPDATE workspec SET state=? WHERE id=?";
        return ((Number) aa.a.c(this.__db, false, true, new z30.l() { // from class: za.q0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(o1.J0(str, state, id2, (fa.b) obj));
            }
        })).intValue();
    }

    @Override // za.j0
    public i0 i(final String id2) {
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "SELECT * FROM workspec WHERE id=?";
        return (i0) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.k0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.v0(str, id2, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public void j(final i0 workSpec) {
        kotlin.jvm.internal.s.i(workSpec, "workSpec");
        aa.a.c(this.__db, false, true, new z30.l() { // from class: za.v0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.B0(this.f92263a, workSpec, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public int k(final String id2) {
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
        return ((Number) aa.a.c(this.__db, false, true, new z30.l() { // from class: za.t0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(o1.G0(str, id2, (fa.b) obj));
            }
        })).intValue();
    }

    @Override // za.j0
    public List<androidx.work.b> l(final String id2) {
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)";
        return (List) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.c1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.p0(str, id2, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public List<i0.WorkInfoPojo> m(final String name) {
        kotlin.jvm.internal.s.i(name, "name");
        final String str = "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)";
        return (List) aa.a.c(this.__db, true, true, new z30.l() { // from class: za.p0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.x0(str, name, this, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public List<i0> n(final int maxLimit) {
        final String str = "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?";
        return (List) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.l1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.m0(str, maxLimit, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public int o() {
        final String str = "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        return ((Number) aa.a.c(this.__db, false, true, new z30.l() { // from class: za.m1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(o1.D0(str, (fa.b) obj));
            }
        })).intValue();
    }

    @Override // za.j0
    public void p(final i0 workSpec) {
        kotlin.jvm.internal.s.i(workSpec, "workSpec");
        aa.a.c(this.__db, false, true, new z30.l() { // from class: za.f1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.L0(this.f92137a, workSpec, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public int q(final String id2, final long startTime) {
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        return ((Number) aa.a.c(this.__db, false, true, new z30.l() { // from class: za.n0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(o1.C0(str, startTime, id2, (fa.b) obj));
            }
        })).intValue();
    }

    @Override // za.j0
    public List<i0.IdAndState> r(final String name) {
        kotlin.jvm.internal.s.i(name, "name");
        final String str = "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)";
        return (List) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.n1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.w0(str, name, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public i70.g<Boolean> s() {
        final String str = "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1";
        return w9.j.a(this.__db, false, new String[]{"workspec"}, new z30.l() { // from class: za.k1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(o1.y0(str, (fa.b) obj));
            }
        });
    }

    @Override // za.j0
    public List<i0> t(final int schedulerLimit) {
        final String str = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))";
        return (List) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.m0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.n0(str, schedulerLimit, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public void u(final String id2, final androidx.work.b output) {
        kotlin.jvm.internal.s.i(id2, "id");
        kotlin.jvm.internal.s.i(output, "output");
        final String str = "UPDATE workspec SET output=? WHERE id=?";
        aa.a.c(this.__db, false, true, new z30.l() { // from class: za.x0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.I0(str, output, id2, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public void v(final String id2, final long enqueueTime) {
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        aa.a.c(this.__db, false, true, new z30.l() { // from class: za.y0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.H0(str, enqueueTime, id2, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public List<i0> w() {
        final String str = "SELECT * FROM workspec WHERE state=1";
        return (List) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.o0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.r0(str, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public List<i0> x() {
        final String str = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time";
        return (List) aa.a.c(this.__db, true, false, new z30.l() { // from class: za.g1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o1.o0(str, (fa.b) obj);
            }
        });
    }

    @Override // za.j0
    public int y(final String id2) {
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        return ((Number) aa.a.c(this.__db, false, true, new z30.l() { // from class: za.a1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(o1.F0(str, id2, (fa.b) obj));
            }
        })).intValue();
    }

    @Override // za.j0
    public int z(final String id2) {
        kotlin.jvm.internal.s.i(id2, "id");
        final String str = "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        return ((Number) aa.a.c(this.__db, false, true, new z30.l() { // from class: za.e1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(o1.A0(str, id2, (fa.b) obj));
            }
        })).intValue();
    }
}
