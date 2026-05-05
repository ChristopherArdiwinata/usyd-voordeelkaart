package gc;

import com.adyen.threeds2.R;
import dc.a;
import dc.d;
import gc.d;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r0;
import lc.ImageRequest;
import lc.Options;
import lc.SuccessResult;
import lc.o;
import mc.Size;
import mc.a;
import sc.g0;
import sc.t;
import wb.BitmapImage;
import wb.s;

/* JADX INFO: compiled from: MemoryCacheService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u001eB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010 \u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b \u0010\u0016J'\u0010#\u001a\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J-\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010-R\u0018\u00100\u001a\u00020\u0014*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001a\u00103\u001a\u0004\u0018\u000101*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u00102¨\u00064"}, d2 = {"Lgc/e;", "", "Lwb/s;", "imageLoader", "Llc/o;", "requestService", "Lsc/t;", "logger", "<init>", "(Lwb/s;Llc/o;Lsc/t;)V", "Llc/f;", "request", "Lgc/d$b;", "cacheKey", "Lgc/d$c;", "cacheValue", "Lmc/g;", "size", "Lmc/f;", "scale", "", "d", "(Llc/f;Lgc/d$b;Lgc/d$c;Lmc/g;Lmc/f;)Z", "mappedData", "Llc/m;", "options", "Lwb/j;", "eventListener", "f", "(Llc/f;Ljava/lang/Object;Llc/m;Lwb/j;)Lgc/d$b;", "a", "(Llc/f;Lgc/d$b;Lmc/g;Lmc/f;)Lgc/d$c;", "c", "Ldc/a$b;", "result", "h", "(Lgc/d$b;Llc/f;Ldc/a$b;)Z", "Ldc/d$a;", "chain", "Llc/q;", "g", "(Ldc/d$a;Llc/f;Lgc/d$b;Lgc/d$c;)Llc/q;", "Lwb/s;", "b", "Llc/o;", "Lsc/t;", "e", "(Lgc/d$c;)Z", "isSampled", "", "(Lgc/d$c;)Ljava/lang/String;", "diskCacheKey", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s imageLoader;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o requestService;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final t logger;

    /* JADX INFO: compiled from: MemoryCacheService.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f32099b;

        static {
            int[] iArr = new int[mc.f.values().length];
            try {
                iArr[mc.f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[mc.f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f32098a = iArr;
            int[] iArr2 = new int[mc.c.values().length];
            try {
                iArr2[mc.c.EXACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[mc.c.INEXACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f32099b = iArr2;
        }
    }

    public e(s sVar, o oVar, t tVar) {
        this.imageLoader = sVar;
        this.requestService = oVar;
        this.logger = tVar;
    }

    private final String b(d.Value value) {
        Object obj = value.a().get("coil#disk_cache_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private final boolean d(ImageRequest request, d.Key cacheKey, d.Value cacheValue, Size size, mc.f scale) {
        int iAbs;
        String str = cacheKey.a().get("coil#size");
        if (str != null) {
            if (kotlin.jvm.internal.s.e(str, size.toString())) {
                return true;
            }
            t tVar = this.logger;
            if (tVar != null) {
                t.a aVar = t.a.Debug;
                if (tVar.a().compareTo(aVar) <= 0) {
                    tVar.b("MemoryCacheService", aVar, request.getData() + ": Memory cached image's size (" + str + ") does not exactly match the target size (" + size + ").", null);
                }
            }
            return false;
        }
        if (!e(cacheValue) && (mc.h.b(size) || request.getPrecision() == mc.c.INEXACT)) {
            return true;
        }
        int i11 = cacheValue.getImage().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
        int i12 = cacheValue.getImage().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        Size sizeD = cacheValue.getImage() instanceof BitmapImage ? lc.g.d(request) : Size.f49703d;
        mc.a width = size.getWidth();
        int px2 = width instanceof a.C0743a ? ((a.C0743a) width).getPx() : Integer.MAX_VALUE;
        mc.a width2 = sizeD.getWidth();
        int iMin = Math.min(px2, width2 instanceof a.C0743a ? ((a.C0743a) width2).getPx() : Integer.MAX_VALUE);
        mc.a height = size.getHeight();
        int px3 = height instanceof a.C0743a ? ((a.C0743a) height).getPx() : Integer.MAX_VALUE;
        mc.a height2 = sizeD.getHeight();
        int iMin2 = Math.min(px3, height2 instanceof a.C0743a ? ((a.C0743a) height2).getPx() : Integer.MAX_VALUE);
        double d11 = ((double) iMin) / ((double) i11);
        double d12 = ((double) iMin2) / ((double) i12);
        int i13 = b.f32098a[((iMin == Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) ? mc.f.FIT : scale).ordinal()];
        if (i13 != 1) {
            if (i13 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (d11 < d12) {
                iAbs = Math.abs(iMin - i11);
            } else {
                iAbs = Math.abs(iMin2 - i12);
                d11 = d12;
            }
        } else if (d11 > d12) {
            iAbs = Math.abs(iMin - i11);
        } else {
            iAbs = Math.abs(iMin2 - i12);
            d11 = d12;
        }
        if (iAbs <= 1) {
            return true;
        }
        int i14 = b.f32099b[request.getPrecision().ordinal()];
        if (i14 == 1) {
            if (d11 == 1.0d) {
                return true;
            }
            t tVar2 = this.logger;
            if (tVar2 != null) {
                t.a aVar2 = t.a.Debug;
                if (tVar2.a().compareTo(aVar2) <= 0) {
                    tVar2.b("MemoryCacheService", aVar2, request.getData() + ": Memory cached image's size (" + i11 + ", " + i12 + ") does not exactly match the target size (" + iMin + ", " + iMin2 + ").", null);
                }
            }
            return false;
        }
        if (i14 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (d11 <= 1.0d) {
            return true;
        }
        t tVar3 = this.logger;
        if (tVar3 != null) {
            t.a aVar3 = t.a.Debug;
            if (tVar3.a().compareTo(aVar3) <= 0) {
                tVar3.b("MemoryCacheService", aVar3, request.getData() + ": Memory cached image's size (" + i11 + ", " + i12 + ") is smaller than the target size (" + iMin + ", " + iMin2 + ").", null);
            }
        }
        return false;
    }

    private final boolean e(d.Value value) {
        Object obj = value.a().get("coil#is_sampled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final d.Value a(ImageRequest request, d.Key cacheKey, Size size, mc.f scale) {
        if (!request.getMemoryCachePolicy().getReadEnabled()) {
            return null;
        }
        d dVarE = this.imageLoader.e();
        d.Value valueB = dVarE != null ? dVarE.b(cacheKey) : null;
        if (valueB == null || !c(request, cacheKey, valueB, size, scale)) {
            return null;
        }
        return valueB;
    }

    public final boolean c(ImageRequest request, d.Key cacheKey, d.Value cacheValue, Size size, mc.f scale) {
        if (this.requestService.e(request, cacheValue)) {
            return d(request, cacheKey, cacheValue, size, scale);
        }
        t tVar = this.logger;
        if (tVar == null) {
            return false;
        }
        t.a aVar = t.a.Debug;
        if (tVar.a().compareTo(aVar) > 0) {
            return false;
        }
        tVar.b("MemoryCacheService", aVar, request.getData() + ": Cached bitmap is hardware-backed, which is incompatible with the request.", null);
        return false;
    }

    public final d.Key f(ImageRequest request, Object mappedData, Options options, wb.j eventListener) {
        if (request.getMemoryCachePolicy() == lc.c.DISABLED) {
            return null;
        }
        if (request.getMemoryCacheKey() != null) {
            return new d.Key(request.getMemoryCacheKey(), request.r());
        }
        eventListener.j(request, mappedData);
        String strQ = g0.q(this.imageLoader.getComponents(), mappedData, options, this.logger, "MemoryCacheService");
        eventListener.i(request, strQ);
        if (strQ == null) {
            return null;
        }
        if (lc.g.f(request).isEmpty()) {
            return new d.Key(strQ, request.r());
        }
        Map mapW = r0.w(request.r());
        mapW.put("coil#size", options.getSize().toString());
        return new d.Key(strQ, mapW);
    }

    public final SuccessResult g(d.a chain, ImageRequest request, d.Key cacheKey, d.Value cacheValue) {
        return new SuccessResult(cacheValue.getImage(), request, ac.h.MEMORY_CACHE, cacheKey, b(cacheValue), e(cacheValue), g0.p(chain));
    }

    public final boolean h(d.Key cacheKey, ImageRequest request, a.ExecuteResult result) {
        d dVarE;
        if (cacheKey == null || !request.getMemoryCachePolicy().getWriteEnabled() || !result.getImage().getShareable() || (dVarE = this.imageLoader.e()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("coil#is_sampled", Boolean.valueOf(result.getIsSampled()));
        String diskCacheKey = result.getDiskCacheKey();
        if (diskCacheKey != null) {
            linkedHashMap.put("coil#disk_cache_key", diskCacheKey);
        }
        dVarE.i(cacheKey, new d.Value(result.getImage(), linkedHashMap));
        return true;
    }
}
