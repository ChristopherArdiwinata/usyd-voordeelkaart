package xw;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ww.s0;

/* JADX INFO: compiled from: CrashEventReceiver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003R(\u0010\r\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\b\u0005\u0010\u0007\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lxw/a;", "", "<init>", "()V", "Ll30/j0;", "b", "Lww/s0;", "Lww/s0;", "a", "()Lww/s0;", "c", "(Lww/s0;)V", "getSharedSessionRepository$com_google_firebase_firebase_sessions$annotations", "sharedSessionRepository", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f88390a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static s0 sharedSessionRepository;

    private a() {
    }

    public static final void b() {
        try {
            if (sharedSessionRepository == null) {
                f88390a.c(s0.INSTANCE.a());
            }
            a aVar = f88390a;
            if (aVar.a().a()) {
                aVar.a().b();
            }
        } catch (Exception unused) {
        }
    }

    public final s0 a() {
        s0 s0Var = sharedSessionRepository;
        if (s0Var != null) {
            return s0Var;
        }
        s.y("sharedSessionRepository");
        return null;
    }

    public final void c(s0 s0Var) {
        s.i(s0Var, "<set-?>");
        sharedSessionRepository = s0Var;
    }
}
