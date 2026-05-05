package i70;

import com.adyen.threeds2.R;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.AbstractC2348d;
import kotlin.C2367x;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0019\u001a\u00020\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0094@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0018\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010 \u001a\u00020\u000f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0096@¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u000b\u0010*\u001a\u00020)8\u0002X\u0082\u0004¨\u0006+"}, d2 = {"Li70/c;", "T", "Lj70/d;", "Lh70/w;", "channel", "", "consume", "Lp30/h;", "context", "", "capacity", "Lh70/a;", "onBufferOverflow", "<init>", "(Lh70/w;ZLp30/h;ILh70/a;)V", "Ll30/j0;", "p", "()V", "j", "(Lp30/h;ILh70/a;)Lj70/d;", "Li70/g;", "k", "()Li70/g;", "Lh70/u;", "scope", "i", "(Lh70/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lf70/o0;", "n", "(Lf70/o0;)Lh70/w;", "Li70/h;", "collector", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "f", "()Ljava/lang/String;", "d", "Lh70/w;", "e", "Z", "Lkotlinx/atomicfu/AtomicBoolean;", "consumed", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class c<T> extends AbstractC2348d<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f36840f = AtomicIntegerFieldUpdater.newUpdater(c.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final h70.w<T> channel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean consume;

    public /* synthetic */ c(h70.w wVar, boolean z11, p30.h hVar, int i11, h70.a aVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(wVar, z11, (i12 & 4) != 0 ? p30.i.f60821a : hVar, (i12 & 8) != 0 ? -3 : i11, (i12 & 16) != 0 ? h70.a.SUSPEND : aVar);
    }

    private final void p() {
        if (this.consume && f36840f.getAndSet(this, 1) == 1) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
    }

    @Override // kotlin.AbstractC2348d, i70.g
    public Object collect(h<? super T> hVar, Continuation<? super l30.j0> continuation) {
        if (this.capacity != -3) {
            Object objCollect = super.collect(hVar, continuation);
            return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
        }
        p();
        Object objD = k.d(hVar, this.channel, this.consume, continuation);
        return objD == q30.b.f() ? objD : l30.j0.f45804a;
    }

    @Override // kotlin.AbstractC2348d
    protected String f() {
        return "channel=" + this.channel;
    }

    @Override // kotlin.AbstractC2348d
    protected Object i(h70.u<? super T> uVar, Continuation<? super l30.j0> continuation) {
        Object objD = k.d(new C2367x(uVar), this.channel, this.consume, continuation);
        return objD == q30.b.f() ? objD : l30.j0.f45804a;
    }

    @Override // kotlin.AbstractC2348d
    protected AbstractC2348d<T> j(p30.h context, int capacity, h70.a onBufferOverflow) {
        return new c(this.channel, this.consume, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC2348d
    public g<T> k() {
        return new c(this.channel, this.consume, null, 0, null, 28, null);
    }

    @Override // kotlin.AbstractC2348d
    public h70.w<T> n(f70.o0 scope) {
        p();
        return this.capacity == -3 ? this.channel : super.n(scope);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(h70.w<? extends T> wVar, boolean z11, p30.h hVar, int i11, h70.a aVar) {
        super(hVar, i11, aVar);
        this.channel = wVar;
        this.consume = z11;
    }
}
