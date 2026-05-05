package gq;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import f2.l1;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f32925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static PendingIntent f32926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Executor f32927j = new Executor() { // from class: gq.t
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f32928k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f32930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f32931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f32932d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Messenger f32934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l f32935g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l1 f32929a = new l1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Messenger f32933e = new Messenger(new i(this, Looper.getMainLooper()));

    public c(@NonNull Context context) {
        this.f32930b = context;
        this.f32931c = new r(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f32932d = scheduledThreadPoolExecutor;
    }

    static /* synthetic */ sr.j e(Bundle bundle) throws Exception {
        return m(bundle) ? sr.m.f(null) : sr.m.f(bundle);
    }

    static /* bridge */ /* synthetic */ void g(c cVar, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new k());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof l) {
                        cVar.f32935g = (l) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        cVar.f32934f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    if (Log.isLoggable("Rpc", 3)) {
                        Log.d("Rpc", "Unexpected response action: ".concat(String.valueOf(action)));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = f32928k.matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (Log.isLoggable("Rpc", 3)) {
                            Log.d("Rpc", "Unexpected response string: ".concat(stringExtra));
                            return;
                        }
                        return;
                    }
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    if (strGroup != null) {
                        Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", strGroup2);
                        cVar.l(strGroup, extras);
                        return;
                    }
                    return;
                }
                String stringExtra2 = intent2.getStringExtra("error");
                if (stringExtra2 == null) {
                    Log.w("Rpc", "Unexpected response, no error or registration id ".concat(String.valueOf(intent2.getExtras())));
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Received InstanceID error ".concat(stringExtra2));
                }
                if (!stringExtra2.startsWith("|")) {
                    synchronized (cVar.f32929a) {
                        for (int i11 = 0; i11 < cVar.f32929a.getSize(); i11++) {
                            try {
                                cVar.l((String) cVar.f32929a.g(i11), intent2.getExtras());
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    return;
                }
                String[] strArrSplit = stringExtra2.split("\\|");
                if (strArrSplit.length <= 2 || !Objects.equals(strArrSplit[1], "ID")) {
                    Log.w("Rpc", "Unexpected structured response ".concat(stringExtra2));
                    return;
                }
                String str = strArrSplit[2];
                String strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(":")) {
                    strSubstring = strSubstring.substring(1);
                }
                cVar.l(str, intent2.putExtra("error", strSubstring).getExtras());
                return;
            }
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final sr.j i(android.os.Bundle r8) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gq.c.i(android.os.Bundle):sr.j");
    }

    private static synchronized String j() {
        int i11;
        i11 = f32925h;
        f32925h = i11 + 1;
        return Integer.toString(i11);
    }

    private static synchronized void k(Context context, Intent intent) {
        try {
            if (f32926i == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                f32926i = PendingIntent.getBroadcast(context, 0, intent2, wq.a.f84623a);
            }
            intent.putExtra("app", f32926i);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private final void l(String str, Bundle bundle) {
        synchronized (this.f32929a) {
            try {
                sr.k kVar = (sr.k) this.f32929a.remove(str);
                if (kVar != null) {
                    kVar.c(bundle);
                    return;
                }
                Log.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static boolean m(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    @NonNull
    public sr.j<a> a() {
        return this.f32931c.a() >= 241100000 ? com.google.android.gms.cloudmessaging.l.b(this.f32930b).d(5, Bundle.EMPTY).i(f32927j, new sr.c() { // from class: gq.f
            @Override // sr.c
            public final Object a(sr.j jVar) {
                Intent intent = (Intent) ((Bundle) jVar.l()).getParcelable("notification_data");
                if (intent != null) {
                    return new a(intent);
                }
                return null;
            }
        }) : sr.m.e(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    @NonNull
    public sr.j<Void> b(@NonNull a aVar) {
        if (this.f32931c.a() < 233700000) {
            return sr.m.e(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putString("google.message_id", aVar.g());
        Integer numI = aVar.i();
        if (numI != null) {
            bundle.putInt("google.product_id", numI.intValue());
        }
        return com.google.android.gms.cloudmessaging.l.b(this.f32930b).c(3, bundle);
    }

    @NonNull
    public sr.j<Bundle> c(@NonNull final Bundle bundle) {
        return this.f32931c.a() < 12000000 ? this.f32931c.b() != 0 ? i(bundle).j(f32927j, new sr.c() { // from class: gq.u
            @Override // sr.c
            public final Object a(sr.j jVar) {
                return this.f32959a.f(bundle, jVar);
            }
        }) : sr.m.e(new IOException("MISSING_INSTANCEID_SERVICE")) : com.google.android.gms.cloudmessaging.l.b(this.f32930b).d(1, bundle).i(f32927j, new sr.c() { // from class: gq.e
            @Override // sr.c
            public final Object a(sr.j jVar) throws IOException {
                if (jVar.p()) {
                    return (Bundle) jVar.l();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(jVar.k())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", jVar.k());
            }
        });
    }

    @NonNull
    public sr.j<Void> d(boolean z11) {
        if (this.f32931c.a() < 241100000) {
            return sr.m.e(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z11);
        return com.google.android.gms.cloudmessaging.l.b(this.f32930b).c(4, bundle);
    }

    final /* synthetic */ sr.j f(Bundle bundle, sr.j jVar) throws Exception {
        return (jVar.p() && m((Bundle) jVar.l())) ? i(bundle).q(f32927j, new sr.i() { // from class: gq.s
            @Override // sr.i
            public final sr.j a(Object obj) {
                return c.e((Bundle) obj);
            }
        }) : jVar;
    }

    final /* synthetic */ void h(String str, ScheduledFuture scheduledFuture, sr.j jVar) {
        synchronized (this.f32929a) {
            this.f32929a.remove(str);
        }
        scheduledFuture.cancel(false);
    }
}
