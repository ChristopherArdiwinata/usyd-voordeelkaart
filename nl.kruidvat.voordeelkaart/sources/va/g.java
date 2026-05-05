package va;

import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import com.adyen.threeds2.R;
import f70.b2;
import f70.o0;
import f70.y0;
import h70.s;
import h70.u;
import h70.x;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l30.v;
import ra.w;
import va.b;
import va.g;
import z30.p;
import za.i0;

/* JADX INFO: compiled from: WorkConstraintsTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Lva/g;", "Lwa/e;", "Landroid/net/ConnectivityManager;", "connManager", "", "timeoutMs", "<init>", "(Landroid/net/ConnectivityManager;J)V", "Lra/d;", "constraints", "Li70/g;", "Lva/b;", "a", "(Lra/d;)Li70/g;", "Lza/i0;", "workSpec", "", "c", "(Lza/i0;)Z", "b", "Landroid/net/ConnectivityManager;", "J", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g implements wa.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ConnectivityManager connManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long timeoutMs;

    /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1", f = "WorkConstraintsTracker.kt", l = {180}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh70/u;", "Lva/b;", "Ll30/j0;", "<anonymous>", "(Lh70/u;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<u<? super b>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f80364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f80365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ra.d f80366c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g f80367d;

        /* JADX INFO: renamed from: va.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1$timeoutJob$1", f = "WorkConstraintsTracker.kt", l = {151}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
        static final class C1186a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f80368a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f80369b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u<b> f80370c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C1186a(g gVar, u<? super b> uVar, Continuation<? super C1186a> continuation) {
                super(2, continuation);
                this.f80369b = gVar;
                this.f80370c = uVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C1186a(this.f80369b, this.f80370c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C1186a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f80368a;
                if (i11 == 0) {
                    v.b(obj);
                    long j11 = this.f80369b.timeoutMs;
                    this.f80368a = 1;
                    if (y0.b(j11, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                w.e().a(n.f80390a, "NetworkRequestConstraintController didn't receive neither onCapabilitiesChanged/onLost callback, sending `ConstraintsNotMet` after " + this.f80369b.timeoutMs + " ms");
                this.f80370c.a(new b.ConstraintsNotMet(7));
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ra.d dVar, g gVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f80366c = dVar;
            this.f80367d = gVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 m(b2 b2Var, u uVar, b bVar) {
            b2.a.a(b2Var, null, 1, null);
            uVar.a(bVar);
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 n(z30.a aVar) {
            aVar.invoke();
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f80366c, this.f80367d, continuation);
            aVar.f80365b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(u<? super b> uVar, Continuation<? super j0> continuation) {
            return ((a) create(uVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f80364a;
            if (i11 == 0) {
                v.b(obj);
                final u uVar = (u) this.f80365b;
                NetworkRequest networkRequestD = this.f80366c.d();
                if (networkRequestD == null) {
                    x.a.a(uVar.d0(), null, 1, null);
                    return j0.f45804a;
                }
                final b2 b2VarD = f70.k.d(uVar, null, null, new C1186a(this.f80367d, uVar, null), 3, null);
                z30.l<? super b, j0> lVar = new z30.l() { // from class: va.e
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return g.a.m(b2VarD, uVar, (b) obj2);
                    }
                };
                final z30.a<j0> aVarB = Build.VERSION.SDK_INT >= 30 ? k.f80378a.b(this.f80367d.connManager, networkRequestD, lVar) : d.INSTANCE.b(this.f80367d.connManager, networkRequestD, lVar);
                z30.a aVar = new z30.a() { // from class: va.f
                    @Override // z30.a
                    public final Object invoke() {
                        return g.a.n(aVarB);
                    }
                };
                this.f80364a = 1;
                if (s.b(uVar, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public g(ConnectivityManager connManager, long j11) {
        kotlin.jvm.internal.s.i(connManager, "connManager");
        this.connManager = connManager;
        this.timeoutMs = j11;
    }

    @Override // wa.e
    public i70.g<b> a(ra.d constraints) {
        kotlin.jvm.internal.s.i(constraints, "constraints");
        return i70.i.e(new a(constraints, this, null));
    }

    @Override // wa.e
    public boolean b(i0 workSpec) {
        kotlin.jvm.internal.s.i(workSpec, "workSpec");
        if (c(workSpec)) {
            throw new IllegalStateException("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        }
        return false;
    }

    @Override // wa.e
    public boolean c(i0 workSpec) {
        kotlin.jvm.internal.s.i(workSpec, "workSpec");
        return workSpec.constraints.d() != null;
    }

    public /* synthetic */ g(ConnectivityManager connectivityManager, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(connectivityManager, (i11 & 2) != 0 ? 1000L : j11);
    }
}
