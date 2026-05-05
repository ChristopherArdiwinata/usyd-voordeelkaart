package kotlin;

import com.adyen.threeds2.R;
import f2.i0;
import f2.q0;
import h4.t;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u0;
import l30.j0;
import z30.p;

/* JADX INFO: renamed from: z3.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PausableComposition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u0018*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001'B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u001f\u0010\u0016\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J5\u0010\u001d\u001a\u00020\u00072\u001a\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u00070\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\nJ#\u0010#\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0007¢\u0006\u0004\b%\u0010\nR\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010+R\"\u00100\u001a\u00028\u00008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010-\u001a\u0004\b'\u0010.\"\u0004\b/\u0010\u0005¨\u00061"}, d2 = {"Lz3/c4;", "N", "Lz3/d;", "root", "<init>", "(Ljava/lang/Object;)V", "node", "Ll30/j0;", "g", "j", "()V", "", "index", "count", "b", "(II)V", "from", "to", "c", "(III)V", "clear", "instance", "f", "(ILjava/lang/Object;)V", "d", "Lkotlin/Function2;", "", "block", "value", "k", "(Lz30/p;Ljava/lang/Object;)V", "h", "applier", "Lh4/t;", "rememberManager", "m", "(Lz3/d;Lh4/t;)V", "l", "Lf2/i0;", "a", "Lf2/i0;", "operations", "Lf2/q0;", "Lf2/q0;", "instances", "Ljava/lang/Object;", "()Ljava/lang/Object;", "setCurrent", "current", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3808c4<N> implements InterfaceC3810d<N> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f91466e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i0 operations = new i0(0, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final q0<Object> instances = new q0<>(0, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private N current;

    public C3808c4(N n11) {
        this.current = n11;
    }

    @Override // kotlin.InterfaceC3810d
    public N a() {
        return this.current;
    }

    @Override // kotlin.InterfaceC3810d
    public void b(int index, int count) {
        this.operations.k(2);
        this.operations.k(index);
        this.operations.k(count);
    }

    @Override // kotlin.InterfaceC3810d
    public void c(int from, int to2, int count) {
        this.operations.k(3);
        this.operations.k(from);
        this.operations.k(to2);
        this.operations.k(count);
    }

    @Override // kotlin.InterfaceC3810d
    public void clear() {
        this.operations.k(4);
    }

    @Override // kotlin.InterfaceC3810d
    public void d(int index, N instance) {
        this.operations.k(6);
        this.operations.k(index);
        this.instances.n(instance);
    }

    @Override // kotlin.InterfaceC3810d
    public void f(int index, N instance) {
        this.operations.k(5);
        this.operations.k(index);
        this.instances.n(instance);
    }

    @Override // kotlin.InterfaceC3810d
    public void g(N node) {
        this.operations.k(1);
        this.instances.n(node);
    }

    @Override // kotlin.InterfaceC3810d
    public void h() {
        this.operations.k(8);
    }

    @Override // kotlin.InterfaceC3810d
    public void j() {
        this.operations.k(0);
    }

    @Override // kotlin.InterfaceC3810d
    public void k(p<? super N, Object, j0> block, Object value) {
        this.operations.k(7);
        this.instances.n(block);
        this.instances.n(value);
    }

    public final void l() {
        this.operations.k(9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(InterfaceC3810d<N> applier, t rememberManager) {
        Exception exc;
        int i11;
        i0 i0Var = this.operations;
        int i12 = i0Var._size;
        q0<Object> q0Var = this.instances;
        q0 q0Var2 = new q0(0, 1, null);
        applier.i();
        int i13 = 0;
        int i14 = 0;
        while (i13 < i12) {
            int i15 = i13 + 1;
            try {
                try {
                    switch (i0Var.e(i13)) {
                        case 0:
                            applier.j();
                            i13 = i15;
                            break;
                        case 1:
                            int i16 = i14 + 1;
                            applier.g(q0Var.d(i14));
                            i14 = i16;
                            i13 = i15;
                            break;
                        case 2:
                            int i17 = i13 + 2;
                            i13 += 3;
                            applier.b(i0Var.e(i15), i0Var.e(i17));
                            break;
                        case 3:
                            int i18 = i13 + 2;
                            try {
                                int i19 = i13 + 3;
                                try {
                                    i13 += 4;
                                    applier.c(i0Var.e(i15), i0Var.e(i18), i0Var.e(i19));
                                } catch (Exception e11) {
                                    exc = e11;
                                    i13 = i19;
                                    throw new C3887o(q0Var, q0Var2, i0Var, i13 - 1, exc);
                                }
                            } catch (Exception e12) {
                                exc = e12;
                                i13 = i18;
                            }
                            break;
                        case 4:
                            applier.clear();
                            i13 = i15;
                            break;
                        case 5:
                            i13 += 2;
                            i11 = i14 + 1;
                            applier.f(i0Var.e(i15), q0Var.d(i14));
                            i14 = i11;
                            break;
                        case 6:
                            i13 += 2;
                            try {
                                i11 = i14 + 1;
                                applier.d(i0Var.e(i15), q0Var.d(i14));
                                i14 = i11;
                            } catch (Exception e13) {
                                exc = e13;
                                throw new C3887o(q0Var, q0Var2, i0Var, i13 - 1, exc);
                            }
                            break;
                        case 7:
                            int i21 = i14 + 1;
                            Object objD = q0Var.d(i14);
                            s.g(objD, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                            i14 += 2;
                            applier.k((p) u0.f(objD, 2), q0Var.d(i21));
                            i13 = i15;
                            break;
                        case 8:
                            Object objA = applier.a();
                            if (objA instanceof InterfaceC3880n) {
                                rememberManager.k((InterfaceC3880n) objA);
                            }
                            q0Var2.n(objA);
                            applier.h();
                            i13 = i15;
                            break;
                        default:
                            i13 = i15;
                            break;
                    }
                } catch (Exception e14) {
                    exc = e14;
                    i13 = i15;
                }
            } catch (Throwable th2) {
                applier.e();
                throw th2;
            }
        }
        if (!(i14 == q0Var.get_size())) {
            C3804c0.c("Applier operation size mismatch");
        }
        q0Var.u();
        i0Var.m();
        applier.e();
    }
}
