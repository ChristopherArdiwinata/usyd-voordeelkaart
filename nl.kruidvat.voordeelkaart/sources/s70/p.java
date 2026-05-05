package s70;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import w70.r2;
import w70.y1;
import w70.z1;

/* JADX INFO: compiled from: SerializersCache.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aC\u0010\f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00050\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\"\"\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e8\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010\"\u001c\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00168\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\"\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00168\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, d2 = {"Lg40/d;", "", "clazz", "", "isNullable", "Ls70/b;", "m", "(Lg40/d;Z)Ls70/b;", "", "Lg40/p;", "types", "Ll30/u;", "n", "(Lg40/d;Ljava/util/List;Z)Ljava/lang/Object;", "Lw70/r2;", "a", "Lw70/r2;", "getSERIALIZERS_CACHE", "()Lw70/r2;", "SERIALIZERS_CACHE", "b", "SERIALIZERS_CACHE_NULLABLE", "Lw70/y1;", "c", "Lw70/y1;", "PARAMETRIZED_SERIALIZERS_CACHE", "d", "PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE", "kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r2<? extends Object> f67358a = w70.o.a(new z30.l() { // from class: s70.j
        @Override // z30.l
        public final Object invoke(Object obj) {
            return p.k((g40.d) obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final r2<Object> f67359b = w70.o.a(new z30.l() { // from class: s70.k
        @Override // z30.l
        public final Object invoke(Object obj) {
            return p.l((g40.d) obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y1<? extends Object> f67360c = w70.o.b(new z30.p() { // from class: s70.l
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return p.g((g40.d) obj, (List) obj2);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final y1<Object> f67361d = w70.o.b(new z30.p() { // from class: s70.m
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return p.i((g40.d) obj, (List) obj2);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final b g(g40.d clazz, final List types) {
        kotlin.jvm.internal.s.i(clazz, "clazz");
        kotlin.jvm.internal.s.i(types, "types");
        List<b<Object>> listG = q.g(z70.d.a(), types, true);
        kotlin.jvm.internal.s.f(listG);
        return q.a(clazz, listG, new z30.a() { // from class: s70.n
            @Override // z30.a
            public final Object invoke() {
                return p.h(types);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g40.e h(List list) {
        return ((g40.p) list.get(0)).getClassifier();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b i(g40.d clazz, final List types) {
        b bVarT;
        kotlin.jvm.internal.s.i(clazz, "clazz");
        kotlin.jvm.internal.s.i(types, "types");
        List<b<Object>> listG = q.g(z70.d.a(), types, true);
        kotlin.jvm.internal.s.f(listG);
        b<? extends Object> bVarA = q.a(clazz, listG, new z30.a() { // from class: s70.o
            @Override // z30.a
            public final Object invoke() {
                return p.j(types);
            }
        });
        if (bVarA == null || (bVarT = t70.a.t(bVarA)) == null) {
            return null;
        }
        return bVarT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g40.e j(List list) {
        return ((g40.p) list.get(0)).getClassifier();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b k(g40.d it) {
        kotlin.jvm.internal.s.i(it, "it");
        b bVarD = q.d(it);
        if (bVarD != null) {
            return bVarD;
        }
        if (z1.l(it)) {
            return new f(it);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b l(g40.d it) {
        b bVarT;
        kotlin.jvm.internal.s.i(it, "it");
        b bVarD = q.d(it);
        if (bVarD == null) {
            bVarD = z1.l(it) ? new f(it) : null;
        }
        if (bVarD == null || (bVarT = t70.a.t(bVarD)) == null) {
            return null;
        }
        return bVarT;
    }

    public static final b<Object> m(g40.d<Object> clazz, boolean z11) {
        kotlin.jvm.internal.s.i(clazz, "clazz");
        if (z11) {
            return f67359b.a(clazz);
        }
        b<? extends Object> bVarA = f67358a.a(clazz);
        if (bVarA != null) {
            return bVarA;
        }
        return null;
    }

    public static final Object n(g40.d<Object> clazz, List<? extends g40.p> types, boolean z11) {
        kotlin.jvm.internal.s.i(clazz, "clazz");
        kotlin.jvm.internal.s.i(types, "types");
        return !z11 ? f67360c.a(clazz, types) : f67361d.a(clazz, types);
    }
}
