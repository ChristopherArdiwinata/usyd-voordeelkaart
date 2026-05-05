package kotlin;

import com.adyen.threeds2.R;
import f2.i1;
import f2.u0;
import java.util.List;
import java.util.Map;
import k4.g;
import k4.p;
import k4.s;
import k4.v;
import k4.y;
import k4.z;
import kotlin.C3649h2;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3905q3;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import z30.a;
import z30.l;

/* JADX INFO: renamed from: x2.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazySaveableStateHolder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001 B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B9\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0018\u00010\b\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\rJ#\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\t2\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0011H\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\"R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010%¨\u0006'"}, d2 = {"Lx2/h2;", "Lk4/p;", "Lk4/g;", "wrappedRegistry", "wrappedHolder", "<init>", "(Lk4/p;Lk4/g;)V", "parentRegistry", "", "", "", "", "restoredValues", "(Lk4/p;Ljava/util/Map;Lk4/g;)V", "e", "()Ljava/util/Map;", "key", "Lkotlin/Function0;", "Ll30/j0;", "content", "d", "(Ljava/lang/Object;Lz30/p;Lz3/q;I)V", "c", "(Ljava/lang/Object;)V", "f", "(Ljava/lang/String;)Ljava/lang/Object;", "valueProvider", "Lk4/p$a;", "b", "(Ljava/lang/String;Lz30/a;)Lk4/p$a;", "value", "", "a", "(Ljava/lang/Object;)Z", "Lk4/p;", "Lk4/g;", "Lf2/u0;", "Lf2/u0;", "previouslyComposedKeys", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3649h2 implements p, g {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p wrappedRegistry;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final g wrappedHolder;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final u0<Object> previouslyComposedKeys;

    /* JADX INFO: renamed from: x2.h2$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LazySaveableStateHolder.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f0\n0\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lx2/h2$a;", "", "<init>", "()V", "Lk4/p;", "parentRegistry", "Lk4/g;", "wrappedHolder", "Lk4/v;", "Lx2/h2;", "", "", "", "c", "(Lk4/p;Lk4/g;)Lk4/v;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map d(z zVar, C3649h2 c3649h2) {
            Map<String, List<Object>> mapE = c3649h2.e();
            if (mapE.isEmpty()) {
                return null;
            }
            return mapE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C3649h2 e(p pVar, g gVar, Map map) {
            return new C3649h2(pVar, map, gVar);
        }

        public final v<C3649h2, Map<String, List<Object>>> c(final p parentRegistry, final g wrappedHolder) {
            return y.e(new z30.p() { // from class: x2.f2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3649h2.Companion.d((z) obj, (C3649h2) obj2);
                }
            }, new l() { // from class: x2.g2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3649h2.Companion.e(parentRegistry, wrappedHolder, (Map) obj);
                }
            });
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: x2.h2$b */
    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"x2/h2$b", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f85434b;

        public b(Object obj) {
            this.f85434b = obj;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            C3649h2.this.previouslyComposedKeys.x(this.f85434b);
        }
    }

    public C3649h2(p pVar, g gVar) {
        this.wrappedRegistry = pVar;
        this.wrappedHolder = gVar;
        this.previouslyComposedKeys = i1.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 j(C3649h2 c3649h2, Object obj, C3812d1 c3812d1) {
        c3649h2.previouslyComposedKeys.u(obj);
        return c3649h2.new b(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(C3649h2 c3649h2, Object obj, z30.p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        c3649h2.d(obj, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(p pVar, Object obj) {
        if (pVar != null) {
            return pVar.a(obj);
        }
        return true;
    }

    @Override // k4.p
    public boolean a(Object value) {
        return this.wrappedRegistry.a(value);
    }

    @Override // k4.p
    public p.a b(String key, a<? extends Object> valueProvider) {
        return this.wrappedRegistry.b(key, valueProvider);
    }

    @Override // k4.g
    public void c(Object key) {
        this.wrappedHolder.c(key);
    }

    @Override // k4.g
    public void d(final Object obj, final z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-858296452);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(obj) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(this) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-858296452, i12, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.SaveableStateProvider (LazySaveableStateHolder.kt:74)");
            }
            int i13 = i12 & 14;
            this.wrappedHolder.d(obj, pVar, interfaceC3901qJ, i12 & R.styleable.AppCompatTheme_windowNoTitle);
            boolean zG = interfaceC3901qJ.G(this) | interfaceC3901qJ.G(obj);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: x2.c2
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return C3649h2.j(this.f85341a, obj, (C3812d1) obj2);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            C3833g1.c(obj, (l) objE, interfaceC3901qJ, i13);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: x2.d2
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return C3649h2.k(this.f85347a, obj, pVar, i11, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    @Override // k4.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.util.List<java.lang.Object>> e() {
        /*
            r14 = this;
            f2.u0<java.lang.Object> r0 = r14.previouslyComposedKeys
            java.lang.Object[] r1 = r0.elements
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L47
            r3 = 0
            r4 = r3
        Ld:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L42
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L27:
            if (r9 >= r7) goto L40
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L3c
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            k4.g r11 = r14.wrappedHolder
            r11.c(r10)
        L3c:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L27
        L40:
            if (r7 != r8) goto L47
        L42:
            if (r4 == r2) goto L47
            int r4 = r4 + 1
            goto Ld
        L47:
            k4.p r0 = r14.wrappedRegistry
            java.util.Map r0 = r0.e()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3649h2.e():java.util.Map");
    }

    @Override // k4.p
    public Object f(String key) {
        return this.wrappedRegistry.f(key);
    }

    public C3649h2(final p pVar, Map<String, ? extends List<? extends Object>> map, g gVar) {
        this(s.c(map, new l() { // from class: x2.e2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C3649h2.l(pVar, obj));
            }
        }), gVar);
    }
}
