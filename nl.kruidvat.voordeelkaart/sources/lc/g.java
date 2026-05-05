package lc;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import mc.Size;
import wb.Extras;
import wb.s;

/* JADX INFO: compiled from: imageRequests.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\" \u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\b\"\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\b\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\b\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\b\"\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0015\u0010\u0016\u001a\u00020\n*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0015\"\u0015\u0010\u0016\u001a\u00020\n*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0015\u0010\u001b\u001a\u00020\u0001*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u001a\"\u0015\u0010\u001d\u001a\u00020\u0001*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\r\u0010\u001c¨\u0006\u001e"}, d2 = {"Lwb/s$a;", "", "enable", "a", "(Lwb/s$a;Z)Lwb/s$a;", "Lwb/l$c;", "", "Lqc/a;", "Lwb/l$c;", "transformationsKey", "Lmc/g;", "b", "maxBitmapSizeKey", "c", "addLastModifiedToFileCacheKeyKey", "d", "allowConversionToBitmapKey", "Llc/f;", "f", "(Llc/f;)Ljava/util/List;", "transformations", "(Llc/f;)Lmc/g;", "maxBitmapSize", "Llc/m;", "e", "(Llc/m;)Lmc/g;", "(Llc/m;)Z", "addLastModifiedToFileCacheKey", "(Llc/f;)Z", "allowConversionToBitmap", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Extras.c<List<qc.a>> f47390a = new Extras.c<>(kotlin.collections.u.n());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Extras.c<Size> f47391b = new Extras.c<>(mc.h.a(4096, 4096));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Extras.c<Boolean> f47392c = new Extras.c<>(Boolean.FALSE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Extras.c<Boolean> f47393d = new Extras.c<>(Boolean.TRUE);

    public static final s.a a(s.a aVar, boolean z11) {
        return h.a(aVar, z11 ? 200 : 0);
    }

    public static final boolean b(Options options) {
        return ((Boolean) wb.m.b(options, f47392c)).booleanValue();
    }

    public static final boolean c(ImageRequest imageRequest) {
        return ((Boolean) wb.m.a(imageRequest, f47393d)).booleanValue();
    }

    public static final Size d(ImageRequest imageRequest) {
        return (Size) wb.m.a(imageRequest, f47391b);
    }

    public static final Size e(Options options) {
        return (Size) wb.m.b(options, f47391b);
    }

    public static final List<qc.a> f(ImageRequest imageRequest) {
        return (List) wb.m.a(imageRequest, f47390a);
    }
}
