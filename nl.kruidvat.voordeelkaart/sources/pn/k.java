package pn;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LazyHeaders.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, List<j>> f61703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map<String, String> f61704d;

    /* JADX INFO: compiled from: LazyHeaders.java */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f61705d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Map<String, List<j>> f61706e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f61707a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, List<j>> f61708b = f61706e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f61709c = true;

        static {
            String strB = b();
            f61705d = strB;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strB)) {
                map.put("User-Agent", Collections.singletonList(new b(strB)));
            }
            f61706e = Collections.unmodifiableMap(map);
        }

        static String b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb2 = new StringBuilder(property.length());
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = property.charAt(i11);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append('?');
                }
            }
            return sb2.toString();
        }

        public k a() {
            this.f61707a = true;
            return new k(this.f61708b);
        }
    }

    /* JADX INFO: compiled from: LazyHeaders.java */
    static final class b implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final String f61710a;

        b(@NonNull String str) {
            this.f61710a = str;
        }

        @Override // pn.j
        public String a() {
            return this.f61710a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f61710a.equals(((b) obj).f61710a);
            }
            return false;
        }

        public int hashCode() {
            return this.f61710a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f61710a + "'}";
        }
    }

    k(Map<String, List<j>> map) {
        this.f61703c = Collections.unmodifiableMap(map);
    }

    @NonNull
    private String b(@NonNull List<j> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            String strA = list.get(i11).a();
            if (!TextUtils.isEmpty(strA)) {
                sb2.append(strA);
                if (i11 != list.size() - 1) {
                    sb2.append(',');
                }
            }
        }
        return sb2.toString();
    }

    private Map<String, String> c() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<j>> entry : this.f61703c.entrySet()) {
            String strB = b(entry.getValue());
            if (!TextUtils.isEmpty(strB)) {
                map.put(entry.getKey(), strB);
            }
        }
        return map;
    }

    @Override // pn.i
    public Map<String, String> a() {
        if (this.f61704d == null) {
            synchronized (this) {
                try {
                    if (this.f61704d == null) {
                        this.f61704d = Collections.unmodifiableMap(c());
                    }
                } finally {
                }
            }
        }
        return this.f61704d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f61703c.equals(((k) obj).f61703c);
        }
        return false;
    }

    public int hashCode() {
        return this.f61703c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f61703c + '}';
    }
}
