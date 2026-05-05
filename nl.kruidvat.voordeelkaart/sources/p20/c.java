package p20;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Encoding.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Map<Integer, String> f60113a = new HashMap(250);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Map<String, Integer> f60114b = new HashMap(250);

    public static c d(g20.i iVar) {
        if (g20.i.Q9.equals(iVar)) {
            return h.f60127d;
        }
        if (g20.i.f31099tb.equals(iVar)) {
            return k.f60131d;
        }
        if (g20.i.f30908c7.equals(iVar)) {
            return g.f60125d;
        }
        if (g20.i.f30898b7.equals(iVar)) {
            return e.f60121d;
        }
        return null;
    }

    protected void a(int i11, String str) {
        this.f60113a.put(Integer.valueOf(i11), str);
        if (this.f60114b.containsKey(str)) {
            return;
        }
        this.f60114b.put(str, Integer.valueOf(i11));
    }

    public boolean b(String str) {
        return this.f60114b.containsKey(str);
    }

    public Map<Integer, String> c() {
        return Collections.unmodifiableMap(this.f60113a);
    }

    public String e(int i11) {
        String str = this.f60113a.get(Integer.valueOf(i11));
        return str != null ? str : ".notdef";
    }

    public Map<String, Integer> f() {
        return Collections.unmodifiableMap(this.f60114b);
    }

    protected void g(int i11, String str) {
        Integer num;
        String str2 = this.f60113a.get(Integer.valueOf(i11));
        if (str2 != null && (num = this.f60114b.get(str2)) != null && num.intValue() == i11) {
            this.f60114b.remove(str2);
        }
        this.f60114b.put(str, Integer.valueOf(i11));
        this.f60113a.put(Integer.valueOf(i11), str);
    }
}
