package i2;

import com.adyen.threeds2.R;
import i2.q0;
import i2.q0.a;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;

/* JADX INFO: compiled from: InfiniteTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001ae\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0007*\u00020\u0006*\u00020\u00022\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aA\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e*\u00020\u00022\u0006\u0010\b\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "label", "Li2/q0;", "g", "(Ljava/lang/String;Lz3/q;II)Li2/q0;", "T", "Li2/s;", "V", "initialValue", "targetValue", "Li2/u2;", "typeConverter", "Li2/o0;", "animationSpec", "Lz3/t5;", "d", "(Li2/q0;Ljava/lang/Object;Ljava/lang/Object;Li2/u2;Li2/o0;Ljava/lang/String;Lz3/q;II)Lz3/t5;", "", "c", "(Li2/q0;FFLi2/o0;Ljava/lang/String;Lz3/q;II)Lz3/t5;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v0 {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"i2/v0$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q0 f36400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q0.a f36401b;

        public a(q0 q0Var, q0.a aVar) {
            this.f36400a = q0Var;
            this.f36401b = aVar;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f36400a.k(this.f36401b);
        }
    }

    public static final InterfaceC3928t5<Float> c(q0 q0Var, float f11, float f12, o0<Float> o0Var, String str, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (C3804c0.m()) {
            C3804c0.q(-644770905, i11, -1, "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:296)");
        }
        int i13 = i11 << 3;
        InterfaceC3928t5<Float> interfaceC3928t5D = d(q0Var, Float.valueOf(f11), Float.valueOf(f12), o3.L(kotlin.jvm.internal.l.f45120a), o0Var, str2, interfaceC3901q, (i11 & 1022) | (57344 & i13) | (i13 & 458752), 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5D;
    }

    public static final <T, V extends s> InterfaceC3928t5<T> d(q0 q0Var, T t11, T t12, u2<T, V> u2Var, o0<T> o0Var, String str, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        final q0 q0Var2;
        final Object obj;
        final Object obj2;
        final o0<T> o0Var2;
        if ((i12 & 16) != 0) {
            str = "ValueAnimation";
        }
        String str2 = str;
        if (C3804c0.m()) {
            C3804c0.q(-1062847727, i11, -1, "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:245)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            q0Var2 = q0Var;
            obj = t11;
            obj2 = t12;
            o0Var2 = o0Var;
            q0.a aVar = q0Var2.new a(obj, obj2, u2Var, o0Var2, str2);
            interfaceC3901q.w(aVar);
            objE = aVar;
        } else {
            q0Var2 = q0Var;
            obj = t11;
            obj2 = t12;
            o0Var2 = o0Var;
        }
        final q0.a aVar2 = (q0.a) objE;
        boolean z11 = true;
        boolean z12 = ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.G(obj)) || (i11 & 48) == 32) | ((((i11 & 896) ^ 384) > 256 && interfaceC3901q.G(obj2)) || (i11 & 384) == 256);
        if ((((57344 & i11) ^ 24576) <= 16384 || !interfaceC3901q.G(o0Var2)) && (i11 & 24576) != 16384) {
            z11 = false;
        }
        boolean z13 = z12 | z11;
        Object objE2 = interfaceC3901q.E();
        if (z13 || objE2 == companion.a()) {
            objE2 = new z30.a() { // from class: i2.t0
                @Override // z30.a
                public final Object invoke() {
                    return v0.e(obj, aVar2, obj2, o0Var2);
                }
            };
            interfaceC3901q.w(objE2);
        }
        C3833g1.h((z30.a) objE2, interfaceC3901q, 0);
        boolean zG = interfaceC3901q.G(q0Var2);
        Object objE3 = interfaceC3901q.E();
        if (zG || objE3 == companion.a()) {
            objE3 = new z30.l() { // from class: i2.u0
                @Override // z30.l
                public final Object invoke(Object obj3) {
                    return v0.f(q0Var2, aVar2, (C3812d1) obj3);
                }
            };
            interfaceC3901q.w(objE3);
        }
        C3833g1.c(aVar2, (z30.l) objE3, interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(Object obj, q0.a aVar, Object obj2, o0 o0Var) {
        if (!kotlin.jvm.internal.s.e(obj, aVar.b()) || !kotlin.jvm.internal.s.e(obj2, aVar.c())) {
            aVar.n(obj, obj2, o0Var);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 f(q0 q0Var, q0.a aVar, C3812d1 c3812d1) {
        q0Var.g(aVar);
        return new a(q0Var, aVar);
    }

    public static final q0 g(String str, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            str = "InfiniteTransition";
        }
        if (C3804c0.m()) {
            C3804c0.q(1013651573, i11, -1, "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:44)");
        }
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new q0(str);
            interfaceC3901q.w(objE);
        }
        q0 q0Var = (q0) objE;
        q0Var.l(interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return q0Var;
    }
}
