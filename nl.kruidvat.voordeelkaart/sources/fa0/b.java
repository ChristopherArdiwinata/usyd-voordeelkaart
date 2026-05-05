package fa0;

import com.adyen.threeds2.R;
import fa0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AppException.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0001\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "Lfa0/a;", "b", "(Ljava/lang/Throwable;)Lfa0/a;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final <T> T a(T t11) throws a.f {
        if (t11 != null) {
            return t11;
        }
        throw new a.f(null, 1, null);
    }

    public static final a b(Throwable th2) {
        s.i(th2, "<this>");
        return th2 instanceof a ? (a) th2 : new a.f(th2);
    }
}
