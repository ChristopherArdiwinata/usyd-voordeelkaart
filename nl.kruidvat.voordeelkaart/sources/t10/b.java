package t10;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: CFFCharset.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f70362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, Integer> f70363b = new HashMap(250);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Integer, Integer> f70364c = new HashMap(250);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, Integer> f70365d = new HashMap(250);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Integer, Integer> f70366e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Integer, String> f70367f = new HashMap(250);

    b(boolean z11) {
        this.f70362a = z11;
    }

    public void a(int i11, int i12) {
        if (!this.f70362a) {
            throw new IllegalStateException("Not a CIDFont");
        }
        this.f70363b.put(Integer.valueOf(i12), Integer.valueOf(i11));
        this.f70366e.put(Integer.valueOf(i11), Integer.valueOf(i12));
    }

    public void b(int i11, int i12, String str) {
        if (this.f70362a) {
            throw new IllegalStateException("Not a Type 1-equivalent font");
        }
        this.f70363b.put(Integer.valueOf(i12), Integer.valueOf(i11));
        this.f70364c.put(Integer.valueOf(i11), Integer.valueOf(i12));
        this.f70365d.put(str, Integer.valueOf(i12));
        this.f70367f.put(Integer.valueOf(i11), str);
    }

    public int c(int i11) {
        if (!this.f70362a) {
            throw new IllegalStateException("Not a CIDFont");
        }
        Integer num = this.f70363b.get(Integer.valueOf(i11));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    int d(int i11) {
        if (this.f70362a) {
            throw new IllegalStateException("Not a Type 1-equivalent font");
        }
        Integer num = this.f70363b.get(Integer.valueOf(i11));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    int e(String str) {
        if (this.f70362a) {
            throw new IllegalStateException("Not a Type 1-equivalent font");
        }
        Integer num = this.f70365d.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    int f(int i11) {
        if (this.f70362a) {
            throw new IllegalStateException("Not a Type 1-equivalent font");
        }
        Integer num = this.f70364c.get(Integer.valueOf(i11));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public boolean g() {
        return this.f70362a;
    }
}
