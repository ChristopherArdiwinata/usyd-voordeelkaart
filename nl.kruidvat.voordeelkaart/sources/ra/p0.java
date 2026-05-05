package ra;

import android.content.Context;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import sa.e1;

/* JADX INFO: compiled from: WorkManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001b\u000bB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH&¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00110\tH&¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\t0\u001d2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lra/p0;", "", "<init>", "()V", "Lra/q0;", "request", "Lra/a0;", "c", "(Lra/q0;)Lra/a0;", "", "requests", "b", "(Ljava/util/List;)Lra/a0;", "", "uniqueWorkName", "Lra/j;", "existingWorkPolicy", "Lra/z;", "f", "(Ljava/lang/String;Lra/j;Lra/z;)Lra/a0;", "e", "(Ljava/lang/String;Lra/j;Ljava/util/List;)Lra/a0;", "Lra/i;", "existingPeriodicWorkPolicy", "Lra/g0;", "d", "(Ljava/lang/String;Lra/i;Lra/g0;)Lra/a0;", "a", "(Ljava/lang/String;)Lra/a0;", "Lcom/google/common/util/concurrent/f;", "Lra/o0;", "h", "(Ljava/lang/String;)Lcom/google/common/util/concurrent/f;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ra.p0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WorkManager.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lra/p0$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lra/p0;", "a", "(Landroid/content/Context;)Lra/p0;", "Landroidx/work/a;", "configuration", "Ll30/j0;", "b", "(Landroid/content/Context;Landroidx/work/a;)V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public p0 a(Context context) {
            kotlin.jvm.internal.s.i(context, "context");
            e1 e1VarP = e1.p(context);
            kotlin.jvm.internal.s.h(e1VarP, "getInstance(...)");
            return e1VarP;
        }

        public void b(Context context, androidx.work.a configuration) {
            kotlin.jvm.internal.s.i(context, "context");
            kotlin.jvm.internal.s.i(configuration, "configuration");
            e1.i(context, configuration);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: WorkManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lra/p0$b;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_APPLIED", "APPLIED_IMMEDIATELY", "APPLIED_FOR_NEXT_RUN", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b NOT_APPLIED = new b("NOT_APPLIED", 0);
        public static final b APPLIED_IMMEDIATELY = new b("APPLIED_IMMEDIATELY", 1);
        public static final b APPLIED_FOR_NEXT_RUN = new b("APPLIED_FOR_NEXT_RUN", 2);

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{NOT_APPLIED, APPLIED_IMMEDIATELY, APPLIED_FOR_NEXT_RUN};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    public static p0 g(Context context) {
        return INSTANCE.a(context);
    }

    public static void i(Context context, androidx.work.a aVar) {
        INSTANCE.b(context, aVar);
    }

    public abstract a0 a(String uniqueWorkName);

    public abstract a0 b(List<? extends q0> requests);

    public final a0 c(q0 request) {
        kotlin.jvm.internal.s.i(request, "request");
        return b(kotlin.collections.u.e(request));
    }

    public abstract a0 d(String uniqueWorkName, i existingPeriodicWorkPolicy, g0 request);

    public abstract a0 e(String uniqueWorkName, j existingWorkPolicy, List<z> requests);

    public a0 f(String uniqueWorkName, j existingWorkPolicy, z request) {
        kotlin.jvm.internal.s.i(uniqueWorkName, "uniqueWorkName");
        kotlin.jvm.internal.s.i(existingWorkPolicy, "existingWorkPolicy");
        kotlin.jvm.internal.s.i(request, "request");
        return e(uniqueWorkName, existingWorkPolicy, kotlin.collections.u.e(request));
    }

    public abstract com.google.common.util.concurrent.f<List<o0>> h(String uniqueWorkName);
}
