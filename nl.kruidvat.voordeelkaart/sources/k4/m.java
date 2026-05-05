package k4;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import f2.g1;
import f2.t0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;

/* JADX INFO: compiled from: SaveableStateHolder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000 (2\u00020\u0001:\u0001\u0018B1\u0012(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u0002¢\u0006\u0004\b\b\u0010\tJ1\u0010\n\u001a$\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJC\u0010\u0010\u001a\u00020\u000f*\u00020\f2&\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R4\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010#\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010&¨\u0006)"}, d2 = {"Lk4/m;", "Lk4/g;", "", "", "", "", "", "savedStates", "<init>", "(Ljava/util/Map;)V", "q", "()Ljava/util/Map;", "Lk4/p;", "map", "key", "Ll30/j0;", "r", "(Lk4/p;Ljava/util/Map;Ljava/lang/Object;)V", "Lkotlin/Function0;", "content", "d", "(Ljava/lang/Object;Lz30/p;Lz3/q;I)V", "c", "(Ljava/lang/Object;)V", "a", "Ljava/util/Map;", "Lf2/t0;", "b", "Lf2/t0;", "registries", "Lk4/p;", "getParentSaveableStateRegistry", "()Lk4/p;", "s", "(Lk4/p;)V", "parentSaveableStateRegistry", "Lkotlin/Function1;", "", "Lz30/l;", "canBeSaved", "e", "runtime-saveable"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class m implements g {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final v<m, ?> f43075f = y.e(new z30.p() { // from class: k4.i
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return m.j((z) obj, (m) obj2);
        }
    }, new z30.l() { // from class: k4.j
        @Override // z30.l
        public final Object invoke(Object obj) {
            return m.k((Map) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Map<Object, Map<String, List<Object>>> savedStates;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, p> registries;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private p parentSaveableStateRegistry;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Object, Boolean> canBeSaved;

    /* JADX INFO: renamed from: k4.m$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SaveableStateHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lk4/m$a;", "", "<init>", "()V", "Lk4/v;", "Lk4/m;", "Saver", "Lk4/v;", "a", "()Lk4/v;", "runtime-saveable"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final v<m, ?> a() {
            return m.f43075f;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"k4/m$b", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f43081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ u f43082c;

        public b(Object obj, u uVar) {
            this.f43081b = obj;
            this.f43082c = uVar;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            Object objU = m.this.registries.u(this.f43081b);
            u uVar = this.f43082c;
            if (objU == uVar) {
                m mVar = m.this;
                mVar.r(uVar, mVar.savedStates, this.f43081b);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 h(m mVar, Object obj, u uVar, C3812d1 c3812d1) {
        if (!mVar.registries.b(obj)) {
            mVar.savedStates.remove(obj);
            mVar.registries.x(obj, uVar);
            return mVar.new b(obj, uVar);
        }
        throw new IllegalArgumentException(("Key " + obj + " was used multiple times ").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(m mVar, Object obj, z30.p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        mVar.d(obj, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map j(z zVar, m mVar) {
        return mVar.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m k(Map map) {
        return new m(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(m mVar, Object obj) {
        p pVar = mVar.parentSaveableStateRegistry;
        if (pVar != null) {
            return pVar.a(obj);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> q() {
        /*
            r17 = this;
            r0 = r17
            java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> r1 = r0.savedStates
            f2.t0<java.lang.Object, k4.p> r2 = r0.registries
            java.lang.Object[] r3 = r2.keys
            java.lang.Object[] r4 = r2.values
            long[] r2 = r2.metadata
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L4f
            r6 = 0
            r7 = r6
        L13:
            r8 = r2[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L4a
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L2d:
            if (r12 >= r10) goto L48
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L44
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r3[r13]
            r13 = r4[r13]
            k4.p r13 = (k4.p) r13
            r0.r(r13, r1, r14)
        L44:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L2d
        L48:
            if (r10 != r11) goto L4f
        L4a:
            if (r7 == r5) goto L4f
            int r7 = r7 + 1
            goto L13
        L4f:
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L56
            r1 = 0
        L56:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: k4.m.q():java.util.Map");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(p pVar, Map<Object, Map<String, List<Object>>> map, Object obj) {
        Map<String, List<Object>> mapE = pVar.e();
        if (mapE.isEmpty()) {
            map.remove(obj);
        } else {
            map.put(obj, mapE);
        }
    }

    @Override // k4.g
    public void c(Object key) {
        if (this.registries.u(key) == null) {
            this.savedStates.remove(key);
        }
    }

    @Override // k4.g
    public void d(final Object obj, final z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(533563200);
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
                C3804c0.q(533563200, i12, -1, "androidx.compose.runtime.saveable.SaveableStateHolderImpl.SaveableStateProvider (SaveableStateHolder.kt:70)");
            }
            interfaceC3901qJ.K(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED, obj);
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                if (!this.canBeSaved.invoke(obj).booleanValue()) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objE = new u(s.c(this.savedStates.get(obj), this.canBeSaved));
                interfaceC3901qJ.w(objE);
            }
            final u uVar = (u) objE;
            C3881n0.d(new C3877m3[]{s.g().d(uVar), ca.b.c().d(uVar)}, pVar, interfaceC3901qJ, (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | C3877m3.f91614i);
            j0 j0Var = j0.f45804a;
            boolean zG = interfaceC3901qJ.G(this) | interfaceC3901qJ.G(obj) | interfaceC3901qJ.G(uVar);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new z30.l() { // from class: k4.k
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return m.h(this.f43067a, obj, uVar, (C3812d1) obj2);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.c(j0Var, (z30.l) objE2, interfaceC3901qJ, 6);
            interfaceC3901qJ.C();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: k4.l
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return m.i(this.f43070a, obj, pVar, i11, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public final void s(p pVar) {
        this.parentSaveableStateRegistry = pVar;
    }

    public m(Map<Object, Map<String, List<Object>>> map) {
        this.savedStates = map;
        this.registries = g1.c();
        this.canBeSaved = new z30.l() { // from class: k4.h
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(m.p(this.f43066a, obj));
            }
        };
    }

    public /* synthetic */ m(Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new LinkedHashMap() : map);
    }
}
