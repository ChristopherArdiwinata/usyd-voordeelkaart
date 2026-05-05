package kotlin;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f40.k;
import f70.o0;
import f70.p0;
import kotlin.C3835g3;
import kotlin.C3886n5;
import kotlin.C3941v4;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2550h1;
import kotlin.InterfaceC2621y0;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l30.v;
import m20.a;
import n2.b2;
import n2.c2;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: v3.s8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0001\u001eB=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J<\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\"\u0010\u001d\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0019H\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004H\u0000¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0000¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010+\u001a\u0004\b,\u0010-R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R+\u0010>\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010\"R0\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010I\u001a\u00020G8G@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001a\u0010Q\u001a\u00020M8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010N\u001a\u0004\bO\u0010PR+\u0010W\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010-\"\u0004\bU\u0010VR+\u0010[\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bX\u0010S\u001a\u0004\bY\u0010-\"\u0004\bZ\u0010VR\"\u0010_\u001a\u00020G8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\\\u0010H\u001a\u0004\b]\u0010J\"\u0004\b^\u0010LR+\u0010b\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010S\u001a\u0004\b`\u0010-\"\u0004\ba\u0010VR+\u0010e\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010S\u001a\u0004\bc\u0010-\"\u0004\bd\u0010VR\"\u0010l\u001a\u00020f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bg\u0010i\"\u0004\bj\u0010kR\"\u0010p\u001a\u00020G8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bm\u0010H\u001a\u0004\bn\u0010J\"\u0004\bo\u0010LR+\u0010u\u001a\u00020G2\u0006\u00108\u001a\u00020G8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010J\"\u0004\bt\u0010LR \u0010v\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\bn\u0010/\u001a\u0004\b\\\u00101R+\u0010w\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010:\u001a\u0004\bq\u0010<\"\u0004\b+\u0010\"R+\u0010y\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bc\u0010:\u001a\u0004\bm\u0010<\"\u0004\bx\u0010\"R\u0014\u0010{\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010zR\u0014\u0010~\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010}R%\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\r\u001a\u0004\b\u007f\u0010<\"\u0005\b\u0080\u0001\u0010\"R\u0012\u0010\u0081\u0001\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bX\u0010<¨\u0006\u0082\u0001"}, d2 = {"Lv3/s8;", "Lp2/h1;", "", "value", "", "steps", "Lkotlin/Function0;", "Ll30/j0;", "onValueChangeFinished", "Lf40/c;", "valueRange", "<init>", "(FILz30/a;Lf40/c;)V", "newVal", "f", "(F)F", "minPx", "maxPx", "offset", a.f49006c, "(FFF)F", "userValue", "C", "Ln2/b2;", "dragPriority", "Lkotlin/Function2;", "Lp2/y0;", "Lkotlin/coroutines/Continuation;", "", "block", "a", "(Ln2/b2;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "g", "(F)V", "newTotalWidth", "newTotalHeight", "Q", "(II)V", "Lu4/e;", "pos", "B", "(J)V", "I", "q", "()I", "b", "Lz30/a;", "l", "()Lz30/a;", "G", "(Lz30/a;)V", "c", "Lf40/c;", "x", "()Lf40/c;", "<set-?>", "d", "Lz3/f2;", "y", "()F", i.f21752m, "valueState", "Lkotlin/Function1;", "e", "Lz30/l;", "k", "()Lz30/l;", "F", "(Lz30/l;)V", "onValueChange", "", "Z", "shouldAutoSnap", "()Z", "setShouldAutoSnap", "(Z)V", "", "[F", "t", "()[F", "tickFractions", "h", "Lz3/g2;", "v", "N", "(I)V", "totalWidth", "i", "u", "M", "totalHeight", "j", "A", "J", "isRtl", "s", i.f21760u, "thumbWidth", "r", "K", "thumbHeight", "Lp2/y1;", "m", "Lp2/y1;", "()Lp2/y1;", "setOrientation$material3", "(Lp2/y1;)V", "orientation", "n", "p", "setReverseVerticalDirection$material3", "reverseVerticalDirection", "o", "Lz3/i2;", "z", "E", "isDragging", "gestureEndAction", "rawOffset", i.f21753n, "pressOffset", "Lp2/y0;", "dragScope", "Ln2/c2;", "Ln2/c2;", "scrollMutex", "w", "O", "coercedValueAsFraction", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3494s8 implements InterfaceC2550h1 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f79324v = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int steps;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> onValueChangeFinished;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f40.c<Float> valueRange;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 valueState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private l<? super Float, j0> onValueChange;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean shouldAutoSnap;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final float[] tickFractions;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 totalWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 totalHeight;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isRtl;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 thumbWidth;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 thumbHeight;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private EnumC2622y1 orientation;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean reverseVerticalDirection;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isDragging;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final z30.a<j0> gestureEndAction;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 rawOffset;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 pressOffset;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2621y0 dragScope;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final c2 scrollMutex;

    /* JADX INFO: renamed from: v3.s8$b */
    /* JADX INFO: compiled from: Slider.kt */
    @f(c = "androidx.compose.material3.SliderState$drag$2", f = "Slider.kt", l = {2766}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f79345a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b2 f79347c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<InterfaceC2621y0, Continuation<? super j0>, Object> f79348d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(b2 b2Var, p<? super InterfaceC2621y0, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f79347c = b2Var;
            this.f79348d = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C3494s8.this.new b(this.f79347c, this.f79348d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f79345a;
            if (i11 == 0) {
                v.b(obj);
                C3494s8.this.E(true);
                c2 c2Var = C3494s8.this.scrollMutex;
                InterfaceC2621y0 interfaceC2621y0 = C3494s8.this.dragScope;
                b2 b2Var = this.f79347c;
                p<InterfaceC2621y0, Continuation<? super j0>, Object> pVar = this.f79348d;
                this.f79345a = 1;
                if (c2Var.f(interfaceC2621y0, b2Var, pVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            C3494s8.this.E(false);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.s8$c */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"v3/s8$c", "Lp2/y0;", "", "pixels", "Ll30/j0;", "a", "(F)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements InterfaceC2621y0 {
        c() {
        }

        @Override // kotlin.InterfaceC2621y0
        public void a(float pixels) {
            C3494s8.this.g(pixels);
        }
    }

    public C3494s8() {
        this(0.0f, 0, null, null, 15, null);
    }

    private final float C(float minPx, float maxPx, float userValue) {
        return C3434o8.B(this.valueRange.getStart().floatValue(), this.valueRange.d().floatValue(), userValue, minPx, maxPx);
    }

    private final float D(float minPx, float maxPx, float offset) {
        return C3434o8.B(minPx, maxPx, offset, this.valueRange.getStart().floatValue(), this.valueRange.d().floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(boolean z11) {
        this.isDragging.setValue(Boolean.valueOf(z11));
    }

    private final void H(float f11) {
        this.pressOffset.J(f11);
    }

    private final void I(float f11) {
        this.rawOffset.J(f11);
    }

    private final void M(int i11) {
        this.totalHeight.k(i11);
    }

    private final void N(int i11) {
        this.totalWidth.k(i11);
    }

    private final void P(float f11) {
        this.valueState.J(f11);
    }

    private final float f(float newVal) {
        return C3434o8.H(k.m(newVal, this.valueRange.getStart().floatValue(), this.valueRange.d().floatValue()), this.tickFractions, this.valueRange.getStart().floatValue(), this.valueRange.d().floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(C3494s8 c3494s8) {
        z30.a<j0> aVar;
        if (!c3494s8.z() && (aVar = c3494s8.onValueChangeFinished) != null) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    private final float n() {
        return this.pressOffset.a();
    }

    private final float o() {
        return this.rawOffset.a();
    }

    private final int u() {
        return this.totalHeight.g();
    }

    private final int v() {
        return this.totalWidth.g();
    }

    private final float y() {
        return this.valueState.a();
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final boolean getIsRtl() {
        return this.isRtl;
    }

    public final void B(long pos) {
        float fIntBitsToFloat;
        float fV;
        float fIntBitsToFloat2;
        if (this.orientation == EnumC2622y1.Vertical) {
            if (this.reverseVerticalDirection) {
                fV = u();
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (pos & 4294967295L));
                fIntBitsToFloat = fV - fIntBitsToFloat2;
            } else {
                fIntBitsToFloat = Float.intBitsToFloat((int) (pos & 4294967295L));
            }
        } else if (this.isRtl) {
            fV = v();
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (pos >> 32));
            fIntBitsToFloat = fV - fIntBitsToFloat2;
        } else {
            fIntBitsToFloat = Float.intBitsToFloat((int) (pos >> 32));
        }
        H(fIntBitsToFloat - o());
    }

    public final void F(l<? super Float, j0> lVar) {
        this.onValueChange = lVar;
    }

    public final void G(z30.a<j0> aVar) {
        this.onValueChangeFinished = aVar;
    }

    public final void J(boolean z11) {
        this.isRtl = z11;
    }

    public final void K(int i11) {
        this.thumbHeight.k(i11);
    }

    public final void L(int i11) {
        this.thumbWidth.k(i11);
    }

    public final void O(float f11) {
        if (this.shouldAutoSnap) {
            f11 = f(f11);
        }
        P(f11);
    }

    public final void Q(int newTotalWidth, int newTotalHeight) {
        N(newTotalWidth);
        M(newTotalHeight);
    }

    @Override // kotlin.InterfaceC2550h1
    public Object a(b2 b2Var, p<? super InterfaceC2621y0, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation) {
        Object objF = p0.f(new b(b2Var, pVar, null), continuation);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    public void g(float delta) {
        float fMax;
        float fMin;
        if (this.orientation == EnumC2622y1.Vertical) {
            fMax = Math.max(u() - (r() / 2.0f), 0.0f);
            fMin = Math.min(r() / 2.0f, fMax);
        } else {
            fMax = Math.max(v() - (s() / 2.0f), 0.0f);
            fMin = Math.min(s() / 2.0f, fMax);
        }
        I(o() + delta + n());
        H(0.0f);
        float fD = D(fMin, fMax, C3434o8.H(o(), this.tickFractions, fMin, fMax));
        if (fD == w()) {
            return;
        }
        l<? super Float, j0> lVar = this.onValueChange;
        if (lVar == null) {
            O(fD);
        } else if (lVar != null) {
            lVar.invoke(Float.valueOf(fD));
        }
    }

    public final float i() {
        return C3434o8.x(this.valueRange.getStart().floatValue(), this.valueRange.d().floatValue(), k.m(w(), this.valueRange.getStart().floatValue(), this.valueRange.d().floatValue()));
    }

    public final z30.a<j0> j() {
        return this.gestureEndAction;
    }

    public final l<Float, j0> k() {
        return this.onValueChange;
    }

    public final z30.a<j0> l() {
        return this.onValueChangeFinished;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final EnumC2622y1 getOrientation() {
        return this.orientation;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getReverseVerticalDirection() {
        return this.reverseVerticalDirection;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getSteps() {
        return this.steps;
    }

    public final int r() {
        return this.thumbHeight.g();
    }

    public final int s() {
        return this.thumbWidth.g();
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final float[] getTickFractions() {
        return this.tickFractions;
    }

    public final float w() {
        return y();
    }

    public final f40.c<Float> x() {
        return this.valueRange;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean z() {
        return ((Boolean) this.isDragging.getValue()).booleanValue();
    }

    public C3494s8(float f11, int i11, z30.a<j0> aVar, f40.c<Float> cVar) {
        this.steps = i11;
        this.onValueChangeFinished = aVar;
        this.valueRange = cVar;
        this.valueState = C3835g3.a(f11);
        this.shouldAutoSnap = true;
        this.tickFractions = C3434o8.I(i11);
        this.totalWidth = C3941v4.a(0);
        this.totalHeight = C3941v4.a(0);
        this.thumbWidth = C3941v4.a(0);
        this.thumbHeight = C3941v4.a(0);
        this.orientation = EnumC2622y1.Horizontal;
        this.isDragging = C3886n5.e(Boolean.FALSE, null, 2, null);
        this.gestureEndAction = new z30.a() { // from class: v3.r8
            @Override // z30.a
            public final Object invoke() {
                return C3494s8.h(this.f79196a);
            }
        };
        this.rawOffset = C3835g3.a(C(0.0f, 0.0f, f11));
        this.pressOffset = C3835g3.a(0.0f);
        this.dragScope = new c();
        this.scrollMutex = new c2();
    }

    public /* synthetic */ C3494s8(float f11, int i11, z30.a aVar, f40.c cVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0.0f : f11, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? null : aVar, (i12 & 8) != 0 ? k.c(0.0f, 1.0f) : cVar);
    }
}
