package l9;

import com.adyen.threeds2.R;
import f70.b2;
import f70.e2;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l9.f0;
import l9.j0;
import l9.w;
import l9.x0;

/* JADX INFO: compiled from: PageFetcherSnapshot.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B{\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\f\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u001c\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\"\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020\n*\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\"\u0010$\u001a\u00020\n*\b\u0012\u0004\u0012\u00020#0\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b$\u0010%J'\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000'2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\nH\u0082@¢\u0006\u0004\b*\u0010\u001bJ \u0010-\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020+H\u0082@¢\u0006\u0004\b-\u0010.J7\u00103\u001a\u0002022\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u00018\u00002\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u000100H\u0002¢\u0006\u0004\b3\u00104J(\u00106\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001052\u0006\u0010\u001d\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b6\u00107J0\u0010:\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001052\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00109\u001a\u000208H\u0082@¢\u0006\u0004\b:\u0010;J9\u0010>\u001a\u0004\u0018\u00018\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001052\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020#2\u0006\u0010=\u001a\u00020#H\u0002¢\u0006\u0004\b>\u0010?R\u001c\u0010\u0004\u001a\u0004\u0018\u00018\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR%\u0010\r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\"\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010\\\u001a\u00060Xj\u0002`Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R \u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010^0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R \u0010e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR#\u0010m\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010^0\t8\u0006¢\u0006\f\n\u0004\bj\u0010K\u001a\u0004\bk\u0010l¨\u0006n"}, d2 = {"Ll9/h0;", "", "Key", "Value", "initialKey", "Ll9/x0;", "pagingSource", "Ll9/m0;", "config", "Li70/g;", "Ll30/j0;", "retryFlow", "Ll9/c1;", "remoteMediatorConnection", "Ll9/y0;", "previousPagingState", "Lkotlin/Function0;", "jumpCallback", "<init>", "(Ljava/lang/Object;Ll9/x0;Ll9/m0;Li70/g;Ll9/c1;Ll9/y0;Lz30/a;)V", "Ll9/l1;", "viewportHint", "o", "(Ll9/l1;)V", "p", "()V", "r", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll9/y;", "loadType", "A", "(Ll9/y;Ll9/l1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lf70/o0;", m20.a.f49006c, "(Lf70/o0;)V", "", "q", "(Li70/g;Ll9/y;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "key", "Ll9/x0$a;", "x", "(Ll9/y;Ljava/lang/Object;)Ll9/x0$a;", "s", "Ll9/o;", "generationalHint", "t", "(Ll9/y;Ll9/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadKey", "Ll9/x0$b;", "result", "", "y", "(Ll9/y;Ljava/lang/Object;Ll9/x0$b;)Ljava/lang/String;", "Ll9/j0;", "C", "(Ll9/j0;Ll9/y;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll9/w$a;", "error", "B", "(Ll9/j0;Ll9/y;Ll9/w$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generationId", "presentedItemsBeyondAnchor", "z", "(Ll9/j0;Ll9/y;II)Ljava/lang/Object;", "a", "Ljava/lang/Object;", "getInitialKey$paging_common", "()Ljava/lang/Object;", "b", "Ll9/x0;", "v", "()Ll9/x0;", "c", "Ll9/m0;", "d", "Li70/g;", "e", "Ll9/c1;", "w", "()Ll9/c1;", "f", "Ll9/y0;", "g", "Lz30/a;", "Ll9/r;", "h", "Ll9/r;", "hintHandler", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/paging/internal/AtomicBoolean;", "i", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pageEventChCollected", "Lh70/g;", "Ll9/f0;", "j", "Lh70/g;", "pageEventCh", "Ll9/j0$a;", "k", "Ll9/j0$a;", "stateHolder", "Lf70/a0;", "l", "Lf70/a0;", "pageEventChannelFlowJob", "m", "u", "()Li70/g;", "pageEventFlow", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Key initialKey;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final x0<Key, Value> pagingSource;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m0 config;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.g<l30.j0> retryFlow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final c1<Key, Value> remoteMediatorConnection;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final PagingState<Key, Value> previousPagingState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final z30.a<l30.j0> jumpCallback;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final r hintHandler;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean pageEventChCollected;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final h70.g<f0<Value>> pageEventCh;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final j0.a<Key, Value> stateHolder;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final f70.a0 pageEventChannelFlowJob;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final i70.g<f0<Value>> pageEventFlow;

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46658a;

        static {
            int[] iArr = new int[y.values().length];
            try {
                iArr[y.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f46658a = iArr;
        }
    }

    /* JADX INFO: compiled from: FlowExt.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1", f = "PageFetcherSnapshot.kt", l = {216, R.styleable.AppCompatTheme_panelBackground}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class b extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super GenerationalViewportHint>, Integer, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f46660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f46661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h0 f46662d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ y f46663e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f46664f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f46665g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, h0 h0Var, y yVar) {
            super(3, continuation);
            this.f46662d = h0Var;
            this.f46663e = yVar;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super GenerationalViewportHint> hVar, Integer num, Continuation<? super l30.j0> continuation) {
            b bVar = new b(continuation, this.f46662d, this.f46663e);
            bVar.f46660b = hVar;
            bVar.f46661c = num;
            return bVar.invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00c5, code lost:
        
            if (i70.i.w(r7, r12, r11) == r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 207
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: l9.h0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$3", f = "PageFetcherSnapshot.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll9/o;", "previous", "next", "<anonymous>", "(Ll9/o;Ll9/o;)Ll9/o;"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.q<GenerationalViewportHint, GenerationalViewportHint, Continuation<? super GenerationalViewportHint>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f46667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f46668c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ y f46669d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(y yVar, Continuation<? super c> continuation) {
            super(3, continuation);
            this.f46669d = yVar;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(GenerationalViewportHint generationalViewportHint, GenerationalViewportHint generationalViewportHint2, Continuation<? super GenerationalViewportHint> continuation) {
            c cVar = new c(this.f46669d, continuation);
            cVar.f46667b = generationalViewportHint;
            cVar.f46668c = generationalViewportHint2;
            return cVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f46666a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            GenerationalViewportHint generationalViewportHint = (GenerationalViewportHint) this.f46667b;
            GenerationalViewportHint generationalViewportHint2 = (GenerationalViewportHint) this.f46668c;
            return i0.a(generationalViewportHint2, generationalViewportHint, this.f46669d) ? generationalViewportHint2 : generationalViewportHint;
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d<T> implements i70.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0<Key, Value> f46670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ y f46671b;

        d(h0<Key, Value> h0Var, y yVar) {
            this.f46670a = h0Var;
            this.f46671b = yVar;
        }

        @Override // i70.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object emit(GenerationalViewportHint generationalViewportHint, Continuation<? super l30.j0> continuation) throws Throwable {
            Object objT = this.f46670a.t(this.f46671b, generationalViewportHint, continuation);
            return objT == q30.b.f() ? objT : l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements i70.g<GenerationalViewportHint> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f46672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f46673b;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f46674a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f46675b;

            /* JADX INFO: renamed from: l9.h0$e$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda$0$$inlined$map$1$2", f = "PageFetcherSnapshot.kt", l = {50}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0678a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f46676a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f46677b;

                public C0678a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f46676a = obj;
                    this.f46677b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(i70.h hVar, int i11) {
                this.f46674a = hVar;
                this.f46675b = i11;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof l9.h0.e.a.C0678a
                    if (r0 == 0) goto L13
                    r0 = r7
                    l9.h0$e$a$a r0 = (l9.h0.e.a.C0678a) r0
                    int r1 = r0.f46677b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f46677b = r1
                    goto L18
                L13:
                    l9.h0$e$a$a r0 = new l9.h0$e$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f46676a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f46677b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    l30.v.b(r7)
                    goto L48
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    l30.v.b(r7)
                    i70.h r7 = r5.f46674a
                    l9.l1 r6 = (l9.l1) r6
                    l9.o r2 = new l9.o
                    int r4 = r5.f46675b
                    r2.<init>(r4, r6)
                    r0.f46677b = r3
                    java.lang.Object r6 = r7.emit(r2, r0)
                    if (r6 != r1) goto L48
                    return r1
                L48:
                    l30.j0 r6 = l30.j0.f45804a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: l9.h0.e.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public e(i70.g gVar, int i11) {
            this.f46672a = gVar;
            this.f46673b = i11;
        }

        @Override // i70.g
        public Object collect(i70.h<? super GenerationalViewportHint> hVar, Continuation continuation) {
            Object objCollect = this.f46672a.collect(new a(hVar, this.f46673b), continuation);
            return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", l = {647}, m = "currentPagingState", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f46679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f46680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f46681c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h0<Key, Value> f46682d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f46683e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(h0<Key, Value> h0Var, Continuation<? super f> continuation) {
            super(continuation);
            this.f46682d = h0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f46681c = obj;
            this.f46683e |= Integer.MIN_VALUE;
            return this.f46682d.r(this);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", l = {647, 300, 306, 669, 691, 333, 713, 735, 361}, m = "doInitialLoad", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f46684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f46685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f46686c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f46687d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ h0<Key, Value> f46688e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f46689f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(h0<Key, Value> h0Var, Continuation<? super g> continuation) {
            super(continuation);
            this.f46688e = h0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f46687d = obj;
            this.f46689f |= Integer.MIN_VALUE;
            return this.f46688e.s(this);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot", f = "PageFetcherSnapshot.kt", l = {648, 660, 422, 431, 682, 724, 484, 746, 508, 534, 758}, m = "doLoad", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f46690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f46691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f46692c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f46693d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f46694e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f46695f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f46696g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f46697h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f46698i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f46699j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f46700k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f46701l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f46702m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ h0<Key, Value> f46703n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f46704o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(h0<Key, Value> h0Var, Continuation<? super h> continuation) {
            super(continuation);
            this.f46703n = h0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f46702m = obj;
            this.f46704o |= Integer.MIN_VALUE;
            return this.f46703n.t(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1", f = "PageFetcherSnapshot.kt", l = {647, 177, 659}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Value", "Ll9/e1;", "Ll9/f0;", "Ll30/j0;", "<anonymous>", "(Ll9/e1;)V"}, k = 3, mv = {2, 0, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<e1<f0<Value>>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f46705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f46706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f46707c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f46708d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f46709e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ h0<Key, Value> f46710f;

        /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2", f = "PageFetcherSnapshot.kt", l = {R.styleable.AppCompatTheme_radioButtonStyle}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f46711a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0<Key, Value> f46712b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e1<f0<Value>> f46713c;

            /* JADX INFO: renamed from: l9.h0$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0679a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ e1<f0<Value>> f46714a;

                /* JADX INFO: renamed from: l9.h0$i$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
                @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$1", f = "PageFetcherSnapshot.kt", l = {R.styleable.AppCompatTheme_seekBarStyle}, m = "emit", v = 1)
                @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class C0680a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f46715a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ C0679a<T> f46716b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    int f46717c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0680a(C0679a<? super T> c0679a, Continuation<? super C0680a> continuation) {
                        super(continuation);
                        this.f46716b = c0679a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f46715a = obj;
                        this.f46717c |= Integer.MIN_VALUE;
                        return this.f46716b.emit(null, this);
                    }
                }

                C0679a(e1<f0<Value>> e1Var) {
                    this.f46714a = e1Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // i70.h
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(l9.f0<Value> r5, kotlin.coroutines.Continuation<? super l30.j0> r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof l9.h0.i.a.C0679a.C0680a
                        if (r0 == 0) goto L13
                        r0 = r6
                        l9.h0$i$a$a$a r0 = (l9.h0.i.a.C0679a.C0680a) r0
                        int r1 = r0.f46717c
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f46717c = r1
                        goto L18
                    L13:
                        l9.h0$i$a$a$a r0 = new l9.h0$i$a$a$a
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.f46715a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f46717c
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        l30.v.b(r6)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L3f
                        goto L3f
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        l30.v.b(r6)
                        l9.e1<l9.f0<Value>> r6 = r4.f46714a     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L3f
                        r0.f46717c = r3     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L3f
                        java.lang.Object r5 = r6.j(r5, r0)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L3f
                        if (r5 != r1) goto L3f
                        return r1
                    L3f:
                        l30.j0 r5 = l30.j0.f45804a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: l9.h0.i.a.C0679a.emit(l9.f0, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h0<Key, Value> h0Var, e1<f0<Value>> e1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f46712b = h0Var;
                this.f46713c = e1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f46712b, this.f46713c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f46711a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i70.g gVarO = i70.i.o(((h0) this.f46712b).pageEventCh);
                    C0679a c0679a = new C0679a(this.f46713c);
                    this.f46711a = 1;
                    if (gVarO.collect(c0679a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3", f = "PageFetcherSnapshot.kt", l = {107}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f46718a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0<Key, Value> f46719b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ h70.g<l30.j0> f46720c;

            /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ h70.g<l30.j0> f46721a;

                a(h70.g<l30.j0> gVar) {
                    this.f46721a = gVar;
                }

                @Override // i70.h
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object emit(l30.j0 j0Var, Continuation<? super l30.j0> continuation) {
                    this.f46721a.a(j0Var);
                    return l30.j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(h0<Key, Value> h0Var, h70.g<l30.j0> gVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f46719b = h0Var;
                this.f46720c = gVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new b(this.f46719b, this.f46720c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f46718a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i70.g gVar = ((h0) this.f46719b).retryFlow;
                    a aVar = new a(this.f46720c);
                    this.f46718a = 1;
                    if (gVar.collect(aVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4", f = "PageFetcherSnapshot.kt", l = {111}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f46722a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f46723b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ h70.g<l30.j0> f46724c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ h0<Key, Value> f46725d;

            /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ h0<Key, Value> f46726a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ f70.o0 f46727b;

                /* JADX INFO: renamed from: l9.h0$i$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final /* synthetic */ class C0681a {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public static final /* synthetic */ int[] f46728a;

                    static {
                        int[] iArr = new int[y.values().length];
                        try {
                            iArr[y.REFRESH.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        f46728a = iArr;
                    }
                }

                /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
                @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4$1", f = "PageFetcherSnapshot.kt", l = {647, 660, R.styleable.AppCompatTheme_windowNoTitle, 672, 129, 684, 697, R.styleable.AppCompatTheme_windowNoTitle, 709, 129, 721, 734, R.styleable.AppCompatTheme_windowNoTitle, 746, 129, 758}, m = "emit", v = 1)
                @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class b extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    Object f46729a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    Object f46730b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    Object f46731c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    Object f46732d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    Object f46733e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    Object f46734f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    Object f46735g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    Object f46736h;

                    /* JADX INFO: renamed from: i, reason: collision with root package name */
                    /* synthetic */ Object f46737i;

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    final /* synthetic */ a<T> f46738j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f46739k;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    b(a<? super T> aVar, Continuation<? super b> continuation) {
                        super(continuation);
                        this.f46738j = aVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f46737i = obj;
                        this.f46739k |= Integer.MIN_VALUE;
                        return this.f46738j.emit(null, this);
                    }
                }

                a(h0<Key, Value> h0Var, f70.o0 o0Var) {
                    this.f46726a = h0Var;
                    this.f46727b = o0Var;
                }

                /* JADX WARN: Code restructure failed: missing block: B:120:0x0403, code lost:
                
                    if (r1.g(null, r13) == r0) goto L167;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:49:0x021d, code lost:
                
                    if (r1.g(null, r13) == r0) goto L167;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:74:0x02ef, code lost:
                
                    if (r1.g(null, r13) == r0) goto L167;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:106:0x0386  */
                /* JADX WARN: Removed duplicated region for block: B:107:0x038a  */
                /* JADX WARN: Removed duplicated region for block: B:116:0x03e1  */
                /* JADX WARN: Removed duplicated region for block: B:119:0x03e9  */
                /* JADX WARN: Removed duplicated region for block: B:133:0x042d A[PHI: r1 r4 r14
                  0x042d: PHI (r1v53 l9.x) = (r1v28 l9.x), (r1v60 l9.x) binds: [B:88:0x0321, B:126:0x041f] A[DONT_GENERATE, DONT_INLINE]
                  0x042d: PHI (r4v52 f70.o0) = (r4v26 f70.o0), (r4v55 f70.o0) binds: [B:88:0x0321, B:126:0x041f] A[DONT_GENERATE, DONT_INLINE]
                  0x042d: PHI (r14v51 l9.h0<Key, Value>) = (r14v28 l9.h0<Key, Value>), (r14v52 l9.h0<Key, Value>) binds: [B:88:0x0321, B:126:0x041f] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:135:0x0437  */
                /* JADX WARN: Removed duplicated region for block: B:143:0x0475  */
                /* JADX WARN: Removed duplicated region for block: B:144:0x0477  */
                /* JADX WARN: Removed duplicated region for block: B:152:0x0493  */
                /* JADX WARN: Removed duplicated region for block: B:153:0x0497  */
                /* JADX WARN: Removed duplicated region for block: B:162:0x04ea  */
                /* JADX WARN: Removed duplicated region for block: B:165:0x04ef  */
                /* JADX WARN: Removed duplicated region for block: B:172:0x0522  */
                /* JADX WARN: Removed duplicated region for block: B:60:0x0275  */
                /* JADX WARN: Removed duplicated region for block: B:61:0x0279  */
                /* JADX WARN: Removed duplicated region for block: B:70:0x02ce  */
                /* JADX WARN: Removed duplicated region for block: B:73:0x02d6  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /* JADX WARN: Removed duplicated region for block: B:89:0x0323  */
                /* JADX WARN: Removed duplicated region for block: B:97:0x0366  */
                /* JADX WARN: Removed duplicated region for block: B:98:0x0368  */
                /* JADX WARN: Type inference failed for: r1v0, types: [int] */
                /* JADX WARN: Type inference failed for: r1v1, types: [o70.a] */
                /* JADX WARN: Type inference failed for: r1v14, types: [o70.a] */
                /* JADX WARN: Type inference failed for: r1v2, types: [o70.a] */
                /* JADX WARN: Type inference failed for: r1v3, types: [o70.a] */
                /* JADX WARN: Type inference failed for: r1v39, types: [o70.a] */
                /* JADX WARN: Type inference failed for: r1v68, types: [o70.a] */
                /* JADX WARN: Type inference failed for: r1v86 */
                /* JADX WARN: Type inference failed for: r1v87 */
                /* JADX WARN: Type inference failed for: r1v89 */
                /* JADX WARN: Type inference failed for: r1v90 */
                /* JADX WARN: Type inference failed for: r1v92 */
                /* JADX WARN: Type inference failed for: r1v93 */
                @Override // i70.h
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(l30.j0 r13, kotlin.coroutines.Continuation<? super l30.j0> r14) {
                    /*
                        Method dump skipped, instruction units count: 1374
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: l9.h0.i.c.a.emit(l30.j0, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(h70.g<l30.j0> gVar, h0<Key, Value> h0Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f46724c = gVar;
                this.f46725d = h0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.f46724c, this.f46725d, continuation);
                cVar.f46723b = obj;
                return cVar;
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f46722a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    f70.o0 o0Var = (f70.o0) this.f46723b;
                    i70.g gVarO = i70.i.o(this.f46724c);
                    a aVar = new a(this.f46725d, o0Var);
                    this.f46722a = 1;
                    if (gVarO.collect(aVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(h0<Key, Value> h0Var, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f46710f = h0Var;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e1<f0<Value>> e1Var, Continuation<? super l30.j0> continuation) {
            return ((i) create(e1Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f46710f, continuation);
            iVar.f46709e = obj;
            return iVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00de  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00f8  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x010f  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 293
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: l9.h0.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$2", f = "PageFetcherSnapshot.kt", l = {647, 193}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Value", "Li70/h;", "Ll9/f0;", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super f0<Value>>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f46740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f46741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f46742c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f46743d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ h0<Key, Value> f46744e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(h0<Key, Value> h0Var, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f46744e = h0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.f46744e, continuation);
            jVar.f46743d = obj;
            return jVar;
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super f0<Value>> hVar, Continuation<? super l30.j0> continuation) {
            return ((j) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x006d, code lost:
        
            if (r1.emit(r2, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f46742c
                r2 = 1
                r3 = 2
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r2) goto L1b
                if (r1 != r3) goto L13
                l30.v.b(r7)
                goto L70
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                java.lang.Object r1 = r6.f46741b
                i70.h r1 = (i70.h) r1
                java.lang.Object r2 = r6.f46740a
                o70.a r2 = (o70.a) r2
                java.lang.Object r5 = r6.f46743d
                l9.j0$a r5 = (l9.j0.a) r5
                l30.v.b(r7)
                goto L4d
            L2b:
                l30.v.b(r7)
                java.lang.Object r7 = r6.f46743d
                r1 = r7
                i70.h r1 = (i70.h) r1
                l9.h0<Key, Value> r7 = r6.f46744e
                l9.j0$a r5 = l9.h0.k(r7)
                o70.a r7 = l9.j0.a.a(r5)
                r6.f46743d = r5
                r6.f46740a = r7
                r6.f46741b = r1
                r6.f46742c = r2
                java.lang.Object r2 = r7.g(r4, r6)
                if (r2 != r0) goto L4c
                goto L6f
            L4c:
                r2 = r7
            L4d:
                l9.j0 r7 = l9.j0.a.b(r5)     // Catch: java.lang.Throwable -> L73
                l9.e0 r7 = r7.getSourceLoadStates()     // Catch: java.lang.Throwable -> L73
                l9.x r7 = r7.d()     // Catch: java.lang.Throwable -> L73
                r2.k(r4)
                l9.f0$c r2 = new l9.f0$c
                r2.<init>(r7, r4, r3, r4)
                r6.f46743d = r4
                r6.f46740a = r4
                r6.f46741b = r4
                r6.f46742c = r3
                java.lang.Object r7 = r1.emit(r2, r6)
                if (r7 != r0) goto L70
            L6f:
                return r0
            L70:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            L73:
                r7 = move-exception
                r2.k(r4)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: l9.h0.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$1", f = "PageFetcherSnapshot.kt", l = {231}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h0<Key, Value> f46746b;

        /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$1$jumpHint$1", f = "PageFetcherSnapshot.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ll9/l1;", "hint", "", "<anonymous>", "(Ll9/l1;)Z"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<l1, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f46747a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f46748b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ h0<Key, Value> f46749c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h0<Key, Value> h0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f46749c = h0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(l1 l1Var, Continuation<? super Boolean> continuation) {
                return ((a) create(l1Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f46749c, continuation);
                aVar.f46748b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f46747a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                l1 l1Var = (l1) this.f46748b;
                return kotlin.coroutines.jvm.internal.b.a(l1Var.getPresentedItemsBefore() * (-1) > ((h0) this.f46749c).config.jumpThreshold || l1Var.getPresentedItemsAfter() * (-1) > ((h0) this.f46749c).config.jumpThreshold);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(h0<Key, Value> h0Var, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f46746b = h0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new k(this.f46746b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((k) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f46745a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarN = i70.i.N(((h0) this.f46746b).hintHandler.f(y.APPEND), ((h0) this.f46746b).hintHandler.f(y.PREPEND));
                a aVar = new a(this.f46746b, null);
                this.f46745a = 1;
                obj = i70.i.E(gVarN, aVar, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            l1 l1Var = (l1) obj;
            if (l1Var != null) {
                h0<Key, Value> h0Var = this.f46746b;
                v0 v0Var = v0.f46990a;
                if (v0Var.a(3)) {
                    v0Var.b(3, "Jump triggered on PagingSource " + h0Var.v() + " by " + l1Var, null);
                }
                ((h0) this.f46746b).jumpCallback.invoke();
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$2", f = "PageFetcherSnapshot.kt", l = {647, 246}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class l extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f46750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f46751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f46752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f46753d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ h0<Key, Value> f46754e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(h0<Key, Value> h0Var, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f46754e = h0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new l(this.f46754e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((l) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
        
            if (r1.q(r7, r3, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f46753d
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                l30.v.b(r7)
                goto L64
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                java.lang.Object r1 = r6.f46752c
                l9.h0 r1 = (l9.h0) r1
                java.lang.Object r3 = r6.f46751b
                o70.a r3 = (o70.a) r3
                java.lang.Object r5 = r6.f46750a
                l9.j0$a r5 = (l9.j0.a) r5
                l30.v.b(r7)
                goto L48
            L2b:
                l30.v.b(r7)
                l9.h0<Key, Value> r1 = r6.f46754e
                l9.j0$a r5 = l9.h0.k(r1)
                o70.a r7 = l9.j0.a.a(r5)
                r6.f46750a = r5
                r6.f46751b = r7
                r6.f46752c = r1
                r6.f46753d = r3
                java.lang.Object r3 = r7.g(r4, r6)
                if (r3 != r0) goto L47
                goto L63
            L47:
                r3 = r7
            L48:
                l9.j0 r7 = l9.j0.a.b(r5)     // Catch: java.lang.Throwable -> L67
                i70.g r7 = r7.f()     // Catch: java.lang.Throwable -> L67
                r3.k(r4)
                l9.y r3 = l9.y.PREPEND
                r6.f46750a = r4
                r6.f46751b = r4
                r6.f46752c = r4
                r6.f46753d = r2
                java.lang.Object r7 = l9.h0.a(r1, r7, r3, r6)
                if (r7 != r0) goto L64
            L63:
                return r0
            L64:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            L67:
                r7 = move-exception
                r3.k(r4)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: l9.h0.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshot.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$3", f = "PageFetcherSnapshot.kt", l = {647, 252}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class m extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f46755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f46756b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f46757c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f46758d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ h0<Key, Value> f46759e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(h0<Key, Value> h0Var, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f46759e = h0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new m(this.f46759e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((m) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
        
            if (r1.q(r7, r3, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f46758d
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                l30.v.b(r7)
                goto L64
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                java.lang.Object r1 = r6.f46757c
                l9.h0 r1 = (l9.h0) r1
                java.lang.Object r3 = r6.f46756b
                o70.a r3 = (o70.a) r3
                java.lang.Object r5 = r6.f46755a
                l9.j0$a r5 = (l9.j0.a) r5
                l30.v.b(r7)
                goto L48
            L2b:
                l30.v.b(r7)
                l9.h0<Key, Value> r1 = r6.f46759e
                l9.j0$a r5 = l9.h0.k(r1)
                o70.a r7 = l9.j0.a.a(r5)
                r6.f46755a = r5
                r6.f46756b = r7
                r6.f46757c = r1
                r6.f46758d = r3
                java.lang.Object r3 = r7.g(r4, r6)
                if (r3 != r0) goto L47
                goto L63
            L47:
                r3 = r7
            L48:
                l9.j0 r7 = l9.j0.a.b(r5)     // Catch: java.lang.Throwable -> L67
                i70.g r7 = r7.e()     // Catch: java.lang.Throwable -> L67
                r3.k(r4)
                l9.y r3 = l9.y.APPEND
                r6.f46755a = r4
                r6.f46756b = r4
                r6.f46757c = r4
                r6.f46758d = r2
                java.lang.Object r7 = l9.h0.a(r1, r7, r3, r6)
                if (r7 != r0) goto L64
            L63:
                return r0
            L64:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            L67:
                r7 = move-exception
                r3.k(r4)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: l9.h0.m.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public h0(Key key, x0<Key, Value> pagingSource, m0 config, i70.g<l30.j0> retryFlow, c1<Key, Value> c1Var, PagingState<Key, Value> pagingState, z30.a<l30.j0> jumpCallback) {
        kotlin.jvm.internal.s.i(pagingSource, "pagingSource");
        kotlin.jvm.internal.s.i(config, "config");
        kotlin.jvm.internal.s.i(retryFlow, "retryFlow");
        kotlin.jvm.internal.s.i(jumpCallback, "jumpCallback");
        this.initialKey = key;
        this.pagingSource = pagingSource;
        this.config = config;
        this.retryFlow = retryFlow;
        this.remoteMediatorConnection = c1Var;
        this.previousPagingState = pagingState;
        this.jumpCallback = jumpCallback;
        if (config.jumpThreshold != Integer.MIN_VALUE && !pagingSource.c()) {
            throw new IllegalArgumentException("PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true.");
        }
        this.hintHandler = new r();
        this.pageEventChCollected = new AtomicBoolean(false);
        this.pageEventCh = h70.j.b(-2, null, null, 6, null);
        this.stateHolder = new j0.a<>(config);
        f70.a0 a0VarB = e2.b(null, 1, null);
        this.pageEventChannelFlowJob = a0VarB;
        this.pageEventFlow = i70.i.Q(l9.f.a(a0VarB, new i(this, null)), new j(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object A(y yVar, l1 l1Var, Continuation<? super l30.j0> continuation) throws Throwable {
        if (a.f46658a[yVar.ordinal()] == 1) {
            Object objS = s(continuation);
            return objS == q30.b.f() ? objS : l30.j0.f45804a;
        }
        if (l1Var == null) {
            throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint");
        }
        this.hintHandler.c(yVar, l1Var);
        return l30.j0.f45804a;
    }

    private final Object B(j0<Key, Value> j0Var, y yVar, w.Error error, Continuation<? super l30.j0> continuation) {
        if (kotlin.jvm.internal.s.e(j0Var.getSourceLoadStates().a(yVar), error)) {
            return l30.j0.f45804a;
        }
        j0Var.getSourceLoadStates().c(yVar, error);
        Object objJ = this.pageEventCh.j(new f0.c(j0Var.getSourceLoadStates().d(), null), continuation);
        return objJ == q30.b.f() ? objJ : l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object C(j0<Key, Value> j0Var, y yVar, Continuation<? super l30.j0> continuation) {
        w wVarA = j0Var.getSourceLoadStates().a(yVar);
        w.Loading loading = w.Loading.f46993b;
        if (kotlin.jvm.internal.s.e(wVarA, loading)) {
            return l30.j0.f45804a;
        }
        j0Var.getSourceLoadStates().c(yVar, loading);
        Object objJ = this.pageEventCh.j(new f0.c(j0Var.getSourceLoadStates().d(), null), continuation);
        return objJ == q30.b.f() ? objJ : l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(f70.o0 o0Var) {
        if (this.config.jumpThreshold != Integer.MIN_VALUE) {
            f70.k.d(o0Var, null, null, new k(this, null), 3, null);
        }
        f70.k.d(o0Var, null, null, new l(this, null), 3, null);
        f70.k.d(o0Var, null, null, new m(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object q(i70.g<Integer> gVar, y yVar, Continuation<? super l30.j0> continuation) {
        Object objCollect = i70.i.n(n.b(n.d(gVar, new b(null, this, yVar)), new c(yVar, null))).collect(new d(this, yVar), continuation);
        return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d7 A[Catch: all -> 0x009b, PHI: r2
      0x00d7: PHI (r2v9 ??) = (r2v52 ??), (r2v53 ??) binds: [B:38:0x00d3, B:28:0x0097] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {all -> 0x009b, blocks: (B:28:0x0097, B:40:0x00d7, B:37:0x00c3), top: B:132:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011a A[PHI: r14
      0x011a: PHI (r14v11 java.lang.Object) = (r14v10 java.lang.Object), (r14v1 java.lang.Object) binds: [B:45:0x0116, B:26:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015c A[Catch: all -> 0x016a, TryCatch #3 {all -> 0x016a, blocks: (B:53:0x0138, B:55:0x015c, B:58:0x016d, B:60:0x0176), top: B:136:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0176 A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #3 {all -> 0x016a, blocks: (B:53:0x0138, B:55:0x015c, B:58:0x016d, B:60:0x0176), top: B:136:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0241  */
    /* JADX WARN: Type inference failed for: r13v0, types: [l9.h0, l9.h0<Key, Value>] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [o70.a] */
    /* JADX WARN: Type inference failed for: r2v2, types: [o70.a] */
    /* JADX WARN: Type inference failed for: r2v37, types: [o70.a] */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v9, types: [o70.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(kotlin.coroutines.Continuation<? super l30.j0> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.h0.s(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x05c5, code lost:
    
        if (r2.g(null, r3) != r4) goto L235;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:171:0x057f, B:174:0x058a], limit reached: 241 */
    /* JADX WARN: Path cross not found for [B:177:0x058f, B:180:0x0599], limit reached: 241 */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04cb A[Catch: all -> 0x0503, TRY_LEAVE, TryCatch #2 {all -> 0x0503, blocks: (B:145:0x04bd, B:147:0x04cb), top: B:239:0x04bd }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0521 A[Catch: all -> 0x008a, TryCatch #5 {all -> 0x008a, blocks: (B:151:0x04fa, B:155:0x050a, B:157:0x0521, B:159:0x052d, B:161:0x0535, B:163:0x0542, B:162:0x053c, B:164:0x0545, B:168:0x0575, B:14:0x0080, B:19:0x00b2), top: B:244:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0535 A[Catch: all -> 0x008a, TryCatch #5 {all -> 0x008a, blocks: (B:151:0x04fa, B:155:0x050a, B:157:0x0521, B:159:0x052d, B:161:0x0535, B:163:0x0542, B:162:0x053c, B:164:0x0545, B:168:0x0575, B:14:0x0080, B:19:0x00b2), top: B:244:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x053c A[Catch: all -> 0x008a, TryCatch #5 {all -> 0x008a, blocks: (B:151:0x04fa, B:155:0x050a, B:157:0x0521, B:159:0x052d, B:161:0x0535, B:163:0x0542, B:162:0x053c, B:164:0x0545, B:168:0x0575, B:14:0x0080, B:19:0x00b2), top: B:244:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0688 A[Catch: all -> 0x0224, TRY_ENTER, TryCatch #3 {all -> 0x0224, blocks: (B:42:0x01f3, B:48:0x0207, B:50:0x0217, B:53:0x0228, B:55:0x0232, B:57:0x024b, B:68:0x02a6, B:58:0x024e, B:59:0x0253, B:60:0x0254, B:62:0x026c, B:65:0x028a, B:67:0x02a3, B:229:0x0688, B:230:0x068d), top: B:241:0x01f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02f2 A[Catch: all -> 0x0314, TRY_LEAVE, TryCatch #4 {all -> 0x0314, blocks: (B:73:0x02d9, B:75:0x02f2), top: B:242:0x02d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x038c  */
    /* JADX WARN: Type inference failed for: r17v0, types: [l9.h0, l9.h0<Key, Value>] */
    /* JADX WARN: Type inference failed for: r2v10, types: [T] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [o70.a] */
    /* JADX WARN: Type inference failed for: r5v37, types: [o70.a] */
    /* JADX WARN: Type inference failed for: r5v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v77 */
    /* JADX WARN: Type inference failed for: r5v78 */
    /* JADX WARN: Type inference failed for: r5v79 */
    /* JADX WARN: Type inference failed for: r9v44, types: [T, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:182:0x059c -> B:194:0x05ed). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:184:0x05a0 -> B:194:0x05ed). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:186:0x05c5 -> B:235:0x05c9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(l9.y r18, l9.GenerationalViewportHint r19, kotlin.coroutines.Continuation<? super l30.j0> r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.h0.t(l9.y, l9.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final x0.a<Key> x(y loadType, Key key) {
        return x0.a.INSTANCE.a(loadType, key, loadType == y.REFRESH ? this.config.initialLoadSize : this.config.pageSize, this.config.enablePlaceholders);
    }

    private final String y(y loadType, Key loadKey, x0.b<Key, Value> result) {
        if (result == null) {
            return "End " + loadType + " with loadkey " + loadKey + ". Load CANCELLED.";
        }
        return "End " + loadType + " with loadKey " + loadKey + ". Returned " + result;
    }

    private final Key z(j0<Key, Value> j0Var, y yVar, int i11, int i12) {
        if (i11 == j0Var.j(yVar) && !(j0Var.getSourceLoadStates().a(yVar) instanceof w.Error) && i12 < this.config.prefetchDistance) {
            return yVar == y.PREPEND ? (Key) ((x0.b.C0692b) kotlin.collections.u.s0(j0Var.m())).g() : (Key) ((x0.b.C0692b) kotlin.collections.u.E0(j0Var.m())).f();
        }
        return null;
    }

    public final void o(l1 viewportHint) {
        kotlin.jvm.internal.s.i(viewportHint, "viewportHint");
        this.hintHandler.g(viewportHint);
    }

    public final void p() {
        b2.a.a(this.pageEventChannelFlowJob, null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(kotlin.coroutines.Continuation<? super l9.PagingState<Key, Value>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof l9.h0.f
            if (r0 == 0) goto L13
            r0 = r6
            l9.h0$f r0 = (l9.h0.f) r0
            int r1 = r0.f46683e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f46683e = r1
            goto L18
        L13:
            l9.h0$f r0 = new l9.h0$f
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f46681c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f46683e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r1 = r0.f46680b
            o70.a r1 = (o70.a) r1
            java.lang.Object r0 = r0.f46679a
            l9.j0$a r0 = (l9.j0.a) r0
            l30.v.b(r6)
            goto L52
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3a:
            l30.v.b(r6)
            l9.j0$a<Key, Value> r6 = r5.stateHolder
            o70.a r2 = l9.j0.a.a(r6)
            r0.f46679a = r6
            r0.f46680b = r2
            r0.f46683e = r3
            java.lang.Object r0 = r2.g(r4, r0)
            if (r0 != r1) goto L50
            return r1
        L50:
            r0 = r6
            r1 = r2
        L52:
            l9.j0 r6 = l9.j0.a.b(r0)     // Catch: java.lang.Throwable -> L64
            l9.r r0 = r5.hintHandler     // Catch: java.lang.Throwable -> L64
            l9.l1$a r0 = r0.e()     // Catch: java.lang.Throwable -> L64
            l9.y0 r6 = r6.g(r0)     // Catch: java.lang.Throwable -> L64
            r1.k(r4)
            return r6
        L64:
            r6 = move-exception
            r1.k(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.h0.r(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final i70.g<f0<Value>> u() {
        return this.pageEventFlow;
    }

    public final x0<Key, Value> v() {
        return this.pagingSource;
    }

    public final c1<Key, Value> w() {
        return this.remoteMediatorConnection;
    }
}
