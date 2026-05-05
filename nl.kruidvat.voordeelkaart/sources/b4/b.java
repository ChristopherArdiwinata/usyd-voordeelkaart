package b4;

import com.adyen.threeds2.R;
import f2.a1;
import f2.b1;
import f2.q0;
import f2.t0;
import f40.k;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u0;
import z30.l;

/* JADX INFO: compiled from: MultiValueMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0081@\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001f\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000f0\u001d¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010(\u001a\u00020\u000f2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*\u0088\u0001\u0005\u0092\u0001\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¨\u0006+"}, d2 = {"Lb4/b;", "", "K", "V", "Lf2/t0;", "map", "d", "(Lf2/t0;)Lf2/t0;", "key", "value", "Ll30/j0;", "a", "(Lf2/t0;Ljava/lang/Object;Ljava/lang/Object;)V", "c", "(Lf2/t0;)V", "", "f", "(Lf2/t0;Ljava/lang/Object;)Z", "Lf2/a1;", "h", "(Lf2/t0;Ljava/lang/Object;)Lf2/a1;", "j", "(Lf2/t0;)Z", "k", "m", "(Lf2/t0;Ljava/lang/Object;)Ljava/lang/Object;", "l", "q", "(Lf2/t0;)Lf2/a1;", "Lkotlin/Function1;", "condition", "n", "(Lf2/t0;Ljava/lang/Object;Lz30/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lf2/t0;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@y30.b
public final class b<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, Object> map;

    private /* synthetic */ b(t0 t0Var) {
        this.map = t0Var;
    }

    public static final void a(t0<Object, Object> t0Var, K k11, V v11) {
        int iN = t0Var.n(k11);
        boolean z11 = iN < 0;
        Object obj = z11 ? null : t0Var.values[iN];
        u0.n(obj);
        if (obj != null) {
            if (obj instanceof q0) {
                s.g(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<kotlin.Any>");
                q0 q0Var = (q0) obj;
                q0Var.n(v11);
                v11 = (V) q0Var;
            } else {
                v11 = (V) b1.h(obj, v11);
            }
        }
        if (!z11) {
            t0Var.values[iN] = v11;
            return;
        }
        int i11 = ~iN;
        t0Var.keys[i11] = k11;
        t0Var.values[i11] = v11;
    }

    public static final /* synthetic */ b b(t0 t0Var) {
        return new b(t0Var);
    }

    public static final void c(t0<Object, Object> t0Var) {
        t0Var.k();
    }

    public static /* synthetic */ t0 e(t0 t0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        int i12 = 1;
        if ((i11 & 1) != 0) {
            t0Var = new t0(0, i12, null);
        }
        return d(t0Var);
    }

    public static final boolean f(t0<Object, Object> t0Var, K k11) {
        return t0Var.b(k11);
    }

    public static boolean g(t0<Object, Object> t0Var, Object obj) {
        return (obj instanceof b) && s.e(t0Var, ((b) obj).getMap());
    }

    public static final a1<V> h(t0<Object, Object> t0Var, K k11) {
        Object objE = t0Var.e(k11);
        return objE == null ? b1.f() : objE instanceof q0 ? (a1) objE : b1.i(objE);
    }

    public static int i(t0<Object, Object> t0Var) {
        return t0Var.hashCode();
    }

    public static final boolean j(t0<Object, Object> t0Var) {
        return t0Var.h();
    }

    public static final boolean k(t0<Object, Object> t0Var) {
        return t0Var.i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final V l(t0<Object, Object> t0Var, K k11) {
        V v11 = (V) t0Var.e(k11);
        if (v11 == 0) {
            return null;
        }
        if (!(v11 instanceof q0)) {
            t0Var.u(k11);
            return v11;
        }
        q0 q0Var = (q0) v11;
        V v12 = (V) q0Var.B(0);
        if (q0Var.g()) {
            t0Var.u(k11);
        }
        if (q0Var.get_size() == 1) {
            t0Var.x(k11, q0Var.c());
        }
        return v12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final V m(t0<Object, Object> t0Var, K k11) {
        V v11 = (V) t0Var.e(k11);
        if (v11 == 0) {
            return null;
        }
        if (!(v11 instanceof q0)) {
            t0Var.u(k11);
            return v11;
        }
        q0 q0Var = (q0) v11;
        V v12 = (V) a.b(q0Var);
        s.g(v12, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
        if (q0Var.g()) {
            t0Var.u(k11);
        }
        if (q0Var.get_size() == 1) {
            t0Var.x(k11, q0Var.c());
        }
        return v12;
    }

    public static final void n(t0<Object, Object> t0Var, K k11, l<? super V, Boolean> lVar) {
        Object objE = t0Var.e(k11);
        if (objE != null) {
            if (!(objE instanceof q0)) {
                if (lVar.invoke(objE).booleanValue()) {
                    t0Var.u(k11);
                    return;
                }
                return;
            }
            q0 q0Var = (q0) objE;
            int i11 = q0Var._size;
            Object[] objArr = q0Var.content;
            int i12 = 0;
            f40.g gVarW = k.w(0, i11);
            int first = gVarW.getFirst();
            int last = gVarW.getLast();
            if (first <= last) {
                while (true) {
                    objArr[first - i12] = objArr[first];
                    if (lVar.invoke(objArr[first]).booleanValue()) {
                        i12++;
                    }
                    if (first == last) {
                        break;
                    } else {
                        first++;
                    }
                }
            }
            n.y(objArr, null, i11 - i12, i11);
            q0Var._size -= i12;
            if (q0Var.g()) {
                t0Var.u(k11);
            }
            if (q0Var.get_size() == 0) {
                t0Var.x(k11, q0Var.c());
            }
        }
    }

    public static String o(t0<Object, Object> t0Var) {
        return "MultiValueMap(map=" + t0Var + ')';
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final f2.a1<V> q(f2.t0<java.lang.Object, java.lang.Object> r14) {
        /*
            boolean r0 = r14.h()
            if (r0 == 0) goto Lb
            f2.a1 r14 = f2.b1.f()
            return r14
        Lb:
            f2.q0 r0 = new f2.q0
            r1 = 0
            r2 = 0
            r3 = 1
            r0.<init>(r2, r3, r1)
            java.lang.Object[] r1 = r14.values
            long[] r14 = r14.metadata
            int r3 = r14.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L69
            r4 = r2
        L1d:
            r5 = r14[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L64
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r2
        L37:
            if (r9 >= r7) goto L62
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L5e
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            boolean r11 = r10 instanceof f2.q0
            if (r11 == 0) goto L56
            java.lang.String r11 = "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.collection.MultiValueMap>"
            kotlin.jvm.internal.s.g(r10, r11)
            f2.q0 r10 = (f2.q0) r10
            r0.p(r10)
            goto L5e
        L56:
            java.lang.String r11 = "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap"
            kotlin.jvm.internal.s.g(r10, r11)
            r0.n(r10)
        L5e:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L37
        L62:
            if (r7 != r8) goto L69
        L64:
            if (r4 == r3) goto L69
            int r4 = r4 + 1
            goto L1d
        L69:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.b.q(f2.t0):f2.a1");
    }

    public boolean equals(Object other) {
        return g(this.map, other);
    }

    public int hashCode() {
        return i(this.map);
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final /* synthetic */ t0 getMap() {
        return this.map;
    }

    public String toString() {
        return o(this.map);
    }

    public static <K, V> t0<Object, Object> d(t0<Object, Object> t0Var) {
        return t0Var;
    }
}
