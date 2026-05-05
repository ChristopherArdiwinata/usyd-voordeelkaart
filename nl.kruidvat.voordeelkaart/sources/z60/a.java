package z60;

import com.adyen.threeds2.R;
import java.security.SecureRandom;
import kotlin.Metadata;

/* JADX INFO: compiled from: UuidJVM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lz60/a;", "", "<init>", "()V", "Ljava/security/SecureRandom;", "b", "Ljava/security/SecureRandom;", "a", "()Ljava/security/SecureRandom;", "instance", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f91987a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final SecureRandom instance = new SecureRandom();

    private a() {
    }

    public final SecureRandom a() {
        return instance;
    }
}
