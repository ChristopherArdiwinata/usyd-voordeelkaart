package kotlin;

import com.adyen.threeds2.R;
import h4.q;
import h4.r;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: z3.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositionLocalMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\u000e\u001a\u00020\u00012\u0012\u0010\u000b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\n0\t2\u0006\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"T", "Lz3/e3;", "Lz3/j0;", "key", "", "a", "(Lz3/e3;Lz3/j0;)Z", "b", "(Lz3/e3;Lz3/j0;)Ljava/lang/Object;", "", "Lz3/m3;", "values", "parentScope", "previous", "c", "([Lz3/m3;Lz3/e3;Lz3/e3;)Lz3/e3;", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3895p0 {
    public static final <T> boolean a(InterfaceC3821e3 interfaceC3821e3, AbstractC3853j0<T> abstractC3853j0) {
        s.g(abstractC3853j0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        return interfaceC3821e3.containsKey(abstractC3853j0);
    }

    public static final <T> T b(InterfaceC3821e3 interfaceC3821e3, AbstractC3853j0<T> abstractC3853j0) {
        s.g(abstractC3853j0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        InterfaceC3795a6<T> interfaceC3795a6A = (InterfaceC3795a6<T>) interfaceC3821e3.get(abstractC3853j0);
        if (interfaceC3795a6A == null) {
            interfaceC3795a6A = abstractC3853j0.a();
        }
        return (T) interfaceC3795a6A.a(interfaceC3821e3);
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [z3.e3] */
    public static final InterfaceC3821e3 c(C3877m3<?>[] c3877m3Arr, InterfaceC3821e3 interfaceC3821e3, InterfaceC3821e3 interfaceC3821e32) {
        q.a aVarW = r.a().builder();
        for (C3877m3<?> c3877m3 : c3877m3Arr) {
            AbstractC3853j0<?> abstractC3853j0B = c3877m3.b();
            s.g(abstractC3853j0B, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            AbstractC3870l3 abstractC3870l3 = (AbstractC3870l3) abstractC3853j0B;
            if (c3877m3.getCanOverride() || !a(interfaceC3821e3, abstractC3870l3)) {
                InterfaceC3795a6 interfaceC3795a6 = (InterfaceC3795a6) interfaceC3821e32.get(abstractC3870l3);
                s.g(c3877m3, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
                aVarW.put(abstractC3870l3, abstractC3870l3.b(c3877m3, interfaceC3795a6));
            }
        }
        return aVarW.build2();
    }

    public static /* synthetic */ InterfaceC3821e3 d(C3877m3[] c3877m3Arr, InterfaceC3821e3 interfaceC3821e3, InterfaceC3821e3 interfaceC3821e32, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            interfaceC3821e32 = r.a();
        }
        return c(c3877m3Arr, interfaceC3821e3, interfaceC3821e32);
    }
}
