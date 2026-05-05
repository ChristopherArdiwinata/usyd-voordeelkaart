package wb;

import android.content.Context;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.e1;
import f70.k2;
import gc.d;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import lc.ImageRequest;
import wb.Extras;
import wb.j;
import wb.s;
import wb.w;

/* JADX INFO: compiled from: ImageLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0017J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0001"}, d2 = {"Lwb/s;", "", "Llc/f;", "request", "Llc/d;", "d", "(Llc/f;)Llc/d;", "Llc/i;", "c", "(Llc/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Llc/f$b;", "b", "()Llc/f$b;", "defaults", "Lwb/h;", "getComponents", "()Lwb/h;", "components", "Lgc/d;", "e", "()Lgc/d;", "memoryCache", "Lbc/a;", "a", "()Lbc/a;", "diskCache", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface s {

    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\b\u0016\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0010\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0018R \u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010'R\u0017\u0010-\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,¨\u0006."}, d2 = {"Lwb/s$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "<init>", "(Landroid/content/Context;)V", "Lwb/h;", "components", "h", "(Lwb/h;)Lwb/s$a;", "Lwb/s;", "d", "()Lwb/s;", "a", "Landroid/content/Context;", "application", "Llc/f$b;", "b", "Llc/f$b;", "defaults", "Ll30/m;", "Lp30/h;", "c", "Ll30/m;", "mainCoroutineContextLazy", "Lgc/d;", "memoryCacheLazy", "Lbc/a;", "e", "diskCacheLazy", "Lwb/j$c;", "f", "Lwb/j$c;", "eventListenerFactory", "g", "Lwb/h;", "componentRegistry", "Lsc/t;", "Lsc/t;", "logger", "Lwb/l$a;", "i", "Lwb/l$a;", "()Lwb/l$a;", "extras", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Context application;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private ImageRequest.Defaults defaults = ImageRequest.Defaults.f47362p;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private l30.m<? extends p30.h> mainCoroutineContextLazy = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private l30.m<? extends gc.d> memoryCacheLazy = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private l30.m<? extends bc.a> diskCacheLazy = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private j.c eventListenerFactory = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private h componentRegistry = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private sc.t logger = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final Extras.a extras = new Extras.a();

        public a(Context context) {
            this.application = sc.d.b(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final k2 e() {
            return e1.c().X1();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final gc.d f(a aVar) {
            return d.a.d(new d.a(), aVar.application, 0.0d, 2, null).b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final bc.a g() {
            return bc.g.d();
        }

        public final s d() {
            Context context = this.application;
            ImageRequest.Defaults defaults = this.defaults;
            ImageRequest.Defaults defaultsA = defaults.a((8191 & 1) != 0 ? defaults.fileSystem : null, (8191 & 2) != 0 ? defaults.interceptorCoroutineContext : null, (8191 & 4) != 0 ? defaults.fetcherCoroutineContext : null, (8191 & 8) != 0 ? defaults.decoderCoroutineContext : null, (8191 & 16) != 0 ? defaults.memoryCachePolicy : null, (8191 & 32) != 0 ? defaults.diskCachePolicy : null, (8191 & 64) != 0 ? defaults.networkCachePolicy : null, (8191 & 128) != 0 ? defaults.placeholderFactory : null, (8191 & 256) != 0 ? defaults.errorFactory : null, (8191 & 512) != 0 ? defaults.fallbackFactory : null, (8191 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? defaults.sizeResolver : null, (8191 & 2048) != 0 ? defaults.scale : null, (8191 & 4096) != 0 ? defaults.precision : null, (8191 & 8192) != 0 ? defaults.extras : this.extras.a());
            l30.m<? extends p30.h> mVarB = this.mainCoroutineContextLazy;
            if (mVarB == null) {
                mVarB = l30.n.b(new z30.a() { // from class: wb.p
                    @Override // z30.a
                    public final Object invoke() {
                        return s.a.e();
                    }
                });
            }
            l30.m<? extends gc.d> mVarB2 = this.memoryCacheLazy;
            if (mVarB2 == null) {
                mVarB2 = l30.n.b(new z30.a() { // from class: wb.q
                    @Override // z30.a
                    public final Object invoke() {
                        return s.a.f(this.f83664a);
                    }
                });
            }
            l30.m<? extends bc.a> mVarB3 = this.diskCacheLazy;
            if (mVarB3 == null) {
                mVarB3 = l30.n.b(new z30.a() { // from class: wb.r
                    @Override // z30.a
                    public final Object invoke() {
                        return s.a.g();
                    }
                });
            }
            j.c cVar = this.eventListenerFactory;
            if (cVar == null) {
                cVar = j.c.f83655b;
            }
            h hVar = this.componentRegistry;
            if (hVar == null) {
                hVar = new h();
            }
            return new w(new w.Options(context, defaultsA, mVarB, mVarB2, mVarB3, cVar, hVar, this.logger));
        }

        public final a h(h components) {
            this.componentRegistry = components;
            return this;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Extras.a getExtras() {
            return this.extras;
        }
    }

    bc.a a();

    ImageRequest.Defaults b();

    Object c(ImageRequest imageRequest, Continuation<? super lc.i> continuation);

    lc.d d(ImageRequest request);

    gc.d e();

    h getComponents();
}
