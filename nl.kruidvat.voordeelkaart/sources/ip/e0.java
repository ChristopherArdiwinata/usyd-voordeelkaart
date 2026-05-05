package ip;

import java.io.Serializable;

/* JADX INFO: compiled from: ViewMatcher.java */
/* JADX INFO: loaded from: classes4.dex */
public class e0 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final e0 f39913a = new e0();

    /* JADX INFO: compiled from: ViewMatcher.java */
    private static final class a extends e0 implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<?>[] f39914b;

        public a(Class<?>[] clsArr) {
            this.f39914b = clsArr;
        }

        @Override // ip.e0
        public boolean b(Class<?> cls) {
            int length = this.f39914b.length;
            for (int i11 = 0; i11 < length; i11++) {
                Class<?> cls2 = this.f39914b[i11];
                if (cls == cls2 || cls2.isAssignableFrom(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: ViewMatcher.java */
    private static final class b extends e0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<?> f39915b;

        public b(Class<?> cls) {
            this.f39915b = cls;
        }

        @Override // ip.e0
        public boolean b(Class<?> cls) {
            Class<?> cls2 = this.f39915b;
            return cls == cls2 || cls2.isAssignableFrom(cls);
        }
    }

    public static e0 a(Class<?>[] clsArr) {
        if (clsArr == null) {
            return f39913a;
        }
        int length = clsArr.length;
        return length != 0 ? length != 1 ? new a(clsArr) : new b(clsArr[0]) : f39913a;
    }

    public boolean b(Class<?> cls) {
        return false;
    }
}
