package wb;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import wb.Extras;
import wb.w;

/* JADX INFO: compiled from: imageLoaders.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0003\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0003\"\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0003\"\u0018\u0010\u0010\u001a\u00020\u0001*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u000f\"\u0018\u0010\u0012\u001a\u00020\u0005*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0011\"\u0018\u0010\u0014\u001a\u00020\b*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0013\"\u0018\u0010\u0016\u001a\u00020\u000b*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0015¨\u0006\u0017"}, d2 = {"Lwb/l$c;", "", "a", "Lwb/l$c;", "bitmapFactoryMaxParallelismKey", "Lac/q;", "b", "bitmapFactoryExifOrientationStrategyKey", "", "c", "imageDecoderEnabledKey", "", "d", "memoryCacheMaxSizePercentWhileInBackgroundKey", "Lwb/w$a;", "(Lwb/w$a;)I", "bitmapFactoryMaxParallelism", "(Lwb/w$a;)Lac/q;", "bitmapFactoryExifOrientationStrategy", "(Lwb/w$a;)Z", "imageDecoderEnabled", "(Lwb/w$a;)D", "memoryCacheMaxSizePercentWhileInBackground", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Extras.c<Integer> f83675a = new Extras.c<>(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Extras.c<ac.q> f83676b = new Extras.c<>(ac.q.f1517c);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Extras.c<Boolean> f83677c = new Extras.c<>(Boolean.TRUE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Extras.c<Double> f83678d = new Extras.c<>(Double.valueOf(1.0d));

    public static final ac.q a(w.Options options) {
        return (ac.q) m.c(options.getDefaults().getExtras(), f83676b);
    }

    public static final int b(w.Options options) {
        return ((Number) m.c(options.getDefaults().getExtras(), f83675a)).intValue();
    }

    public static final boolean c(w.Options options) {
        return ((Boolean) m.c(options.getDefaults().getExtras(), f83677c)).booleanValue();
    }

    public static final double d(w.Options options) {
        return ((Number) m.c(options.getDefaults().getExtras(), f83678d)).doubleValue();
    }
}
