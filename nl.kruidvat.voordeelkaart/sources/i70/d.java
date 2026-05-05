package i70;

import com.adyen.threeds2.R;
import kotlin.AbstractC2348d;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BO\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0014\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0094@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R6\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Li70/d;", "T", "Lj70/d;", "Lkotlin/Function2;", "Lh70/u;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "Lp30/h;", "context", "", "capacity", "Lh70/a;", "onBufferOverflow", "<init>", "(Lz30/p;Lp30/h;ILh70/a;)V", "j", "(Lp30/h;ILh70/a;)Lj70/d;", "scope", "i", "(Lh70/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "d", "Lz30/p;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
class d<T> extends AbstractC2348d<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final z30.p<h70.u<? super T>, Continuation<? super l30.j0>, Object> block;

    public /* synthetic */ d(z30.p pVar, p30.h hVar, int i11, h70.a aVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(pVar, (i12 & 2) != 0 ? p30.i.f60821a : hVar, (i12 & 4) != 0 ? -2 : i11, (i12 & 8) != 0 ? h70.a.SUSPEND : aVar);
    }

    static /* synthetic */ <T> Object o(d<T> dVar, h70.u<? super T> uVar, Continuation<? super l30.j0> continuation) {
        Object objInvoke = ((d) dVar).block.invoke(uVar, continuation);
        return objInvoke == q30.b.f() ? objInvoke : l30.j0.f45804a;
    }

    @Override // kotlin.AbstractC2348d
    protected Object i(h70.u<? super T> uVar, Continuation<? super l30.j0> continuation) {
        return o(this, uVar, continuation);
    }

    @Override // kotlin.AbstractC2348d
    protected AbstractC2348d<T> j(p30.h context, int capacity, h70.a onBufferOverflow) {
        return new d(this.block, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC2348d
    public String toString() {
        return "block[" + this.block + "] -> " + super.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(z30.p<? super h70.u<? super T>, ? super Continuation<? super l30.j0>, ? extends Object> pVar, p30.h hVar, int i11, h70.a aVar) {
        super(hVar, i11, aVar);
        this.block = pVar;
    }
}
