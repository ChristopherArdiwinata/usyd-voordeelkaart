package b4;

import com.adyen.threeds2.R;
import f2.g1;
import f2.t0;
import f2.u0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ScopeMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0081@\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u0001¢\u0006\u0004\b\u000e\u0010\fJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00102\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001c\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\u0088\u0001\u0005\u0092\u0001\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¨\u0006\u001d"}, d2 = {"Lb4/g;", "", "Key", "Scope", "Lf2/t0;", "map", "c", "(Lf2/t0;)Lf2/t0;", "key", "scope", "Ll30/j0;", "a", "(Lf2/t0;Ljava/lang/Object;Ljava/lang/Object;)V", "value", "i", "element", "", "e", "(Lf2/t0;Ljava/lang/Object;)Z", "b", "(Lf2/t0;)V", "g", "(Lf2/t0;Ljava/lang/Object;Ljava/lang/Object;)Z", "h", "(Lf2/t0;Ljava/lang/Object;)V", "", "f", "(Lf2/t0;)I", "size", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@y30.b
public final class g<Key, Scope> {
    public static final void a(t0<Object, Object> t0Var, Key key, Scope scope) {
        int iN = t0Var.n(key);
        int i11 = 0;
        int i12 = 1;
        boolean z11 = iN < 0;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Object obj = z11 ? null : t0Var.values[iN];
        if (obj != null) {
            if (obj instanceof u0) {
                s.g(obj, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                ((u0) obj).h(scope);
            } else if (obj != scope) {
                u0 u0Var = new u0(i11, i12, defaultConstructorMarker);
                s.g(obj, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                u0Var.h(obj);
                u0Var.h(scope);
                scope = (Scope) u0Var;
            }
            scope = (Scope) obj;
        }
        if (!z11) {
            t0Var.values[iN] = scope;
            return;
        }
        int i13 = ~iN;
        t0Var.keys[i13] = key;
        t0Var.values[i13] = scope;
    }

    public static final void b(t0<Object, Object> t0Var) {
        t0Var.k();
    }

    public static /* synthetic */ t0 d(t0 t0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 1) != 0) {
            t0Var = g1.c();
        }
        return c(t0Var);
    }

    public static final boolean e(t0<Object, Object> t0Var, Key key) {
        return t0Var.c(key);
    }

    public static final int f(t0<Object, Object> t0Var) {
        return t0Var.get_size();
    }

    public static final boolean g(t0<Object, Object> t0Var, Key key, Scope scope) {
        Object objE = t0Var.e(key);
        if (objE == null) {
            return false;
        }
        if (!(objE instanceof u0)) {
            if (!s.e(objE, scope)) {
                return false;
            }
            t0Var.u(key);
            return true;
        }
        u0 u0Var = (u0) objE;
        boolean zY = u0Var.y(scope);
        if (zY && u0Var.d()) {
            t0Var.u(key);
        }
        return zY;
    }

    public static final void h(t0<Object, Object> t0Var, Scope scope) {
        boolean zD;
        long[] jArr = t0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        int i14 = (i11 << 3) + i13;
                        Object obj = t0Var.keys[i14];
                        Object obj2 = t0Var.values[i14];
                        if (obj2 instanceof u0) {
                            s.g(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                            u0 u0Var = (u0) obj2;
                            u0Var.y(scope);
                            zD = u0Var.d();
                        } else {
                            zD = obj2 == scope;
                        }
                        if (zD) {
                            t0Var.v(i14);
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    public static final void i(t0<Object, Object> t0Var, Key key, Scope scope) {
        t0Var.x(key, scope);
    }

    public static <Key, Scope> t0<Object, Object> c(t0<Object, Object> t0Var) {
        return t0Var;
    }
}
