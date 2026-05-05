package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import b0.a;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: NotificationManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f6410d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static e f6413g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NotificationManager f6415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f6409c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Set<String> f6411e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f6412f = new Object();

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    static class a {
        static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    static class b {
        static void a(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        static NotificationChannel b(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannel(str);
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private static class c implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f6416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f6417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f6418c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Notification f6419d;

        c(String str, int i11, String str2, Notification notification) {
            this.f6416a = str;
            this.f6417b = i11;
            this.f6418c = str2;
            this.f6419d = notification;
        }

        @Override // androidx.core.app.p.f
        public void a(b0.a aVar) throws RemoteException {
            aVar.i3(this.f6416a, this.f6417b, this.f6418c, this.f6419d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f6416a + ", id:" + this.f6417b + ", tag:" + this.f6418c + "]";
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ComponentName f6420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final IBinder f6421b;

        d(ComponentName componentName, IBinder iBinder) {
            this.f6420a = componentName;
            this.f6421b = iBinder;
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private static class e implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f6422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HandlerThread f6423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f6424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map<ComponentName, a> f6425d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Set<String> f6426e = new HashSet();

        /* JADX INFO: compiled from: NotificationManagerCompat.java */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ComponentName f6427a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            b0.a f6429c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            boolean f6428b = false;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            ArrayDeque<f> f6430d = new ArrayDeque<>();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f6431e = 0;

            a(ComponentName componentName) {
                this.f6427a = componentName;
            }
        }

        e(Context context) {
            this.f6422a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f6423b = handlerThread;
            handlerThread.start();
            this.f6424c = new Handler(handlerThread.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f6428b) {
                return true;
            }
            boolean zBindService = this.f6422a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f6427a), this, 33);
            aVar.f6428b = zBindService;
            if (zBindService) {
                aVar.f6431e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + aVar.f6427a);
                this.f6422a.unbindService(this);
            }
            return aVar.f6428b;
        }

        private void b(a aVar) {
            if (aVar.f6428b) {
                this.f6422a.unbindService(this);
                aVar.f6428b = false;
            }
            aVar.f6429c = null;
        }

        private void c(f fVar) {
            j();
            for (a aVar : this.f6425d.values()) {
                aVar.f6430d.add(fVar);
                g(aVar);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = this.f6425d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = this.f6425d.get(componentName);
            if (aVar != null) {
                aVar.f6429c = a.AbstractBinderC0148a.w(iBinder);
                aVar.f6431e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = this.f6425d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + aVar.f6427a + ", " + aVar.f6430d.size() + " queued tasks");
            }
            if (aVar.f6430d.isEmpty()) {
                return;
            }
            if (!a(aVar) || aVar.f6429c == null) {
                i(aVar);
                return;
            }
            while (true) {
                f fVarPeek = aVar.f6430d.peek();
                if (fVarPeek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + fVarPeek);
                    }
                    fVarPeek.a(aVar.f6429c);
                    aVar.f6430d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + aVar.f6427a);
                    }
                } catch (RemoteException e11) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + aVar.f6427a, e11);
                }
            }
            if (aVar.f6430d.isEmpty()) {
                return;
            }
            i(aVar);
        }

        private void i(a aVar) {
            if (this.f6424c.hasMessages(3, aVar.f6427a)) {
                return;
            }
            int i11 = aVar.f6431e;
            int i12 = i11 + 1;
            aVar.f6431e = i12;
            if (i12 <= 6) {
                int i13 = (1 << i11) * 1000;
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Scheduling retry for " + i13 + " ms");
                }
                this.f6424c.sendMessageDelayed(this.f6424c.obtainMessage(3, aVar.f6427a), i13);
                return;
            }
            Log.w("NotifManCompat", "Giving up on delivering " + aVar.f6430d.size() + " tasks to " + aVar.f6427a + " after " + aVar.f6431e + " retries");
            aVar.f6430d.clear();
        }

        private void j() {
            Set<String> setD = p.d(this.f6422a);
            if (setD.equals(this.f6426e)) {
                return;
            }
            this.f6426e = setD;
            List<ResolveInfo> listQueryIntentServices = this.f6422a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (setD.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f6425d.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                    }
                    this.f6425d.put(componentName2, new a(componentName2));
                }
            }
            Iterator<Map.Entry<ComponentName, a>> it = this.f6425d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<ComponentName, a> next = it.next();
                if (!hashSet.contains(next.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + next.getKey());
                    }
                    b(next.getValue());
                    it.remove();
                }
            }
        }

        public void h(f fVar) {
            this.f6424c.obtainMessage(0, fVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i11 = message.what;
            if (i11 == 0) {
                c((f) message.obj);
                return true;
            }
            if (i11 == 1) {
                d dVar = (d) message.obj;
                e(dVar.f6420a, dVar.f6421b);
                return true;
            }
            if (i11 == 2) {
                f((ComponentName) message.obj);
                return true;
            }
            if (i11 != 3) {
                return false;
            }
            d((ComponentName) message.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f6424c.obtainMessage(1, new d(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f6424c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private interface f {
        void a(b0.a aVar) throws RemoteException;
    }

    private p(Context context) {
        this.f6414a = context;
        this.f6415b = (NotificationManager) context.getSystemService("notification");
    }

    public static p c(Context context) {
        return new p(context);
    }

    public static Set<String> d(Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f6409c) {
            if (string != null) {
                try {
                    if (!string.equals(f6410d)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        f6411e = hashSet;
                        f6410d = string;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            set = f6411e;
        }
        return set;
    }

    private void h(f fVar) {
        synchronized (f6412f) {
            try {
                if (f6413g == null) {
                    f6413g = new e(this.f6414a.getApplicationContext());
                }
                f6413g.h(fVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static boolean i(Notification notification) {
        Bundle bundleA = m.a(notification);
        return bundleA != null && bundleA.getBoolean("android.support.useSideChannel");
    }

    public boolean a() {
        return a.a(this.f6415b);
    }

    public void b(NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            b.a(this.f6415b, notificationChannel);
        }
    }

    public NotificationChannel e(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return b.b(this.f6415b, str);
        }
        return null;
    }

    public void f(int i11, Notification notification) {
        g(null, i11, notification);
    }

    public void g(String str, int i11, Notification notification) {
        if (!i(notification)) {
            this.f6415b.notify(str, i11, notification);
        } else {
            h(new c(this.f6414a.getPackageName(), i11, str, notification));
            this.f6415b.cancel(str, i11);
        }
    }
}
