package v10;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Encoding.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Map<Integer, String> f77141a = new HashMap(250);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Map<String, Integer> f77142b = new HashMap(250);

    protected void a(int i11, String str) {
        this.f77141a.put(Integer.valueOf(i11), str);
        this.f77142b.put(str, Integer.valueOf(i11));
    }

    public Map<Integer, String> b() {
        return Collections.unmodifiableMap(this.f77141a);
    }

    public String c(int i11) {
        String str = this.f77141a.get(Integer.valueOf(i11));
        return str != null ? str : ".notdef";
    }
}
