package kotlin;

import androidx.compose.runtime.ComposeRuntimeError;
import b4.g;
import com.adyen.threeds2.R;
import f2.t0;
import f2.u0;
import java.util.ArrayList;
import java.util.List;
import kotlin.C3898p3;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.z;
import n4.f;
import z30.p;

/* JADX INFO: renamed from: z3.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0018\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a/\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\t*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010!\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000e2\f\u0010\u001f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001eH\u0000¢\u0006\u0004\b!\u0010\"\"\"\u0010*\u001a\u00020#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)\" \u00101\u001a\u00020+8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010\r\u001a\u0004\b.\u0010/\" \u00104\u001a\u00020+8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010-\u0012\u0004\b3\u0010\r\u001a\u0004\b2\u0010/\" \u00107\u001a\u00020+8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010-\u0012\u0004\b6\u0010\r\u001a\u0004\b5\u0010/\" \u0010:\u001a\u00020+8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b!\u0010-\u0012\u0004\b9\u0010\r\u001a\u0004\b8\u0010/\" \u0010=\u001a\u00020+8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b&\u0010-\u0012\u0004\b<\u0010\r\u001a\u0004\b;\u0010/\" \u0010\u001c\u001a\u00020+8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b5\u0010-\u0012\u0004\b?\u0010\r\u001a\u0004\b>\u0010/\"\u0018\u0010B\u001a\u00020\u0003*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006C"}, d2 = {"", "m", "()Z", "", "key", "dirty1", "dirty2", "", "info", "Ll30/j0;", "q", "(IIILjava/lang/String;)V", "p", "()V", "Lz3/t4;", "Lz3/f4;", "rememberManager", "n", "(Lz3/t4;Lz3/f4;)V", "message", "", "d", "(Ljava/lang/String;)Ljava/lang/Void;", "c", "(Ljava/lang/String;)V", "Lz3/w0;", "composition", "Lz3/e2;", "reference", "slots", "Lz3/d;", "applier", "Lz3/d2;", "e", "(Lz3/w0;Lz3/e2;Lz3/t4;Lz3/d;)Lz3/d2;", "Ln4/f;", "a", "I", "f", "()I", "setComposeStackTraceMode-76WK1J0", "(I)V", "composeStackTraceMode", "", "b", "Ljava/lang/Object;", "h", "()Ljava/lang/Object;", "getInvocation$annotations", "invocation", "j", "getProvider$annotations", "provider", "g", "getCompositionLocalMap$annotations", "compositionLocalMap", "getProviderValues", "getProviderValues$annotations", "providerValues", "k", "getProviderMaps$annotations", "providerMaps", "l", "getReference$annotations", "i", "(Lz3/t4;)I", "nextGroup", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3804c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f91455a = f.INSTANCE.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f91456b = new OpaqueKey("provider");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f91457c = new OpaqueKey("provider");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f91458d = new OpaqueKey("compositionLocalMap");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f91459e = new OpaqueKey("providerValues");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f91460f = new OpaqueKey("providers");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f91461g = new OpaqueKey("reference");

    public static final void c(String str) {
        throw new ComposeRuntimeError("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final Void d(String str) {
        throw new ComposeRuntimeError("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final C3813d2 e(InterfaceC3944w0 interfaceC3944w0, C3820e2 c3820e2, SlotWriter slotWriter, InterfaceC3810d<?> interfaceC3810d) {
        C3820e2 c3820e22;
        List listN;
        long[] jArr;
        int i11;
        long[] jArr2;
        int i12;
        long j11;
        int i13;
        boolean zD;
        Object obj;
        long j12;
        int i14;
        Object obj2;
        C3906q4 c3906q4 = new C3906q4();
        if (slotWriter.b0()) {
            c3906q4.h();
        }
        if (slotWriter.a0()) {
            c3906q4.g();
        }
        int currentGroup = slotWriter.getCurrentGroup();
        if (interfaceC3810d != null && slotWriter.J0(currentGroup) > 0) {
            int parent = slotWriter.getParent();
            while (parent > 0 && !slotWriter.w0(parent)) {
                parent = slotWriter.L0(parent);
            }
            if (parent >= 0 && slotWriter.w0(parent)) {
                Object objH0 = slotWriter.H0(parent);
                int i15 = parent + 1;
                int iL0 = parent + slotWriter.l0(parent);
                int iJ0 = 0;
                while (i15 < iL0) {
                    int iL02 = slotWriter.l0(i15) + i15;
                    if (iL02 > currentGroup) {
                        break;
                    }
                    iJ0 += slotWriter.w0(i15) ? 1 : slotWriter.J0(i15);
                    i15 = iL02;
                }
                int iJ02 = slotWriter.w0(currentGroup) ? 1 : slotWriter.J0(currentGroup);
                interfaceC3810d.g(objH0);
                interfaceC3810d.b(iJ0, iJ02);
                interfaceC3810d.j();
            }
        }
        C3796b anchor = c3820e2.getAnchor();
        if (anchor.b()) {
            s.g(interfaceC3944w0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            C3839h0 c3839h0 = (C3839h0) interfaceC3944w0;
            if (g.f(c3839h0.invalidations) > 0) {
                listN = new ArrayList();
                t0 t0Var = c3839h0.invalidations;
                long[] jArr3 = t0Var.metadata;
                int length = jArr3.length - 2;
                if (length >= 0) {
                    int i16 = 0;
                    while (true) {
                        long j13 = jArr3[i16];
                        if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i17 = 8;
                            int i18 = 8 - ((~(i16 - length)) >>> 31);
                            int i19 = 0;
                            while (i19 < i18) {
                                if ((j13 & 255) < 128) {
                                    int i21 = (i16 << 3) + i19;
                                    int i22 = i17;
                                    Object obj3 = t0Var.keys[i21];
                                    i11 = i19;
                                    Object obj4 = t0Var.values[i21];
                                    jArr2 = jArr3;
                                    s.g(obj3, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap");
                                    if (obj4 instanceof u0) {
                                        s.g(obj4, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                        u0 u0Var = (u0) obj4;
                                        Object[] objArr = u0Var.elements;
                                        long[] jArr4 = u0Var.metadata;
                                        j11 = j13;
                                        int length2 = jArr4.length - 2;
                                        if (length2 >= 0) {
                                            int i23 = 0;
                                            while (true) {
                                                long j14 = jArr4[i23];
                                                long[] jArr5 = jArr4;
                                                i12 = length;
                                                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i24 = 8 - ((~(i23 - length2)) >>> 31);
                                                    int i25 = 0;
                                                    while (i25 < i24) {
                                                        if ((j14 & 255) < 128) {
                                                            j12 = j14;
                                                            int i26 = (i23 << 3) + i25;
                                                            Object obj5 = objArr[i26];
                                                            i14 = i25;
                                                            C3898p3 c3898p3 = (C3898p3) obj3;
                                                            obj2 = obj3;
                                                            C3796b anchor2 = c3898p3.getAnchor();
                                                            if (anchor2 != null && slotWriter.o0(anchor, anchor2)) {
                                                                listN.add(z.a(c3898p3, obj5));
                                                                u0Var.A(i26);
                                                            }
                                                        } else {
                                                            j12 = j14;
                                                            i14 = i25;
                                                            obj2 = obj3;
                                                        }
                                                        j14 = j12 >> i22;
                                                        i25 = i14 + 1;
                                                        obj3 = obj2;
                                                    }
                                                    obj = obj3;
                                                    if (i24 != i22) {
                                                        break;
                                                    }
                                                } else {
                                                    obj = obj3;
                                                }
                                                if (i23 == length2) {
                                                    break;
                                                }
                                                i23++;
                                                length = i12;
                                                jArr4 = jArr5;
                                                obj3 = obj;
                                                i22 = 8;
                                            }
                                        } else {
                                            i12 = length;
                                        }
                                        zD = u0Var.d();
                                    } else {
                                        i12 = length;
                                        j11 = j13;
                                        s.g(obj4, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                        C3898p3 c3898p32 = (C3898p3) obj3;
                                        C3796b anchor3 = c3898p32.getAnchor();
                                        if (anchor3 == null || !slotWriter.o0(anchor, anchor3)) {
                                            zD = false;
                                        } else {
                                            listN.add(z.a(c3898p32, obj4));
                                            zD = true;
                                        }
                                    }
                                    if (zD) {
                                        t0Var.v(i21);
                                    }
                                    i13 = 8;
                                } else {
                                    i11 = i19;
                                    jArr2 = jArr3;
                                    i12 = length;
                                    j11 = j13;
                                    i13 = i17;
                                }
                                j13 = j11 >> i13;
                                i19 = i11 + 1;
                                i17 = i13;
                                jArr3 = jArr2;
                                length = i12;
                            }
                            jArr = jArr3;
                            int i27 = length;
                            if (i18 != i17) {
                                break;
                            }
                            length = i27;
                        } else {
                            jArr = jArr3;
                        }
                        if (i16 == length) {
                            break;
                        }
                        i16++;
                        jArr3 = jArr;
                    }
                }
            } else {
                listN = u.n();
            }
            c3820e22 = c3820e2;
            c3820e22.i(u.P0(c3820e2.d(), listN));
        } else {
            c3820e22 = c3820e2;
        }
        SlotWriter slotWriterA = c3906q4.A();
        try {
            slotWriterA.F();
            slotWriterA.n1(126665345, c3820e22.c());
            SlotWriter.z0(slotWriterA, 0, 1, null);
            slotWriterA.s1(c3820e22.getParameter());
            List<C3796b> listG0 = slotWriter.G0(c3820e22.getAnchor(), 1, slotWriterA);
            slotWriterA.c1();
            slotWriterA.S();
            slotWriterA.T();
            slotWriterA.K(true);
            C3813d2 c3813d2 = new C3813d2(c3906q4);
            C3898p3.Companion companion = C3898p3.INSTANCE;
            if (!companion.b(c3906q4, listG0)) {
                return c3813d2;
            }
            a aVar = new a(interfaceC3944w0, c3820e22);
            slotWriterA = c3906q4.A();
            try {
                companion.a(slotWriterA, listG0, aVar);
                j0 j0Var = j0.f45804a;
                slotWriterA.K(true);
                return c3813d2;
            } finally {
            }
        } finally {
        }
    }

    public static final int f() {
        return f91455a;
    }

    public static final Object g() {
        return f91458d;
    }

    public static final Object h() {
        return f91456b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(SlotWriter slotWriter) {
        return slotWriter.getCurrentGroup() + slotWriter.l0(slotWriter.getCurrentGroup());
    }

    public static final Object j() {
        return f91457c;
    }

    public static final Object k() {
        return f91460f;
    }

    public static final Object l() {
        return f91461g;
    }

    public static final boolean m() {
        return false;
    }

    public static final void n(SlotWriter slotWriter, final InterfaceC3829f4 interfaceC3829f4) {
        slotWriter.X(slotWriter.getCurrentGroup(), new p() { // from class: z3.b0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return C3804c0.o(interfaceC3829f4, ((Integer) obj).intValue(), obj2);
            }
        });
        slotWriter.S0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(InterfaceC3829f4 interfaceC3829f4, int i11, Object obj) {
        if (obj instanceof InterfaceC3880n) {
            interfaceC3829f4.g((InterfaceC3880n) obj);
        }
        if (obj instanceof C3843h4) {
            interfaceC3829f4.c((C3843h4) obj);
        }
        if (obj instanceof C3898p3) {
            ((C3898p3) obj).A();
        }
        return j0.f45804a;
    }

    public static final void p() {
    }

    /* JADX INFO: renamed from: z3.c0$a */
    /* JADX INFO: compiled from: Composer.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"z3/c0$a", "Lz3/r3;", "Lz3/p3;", "scope", "", "instance", "Lz3/q1;", "e", "(Lz3/p3;Ljava/lang/Object;)Lz3/q1;", "Ll30/j0;", "f", "(Lz3/p3;)V", "value", "a", "(Ljava/lang/Object;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3912r3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3944w0 f91462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3820e2 f91463b;

        a(InterfaceC3944w0 interfaceC3944w0, C3820e2 c3820e2) {
            this.f91462a = interfaceC3944w0;
            this.f91463b = c3820e2;
        }

        @Override // kotlin.InterfaceC3912r3
        public EnumC3903q1 e(C3898p3 scope, Object instance) {
            EnumC3903q1 enumC3903q1E;
            InterfaceC3944w0 interfaceC3944w0 = this.f91462a;
            InterfaceC3912r3 interfaceC3912r3 = interfaceC3944w0 instanceof InterfaceC3912r3 ? (InterfaceC3912r3) interfaceC3944w0 : null;
            if (interfaceC3912r3 == null || (enumC3903q1E = interfaceC3912r3.e(scope, instance)) == null) {
                enumC3903q1E = EnumC3903q1.IGNORED;
            }
            if (enumC3903q1E != EnumC3903q1.IGNORED) {
                return enumC3903q1E;
            }
            C3820e2 c3820e2 = this.f91463b;
            c3820e2.i(u.Q0(c3820e2.d(), z.a(scope, instance)));
            return EnumC3903q1.SCHEDULED;
        }

        @Override // kotlin.InterfaceC3912r3
        public void a(Object value) {
        }

        @Override // kotlin.InterfaceC3912r3
        public void f(C3898p3 scope) {
        }
    }

    public static final void q(int i11, int i12, int i13, String str) {
    }
}
