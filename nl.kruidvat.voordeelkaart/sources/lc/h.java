package lc;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import androidx.view.Lifecycle;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import rc.b;
import rc.d;
import sc.h0;
import v4.o2;
import wb.Extras;
import wb.s;

/* JADX INFO: compiled from: imageRequests.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\n\"\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\f\"\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\f\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\f\"\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\f\"\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\f\"\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\f\"\u0015\u0010!\u001a\u00020\u0005*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u0015\u0010#\u001a\u00020\u000e*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\"\"\u0015\u0010#\u001a\u00020\u000e*\u00020$8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010%\"\u001b\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b*\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u0017\u0010+\u001a\u0004\u0018\u00010\u0011*\u00020$8G¢\u0006\u0006\u001a\u0004\b)\u0010*\"\u0015\u0010.\u001a\u00020\u0014*\u00020$8F¢\u0006\u0006\u001a\u0004\b,\u0010-\"\u0017\u00101\u001a\u0004\u0018\u00010\u0017*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b/\u00100\"\u0015\u00103\u001a\u00020\u0014*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u000f\u00102\"\u0015\u00104\u001a\u00020\u0014*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u0015\u00102\"\u0015\u00104\u001a\u00020\u0014*\u00020$8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010-\"\u001b\u00104\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b*\u00020&8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010(¨\u00065"}, d2 = {"Lwb/s$a;", "", "durationMillis", "a", "(Lwb/s$a;I)Lwb/s$a;", "Lrc/d$a;", "m", "(I)Lrc/d$a;", "factory", "n", "(Lwb/s$a;Lrc/d$a;)Lwb/s$a;", "Lwb/l$c;", "Lwb/l$c;", "transitionFactoryKey", "Landroid/graphics/Bitmap$Config;", "b", "bitmapConfigKey", "Landroid/graphics/ColorSpace;", "c", "colorSpaceKey", "", "d", "premultipliedAlphaKey", "Landroidx/lifecycle/Lifecycle;", "e", "lifecycleKey", "f", "allowHardwareKey", "g", "allowRgb565Key", "Llc/f;", "l", "(Llc/f;)Lrc/d$a;", "transitionFactory", "(Llc/f;)Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Llc/m;", "(Llc/m;)Landroid/graphics/Bitmap$Config;", "Lwb/l$c$a;", "h", "(Lwb/l$c$a;)Lwb/l$c;", "i", "(Llc/m;)Landroid/graphics/ColorSpace;", "colorSpace", "k", "(Llc/m;)Z", "premultipliedAlpha", "j", "(Llc/f;)Landroidx/lifecycle/Lifecycle;", "lifecycle", "(Llc/f;)Z", "allowHardware", "allowRgb565", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Extras.c<d.a> f47394a = new Extras.c<>(d.a.f65588b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Extras.c<Bitmap.Config> f47395b = new Extras.c<>(h0.a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Extras.c<ColorSpace> f47396c = new Extras.c<>(h0.c());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Extras.c<Boolean> f47397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Extras.c<Lifecycle> f47398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Extras.c<Boolean> f47399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Extras.c<Boolean> f47400g;

    static {
        Boolean bool = Boolean.TRUE;
        f47397d = new Extras.c<>(bool);
        f47398e = new Extras.c<>(null);
        f47399f = new Extras.c<>(bool);
        f47400g = new Extras.c<>(Boolean.FALSE);
    }

    public static final s.a a(s.a aVar, int i11) {
        return n(aVar, m(i11));
    }

    public static final boolean b(ImageRequest imageRequest) {
        return ((Boolean) wb.m.a(imageRequest, f47399f)).booleanValue();
    }

    public static final Extras.c<Boolean> c(Extras.c.Companion companion) {
        return f47400g;
    }

    public static final boolean d(ImageRequest imageRequest) {
        return ((Boolean) wb.m.a(imageRequest, f47400g)).booleanValue();
    }

    public static final boolean e(Options options) {
        return ((Boolean) wb.m.b(options, f47400g)).booleanValue();
    }

    public static final Bitmap.Config f(ImageRequest imageRequest) {
        return (Bitmap.Config) wb.m.a(imageRequest, f47395b);
    }

    public static final Bitmap.Config g(Options options) {
        return (Bitmap.Config) wb.m.b(options, f47395b);
    }

    public static final Extras.c<Bitmap.Config> h(Extras.c.Companion companion) {
        return f47395b;
    }

    public static final ColorSpace i(Options options) {
        return o2.a(wb.m.b(options, f47396c));
    }

    public static final Lifecycle j(ImageRequest imageRequest) {
        return (Lifecycle) wb.m.a(imageRequest, f47398e);
    }

    public static final boolean k(Options options) {
        return ((Boolean) wb.m.b(options, f47397d)).booleanValue();
    }

    public static final d.a l(ImageRequest imageRequest) {
        return (d.a) wb.m.a(imageRequest, f47394a);
    }

    private static final d.a m(int i11) {
        if (i11 <= 0) {
            return d.a.f65588b;
        }
        return new b.a(i11, false, 2, null);
    }

    public static final s.a n(s.a aVar, d.a aVar2) {
        aVar.getExtras().b(f47394a, aVar2);
        return aVar;
    }
}
