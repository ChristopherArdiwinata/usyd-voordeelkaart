package kotlin;

import com.adyen.threeds2.R;
import h70.a;
import i70.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import p30.h;
import p30.i;
import q30.b;

/* JADX INFO: renamed from: j70.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0094@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lj70/g;", "T", "Lj70/f;", "Li70/g;", "flow", "Lp30/h;", "context", "", "capacity", "Lh70/a;", "onBufferOverflow", "<init>", "(Li70/g;Lp30/h;ILh70/a;)V", "Lj70/d;", "j", "(Lp30/h;ILh70/a;)Lj70/d;", "k", "()Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "r", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2351g<T> extends AbstractC2350f<T, T> {
    public /* synthetic */ C2351g(g gVar, h hVar, int i11, a aVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, (i12 & 2) != 0 ? i.f60821a : hVar, (i12 & 4) != 0 ? -3 : i11, (i12 & 8) != 0 ? a.SUSPEND : aVar);
    }

    @Override // kotlin.AbstractC2348d
    protected AbstractC2348d<T> j(h context, int capacity, a onBufferOverflow) {
        return new C2351g(this.flow, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC2348d
    public g<T> k() {
        return (g<T>) this.flow;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.AbstractC2350f
    protected Object r(i70.h<? super T> hVar, Continuation<? super j0> continuation) {
        Object objCollect = this.flow.collect((i70.h<? super S>) hVar, continuation);
        return objCollect == b.f() ? objCollect : j0.f45804a;
    }

    public C2351g(g<? extends T> gVar, h hVar, int i11, a aVar) {
        super(gVar, hVar, i11, aVar);
    }
}
