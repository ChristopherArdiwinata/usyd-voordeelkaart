package db;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AnalyticsLogger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\rJ)\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ldb/a;", "", "Ldb/b;", "options", "Lub/b;", "cashAppLogger", "<init>", "(Ldb/b;Lub/b;)V", "", "tag", "msg", "Ll30/j0;", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "d", "", "throwable", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "Ldb/b;", "b", "Lub/b;", "analytics-core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AnalyticsOptions options;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ub.b cashAppLogger;

    public a(AnalyticsOptions options, ub.b cashAppLogger) {
        s.i(options, "options");
        s.i(cashAppLogger, "cashAppLogger");
        this.options = options;
        this.cashAppLogger = cashAppLogger;
    }

    public static /* synthetic */ void b(a aVar, String str, String str2, Throwable th2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            th2 = null;
        }
        aVar.a(str, str2, th2);
    }

    public final void a(String tag, String msg, Throwable throwable) {
        s.i(tag, "tag");
        s.i(msg, "msg");
        if (this.options.getLogLevel() <= 6) {
            this.cashAppLogger.a(tag, msg, throwable);
        }
    }

    public final void c(String tag, String msg) {
        s.i(tag, "tag");
        s.i(msg, "msg");
        if (this.options.getLogLevel() <= 2) {
            this.cashAppLogger.b(tag, msg);
        }
    }

    public final void d(String tag, String msg) {
        s.i(tag, "tag");
        s.i(msg, "msg");
        if (this.options.getLogLevel() <= 5) {
            this.cashAppLogger.c(tag, msg);
        }
    }
}
