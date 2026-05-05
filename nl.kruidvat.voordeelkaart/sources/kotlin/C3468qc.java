package kotlin;

import com.adyen.threeds2.R;
import f70.o0;
import i2.h0;
import i2.o;
import i70.g;
import i70.h;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.i;
import n5.e0;
import o4.m;
import r2.j;
import r2.k;
import r2.o;
import y3.m0;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: v3.qc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Switch.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0015\u001a\u00020\u0014*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001fR$\u00100\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R$\u00102\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00105\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0014\u00109\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010!¨\u0006:"}, d2 = {"Lv3/qc;", "Lo4/m$c;", "Ln5/e0;", "Lr2/k;", "interactionSource", "", "checked", "Li2/h0;", "", "animationSpec", "<init>", "(Lr2/k;ZLi2/h0;)V", "Ll30/j0;", "I2", "()V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "l3", "p", "Lr2/k;", "g3", "()Lr2/k;", "k3", "(Lr2/k;)V", "q", "Z", "f3", "()Z", "j3", "(Z)V", "r", "Li2/h0;", "e3", "()Li2/h0;", "i3", "(Li2/h0;)V", "x", "isPressed", "Li2/b;", "Li2/o;", "y", "Li2/b;", "offsetAnim", "A", "sizeAnim", "B", "F", "initialOffset", "C", "initialSize", "D2", "shouldAutoInvalidate", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3468qc extends m.c implements e0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private i2.b<Float, o> sizeAnim;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private float initialOffset = Float.NaN;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private float initialSize = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private k interactionSource;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean checked;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private h0<Float> animationSpec;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isPressed;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private i2.b<Float, o> offsetAnim;

    /* JADX INFO: renamed from: v3.qc$a */
    /* JADX INFO: compiled from: Switch.kt */
    @f(c = "androidx.compose.material3.ThumbNode$measure$1", f = "Switch.kt", l = {272}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f79127a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f79129c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f79129c = f11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C3468qc.this.new a(this.f79129c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f79127a;
            if (i11 == 0) {
                v.b(obj);
                i2.b bVar = C3468qc.this.sizeAnim;
                if (bVar != null) {
                    Float fC = kotlin.coroutines.jvm.internal.b.c(this.f79129c);
                    h0<Float> h0VarE3 = C3468qc.this.isPressed ? C3376ka.f78480f : C3468qc.this.e3();
                    this.f79127a = 1;
                    obj = i2.b.h(bVar, fC, h0VarE3, null, null, this, 12, null);
                    if (obj == objF) {
                        return objF;
                    }
                }
                return j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.qc$b */
    /* JADX INFO: compiled from: Switch.kt */
    @f(c = "androidx.compose.material3.ThumbNode$measure$2", f = "Switch.kt", l = {278}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f79130a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f79132c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f11, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f79132c = f11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C3468qc.this.new b(this.f79132c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f79130a;
            if (i11 == 0) {
                v.b(obj);
                i2.b bVar = C3468qc.this.offsetAnim;
                if (bVar != null) {
                    Float fC = kotlin.coroutines.jvm.internal.b.c(this.f79132c);
                    h0<Float> h0VarE3 = C3468qc.this.isPressed ? C3376ka.f78480f : C3468qc.this.e3();
                    this.f79130a = 1;
                    obj = i2.b.h(bVar, fC, h0VarE3, null, null, this, 12, null);
                    if (obj == objF) {
                        return objF;
                    }
                }
                return j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.qc$c */
    /* JADX INFO: compiled from: Switch.kt */
    @f(c = "androidx.compose.material3.ThumbNode$onAttach$1", f = "Switch.kt", l = {227}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f79133a;

        /* JADX INFO: renamed from: v3.qc$c$a */
        /* JADX INFO: compiled from: Switch.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l0 f79135a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C3468qc f79136b;

            a(l0 l0Var, C3468qc c3468qc) {
                this.f79135a = l0Var;
                this.f79136b = c3468qc;
            }

            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super j0> continuation) {
                if (jVar instanceof o.b) {
                    this.f79135a.f45121a++;
                } else if (jVar instanceof o.c) {
                    l0 l0Var = this.f79135a;
                    l0Var.f45121a--;
                } else if (jVar instanceof o.a) {
                    l0 l0Var2 = this.f79135a;
                    l0Var2.f45121a--;
                }
                boolean z11 = this.f79135a.f45121a > 0;
                if (this.f79136b.isPressed != z11) {
                    this.f79136b.isPressed = z11;
                    n5.h0.b(this.f79136b);
                }
                return j0.f45804a;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C3468qc.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f79133a;
            if (i11 == 0) {
                v.b(obj);
                l0 l0Var = new l0();
                g<j> gVarC = C3468qc.this.getInteractionSource().c();
                a aVar = new a(l0Var, C3468qc.this);
                this.f79133a = 1;
                if (gVarC.collect(aVar, this) == objF) {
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

    public C3468qc(k kVar, boolean z11, h0<Float> h0Var) {
        this.interactionSource = kVar;
        this.checked = z11;
        this.animationSpec = h0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h3(AbstractC2444s1 abstractC2444s1, C3468qc c3468qc, float f11, AbstractC2444s1.a aVar) {
        i2.b<Float, i2.o> bVar = c3468qc.offsetAnim;
        AbstractC2444s1.a.M(aVar, abstractC2444s1, bVar != null ? (int) bVar.q().floatValue() : (int) f11, 0, 0.0f, 4, null);
        return j0.f45804a;
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // o4.m.c
    public void I2() {
        f70.k.d(y2(), null, null, new c(null), 3, null);
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        float fO1 = interfaceC2461x0.O1(this.isPressed ? m0.f89167a.n() : ((interfaceC2451u0.s(l6.c.l(j11)) != 0 && interfaceC2451u0.m0(l6.c.k(j11)) != 0) || this.checked) ? C3376ka.k() : C3376ka.l());
        i2.b<Float, i2.o> bVar = this.sizeAnim;
        int iFloatValue = (int) (bVar != null ? bVar.q().floatValue() : fO1);
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(l6.c.INSTANCE.c(iFloatValue, iFloatValue));
        final float fO12 = interfaceC2461x0.O1(i.j(i.j(C3376ka.f78478d - interfaceC2461x0.J1(fO1)) / 2.0f));
        float fO13 = interfaceC2461x0.O1(i.j(i.j(C3376ka.f78477c - C3376ka.k()) - C3376ka.f78479e));
        boolean z11 = this.isPressed;
        if (z11 && this.checked) {
            fO12 = fO13 - interfaceC2461x0.O1(m0.f89167a.u());
        } else if (z11 && !this.checked) {
            fO12 = interfaceC2461x0.O1(m0.f89167a.u());
        } else if (this.checked) {
            fO12 = fO13;
        }
        i2.b<Float, i2.o> bVar2 = this.sizeAnim;
        if (!s.d(bVar2 != null ? bVar2.n() : null, fO1)) {
            f70.k.d(y2(), null, null, new a(fO1, null), 3, null);
        }
        i2.b<Float, i2.o> bVar3 = this.offsetAnim;
        if (!s.d(bVar3 != null ? bVar3.n() : null, fO12)) {
            f70.k.d(y2(), null, null, new b(fO12, null), 3, null);
        }
        if (Float.isNaN(this.initialSize) && Float.isNaN(this.initialOffset)) {
            this.initialSize = fO1;
            this.initialOffset = fO12;
        }
        return InterfaceC2461x0.U1(interfaceC2461x0, iFloatValue, iFloatValue, null, new l() { // from class: v3.pc
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3468qc.h3(abstractC2444s1N0, this, fO12, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    public final h0<Float> e3() {
        return this.animationSpec;
    }

    /* JADX INFO: renamed from: f3, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* JADX INFO: renamed from: g3, reason: from getter */
    public final k getInteractionSource() {
        return this.interactionSource;
    }

    public final void i3(h0<Float> h0Var) {
        this.animationSpec = h0Var;
    }

    public final void j3(boolean z11) {
        this.checked = z11;
    }

    public final void k3(k kVar) {
        this.interactionSource = kVar;
    }

    public final void l3() {
        if (this.sizeAnim == null && !Float.isNaN(this.initialSize)) {
            this.sizeAnim = i2.c.b(this.initialSize, 0.0f, 2, null);
        }
        if (this.offsetAnim != null || Float.isNaN(this.initialOffset)) {
            return;
        }
        this.offsetAnim = i2.c.b(this.initialOffset, 0.0f, 2, null);
    }
}
