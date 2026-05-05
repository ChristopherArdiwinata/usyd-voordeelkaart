package xf;

import android.os.Build;
import android.util.Log;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: LogcatLogger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019¨\u0006\u001b"}, d2 = {"Lxf/e;", "Lsf/b;", "<init>", "()V", "", "message", "", "throwable", "d", "(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;", "", "priority", "tag", "Ll30/j0;", "e", "(ILjava/lang/String;Ljava/lang/String;)V", "Lsf/a;", "level", "", "b", "(Lsf/a;)Z", "c", "(Lsf/a;)V", "a", "(Lsf/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "Lsf/a;", "minLogLevel", "checkout-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements sf.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private sf.a minLogLevel = sf.a.NONE;

    private final String d(String message, Throwable throwable) {
        if (throwable == null) {
            return message;
        }
        return message + ": " + Log.getStackTraceString(throwable);
    }

    private final void e(int priority, String tag, String message) {
        if (priority != sf.a.NONE.getPriority()) {
            if (priority == 7) {
                Log.wtf(tag, message);
            } else {
                Log.println(priority, tag, message);
            }
        }
    }

    @Override // sf.b
    public void a(sf.a level, String tag, String message, Throwable throwable) {
        String strSubstring;
        s.i(level, "level");
        s.i(tag, "tag");
        s.i(message, "message");
        int i11 = 0;
        if (tag.length() > 23 && Build.VERSION.SDK_INT < 26) {
            tag = tag.substring(0, 23);
            s.h(tag, "substring(...)");
        }
        String strD = d(message, throwable);
        if (strD.length() < 2048) {
            e(level.getPriority(), tag, strD);
            return;
        }
        int length = strD.length() / 2048;
        if (length < 0) {
            return;
        }
        while (true) {
            if (i11 != length) {
                strSubstring = strD.substring(i11 * 2048, (i11 + 1) * 2048);
                s.h(strSubstring, "substring(...)");
            } else {
                strSubstring = strD.substring(i11 * 2048);
                s.h(strSubstring, "substring(...)");
            }
            e(level.getPriority(), tag + "-" + i11, strSubstring);
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    @Override // sf.b
    public boolean b(sf.a level) {
        s.i(level, "level");
        return level.getPriority() >= this.minLogLevel.getPriority();
    }

    @Override // sf.b
    public void c(sf.a level) {
        s.i(level, "level");
        this.minLogLevel = level;
    }
}
