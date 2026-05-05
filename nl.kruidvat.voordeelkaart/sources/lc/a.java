package lc;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.view.Lifecycle;
import com.adyen.threeds2.R;
import f70.b2;
import gc.d;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import lc.ImageRequest;
import mc.Size;
import sc.c0;
import sc.h0;
import wb.BitmapImage;
import wb.Extras;

/* JADX INFO: compiled from: RequestService.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u0015*\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001b\u001a\u00020\u001a*\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020 2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J'\u0010-\u001a\u00020,2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020 H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010:R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010;R\u0014\u0010>\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010=¨\u0006?"}, d2 = {"Llc/a;", "Llc/o;", "Lwb/s;", "imageLoader", "Lsc/c0;", "systemCallbacks", "Lsc/t;", "logger", "<init>", "(Lwb/s;Lsc/c0;Lsc/t;)V", "Llc/f;", "Landroidx/lifecycle/Lifecycle;", "f", "(Llc/f;)Landroidx/lifecycle/Lifecycle;", "Lmc/i;", "m", "(Llc/f;)Lmc/i;", "Lmc/f;", "l", "(Llc/f;)Lmc/f;", "sizeResolver", "Lmc/c;", "k", "(Llc/f;Lmc/i;)Lmc/c;", "Lmc/g;", "size", "Lwb/l;", "j", "(Llc/f;Lmc/g;)Lwb/l;", "request", "Landroid/graphics/Bitmap$Config;", "requestedConfig", "", "i", "(Llc/f;Landroid/graphics/Bitmap$Config;)Z", "g", "(Llc/f;Lmc/g;)Z", "Llc/m;", "options", "h", "(Llc/m;)Z", "Lf70/b2;", "job", "findLifecycle", "Llc/n;", "c", "(Llc/f;Lf70/b2;Z)Llc/n;", "d", "(Llc/f;)Llc/f;", "b", "(Llc/f;Lmc/g;)Llc/m;", "a", "(Llc/m;)Llc/m;", "Lgc/d$c;", "cacheValue", "e", "(Llc/f;Lgc/d$c;)Z", "Lwb/s;", "Lsc/c0;", "Lsc/t;", "Lsc/n;", "Lsc/n;", "hardwareBitmapService", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final wb.s imageLoader;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c0 systemCallbacks;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final sc.t logger;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final sc.n hardwareBitmapService;

    public a(wb.s sVar, c0 c0Var, sc.t tVar) {
        this.imageLoader = sVar;
        this.systemCallbacks = c0Var;
        this.logger = tVar;
        this.hardwareBitmapService = sc.o.a(tVar);
    }

    private final Lifecycle f(ImageRequest imageRequest) {
        pc.a target = imageRequest.getTarget();
        return sc.d.e(target instanceof pc.b ? ((pc.b) target).getView().getContext() : imageRequest.getContext());
    }

    private final boolean g(ImageRequest request, Size size) {
        return (g.f(request).isEmpty() || kotlin.collections.n.d0(h0.f(), h.f(request))) && (!sc.b.d(h.f(request)) || (i(request, h.f(request)) && this.hardwareBitmapService.a(size)));
    }

    private final boolean h(Options options) {
        return !sc.b.d(h.g(options)) || this.hardwareBitmapService.getAllowHardware();
    }

    private final boolean i(ImageRequest request, Bitmap.Config requestedConfig) {
        if (!sc.b.d(requestedConfig)) {
            return true;
        }
        if (!h.b(request)) {
            return false;
        }
        pc.a target = request.getTarget();
        if (target instanceof pc.b) {
            View view = ((pc.b) target).getView();
            if (view.isAttachedToWindow() && !view.isHardwareAccelerated()) {
                return false;
            }
        }
        return true;
    }

    private final Extras j(ImageRequest imageRequest, Size size) {
        Bitmap.Config configF = h.f(imageRequest);
        boolean zD = h.d(imageRequest);
        if (!g(imageRequest, size)) {
            configF = Bitmap.Config.ARGB_8888;
        }
        boolean z11 = zD && g.f(imageRequest).isEmpty() && configF != Bitmap.Config.ALPHA_8;
        Extras.a aVar = new Extras.a((Map<Extras.c<?>, ? extends Object>) r0.o(imageRequest.getDefaults().getExtras().b(), imageRequest.getExtras().b()));
        if (configF != h.f(imageRequest)) {
            aVar = aVar.b(h.h(Extras.c.INSTANCE), configF);
        }
        if (z11 != h.d(imageRequest)) {
            aVar = aVar.b(h.c(Extras.c.INSTANCE), Boolean.valueOf(z11));
        }
        return aVar.a();
    }

    private final mc.c k(ImageRequest imageRequest, mc.i iVar) {
        return (imageRequest.getDefined().getSizeResolver() == null && kotlin.jvm.internal.s.e(iVar, mc.i.f49707b)) ? mc.c.INEXACT : ((imageRequest.getTarget() instanceof pc.b) && (iVar instanceof mc.k) && (((pc.b) imageRequest.getTarget()).getView() instanceof ImageView) && ((pc.b) imageRequest.getTarget()).getView() == ((mc.k) iVar).getView()) ? mc.c.INEXACT : mc.c.EXACT;
    }

    private final mc.f l(ImageRequest imageRequest) {
        pc.a target = imageRequest.getTarget();
        pc.b bVar = target instanceof pc.b ? (pc.b) target : null;
        View view = bVar != null ? bVar.getView() : null;
        ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
        return imageView != null ? h0.e(imageView) : imageRequest.getScale();
    }

    private final mc.i m(ImageRequest imageRequest) {
        ImageView.ScaleType scaleType;
        if (!(imageRequest.getTarget() instanceof pc.b)) {
            return mc.i.f49707b;
        }
        View view = ((pc.b) imageRequest.getTarget()).getView();
        return ((view instanceof ImageView) && ((scaleType = ((ImageView) view).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) ? mc.i.f49707b : mc.l.b(view, false, 2, null);
    }

    @Override // lc.o
    public Options a(Options options) {
        boolean z11;
        Extras extras = options.getExtras();
        if (h(options)) {
            z11 = false;
        } else {
            extras = extras.d().b(h.h(Extras.c.INSTANCE), Bitmap.Config.ARGB_8888).a();
            z11 = true;
        }
        return z11 ? Options.b(options, null, null, null, null, null, null, null, null, null, extras, 511, null) : options;
    }

    @Override // lc.o
    public Options b(ImageRequest request, Size size) {
        return new Options(request.getContext(), size, request.getScale(), request.getPrecision(), request.getDiskCacheKey(), request.getFileSystem(), request.getMemoryCachePolicy(), request.getDiskCachePolicy(), request.getNetworkCachePolicy(), j(request, size));
    }

    @Override // lc.o
    public n c(ImageRequest request, b2 job, boolean findLifecycle) {
        pc.a target = request.getTarget();
        if (target instanceof pc.b) {
            Lifecycle lifecycleJ = h.j(request);
            if (lifecycleJ == null) {
                lifecycleJ = f(request);
            }
            return new s(this.imageLoader, request, (pc.b) target, lifecycleJ, job);
        }
        Lifecycle lifecycleJ2 = h.j(request);
        if (lifecycleJ2 == null) {
            lifecycleJ2 = findLifecycle ? f(request) : null;
        }
        return lifecycleJ2 != null ? new j(lifecycleJ2, job) : b.d(b.e(job));
    }

    @Override // lc.o
    public ImageRequest d(ImageRequest request) {
        ImageRequest.a aVarD = ImageRequest.A(request, null, 1, null).d(this.imageLoader.b());
        mc.i sizeResolver = request.getDefined().getSizeResolver();
        if (sizeResolver == null) {
            sizeResolver = m(request);
            aVarD.g(sizeResolver);
        }
        if (request.getDefined().getScale() == null) {
            aVarD.f(l(request));
        }
        if (request.getDefined().getPrecision() == null) {
            aVarD.e(k(request, sizeResolver));
        }
        return aVarD.a();
    }

    @Override // lc.o
    public boolean e(ImageRequest request, d.Value cacheValue) {
        wb.n image = cacheValue.getImage();
        BitmapImage bitmapImage = image instanceof BitmapImage ? (BitmapImage) image : null;
        if (bitmapImage == null) {
            return true;
        }
        return i(request, sc.b.c(bitmapImage.getBitmap()));
    }
}
