package kotlin;

import androidx.compose.ui.platform.c1;
import androidx.compose.ui.platform.o3;
import c6.TextFieldValue;
import c6.i0;
import com.adyen.threeds2.R;
import f70.o0;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import m3.z;
import o4.k;
import q30.b;
import u4.g;
import v4.SolidColor;
import v4.j1;
import x4.c;
import x5.TextLayoutResult;
import x5.e;
import x5.z3;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: TextFieldCursor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a;\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lo4/m;", "Lc3/n3;", "state", "Lc6/t0;", "value", "Lc6/i0;", "offsetMapping", "Lv4/j1;", "cursorBrush", "", "enabled", "c", "(Lo4/m;Lc3/n3;Lc6/t0;Lc6/i0;Lv4/j1;Z)Lo4/m;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j4 {

    /* JADX INFO: compiled from: TextFieldCursor.kt */
    @f(c = "androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1$1", f = "TextFieldCursor.kt", l = {R.styleable.AppCompatTheme_controlBackground}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z f11764b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z zVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f11764b = zVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f11764b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f11763a;
            if (i11 == 0) {
                v.b(obj);
                z zVar = this.f11764b;
                this.f11763a = 1;
                if (zVar.f(this) == objF) {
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

    public static final o4.m c(o4.m mVar, final n3 n3Var, final TextFieldValue textFieldValue, final i0 i0Var, final j1 j1Var, boolean z11) {
        return z11 ? k.c(mVar, null, new q() { // from class: c3.h4
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return j4.d(j1Var, n3Var, textFieldValue, i0Var, (o4.m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null) : mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.m d(final j1 j1Var, final n3 n3Var, final TextFieldValue textFieldValue, final i0 i0Var, o4.m mVar, InterfaceC3901q interfaceC3901q, int i11) {
        o4.m mVarD;
        interfaceC3901q.Y(-84507373);
        if (C3804c0.m()) {
            C3804c0.q(-84507373, i11, -1, "androidx.compose.foundation.text.cursor.<anonymous> (TextFieldCursor.kt:46)");
        }
        boolean zBooleanValue = ((Boolean) interfaceC3901q.Q(c1.g())).booleanValue();
        boolean zB = interfaceC3901q.b(zBooleanValue);
        Object objE = interfaceC3901q.E();
        if (zB || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z(zBooleanValue);
            interfaceC3901q.w(objE);
        }
        final z zVar = (z) objE;
        boolean z11 = ((j1Var instanceof SolidColor) && ((SolidColor) j1Var).getValue() == 16) ? false : true;
        if (((o3) interfaceC3901q.Q(c1.v())).b() && n3Var.h() && z3.h(textFieldValue.getSelection()) && z11) {
            interfaceC3901q.Y(-707487962);
            e text = textFieldValue.getText();
            z3 z3VarB = z3.b(textFieldValue.getSelection());
            boolean zG = interfaceC3901q.G(zVar);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new a(zVar, null);
                interfaceC3901q.w(objE2);
            }
            C3833g1.e(text, z3VarB, (p) objE2, interfaceC3901q, 0);
            boolean zG2 = interfaceC3901q.G(zVar) | interfaceC3901q.G(i0Var) | interfaceC3901q.X(textFieldValue) | interfaceC3901q.G(n3Var) | interfaceC3901q.X(j1Var);
            Object objE3 = interfaceC3901q.E();
            if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                Object obj = new l() { // from class: c3.i4
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return j4.e(zVar, i0Var, textFieldValue, n3Var, j1Var, (c) obj2);
                    }
                };
                interfaceC3901q.w(obj);
                objE3 = obj;
            }
            mVarD = s4.k.d(mVar, (l) objE3);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(-705473241);
            interfaceC3901q.R();
            mVarD = o4.m.INSTANCE;
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(z zVar, i0 i0Var, TextFieldValue textFieldValue, n3 n3Var, j1 j1Var, c cVar) {
        g gVar;
        TextLayoutResult value;
        cVar.q2();
        float fD = zVar.d();
        if (fD != 0.0f) {
            int iB = i0Var.b(z3.n(textFieldValue.getSelection()));
            y5 y5VarN = n3Var.n();
            if (y5VarN == null || (value = y5VarN.getValue()) == null || (gVar = value.e(iB)) == null) {
                gVar = new g(0.0f, 0.0f, 0.0f, 0.0f);
            }
            float fE = f40.k.e((float) Math.floor(cVar.O1(k4.a())), 1.0f);
            float f11 = fE / 2;
            float fE2 = f40.k.e(f40.k.i(gVar.getLeft() + f11, Float.intBitsToFloat((int) (cVar.a() >> 32)) - f11), f11);
            float fFloor = ((int) fE) % 2 == 1 ? ((float) Math.floor(fE2)) + 0.5f : (float) Math.rint(fE2);
            x4.f.Z1(cVar, j1Var, u4.e.e((((long) Float.floatToRawIntBits(gVar.getTop())) & 4294967295L) | (((long) Float.floatToRawIntBits(fFloor)) << 32)), u4.e.e((((long) Float.floatToRawIntBits(gVar.getBottom())) & 4294967295L) | (((long) Float.floatToRawIntBits(fFloor)) << 32)), fE, 0, null, fD, null, 0, 432, null);
        }
        return j0.f45804a;
    }
}
