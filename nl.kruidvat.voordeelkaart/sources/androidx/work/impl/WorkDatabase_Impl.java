package androidx.work.impl;

import aa.q;
import androidx.room.c;
import androidx.work.impl.WorkDatabase_Impl;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.m;
import l30.n;
import sa.k0;
import sa.l0;
import sa.m0;
import sa.n0;
import sa.o0;
import sa.p0;
import sa.q0;
import sa.r0;
import u9.x;
import za.b0;
import za.d0;
import za.g;
import za.g0;
import za.i;
import za.j0;
import za.l;
import za.o1;
import za.p;
import za.r1;
import za.v1;
import za.y;

/* JADX INFO: compiled from: WorkDatabase_Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ)\u0010\r\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\f0\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b0\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\u001a\u0010\u0013\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b\u0012\u0004\u0012\u00020\u00100\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00170,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u001a0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u001d0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010.R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020 0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010.R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020#0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010.R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020&0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010.R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020)0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010.R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020<0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010.¨\u0006?"}, d2 = {"Landroidx/work/impl/WorkDatabase_Impl;", "Landroidx/work/impl/WorkDatabase;", "<init>", "()V", "Lu9/x;", "p0", "()Lu9/x;", "Landroidx/room/c;", "m", "()Landroidx/room/c;", "", "Lg40/d;", "", "z", "()Ljava/util/Map;", "", "Ly9/a;", "x", "()Ljava/util/Set;", "autoMigrationSpecs", "Ly9/b;", "j", "(Ljava/util/Map;)Ljava/util/List;", "Lza/j0;", "W", "()Lza/j0;", "Lza/b;", "R", "()Lza/b;", "Lza/r1;", "X", "()Lza/r1;", "Lza/p;", "T", "()Lza/p;", "Lza/y;", "U", "()Lza/y;", "Lza/d0;", "V", "()Lza/d0;", "Lza/i;", m20.a.f49005b, "()Lza/i;", "Ll30/m;", "o", "Ll30/m;", "_workSpecDao", "p", "_dependencyDao", "q", "_workTagDao", "r", "_systemIdInfoDao", "s", "_workNameDao", "t", "_workProgressDao", "u", "_preferenceDao", "Lza/m;", "v", "_rawWorkInfoDao", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final m<j0> _workSpecDao = n.b(new z30.a() { // from class: sa.s0
        @Override // z30.a
        public final Object invoke() {
            return WorkDatabase_Impl.m0(this.f67587a);
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final m<za.b> _dependencyDao = n.b(new z30.a() { // from class: sa.t0
        @Override // z30.a
        public final Object invoke() {
            return WorkDatabase_Impl.g0(this.f67589a);
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final m<r1> _workTagDao = n.b(new z30.a() { // from class: sa.u0
        @Override // z30.a
        public final Object invoke() {
            return WorkDatabase_Impl.n0(this.f67590a);
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final m<p> _systemIdInfoDao = n.b(new z30.a() { // from class: sa.v0
        @Override // z30.a
        public final Object invoke() {
            return WorkDatabase_Impl.j0(this.f67595a);
        }
    });

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final m<y> _workNameDao = n.b(new z30.a() { // from class: sa.w0
        @Override // z30.a
        public final Object invoke() {
            return WorkDatabase_Impl.k0(this.f67600a);
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final m<d0> _workProgressDao = n.b(new z30.a() { // from class: sa.x0
        @Override // z30.a
        public final Object invoke() {
            return WorkDatabase_Impl.l0(this.f67602a);
        }
    });

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final m<i> _preferenceDao = n.b(new z30.a() { // from class: sa.y0
        @Override // z30.a
        public final Object invoke() {
            return WorkDatabase_Impl.h0(this.f67605a);
        }
    });

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final m<za.m> _rawWorkInfoDao = n.b(new z30.a() { // from class: sa.z0
        @Override // z30.a
        public final Object invoke() {
            return WorkDatabase_Impl.i0(this.f67607a);
        }
    });

    /* JADX INFO: compiled from: WorkDatabase_Impl.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"androidx/work/impl/WorkDatabase_Impl$a", "Lu9/x;", "Lfa/b;", "connection", "Ll30/j0;", "a", "(Lfa/b;)V", "b", "f", "g", "i", "h", "Lu9/x$a;", "j", "(Lfa/b;)Lu9/x$a;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends x {
        a() {
            super(24, "08b926448d86528e697981ddd30459f7", "149fd8ad55885d3fe3549a37a0163243");
        }

        @Override // u9.x
        public void a(fa.b connection) throws Exception {
            s.i(connection, "connection");
            fa.a.a(connection, "CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            fa.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            fa.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            fa.a.a(connection, "CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `backoff_on_system_interruptions` INTEGER, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            fa.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            fa.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            fa.a.a(connection, "CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            fa.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            fa.a.a(connection, "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            fa.a.a(connection, "CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            fa.a.a(connection, "CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            fa.a.a(connection, "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            fa.a.a(connection, "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            fa.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            fa.a.a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '08b926448d86528e697981ddd30459f7')");
        }

        @Override // u9.x
        public void b(fa.b connection) throws Exception {
            s.i(connection, "connection");
            fa.a.a(connection, "DROP TABLE IF EXISTS `Dependency`");
            fa.a.a(connection, "DROP TABLE IF EXISTS `WorkSpec`");
            fa.a.a(connection, "DROP TABLE IF EXISTS `WorkTag`");
            fa.a.a(connection, "DROP TABLE IF EXISTS `SystemIdInfo`");
            fa.a.a(connection, "DROP TABLE IF EXISTS `WorkName`");
            fa.a.a(connection, "DROP TABLE IF EXISTS `WorkProgress`");
            fa.a.a(connection, "DROP TABLE IF EXISTS `Preference`");
        }

        @Override // u9.x
        public void f(fa.b connection) {
            s.i(connection, "connection");
        }

        @Override // u9.x
        public void g(fa.b connection) throws Exception {
            s.i(connection, "connection");
            fa.a.a(connection, "PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.J(connection);
        }

        @Override // u9.x
        public void h(fa.b connection) {
            s.i(connection, "connection");
        }

        @Override // u9.x
        public void i(fa.b connection) {
            s.i(connection, "connection");
            aa.a.a(connection);
        }

        @Override // u9.x
        public x.a j(fa.b connection) {
            s.i(connection, "connection");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("work_spec_id", new q.a("work_spec_id", "TEXT", true, 1, null, 1));
            linkedHashMap.put("prerequisite_id", new q.a("prerequisite_id", "TEXT", true, 2, null, 1));
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(new q.c("WorkSpec", "CASCADE", "CASCADE", u.e("work_spec_id"), u.e("id")));
            linkedHashSet.add(new q.c("WorkSpec", "CASCADE", "CASCADE", u.e("prerequisite_id"), u.e("id")));
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            linkedHashSet2.add(new q.d("index_Dependency_work_spec_id", false, u.e("work_spec_id"), u.e("ASC")));
            linkedHashSet2.add(new q.d("index_Dependency_prerequisite_id", false, u.e("prerequisite_id"), u.e("ASC")));
            q qVar = new q("Dependency", linkedHashMap, linkedHashSet, linkedHashSet2);
            q.Companion companion = q.INSTANCE;
            q qVarA = companion.a(connection, "Dependency");
            if (!qVar.equals(qVarA)) {
                return new x.a(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + qVar + "\n Found:\n" + qVarA);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("id", new q.a("id", "TEXT", true, 1, null, 1));
            linkedHashMap2.put("state", new q.a("state", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("worker_class_name", new q.a("worker_class_name", "TEXT", true, 0, null, 1));
            linkedHashMap2.put("input_merger_class_name", new q.a("input_merger_class_name", "TEXT", true, 0, null, 1));
            linkedHashMap2.put("input", new q.a("input", "BLOB", true, 0, null, 1));
            linkedHashMap2.put("output", new q.a("output", "BLOB", true, 0, null, 1));
            linkedHashMap2.put("initial_delay", new q.a("initial_delay", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("interval_duration", new q.a("interval_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("flex_duration", new q.a("flex_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("run_attempt_count", new q.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("backoff_policy", new q.a("backoff_policy", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("backoff_delay_duration", new q.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("last_enqueue_time", new q.a("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
            linkedHashMap2.put("minimum_retention_duration", new q.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("schedule_requested_at", new q.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("run_in_foreground", new q.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("out_of_quota_policy", new q.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("period_count", new q.a("period_count", "INTEGER", true, 0, d.R2, 1));
            linkedHashMap2.put("generation", new q.a("generation", "INTEGER", true, 0, d.R2, 1));
            linkedHashMap2.put("next_schedule_time_override", new q.a("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
            linkedHashMap2.put("next_schedule_time_override_generation", new q.a("next_schedule_time_override_generation", "INTEGER", true, 0, d.R2, 1));
            linkedHashMap2.put("stop_reason", new q.a("stop_reason", "INTEGER", true, 0, "-256", 1));
            linkedHashMap2.put("trace_tag", new q.a("trace_tag", "TEXT", false, 0, null, 1));
            linkedHashMap2.put("backoff_on_system_interruptions", new q.a("backoff_on_system_interruptions", "INTEGER", false, 0, null, 1));
            linkedHashMap2.put("required_network_type", new q.a("required_network_type", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("required_network_request", new q.a("required_network_request", "BLOB", true, 0, "x''", 1));
            linkedHashMap2.put("requires_charging", new q.a("requires_charging", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("requires_device_idle", new q.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("requires_battery_not_low", new q.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("requires_storage_not_low", new q.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("trigger_content_update_delay", new q.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("trigger_max_content_delay", new q.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("content_uri_triggers", new q.a("content_uri_triggers", "BLOB", true, 0, null, 1));
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
            linkedHashSet4.add(new q.d("index_WorkSpec_schedule_requested_at", false, u.e("schedule_requested_at"), u.e("ASC")));
            linkedHashSet4.add(new q.d("index_WorkSpec_last_enqueue_time", false, u.e("last_enqueue_time"), u.e("ASC")));
            q qVar2 = new q("WorkSpec", linkedHashMap2, linkedHashSet3, linkedHashSet4);
            q qVarA2 = companion.a(connection, "WorkSpec");
            if (!qVar2.equals(qVarA2)) {
                return new x.a(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + qVar2 + "\n Found:\n" + qVarA2);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("tag", new q.a("tag", "TEXT", true, 1, null, 1));
            linkedHashMap3.put("work_spec_id", new q.a("work_spec_id", "TEXT", true, 2, null, 1));
            LinkedHashSet linkedHashSet5 = new LinkedHashSet();
            linkedHashSet5.add(new q.c("WorkSpec", "CASCADE", "CASCADE", u.e("work_spec_id"), u.e("id")));
            LinkedHashSet linkedHashSet6 = new LinkedHashSet();
            linkedHashSet6.add(new q.d("index_WorkTag_work_spec_id", false, u.e("work_spec_id"), u.e("ASC")));
            q qVar3 = new q("WorkTag", linkedHashMap3, linkedHashSet5, linkedHashSet6);
            q qVarA3 = companion.a(connection, "WorkTag");
            if (!qVar3.equals(qVarA3)) {
                return new x.a(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + qVar3 + "\n Found:\n" + qVarA3);
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put("work_spec_id", new q.a("work_spec_id", "TEXT", true, 1, null, 1));
            linkedHashMap4.put("generation", new q.a("generation", "INTEGER", true, 2, d.R2, 1));
            linkedHashMap4.put("system_id", new q.a("system_id", "INTEGER", true, 0, null, 1));
            LinkedHashSet linkedHashSet7 = new LinkedHashSet();
            linkedHashSet7.add(new q.c("WorkSpec", "CASCADE", "CASCADE", u.e("work_spec_id"), u.e("id")));
            q qVar4 = new q("SystemIdInfo", linkedHashMap4, linkedHashSet7, new LinkedHashSet());
            q qVarA4 = companion.a(connection, "SystemIdInfo");
            if (!qVar4.equals(qVarA4)) {
                return new x.a(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + qVar4 + "\n Found:\n" + qVarA4);
            }
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            linkedHashMap5.put("name", new q.a("name", "TEXT", true, 1, null, 1));
            linkedHashMap5.put("work_spec_id", new q.a("work_spec_id", "TEXT", true, 2, null, 1));
            LinkedHashSet linkedHashSet8 = new LinkedHashSet();
            linkedHashSet8.add(new q.c("WorkSpec", "CASCADE", "CASCADE", u.e("work_spec_id"), u.e("id")));
            LinkedHashSet linkedHashSet9 = new LinkedHashSet();
            linkedHashSet9.add(new q.d("index_WorkName_work_spec_id", false, u.e("work_spec_id"), u.e("ASC")));
            q qVar5 = new q("WorkName", linkedHashMap5, linkedHashSet8, linkedHashSet9);
            q qVarA5 = companion.a(connection, "WorkName");
            if (!qVar5.equals(qVarA5)) {
                return new x.a(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + qVar5 + "\n Found:\n" + qVarA5);
            }
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            linkedHashMap6.put("work_spec_id", new q.a("work_spec_id", "TEXT", true, 1, null, 1));
            linkedHashMap6.put("progress", new q.a("progress", "BLOB", true, 0, null, 1));
            LinkedHashSet linkedHashSet10 = new LinkedHashSet();
            linkedHashSet10.add(new q.c("WorkSpec", "CASCADE", "CASCADE", u.e("work_spec_id"), u.e("id")));
            q qVar6 = new q("WorkProgress", linkedHashMap6, linkedHashSet10, new LinkedHashSet());
            q qVarA6 = companion.a(connection, "WorkProgress");
            if (!qVar6.equals(qVarA6)) {
                return new x.a(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + qVar6 + "\n Found:\n" + qVarA6);
            }
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            linkedHashMap7.put("key", new q.a("key", "TEXT", true, 1, null, 1));
            linkedHashMap7.put("long_value", new q.a("long_value", "INTEGER", false, 0, null, 1));
            q qVar7 = new q("Preference", linkedHashMap7, new LinkedHashSet(), new LinkedHashSet());
            q qVarA7 = companion.a(connection, "Preference");
            if (qVar7.equals(qVarA7)) {
                return new x.a(true, null);
            }
            return new x.a(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + qVar7 + "\n Found:\n" + qVarA7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g g0(WorkDatabase_Impl workDatabase_Impl) {
        return new g(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l h0(WorkDatabase_Impl workDatabase_Impl) {
        return new l(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final za.n i0(WorkDatabase_Impl workDatabase_Impl) {
        return new za.n(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final za.u j0(WorkDatabase_Impl workDatabase_Impl) {
        return new za.u(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b0 k0(WorkDatabase_Impl workDatabase_Impl) {
        return new b0(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g0 l0(WorkDatabase_Impl workDatabase_Impl) {
        return new g0(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o1 m0(WorkDatabase_Impl workDatabase_Impl) {
        return new o1(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v1 n0(WorkDatabase_Impl workDatabase_Impl) {
        return new v1(workDatabase_Impl);
    }

    @Override // androidx.work.impl.WorkDatabase
    public za.b R() {
        return this._dependencyDao.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public i S() {
        return this._preferenceDao.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public p T() {
        return this._systemIdInfoDao.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public y U() {
        return this._workNameDao.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public d0 V() {
        return this._workProgressDao.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public j0 W() {
        return this._workSpecDao.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public r1 X() {
        return this._workTagDao.getValue();
    }

    @Override // u9.t
    public List<y9.b> j(Map<g40.d<? extends y9.a>, ? extends y9.a> autoMigrationSpecs) {
        s.i(autoMigrationSpecs, "autoMigrationSpecs");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new sa.j0());
        arrayList.add(new k0());
        arrayList.add(new l0());
        arrayList.add(new m0());
        arrayList.add(new n0());
        arrayList.add(new o0());
        arrayList.add(new p0());
        arrayList.add(new q0());
        arrayList.add(new r0());
        return arrayList;
    }

    @Override // u9.t
    protected c m() {
        return new c(this, new LinkedHashMap(), new LinkedHashMap(), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // u9.t
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public x n() {
        return new a();
    }

    @Override // u9.t
    public Set<g40.d<? extends y9.a>> x() {
        return new LinkedHashSet();
    }

    @Override // u9.t
    protected Map<g40.d<?>, List<g40.d<?>>> z() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(kotlin.jvm.internal.o0.c(j0.class), o1.INSTANCE.a());
        linkedHashMap.put(kotlin.jvm.internal.o0.c(za.b.class), g.INSTANCE.a());
        linkedHashMap.put(kotlin.jvm.internal.o0.c(r1.class), v1.INSTANCE.a());
        linkedHashMap.put(kotlin.jvm.internal.o0.c(p.class), za.u.INSTANCE.a());
        linkedHashMap.put(kotlin.jvm.internal.o0.c(y.class), b0.INSTANCE.a());
        linkedHashMap.put(kotlin.jvm.internal.o0.c(d0.class), g0.INSTANCE.a());
        linkedHashMap.put(kotlin.jvm.internal.o0.c(i.class), l.INSTANCE.a());
        linkedHashMap.put(kotlin.jvm.internal.o0.c(za.m.class), za.n.INSTANCE.a());
        return linkedHashMap;
    }
}
