package na0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.UserOffer;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.repository.CachePolicy;
import com.ovolab.aswgandalf.repository.model.ResponseStatus;
import f70.e1;
import f70.o0;
import i70.p0;
import i70.r0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: GandalfAccountRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0015\u001a(\u0012\u0006\b\u0001\u0012\u00020\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0013\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0014H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020 0$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010+\u001a\u0004\b,\u0010-R\u001d\u00101\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010+\u001a\u0004\b/\u00100R \u0010\t\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\b028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, d2 = {"Lna0/m;", "", "Lna0/v;", "offersRepository", "<init>", "(Lna0/v;)V", "", "url", "Lcom/ovolab/aswgandalf/repository/b;", "cachePolicy", "Ll30/j0;", "k", "(Ljava/lang/String;Lcom/ovolab/aswgandalf/repository/b;)V", "", "forceUpdate", "l", "(Z)V", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/user/UserOffer;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "()V", "a", "Lna0/v;", "Lf70/o0;", "b", "Lf70/o0;", "scope", "Li70/b0;", "Lna0/m$a;", "c", "Li70/b0;", "_state", "Li70/p0;", "d", "Li70/p0;", "j", "()Li70/p0;", "state", "Lcom/ovolab/aswgandalf/repository/e;", "Ll30/m;", "h", "()Lcom/ovolab/aswgandalf/repository/e;", "gandalfRepository", "i", "()Ljava/lang/String;", "gandalfUrl", "", "Lcom/ovolab/aswgandalf/repository/b$a;", "g", "Ljava/util/Map;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v offersRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o0 scope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<State> _state;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p0<State> state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l30.m gandalfRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l30.m gandalfUrl;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Map<CachePolicy.a, CachePolicy> cachePolicy;

    /* JADX INFO: renamed from: na0.m$a, reason: from toString */
    /* JADX INFO: compiled from: GandalfAccountRepository.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lna0/m$a;", "", "", "isLoading", "", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "components", "<init>", "(ZLjava/util/List;)V", "a", "(ZLjava/util/List;)Lna0/m$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "d", "()Z", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isLoading;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<GandalfComponent> components;

        /* JADX WARN: Multi-variable type inference failed */
        public State() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State b(State state, boolean z11, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = state.isLoading;
            }
            if ((i11 & 2) != 0) {
                list = state.components;
            }
            return state.a(z11, list);
        }

        public final State a(boolean isLoading, List<? extends GandalfComponent> components) {
            return new State(isLoading, components);
        }

        public final List<GandalfComponent> c() {
            return this.components;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.isLoading == state.isLoading && kotlin.jvm.internal.s.e(this.components, state.components);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.isLoading) * 31;
            List<GandalfComponent> list = this.components;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "State(isLoading=" + this.isLoading + ", components=" + this.components + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public State(boolean z11, List<? extends GandalfComponent> list) {
            this.isLoading = z11;
            this.components = list;
        }

        public /* synthetic */ State(boolean z11, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : list);
        }
    }

    /* JADX INFO: compiled from: GandalfAccountRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.GandalfAccountRepository$load$2", f = "GandalfAccountRepository.kt", l = {R.styleable.AppCompatTheme_homeAsUpIndicator, R.styleable.AppCompatTheme_panelBackground}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f52002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f52004c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f52005d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f52006e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f52007f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f52008g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f52009h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f52010i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f52011j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f52012k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f52014m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ CachePolicy f52015n;

        /* JADX INFO: compiled from: GandalfAccountRepository.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f52016a;

            static {
                int[] iArr = new int[ResponseStatus.values().length];
                try {
                    iArr[ResponseStatus.CACHED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ResponseStatus.REMOTE_RESPONSE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ResponseStatus.FAILED_REMOTE_WITH_CACHE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ResponseStatus.FAILED_REMOTE_NO_CACHE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f52016a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, CachePolicy cachePolicy, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f52014m = str;
            this.f52015n = cachePolicy;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return m.this.new b(this.f52014m, this.f52015n, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0069, code lost:
        
            if (r14 == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00e8, code lost:
        
            if (r14 == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00ea, code lost:
        
            return r0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x011d  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0122  */
        /* JADX WARN: Type inference failed for: r0v2, types: [na0.m$a] */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b9 -> B:39:0x00f0). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00e8 -> B:38:0x00eb). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 304
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: na0.m.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(v offersRepository) {
        kotlin.jvm.internal.s.i(offersRepository, "offersRepository");
        this.offersRepository = offersRepository;
        this.scope = f70.p0.b();
        i70.b0<State> b0VarA = r0.a(new State(false, null, 3, 0 == true ? 1 : 0));
        this._state = b0VarA;
        this.state = i70.i.b(b0VarA);
        this.gandalfRepository = bk0.b.e(com.ovolab.aswgandalf.repository.e.class, null, null, 6, null);
        this.gandalfUrl = l30.n.b(new z30.a() { // from class: na0.l
            @Override // z30.a
            public final Object invoke() {
                return m.g();
            }
        });
        CachePolicy.a aVar = CachePolicy.a.CACHED;
        l30.s sVarA = l30.z.a(aVar, new CachePolicy(aVar, 0L, 2, null));
        CachePolicy.a aVar2 = CachePolicy.a.REFRESH;
        this.cachePolicy = kotlin.collections.r0.l(sVarA, l30.z.a(aVar2, new CachePolicy(aVar2, 0L, 2, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g() {
        return KVApp.INSTANCE.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.GandalfAccountUrl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.ovolab.aswgandalf.repository.e h() {
        return (com.ovolab.aswgandalf.repository.e) this.gandalfRepository.getValue();
    }

    private final String i() {
        return (String) this.gandalfUrl.getValue();
    }

    private final void k(String url, CachePolicy cachePolicy) {
        f70.k.d(this.scope, e1.b(), null, new b(url, cachePolicy, null), 2, null);
    }

    public final void e() {
        this.offersRepository.f(null);
    }

    public final Object f(Continuation<? super ResponseApi<? extends UserOffer, ? extends gk0.y<? extends UserOffer>>> continuation) {
        return this.offersRepository.c(continuation);
    }

    public final p0<State> j() {
        return this.state;
    }

    public final void l(boolean forceUpdate) {
        String strI = i();
        if (strI != null) {
            CachePolicy cachePolicy = this.cachePolicy.get(forceUpdate ? CachePolicy.a.REFRESH : CachePolicy.a.CACHED);
            if (cachePolicy != null) {
                k(strI, cachePolicy);
            }
        }
    }
}
