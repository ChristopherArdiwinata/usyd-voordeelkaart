package ww;

import com.adyen.threeds2.R;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: UuidGenerator.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lww/z0;", "Lww/y0;", "<init>", "()V", "Ljava/util/UUID;", "next", "()Ljava/util/UUID;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z0 f84915a = new z0();

    private z0() {
    }

    @Override // ww.y0
    public UUID next() {
        UUID uuidRandomUUID = UUID.randomUUID();
        kotlin.jvm.internal.s.h(uuidRandomUUID, "randomUUID(...)");
        return uuidRandomUUID;
    }
}
