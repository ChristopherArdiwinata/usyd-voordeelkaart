package kotlin;

import androidx.compose.ui.platform.a2;
import androidx.compose.ui.platform.c1;
import androidx.compose.ui.platform.y1;
import c6.TextFieldValue;
import c6.TransformedText;
import c6.e1;
import com.adyen.threeds2.R;
import kotlin.C2571l2;
import kotlin.C2615w2;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2541f2;
import kotlin.InterfaceC2607u2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.u;
import kotlin.l5;
import l30.j0;
import l6.e;
import n2.b2;
import n2.h2;
import o4.k;
import r2.m;
import s4.f;
import u4.g;
import x5.TextLayoutResult;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: TextFieldScroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u001e\u001a\u00020\u001d*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lo4/m;", "Lc3/r5;", "scrollerPosition", "Lr2/m;", "interactionSource", "", "enabled", "Ln2/h2;", "overscrollEffect", "f", "(Lo4/m;Lc3/r5;Lr2/m;ZLn2/h2;)Lo4/m;", "Lc6/t0;", "textFieldValue", "Lc6/e1;", "visualTransformation", "Lkotlin/Function0;", "Lc3/y5;", "textLayoutResultProvider", "d", "(Lo4/m;Lc3/r5;Lc6/t0;Lc6/e1;Lz30/a;)Lo4/m;", "Ll6/e;", "", "cursorOffset", "Lc6/c1;", "transformedText", "Lx5/s3;", "textLayoutResult", "rtl", "textFieldWidth", "Lu4/g;", "e", "(Ll6/e;ILc6/c1;Lx5/s3;ZI)Lu4/g;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l5 {

    /* JADX INFO: compiled from: TextFieldScroll.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11789a;

        static {
            int[] iArr = new int[EnumC2622y1.values().length];
            try {
                iArr[EnumC2622y1.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2622y1.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f11789a = iArr;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/a2;)V"}, k = 3, mv = {2, 0, 0})
    public static final class b extends u implements l<a2, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r5 f11790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f11791c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f11792d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(r5 r5Var, m mVar, boolean z11) {
            super(1);
            this.f11790b = r5Var;
            this.f11791c = mVar;
            this.f11792d = z11;
        }

        public final void a(a2 a2Var) {
            a2Var.b("textFieldScrollable");
            a2Var.getProperties().b("scrollerPosition", this.f11790b);
            a2Var.getProperties().b("interactionSource", this.f11791c);
            a2Var.getProperties().b("enabled", Boolean.valueOf(this.f11792d));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(a2 a2Var) {
            a(a2Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: TextFieldScroll.kt */
    @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J<\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004H\u0096A¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00108VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00108\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0019"}, d2 = {"c3/l5$c", "Lp2/u2;", "Ln2/b2;", "scrollPriority", "Lkotlin/Function2;", "Lp2/f2;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "d", "(Ln2/b2;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "delta", "f", "(F)F", "", "b", "Lz3/t5;", "e", "()Z", "canScrollForward", "c", "canScrollBackward", "isScrollInProgress", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements InterfaceC2607u2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ InterfaceC2607u2 f11793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3928t5 canScrollForward;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3928t5 canScrollBackward;

        c(InterfaceC2607u2 interfaceC2607u2, final r5 r5Var) {
            this.f11793a = interfaceC2607u2;
            this.canScrollForward = C3837g5.e(new z30.a() { // from class: c3.m5
                @Override // z30.a
                public final Object invoke() {
                    return Boolean.valueOf(l5.c.j(r5Var));
                }
            });
            this.canScrollBackward = C3837g5.e(new z30.a() { // from class: c3.n5
                @Override // z30.a
                public final Object invoke() {
                    return Boolean.valueOf(l5.c.i(r5Var));
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean i(r5 r5Var) {
            return r5Var.h() > 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean j(r5 r5Var) {
            return r5Var.h() < r5Var.g();
        }

        @Override // kotlin.InterfaceC2607u2
        public boolean b() {
            return this.f11793a.b();
        }

        @Override // kotlin.InterfaceC2607u2
        public boolean c() {
            return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
        }

        @Override // kotlin.InterfaceC2607u2
        public Object d(b2 b2Var, p<? super InterfaceC2541f2, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation) {
            return this.f11793a.d(b2Var, pVar, continuation);
        }

        @Override // kotlin.InterfaceC2607u2
        public boolean e() {
            return ((Boolean) this.canScrollForward.getValue()).booleanValue();
        }

        @Override // kotlin.InterfaceC2607u2
        public float f(float delta) {
            return this.f11793a.f(delta);
        }
    }

    public static final o4.m d(o4.m mVar, r5 r5Var, TextFieldValue textFieldValue, e1 e1Var, z30.a<y5> aVar) {
        o4.m c7Var;
        EnumC2622y1 enumC2622y1J = r5Var.j();
        int i11 = r5Var.i(textFieldValue.getSelection());
        r5Var.m(textFieldValue.getSelection());
        TransformedText transformedTextC = a7.c(e1Var, textFieldValue.getText());
        int i12 = a.f11789a[enumC2622y1J.ordinal()];
        if (i12 == 1) {
            c7Var = new c7(r5Var, i11, transformedTextC, aVar);
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            c7Var = new x2(r5Var, i11, transformedTextC, aVar);
        }
        return f.b(mVar).x(c7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g e(e eVar, int i11, TransformedText transformedText, TextLayoutResult textLayoutResult, boolean z11, int i12) {
        g gVarA;
        if (textLayoutResult == null || (gVarA = textLayoutResult.e(transformedText.getOffsetMapping().b(i11))) == null) {
            gVarA = g.INSTANCE.a();
        }
        g gVar = gVarA;
        int iO0 = eVar.O0(k4.a());
        return g.d(gVar, z11 ? (i12 - gVar.getLeft()) - iO0 : gVar.getLeft(), 0.0f, z11 ? i12 - gVar.getLeft() : iO0 + gVar.getLeft(), 0.0f, 10, null);
    }

    public static final o4.m f(o4.m mVar, final r5 r5Var, final m mVar2, final boolean z11, final h2 h2Var) {
        return k.b(mVar, y1.b() ? new b(r5Var, mVar2, z11) : y1.a(), new q() { // from class: c3.j5
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return l5.g(r5Var, z11, h2Var, mVar2, (o4.m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m g(final r5 r5Var, boolean z11, h2 h2Var, m mVar, o4.m mVar2, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(-2137546592);
        if (C3804c0.m()) {
            C3804c0.q(-2137546592, i11, -1, "androidx.compose.foundation.text.textFieldScrollable.<anonymous> (TextFieldScroll.kt:76)");
        }
        boolean z12 = r5Var.j() == EnumC2622y1.Vertical || !(interfaceC3901q.Q(c1.n()) == l6.u.Rtl);
        boolean zX = interfaceC3901q.X(r5Var);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new l() { // from class: c3.k5
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Float.valueOf(l5.h(r5Var, ((Float) obj).floatValue()));
                }
            };
            interfaceC3901q.w(objE);
        }
        InterfaceC2607u2 interfaceC2607u2C = C2615w2.c((l) objE, interfaceC3901q, 0);
        boolean zX2 = interfaceC3901q.X(interfaceC2607u2C) | interfaceC3901q.X(r5Var);
        Object objE2 = interfaceC3901q.E();
        if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new c(interfaceC2607u2C, r5Var);
            interfaceC3901q.w(objE2);
        }
        o4.m mVarL = C2571l2.l(o4.m.INSTANCE, (c) objE2, r5Var.j(), h2Var, z11 && r5Var.g() != 0.0f, z12, null, mVar, null, 160, null);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float h(r5 r5Var, float f11) {
        float fH = r5Var.h() + f11;
        if (fH > r5Var.g()) {
            f11 = r5Var.g() - r5Var.h();
        } else if (fH < 0.0f) {
            f11 = -r5Var.h();
        }
        r5Var.l(r5Var.h() + f11);
        return f11;
    }
}
