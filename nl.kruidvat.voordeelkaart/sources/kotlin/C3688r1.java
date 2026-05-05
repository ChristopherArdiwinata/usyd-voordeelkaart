package kotlin;

import com.adyen.threeds2.R;
import f40.k;
import i2.AnimationState;
import i2.j;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.n0;
import l30.j0;
import l6.i;

/* JADX INFO: renamed from: x2.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutScrollScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a4\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f\"\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f¨\u0006\u0014"}, d2 = {"Lx2/o1;", "", "index", "", "g", "(Lx2/o1;I)Z", "scrollOffset", "numOfItemsForTeleport", "Ll6/e;", "density", "Ll30/j0;", "c", "(Lx2/o1;IIILl6/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll6/i;", "a", "F", "TargetDistance", "b", "BoundDistance", "MinimumDistance", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3688r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f85527a = i.j(2500);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f85528b = i.j(1500);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f85529c = i.j(50);

    /* JADX INFO: renamed from: x2.r1$a */
    /* JADX INFO: compiled from: LazyLayoutScrollScope.kt */
    @f(c = "androidx.compose.foundation.lazy.layout.LazyLayoutScrollScopeKt", f = "LazyLayoutScrollScope.kt", l = {177, 264}, m = "animateScrollToItem", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f85530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f85531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f85532c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f85533d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f85534e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f85535f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f85536g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f85537h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f85538i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f85539j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f85540k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f85541l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f85542m;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f85541l = obj;
            this.f85542m |= Integer.MIN_VALUE;
            return C3688r1.c(null, 0, 0, 0, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ea A[Catch: o -> 0x01ec, TryCatch #0 {o -> 0x01ec, blocks: (B:35:0x00e6, B:37:0x00ea, B:39:0x00f0, B:53:0x0121, B:57:0x015d, B:61:0x0165), top: B:105:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x024f  */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, i2.m] */
    /* JADX WARN: Type inference failed for: r8v16, types: [T, i2.m] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x01b5 -> B:18:0x0072). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(kotlin.InterfaceC3676o1 r37, int r38, int r39, int r40, l6.e r41, kotlin.coroutines.Continuation<? super l30.j0> r42) {
        /*
            Method dump skipped, instruction units count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3688r1.c(x2.o1, int, int, int, l6.e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final boolean d(boolean z11, InterfaceC3676o1 interfaceC3676o1, int i11, int i12) {
        if (z11) {
            if (interfaceC3676o1.g() > i11) {
                return true;
            }
            return interfaceC3676o1.g() == i11 && interfaceC3676o1.f() > i12;
        }
        if (interfaceC3676o1.g() < i11) {
            return true;
        }
        return interfaceC3676o1.g() == i11 && interfaceC3676o1.f() < i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final j0 e(InterfaceC3676o1 interfaceC3676o1, int i11, float f11, k0 k0Var, kotlin.jvm.internal.j0 j0Var, boolean z11, float f12, l0 l0Var, int i12, int i13, n0 n0Var, j jVar) {
        if (!g(interfaceC3676o1, i11)) {
            float fI = (f11 > 0.0f ? k.i(((Number) jVar.e()).floatValue(), f11) : k.e(((Number) jVar.e()).floatValue(), f11)) - k0Var.f45119a;
            float fD = interfaceC3676o1.d(fI);
            if (!g(interfaceC3676o1, i11) && !d(z11, interfaceC3676o1, i11, i13)) {
                if (fI != fD) {
                    jVar.a();
                    j0Var.f45117a = false;
                    return j0.f45804a;
                }
                k0Var.f45119a += fI;
                if (z11) {
                    if (((Number) jVar.e()).floatValue() > f12) {
                        jVar.a();
                    }
                } else if (((Number) jVar.e()).floatValue() < (-f12)) {
                    jVar.a();
                }
                if (z11) {
                    if (l0Var.f45121a >= 2 && i11 - interfaceC3676o1.b() > i12) {
                        interfaceC3676o1.c(i11 - i12, 0);
                    }
                } else if (l0Var.f45121a >= 2 && interfaceC3676o1.g() - i11 > i12) {
                    interfaceC3676o1.c(i12 + i11, 0);
                }
            }
        }
        if (!d(z11, interfaceC3676o1, i11, i13)) {
            if (g(interfaceC3676o1, i11)) {
                throw new C3674o(InterfaceC3676o1.h(interfaceC3676o1, i11, 0, 2, null), (AnimationState) n0Var.f45123a);
            }
            return j0.f45804a;
        }
        interfaceC3676o1.c(i11, i13);
        j0Var.f45117a = false;
        jVar.a();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(float f11, k0 k0Var, InterfaceC3676o1 interfaceC3676o1, j jVar) {
        float fE = 0.0f;
        if (f11 > 0.0f) {
            fE = k.i(((Number) jVar.e()).floatValue(), f11);
        } else if (f11 < 0.0f) {
            fE = k.e(((Number) jVar.e()).floatValue(), f11);
        }
        float f12 = fE - k0Var.f45119a;
        if (f12 != interfaceC3676o1.d(f12) || fE != ((Number) jVar.e()).floatValue()) {
            jVar.a();
        }
        k0Var.f45119a += f12;
        return j0.f45804a;
    }

    public static final boolean g(InterfaceC3676o1 interfaceC3676o1, int i11) {
        return i11 <= interfaceC3676o1.b() && interfaceC3676o1.g() <= i11;
    }
}
