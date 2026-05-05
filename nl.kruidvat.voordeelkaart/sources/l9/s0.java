package l9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l9.f0;

/* JADX INFO: compiled from: PagingDataPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u00011B#\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJX\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001e\u0010\u001f\u001a\u00020\u00162\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH¦@¢\u0006\u0004\b\u001f\u0010 J\u001e\u0010\"\u001a\u00020\u00162\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@¢\u0006\u0004\b\"\u0010#J\u001c\u0010%\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010$\u001a\u00020\fH\u0087\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000'¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0016¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0016¢\u0006\u0004\b,\u0010+J\u001b\u0010/\u001a\u00020\u00162\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00160-¢\u0006\u0004\b/\u00100R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001c\u0010<\u001a\b\u0012\u0004\u0012\u00028\u0000098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R \u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160-0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000f0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001f\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010T0S8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00160Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006^"}, d2 = {"Ll9/s0;", "", "T", "Lp30/h;", "mainContext", "Ll9/n0;", "cachedPagingData", "<init>", "(Lp30/h;Ll9/n0;)V", "", "Ll9/i1;", "pages", "", "placeholdersBefore", "placeholdersAfter", "", "dispatchLoadStates", "Ll9/x;", "sourceLoadStates", "mediatorLoadStates", "Ll9/t;", "newHintReceiver", "Ll30/j0;", "r", "(Ljava/util/List;IIZLl9/x;Ll9/x;Ll9/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll9/j1;", "receiver", "v", "(Ll9/j1;)V", "Ll9/q0;", "event", "s", "(Ll9/q0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pagingData", "o", "(Ll9/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "index", "p", "(I)Ljava/lang/Object;", "Ll9/v;", "w", "()Ll9/v;", "u", "()V", "t", "Lkotlin/Function0;", "listener", "n", "(Lz30/a;)V", "a", "Lp30/h;", "b", "Ll9/t;", "hintReceiver", "c", "Ll9/j1;", "uiReceiver", "Ll9/k0;", "d", "Ll9/k0;", "pageStore", "Ll9/d0;", "e", "Ll9/d0;", "combinedLoadStatesCollection", "Ln9/a;", "f", "Ln9/a;", "onPagesUpdatedListeners", "Ll9/g1;", "g", "Ll9/g1;", "collectFromRunner", "h", "Z", "lastAccessedIndexUnfulfilled", "i", "I", "lastAccessedIndex", "Li70/b0;", "j", "Li70/b0;", "inGetItem", "Li70/p0;", "Ll9/i;", "k", "Li70/p0;", "q", "()Li70/p0;", "loadStateFlow", "Li70/a0;", "l", "Li70/a0;", "_onPagesUpdatedFlow", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class s0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p30.h mainContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private t hintReceiver;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private j1 uiReceiver;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private k0<T> pageStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final d0 combinedLoadStatesCollection;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final n9.a<z30.a<l30.j0>> onPagesUpdatedListeners;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final g1 collectFromRunner;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private volatile boolean lastAccessedIndexUnfulfilled;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private volatile int lastAccessedIndex;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<Boolean> inGetItem;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<CombinedLoadStates> loadStateFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i70.a0<l30.j0> _onPagesUpdatedFlow;

    /* JADX INFO: compiled from: PagingDataPresenter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003R\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0010\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\b\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u0011"}, d2 = {"Ll9/s0$a;", "Ll9/j1;", "<init>", "()V", "Ll30/j0;", "a", "b", "", "Z", "d", "()Z", "setShouldRetry", "(Z)V", "shouldRetry", "c", "setShouldRefresh", "shouldRefresh", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a implements j1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean shouldRetry;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean shouldRefresh;

        @Override // l9.j1
        public void a() {
            this.shouldRetry = true;
        }

        @Override // l9.j1
        public void b() {
            this.shouldRefresh = true;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getShouldRefresh() {
            return this.shouldRefresh;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getShouldRetry() {
            return this.shouldRetry;
        }
    }

    /* JADX INFO: compiled from: PagingDataPresenter.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PagingDataPresenter$collectFrom$2", f = "PagingDataPresenter.kt", l = {R.styleable.AppCompatTheme_windowActionModeOverlay}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s0<T> f46953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n0<T> f46954c;

        /* JADX INFO: compiled from: PagingDataPresenter.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ s0<T> f46955a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ n0<T> f46956b;

            /* JADX INFO: renamed from: l9.s0$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PagingDataPresenter.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PagingDataPresenter$collectFrom$2$1$2", f = "PagingDataPresenter.kt", l = {137, 153, 165, 168, 223, 226}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0687a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f46957a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ f0<T> f46958b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ s0<T> f46959c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ n0<T> f46960d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0687a(f0<T> f0Var, s0<T> s0Var, n0<T> n0Var, Continuation<? super C0687a> continuation) {
                    super(2, continuation);
                    this.f46958b = f0Var;
                    this.f46959c = s0Var;
                    this.f46960d = n0Var;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                    return new C0687a(this.f46958b, this.f46959c, this.f46960d, continuation);
                }

                @Override // z30.p
                public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                    return ((C0687a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:21:0x0093, code lost:
                
                    if (r14 == r0) goto L91;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:28:0x00de, code lost:
                
                    if (r1.r(r2, r3, r4, true, r6, r7, r8, r9) == r0) goto L91;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:38:0x0118, code lost:
                
                    if (r14.s(r1, r13) != r0) goto L40;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x024f, code lost:
                
                    if (r14.s(r1, r13) != r0) goto L92;
                 */
                /* JADX WARN: Removed duplicated region for block: B:102:0x029a  */
                /* JADX WARN: Removed duplicated region for block: B:105:0x02aa A[LOOP:0: B:103:0x02a4->B:105:0x02aa, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:37:0x0105 A[PHI: r9
                  0x0105: PHI (r9v4 l9.s0$b$a$a) = (r9v0 l9.s0$b$a$a), (r9v0 l9.s0$b$a$a), (r9v5 l9.s0$b$a$a) binds: [B:33:0x00f8, B:35:0x0101, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:89:0x023c A[PHI: r9
                  0x023c: PHI (r9v8 l9.s0$b$a$a) = (r9v0 l9.s0$b$a$a), (r9v0 l9.s0$b$a$a), (r9v9 l9.s0$b$a$a) binds: [B:85:0x0230, B:87:0x0239, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:98:0x0292  */
                @Override // kotlin.coroutines.jvm.internal.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                    /*
                        Method dump skipped, instruction units count: 714
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: l9.s0.b.a.C0687a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            a(s0<T> s0Var, n0<T> n0Var) {
                this.f46955a = s0Var;
                this.f46956b = n0Var;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(f0<T> f0Var, Continuation<? super l30.j0> continuation) {
                v0 v0Var = v0.f46990a;
                if (v0Var.a(2)) {
                    v0Var.b(2, "Collected " + f0Var, null);
                }
                Object objG = f70.i.g(((s0) this.f46955a).mainContext, new C0687a(f0Var, this.f46955a, this.f46956b, null), continuation);
                return objG == q30.b.f() ? objG : l30.j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(s0<T> s0Var, n0<T> n0Var, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f46953b = s0Var;
            this.f46954c = n0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new b(this.f46953b, this.f46954c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f46952a;
            if (i11 == 0) {
                l30.v.b(obj);
                this.f46953b.v(this.f46954c.getUiReceiver());
                i70.g<f0<T>> gVarD = this.f46954c.d();
                a aVar = new a(this.f46953b, this.f46954c);
                this.f46952a = 1;
                if (gVarD.collect(aVar, this) == objF) {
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

        @Override // z30.l
        public final Object invoke(Continuation<? super l30.j0> continuation) {
            return ((b) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: PagingDataPresenter.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PagingDataPresenter", f = "PagingDataPresenter.kt", l = {468}, m = "presentNewList", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f46961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f46962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f46963c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f46964d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f46965e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f46966f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f46967g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f46968h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f46969i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f46970j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f46971k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ s0<T> f46972l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f46973m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(s0<T> s0Var, Continuation<? super c> continuation) {
            super(continuation);
            this.f46972l = s0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f46971k = obj;
            this.f46973m |= Integer.MIN_VALUE;
            return this.f46972l.r(null, 0, 0, false, null, null, null, this);
        }
    }

    public s0(p30.h mainContext, n0<T> n0Var) {
        f0.b<T> bVarC;
        kotlin.jvm.internal.s.i(mainContext, "mainContext");
        this.mainContext = mainContext;
        this.uiReceiver = new a();
        this.pageStore = k0.INSTANCE.a(n0Var != null ? n0Var.c() : null);
        d0 d0Var = new d0();
        if (n0Var != null && (bVarC = n0Var.c()) != null) {
            d0Var.g(bVarC.getSourceLoadStates(), bVarC.getMediatorLoadStates());
        }
        this.combinedLoadStatesCollection = d0Var;
        this.onPagesUpdatedListeners = new n9.a<>();
        this.collectFromRunner = new g1(false, 1, null);
        this.inGetItem = i70.r0.a(Boolean.FALSE);
        this.loadStateFlow = d0Var.f();
        this._onPagesUpdatedFlow = i70.h0.a(0, 64, h70.a.DROP_OLDEST);
        n(new z30.a() { // from class: l9.r0
            @Override // z30.a
            public final Object invoke() {
                return s0.b(this.f46937a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b(s0 s0Var) {
        i70.a0<l30.j0> a0Var = s0Var._onPagesUpdatedFlow;
        l30.j0 j0Var = l30.j0.f45804a;
        a0Var.a(j0Var);
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(java.util.List<l9.TransformablePage<T>> r18, int r19, int r20, boolean r21, l9.LoadStates r22, l9.LoadStates r23, l9.t r24, kotlin.coroutines.Continuation<? super l30.j0> r25) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.s0.r(java.util.List, int, int, boolean, l9.x, l9.x, l9.t, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(j1 receiver) {
        j1 j1Var = this.uiReceiver;
        this.uiReceiver = receiver;
        if (j1Var instanceof a) {
            a aVar = (a) j1Var;
            if (aVar.getShouldRetry()) {
                receiver.a();
            }
            if (aVar.getShouldRefresh()) {
                receiver.b();
            }
        }
    }

    public final void n(z30.a<l30.j0> listener) {
        kotlin.jvm.internal.s.i(listener, "listener");
        this.onPagesUpdatedListeners.add(listener);
    }

    public final Object o(n0<T> n0Var, Continuation<l30.j0> continuation) {
        Object objC = g1.c(this.collectFromRunner, 0, new b(this, n0Var, null), continuation, 1, null);
        return objC == q30.b.f() ? objC : l30.j0.f45804a;
    }

    public final T p(int index) {
        Boolean value;
        Boolean value2;
        i70.b0<Boolean> b0Var = this.inGetItem;
        do {
            value = b0Var.getValue();
            value.getClass();
        } while (!b0Var.d(value, Boolean.TRUE));
        this.lastAccessedIndexUnfulfilled = true;
        this.lastAccessedIndex = index;
        v0 v0Var = v0.f46990a;
        if (v0Var.a(2)) {
            v0Var.b(2, "Accessing item index[" + index + ']', null);
        }
        t tVar = this.hintReceiver;
        if (tVar != null) {
            tVar.a(this.pageStore.f(index));
        }
        T tK = this.pageStore.k(index);
        i70.b0<Boolean> b0Var2 = this.inGetItem;
        do {
            value2 = b0Var2.getValue();
            value2.getClass();
        } while (!b0Var2.d(value2, Boolean.FALSE));
        return tK;
    }

    public final i70.p0<CombinedLoadStates> q() {
        return this.loadStateFlow;
    }

    public abstract Object s(q0<T> q0Var, Continuation<l30.j0> continuation);

    public final void t() {
        v0 v0Var = v0.f46990a;
        if (v0Var.a(3)) {
            v0Var.b(3, "Refresh signal received", null);
        }
        this.uiReceiver.b();
    }

    public final void u() {
        v0 v0Var = v0.f46990a;
        if (v0Var.a(3)) {
            v0Var.b(3, "Retry signal received", null);
        }
        this.uiReceiver.a();
    }

    public final v<T> w() {
        return this.pageStore.r();
    }
}
