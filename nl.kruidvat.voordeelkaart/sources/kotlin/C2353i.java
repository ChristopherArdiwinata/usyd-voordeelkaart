package kotlin;

import com.adyen.threeds2.R;
import f70.k;
import f70.o0;
import h70.s;
import h70.u;
import h70.w;
import i70.g;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l30.v;
import p30.h;
import p30.i;
import q30.b;
import z30.p;

/* JADX INFO: renamed from: j70.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B9\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0017\u001a\u00020\u00162\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0094@¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lj70/i;", "T", "Lj70/d;", "", "Li70/g;", "flows", "Lp30/h;", "context", "", "capacity", "Lh70/a;", "onBufferOverflow", "<init>", "(Ljava/lang/Iterable;Lp30/h;ILh70/a;)V", "j", "(Lp30/h;ILh70/a;)Lj70/d;", "Lf70/o0;", "scope", "Lh70/w;", "n", "(Lf70/o0;)Lh70/w;", "Lh70/u;", "Ll30/j0;", "i", "(Lh70/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Ljava/lang/Iterable;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2353i<T> extends AbstractC2348d<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Iterable<g<T>> flows;

    /* JADX INFO: renamed from: j70.i$a */
    /* JADX INFO: compiled from: Merge.kt */
    @f(c = "kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge$collectTo$2$1", f = "Merge.kt", l = {R.styleable.AppCompatTheme_ratingBarStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g<T> f41515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2367x<T> f41516c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(g<? extends T> gVar, C2367x<T> c2367x, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f41515b = gVar;
            this.f41516c = c2367x;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f41515b, this.f41516c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f41514a;
            if (i11 == 0) {
                v.b(obj);
                g<T> gVar = this.f41515b;
                C2367x<T> c2367x = this.f41516c;
                this.f41514a = 1;
                if (gVar.collect(c2367x, this) == objF) {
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

    public /* synthetic */ C2353i(Iterable iterable, h hVar, int i11, h70.a aVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(iterable, (i12 & 2) != 0 ? i.f60821a : hVar, (i12 & 4) != 0 ? -2 : i11, (i12 & 8) != 0 ? h70.a.SUSPEND : aVar);
    }

    @Override // kotlin.AbstractC2348d
    protected Object i(u<? super T> uVar, Continuation<? super j0> continuation) {
        C2367x c2367x = new C2367x(uVar);
        Iterator<g<T>> it = this.flows.iterator();
        while (it.hasNext()) {
            k.d(uVar, null, null, new a(it.next(), c2367x, null), 3, null);
        }
        return j0.f45804a;
    }

    @Override // kotlin.AbstractC2348d
    protected AbstractC2348d<T> j(h context, int capacity, h70.a onBufferOverflow) {
        return new C2353i(this.flows, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC2348d
    public w<T> n(o0 scope) {
        return s.f(scope, this.context, this.capacity, l());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2353i(Iterable<? extends g<? extends T>> iterable, h hVar, int i11, h70.a aVar) {
        super(hVar, i11, aVar);
        this.flows = iterable;
    }
}
