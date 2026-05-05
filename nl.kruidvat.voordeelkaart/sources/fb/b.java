package fb;

import android.os.SystemClock;
import com.adyen.threeds2.R;
import db.AnalyticsOptions;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: EntriesDataSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0010\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ=\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH&¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0010H&¢\u0006\u0004\b#\u0010$J%\u0010&\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010%\u001a\u00020\u001bH&¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lfb/b;", "", "Ldb/b;", "options", "<init>", "(Ldb/b;)V", "", "type", "content", "metaData", "", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)J", "", "Lfb/a;", "entries", "Ll30/j0;", "a", "(Ljava/util/List;)V", "processId", "entryType", "h", "(Ljava/lang/String;Ljava/lang/String;)V", "b", "(Ljava/lang/String;)Ljava/lang/String;", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "", "offset", "limit", "e", "(Ljava/lang/String;Ljava/lang/String;II)Ljava/util/List;", "state", "c", "(Ljava/lang/String;Ljava/lang/String;III)Ljava/util/List;", "i", "()V", "status", "j", "(Ljava/util/List;I)V", "Ldb/b;", "f", "()Ldb/b;", "analytics-core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AnalyticsOptions options;

    public b(AnalyticsOptions options) {
        s.i(options, "options");
        this.options = options;
    }

    public abstract void a(List<AnalyticEntry> entries);

    public final synchronized String b(String entryType) {
        String str;
        s.i(entryType, "entryType");
        str = "proc-" + SystemClock.elapsedRealtime();
        h(str, entryType);
        return str;
    }

    public abstract List<AnalyticEntry> c(String processId, String entryType, int state, int offset, int limit);

    public final synchronized List<AnalyticEntry> d(String processId, String entryType) {
        s.i(processId, "processId");
        s.i(entryType, "entryType");
        return e(processId, entryType, 0, this.options.getBatchSize());
    }

    public final synchronized List<AnalyticEntry> e(String processId, String entryType, int offset, int limit) throws Throwable {
        try {
            try {
                s.i(processId, "processId");
                s.i(entryType, "entryType");
                return c(processId, entryType, 1, offset, limit);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final AnalyticsOptions getOptions() {
        return this.options;
    }

    public abstract long g(String type, String content, String metaData);

    public abstract void h(String processId, String entryType);

    public abstract void i();

    public abstract void j(List<AnalyticEntry> entries, int status);
}
