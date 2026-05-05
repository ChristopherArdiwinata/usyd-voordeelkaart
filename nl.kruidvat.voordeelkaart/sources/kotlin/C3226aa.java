package kotlin;

import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import f70.o0;
import k4.d;
import kotlin.C2515a1;
import kotlin.C2553i;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.e;
import l30.j0;
import l30.s;
import l30.v;
import l30.z;
import l6.c;
import l6.i;
import q30.b;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.aa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SwipeToDismissBox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001a}\u0010\u0015\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\u00022\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0002H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lv3/fa;", "initialValue", "Lkotlin/Function1;", "", "confirmValueChange", "", "positionalThreshold", "Lv3/ea;", "m", "(Lv3/fa;Lz30/l;Lz30/l;Lz3/q;II)Lv3/ea;", "state", "Lt2/t3;", "Ll30/j0;", "backgroundContent", "Lo4/m;", "modifier", "enableDismissFromStartToEnd", "enableDismissFromEndToStart", "gesturesEnabled", "onDismiss", "content", "g", "(Lv3/ea;Lz30/q;Lo4/m;ZZZLz30/l;Lz30/q;Lz3/q;II)V", "Ll6/i;", "a", "F", "DismissVelocityThreshold", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3226aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f77430a = i.j(R.styleable.AppCompatTheme_windowMinWidthMinor);

    /* JADX INFO: renamed from: v3.aa$a */
    /* JADX INFO: compiled from: SwipeToDismissBox.kt */
    @f(c = "androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$3$1", f = "SwipeToDismissBox.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f77431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3286ea f77432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<EnumC3301fa, j0> f77433c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(C3286ea c3286ea, l<? super EnumC3301fa, j0> lVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f77432b = c3286ea;
            this.f77433c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f77432b, this.f77433c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f77431a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (this.f77432b.h() != EnumC3301fa.Settled) {
                this.f77433c.invoke(this.f77432b.e());
            }
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(final kotlin.C3286ea r30, final z30.q<? super t2.t3, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r31, o4.m r32, boolean r33, boolean r34, boolean r35, z30.l<? super kotlin.EnumC3301fa, l30.j0> r36, final z30.q<? super t2.t3, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r37, kotlin.InterfaceC3901q r38, final int r39, final int r40) {
        /*
            Method dump skipped, instruction units count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3226aa.g(v3.ea, z30.q, o4.m, boolean, boolean, boolean, z30.l, z30.q, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s h(C3286ea c3286ea, final boolean z11, final boolean z12, final l6.s sVar, c cVar) {
        return z.a(C2553i.h(new l() { // from class: v3.z9
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3226aa.i(sVar, z11, z12, (C2515a1) obj);
            }
        }), c3286ea.i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(l6.s sVar, boolean z11, boolean z12, C2515a1 c2515a1) {
        float packedValue = (int) (sVar.getPackedValue() >> 32);
        c2515a1.a(EnumC3301fa.Settled, 0.0f);
        if (z11) {
            c2515a1.a(EnumC3301fa.StartToEnd, packedValue);
        }
        if (z12) {
            c2515a1.a(EnumC3301fa.EndToStart, -packedValue);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(C3286ea c3286ea, q qVar, o4.m mVar, boolean z11, boolean z12, boolean z13, l lVar, q qVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(c3286ea, qVar, mVar, z11, z12, z13, lVar, qVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(EnumC3301fa enumC3301fa) {
        return j0.f45804a;
    }

    @e
    public static final C3286ea m(final EnumC3301fa enumC3301fa, final l<? super EnumC3301fa, Boolean> lVar, final l<? super Float, Float> lVar2, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            enumC3301fa = EnumC3301fa.Settled;
        }
        if ((i12 & 2) != 0) {
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: v3.u9
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C3226aa.n((EnumC3301fa) obj));
                    }
                };
                interfaceC3901q.w(objE);
            }
            lVar = (l) objE;
        }
        if ((i12 & 4) != 0) {
            lVar2 = C3510t9.f79402a.c(interfaceC3901q, 6);
        }
        if (C3804c0.m()) {
            C3804c0.q(-246335487, i11, -1, "androidx.compose.material3.rememberSwipeToDismissBoxState (SwipeToDismissBox.kt:273)");
        }
        final l6.e eVar = (l6.e) interfaceC3901q.Q(c1.h());
        Object[] objArr = new Object[0];
        k4.v<C3286ea, EnumC3301fa> vVarC = C3286ea.f77826c.c(lVar, lVar2, eVar);
        boolean z11 = true;
        boolean zX = (((6 ^ (i11 & 14)) > 4 && interfaceC3901q.d(enumC3301fa.ordinal())) || (i11 & 6) == 4) | interfaceC3901q.X(eVar) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.X(lVar)) || (i11 & 48) == 32);
        if ((((i11 & 896) ^ 384) <= 256 || !interfaceC3901q.X(lVar2)) && (i11 & 384) != 256) {
            z11 = false;
        }
        boolean z12 = zX | z11;
        Object objE2 = interfaceC3901q.E();
        if (z12 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.a() { // from class: v3.v9
                @Override // z30.a
                public final Object invoke() {
                    return C3226aa.o(enumC3301fa, eVar, lVar, lVar2);
                }
            };
            interfaceC3901q.w(objE2);
        }
        C3286ea c3286ea = (C3286ea) d.e(objArr, vVarC, (z30.a) objE2, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3286ea;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(EnumC3301fa enumC3301fa) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3286ea o(EnumC3301fa enumC3301fa, l6.e eVar, l lVar, l lVar2) {
        return new C3286ea(enumC3301fa, eVar, lVar, lVar2);
    }
}
