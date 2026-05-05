package ub;

import android.util.Log;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CashAppLoggerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\tJ)\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010¨\u0006\u0012"}, d2 = {"Lub/d;", "Lub/b;", "<init>", "()V", "", "tag", "msg", "Ll30/j0;", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "c", "", "throwable", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "Lub/c;", "Lub/c;", "history", "logging_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c history = new c();

    @Override // ub.b
    public void a(String tag, String msg, Throwable throwable) {
        s.i(tag, "tag");
        s.i(msg, "msg");
        this.history.a(new CashAppLogEntry(6, tag, msg, throwable));
        Log.e(tag, msg, throwable);
    }

    @Override // ub.b
    public void b(String tag, String msg) {
        s.i(tag, "tag");
        s.i(msg, "msg");
        this.history.a(new CashAppLogEntry(2, tag, msg, null, 8, null));
        Log.v(tag, msg);
    }

    @Override // ub.b
    public void c(String tag, String msg) {
        s.i(tag, "tag");
        s.i(msg, "msg");
        this.history.a(new CashAppLogEntry(5, tag, msg, null, 8, null));
        Log.w(tag, msg);
    }
}
