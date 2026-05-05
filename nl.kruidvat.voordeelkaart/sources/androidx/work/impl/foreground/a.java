package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import f70.b2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import ra.k;
import ra.w;
import sa.e;
import sa.e1;
import va.b;
import va.i;
import va.m;
import va.n;
import za.WorkGenerationalId;
import za.i0;
import za.p1;

/* JADX INFO: compiled from: SystemForegroundDispatcher.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements i, e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f8731k = w.i("SystemFgDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f8732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e1 f8733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bb.b f8734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f8735d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    WorkGenerationalId f8736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Map<WorkGenerationalId, k> f8737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Map<WorkGenerationalId, i0> f8738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map<WorkGenerationalId, b2> f8739h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final m f8740i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f8741j;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SystemForegroundDispatcher.java */
    class RunnableC0127a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f8742a;

        RunnableC0127a(String str) {
            this.f8742a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            i0 i0VarG = a.this.f8733b.r().g(this.f8742a);
            if (i0VarG == null || !i0VarG.m()) {
                return;
            }
            synchronized (a.this.f8735d) {
                a.this.f8738g.put(p1.a(i0VarG), i0VarG);
                a aVar = a.this;
                a.this.f8739h.put(p1.a(i0VarG), n.c(aVar.f8740i, i0VarG, aVar.f8734c.b(), a.this));
            }
        }
    }

    /* JADX INFO: compiled from: SystemForegroundDispatcher.java */
    interface b {
        void a(int i11, Notification notification);

        void b(int i11);

        void c(int i11, int i12, Notification notification);

        void d(int i11);
    }

    a(Context context) {
        this.f8732a = context;
        e1 e1VarP = e1.p(context);
        this.f8733b = e1VarP;
        this.f8734c = e1VarP.v();
        this.f8736e = null;
        this.f8737f = new LinkedHashMap();
        this.f8739h = new HashMap();
        this.f8738g = new HashMap();
        this.f8740i = new m(this.f8733b.t());
        this.f8733b.r().e(this);
    }

    public static Intent d(Context context, WorkGenerationalId workGenerationalId, k kVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", kVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", kVar.a());
        intent.putExtra("KEY_NOTIFICATION", kVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_GENERATION", workGenerationalId.getGeneration());
        return intent;
    }

    public static Intent f(Context context, WorkGenerationalId workGenerationalId, k kVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_GENERATION", workGenerationalId.getGeneration());
        intent.putExtra("KEY_NOTIFICATION_ID", kVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", kVar.a());
        intent.putExtra("KEY_NOTIFICATION", kVar.b());
        return intent;
    }

    public static Intent g(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void h(Intent intent) {
        w.e().f(f8731k, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f8733b.k(UUID.fromString(stringExtra));
    }

    private void i(Intent intent) {
        if (this.f8741j == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int iA = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        WorkGenerationalId workGenerationalId = new WorkGenerationalId(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        w.e().a(f8731k, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        k kVar = new k(intExtra, notification, intExtra2);
        this.f8737f.put(workGenerationalId, kVar);
        k kVar2 = this.f8737f.get(this.f8736e);
        if (kVar2 == null) {
            this.f8736e = workGenerationalId;
        } else {
            this.f8741j.a(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator<Map.Entry<WorkGenerationalId, k>> it = this.f8737f.entrySet().iterator();
                while (it.hasNext()) {
                    iA |= it.next().getValue().a();
                }
                kVar = new k(kVar2.c(), kVar2.b(), iA);
            } else {
                kVar = kVar2;
            }
        }
        this.f8741j.c(kVar.c(), kVar.a(), kVar.b());
    }

    private void j(Intent intent) {
        w.e().f(f8731k, "Started foreground service " + intent);
        this.f8734c.d(new RunnableC0127a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // va.i
    public void b(i0 i0Var, va.b bVar) {
        if (bVar instanceof b.ConstraintsNotMet) {
            String str = i0Var.id;
            w.e().a(f8731k, "Constraints unmet for WorkSpec " + str);
            this.f8733b.z(p1.a(i0Var), ((b.ConstraintsNotMet) bVar).getReason());
        }
    }

    @Override // sa.e
    public void e(WorkGenerationalId workGenerationalId, boolean z11) {
        Map.Entry<WorkGenerationalId, k> entry;
        synchronized (this.f8735d) {
            try {
                b2 b2VarRemove = this.f8738g.remove(workGenerationalId) != null ? this.f8739h.remove(workGenerationalId) : null;
                if (b2VarRemove != null) {
                    b2VarRemove.k(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        k kVarRemove = this.f8737f.remove(workGenerationalId);
        if (workGenerationalId.equals(this.f8736e)) {
            if (this.f8737f.size() > 0) {
                Iterator<Map.Entry<WorkGenerationalId, k>> it = this.f8737f.entrySet().iterator();
                Map.Entry<WorkGenerationalId, k> next = it.next();
                while (true) {
                    entry = next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f8736e = entry.getKey();
                if (this.f8741j != null) {
                    k value = entry.getValue();
                    this.f8741j.c(value.c(), value.a(), value.b());
                    this.f8741j.d(value.c());
                }
            } else {
                this.f8736e = null;
            }
        }
        b bVar = this.f8741j;
        if (kVarRemove == null || bVar == null) {
            return;
        }
        w.e().a(f8731k, "Removing Notification (id: " + kVarRemove.c() + ", workSpecId: " + workGenerationalId + ", notificationType: " + kVarRemove.a());
        bVar.d(kVarRemove.c());
    }

    void k(Intent intent, int i11) {
        w.e().f(f8731k, "Stopping foreground service");
        b bVar = this.f8741j;
        if (bVar != null) {
            bVar.b(i11);
        }
    }

    void l() {
        this.f8741j = null;
        synchronized (this.f8735d) {
            try {
                Iterator<b2> it = this.f8739h.values().iterator();
                while (it.hasNext()) {
                    it.next().k(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f8733b.r().m(this);
    }

    void m(Intent intent, int i11) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            j(intent);
            i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            k(intent, i11);
        }
    }

    void n(int i11, int i12) {
        w.e().f(f8731k, "Foreground service timed out, FGS type: " + i12);
        for (Map.Entry<WorkGenerationalId, k> entry : this.f8737f.entrySet()) {
            if (entry.getValue().a() == i12) {
                this.f8733b.z(entry.getKey(), -128);
            }
        }
        b bVar = this.f8741j;
        if (bVar != null) {
            bVar.b(i11);
        }
    }

    void o(b bVar) {
        if (this.f8741j != null) {
            w.e().c(f8731k, "A callback already exists.");
        } else {
            this.f8741j = bVar;
        }
    }
}
