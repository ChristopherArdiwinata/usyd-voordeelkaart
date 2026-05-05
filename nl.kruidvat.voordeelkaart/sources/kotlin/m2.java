package kotlin;

import android.view.KeyEvent;
import androidx.compose.runtime.snapshots.g;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.c1;
import androidx.compose.ui.platform.o3;
import androidx.compose.ui.platform.x2;
import c6.ImeOptions;
import c6.TextFieldValue;
import c6.b1;
import c6.e1;
import c6.i0;
import c6.v0;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f70.k;
import f70.o0;
import f70.p0;
import f70.q0;
import h5.h0;
import h5.t0;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C2374b;
import kotlin.C2517a3;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import kotlin.m2;
import l30.j0;
import l30.v;
import l30.y;
import l30.z;
import m3.k1;
import n5.g;
import o3.SelectionHandleInfo;
import o3.g2;
import o3.g3;
import o3.t2;
import o3.v1;
import o3.z0;
import o4.m;
import t2.x3;
import t4.d0;
import t4.k0;
import u4.e;
import u5.w;
import v4.j1;
import x5.TextLayoutResult;
import x5.TextStyle;
import x5.z3;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: CoreTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aã\u0001\u0010 \u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00112\b\b\u0002\u0010\u001b\u001a\u00020\u00112\u001a\b\u0002\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u001c\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0001¢\u0006\u0004\b \u0010!\u001a-\u0010%\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cH\u0003¢\u0006\u0004\b%\u0010&\u001a#\u0010)\u001a\u00020\u0005*\u00020\u00052\u0006\u0010(\u001a\u00020'2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b)\u0010*\u001a'\u0010.\u001a\u00020\u00032\u0006\u0010(\u001a\u00020'2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0011H\u0000¢\u0006\u0004\b.\u0010/\u001a7\u00104\u001a\u00020\u00032\u0006\u00101\u001a\u0002002\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105\u001a\u0017\u00106\u001a\u00020\u00032\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b6\u00107\u001a4\u0010<\u001a\u00020\u0003*\u0002082\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\u000b2\u0006\u00103\u001a\u000202H\u0080@¢\u0006\u0004\b<\u0010=\u001a\u001f\u0010?\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\"2\u0006\u0010>\u001a\u00020\u0011H\u0003¢\u0006\u0004\b?\u0010@\u001a\u0017\u0010A\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\bA\u0010B\u001a'\u0010C\u001a\u00020\u00032\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\bC\u0010D\u001a#\u0010H\u001a\u00020\u0005*\u00020\u00052\u0006\u0010E\u001a\u00020\"2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010I¨\u0006K²\u0006\f\u0010J\u001a\u00020\u00118\nX\u008a\u0084\u0002"}, d2 = {"Lc6/t0;", "value", "Lkotlin/Function1;", "Ll30/j0;", "onValueChange", "Lo4/m;", "modifier", "Lx5/b4;", "textStyle", "Lc6/e1;", "visualTransformation", "Lx5/s3;", "onTextLayout", "Lr2/m;", "interactionSource", "Lv4/j1;", "cursorBrush", "", "softWrap", "", "maxLines", "minLines", "Lc6/u;", "imeOptions", "Lc3/h3;", "keyboardActions", "enabled", "readOnly", "Lkotlin/Function0;", "decorationBox", "Lc3/r5;", "textScrollerPosition", "y", "(Lc6/t0;Lz30/l;Lo4/m;Lx5/b4;Lc6/e1;Lz30/l;Lr2/m;Lv4/j1;ZIILc6/u;Lc3/h3;ZZLz30/q;Lc3/r5;Lz3/q;III)V", "Lo3/g2;", "manager", "content", "U", "(Lo4/m;Lo3/g2;Lz30/p;Lz3/q;I)V", "Lc3/n3;", "state", "j0", "(Lo4/m;Lc3/n3;Lo3/g2;)Lo4/m;", "Lt4/d0;", "focusRequester", "allowKeyboard", "l0", "(Lc3/n3;Lt4/d0;Z)V", "Lc6/v0;", "textInputService", "Lc6/i0;", "offsetMapping", "k0", "(Lc6/v0;Lc3/n3;Lc6/t0;Lc6/u;Lc6/i0;)V", "h0", "(Lc3/n3;)V", "Lz2/a;", "Lc3/e4;", "textDelegate", "textLayoutResult", "g0", "(Lz2/a;Lc6/t0;Lc3/e4;Lx5/s3;Lc6/i0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "show", "W", "(Lo3/g2;ZLz3/q;I)V", "Y", "(Lo3/g2;Lz3/q;I)V", "i0", "(Lc3/n3;Lc6/t0;Lc6/i0;)V", "textFieldSelectionManager", "Lf70/o0;", "coroutineScope", "f0", "(Lo4/m;Lo3/g2;Lf70/o0;)Lo4/m;", "writeable", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m2 {

    /* JADX INFO: compiled from: CoreTextField.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5$1", f = "CoreTextField.kt", l = {367}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3 f11810b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Boolean> f11811c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v0 f11812d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g2 f11813e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ImeOptions f11814f;

        /* JADX INFO: renamed from: c3.m2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CoreTextField.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0185a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n3 f11815a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ v0 f11816b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g2 f11817c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ ImeOptions f11818d;

            C0185a(n3 n3Var, v0 v0Var, g2 g2Var, ImeOptions imeOptions) {
                this.f11815a = n3Var;
                this.f11816b = v0Var;
                this.f11817c = g2Var;
                this.f11818d = imeOptions;
            }

            public final Object c(boolean z11, Continuation<? super j0> continuation) {
                if (z11 && this.f11815a.h()) {
                    m2.k0(this.f11816b, this.f11815a, this.f11817c.p0(), this.f11818d, this.f11817c.getOffsetMapping());
                } else {
                    m2.h0(this.f11815a);
                }
                return j0.f45804a;
            }

            @Override // i70.h
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return c(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(n3 n3Var, InterfaceC3928t5<Boolean> interfaceC3928t5, v0 v0Var, g2 g2Var, ImeOptions imeOptions, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f11810b = n3Var;
            this.f11811c = interfaceC3928t5;
            this.f11812d = v0Var;
            this.f11813e = g2Var;
            this.f11814f = imeOptions;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean l(InterfaceC3928t5 interfaceC3928t5) {
            return m2.E(interfaceC3928t5);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f11810b, this.f11811c, this.f11812d, this.f11813e, this.f11814f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f11809a;
            try {
                if (i11 == 0) {
                    v.b(obj);
                    final InterfaceC3928t5<Boolean> interfaceC3928t5 = this.f11811c;
                    i70.g gVarQ = C3837g5.q(new z30.a() { // from class: c3.l2
                        @Override // z30.a
                        public final Object invoke() {
                            return Boolean.valueOf(m2.a.l(interfaceC3928t5));
                        }
                    });
                    C0185a c0185a = new C0185a(this.f11810b, this.f11812d, this.f11813e, this.f11814f);
                    this.f11809a = 1;
                    if (gVarQ.collect(c0185a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                m2.h0(this.f11810b);
                return j0.f45804a;
            } catch (Throwable th2) {
                m2.h0(this.f11810b);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: CoreTextField.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000f\u001a\u00020\r*\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"c3/m2$b", "Ll5/v0;", "Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;", "Ll5/w;", "Ll5/v;", "", OTUXParamsKeys.OT_UX_HEIGHT, "d", "(Ll5/w;Ljava/util/List;I)I", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3 f11819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<TextLayoutResult, j0> f11820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextFieldValue f11821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i0 f11822d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l6.e f11823e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f11824f;

        /* JADX WARN: Multi-variable type inference failed */
        b(n3 n3Var, l<? super TextLayoutResult, j0> lVar, TextFieldValue textFieldValue, i0 i0Var, l6.e eVar, int i11) {
            this.f11819a = n3Var;
            this.f11820b = lVar;
            this.f11821c = textFieldValue;
            this.f11822d = i0Var;
            this.f11823e = eVar;
            this.f11824f = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(AbstractC2444s1.a aVar) {
            return j0.f45804a;
        }

        @Override // kotlin.InterfaceC2455v0
        public int d(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
            this.f11819a.getTextDelegate().m(interfaceC2457w.getLayoutDirection());
            return this.f11819a.getTextDelegate().c();
        }

        @Override // kotlin.InterfaceC2455v0
        public InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            n3 n3Var = this.f11819a;
            androidx.compose.runtime.snapshots.g gVarD = companion.d();
            l<Object, j0> lVarG = gVarD != null ? gVarD.g() : null;
            androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
            try {
                y5 y5VarN = n3Var.n();
                TextLayoutResult value = y5VarN != null ? y5VarN.getValue() : null;
                y<Integer, Integer, TextLayoutResult> yVarF = n4.INSTANCE.f(this.f11819a.getTextDelegate(), j11, interfaceC2461x0.getLayoutDirection(), value);
                int iIntValue = yVarF.a().intValue();
                int iIntValue2 = yVarF.b().intValue();
                TextLayoutResult textLayoutResultC = yVarF.c();
                if (!s.e(value, textLayoutResultC)) {
                    this.f11819a.Q(new y5(textLayoutResultC, null, y5VarN != null ? y5VarN.getDecorationBoxCoordinates() : null, 2, null));
                    this.f11820b.invoke(textLayoutResultC);
                    m2.i0(this.f11819a, this.f11821c, this.f11822d);
                }
                this.f11819a.R(this.f11823e.I1(this.f11824f == 1 ? f4.a(textLayoutResultC.m(0)) : 0));
                return interfaceC2461x0.R0(iIntValue, iIntValue2, r0.l(z.a(C2374b.a(), Integer.valueOf(Math.round(textLayoutResultC.getFirstBaseline()))), z.a(C2374b.b(), Integer.valueOf(Math.round(textLayoutResultC.getLastBaseline())))), new l() { // from class: c3.n2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return m2.b.c((AbstractC2444s1.a) obj);
                    }
                });
            } finally {
                companion.l(gVarD, gVarE, lVarG);
            }
        }
    }

    /* JADX INFO: compiled from: CoreTextField.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1", f = "CoreTextField.kt", l = {350}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z2.a f11826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextFieldValue f11827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n3 f11828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ y5 f11829e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ i0 f11830f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(z2.a aVar, TextFieldValue textFieldValue, n3 n3Var, y5 y5Var, i0 i0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f11826b = aVar;
            this.f11827c = textFieldValue;
            this.f11828d = n3Var;
            this.f11829e = y5Var;
            this.f11830f = i0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f11826b, this.f11827c, this.f11828d, this.f11829e, this.f11830f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f11825a;
            if (i11 == 0) {
                v.b(obj);
                z2.a aVar = this.f11826b;
                TextFieldValue textFieldValue = this.f11827c;
                e4 textDelegate = this.f11828d.getTextDelegate();
                TextLayoutResult value = this.f11829e.getValue();
                i0 i0Var = this.f11830f;
                this.f11825a = 1;
                if (m2.g0(aVar, textFieldValue, textDelegate, value, i0Var, this) == objF) {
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

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"c3/m2$d", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g2 f11831a;

        public d(g2 g2Var) {
            this.f11831a = g2Var;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f11831a.r0();
        }
    }

    /* JADX INFO: compiled from: CoreTextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g2 f11832a;

        f(g2 g2Var) {
            this.f11832a = g2Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            Object objI = z0.i(h0Var, this.f11832a.getMouseSelectionObserver(), this.f11832a.getTouchSelectionObserver(), continuation);
            return objI == q30.b.f() ? objI : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CoreTextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements o3.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f11833a;

        g(long j11) {
            this.f11833a = j11;
        }

        @Override // o3.v
        public final long a() {
            return this.f11833a;
        }
    }

    /* JADX INFO: compiled from: CoreTextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g4 f11834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f11835b;

        /* JADX INFO: compiled from: CoreTextField.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1", f = "CoreTextField.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f11836a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f11837b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ h0 f11838c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ g4 f11839d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ g2 f11840e;

            /* JADX INFO: renamed from: c3.m2$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CoreTextField.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$1", f = "CoreTextField.kt", l = {1114}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0186a extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f11841a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ h0 f11842b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ g4 f11843c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0186a(h0 h0Var, g4 g4Var, Continuation<? super C0186a> continuation) {
                    super(2, continuation);
                    this.f11842b = h0Var;
                    this.f11843c = g4Var;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new C0186a(this.f11842b, this.f11843c, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0186a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f11841a;
                    if (i11 == 0) {
                        v.b(obj);
                        h0 h0Var = this.f11842b;
                        g4 g4Var = this.f11843c;
                        this.f11841a = 1;
                        if (v3.g(h0Var, g4Var, this) == objF) {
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

            /* JADX INFO: compiled from: CoreTextField.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1$1$2", f = "CoreTextField.kt", l = {1117}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f11844a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ h0 f11845b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ g2 f11846c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(h0 h0Var, g2 g2Var, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f11845b = h0Var;
                    this.f11846c = g2Var;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final j0 l(g2 g2Var, u4.e eVar) {
                    g2Var.V0();
                    return j0.f45804a;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f11845b, this.f11846c, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f11844a;
                    if (i11 == 0) {
                        v.b(obj);
                        h0 h0Var = this.f11845b;
                        final g2 g2Var = this.f11846c;
                        l lVar = new l() { // from class: c3.o2
                            @Override // z30.l
                            public final Object invoke(Object obj2) {
                                return m2.h.a.b.l(g2Var, (e) obj2);
                            }
                        };
                        this.f11844a = 1;
                        if (C2517a3.k(h0Var, null, null, null, lVar, this, 7, null) == objF) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h0 h0Var, g4 g4Var, g2 g2Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f11838c = h0Var;
                this.f11839d = g4Var;
                this.f11840e = g2Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f11838c, this.f11839d, this.f11840e, continuation);
                aVar.f11837b = obj;
                return aVar;
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f11836a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                o0 o0Var = (o0) this.f11837b;
                q0 q0Var = q0.UNDISPATCHED;
                k.d(o0Var, null, q0Var, new C0186a(this.f11838c, this.f11839d, null), 1, null);
                k.d(o0Var, null, q0Var, new b(this.f11838c, this.f11840e, null), 1, null);
                return j0.f45804a;
            }
        }

        h(g4 g4Var, g2 g2Var) {
            this.f11834a = g4Var;
            this.f11835b = g2Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            Object objF = p0.f(new a(h0Var, this.f11834a, this.f11835b, null), continuation);
            return objF == q30.b.f() ? objF : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CoreTextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements l<f5.b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n3 f11847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2 f11848b;

        i(n3 n3Var, g2 g2Var) {
            this.f11847a = n3Var;
            this.f11848b = g2Var;
        }

        public final Boolean a(KeyEvent keyEvent) {
            boolean z11;
            if (this.f11847a.g() == t2.Selection && b3.a(keyEvent)) {
                z11 = true;
                g2.L(this.f11848b, null, 1, null);
            } else {
                z11 = false;
            }
            return Boolean.valueOf(z11);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Boolean invoke(f5.b bVar) {
            return a(bVar.getNativeKeyEvent());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(g2 g2Var, x5.e eVar) {
        g2Var.x0(eVar);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x5.e B(g2 g2Var) {
        return g2.F(g2Var, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x5.e C(g2 g2Var) {
        return g2Var.J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(n3 n3Var, boolean z11, boolean z12, v0 v0Var, TextFieldValue textFieldValue, ImeOptions imeOptions, i0 i0Var, g2 g2Var, o0 o0Var, z2.a aVar, k0 k0Var) {
        y5 y5VarN;
        if (n3Var.h() == k0Var.a()) {
            return j0.f45804a;
        }
        n3Var.L(k0Var.a());
        if (n3Var.h() && z11 && !z12) {
            k0(v0Var, n3Var, textFieldValue, imeOptions, i0Var);
        } else {
            h0(n3Var);
        }
        if (k0Var.a() && (y5VarN = n3Var.n()) != null) {
            k.d(o0Var, null, null, new c(aVar, textFieldValue, n3Var, y5VarN, i0Var, null), 3, null);
        }
        if (!k0Var.a()) {
            g2.L(g2Var, null, 1, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(n3 n3Var, boolean z11) {
        n3Var.M(z11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(n3 n3Var, d0 d0Var, boolean z11, boolean z12, g2 g2Var, i0 i0Var, u4.e eVar) {
        l0(n3Var, d0Var, !z11);
        if (n3Var.h() && z12) {
            if (n3Var.g() != t2.Selection) {
                y5 y5VarN = n3Var.n();
                if (y5VarN != null) {
                    n4.INSTANCE.n(eVar.getPackedValue(), y5VarN, n3Var.getProcessor(), i0Var, n3Var.r());
                    if (n3Var.getTextDelegate().getText().length() > 0) {
                        n3Var.K(t2.Cursor);
                    }
                }
            } else {
                g2Var.K(eVar);
            }
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(n3 n3Var, TextFieldValue textFieldValue, i0 i0Var, x4.f fVar) {
        y5 y5VarN = n3Var.n();
        if (y5VarN != null) {
            n4.INSTANCE.d(fVar.getDrawContext().e(), textFieldValue, n3Var.u(), n3Var.f(), i0Var, y5VarN.getValue(), n3Var.getHighlightPaint(), n3Var.getSelectionBackgroundColor());
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(n3 n3Var, boolean z11, o3 o3Var, g2 g2Var, TextFieldValue textFieldValue, i0 i0Var, InterfaceC2371a0 interfaceC2371a0) {
        b1 inputSession;
        n3Var.P(interfaceC2371a0);
        y5 y5VarN = n3Var.n();
        if (y5VarN != null) {
            y5VarN.i(interfaceC2371a0);
        }
        if (z11) {
            if (n3Var.g() == t2.Selection) {
                if (n3Var.w() && o3Var.b()) {
                    g2Var.V0();
                } else {
                    g2Var.r0();
                }
                n3Var.W(g3.y(g2Var, true));
                n3Var.V(g3.y(g2Var, false));
                n3Var.T(z3.h(textFieldValue.getSelection()));
            } else if (n3Var.g() == t2.Cursor) {
                n3Var.T(g3.y(g2Var, true));
            }
            i0(n3Var, textFieldValue, i0Var);
            y5 y5VarN2 = n3Var.n();
            if (y5VarN2 != null && (inputSession = n3Var.getInputSession()) != null && n3Var.h()) {
                n4.INSTANCE.o(inputSession, textFieldValue, i0Var, y5VarN2);
            }
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 J(g2 g2Var, C3812d1 c3812d1) {
        return new d(g2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 K(n3 n3Var, v0 v0Var, TextFieldValue textFieldValue, ImeOptions imeOptions, C3812d1 c3812d1) {
        if (n3Var.h()) {
            n3Var.N(n4.INSTANCE.l(v0Var, textFieldValue, n3Var.getProcessor(), imeOptions, n3Var.r(), n3Var.p()));
        }
        return new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(boolean z11, k1 k1Var) {
        if (z11) {
            k1Var.k();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(n3 n3Var, j1 j1Var, x4.c cVar) {
        cVar.q2();
        if (n3Var.e() || n3Var.k()) {
            x4.f.q0(cVar, j1Var, 0L, 0L, 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowNoTitle, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 N(n3 n3Var, InterfaceC2371a0 interfaceC2371a0) {
        y5 y5VarN = n3Var.n();
        if (y5VarN != null) {
            y5VarN.h(interfaceC2371a0);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O(q qVar, final n3 n3Var, final TextStyle textStyle, final int i11, final int i12, final r5 r5Var, final TextFieldValue textFieldValue, final e1 e1Var, final o4.m mVar, final o4.m mVar2, final o4.m mVar3, final o4.m mVar4, final z2.a aVar, final g2 g2Var, final boolean z11, final boolean z12, final l lVar, final i0 i0Var, final l6.e eVar, InterfaceC3901q interfaceC3901q, int i13) {
        if (interfaceC3901q.q((i13 & 3) != 2, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-814563849, i13, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous> (CoreTextField.kt:588)");
            }
            qVar.invoke(h4.m.e(-44346382, true, new p() { // from class: c3.y1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m2.P(n3Var, textStyle, i11, i12, r5Var, textFieldValue, e1Var, mVar, mVar2, mVar3, mVar4, aVar, g2Var, z11, z12, lVar, i0Var, eVar, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P(final n3 n3Var, TextStyle textStyle, int i11, final int i12, r5 r5Var, final TextFieldValue textFieldValue, e1 e1Var, o4.m mVar, o4.m mVar2, o4.m mVar3, o4.m mVar4, z2.a aVar, final g2 g2Var, final boolean z11, final boolean z12, final l lVar, final i0 i0Var, final l6.e eVar, InterfaceC3901q interfaceC3901q, int i13) {
        if (interfaceC3901q.q((i13 & 3) != 2, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-44346382, i13, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous>.<anonymous> (CoreTextField.kt:591)");
            }
            o4.m mVarB = v2.b(x3.k(o4.m.INSTANCE, n3Var.o(), 0.0f, 2, null), textStyle, i11, i12);
            boolean zG = interfaceC3901q.G(n3Var);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: c3.d2
                    @Override // z30.a
                    public final Object invoke() {
                        return m2.Q(n3Var);
                    }
                };
                interfaceC3901q.w(objE);
            }
            v1.b(z2.e.b(w5.d(o5.b(mVarB, r5Var, textFieldValue, e1Var, (z30.a) objE).x(mVar).x(mVar2), textStyle).x(mVar3).x(mVar4), aVar), h4.m.e(1412697320, true, new p() { // from class: c3.e2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m2.R(g2Var, n3Var, z11, z12, lVar, textFieldValue, i0Var, eVar, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 48, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y5 Q(n3 n3Var) {
        return n3Var.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 R(o3.g2 r14, kotlin.n3 r15, boolean r16, boolean r17, z30.l r18, c6.TextFieldValue r19, c6.i0 r20, l6.e r21, int r22, kotlin.InterfaceC3901q r23, int r24) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.m2.R(o3.g2, c3.n3, boolean, boolean, z30.l, c6.t0, c6.i0, l6.e, int, z3.q, int):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 S(TextFieldValue textFieldValue, l lVar, o4.m mVar, TextStyle textStyle, e1 e1Var, l lVar2, r2.m mVar2, j1 j1Var, boolean z11, int i11, int i12, ImeOptions imeOptions, h3 h3Var, boolean z12, boolean z13, q qVar, r5 r5Var, int i13, int i14, int i15, InterfaceC3901q interfaceC3901q, int i16) {
        y(textFieldValue, lVar, mVar, textStyle, e1Var, lVar2, mVar2, j1Var, z11, i11, i12, imeOptions, h3Var, z12, z13, qVar, r5Var, interfaceC3901q, C3905q3.a(i13 | 1), C3905q3.a(i14), i15);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r5 T(EnumC2622y1 enumC2622y1) {
        return new r5(enumC2622y1, 0.0f, 2, null);
    }

    private static final void U(final o4.m mVar, final g2 g2Var, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2036174316);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(g2Var) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2036174316, i12, -1, "androidx.compose.foundation.text.CoreTextFieldRootBox (CoreTextField.kt:701)");
            }
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), true);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.y yVar = t2.y.f70889a;
            m1.b(g2Var, pVar, interfaceC3901qJ, (i12 >> 3) & R.styleable.AppCompatTheme_windowNoTitle);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: c3.n1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m2.V(mVar, g2Var, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V(o4.m mVar, g2 g2Var, p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        U(mVar, g2Var, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    private static final void W(final g2 g2Var, final boolean z11, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        y5 y5VarN;
        TextLayoutResult value;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(626339208);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(g2Var) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.b(z11) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(626339208, i12, -1, "androidx.compose.foundation.text.SelectionToolbarAndHandles (CoreTextField.kt:1054)");
            }
            if (z11) {
                interfaceC3901qJ.Y(1530097388);
                n3 state = g2Var.getState();
                TextLayoutResult textLayoutResult = null;
                if (state != null && (y5VarN = state.n()) != null && (value = y5VarN.getValue()) != null) {
                    n3 state2 = g2Var.getState();
                    if (!(state2 != null ? state2.getIsLayoutResultStale() : true)) {
                        textLayoutResult = value;
                    }
                }
                if (textLayoutResult == null) {
                    interfaceC3901qJ.Y(1530097387);
                } else {
                    interfaceC3901qJ.Y(1530097388);
                    if (z3.h(g2Var.p0().getSelection())) {
                        interfaceC3901qJ.Y(2062097806);
                    } else {
                        interfaceC3901qJ.Y(2109807302);
                        int iB = g2Var.getOffsetMapping().b(z3.n(g2Var.p0().getSelection()));
                        int iB2 = g2Var.getOffsetMapping().b(z3.i(g2Var.p0().getSelection()));
                        i6.i iVarC = textLayoutResult.c(iB);
                        i6.i iVarC2 = textLayoutResult.c(Math.max(iB2 - 1, 0));
                        n3 state3 = g2Var.getState();
                        if (state3 == null || !state3.y()) {
                            interfaceC3901qJ.Y(2062097806);
                        } else {
                            interfaceC3901qJ.Y(2110225306);
                            t2.h(true, iVarC, g2Var, interfaceC3901qJ, ((i12 << 6) & 896) | 6);
                        }
                        interfaceC3901qJ.R();
                        n3 state4 = g2Var.getState();
                        if (state4 == null || !state4.x()) {
                            interfaceC3901qJ.Y(2062097806);
                        } else {
                            interfaceC3901qJ.Y(2110574459);
                            t2.h(false, iVarC2, g2Var, interfaceC3901qJ, ((i12 << 6) & 896) | 6);
                        }
                        interfaceC3901qJ.R();
                    }
                    interfaceC3901qJ.R();
                    n3 state5 = g2Var.getState();
                    if (state5 != null) {
                        if (g2Var.t0()) {
                            state5.U(false);
                        }
                        if (state5.h()) {
                            if (state5.w()) {
                                g2Var.V0();
                            } else {
                                g2Var.r0();
                            }
                        }
                        j0 j0Var = j0.f45804a;
                    }
                }
                interfaceC3901qJ.R();
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(1989076778);
                interfaceC3901qJ.R();
                g2Var.r0();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: c3.h2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m2.X(g2Var, z11, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 X(g2 g2Var, boolean z11, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        W(g2Var, z11, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    public static final void Y(final g2 g2Var, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        x5.e eVarO0;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1436003720);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(g2Var) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1436003720, i12, -1, "androidx.compose.foundation.text.TextFieldCursorHandle (CoreTextField.kt:1101)");
            }
            n3 state = g2Var.getState();
            if (state == null || !state.v() || (eVarO0 = g2Var.o0()) == null || eVarO0.length() <= 0) {
                interfaceC3901qJ.Y(2132946858);
            } else {
                interfaceC3901qJ.Y(-2112351432);
                boolean zX = interfaceC3901qJ.X(g2Var);
                Object objE = interfaceC3901qJ.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = g2Var.H();
                    interfaceC3901qJ.w(objE);
                }
                g4 g4Var = (g4) objE;
                final long jV = g2Var.V((l6.e) interfaceC3901qJ.Q(c1.h()));
                boolean zE = interfaceC3901qJ.e(jV);
                Object objE2 = interfaceC3901qJ.E();
                if (zE || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new g(jV);
                    interfaceC3901qJ.w(objE2);
                }
                o3.v vVar = (o3.v) objE2;
                m.Companion companion = o4.m.INSTANCE;
                boolean zG = interfaceC3901qJ.G(g4Var) | interfaceC3901qJ.G(g2Var);
                Object objE3 = interfaceC3901qJ.E();
                if (zG || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new h(g4Var, g2Var);
                    interfaceC3901qJ.w(objE3);
                }
                o4.m mVarC = t0.c(companion, g4Var, (PointerInputEventHandler) objE3);
                boolean zE2 = interfaceC3901qJ.e(jV);
                Object objE4 = interfaceC3901qJ.E();
                if (zE2 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new l() { // from class: c3.f2
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return m2.Z(jV, (u5.i0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE4);
                }
                kotlin.h.h(vVar, w.d(mVarC, false, (l) objE4, 1, null), 0L, interfaceC3901qJ, 0, 4);
            }
            interfaceC3901qJ.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: c3.g2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return m2.a0(g2Var, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Z(long j11, u5.i0 i0Var) {
        i0Var.b(o3.e1.d(), new SelectionHandleInfo(s2.Cursor, j11, o3.c1.Middle, true, null));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 a0(g2 g2Var, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        Y(g2Var, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    private static final o4.m f0(o4.m mVar, g2 g2Var, o0 o0Var) {
        return n2.q0.isNewContextMenuEnabled ? g3.m(mVar, g2Var, o0Var) : mVar;
    }

    public static final Object g0(z2.a aVar, TextFieldValue textFieldValue, e4 e4Var, TextLayoutResult textLayoutResult, i0 i0Var, Continuation<? super j0> continuation) {
        int iB = i0Var.b(z3.k(textFieldValue.getSelection()));
        Object objA = aVar.a(iB < textLayoutResult.getLayoutInput().getText().length() ? textLayoutResult.d(iB) : iB != 0 ? textLayoutResult.d(iB - 1) : new u4.g(0.0f, 0.0f, 1.0f, (int) (o4.b(e4Var.getStyle(), e4Var.getDensity(), e4Var.getFontFamilyResolver(), null, 0, 24, null) & 4294967295L)), continuation);
        return objA == q30.b.f() ? objA : j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(n3 n3Var) {
        b1 inputSession = n3Var.getInputSession();
        if (inputSession != null) {
            n4.INSTANCE.i(inputSession, n3Var.getProcessor(), n3Var.r());
        }
        n3Var.N(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(n3 n3Var, TextFieldValue textFieldValue, i0 i0Var) {
        g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
        androidx.compose.runtime.snapshots.g gVarD = companion.d();
        l<Object, j0> lVarG = gVarD != null ? gVarD.g() : null;
        androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
        try {
            y5 y5VarN = n3Var.n();
            if (y5VarN == null) {
                return;
            }
            b1 inputSession = n3Var.getInputSession();
            if (inputSession == null) {
                return;
            }
            InterfaceC2371a0 interfaceC2371a0M = n3Var.m();
            if (interfaceC2371a0M == null) {
                return;
            }
            n4.INSTANCE.g(textFieldValue, n3Var.getTextDelegate(), y5VarN.getValue(), interfaceC2371a0M, inputSession, n3Var.h(), i0Var);
            j0 j0Var = j0.f45804a;
        } finally {
            companion.l(gVarD, gVarE, lVarG);
        }
    }

    private static final o4.m j0(o4.m mVar, n3 n3Var, g2 g2Var) {
        return f5.f.b(mVar, new i(n3Var, g2Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(v0 v0Var, n3 n3Var, TextFieldValue textFieldValue, ImeOptions imeOptions, i0 i0Var) {
        n3Var.N(n4.INSTANCE.k(v0Var, textFieldValue, n3Var.getProcessor(), imeOptions, n3Var.r(), n3Var.p()));
        i0(n3Var, textFieldValue, i0Var);
    }

    public static final void l0(n3 n3Var, d0 d0Var, boolean z11) {
        x2 keyboardController;
        if (!n3Var.h()) {
            d0.g(d0Var, 0, 1, null);
        } else {
            if (!z11 || (keyboardController = n3Var.getKeyboardController()) == null) {
                return;
            }
            keyboardController.show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x072e  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x07f0  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0816  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x08f3  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x090d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x090f  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0929  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x094b  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x094d  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0990  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x09b1  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x09f8  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0a63  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0ab4  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0ad8  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0afb  */
    /* JADX WARN: Removed duplicated region for block: B:504:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void y(final c6.TextFieldValue r49, final z30.l<? super c6.TextFieldValue, l30.j0> r50, o4.m r51, x5.TextStyle r52, c6.e1 r53, z30.l<? super x5.TextLayoutResult, l30.j0> r54, r2.m r55, v4.j1 r56, boolean r57, int r58, int r59, c6.ImeOptions r60, kotlin.h3 r61, boolean r62, boolean r63, z30.q<? super z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0>, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r64, kotlin.r5 r65, kotlin.InterfaceC3901q r66, final int r67, final int r68, final int r69) {
        /*
            Method dump skipped, instruction units count: 2835
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.m2.y(c6.t0, z30.l, o4.m, x5.b4, c6.e1, z30.l, r2.m, v4.j1, boolean, int, int, c6.u, c3.h3, boolean, boolean, z30.q, c3.r5, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(TextLayoutResult textLayoutResult) {
        return j0.f45804a;
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"c3/m2$e", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements InterfaceC3805c1 {
        @Override // kotlin.InterfaceC3805c1
        public void d() {
        }
    }
}
