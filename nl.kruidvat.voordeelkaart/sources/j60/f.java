package j60;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import l30.j0;
import x60.r;

/* JADX INFO: compiled from: LockBasedStorageManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class f implements j60.n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f41431d = r.j1(f.class.getCanonicalName(), ".", "");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j60.n f41432e = new a("NO_LOCKS", InterfaceC0580f.f41441a, j60.e.f41430b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final j60.k f41433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0580f f41434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f41435c;

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    static class a extends f {
        a(String str, InterfaceC0580f interfaceC0580f, j60.k kVar) {
            super(str, interfaceC0580f, kVar, null);
        }

        private static /* synthetic */ void j(int i11) {
            String str = i11 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i11 != 1 ? 3 : 2];
            if (i11 != 1) {
                objArr[0] = "source";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            }
            if (i11 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            } else {
                objArr[1] = "recursionDetectedDefault";
            }
            if (i11 != 1) {
                objArr[2] = "recursionDetectedDefault";
            }
            String str2 = String.format(str, objArr);
            if (i11 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // j60.f
        protected <K, V> o<V> p(String str, K k11) {
            if (str == null) {
                j(0);
            }
            o<V> oVarA = o.a();
            if (oVarA == null) {
                j(1);
            }
            return oVarA;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    class b<T> extends j<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f41436d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f fVar, z30.a aVar, Object obj) {
            super(fVar, aVar);
            this.f41436d = obj;
        }

        private static /* synthetic */ void a(int i11) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"));
        }

        @Override // j60.f.h
        protected o<T> c(boolean z11) {
            o<T> oVarD = o.d(this.f41436d);
            if (oVarD == null) {
                a(0);
            }
            return oVarD;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    class c<T> extends k<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l f41438e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l f41439f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(f fVar, z30.a aVar, z30.l lVar, z30.l lVar2) {
            super(fVar, aVar);
            this.f41438e = lVar;
            this.f41439f = lVar2;
        }

        private static /* synthetic */ void a(int i11) {
            String str = i11 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[i11 != 2 ? 2 : 3];
            if (i11 != 2) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            } else {
                objArr[0] = "value";
            }
            if (i11 != 2) {
                objArr[1] = "recursionDetected";
            } else {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            }
            if (i11 == 2) {
                objArr[2] = "doPostCompute";
            }
            String str2 = String.format(str, objArr);
            if (i11 == 2) {
                throw new IllegalArgumentException(str2);
            }
        }

        @Override // j60.f.h
        protected o<T> c(boolean z11) {
            z30.l lVar = this.f41438e;
            if (lVar == null) {
                o<T> oVarC = super.c(z11);
                if (oVarC == null) {
                    a(0);
                }
                return oVarC;
            }
            o<T> oVarD = o.d(lVar.invoke(Boolean.valueOf(z11)));
            if (oVarD == null) {
                a(1);
            }
            return oVarD;
        }

        @Override // j60.f.i
        protected void d(T t11) {
            if (t11 == null) {
                a(2);
            }
            this.f41439f.invoke(t11);
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class d<K, V> extends e<K, V> implements j60.a<K, V> {
        /* synthetic */ d(f fVar, ConcurrentMap concurrentMap, a aVar) {
            this(fVar, concurrentMap);
        }

        private static /* synthetic */ void b(int i11) {
            String str = i11 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i11 != 3 ? 3 : 2];
            if (i11 == 1) {
                objArr[0] = "map";
            } else if (i11 == 2) {
                objArr[0] = "computation";
            } else if (i11 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i11 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i11 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i11 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // j60.f.e, j60.a
        public V a(K k11, z30.a<? extends V> aVar) {
            if (aVar == null) {
                b(2);
            }
            V v11 = (V) super.a(k11, aVar);
            if (v11 == null) {
                b(3);
            }
            return v11;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private d(f fVar, ConcurrentMap<g<K, V>, Object> concurrentMap) {
            super(fVar, concurrentMap, null);
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class e<K, V> extends l<g<K, V>, V> implements j60.b<K, V> {

        /* JADX INFO: compiled from: LockBasedStorageManager.java */
        class a implements z30.l<g<K, V>, V> {
            a() {
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public V invoke(g<K, V> gVar) {
                return (V) ((g) gVar).f41443b.invoke();
            }
        }

        /* synthetic */ e(f fVar, ConcurrentMap concurrentMap, a aVar) {
            this(fVar, concurrentMap);
        }

        private static /* synthetic */ void b(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "map";
            } else if (i11 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computation";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            if (i11 != 2) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "computeIfAbsent";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public V a(K k11, z30.a<? extends V> aVar) {
            if (aVar == null) {
                b(2);
            }
            return invoke(new g(k11, aVar));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private e(f fVar, ConcurrentMap<g<K, V>, Object> concurrentMap) {
            super(fVar, concurrentMap, new a());
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
        }
    }

    /* JADX INFO: renamed from: j60.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public interface InterfaceC0580f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final InterfaceC0580f f41441a = new a();

        /* JADX INFO: renamed from: j60.f$f$a */
        /* JADX INFO: compiled from: LockBasedStorageManager.java */
        static class a implements InterfaceC0580f {
            a() {
            }

            private static /* synthetic */ void b(int i11) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
            }

            @Override // j60.f.InterfaceC0580f
            public RuntimeException a(Throwable th2) {
                if (th2 == null) {
                    b(0);
                }
                throw u60.c.b(th2);
            }
        }

        RuntimeException a(Throwable th2);
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class g<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f41442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z30.a<? extends V> f41443b;

        public g(K k11, z30.a<? extends V> aVar) {
            this.f41442a = k11;
            this.f41443b = aVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f41442a.equals(((g) obj).f41442a);
        }

        public int hashCode() {
            return this.f41442a.hashCode();
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static abstract class i<T> extends h<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile j60.l<T> f41447d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(f fVar, z30.a<? extends T> aVar) {
            super(fVar, aVar);
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
            this.f41447d = null;
        }

        private static /* synthetic */ void a(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computable";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // j60.f.h
        protected final void b(T t11) {
            this.f41447d = new j60.l<>(t11);
            try {
                d(t11);
            } finally {
                this.f41447d = null;
            }
        }

        protected abstract void d(T t11);

        @Override // j60.f.h, z30.a
        public T invoke() {
            j60.l<T> lVar = this.f41447d;
            return (lVar == null || !lVar.b()) ? (T) super.invoke() : lVar.a();
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class j<T> extends h<T> implements j60.i<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(f fVar, z30.a<? extends T> aVar) {
            super(fVar, aVar);
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
        }

        private static /* synthetic */ void a(int i11) {
            String str = i11 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i11 != 2 ? 3 : 2];
            if (i11 == 1) {
                objArr[0] = "computable";
            } else if (i11 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i11 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i11 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // j60.f.h, z30.a
        public T invoke() {
            T t11 = (T) super.invoke();
            if (t11 == null) {
                a(2);
            }
            return t11;
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static abstract class k<T> extends i<T> implements j60.i<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(f fVar, z30.a<? extends T> aVar) {
            super(fVar, aVar);
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
        }

        private static /* synthetic */ void a(int i11) {
            String str = i11 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i11 != 2 ? 3 : 2];
            if (i11 == 1) {
                objArr[0] = "computable";
            } else if (i11 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i11 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i11 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // j60.f.i, j60.f.h, z30.a
        public T invoke() {
            T t11 = (T) super.invoke();
            if (t11 == null) {
                a(2);
            }
            return t11;
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class l<K, V> implements j60.h<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f41448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ConcurrentMap<K, Object> f41449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final z30.l<? super K, ? extends V> f41450c;

        public l(f fVar, ConcurrentMap<K, Object> concurrentMap, z30.l<? super K, ? extends V> lVar) {
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
            if (lVar == null) {
                b(2);
            }
            this.f41448a = fVar;
            this.f41449b = concurrentMap;
            this.f41450c = lVar;
        }

        private static /* synthetic */ void b(int i11) {
            String str = (i11 == 3 || i11 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i11 == 3 || i11 == 4) ? 2 : 3];
            if (i11 == 1) {
                objArr[0] = "map";
            } else if (i11 == 2) {
                objArr[0] = "compute";
            } else if (i11 == 3 || i11 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i11 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i11 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i11 != 3 && i11 != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 != 3 && i11 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        private AssertionError c(K k11, Object obj) {
            return (AssertionError) f.q(new AssertionError("Inconsistent key detected. " + n.COMPUTING + " is expected, was: " + obj + ", most probably race condition detected on input " + k11 + " under " + this.f41448a));
        }

        private AssertionError d(K k11, Object obj) {
            AssertionError assertionError = (AssertionError) f.q(new AssertionError("Race condition detected on input " + k11 + ". Old value is " + obj + " under " + this.f41448a));
            if (assertionError == null) {
                b(4);
            }
            return assertionError;
        }

        private AssertionError h(K k11, Throwable th2) {
            return (AssertionError) f.q(new AssertionError("Unable to remove " + k11 + " under " + this.f41448a, th2));
        }

        protected o<V> e(K k11, boolean z11) {
            o<V> oVarP = this.f41448a.p("", k11);
            if (oVarP == null) {
                b(3);
            }
            return oVarP;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[Catch: all -> 0x003b, PHI: r0
          0x003e: PHI (r0v8 java.lang.Object) = (r0v7 java.lang.Object), (r0v21 java.lang.Object) binds: [B:10:0x0020, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
        @Override // z30.l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public V invoke(K r6) {
            /*
                Method dump skipped, instruction units count: 219
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: j60.f.l.invoke(java.lang.Object):java.lang.Object");
        }

        @Override // j60.h
        public boolean x(K k11) {
            Object obj = this.f41449b.get(k11);
            return (obj == null || obj == n.COMPUTING) ? false : true;
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class m<K, V> extends l<K, V> implements j60.g<K, V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(f fVar, ConcurrentMap<K, Object> concurrentMap, z30.l<? super K, ? extends V> lVar) {
            super(fVar, concurrentMap, lVar);
            if (fVar == null) {
                b(0);
            }
            if (concurrentMap == null) {
                b(1);
            }
            if (lVar == null) {
                b(2);
            }
        }

        private static /* synthetic */ void b(int i11) {
            String str = i11 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i11 != 3 ? 3 : 2];
            if (i11 == 1) {
                objArr[0] = "map";
            } else if (i11 == 2) {
                objArr[0] = "compute";
            } else if (i11 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            }
            if (i11 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            } else {
                objArr[1] = "invoke";
            }
            if (i11 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // j60.f.l, z30.l
        public V invoke(K k11) {
            V v11 = (V) super.invoke(k11);
            if (v11 == null) {
                b(3);
            }
            return v11;
        }
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private enum n {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f41451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f41452b;

        private o(T t11, boolean z11) {
            this.f41451a = t11;
            this.f41452b = z11;
        }

        public static <T> o<T> a() {
            return new o<>(null, true);
        }

        public static <T> o<T> d(T t11) {
            return new o<>(t11, false);
        }

        public T b() {
            return this.f41451a;
        }

        public boolean c() {
            return this.f41452b;
        }

        public String toString() {
            return c() ? "FALL_THROUGH" : String.valueOf(this.f41451a);
        }
    }

    /* synthetic */ f(String str, InterfaceC0580f interfaceC0580f, j60.k kVar, a aVar) {
        this(str, interfaceC0580f, kVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void j(int r13) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j60.f.j(int):void");
    }

    private static <K> ConcurrentMap<K, Object> m() {
        return new ConcurrentHashMap(3, 1.0f, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends Throwable> T q(T t11) {
        if (t11 == null) {
            j(36);
        }
        StackTraceElement[] stackTrace = t11.getStackTrace();
        int length = stackTrace.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                i11 = -1;
                break;
            }
            if (!stackTrace[i11].getClassName().startsWith(f41431d)) {
                break;
            }
            i11++;
        }
        List listSubList = Arrays.asList(stackTrace).subList(i11, length);
        t11.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
        return t11;
    }

    @Override // j60.n
    public <T> j60.i<T> a(z30.a<? extends T> aVar, z30.l<? super Boolean, ? extends T> lVar, z30.l<? super T, j0> lVar2) {
        if (aVar == null) {
            j(28);
        }
        if (lVar2 == null) {
            j(29);
        }
        return new c(this, aVar, lVar, lVar2);
    }

    @Override // j60.n
    public <K, V> j60.a<K, V> b() {
        return new d(this, m(), null);
    }

    @Override // j60.n
    public <K, V> j60.g<K, V> c(z30.l<? super K, ? extends V> lVar) {
        if (lVar == null) {
            j(9);
        }
        j60.g<K, V> gVarN = n(lVar, m());
        if (gVarN == null) {
            j(10);
        }
        return gVarN;
    }

    @Override // j60.n
    public <T> j60.i<T> d(z30.a<? extends T> aVar, T t11) {
        if (aVar == null) {
            j(26);
        }
        if (t11 == null) {
            j(27);
        }
        return new b(this, aVar, t11);
    }

    @Override // j60.n
    public <T> T e(z30.a<? extends T> aVar) {
        if (aVar == null) {
            j(34);
        }
        this.f41433a.lock();
        try {
            return aVar.invoke();
        } finally {
        }
    }

    @Override // j60.n
    public <T> j60.i<T> f(z30.a<? extends T> aVar) {
        if (aVar == null) {
            j(23);
        }
        return new j(this, aVar);
    }

    @Override // j60.n
    public <K, V> j60.b<K, V> g() {
        return new e(this, m(), null);
    }

    @Override // j60.n
    public <T> j60.j<T> h(z30.a<? extends T> aVar) {
        if (aVar == null) {
            j(30);
        }
        return new h(this, aVar);
    }

    @Override // j60.n
    public <K, V> j60.h<K, V> i(z30.l<? super K, ? extends V> lVar) {
        if (lVar == null) {
            j(19);
        }
        j60.h<K, V> hVarO = o(lVar, m());
        if (hVarO == null) {
            j(20);
        }
        return hVarO;
    }

    public <K, V> j60.g<K, V> n(z30.l<? super K, ? extends V> lVar, ConcurrentMap<K, Object> concurrentMap) {
        if (lVar == null) {
            j(14);
        }
        if (concurrentMap == null) {
            j(15);
        }
        return new m(this, concurrentMap, lVar);
    }

    public <K, V> j60.h<K, V> o(z30.l<? super K, ? extends V> lVar, ConcurrentMap<K, Object> concurrentMap) {
        if (lVar == null) {
            j(21);
        }
        if (concurrentMap == null) {
            j(22);
        }
        return new l(this, concurrentMap, lVar);
    }

    protected <K, V> o<V> p(String str, K k11) {
        String str2;
        if (str == null) {
            j(35);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Recursion detected ");
        sb2.append(str);
        if (k11 == null) {
            str2 = "";
        } else {
            str2 = "on input: " + k11;
        }
        sb2.append(str2);
        sb2.append(" under ");
        sb2.append(this);
        throw ((AssertionError) q(new AssertionError(sb2.toString())));
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " (" + this.f41435c + ")";
    }

    private f(String str, InterfaceC0580f interfaceC0580f, j60.k kVar) {
        if (str == null) {
            j(4);
        }
        if (interfaceC0580f == null) {
            j(5);
        }
        if (kVar == null) {
            j(6);
        }
        this.f41433a = kVar;
        this.f41434b = interfaceC0580f;
        this.f41435c = str;
    }

    public f(String str) {
        this(str, (Runnable) null, (z30.l<InterruptedException, j0>) null);
    }

    public f(String str, Runnable runnable, z30.l<InterruptedException, j0> lVar) {
        this(str, InterfaceC0580f.f41441a, j60.k.f41453a.a(runnable, lVar));
    }

    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    private static class h<T> implements j60.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f41444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z30.a<? extends T> f41445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile Object f41446c;

        public h(f fVar, z30.a<? extends T> aVar) {
            if (fVar == null) {
                a(0);
            }
            if (aVar == null) {
                a(1);
            }
            this.f41446c = n.NOT_COMPUTED;
            this.f41444a = fVar;
            this.f41445b = aVar;
        }

        private static /* synthetic */ void a(int i11) {
            String str = (i11 == 2 || i11 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i11 == 2 || i11 == 3) ? 2 : 3];
            if (i11 == 1) {
                objArr[0] = "computable";
            } else if (i11 == 2 || i11 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i11 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i11 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i11 != 2 && i11 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 != 2 && i11 != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        protected o<T> c(boolean z11) {
            o<T> oVarP = this.f41444a.p("in a lazy value", null);
            if (oVarP == null) {
                a(2);
            }
            return oVarP;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x003e A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        @Override // z30.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public T invoke() {
            /*
                r4 = this;
                java.lang.Object r0 = r4.f41446c
                boolean r1 = r0 instanceof j60.f.n
                if (r1 != 0) goto Lb
                java.lang.Object r0 = kotlin.reflect.jvm.internal.impl.utils.WrappedValues.f(r0)
                return r0
            Lb:
                j60.f r0 = r4.f41444a
                j60.k r0 = r0.f41433a
                r0.lock()
                java.lang.Object r0 = r4.f41446c     // Catch: java.lang.Throwable -> L24
                boolean r1 = r0 instanceof j60.f.n     // Catch: java.lang.Throwable -> L24
                if (r1 != 0) goto L26
                java.lang.Object r0 = kotlin.reflect.jvm.internal.impl.utils.WrappedValues.f(r0)     // Catch: java.lang.Throwable -> L24
            L1c:
                j60.f r1 = r4.f41444a
                j60.k r1 = r1.f41433a
                r1.unlock()
                return r0
            L24:
                r0 = move-exception
                goto L85
            L26:
                j60.f$n r1 = j60.f.n.COMPUTING     // Catch: java.lang.Throwable -> L24
                if (r0 != r1) goto L3e
                j60.f$n r2 = j60.f.n.RECURSION_WAS_DETECTED     // Catch: java.lang.Throwable -> L24
                r4.f41446c = r2     // Catch: java.lang.Throwable -> L24
                r2 = 1
                j60.f$o r2 = r4.c(r2)     // Catch: java.lang.Throwable -> L24
                boolean r3 = r2.c()     // Catch: java.lang.Throwable -> L24
                if (r3 != 0) goto L3e
                java.lang.Object r0 = r2.b()     // Catch: java.lang.Throwable -> L24
                goto L1c
            L3e:
                j60.f$n r2 = j60.f.n.RECURSION_WAS_DETECTED     // Catch: java.lang.Throwable -> L24
                if (r0 != r2) goto L52
                r0 = 0
                j60.f$o r0 = r4.c(r0)     // Catch: java.lang.Throwable -> L24
                boolean r2 = r0.c()     // Catch: java.lang.Throwable -> L24
                if (r2 != 0) goto L52
                java.lang.Object r0 = r0.b()     // Catch: java.lang.Throwable -> L24
                goto L1c
            L52:
                r4.f41446c = r1     // Catch: java.lang.Throwable -> L24
                z30.a<? extends T> r0 = r4.f41445b     // Catch: java.lang.Throwable -> L60
                java.lang.Object r0 = r0.invoke()     // Catch: java.lang.Throwable -> L60
                r4.b(r0)     // Catch: java.lang.Throwable -> L60
                r4.f41446c = r0     // Catch: java.lang.Throwable -> L60
                goto L1c
            L60:
                r0 = move-exception
                boolean r1 = u60.c.a(r0)     // Catch: java.lang.Throwable -> L24
                if (r1 != 0) goto L7e
                java.lang.Object r1 = r4.f41446c     // Catch: java.lang.Throwable -> L24
                j60.f$n r2 = j60.f.n.COMPUTING     // Catch: java.lang.Throwable -> L24
                if (r1 != r2) goto L73
                java.lang.Object r1 = kotlin.reflect.jvm.internal.impl.utils.WrappedValues.c(r0)     // Catch: java.lang.Throwable -> L24
                r4.f41446c = r1     // Catch: java.lang.Throwable -> L24
            L73:
                j60.f r1 = r4.f41444a     // Catch: java.lang.Throwable -> L24
                j60.f$f r1 = j60.f.k(r1)     // Catch: java.lang.Throwable -> L24
                java.lang.RuntimeException r0 = r1.a(r0)     // Catch: java.lang.Throwable -> L24
                throw r0     // Catch: java.lang.Throwable -> L24
            L7e:
                j60.f$n r1 = j60.f.n.NOT_COMPUTED     // Catch: java.lang.Throwable -> L24
                r4.f41446c = r1     // Catch: java.lang.Throwable -> L24
                java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0     // Catch: java.lang.Throwable -> L24
                throw r0     // Catch: java.lang.Throwable -> L24
            L85:
                j60.f r1 = r4.f41444a
                j60.k r1 = r1.f41433a
                r1.unlock()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: j60.f.h.invoke():java.lang.Object");
        }

        public boolean k() {
            return (this.f41446c == n.NOT_COMPUTED || this.f41446c == n.COMPUTING) ? false : true;
        }

        protected void b(T t11) {
        }
    }
}
