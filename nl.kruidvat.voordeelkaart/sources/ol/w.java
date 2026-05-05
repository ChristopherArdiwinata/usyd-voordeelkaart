package ol;

import androidx.view.s0;
import com.adyen.threeds2.R;
import df.o;
import i70.r0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o0;
import l30.j0;
import ol.u;
import ol.v;

/* JADX INFO: compiled from: SubmitHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u0012*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u0003:\u0001\u0018B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR/\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u00148B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020,0\r8\u0006¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b0\u0010)R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u001d\u00104\u001a\b\u0012\u0004\u0012\u0002020\r8\u0006¢\u0006\f\n\u0004\b\u001f\u0010(\u001a\u0004\b-\u0010)¨\u00065"}, d2 = {"Lol/w;", "Ldf/o;", "ComponentStateT", "Lef/x;", "Landroidx/lifecycle/s0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/s0;)V", "Ll30/j0;", "j", "()V", "Lf70/o0;", "coroutineScope", "Li70/g;", "componentStateFlow", "g", "(Lf70/o0;Li70/g;)V", "state", "i", "(Ldf/o;)V", "", "isInteractionBlocked", "l", "(Z)V", "a", "Landroidx/lifecycle/s0;", "x", "()Landroidx/lifecycle/s0;", "<set-?>", "b", "Lef/y;", "h", "()Ljava/lang/Boolean;", "k", "(Ljava/lang/Boolean;)V", "Lh70/g;", "c", "Lh70/g;", "submitChannel", "d", "Li70/g;", "()Li70/g;", "submitFlow", "Li70/b0;", "Lol/v;", "e", "Li70/b0;", "_uiStateFlow", "f", "uiStateFlow", "Lol/u;", "uiEventChannel", "uiEventFlow", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w<ComponentStateT extends df.o<?>> implements ef.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s0 savedStateHandle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ef.y isInteractionBlocked;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final h70.g<ComponentStateT> submitChannel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.g<ComponentStateT> submitFlow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<v> _uiStateFlow;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final i70.g<v> uiStateFlow;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final h70.g<u> uiEventChannel;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final i70.g<u> uiEventFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f58236j = {o0.f(new kotlin.jvm.internal.z(w.class, "isInteractionBlocked", "isInteractionBlocked()Ljava/lang/Boolean;", 0))};

    /* JADX INFO: compiled from: SubmitHandler.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ui.core.internal.ui.SubmitHandler$initialize$2", f = "SubmitHandler.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@"}, d2 = {"Ldf/o;", "ComponentStateT", "state", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<ComponentStateT, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f58245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f58246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w<ComponentStateT> f58247c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(w<ComponentStateT> wVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f58247c = wVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ComponentStateT componentstatet, Continuation<? super j0> continuation) {
            return ((b) create(componentstatet, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f58247c, continuation);
            bVar.f58246b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f58245a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            df.o oVar = (df.o) this.f58246b;
            if (kotlin.jvm.internal.s.e((v) ((w) this.f58247c)._uiStateFlow.getValue(), v.c.f58234a)) {
                if (oVar.isValid()) {
                    ((w) this.f58247c).submitChannel.a(oVar);
                }
                this.f58247c.j();
            }
            return j0.f45804a;
        }
    }

    public w(s0 savedStateHandle) {
        kotlin.jvm.internal.s.i(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this.isInteractionBlocked = new ef.y("IS_INTERACTION_BLOCKED");
        h70.g<ComponentStateT> gVarA = pf.c.a();
        this.submitChannel = gVarA;
        this.submitFlow = i70.i.S(gVarA);
        i70.b0<v> b0VarA = r0.a(v.b.f58233a);
        this._uiStateFlow = b0VarA;
        this.uiStateFlow = b0VarA;
        h70.g<u> gVarA2 = pf.c.a();
        this.uiEventChannel = gVarA2;
        this.uiEventFlow = i70.i.S(gVarA2);
    }

    private final Boolean h() {
        return (Boolean) this.isInteractionBlocked.getValue(this, f58236j[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        v vVar;
        Boolean boolH = h();
        if (boolH == null) {
            vVar = v.b.f58233a;
        } else if (kotlin.jvm.internal.s.e(boolH, Boolean.TRUE)) {
            vVar = v.a.f58232a;
        } else {
            if (!kotlin.jvm.internal.s.e(boolH, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            vVar = v.b.f58233a;
        }
        this._uiStateFlow.a(vVar);
    }

    private final void k(Boolean bool) {
        this.isInteractionBlocked.a(this, f58236j[0], bool);
    }

    public final i70.g<ComponentStateT> d() {
        return this.submitFlow;
    }

    public final i70.g<u> e() {
        return this.uiEventFlow;
    }

    public final i70.g<v> f() {
        return this.uiStateFlow;
    }

    public final void g(f70.o0 coroutineScope, i70.g<? extends ComponentStateT> componentStateFlow) {
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.s.i(componentStateFlow, "componentStateFlow");
        Boolean boolH = h();
        if (boolH != null) {
            l(boolH.booleanValue());
        }
        i70.i.K(i70.i.P(componentStateFlow, new b(this, null)), coroutineScope);
    }

    public final void i(ComponentStateT state) {
        kotlin.jvm.internal.s.i(state, "state");
        if (!state.getIsInputValid()) {
            this.uiEventChannel.a(u.b.f58231a);
            return;
        }
        if (state.isValid()) {
            this.uiEventChannel.a(u.a.f58230a);
            this.submitChannel.a(state);
        } else if (state.getIsReady()) {
            j();
        } else {
            this._uiStateFlow.a(v.c.f58234a);
        }
    }

    public final void l(boolean isInteractionBlocked) {
        k(Boolean.valueOf(isInteractionBlocked));
        j();
    }

    @Override // ef.x
    /* JADX INFO: renamed from: x, reason: from getter */
    public s0 getSavedStateHandle() {
        return this.savedStateHandle;
    }
}
