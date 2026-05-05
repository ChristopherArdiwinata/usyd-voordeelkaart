package kotlin;

import com.adyen.threeds2.R;
import f70.a0;
import f70.b2;
import f70.e2;
import f70.o0;
import f70.p0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import p30.h;
import z30.a;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: z3.g1, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: Effects.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\n\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\r\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aA\u0010\u0010\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a;\u0010\u0014\u001a\u00020\u00012\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0012\"\u0004\u0018\u00010\u00052\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a=\u0010\u001a\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001aG\u0010\u001c\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0016H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001aK\u0010\u001e\u001a\u00020\u00012\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0012\"\u0004\u0018\u00010\u00052\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0016H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010$\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b$\u0010%\"\u0014\u0010'\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010&¨\u0006("}, d2 = {"Lkotlin/Function0;", "Ll30/j0;", "effect", "h", "(Lz30/a;Lz3/q;I)V", "", "key1", "Lkotlin/Function1;", "Lz3/d1;", "Lz3/c1;", "c", "(Ljava/lang/Object;Lz30/l;Lz3/q;I)V", "key2", "b", "(Ljava/lang/Object;Ljava/lang/Object;Lz30/l;Lz3/q;I)V", "key3", "a", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lz30/l;Lz3/q;I)V", "", "keys", "d", "([Ljava/lang/Object;Lz30/l;Lz3/q;I)V", "Lkotlin/Function2;", "Lf70/o0;", "Lkotlin/coroutines/Continuation;", "block", "f", "(Ljava/lang/Object;Lz30/p;Lz3/q;I)V", "e", "(Ljava/lang/Object;Ljava/lang/Object;Lz30/p;Lz3/q;I)V", "g", "([Ljava/lang/Object;Lz30/p;Lz3/q;I)V", "Lp30/h;", "coroutineContext", "Lz3/q;", "composer", "j", "(Lp30/h;Lz3/q;)Lf70/o0;", "Lz3/d1;", "InternalDisposableEffectScope", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3833g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C3812d1 f91506a = new C3812d1();

    public static final void a(Object obj, Object obj2, Object obj3, l<? super C3812d1, ? extends InterfaceC3805c1> lVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1239538271, i11, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:228)");
        }
        boolean zX = interfaceC3901q.X(obj) | interfaceC3901q.X(obj2) | interfaceC3901q.X(obj3);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new C3798b1(lVar);
            interfaceC3901q.w(objE);
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    public static final void b(Object obj, Object obj2, l<? super C3812d1, ? extends InterfaceC3805c1> lVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1429097729, i11, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:190)");
        }
        boolean zX = interfaceC3901q.X(obj) | interfaceC3901q.X(obj2);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new C3798b1(lVar);
            interfaceC3901q.w(objE);
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    public static final void c(Object obj, l<? super C3812d1, ? extends InterfaceC3805c1> lVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1371986847, i11, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:153)");
        }
        boolean zX = interfaceC3901q.X(obj);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new C3798b1(lVar);
            interfaceC3901q.w(objE);
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    public static final void d(Object[] objArr, l<? super C3812d1, ? extends InterfaceC3805c1> lVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1307627122, i11, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:264)");
        }
        boolean zX = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zX |= interfaceC3901q.X(obj);
        }
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            interfaceC3901q.w(new C3798b1(lVar));
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    public static final void e(Object obj, Object obj2, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(590241125, i11, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:352)");
        }
        h hVarS = interfaceC3901q.s();
        boolean zX = interfaceC3901q.X(obj) | interfaceC3901q.X(obj2);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new C3931u1(hVarS, pVar);
            interfaceC3901q.w(objE);
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    public static final void f(Object obj, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1179185413, i11, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:333)");
        }
        h hVarS = interfaceC3901q.s();
        boolean zX = interfaceC3901q.X(obj);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new C3931u1(hVarS, pVar);
            interfaceC3901q.w(objE);
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    public static final void g(Object[] objArr, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-139560008, i11, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:399)");
        }
        h hVarS = interfaceC3901q.s();
        boolean zX = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zX |= interfaceC3901q.X(obj);
        }
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            interfaceC3901q.w(new C3931u1(hVarS, pVar));
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    public static final void h(a<j0> aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1288466761, i11, -1, "androidx.compose.runtime.SideEffect (Effects.kt:51)");
        }
        interfaceC3901q.S(aVar);
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    public static final o0 j(h hVar, InterfaceC3901q interfaceC3901q) {
        if (hVar.get(b2.INSTANCE) == null) {
            return new C3850i4(interfaceC3901q.s(), hVar);
        }
        a0 a0VarB = e2.b(null, 1, null);
        a0VarB.g(new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job"));
        return p0.a(a0VarB);
    }
}
