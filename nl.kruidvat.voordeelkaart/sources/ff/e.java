package ff;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: AnalyticsPlatformParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u000e"}, d2 = {"Lff/e;", "", "<init>", "()V", "Lpf/d;", "Lff/d;", "c", "(Lpf/d;)Lff/d;", "", "a", "()Ljava/lang/String;", "platform", "b", "version", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f30293a = new e();

    /* JADX INFO: compiled from: AnalyticsPlatformParams.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30294a;

        static {
            int[] iArr = new int[pf.d.values().length];
            try {
                iArr[pf.d.ANDROID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[pf.d.FLUTTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[pf.d.REACT_NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30294a = iArr;
        }
    }

    private e() {
    }

    private final d c(pf.d dVar) {
        int i11 = a.f30294a[dVar.ordinal()];
        if (i11 == 1) {
            return d.ANDROID;
        }
        if (i11 == 2) {
            return d.FLUTTER;
        }
        if (i11 == 3) {
            return d.REACT_NATIVE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String a() {
        return c(pf.e.f61435a.a()).getValue();
    }

    public final String b() {
        return pf.e.f61435a.b();
    }
}
