package i70;

import com.adyen.threeds2.R;
import f70.b2;
import java.util.List;
import kotlin.InterfaceC2359o;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096A¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00028\u00008\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Li70/d0;", "T", "Li70/p0;", "", "Lj70/o;", "flow", "Lf70/b2;", "job", "<init>", "(Li70/p0;Lf70/b2;)V", "Lp30/h;", "context", "", "capacity", "Lh70/a;", "onBufferOverflow", "Li70/g;", "e", "(Lp30/h;ILh70/a;)Li70/g;", "Li70/h;", "collector", "", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lf70/b2;", "getValue", "()Ljava/lang/Object;", "value", "", "c", "()Ljava/util/List;", "replayCache", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class d0<T> implements p0<T>, g, InterfaceC2359o<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ p0<T> f36846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b2 job;

    /* JADX WARN: Multi-variable type inference failed */
    public d0(p0<? extends T> p0Var, b2 b2Var) {
        this.f36846a = p0Var;
        this.job = b2Var;
    }

    @Override // i70.f0
    public List<T> c() {
        return this.f36846a.c();
    }

    @Override // i70.f0, i70.g
    public Object collect(h<? super T> hVar, Continuation<?> continuation) {
        return this.f36846a.collect(hVar, continuation);
    }

    @Override // kotlin.InterfaceC2359o
    public g<T> e(p30.h context, int capacity, h70.a onBufferOverflow) {
        return r0.d(this, context, capacity, onBufferOverflow);
    }

    @Override // i70.p0
    public T getValue() {
        return this.f36846a.getValue();
    }
}
