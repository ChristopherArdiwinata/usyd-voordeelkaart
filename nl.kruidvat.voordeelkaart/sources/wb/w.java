package wb;

import android.content.Context;
import com.adyen.threeds2.R;
import f70.o0;
import f70.p0;
import f70.v0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import lc.ImageRequest;
import mc.Size;
import sc.t;
import wb.j;

/* JADX INFO: compiled from: RealImageLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010-R\u001a\u00104\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0014\u00107\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u00106R\u001d\u0010<\u001a\u0004\u0018\u0001088VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b0\u00109*\u0004\b:\u0010;R\u001d\u0010@\u001a\u0004\u0018\u00010=8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b!\u0010>*\u0004\b?\u0010;R\u000b\u0010B\u001a\u00020A8\u0002X\u0082\u0004¨\u0006C"}, d2 = {"Lwb/w;", "Lwb/s;", "Lwb/w$a;", "options", "<init>", "(Lwb/w$a;)V", "Llc/f;", "initialRequest", "", "type", "Llc/i;", "g", "(Llc/f;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Llc/q;", "result", "Lpc/a;", "target", "Lwb/j;", "eventListener", "Ll30/j0;", "k", "(Llc/q;Lpc/a;Lwb/j;)V", "Llc/e;", "j", "(Llc/e;Lpc/a;Lwb/j;)V", "request", "i", "(Llc/f;Lwb/j;)V", "Llc/d;", "d", "(Llc/f;)Llc/d;", "c", "(Llc/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lwb/w$a;", "h", "()Lwb/w$a;", "Lf70/o0;", "b", "Lf70/o0;", "scope", "Lsc/c0;", "Lsc/c0;", "systemCallbacks", "Llc/o;", "Llc/o;", "requestService", "Lwb/h;", "e", "Lwb/h;", "getComponents", "()Lwb/h;", "components", "Llc/f$b;", "()Llc/f$b;", "defaults", "Lgc/d;", "()Lgc/d;", "getMemoryCache$delegate", "(Lwb/w;)Ljava/lang/Object;", "memoryCache", "Lbc/a;", "()Lbc/a;", "getDiskCache$delegate", "diskCache", "Lkotlinx/atomicfu/AtomicBoolean;", "shutdown", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w implements s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f83679g = AtomicIntegerFieldUpdater.newUpdater(w.class, "f");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o0 scope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final sc.c0 systemCallbacks;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final lc.o requestService;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final h components;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile /* synthetic */ int f83685f;

    /* JADX INFO: renamed from: wb.w$a, reason: from toString */
    /* JADX INFO: compiled from: RealImageLoader.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b(\u0010)R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00078\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b*\u0010)R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b,\u0010/R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b(\u00100\u001a\u0004\b#\u00101R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b+\u00102\u001a\u0004\b-\u00103¨\u00064"}, d2 = {"Lwb/w$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "application", "Llc/f$b;", "defaults", "Ll30/m;", "Lp30/h;", "mainCoroutineContextLazy", "Lgc/d;", "memoryCacheLazy", "Lbc/a;", "diskCacheLazy", "Lwb/j$c;", "eventListenerFactory", "Lwb/h;", "componentRegistry", "Lsc/t;", "logger", "<init>", "(Landroid/content/Context;Llc/f$b;Ll30/m;Ll30/m;Ll30/m;Lwb/j$c;Lwb/h;Lsc/t;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/content/Context;", "()Landroid/content/Context;", "b", "Llc/f$b;", "c", "()Llc/f$b;", "Ll30/m;", "g", "()Ll30/m;", "d", "h", "e", "f", "Lwb/j$c;", "()Lwb/j$c;", "Lwb/h;", "()Lwb/h;", "Lsc/t;", "()Lsc/t;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Options {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Context application;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final ImageRequest.Defaults defaults;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final l30.m<p30.h> mainCoroutineContextLazy;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final l30.m<gc.d> memoryCacheLazy;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final l30.m<bc.a> diskCacheLazy;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final j.c eventListenerFactory;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
        private final h componentRegistry;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
        private final sc.t logger;

        /* JADX WARN: Multi-variable type inference failed */
        public Options(Context context, ImageRequest.Defaults defaults, l30.m<? extends p30.h> mVar, l30.m<? extends gc.d> mVar2, l30.m<? extends bc.a> mVar3, j.c cVar, h hVar, sc.t tVar) {
            this.application = context;
            this.defaults = defaults;
            this.mainCoroutineContextLazy = mVar;
            this.memoryCacheLazy = mVar2;
            this.diskCacheLazy = mVar3;
            this.eventListenerFactory = cVar;
            this.componentRegistry = hVar;
            this.logger = tVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Context getApplication() {
            return this.application;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final h getComponentRegistry() {
            return this.componentRegistry;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ImageRequest.Defaults getDefaults() {
            return this.defaults;
        }

        public final l30.m<bc.a> d() {
            return this.diskCacheLazy;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final j.c getEventListenerFactory() {
            return this.eventListenerFactory;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            return kotlin.jvm.internal.s.e(this.application, options.application) && kotlin.jvm.internal.s.e(this.defaults, options.defaults) && kotlin.jvm.internal.s.e(this.mainCoroutineContextLazy, options.mainCoroutineContextLazy) && kotlin.jvm.internal.s.e(this.memoryCacheLazy, options.memoryCacheLazy) && kotlin.jvm.internal.s.e(this.diskCacheLazy, options.diskCacheLazy) && kotlin.jvm.internal.s.e(this.eventListenerFactory, options.eventListenerFactory) && kotlin.jvm.internal.s.e(this.componentRegistry, options.componentRegistry) && kotlin.jvm.internal.s.e(this.logger, options.logger);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final sc.t getLogger() {
            return this.logger;
        }

        public final l30.m<p30.h> g() {
            return this.mainCoroutineContextLazy;
        }

        public final l30.m<gc.d> h() {
            return this.memoryCacheLazy;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((this.application.hashCode() * 31) + this.defaults.hashCode()) * 31) + this.mainCoroutineContextLazy.hashCode()) * 31) + this.memoryCacheLazy.hashCode()) * 31) + this.diskCacheLazy.hashCode()) * 31) + this.eventListenerFactory.hashCode()) * 31) + this.componentRegistry.hashCode()) * 31;
            sc.t tVar = this.logger;
            return iHashCode + (tVar == null ? 0 : tVar.hashCode());
        }

        public String toString() {
            return "Options(application=" + this.application + ", defaults=" + this.defaults + ", mainCoroutineContextLazy=" + this.mainCoroutineContextLazy + ", memoryCacheLazy=" + this.memoryCacheLazy + ", diskCacheLazy=" + this.diskCacheLazy + ", eventListenerFactory=" + this.eventListenerFactory + ", componentRegistry=" + this.componentRegistry + ", logger=" + this.logger + ')';
        }
    }

    /* JADX INFO: compiled from: RealImageLoader.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.RealImageLoader$enqueue$job$1", f = "RealImageLoader.kt", l = {R.styleable.AppCompatTheme_dropdownListPreferredItemHeight}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Llc/i;", "<anonymous>", "(Lf70/o0;)Llc/i;"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super lc.i>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83694a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ImageRequest f83696c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ImageRequest imageRequest, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f83696c = imageRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return w.this.new b(this.f83696c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super lc.i> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f83694a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            w wVar = w.this;
            ImageRequest imageRequest = this.f83696c;
            this.f83694a = 1;
            Object objG = wVar.g(imageRequest, 0, this);
            return objG == objF ? objF : objG;
        }
    }

    /* JADX INFO: compiled from: RealImageLoader.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.RealImageLoader$execute$2", f = "RealImageLoader.kt", l = {R.styleable.AppCompatTheme_panelMenuListTheme}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Llc/i;", "<anonymous>", "(Lf70/o0;)Llc/i;"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super lc.i>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f83697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f83698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f83699c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ImageRequest f83701e;

        /* JADX INFO: compiled from: RealImageLoader.kt */
        @kotlin.coroutines.jvm.internal.f(c = "coil3.RealImageLoader$execute$2$job$1", f = "RealImageLoader.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingLeft}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Llc/i;", "<anonymous>", "(Lf70/o0;)Llc/i;"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super lc.i>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f83702a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ w f83703b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ImageRequest f83704c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(w wVar, ImageRequest imageRequest, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f83703b = wVar;
                this.f83704c = imageRequest;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f83703b, this.f83704c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super lc.i> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f83702a;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                    return obj;
                }
                l30.v.b(obj);
                w wVar = this.f83703b;
                ImageRequest imageRequest = this.f83704c;
                this.f83702a = 1;
                Object objG = wVar.g(imageRequest, 1, this);
                return objG == objF ? objF : objG;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ImageRequest imageRequest, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f83701e = imageRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            c cVar = w.this.new c(this.f83701e, continuation);
            cVar.f83699c = obj;
            return cVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super lc.i> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o0 o0Var = (o0) this.f83699c;
            Object objF = q30.b.f();
            int i11 = this.f83698b;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            v0 v0VarB = f70.k.b(o0Var, w.this.getOptions().g().getValue(), null, new a(w.this, this.f83701e, null), 2, null);
            v0<lc.i> v0VarA = a0.c(this.f83701e, v0VarB).a();
            this.f83699c = kotlin.coroutines.jvm.internal.l.a(o0Var);
            this.f83697a = kotlin.coroutines.jvm.internal.l.a(v0VarB);
            this.f83698b = 1;
            Object objA0 = v0VarA.a0(this);
            return objA0 == objF ? objF : objA0;
        }
    }

    /* JADX INFO: compiled from: RealImageLoader.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.RealImageLoader", f = "RealImageLoader.kt", l = {R.styleable.AppCompatTheme_windowActionBar, 129, 133}, m = "execute")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f83705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f83706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f83707c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f83708d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f83709e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f83710f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f83711g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f83712h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        /* synthetic */ Object f83713i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f83715k;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f83713i = obj;
            this.f83715k |= Integer.MIN_VALUE;
            return w.this.g(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: RealImageLoader.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.RealImageLoader$execute$result$1", f = "RealImageLoader.kt", l = {142}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Llc/i;", "<anonymous>", "(Lf70/o0;)Llc/i;"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super lc.i>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ImageRequest f83717b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w f83718c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Size f83719d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ j f83720e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ n f83721f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ImageRequest imageRequest, w wVar, Size size, j jVar, n nVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f83717b = imageRequest;
            this.f83718c = wVar;
            this.f83719d = size;
            this.f83720e = jVar;
            this.f83721f = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f83717b, this.f83718c, this.f83719d, this.f83720e, this.f83721f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super lc.i> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f83716a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            dc.e eVar = new dc.e(this.f83717b, this.f83718c.getComponents().g(), 0, this.f83717b, this.f83719d, this.f83720e, this.f83721f != null);
            this.f83716a = 1;
            Object objH = eVar.h(this);
            return objH == objF ? objF : objH;
        }
    }

    public w(Options options) {
        this.options = options;
        this.scope = z.c(options.getLogger());
        sc.c0 c0VarA = sc.d0.a(this);
        this.systemCallbacks = c0VarA;
        lc.o oVarA = lc.p.a(this, c0VarA, options.getLogger());
        this.requestService = oVarA;
        options.h();
        options.d();
        this.components = z.e(c0.a(b0.a(a0.a(z.f(options.getComponentRegistry().k(), options), options), options), options)).i(new dc.a(this, c0VarA, oVarA, options.getLogger())).p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ae A[Catch: all -> 0x0059, TryCatch #3 {all -> 0x0059, blocks: (B:15:0x0054, B:71:0x01a8, B:73:0x01ae, B:74:0x01b9, B:76:0x01bd, B:79:0x01cb, B:80:0x01d0), top: B:100:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b9 A[Catch: all -> 0x0059, TryCatch #3 {all -> 0x0059, blocks: (B:15:0x0054, B:71:0x01a8, B:73:0x01ae, B:74:0x01b9, B:76:0x01bd, B:79:0x01cb, B:80:0x01d0), top: B:100:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(lc.ImageRequest r17, int r18, kotlin.coroutines.Continuation<? super lc.i> r19) {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wb.w.g(lc.f, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void i(ImageRequest request, j eventListener) {
        sc.t logger = this.options.getLogger();
        if (logger != null) {
            t.a aVar = t.a.Info;
            if (logger.a().compareTo(aVar) <= 0) {
                logger.b("RealImageLoader", aVar, "🏗 Cancelled - " + request.getData(), null);
            }
        }
        eventListener.b(request);
        ImageRequest.d listener = request.getListener();
        if (listener != null) {
            listener.b(request);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void j(lc.ErrorResult r7, pc.a r8, wb.j r9) {
        /*
            r6 = this;
            lc.f r0 = r7.getRequest()
            wb.w$a r1 = r6.options
            sc.t r1 = r1.getLogger()
            if (r1 == 0) goto L36
            java.lang.Throwable r2 = r7.getThrowable()
            sc.t$a r3 = r1.a()
            sc.t$a r4 = sc.t.a.Error
            int r3 = r3.compareTo(r4)
            if (r3 > 0) goto L36
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "🚨 Failed - "
            r3.append(r5)
            java.lang.Object r5 = r0.getData()
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            java.lang.String r5 = "RealImageLoader"
            r1.b(r5, r4, r3, r2)
        L36:
            boolean r1 = r8 instanceof rc.e
            if (r1 != 0) goto L3d
            if (r8 == 0) goto L69
            goto L50
        L3d:
            lc.f r1 = r7.getRequest()
            rc.d$a r1 = lc.h.l(r1)
            r2 = r8
            rc.e r2 = (rc.e) r2
            rc.d r1 = r1.a(r2, r7)
            boolean r2 = r1 instanceof rc.c
            if (r2 == 0) goto L58
        L50:
            wb.n r1 = r7.getImage()
            r8.a(r1)
            goto L69
        L58:
            lc.f r8 = r7.getRequest()
            r9.r(r8, r1)
            r1.a()
            lc.f r8 = r7.getRequest()
            r9.q(r8, r1)
        L69:
            r9.d(r0, r7)
            lc.f$d r8 = r0.getListener()
            if (r8 == 0) goto L75
            r8.d(r0, r7)
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wb.w.j(lc.e, pc.a, wb.j):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void k(lc.SuccessResult r7, pc.a r8, wb.j r9) {
        /*
            r6 = this;
            lc.f r0 = r7.getRequest()
            ac.h r1 = r7.getDataSource()
            wb.w$a r2 = r6.options
            sc.t r2 = r2.getLogger()
            if (r2 == 0) goto L4a
            sc.t$a r3 = sc.t.a.Info
            sc.t$a r4 = r2.a()
            int r4 = r4.compareTo(r3)
            if (r4 > 0) goto L4a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = sc.g0.l(r1)
            r4.append(r5)
            java.lang.String r5 = " Successful ("
            r4.append(r5)
            java.lang.String r1 = r1.name()
            r4.append(r1)
            java.lang.String r1 = ") - "
            r4.append(r1)
            java.lang.Object r1 = r0.getData()
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r4 = 0
            java.lang.String r5 = "RealImageLoader"
            r2.b(r5, r3, r1, r4)
        L4a:
            boolean r1 = r8 instanceof rc.e
            if (r1 != 0) goto L51
            if (r8 == 0) goto L7d
            goto L64
        L51:
            lc.f r1 = r7.getRequest()
            rc.d$a r1 = lc.h.l(r1)
            r2 = r8
            rc.e r2 = (rc.e) r2
            rc.d r1 = r1.a(r2, r7)
            boolean r2 = r1 instanceof rc.c
            if (r2 == 0) goto L6c
        L64:
            wb.n r1 = r7.getImage()
            r8.c(r1)
            goto L7d
        L6c:
            lc.f r8 = r7.getRequest()
            r9.r(r8, r1)
            r1.a()
            lc.f r8 = r7.getRequest()
            r9.q(r8, r1)
        L7d:
            r9.a(r0, r7)
            lc.f$d r8 = r0.getListener()
            if (r8 == 0) goto L89
            r8.a(r0, r7)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wb.w.k(lc.q, pc.a, wb.j):void");
    }

    @Override // wb.s
    public bc.a a() {
        return this.options.d().getValue();
    }

    @Override // wb.s
    public ImageRequest.Defaults b() {
        return this.options.getDefaults();
    }

    @Override // wb.s
    public Object c(ImageRequest imageRequest, Continuation<? super lc.i> continuation) {
        return !a0.d(imageRequest) ? g(imageRequest, 1, continuation) : p0.f(new c(imageRequest, null), continuation);
    }

    @Override // wb.s
    public lc.d d(ImageRequest request) {
        return a0.c(request, f70.k.b(this.scope, this.options.g().getValue(), null, new b(request, null), 2, null));
    }

    @Override // wb.s
    public gc.d e() {
        return this.options.h().getValue();
    }

    @Override // wb.s
    public h getComponents() {
        return this.components;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Options getOptions() {
        return this.options;
    }
}
