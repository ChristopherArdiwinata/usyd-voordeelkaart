package dc;

import cc.SourceFetchResult;
import cc.i;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import dc.d;
import f70.o0;
import gc.d;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.n0;
import l30.j0;
import l30.v;
import lc.ImageRequest;
import lc.Options;
import lc.SuccessResult;
import lc.o;
import sc.c0;
import sc.g0;
import sc.t;
import wb.j;
import wb.n;
import wb.s;
import z30.p;

/* JADX INFO: compiled from: EngineInterceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 02\u00020\u0001:\u0002&#B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J8\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ@\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0096@¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, d2 = {"Ldc/a;", "Ldc/d;", "Lwb/s;", "imageLoader", "Lsc/c0;", "systemCallbacks", "Llc/o;", "requestService", "Lsc/t;", "logger", "<init>", "(Lwb/s;Lsc/c0;Llc/o;Lsc/t;)V", "Llc/f;", "request", "", "mappedData", "Llc/m;", "options", "Lwb/j;", "eventListener", "Ldc/a$b;", "h", "(Llc/f;Ljava/lang/Object;Llc/m;Lwb/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwb/h;", "components", "Lcc/i;", "i", "(Lwb/h;Llc/f;Ljava/lang/Object;Llc/m;Lwb/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcc/o;", "fetchResult", "g", "(Lcc/o;Lwb/h;Llc/f;Ljava/lang/Object;Llc/m;Lwb/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldc/d$a;", "chain", "Llc/i;", "a", "(Ldc/d$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwb/s;", "b", "Lsc/c0;", "c", "Llc/o;", "d", "Lsc/t;", "Lgc/e;", "e", "Lgc/e;", "memoryCacheService", "f", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements dc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s imageLoader;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c0 systemCallbacks;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o requestService;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final t logger;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final gc.e memoryCacheService;

    /* JADX INFO: renamed from: dc.a$b, reason: from toString */
    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ:\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u000f¨\u0006\""}, d2 = {"Ldc/a$b;", "", "Lwb/n;", "image", "", "isSampled", "Lac/h;", "dataSource", "", "diskCacheKey", "<init>", "(Lwb/n;ZLac/h;Ljava/lang/String;)V", "a", "(Lwb/n;ZLac/h;Ljava/lang/String;)Ldc/a$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lwb/n;", "e", "()Lwb/n;", "b", "Z", "f", "()Z", "c", "Lac/h;", "()Lac/h;", "d", "Ljava/lang/String;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ExecuteResult {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final n image;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isSampled;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final ac.h dataSource;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String diskCacheKey;

        public ExecuteResult(n nVar, boolean z11, ac.h hVar, String str) {
            this.image = nVar;
            this.isSampled = z11;
            this.dataSource = hVar;
            this.diskCacheKey = str;
        }

        public static /* synthetic */ ExecuteResult b(ExecuteResult executeResult, n nVar, boolean z11, ac.h hVar, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                nVar = executeResult.image;
            }
            if ((i11 & 2) != 0) {
                z11 = executeResult.isSampled;
            }
            if ((i11 & 4) != 0) {
                hVar = executeResult.dataSource;
            }
            if ((i11 & 8) != 0) {
                str = executeResult.diskCacheKey;
            }
            return executeResult.a(nVar, z11, hVar, str);
        }

        public final ExecuteResult a(n image, boolean isSampled, ac.h dataSource, String diskCacheKey) {
            return new ExecuteResult(image, isSampled, dataSource, diskCacheKey);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ac.h getDataSource() {
            return this.dataSource;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDiskCacheKey() {
            return this.diskCacheKey;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final n getImage() {
            return this.image;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExecuteResult)) {
                return false;
            }
            ExecuteResult executeResult = (ExecuteResult) other;
            return kotlin.jvm.internal.s.e(this.image, executeResult.image) && this.isSampled == executeResult.isSampled && this.dataSource == executeResult.dataSource && kotlin.jvm.internal.s.e(this.diskCacheKey, executeResult.diskCacheKey);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsSampled() {
            return this.isSampled;
        }

        public int hashCode() {
            int iHashCode = ((((this.image.hashCode() * 31) + Boolean.hashCode(this.isSampled)) * 31) + this.dataSource.hashCode()) * 31;
            String str = this.diskCacheKey;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ExecuteResult(image=" + this.image + ", isSampled=" + this.isSampled + ", dataSource=" + this.dataSource + ", diskCacheKey=" + this.diskCacheKey + ')';
        }
    }

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED}, m = "decode")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f23802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f23803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f23804d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f23805e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f23806f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f23807g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f23808h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f23809i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f23810j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f23812l;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f23810j = obj;
            this.f23812l |= Integer.MIN_VALUE;
            return a.this.g(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {R.styleable.AppCompatTheme_windowNoTitle, 130, 148}, m = "execute")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f23814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f23815c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f23816d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f23817e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f23818f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f23819g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f23820h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        /* synthetic */ Object f23821i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f23823k;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f23821i = obj;
            this.f23823k |= Integer.MIN_VALUE;
            return a.this.h(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.intercept.EngineInterceptor$execute$executeResult$1", f = "EngineInterceptor.kt", l = {131}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ldc/a$b;", "<anonymous>", "(Lf70/o0;)Ldc/a$b;"}, k = 3, mv = {2, 2, 0})
    static final class e extends m implements p<o0, Continuation<? super ExecuteResult>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23824a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n0<i> f23826c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n0<wb.h> f23827d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ImageRequest f23828e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Object f23829f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ n0<Options> f23830g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ j f23831h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(n0<i> n0Var, n0<wb.h> n0Var2, ImageRequest imageRequest, Object obj, n0<Options> n0Var3, j jVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f23826c = n0Var;
            this.f23827d = n0Var2;
            this.f23828e = imageRequest;
            this.f23829f = obj;
            this.f23830g = n0Var3;
            this.f23831h = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new e(this.f23826c, this.f23827d, this.f23828e, this.f23829f, this.f23830g, this.f23831h, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super ExecuteResult> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f23824a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            a aVar = a.this;
            SourceFetchResult sourceFetchResult = (SourceFetchResult) this.f23826c.f45123a;
            wb.h hVar = this.f23827d.f45123a;
            ImageRequest imageRequest = this.f23828e;
            Object obj2 = this.f23829f;
            Options options = this.f23830g.f45123a;
            j jVar = this.f23831h;
            this.f23824a = 1;
            Object objG = aVar.g(sourceFetchResult, hVar, imageRequest, obj2, options, jVar, this);
            return objG == objF ? objF : objG;
        }
    }

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {169}, m = "fetch")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f23833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f23834c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f23835d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f23836e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f23837f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f23838g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f23839h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        /* synthetic */ Object f23840i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f23842k;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f23840i = obj;
            this.f23842k |= Integer.MIN_VALUE;
            return a.this.i(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated}, m = "intercept")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f23844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f23845c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f23846d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f23847e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f23848f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f23849g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f23850h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f23851i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f23852j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f23853k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f23855m;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f23853k = obj;
            this.f23855m |= Integer.MIN_VALUE;
            return a.this.a(null, this);
        }
    }

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "coil3.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", l = {R.styleable.AppCompatTheme_listMenuViewStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Llc/q;", "<anonymous>", "(Lf70/o0;)Llc/q;"}, k = 3, mv = {2, 2, 0})
    static final class h extends m implements p<o0, Continuation<? super SuccessResult>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23856a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ImageRequest f23858c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f23859d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Options f23860e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ j f23861f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ d.Key f23862g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ d.a f23863h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ImageRequest imageRequest, Object obj, Options options, j jVar, d.Key key, d.a aVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f23858c = imageRequest;
            this.f23859d = obj;
            this.f23860e = options;
            this.f23861f = jVar;
            this.f23862g = key;
            this.f23863h = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new h(this.f23858c, this.f23859d, this.f23860e, this.f23861f, this.f23862g, this.f23863h, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super SuccessResult> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objH;
            Object objF = q30.b.f();
            int i11 = this.f23856a;
            if (i11 == 0) {
                v.b(obj);
                a aVar = a.this;
                ImageRequest imageRequest = this.f23858c;
                Object obj2 = this.f23859d;
                Options options = this.f23860e;
                j jVar = this.f23861f;
                this.f23856a = 1;
                objH = aVar.h(imageRequest, obj2, options, jVar, this);
                if (objH == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                objH = obj;
            }
            ExecuteResult executeResult = (ExecuteResult) objH;
            a.this.systemCallbacks.a();
            boolean zH = a.this.memoryCacheService.h(this.f23862g, this.f23858c, executeResult);
            n image = executeResult.getImage();
            ImageRequest imageRequest2 = this.f23858c;
            ac.h dataSource = executeResult.getDataSource();
            d.Key key = this.f23862g;
            if (!zH) {
                key = null;
            }
            return new SuccessResult(image, imageRequest2, dataSource, key, executeResult.getDiskCacheKey(), executeResult.getIsSampled(), g0.p(this.f23863h));
        }
    }

    public a(s sVar, c0 c0Var, o oVar, t tVar) {
        this.imageLoader = sVar;
        this.systemCallbacks = c0Var;
        this.requestService = oVar;
        this.logger = tVar;
        this.memoryCacheService = new gc.e(sVar, oVar, tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0099 -> B:21:0x009c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(cc.SourceFetchResult r7, wb.h r8, lc.ImageRequest r9, java.lang.Object r10, lc.Options r11, wb.j r12, kotlin.coroutines.Continuation<? super dc.a.ExecuteResult> r13) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.a.g(cc.o, wb.h, lc.f, java.lang.Object, lc.m, wb.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0226, code lost:
    
        if (r0 == r9) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r2v15, types: [T, wb.h] */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, wb.h] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, lc.m] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(lc.ImageRequest r18, java.lang.Object r19, lc.Options r20, wb.j r21, kotlin.coroutines.Continuation<? super dc.a.ExecuteResult> r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.a.h(lc.f, java.lang.Object, lc.m, wb.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0090 -> B:20:0x0093). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(wb.h r7, lc.ImageRequest r8, java.lang.Object r9, lc.Options r10, wb.j r11, kotlin.coroutines.Continuation<? super cc.i> r12) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.a.i(wb.h, lc.f, java.lang.Object, lc.m, wb.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Override // dc.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(dc.d.a r19, kotlin.coroutines.Continuation<? super lc.i> r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.a.a(dc.d$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
