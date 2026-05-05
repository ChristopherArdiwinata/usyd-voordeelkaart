package ab;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import za.Preference;

/* JADX INFO: compiled from: PreferenceUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WorkDatabase f1355a;

    public s(WorkDatabase workDatabase) {
        this.f1355a = workDatabase;
    }

    public static void c(Context context, ga.c cVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j11 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j12 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            cVar.B();
            try {
                cVar.X("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j11)});
                cVar.X("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j12)});
                sharedPreferences.edit().clear().apply();
                cVar.V();
            } finally {
                cVar.j0();
            }
        }
    }

    public long a() {
        Long lB = this.f1355a.S().b("last_force_stop_ms");
        if (lB != null) {
            return lB.longValue();
        }
        return 0L;
    }

    public boolean b() {
        Long lB = this.f1355a.S().b("reschedule_needed");
        return lB != null && lB.longValue() == 1;
    }

    public void d(long j11) {
        this.f1355a.S().a(new Preference("last_force_stop_ms", Long.valueOf(j11)));
    }

    public void e(boolean z11) {
        this.f1355a.S().a(new Preference("reschedule_needed", z11));
    }
}
