package io;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: JsonIncludeProperties.java */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface s {

    /* JADX INFO: compiled from: JsonIncludeProperties.java */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected static final a f39848b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Set<String> f39849a;

        protected a(Set<String> set) {
            this.f39849a = set;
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

        private static boolean b(Set<String> set, Set<String> set2) {
            return set == null ? set2 == null : set.equals(set2);
        }

        public static a c() {
            return f39848b;
        }

        public static a d(s sVar) {
            return sVar == null ? f39848b : new a(a(sVar.value()));
        }

        public Set<String> e() {
            return this.f39849a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return obj != null && obj.getClass() == getClass() && b(this.f39849a, ((a) obj).f39849a);
        }

        public int hashCode() {
            Set<String> set = this.f39849a;
            if (set == null) {
                return 0;
            }
            return set.size();
        }

        public String toString() {
            return String.format("JsonIncludeProperties.Value(included=%s)", this.f39849a);
        }
    }

    String[] value() default {};
}
