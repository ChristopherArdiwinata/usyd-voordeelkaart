package kotlin;

import androidx.camera.view.i;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import f2.h1;
import f2.i1;
import h4.a0;
import h4.t;
import h4.z;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.p;

/* JADX INFO: renamed from: z3.b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PausableComposition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010\u0012\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u0018J\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u0018J\u000f\u0010 \u001a\u00020\fH\u0000¢\u0006\u0004\b \u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00108\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u0010\u0014\u001a\u00060\u0012j\u0002`\u00138\u0006¢\u0006\f\n\u0004\b\u0017\u00107\u001a\u0004\b8\u00109R&\u0010>\u001a\u0012\u0012\u0004\u0012\u00020;0:j\b\u0012\u0004\u0012\u00020;`<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001c\u0010G\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010L\u001a\u00020H8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\b/\u0010KR\"\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120M8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\b+\u0010PR\u0014\u0010R\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u00102R\u0014\u0010S\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u00102¨\u0006T"}, d2 = {"Lz3/b3;", "Lz3/a3;", "Lz3/h0;", "composition", "Lz3/e0;", "context", "Lz3/x;", "composer", "", "Lz3/g4;", "abandonSet", "Lkotlin/Function0;", "Ll30/j0;", "content", "", "reusable", "Lz3/d;", "applier", "", "Landroidx/compose/runtime/platform/SynchronizedObject;", "lock", "<init>", "(Lz3/h0;Lz3/e0;Lz3/x;Ljava/util/Set;Lz30/p;ZLz3/d;Ljava/lang/Object;)V", "g", "()V", "c", "Lz3/n4;", "shouldPause", "b", "(Lz3/n4;)Z", "apply", "cancel", "h", "a", "Lz3/h0;", "getComposition", "()Lz3/h0;", "Lz3/e0;", "getContext", "()Lz3/e0;", "Lz3/x;", "getComposer", "()Lz3/x;", "d", "Lz30/p;", "getContent", "()Lz30/p;", "e", "Z", "getReusable", "()Z", "f", "Lz3/d;", "getApplier", "()Lz3/d;", "Ljava/lang/Object;", "getLock", "()Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReference;", "Lz3/c3;", "Landroidx/compose/runtime/internal/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "state", "", "i", "J", "owningThread", "Lf2/h1;", "Lz3/p3;", "j", "Lf2/h1;", "invalidScopes", "Lh4/t;", "k", "Lh4/t;", "()Lh4/t;", "rememberManager", "Lz3/c4;", "l", "Lz3/c4;", "()Lz3/c4;", "pausableApplier", "isRecomposing", "isComplete", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3800b3 implements InterfaceC3792a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C3839h0 composition;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3818e0 context;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C3950x composer;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p<InterfaceC3901q, Integer, j0> content;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean reusable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3810d<?> applier;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private AtomicReference<EnumC3807c3> state = new AtomicReference<>(EnumC3807c3.InitialPending);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long owningThread = z.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private h1<C3898p3> invalidScopes = i1.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final t rememberManager;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final C3808c4<Object> pausableApplier;

    /* JADX INFO: renamed from: z3.b3$a */
    /* JADX INFO: compiled from: PausableComposition.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f91442a;

        static {
            int[] iArr = new int[EnumC3807c3.values().length];
            try {
                iArr[EnumC3807c3.InitialPending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3807c3.RecomposePending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3807c3.Recomposing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3807c3.ApplyPending.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC3807c3.Applied.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC3807c3.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC3807c3.Invalid.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f91442a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3800b3(C3839h0 c3839h0, AbstractC3818e0 abstractC3818e0, C3950x c3950x, Set<InterfaceC3836g4> set, p<? super InterfaceC3901q, ? super Integer, j0> pVar, boolean z11, InterfaceC3810d<?> interfaceC3810d, Object obj) {
        this.composition = c3839h0;
        this.context = abstractC3818e0;
        this.composer = c3950x;
        this.content = pVar;
        this.reusable = z11;
        this.applier = interfaceC3810d;
        this.lock = obj;
        t tVar = new t();
        tVar.r(set, c3950x.N0());
        this.rememberManager = tVar;
        this.pausableApplier = new C3808c4<>(interfaceC3810d.a());
    }

    private final void c() {
        a0 a0Var = a0.f34257a;
        Object objA = a0Var.a("PausedComposition:applyChanges");
        try {
            synchronized (this.lock) {
                try {
                    C3808c4<Object> c3808c4 = this.pausableApplier;
                    InterfaceC3810d<?> interfaceC3810d = this.applier;
                    s.g(interfaceC3810d, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                    c3808c4.m(interfaceC3810d, this.rememberManager);
                    this.rememberManager.m();
                    this.rememberManager.n();
                    this.rememberManager.j();
                    this.composition.V(null);
                    j0 j0Var = j0.f45804a;
                } catch (Throwable th2) {
                    this.rememberManager.j();
                    this.composition.V(null);
                    throw th2;
                }
            }
            a0Var.b(objA);
        } catch (Throwable th3) {
            a0.f34257a.b(objA);
            throw th3;
        }
    }

    private final void g() {
        EnumC3807c3 enumC3807c3 = EnumC3807c3.RecomposePending;
        EnumC3807c3 enumC3807c32 = EnumC3807c3.ApplyPending;
        if (i.a(this.state, enumC3807c3, enumC3807c32)) {
            return;
        }
        C3828f3.b("Unexpected state change from: " + enumC3807c3 + " to: " + enumC3807c32 + h.f20778d);
    }

    @Override // kotlin.InterfaceC3792a3
    public boolean a() {
        return this.state.get().compareTo(EnumC3807c3.ApplyPending) >= 0;
    }

    @Override // kotlin.InterfaceC3792a3
    public void apply() throws Exception {
        try {
            switch (a.f91442a[this.state.get().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 4:
                    c();
                    EnumC3807c3 enumC3807c3 = EnumC3807c3.ApplyPending;
                    EnumC3807c3 enumC3807c32 = EnumC3807c3.Applied;
                    if (i.a(this.state, enumC3807c3, enumC3807c32)) {
                        return;
                    }
                    C3828f3.b("Unexpected state change from: " + enumC3807c3 + " to: " + enumC3807c32 + h.f20778d);
                    return;
                case 5:
                    throw new IllegalStateException("The paused composition has already been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e11) {
            this.state.set(EnumC3807c3.Invalid);
            throw e11;
        }
    }

    @Override // kotlin.InterfaceC3792a3
    public boolean b(InterfaceC3885n4 shouldPause) throws Exception {
        try {
            switch (a.f91442a[this.state.get().ordinal()]) {
                case 1:
                    if (this.reusable) {
                        this.composer.G1();
                    }
                    try {
                        this.invalidScopes = this.context.b(this.composition, shouldPause, this.content);
                        EnumC3807c3 enumC3807c3 = EnumC3807c3.InitialPending;
                        EnumC3807c3 enumC3807c32 = EnumC3807c3.RecomposePending;
                        if (!i.a(this.state, enumC3807c3, enumC3807c32)) {
                            C3828f3.b("Unexpected state change from: " + enumC3807c3 + " to: " + enumC3807c32 + h.f20778d);
                        }
                        if (this.invalidScopes.d()) {
                            g();
                        }
                        return a();
                    } finally {
                        if (this.reusable) {
                            this.composer.A0();
                        }
                    }
                case 2:
                    EnumC3807c3 enumC3807c33 = EnumC3807c3.RecomposePending;
                    EnumC3807c3 enumC3807c34 = EnumC3807c3.Recomposing;
                    if (!i.a(this.state, enumC3807c33, enumC3807c34)) {
                        C3828f3.b("Unexpected state change from: " + enumC3807c33 + " to: " + enumC3807c34 + h.f20778d);
                    }
                    long j11 = this.owningThread;
                    try {
                        this.owningThread = z.a();
                        this.invalidScopes = this.context.r(this.composition, shouldPause, this.invalidScopes);
                        this.owningThread = j11;
                        if (!i.a(this.state, enumC3807c34, enumC3807c33)) {
                            C3828f3.b("Unexpected state change from: " + enumC3807c34 + " to: " + enumC3807c33 + h.f20778d);
                        }
                        if (this.invalidScopes.d()) {
                            g();
                        }
                        return a();
                    } catch (Throwable th2) {
                        this.owningThread = j11;
                        EnumC3807c3 enumC3807c35 = EnumC3807c3.Recomposing;
                        EnumC3807c3 enumC3807c36 = EnumC3807c3.RecomposePending;
                        if (!i.a(this.state, enumC3807c35, enumC3807c36)) {
                            C3828f3.b("Unexpected state change from: " + enumC3807c35 + " to: " + enumC3807c36 + h.f20778d);
                        }
                        throw th2;
                    }
                case 3:
                    C3804c0.d("Recursive call to resume()");
                    throw new KotlinNothingValueException();
                case 4:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 5:
                    throw new IllegalStateException("The paused composition has been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e11) {
            this.state.set(EnumC3807c3.Invalid);
            throw e11;
        }
    }

    @Override // kotlin.InterfaceC3792a3
    public void cancel() {
        this.state.set(EnumC3807c3.Cancelled);
        h1<C3843h4> h1VarO = this.rememberManager.o();
        this.rememberManager.j();
        this.composition.V(h1VarO);
    }

    public final C3808c4<Object> d() {
        return this.pausableApplier;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final t getRememberManager() {
        return this.rememberManager;
    }

    public final boolean f() {
        return this.state.get() == EnumC3807c3.Recomposing && this.owningThread == z.a();
    }

    public final void h() {
        i.a(this.state, EnumC3807c3.ApplyPending, EnumC3807c3.RecomposePending);
    }
}
