package io;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: JsonIgnoreProperties.java */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface p {

    /* JADX INFO: compiled from: JsonIgnoreProperties.java */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected static final a f39836f = new a(Collections.EMPTY_SET, false, false, false, true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Set<String> f39837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final boolean f39838b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final boolean f39839c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final boolean f39840d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final boolean f39841e;

        protected a(Set<String> set, boolean z11, boolean z12, boolean z13, boolean z14) {
            if (set == null) {
                this.f39837a = Collections.EMPTY_SET;
            } else {
                this.f39837a = set;
            }
            this.f39838b = z11;
            this.f39839c = z12;
            this.f39840d = z13;
            this.f39841e = z14;
        }

        private static Set<String> a(String[] strArr) {
            if (strArr == null || strArr.length == 0) {
                return Collections.EMPTY_SET;
            }
            HashSet hashSet = new HashSet(strArr.length);
            for (String str : strArr) {
                hashSet.add(str);
            }
            return hashSet;
        }

        private static boolean b(Set<String> set, boolean z11, boolean z12, boolean z13, boolean z14) {
            a aVar = f39836f;
            if (z11 == aVar.f39838b && z12 == aVar.f39839c && z13 == aVar.f39840d && z14 == aVar.f39841e) {
                return set == null || set.size() == 0;
            }
            return false;
        }

        private static boolean c(a aVar, a aVar2) {
            return aVar.f39838b == aVar2.f39838b && aVar.f39841e == aVar2.f39841e && aVar.f39839c == aVar2.f39839c && aVar.f39840d == aVar2.f39840d && aVar.f39837a.equals(aVar2.f39837a);
        }

        private static Set<String> d(Set<String> set, Set<String> set2) {
            if (set.isEmpty()) {
                return set2;
            }
            if (set2.isEmpty()) {
                return set;
            }
            HashSet hashSet = new HashSet(set.size() + set2.size());
            hashSet.addAll(set);
            hashSet.addAll(set2);
            return hashSet;
        }

        public static a e(Set<String> set, boolean z11, boolean z12, boolean z13, boolean z14) {
            return b(set, z11, z12, z13, z14) ? f39836f : new a(set, z11, z12, z13, z14);
        }

        public static a f() {
            return f39836f;
        }

        public static a i(p pVar) {
            return pVar == null ? f39836f : e(a(pVar.value()), pVar.ignoreUnknown(), pVar.allowGetters(), pVar.allowSetters(), false);
        }

        public static a k(a aVar, a aVar2) {
            return aVar == null ? aVar2 : aVar.l(aVar2);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return obj != null && obj.getClass() == getClass() && c(this, (a) obj);
        }

        public Set<String> g() {
            return this.f39840d ? Collections.EMPTY_SET : this.f39837a;
        }

        public Set<String> h() {
            return this.f39839c ? Collections.EMPTY_SET : this.f39837a;
        }

        public int hashCode() {
            return this.f39837a.size() + (this.f39838b ? 1 : -3) + (this.f39839c ? 3 : -7) + (this.f39840d ? 7 : -11) + (this.f39841e ? 11 : -13);
        }

        public boolean j() {
            return this.f39838b;
        }

        public a l(a aVar) {
            if (aVar != null && aVar != f39836f) {
                if (!aVar.f39841e) {
                    return aVar;
                }
                if (!c(this, aVar)) {
                    return e(d(this.f39837a, aVar.f39837a), this.f39838b || aVar.f39838b, this.f39839c || aVar.f39839c, this.f39840d || aVar.f39840d, true);
                }
            }
            return this;
        }

        public String toString() {
            return String.format("JsonIgnoreProperties.Value(ignored=%s,ignoreUnknown=%s,allowGetters=%s,allowSetters=%s,merge=%s)", this.f39837a, Boolean.valueOf(this.f39838b), Boolean.valueOf(this.f39839c), Boolean.valueOf(this.f39840d), Boolean.valueOf(this.f39841e));
        }
    }

    boolean allowGetters() default false;

    boolean allowSetters() default false;

    boolean ignoreUnknown() default false;

    String[] value() default {};
}
