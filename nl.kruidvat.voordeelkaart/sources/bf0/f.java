package bf0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: HttpMethod.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lbf0/f;", "", "<init>", "()V", "", "method", "", "d", "(Ljava/lang/String;)Z", "a", "c", "b", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f10329a = new f();

    private f() {
    }

    public static final boolean a(String method) {
        s.i(method, "method");
        return (s.e(method, "GET") || s.e(method, "HEAD")) ? false : true;
    }

    public static final boolean d(String method) {
        s.i(method, "method");
        return s.e(method, "POST") || s.e(method, "PUT") || s.e(method, "PATCH") || s.e(method, "PROPPATCH") || s.e(method, "REPORT");
    }

    public final boolean b(String method) {
        s.i(method, "method");
        return !s.e(method, "PROPFIND");
    }

    public final boolean c(String method) {
        s.i(method, "method");
        return s.e(method, "PROPFIND");
    }
}
