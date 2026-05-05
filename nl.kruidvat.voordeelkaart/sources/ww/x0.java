package ww;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: TimeProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lww/x0;", "Lww/w0;", "<init>", "()V", "Lww/v0;", "a", "()Lww/v0;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x0 implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f84912a = new x0();

    private x0() {
    }

    @Override // ww.w0
    public Time a() {
        return new Time(System.currentTimeMillis());
    }
}
