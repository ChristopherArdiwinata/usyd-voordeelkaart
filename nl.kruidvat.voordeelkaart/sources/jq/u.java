package jq;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f42648a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f42649b = Collections.synchronizedMap(new WeakHashMap());

    private final void f(boolean z11, Status status) {
        HashMap map;
        HashMap map2;
        Map map3 = this.f42648a;
        synchronized (map3) {
            map = new HashMap(map3);
        }
        Map map4 = this.f42649b;
        synchronized (map4) {
            map2 = new HashMap(map4);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z11 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).b(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z11 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((sr.k) entry2.getKey()).d(new ApiException(status));
            }
        }
    }

    final void a(sr.k kVar, boolean z11) {
        this.f42649b.put(kVar, Boolean.valueOf(z11));
        kVar.a().d(new k1(this, kVar));
    }

    final boolean b() {
        return (this.f42648a.isEmpty() && this.f42649b.isEmpty()) ? false : true;
    }

    public final void c() {
        f(false, e.f42538p);
    }

    final void d(int i11, String str) {
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i11 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i11 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (str != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(str);
        }
        f(true, new Status(20, sb2.toString()));
    }

    final /* synthetic */ Map e() {
        return this.f42649b;
    }
}
