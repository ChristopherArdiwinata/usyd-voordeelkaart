package kotlin;

import com.adyen.threeds2.R;
import f70.k;
import f70.o0;
import kotlin.EnumC2622y1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import n5.a2;
import n5.b2;
import o4.m;
import q30.b;
import s2.e;
import u5.CollectionInfo;
import u5.ScrollAxisRange;
import u5.g0;
import u5.i0;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: x2.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u000eJ\u0013\u0010\u0014\u001a\u00020\u000f*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010*\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\n\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010-\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010,¨\u00064"}, d2 = {"Lx2/a2;", "Lo4/m$c;", "Ln5/a2;", "Lkotlin/Function0;", "Lx2/n0;", "itemProviderLambda", "Lx2/s1;", "state", "Lp2/y1;", "orientation", "", "userScrollEnabled", "reverseScrolling", "<init>", "(Lz30/a;Lx2/s1;Lp2/y1;ZZ)V", "Ll30/j0;", "k3", "()V", "j3", "Lu5/i0;", "s2", "(Lu5/i0;)V", "p", "Lz30/a;", "q", "Lx2/s1;", "r", "Lp2/y1;", "x", "Z", "y", "Lu5/n;", "A", "Lu5/n;", "scrollAxisRange", "Lkotlin/Function1;", "", "", "B", "Lz30/l;", "indexForKeyMapping", "C", "scrollToIndexAction", "i3", "()Z", "isVertical", "Lu5/d;", "g3", "()Lu5/d;", "collectionInfo", "D2", "shouldAutoInvalidate", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3615a2 extends m.c implements a2 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private ScrollAxisRange scrollAxisRange;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final l<Object, Integer> indexForKeyMapping = new l() { // from class: x2.v1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return Integer.valueOf(C3615a2.h3(this.f85605a, obj));
        }
    };

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private l<? super Integer, Boolean> scrollToIndexAction;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private z30.a<? extends InterfaceC3671n0> itemProviderLambda;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3692s1 state;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private EnumC2622y1 orientation;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean userScrollEnabled;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean reverseScrolling;

    /* JADX INFO: renamed from: x2.a2$a */
    /* JADX INFO: compiled from: LazyLayoutSemantics.kt */
    @f(c = "androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2", f = "LazyLayoutSemantics.kt", l = {213}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85309a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f85311c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f85311c = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C3615a2.this.new a(this.f85311c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f85309a;
            if (i11 == 0) {
                v.b(obj);
                InterfaceC3692s1 interfaceC3692s1 = C3615a2.this.state;
                int i12 = this.f85311c;
                this.f85309a = 1;
                if (interfaceC3692s1.c(i12, this) == objF) {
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

    public C3615a2(z30.a<? extends InterfaceC3671n0> aVar, InterfaceC3692s1 interfaceC3692s1, EnumC2622y1 enumC2622y1, boolean z11, boolean z12) {
        this.itemProviderLambda = aVar;
        this.state = interfaceC3692s1;
        this.orientation = enumC2622y1;
        this.userScrollEnabled = z11;
        this.reverseScrolling = z12;
        k3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float f3(C3615a2 c3615a2) {
        return Float.valueOf(c3615a2.state.e() - c3615a2.state.a());
    }

    private final CollectionInfo g3() {
        return this.state.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h3(C3615a2 c3615a2, Object obj) {
        InterfaceC3671n0 interfaceC3671n0Invoke = c3615a2.itemProviderLambda.invoke();
        int iA = interfaceC3671n0Invoke.a();
        for (int i11 = 0; i11 < iA; i11++) {
            if (s.e(interfaceC3671n0Invoke.d(i11), obj)) {
                return i11;
            }
        }
        return -1;
    }

    private final boolean i3() {
        return this.orientation == EnumC2622y1.Vertical;
    }

    private final void k3() {
        this.scrollAxisRange = new ScrollAxisRange(new z30.a() { // from class: x2.w1
            @Override // z30.a
            public final Object invoke() {
                return Float.valueOf(C3615a2.l3(this.f85610a));
            }
        }, new z30.a() { // from class: x2.x1
            @Override // z30.a
            public final Object invoke() {
                return Float.valueOf(C3615a2.m3(this.f85611a));
            }
        }, this.reverseScrolling);
        this.scrollToIndexAction = this.userScrollEnabled ? new l() { // from class: x2.y1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C3615a2.n3(this.f85613a, ((Integer) obj).intValue()));
            }
        } : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float l3(C3615a2 c3615a2) {
        return c3615a2.state.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float m3(C3615a2 c3615a2) {
        return c3615a2.state.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n3(C3615a2 c3615a2, int i11) {
        InterfaceC3671n0 interfaceC3671n0Invoke = c3615a2.itemProviderLambda.invoke();
        if (!(i11 >= 0 && i11 < interfaceC3671n0Invoke.a())) {
            e.a("Can't scroll to index " + i11 + ", it is out of bounds [0, " + interfaceC3671n0Invoke.a() + ')');
        }
        k.d(c3615a2.y2(), null, null, c3615a2.new a(i11, null), 3, null);
        return true;
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final void j3(z30.a<? extends InterfaceC3671n0> itemProviderLambda, InterfaceC3692s1 state, EnumC2622y1 orientation, boolean userScrollEnabled, boolean reverseScrolling) {
        this.itemProviderLambda = itemProviderLambda;
        this.state = state;
        if (this.orientation != orientation) {
            this.orientation = orientation;
            b2.b(this);
        }
        if (this.userScrollEnabled == userScrollEnabled && this.reverseScrolling == reverseScrolling) {
            return;
        }
        this.userScrollEnabled = userScrollEnabled;
        this.reverseScrolling = reverseScrolling;
        k3();
        b2.b(this);
    }

    @Override // n5.a2
    public void s2(i0 i0Var) {
        g0.E0(i0Var, true);
        g0.t(i0Var, this.indexForKeyMapping);
        if (i3()) {
            ScrollAxisRange scrollAxisRange = this.scrollAxisRange;
            if (scrollAxisRange == null) {
                s.y("scrollAxisRange");
                scrollAxisRange = null;
            }
            g0.G0(i0Var, scrollAxisRange);
        } else {
            ScrollAxisRange scrollAxisRange2 = this.scrollAxisRange;
            if (scrollAxisRange2 == null) {
                s.y("scrollAxisRange");
                scrollAxisRange2 = null;
            }
            g0.i0(i0Var, scrollAxisRange2);
        }
        l<? super Integer, Boolean> lVar = this.scrollToIndexAction;
        if (lVar != null) {
            g0.W(i0Var, null, lVar, 1, null);
        }
        g0.o(i0Var, null, new z30.a() { // from class: x2.z1
            @Override // z30.a
            public final Object invoke() {
                return C3615a2.f3(this.f85664a);
            }
        }, 1, null);
        g0.Y(i0Var, g3());
    }
}
