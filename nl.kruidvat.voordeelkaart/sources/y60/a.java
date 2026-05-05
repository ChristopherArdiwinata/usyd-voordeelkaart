package y60;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: TimeSource.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H¦\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ly60/a;", "Ly60/v;", "", "other", "Ly60/b;", "b0", "(Ly60/a;)J", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface a extends v, Comparable<a> {

    /* JADX INFO: renamed from: y60.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TimeSource.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C1320a {
        public static int a(a aVar, a other) {
            kotlin.jvm.internal.s.i(other, "other");
            return b.n(aVar.b0(other), b.INSTANCE.e());
        }
    }

    long b0(a other);
}
