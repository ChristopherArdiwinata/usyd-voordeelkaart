package cu;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
/* JADX INFO: loaded from: classes4.dex */
public interface a {

    /* JADX INFO: renamed from: cu.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
    public interface InterfaceC0303a {
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
    public interface b {
        void a(int i11, Bundle bundle);
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public String f22761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public String f22762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f22763c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f22764d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f22765e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f22766f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Bundle f22767g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f22768h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Bundle f22769i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f22770j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f22771k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Bundle f22772l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f22773m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f22774n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public long f22775o;
    }

    void a(@NonNull c cVar);

    void b(@NonNull String str, @NonNull String str2, Bundle bundle);

    void c(@NonNull String str, @NonNull String str2, @NonNull Object obj);

    void clearConditionalUserProperty(@NonNull String str, String str2, Bundle bundle);

    @NonNull
    Map<String, Object> d(boolean z11);

    int e(@NonNull String str);

    InterfaceC0303a f(@NonNull String str, @NonNull b bVar);

    @NonNull
    List<c> g(@NonNull String str, String str2);
}
