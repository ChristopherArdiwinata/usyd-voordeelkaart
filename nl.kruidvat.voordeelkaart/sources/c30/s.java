package c30;

import c30.j;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: DecompressorRegistry.java */
/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final ct.h f12231c = ct.h.e(',');

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final s f12232d = a().f(new j.a(), true).f(j.b.f12189a, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f12233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f12234b;

    /* JADX INFO: compiled from: DecompressorRegistry.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final r f12235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f12236b;

        a(r rVar, boolean z11) {
            this.f12235a = (r) ct.o.o(rVar, "decompressor");
            this.f12236b = z11;
        }
    }

    private s(r rVar, boolean z11, s sVar) {
        String messageEncoding = rVar.getMessageEncoding();
        ct.o.e(!messageEncoding.contains(","), "Comma is currently not allowed in message encoding");
        int size = sVar.f12233a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(sVar.f12233a.containsKey(rVar.getMessageEncoding()) ? size : size + 1);
        for (a aVar : sVar.f12233a.values()) {
            String messageEncoding2 = aVar.f12235a.getMessageEncoding();
            if (!messageEncoding2.equals(messageEncoding)) {
                linkedHashMap.put(messageEncoding2, new a(aVar.f12235a, aVar.f12236b));
            }
        }
        linkedHashMap.put(messageEncoding, new a(rVar, z11));
        this.f12233a = Collections.unmodifiableMap(linkedHashMap);
        this.f12234b = f12231c.c(b()).getBytes(Charset.forName("US-ASCII"));
    }

    public static s a() {
        return new s();
    }

    public static s c() {
        return f12232d;
    }

    public Set<String> b() {
        HashSet hashSet = new HashSet(this.f12233a.size());
        for (Map.Entry<String, a> entry : this.f12233a.entrySet()) {
            if (entry.getValue().f12236b) {
                hashSet.add(entry.getKey());
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    byte[] d() {
        return this.f12234b;
    }

    public r e(String str) {
        a aVar = this.f12233a.get(str);
        if (aVar != null) {
            return aVar.f12235a;
        }
        return null;
    }

    public s f(r rVar, boolean z11) {
        return new s(rVar, z11, this);
    }

    private s() {
        this.f12233a = new LinkedHashMap(0);
        this.f12234b = new byte[0];
    }
}
