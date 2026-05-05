package o70;

import com.adyen.threeds2.R;
import f70.g3;
import f70.k0;
import f70.n;
import f70.p;
import f70.r;
import f70.s0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k70.b0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import o70.f;
import z30.q;

/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0001$B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u001a\u0010\u0010\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017RR\u0010\u001f\u001a@\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f0\u00180\u0018j\u0002`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0013\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070#8\u0002X\u0082\u0004¨\u0006%"}, d2 = {"Lo70/f;", "Lo70/j;", "Lo70/a;", "", "locked", "<init>", "(Z)V", "", "owner", "", "B", "(Ljava/lang/Object;)I", "Ll30/j0;", m20.a.f49006c, "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "G", "g", "e", "(Ljava/lang/Object;)Z", "k", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "Lkotlin/Function3;", "Ln70/k;", "", "Lp30/h;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "h", "Lz30/q;", "onSelectCancellationUnlockConstructor", "f", "()Z", "isLocked", "Lkotlinx/atomicfu/AtomicRef;", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class f extends j implements o70.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f56814i = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "owner$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final q<n70.k<?>, Object, Object, q<Throwable, Object, p30.h, j0>> onSelectCancellationUnlockConstructor;
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Mutex.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJO\u0010\u0011\u001a\u0004\u0018\u00010\u0006\"\b\b\u0000\u0010\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00028\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u00062 \u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u0013\u001a\u00020\u0002\"\b\b\u0000\u0010\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00028\u00002 \u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u000eH\u0097\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0006H\u0097\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ*\u0010\"\u001a\u00020\u00022\u0018\u0010!\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00020\u001fj\u0002` H\u0096\u0001¢\u0006\u0004\b\"\u0010#J$\u0010(\u001a\u00020\u00022\n\u0010%\u001a\u0006\u0012\u0002\b\u00030$2\u0006\u0010'\u001a\u00020&H\u0096\u0001¢\u0006\u0004\b(\u0010)J\u001c\u0010+\u001a\u00020\u0002*\u00020*2\u0006\u0010\u000b\u001a\u00020\u0002H\u0097\u0001¢\u0006\u0004\b+\u0010,J\u001e\u0010/\u001a\u00020\u00022\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020-H\u0096\u0001¢\u0006\u0004\b/\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u00020\u001c8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00108\u001a\u00020\u001c8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b7\u00105R\u0014\u0010;\u001a\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lo70/f$a;", "Lf70/n;", "Ll30/j0;", "Lf70/g3;", "Lf70/p;", "cont", "", "owner", "<init>", "(Lo70/f;Lf70/p;Ljava/lang/Object;)V", "R", "value", "idempotent", "Lkotlin/Function3;", "", "Lp30/h;", "onCancellation", "h", "(Ll30/j0;Ljava/lang/Object;Lz30/q;)Ljava/lang/Object;", "c", "(Ll30/j0;Lz30/q;)V", "exception", "C", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "token", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Ljava/lang/Object;)V", "cause", "", "G", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "v", "(Lz30/l;)V", "Lk70/b0;", "segment", "", "index", "d", "(Lk70/b0;I)V", "Lf70/k0;", "g", "(Lf70/k0;Ll30/j0;)V", "Ll30/u;", "result", "resumeWith", "a", "Lf70/p;", "b", "Ljava/lang/Object;", "e", "()Z", "isActive", "s", "isCompleted", "getContext", "()Lp30/h;", "context", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    final class a implements n<j0>, g3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final p<j0> cont;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final Object owner;

        /* JADX WARN: Multi-variable type inference failed */
        public a(p<? super j0> pVar, Object obj) {
            this.cont = pVar;
            this.owner = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 f(f fVar, a aVar, Throwable th2) {
            fVar.k(aVar.owner);
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 i(f fVar, a aVar, Throwable th2, j0 j0Var, p30.h hVar) {
            f.A().set(fVar, aVar.owner);
            fVar.k(aVar.owner);
            return j0.f45804a;
        }

        @Override // f70.n
        public Object C(Throwable exception) {
            return this.cont.C(exception);
        }

        @Override // f70.n
        public boolean G(Throwable cause) {
            return this.cont.G(cause);
        }

        @Override // f70.n
        public void P(Object token) {
            this.cont.P(token);
        }

        @Override // f70.n
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public <R extends j0> void M(R value, q<? super Throwable, ? super R, ? super p30.h, j0> onCancellation) {
            f.A().set(f.this, this.owner);
            p<j0> pVar = this.cont;
            final f fVar = f.this;
            pVar.R(value, new z30.l() { // from class: o70.e
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return f.a.f(fVar, this, (Throwable) obj);
                }
            });
        }

        @Override // f70.g3
        public void d(b0<?> segment, int index) {
            this.cont.d(segment, index);
        }

        @Override // f70.n
        public boolean e() {
            return this.cont.e();
        }

        @Override // f70.n
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void F(k0 k0Var, j0 j0Var) {
            this.cont.F(k0Var, j0Var);
        }

        @Override // kotlin.coroutines.Continuation
        public p30.h getContext() {
            return this.cont.getContext();
        }

        @Override // f70.n
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public <R extends j0> Object H(R value, Object idempotent, q<? super Throwable, ? super R, ? super p30.h, j0> onCancellation) {
            final f fVar = f.this;
            Object objH = this.cont.H(value, idempotent, new q() { // from class: o70.d
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return f.a.i(fVar, this, (Throwable) obj, (j0) obj2, (p30.h) obj3);
                }
            });
            if (objH != null) {
                f.A().set(f.this, this.owner);
            }
            return objH;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object result) {
            this.cont.resumeWith(result);
        }

        @Override // f70.n
        public boolean s() {
            return this.cont.s();
        }

        @Override // f70.n
        public void v(z30.l<? super Throwable, j0> handler) {
            this.cont.v(handler);
        }
    }

    public f(boolean z11) {
        super(1, z11 ? 1 : 0);
        this.owner$volatile = z11 ? null : g.f56819a;
        this.onSelectCancellationUnlockConstructor = new q() { // from class: o70.b
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return f.E(this.f56807a, (n70.k) obj, obj2, obj3);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater A() {
        return f56814i;
    }

    private final int B(Object owner) {
        while (f()) {
            Object obj = f56814i.get(this);
            if (obj != g.f56819a) {
                return obj == owner ? 1 : 2;
            }
        }
        return 0;
    }

    static /* synthetic */ Object C(f fVar, Object obj, Continuation<? super j0> continuation) {
        if (fVar.e(obj)) {
            return j0.f45804a;
        }
        Object objD = fVar.D(obj, continuation);
        return objD == q30.b.f() ? objD : j0.f45804a;
    }

    private final Object D(Object obj, Continuation<? super j0> continuation) {
        p pVarB = r.b(q30.b.c(continuation));
        try {
            i(new a(pVarB, obj));
            Object objU = pVarB.u();
            if (objU == q30.b.f()) {
                kotlin.coroutines.jvm.internal.h.c(continuation);
            }
            return objU == q30.b.f() ? objU : j0.f45804a;
        } catch (Throwable th2) {
            pVarB.O();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q E(final f fVar, n70.k kVar, final Object obj, Object obj2) {
        return new q() { // from class: o70.c
            @Override // z30.q
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return f.F(this.f56808a, obj, (Throwable) obj3, obj4, (p30.h) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(f fVar, Object obj, Throwable th2, Object obj2, p30.h hVar) {
        fVar.k(obj);
        return j0.f45804a;
    }

    private final int G(Object owner) {
        while (!u()) {
            if (owner == null) {
                return 1;
            }
            int iB = B(owner);
            if (iB == 1) {
                return 2;
            }
            if (iB == 2) {
                return 1;
            }
        }
        f56814i.set(this, owner);
        return 0;
    }

    @Override // o70.a
    public boolean e(Object owner) {
        int iG = G(owner);
        if (iG == 0) {
            return true;
        }
        if (iG == 1) {
            return false;
        }
        if (iG != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + owner).toString());
    }

    @Override // o70.a
    public boolean f() {
        return b() == 0;
    }

    @Override // o70.a
    public Object g(Object obj, Continuation<? super j0> continuation) {
        return C(this, obj, continuation);
    }

    @Override // o70.a
    public void k(Object owner) {
        while (f()) {
            Object obj = f56814i.get(this);
            if (obj != g.f56819a) {
                if (obj != owner && owner != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj + ", but " + owner + " is expected").toString());
                }
                if (androidx.concurrent.futures.b.a(f56814i, this, obj, g.f56819a)) {
                    a();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public String toString() {
        return "Mutex@" + s0.b(this) + "[isLocked=" + f() + ",owner=" + f56814i.get(this) + ']';
    }
}
