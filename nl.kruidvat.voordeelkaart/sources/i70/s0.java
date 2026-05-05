package i70;

import com.adyen.threeds2.R;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC2347c;
import kotlin.C2346b;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.u;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0004J\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0018\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0014`\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Li70/s0;", "Lj70/c;", "Li70/q0;", "<init>", "()V", "flow", "", "d", "(Li70/q0;)Z", "", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "f", "(Li70/q0;)[Lkotlin/coroutines/Continuation;", "g", "h", "()Z", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Lkotlinx/coroutines/internal/WorkaroundAtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "_state", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class s0 extends AbstractC2347c<q0<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<Object> _state = new AtomicReference<>(null);

    @Override // kotlin.AbstractC2347c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(q0<?> flow) {
        if (k70.d.a(this._state) != null) {
            return false;
        }
        k70.d.b(this._state, r0.f36958a);
        return true;
    }

    public final Object e(Continuation<? super l30.j0> continuation) {
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        if (!androidx.camera.view.i.a(this._state, r0.f36958a, pVar)) {
            u.Companion companion = l30.u.INSTANCE;
            pVar.resumeWith(l30.u.b(l30.j0.f45804a));
        }
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU == q30.b.f() ? objU : l30.j0.f45804a;
    }

    @Override // kotlin.AbstractC2347c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Continuation<l30.j0>[] b(q0<?> flow) {
        k70.d.b(this._state, null);
        return C2346b.f41479a;
    }

    public final void g() {
        AtomicReference<Object> atomicReference = this._state;
        while (true) {
            Object objA = k70.d.a(atomicReference);
            if (objA == null || objA == r0.f36959b) {
                return;
            }
            if (objA == r0.f36958a) {
                if (androidx.camera.view.i.a(this._state, objA, r0.f36959b)) {
                    return;
                }
            } else if (androidx.camera.view.i.a(this._state, objA, r0.f36958a)) {
                u.Companion companion = l30.u.INSTANCE;
                ((f70.p) objA).resumeWith(l30.u.b(l30.j0.f45804a));
                return;
            }
        }
    }

    public final boolean h() {
        Object andSet = this._state.getAndSet(r0.f36958a);
        kotlin.jvm.internal.s.f(andSet);
        return andSet == r0.f36959b;
    }
}
