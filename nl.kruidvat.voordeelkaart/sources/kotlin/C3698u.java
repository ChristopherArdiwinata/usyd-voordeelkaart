package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.C3682q;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2398h;
import kotlin.InterfaceC2406j;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.n0;
import l30.j0;
import l6.u;
import n5.e0;
import n5.h0;
import n5.k;
import o4.m;
import z30.l;

/* JADX INFO: renamed from: x2.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000 52\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00016B'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\t*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\t*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\t*\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0011J#\u0010 \u001a\u00020\u001f*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J5\u0010&\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\"2\u0006\u0010\u0014\u001a\u00020\u000f2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00018\u00000#H\u0016¢\u0006\u0004\b&\u0010'J-\u0010)\u001a\u00020(2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b)\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00067"}, d2 = {"Lx2/u;", "Lo4/m$c;", "Ln5/e0;", "Ll5/j;", "Ll5/h;", "Lx2/v;", "state", "Lx2/q;", "beyondBoundsInfo", "", "reverseLayout", "Lp2/y1;", "orientation", "<init>", "(Lx2/v;Lx2/q;ZLp2/y1;)V", "Ll5/h$b;", "d3", "(I)Z", "Lx2/q$a;", "currentInterval", "direction", "b3", "(Lx2/q$a;I)Lx2/q$a;", "c3", "(Lx2/q$a;I)Z", "e3", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "T", "Lkotlin/Function1;", "Ll5/h$a;", "block", m20.a.f49005b, "(ILz30/l;)Ljava/lang/Object;", "Ll30/j0;", "g3", "p", "Lx2/v;", "q", "Lx2/q;", "r", "Z", "x", "Lp2/y1;", "W1", "()Ll5/h;", "beyondBoundsLayout", "y", "b", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3698u extends m.c implements e0, InterfaceC2406j, InterfaceC2398h {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3702v state;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private C3682q beyondBoundsInfo;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean reverseLayout;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private EnumC2622y1 orientation;
    public static final int A = 8;
    private static final a B = new a();

    /* JADX INFO: renamed from: x2.u$a */
    /* JADX INFO: compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"x2/u$a", "Ll5/h$a;", "", "a", "Z", "()Z", "hasMoreContent", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC2398h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final boolean hasMoreContent;

        a() {
        }

        @Override // kotlin.InterfaceC2398h.a
        /* JADX INFO: renamed from: a, reason: from getter */
        public boolean getHasMoreContent() {
            return this.hasMoreContent;
        }
    }

    /* JADX INFO: renamed from: x2.u$c */
    /* JADX INFO: compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85560a;

        static {
            int[] iArr = new int[u.values().length];
            try {
                iArr[u.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f85560a = iArr;
        }
    }

    /* JADX INFO: renamed from: x2.u$d */
    /* JADX INFO: compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"x2/u$d", "Ll5/h$a;", "", "a", "()Z", "hasMoreContent", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements InterfaceC2398h.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0<C3682q.Interval> f85562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f85563c;

        d(n0<C3682q.Interval> n0Var, int i11) {
            this.f85562b = n0Var;
            this.f85563c = i11;
        }

        @Override // kotlin.InterfaceC2398h.a
        /* JADX INFO: renamed from: a */
        public boolean getHasMoreContent() {
            return C3698u.this.c3(this.f85562b.f45123a, this.f85563c);
        }
    }

    public C3698u(InterfaceC3702v interfaceC3702v, C3682q c3682q, boolean z11, EnumC2622y1 enumC2622y1) {
        this.state = interfaceC3702v;
        this.beyondBoundsInfo = c3682q;
        this.reverseLayout = z11;
        this.orientation = enumC2622y1;
    }

    private final C3682q.Interval b3(C3682q.Interval currentInterval, int direction) {
        int start = currentInterval.getStart();
        int end = currentInterval.getEnd();
        if (d3(direction)) {
            end++;
        } else {
            start--;
        }
        return this.beyondBoundsInfo.a(start, end);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean c3(C3682q.Interval interval, int i11) {
        if (e3(i11)) {
            return false;
        }
        return d3(i11) ? interval.getEnd() < this.state.a() - 1 : interval.getStart() > 0;
    }

    private final boolean d3(int i11) {
        InterfaceC2398h.b.Companion companion = InterfaceC2398h.b.INSTANCE;
        if (InterfaceC2398h.b.h(i11, companion.c())) {
            return false;
        }
        if (InterfaceC2398h.b.h(i11, companion.b())) {
            return true;
        }
        if (InterfaceC2398h.b.h(i11, companion.a())) {
            return this.reverseLayout;
        }
        if (InterfaceC2398h.b.h(i11, companion.d())) {
            return !this.reverseLayout;
        }
        if (InterfaceC2398h.b.h(i11, companion.e())) {
            int i12 = c.f85560a[k.p(this).ordinal()];
            if (i12 == 1) {
                return this.reverseLayout;
            }
            if (i12 == 2) {
                return !this.reverseLayout;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!InterfaceC2398h.b.h(i11, companion.f())) {
            C3690s.c();
            throw new KotlinNothingValueException();
        }
        int i13 = c.f85560a[k.p(this).ordinal()];
        if (i13 == 1) {
            return !this.reverseLayout;
        }
        if (i13 == 2) {
            return this.reverseLayout;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final boolean e3(int i11) {
        InterfaceC2398h.b.Companion companion = InterfaceC2398h.b.INSTANCE;
        if (InterfaceC2398h.b.h(i11, companion.a()) || InterfaceC2398h.b.h(i11, companion.d())) {
            return this.orientation == EnumC2622y1.Horizontal;
        }
        if (InterfaceC2398h.b.h(i11, companion.e()) || InterfaceC2398h.b.h(i11, companion.f())) {
            return this.orientation == EnumC2622y1.Vertical;
        }
        if (InterfaceC2398h.b.h(i11, companion.c()) || InterfaceC2398h.b.h(i11, companion.b())) {
            return false;
        }
        C3690s.c();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f3(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return j0.f45804a;
    }

    @Override // kotlin.InterfaceC2398h
    public <T> T S(int direction, l<? super InterfaceC2398h.a, ? extends T> block) {
        if (this.state.a() <= 0 || !this.state.b() || !getIsAttached()) {
            return block.invoke(B);
        }
        int iE = d3(direction) ? this.state.e() : this.state.d();
        n0 n0Var = new n0();
        n0Var.f45123a = (T) this.beyondBoundsInfo.a(iE, iE);
        int iJ = f40.k.j(this.state.c() * 2, this.state.a());
        T tInvoke = null;
        int i11 = 0;
        while (tInvoke == null && c3((C3682q.Interval) n0Var.f45123a, direction) && i11 < iJ) {
            T t11 = (T) b3((C3682q.Interval) n0Var.f45123a, direction);
            this.beyondBoundsInfo.e((C3682q.Interval) n0Var.f45123a);
            n0Var.f45123a = t11;
            i11++;
            h0.d(this);
            tInvoke = block.invoke(new d(n0Var, direction));
        }
        this.beyondBoundsInfo.e((C3682q.Interval) n0Var.f45123a);
        h0.d(this);
        return tInvoke;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new l() { // from class: x2.t
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3698u.f3(abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    public final void g3(InterfaceC3702v state, C3682q beyondBoundsInfo, boolean reverseLayout, EnumC2622y1 orientation) {
        this.state = state;
        this.beyondBoundsInfo = beyondBoundsInfo;
        this.reverseLayout = reverseLayout;
        this.orientation = orientation;
    }

    @Override // kotlin.InterfaceC2406j
    public InterfaceC2398h W1() {
        return this;
    }
}
