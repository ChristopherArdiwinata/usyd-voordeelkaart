package aa0;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Flavors.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\tJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\tJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Laa0/f;", "", "<init>", "()V", "Laa0/g;", "b", "()Laa0/g;", "", "d", "()Z", "c", "e", "Laa0/e;", "a", "()Laa0/e;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f1293a = new f();

    private f() {
    }

    private final g b() {
        try {
            return g.valueOf("prod");
        } catch (Exception unused) {
            return null;
        }
    }

    public final e a() {
        try {
            return e.valueOf("kvn");
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean c() {
        return a() == e.kvb;
    }

    public final boolean d() {
        return a() == e.kvn;
    }

    public final boolean e() {
        return b() == g.prod;
    }
}
