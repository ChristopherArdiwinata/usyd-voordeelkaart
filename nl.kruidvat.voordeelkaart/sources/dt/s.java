package dt;

import java.util.Map;

/* JADX INFO: compiled from: Maps.java */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Maps.java */
    private static abstract class a implements ct.g<Map.Entry<?, ?>, Object> {
        public static final a KEY = new C0346a("KEY", 0);
        public static final a VALUE = new b("VALUE", 1);
        private static final /* synthetic */ a[] $VALUES = a();

        /* JADX INFO: renamed from: dt.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Maps.java */
        enum C0346a extends a {
            C0346a(String str, int i11) {
                super(str, i11, null);
            }

            @Override // ct.g
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        /* JADX INFO: compiled from: Maps.java */
        enum b extends a {
            b(String str, int i11) {
                super(str, i11, null);
            }

            @Override // ct.g
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        private a(String str, int i11) {
        }

        private static /* synthetic */ a[] a() {
            return new a[]{KEY, VALUE};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        /* synthetic */ a(String str, int i11, r rVar) {
            this(str, i11);
        }
    }

    static boolean a(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    static String b(Map<?, ?> map) {
        StringBuilder sbA = e.a(map.size());
        sbA.append('{');
        boolean z11 = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z11) {
                sbA.append(", ");
            }
            sbA.append(entry.getKey());
            sbA.append('=');
            sbA.append(entry.getValue());
            z11 = false;
        }
        sbA.append('}');
        return sbA.toString();
    }

    static <V> ct.g<Map.Entry<?, V>, V> c() {
        return a.VALUE;
    }
}
