package k4;

import com.adyen.threeds2.R;
import java.util.Arrays;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: RememberSaveable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001ac\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001aU\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0013\u001a\u00020\u0012*\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"", "T", "", "inputs", "Lk4/v;", "saver", "", "key", "Lkotlin/Function0;", "init", "d", "([Ljava/lang/Object;Lk4/v;Ljava/lang/String;Lz30/a;Lz3/q;II)Ljava/lang/Object;", "f", "([Ljava/lang/Object;Lz30/a;Lz3/q;I)Ljava/lang/Object;", "e", "([Ljava/lang/Object;Lk4/v;Lz30/a;Lz3/q;I)Ljava/lang/Object;", "Lk4/p;", "value", "Ll30/j0;", "h", "(Lk4/p;Ljava/lang/Object;)V", "c", "(Ljava/lang/Object;)Ljava/lang/String;", "", "a", "I", "MaxSupportedRadix", "runtime-saveable"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f43057a = 36;

    public static final String c(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    @l30.e
    public static final <T> T d(Object[] objArr, v<T, ? extends Object> vVar, String str, z30.a<? extends T> aVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        Object[] objArr2;
        final T t11;
        Object objF;
        if ((i12 & 2) != 0) {
            vVar = y.f();
        }
        final v<T, ? extends Object> vVar2 = vVar;
        int i13 = i12 & 4;
        T tInvoke = null;
        if (i13 != 0) {
            str = null;
        }
        if (C3804c0.m()) {
            C3804c0.q(441892779, i11, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:79)");
        }
        long jB = C3873m.b(interfaceC3901q, 0);
        if (str == null || str.length() == 0) {
            str = Long.toString(jB, x60.a.a(f43057a));
            kotlin.jvm.internal.s.h(str, "toString(...)");
        }
        final String str2 = str;
        kotlin.jvm.internal.s.g(vVar2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        final p pVar = (p) interfaceC3901q.Q(s.g());
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            if (pVar != null && (objF = pVar.f(str2)) != null) {
                tInvoke = vVar2.a(objF);
            }
            if (tInvoke == null) {
                tInvoke = aVar.invoke();
            }
            objArr2 = objArr;
            Object fVar = new f(vVar2, pVar, str2, tInvoke, objArr2);
            interfaceC3901q.w(fVar);
            objE = fVar;
        } else {
            objArr2 = objArr;
        }
        final f fVar2 = (f) objE;
        Object objE2 = fVar2.e(objArr2);
        if (objE2 == null) {
            objE2 = aVar.invoke();
        }
        boolean zG = interfaceC3901q.G(fVar2) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.G(vVar2)) || (i11 & 48) == 32) | interfaceC3901q.G(pVar) | interfaceC3901q.X(str2) | interfaceC3901q.G(objE2) | interfaceC3901q.G(objArr2);
        Object objE3 = interfaceC3901q.E();
        if (zG || objE3 == companion.a()) {
            final Object[] objArr3 = objArr2;
            t11 = (T) objE2;
            Object obj = new z30.a() { // from class: k4.c
                @Override // z30.a
                public final Object invoke() {
                    return d.g(fVar2, vVar2, pVar, str2, t11, objArr3);
                }
            };
            interfaceC3901q.w(obj);
            objE3 = obj;
        } else {
            t11 = (T) objE2;
        }
        C3833g1.h((z30.a) objE3, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return t11;
    }

    public static final <T> T e(Object[] objArr, v<T, ? extends Object> vVar, z30.a<? extends T> aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(674689872, i11, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:180)");
        }
        T t11 = (T) d(Arrays.copyOf(objArr, objArr.length), vVar, null, aVar, interfaceC3901q, (i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 384 | ((i11 << 3) & 7168), 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return t11;
    }

    public static final <T> T f(Object[] objArr, z30.a<? extends T> aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1564532345, i11, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:135)");
        }
        T t11 = (T) d(Arrays.copyOf(objArr, objArr.length), y.f(), null, aVar, interfaceC3901q, ((i11 << 6) & 7168) | 384, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return t11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(f fVar, v vVar, p pVar, String str, Object obj, Object[] objArr) {
        fVar.g(vVar, pVar, str, obj, objArr);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(p pVar, Object obj) {
        String strC;
        if (obj == null || pVar.a(obj)) {
            return;
        }
        if (obj instanceof l4.q) {
            l4.q qVar = (l4.q) obj;
            if (qVar.f() == C3837g5.k() || qVar.f() == C3837g5.r() || qVar.f() == C3837g5.o()) {
                strC = "MutableState containing " + qVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
            } else {
                strC = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
            }
        } else {
            strC = c(obj);
        }
        throw new IllegalArgumentException(strC);
    }
}
