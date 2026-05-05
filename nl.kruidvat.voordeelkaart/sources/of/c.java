package of;

import com.adyen.threeds2.R;
import df.AnalyticsConfiguration;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: AnalyticsParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ldf/g;", "analyticsConfiguration", "Lof/d;", "b", "(Ldf/g;)Lof/d;", "components-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: compiled from: AnalyticsParams.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57968a;

        static {
            int[] iArr = new int[df.h.values().length];
            try {
                iArr[df.h.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[df.h.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f57968a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d b(AnalyticsConfiguration analyticsConfiguration) {
        df.h level = analyticsConfiguration != null ? analyticsConfiguration.getLevel() : null;
        int i11 = level == null ? -1 : a.f57968a[level.ordinal()];
        if (i11 == -1) {
            return d.ALL;
        }
        if (i11 == 1) {
            return d.ALL;
        }
        if (i11 == 2) {
            return d.INITIAL;
        }
        throw new NoWhenBranchMatchedException();
    }
}
