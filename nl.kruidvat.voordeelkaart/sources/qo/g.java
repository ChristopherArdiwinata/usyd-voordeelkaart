package qo;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: InternCache.java */
/* JADX INFO: loaded from: classes.dex */
public final class g extends ConcurrentHashMap<String, String> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f63534b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f63535a;

    private g() {
        super(180, 0.8f, 4);
        this.f63535a = new Object();
    }

    public String b(String str) {
        String str2 = get(str);
        if (str2 != null) {
            return str2;
        }
        if (size() >= 180) {
            synchronized (this.f63535a) {
                try {
                    if (size() >= 180) {
                        clear();
                    }
                } finally {
                }
            }
        }
        String strIntern = str.intern();
        put(strIntern, strIntern);
        return strIntern;
    }
}
