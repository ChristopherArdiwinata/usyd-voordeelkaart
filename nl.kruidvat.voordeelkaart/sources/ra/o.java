package ra;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: InputMerger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"", "className", "Lra/m;", "a", "(Ljava/lang/String;)Lra/m;", "Ljava/lang/String;", "TAG", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f64899a;

    static {
        String strI = w.i("InputMerger");
        kotlin.jvm.internal.s.h(strI, "tagWithPrefix(...)");
        f64899a = strI;
    }

    public static final m a(String className) {
        kotlin.jvm.internal.s.i(className, "className");
        try {
            Object objNewInstance = Class.forName(className).getDeclaredConstructor(null).newInstance(null);
            kotlin.jvm.internal.s.g(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (m) objNewInstance;
        } catch (Exception e11) {
            w.e().d(f64899a, "Trouble instantiating " + className, e11);
            return null;
        }
    }
}
