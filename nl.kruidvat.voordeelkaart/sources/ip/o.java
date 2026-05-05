package ip;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: IgnorePropertiesUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: compiled from: IgnorePropertiesUtil.java */
    public static final class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<String> f39944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<String> f39945b;

        private a(Set<String> set, Set<String> set2) {
            this.f39944a = set == null ? Collections.EMPTY_SET : set;
            this.f39945b = set2;
        }

        public static a a(Set<String> set, Set<String> set2) {
            return new a(set, set2);
        }

        public boolean b(Object obj) {
            Set<String> set = this.f39945b;
            return !(set == null || set.contains(obj)) || this.f39944a.contains(obj);
        }
    }

    public static a a(Set<String> set, Set<String> set2) {
        if (set2 == null && (set == null || set.isEmpty())) {
            return null;
        }
        return a.a(set, set2);
    }

    public static Set<String> b(Set<String> set, Set<String> set2) {
        if (set == null) {
            return set2;
        }
        if (set2 == null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        for (String str : set2) {
            if (set.contains(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    public static boolean c(Object obj, Collection<String> collection, Collection<String> collection2) {
        if (collection == null && collection2 == null) {
            return false;
        }
        return collection2 == null ? collection.contains(obj) : collection == null ? !collection2.contains(obj) : !collection2.contains(obj) || collection.contains(obj);
    }
}
