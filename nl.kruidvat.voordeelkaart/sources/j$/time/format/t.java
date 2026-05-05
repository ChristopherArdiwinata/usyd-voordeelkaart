package j$.time.format;

import java.lang.ref.SoftReference;
import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Map f40673i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f40674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f40675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f40676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f40677h;

    public t(e0 e0Var, boolean z11) {
        super(j$.time.temporal.p.f40748e, "ZoneText(" + e0Var + ")");
        this.f40676g = new HashMap();
        this.f40677h = new HashMap();
        Objects.requireNonNull(e0Var, "textStyle");
        this.f40674e = e0Var;
        this.f40675f = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f4  */
    @Override // j$.time.format.s, j$.time.format.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean y(j$.time.format.x r14, java.lang.StringBuilder r15) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.t.y(j$.time.format.x, java.lang.StringBuilder):boolean");
    }

    @Override // j$.time.format.s
    public final m a(u uVar) {
        m mVar;
        if (this.f40674e == e0.NARROW) {
            return super.a(uVar);
        }
        Locale locale = uVar.f40678a.f40590b;
        boolean z11 = uVar.f40679b;
        Set set = j$.time.zone.i.f40814d;
        int size = set.size();
        Map map = z11 ? this.f40676g : this.f40677h;
        Map.Entry entry = (Map.Entry) map.get(locale);
        if (entry != null && ((Integer) entry.getKey()).intValue() == size && (mVar = (m) ((SoftReference) entry.getValue()).get()) != null) {
            return mVar;
        }
        m mVar2 = uVar.f40679b ? new m("", null, null) : new l("", null, null);
        for (String[] strArr : DateFormatSymbols.getInstance(locale).getZoneStrings()) {
            String str = strArr[0];
            if (set.contains(str)) {
                mVar2.a(str, str);
                HashMap map2 = (HashMap) f0.f40629d;
                String str2 = (String) map2.get(str);
                if (str2 == null) {
                    HashMap map3 = (HashMap) f0.f40632g;
                    if (map3.containsKey(str)) {
                        str = (String) map3.get(str);
                        str2 = (String) map2.get(str);
                    }
                }
                if (str2 != null) {
                    Map map4 = (Map) ((HashMap) f0.f40631f).get(str2);
                    str = (map4 == null || !map4.containsKey(locale.getCountry())) ? (String) ((HashMap) f0.f40630e).get(str2) : (String) map4.get(locale.getCountry());
                }
                HashMap map5 = (HashMap) f0.f40632g;
                if (map5.containsKey(str)) {
                    str = (String) map5.get(str);
                }
                for (int i11 = this.f40674e == e0.FULL ? 1 : 2; i11 < strArr.length; i11 += 2) {
                    mVar2.a(strArr[i11], str);
                }
            }
        }
        map.put(locale, new AbstractMap.SimpleImmutableEntry(Integer.valueOf(size), new SoftReference(mVar2)));
        return mVar2;
    }
}
