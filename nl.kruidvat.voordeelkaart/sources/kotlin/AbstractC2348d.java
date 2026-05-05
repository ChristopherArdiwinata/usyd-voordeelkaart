package kotlin;

import com.adyen.threeds2.R;
import f70.o0;
import f70.p0;
import f70.q0;
import f70.s0;
import h70.s;
import h70.u;
import h70.w;
import i70.g;
import i70.i;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import p30.h;
import z30.p;

/* JADX INFO: renamed from: j70.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H¤@¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u0013\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001d\u001a\u00020\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010(R6\u0010.\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140*\u0012\u0006\u0012\u0004\u0018\u00010+0)8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00101\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lj70/d;", "T", "Lj70/o;", "Lp30/h;", "context", "", "capacity", "Lh70/a;", "onBufferOverflow", "<init>", "(Lp30/h;ILh70/a;)V", "Li70/g;", "k", "()Li70/g;", "e", "(Lp30/h;ILh70/a;)Li70/g;", "j", "(Lp30/h;ILh70/a;)Lj70/d;", "Lh70/u;", "scope", "Ll30/j0;", "i", "(Lh70/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lf70/o0;", "Lh70/w;", "n", "(Lf70/o0;)Lh70/w;", "Li70/h;", "collector", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "f", "()Ljava/lang/String;", "toString", "a", "Lp30/h;", "b", "I", "c", "Lh70/a;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "l", "()Lz30/p;", "collectToFun", "m", "()I", "produceCapacity", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC2348d<T> implements InterfaceC2359o<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final h context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final h70.a onBufferOverflow;

    /* JADX INFO: renamed from: j70.d$a */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @f(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", l = {R.styleable.AppCompatTheme_windowActionModeOverlay}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f41484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i70.h<T> f41485c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AbstractC2348d<T> f41486d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(i70.h<? super T> hVar, AbstractC2348d<T> abstractC2348d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f41485c = hVar;
            this.f41486d = abstractC2348d;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f41485c, this.f41486d, continuation);
            aVar.f41484b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f41483a;
            if (i11 == 0) {
                v.b(obj);
                o0 o0Var = (o0) this.f41484b;
                i70.h<T> hVar = this.f41485c;
                w<T> wVarN = this.f41486d.n(o0Var);
                this.f41483a = 1;
                if (i.v(hVar, wVarN, this) == objF) {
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

    /* JADX INFO: renamed from: j70.d$b */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @f(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", f = "ChannelFlow.kt", l = {R.styleable.AppCompatTheme_colorError}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lh70/u;", "it", "Ll30/j0;", "<anonymous>", "(Lh70/u;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends m implements p<u<? super T>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f41488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC2348d<T> f41489c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AbstractC2348d<T> abstractC2348d, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f41489c = abstractC2348d;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f41489c, continuation);
            bVar.f41488b = obj;
            return bVar;
        }

        @Override // z30.p
        public final Object invoke(u<? super T> uVar, Continuation<? super j0> continuation) {
            return ((b) create(uVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f41487a;
            if (i11 == 0) {
                v.b(obj);
                u<? super T> uVar = (u) this.f41488b;
                AbstractC2348d<T> abstractC2348d = this.f41489c;
                this.f41487a = 1;
                if (abstractC2348d.i(uVar, this) == objF) {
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

    public AbstractC2348d(h hVar, int i11, h70.a aVar) {
        this.context = hVar;
        this.capacity = i11;
        this.onBufferOverflow = aVar;
    }

    static /* synthetic */ <T> Object g(AbstractC2348d<T> abstractC2348d, i70.h<? super T> hVar, Continuation<? super j0> continuation) {
        Object objF = p0.f(new a(hVar, abstractC2348d, null), continuation);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    @Override // i70.g
    public Object collect(i70.h<? super T> hVar, Continuation<? super j0> continuation) {
        return g(this, hVar, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    @Override // kotlin.InterfaceC2359o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public i70.g<T> e(p30.h r2, int r3, h70.a r4) {
        /*
            r1 = this;
            p30.h r0 = r1.context
            p30.h r2 = r2.plus(r0)
            h70.a r0 = h70.a.SUSPEND
            if (r4 == r0) goto Lb
            goto L25
        Lb:
            int r4 = r1.capacity
            r0 = -3
            if (r4 != r0) goto L11
            goto L23
        L11:
            if (r3 != r0) goto L15
        L13:
            r3 = r4
            goto L23
        L15:
            r0 = -2
            if (r4 != r0) goto L19
            goto L23
        L19:
            if (r3 != r0) goto L1c
            goto L13
        L1c:
            int r3 = r3 + r4
            if (r3 < 0) goto L20
            goto L23
        L20:
            r3 = 2147483647(0x7fffffff, float:NaN)
        L23:
            h70.a r4 = r1.onBufferOverflow
        L25:
            p30.h r0 = r1.context
            boolean r0 = kotlin.jvm.internal.s.e(r2, r0)
            if (r0 == 0) goto L36
            int r0 = r1.capacity
            if (r3 != r0) goto L36
            h70.a r0 = r1.onBufferOverflow
            if (r4 != r0) goto L36
            return r1
        L36:
            j70.d r2 = r1.j(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC2348d.e(p30.h, int, h70.a):i70.g");
    }

    protected String f() {
        return null;
    }

    protected abstract Object i(u<? super T> uVar, Continuation<? super j0> continuation);

    protected abstract AbstractC2348d<T> j(h context, int capacity, h70.a onBufferOverflow);

    public g<T> k() {
        return null;
    }

    public final p<u<? super T>, Continuation<? super j0>, Object> l() {
        return new b(this, null);
    }

    public final int m() {
        int i11 = this.capacity;
        if (i11 == -3) {
            return -2;
        }
        return i11;
    }

    public w<T> n(o0 scope) {
        return s.g(scope, this.context, m(), this.onBufferOverflow, q0.ATOMIC, null, l(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strF = f();
        if (strF != null) {
            arrayList.add(strF);
        }
        if (this.context != p30.i.f60821a) {
            arrayList.add("context=" + this.context);
        }
        if (this.capacity != -3) {
            arrayList.add("capacity=" + this.capacity);
        }
        if (this.onBufferOverflow != h70.a.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.onBufferOverflow);
        }
        return s0.a(this) + '[' + kotlin.collections.u.C0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
