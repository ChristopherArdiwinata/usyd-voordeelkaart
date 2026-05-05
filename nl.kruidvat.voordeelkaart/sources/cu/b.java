package cu;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.u3;
import com.google.firebase.f;
import cu.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kq.q;
import mr.c0;
import mr.p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class b implements cu.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile cu.a f22776c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final lr.a f22777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f22778b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@23.0.0 */
    class a implements a.InterfaceC0303a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f22779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f22780b;

        a(b bVar, String str) {
            this.f22779a = str;
            Objects.requireNonNull(bVar);
            this.f22780b = bVar;
        }
    }

    b(lr.a aVar) {
        q.l(aVar);
        this.f22777a = aVar;
        this.f22778b = new ConcurrentHashMap();
    }

    @NonNull
    public static cu.a h(@NonNull f fVar, @NonNull Context context, @NonNull kv.d dVar) {
        q.l(fVar);
        q.l(context);
        q.l(dVar);
        q.l(context.getApplicationContext());
        if (f22776c == null) {
            synchronized (b.class) {
                try {
                    if (f22776c == null) {
                        Bundle bundle = new Bundle(1);
                        if (fVar.u()) {
                            dVar.a(com.google.firebase.b.class, d.f22782a, c.f22781a);
                            bundle.putBoolean("dataCollectionDefaultEnabled", fVar.t());
                        }
                        f22776c = new b(u3.p(context, bundle).q());
                    }
                } finally {
                }
            }
        }
        return f22776c;
    }

    static /* synthetic */ void i(kv.a aVar) {
        boolean z11 = ((com.google.firebase.b) aVar.a()).f18973a;
        synchronized (b.class) {
            ((b) q.l(f22776c)).f22777a.i(z11);
        }
    }

    private final boolean j(@NonNull String str) {
        if (str.isEmpty()) {
            return false;
        }
        Map map = this.f22778b;
        return map.containsKey(str) && map.get(str) != null;
    }

    @Override // cu.a
    public void a(@NonNull a.c cVar) {
        String str;
        int i11 = com.google.firebase.analytics.connector.internal.b.f18963g;
        if (cVar == null || (str = cVar.f22761a) == null || str.isEmpty()) {
            return;
        }
        Object obj = cVar.f22763c;
        if ((obj == null || c0.b(obj) != null) && com.google.firebase.analytics.connector.internal.b.a(str) && com.google.firebase.analytics.connector.internal.b.d(str, cVar.f22762b)) {
            String str2 = cVar.f22771k;
            if (str2 == null || (com.google.firebase.analytics.connector.internal.b.b(str2, cVar.f22772l) && com.google.firebase.analytics.connector.internal.b.e(str, cVar.f22771k, cVar.f22772l))) {
                String str3 = cVar.f22768h;
                if (str3 == null || (com.google.firebase.analytics.connector.internal.b.b(str3, cVar.f22769i) && com.google.firebase.analytics.connector.internal.b.e(str, cVar.f22768h, cVar.f22769i))) {
                    String str4 = cVar.f22766f;
                    if (str4 == null || (com.google.firebase.analytics.connector.internal.b.b(str4, cVar.f22767g) && com.google.firebase.analytics.connector.internal.b.e(str, cVar.f22766f, cVar.f22767g))) {
                        lr.a aVar = this.f22777a;
                        Bundle bundle = new Bundle();
                        String str5 = cVar.f22761a;
                        if (str5 != null) {
                            bundle.putString("origin", str5);
                        }
                        String str6 = cVar.f22762b;
                        if (str6 != null) {
                            bundle.putString("name", str6);
                        }
                        Object obj2 = cVar.f22763c;
                        if (obj2 != null) {
                            p.a(bundle, obj2);
                        }
                        String str7 = cVar.f22764d;
                        if (str7 != null) {
                            bundle.putString("trigger_event_name", str7);
                        }
                        bundle.putLong("trigger_timeout", cVar.f22765e);
                        String str8 = cVar.f22766f;
                        if (str8 != null) {
                            bundle.putString("timed_out_event_name", str8);
                        }
                        Bundle bundle2 = cVar.f22767g;
                        if (bundle2 != null) {
                            bundle.putBundle("timed_out_event_params", bundle2);
                        }
                        String str9 = cVar.f22768h;
                        if (str9 != null) {
                            bundle.putString("triggered_event_name", str9);
                        }
                        Bundle bundle3 = cVar.f22769i;
                        if (bundle3 != null) {
                            bundle.putBundle("triggered_event_params", bundle3);
                        }
                        bundle.putLong("time_to_live", cVar.f22770j);
                        String str10 = cVar.f22771k;
                        if (str10 != null) {
                            bundle.putString("expired_event_name", str10);
                        }
                        Bundle bundle4 = cVar.f22772l;
                        if (bundle4 != null) {
                            bundle.putBundle("expired_event_params", bundle4);
                        }
                        bundle.putLong("creation_timestamp", cVar.f22773m);
                        bundle.putBoolean("active", cVar.f22774n);
                        bundle.putLong("triggered_timestamp", cVar.f22775o);
                        aVar.g(bundle);
                    }
                }
            }
        }
    }

    @Override // cu.a
    public void b(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (com.google.firebase.analytics.connector.internal.b.a(str) && com.google.firebase.analytics.connector.internal.b.b(str2, bundle) && com.google.firebase.analytics.connector.internal.b.e(str, str2, bundle)) {
            if ("clx".equals(str) && "_ae".equals(str2)) {
                bundle.putLong("_r", 1L);
            }
            this.f22777a.e(str, str2, bundle);
        }
    }

    @Override // cu.a
    public void c(@NonNull String str, @NonNull String str2, @NonNull Object obj) {
        if (com.google.firebase.analytics.connector.internal.b.a(str) && com.google.firebase.analytics.connector.internal.b.d(str, str2)) {
            this.f22777a.h(str, str2, obj);
        }
    }

    @Override // cu.a
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        if (str2 == null || com.google.firebase.analytics.connector.internal.b.b(str2, bundle)) {
            this.f22777a.a(str, str2, bundle);
        }
    }

    @Override // cu.a
    @NonNull
    public Map<String, Object> d(boolean z11) {
        return this.f22777a.d(null, null, z11);
    }

    @Override // cu.a
    public int e(@NonNull String str) {
        return this.f22777a.c(str);
    }

    @Override // cu.a
    @NonNull
    public a.InterfaceC0303a f(@NonNull String str, @NonNull a.b bVar) {
        q.l(bVar);
        if (com.google.firebase.analytics.connector.internal.b.a(str) && !j(str)) {
            lr.a aVar = this.f22777a;
            Object dVar = "fiam".equals(str) ? new com.google.firebase.analytics.connector.internal.d(aVar, bVar) : "clx".equals(str) ? new com.google.firebase.analytics.connector.internal.f(aVar, bVar) : null;
            if (dVar != null) {
                this.f22778b.put(str, dVar);
                return new a(this, str);
            }
        }
        return null;
    }

    @Override // cu.a
    @NonNull
    public List<a.c> g(@NonNull String str, @NonNull String str2) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : this.f22777a.b(str, str2)) {
            int i11 = com.google.firebase.analytics.connector.internal.b.f18963g;
            q.l(bundle);
            a.c cVar = new a.c();
            cVar.f22761a = (String) q.l((String) p.b(bundle, "origin", String.class, null));
            cVar.f22762b = (String) q.l((String) p.b(bundle, "name", String.class, null));
            cVar.f22763c = p.b(bundle, "value", Object.class, null);
            cVar.f22764d = (String) p.b(bundle, "trigger_event_name", String.class, null);
            cVar.f22765e = ((Long) p.b(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            cVar.f22766f = (String) p.b(bundle, "timed_out_event_name", String.class, null);
            cVar.f22767g = (Bundle) p.b(bundle, "timed_out_event_params", Bundle.class, null);
            cVar.f22768h = (String) p.b(bundle, "triggered_event_name", String.class, null);
            cVar.f22769i = (Bundle) p.b(bundle, "triggered_event_params", Bundle.class, null);
            cVar.f22770j = ((Long) p.b(bundle, "time_to_live", Long.class, 0L)).longValue();
            cVar.f22771k = (String) p.b(bundle, "expired_event_name", String.class, null);
            cVar.f22772l = (Bundle) p.b(bundle, "expired_event_params", Bundle.class, null);
            cVar.f22774n = ((Boolean) p.b(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            cVar.f22773m = ((Long) p.b(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            cVar.f22775o = ((Long) p.b(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
            arrayList.add(cVar);
        }
        return arrayList;
    }
}
