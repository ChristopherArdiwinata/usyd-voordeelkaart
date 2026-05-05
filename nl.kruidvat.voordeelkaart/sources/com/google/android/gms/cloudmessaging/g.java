package com.google.android.gms.cloudmessaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import gq.q;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes4.dex */
final class g implements ServiceConnection {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    h f15009c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ l f15012f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f15007a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Messenger f15008b = new Messenger(new wq.f(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.gms.cloudmessaging.e
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i11 = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Received response to request: " + i11);
            }
            g gVar = this.f15004a;
            synchronized (gVar) {
                try {
                    j jVar = (j) gVar.f15011e.get(i11);
                    if (jVar == null) {
                        Log.w("MessengerIpcClient", "Received response for unknown request: " + i11);
                        return true;
                    }
                    gVar.f15011e.remove(i11);
                    gVar.f();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        jVar.c(new zzt(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    jVar.a(data);
                    return true;
                } finally {
                }
            }
        }
    }));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Queue f15010d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final SparseArray f15011e = new SparseArray();

    /* synthetic */ g(l lVar, q qVar) {
        this.f15012f = lVar;
    }

    final synchronized void a(int i11, String str) {
        b(i11, str, null);
    }

    final synchronized void b(int i11, String str, Throwable th2) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i12 = this.f15007a;
            if (i12 == 0) {
                throw new IllegalStateException();
            }
            if (i12 != 1 && i12 != 2) {
                if (i12 != 3) {
                    return;
                }
                this.f15007a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f15007a = 4;
            pq.a.b().c(this.f15012f.f15020a, this);
            zzt zztVar = new zzt(i11, str, th2);
            Iterator it = this.f15010d.iterator();
            while (it.hasNext()) {
                ((j) it.next()).c(zztVar);
            }
            this.f15010d.clear();
            for (int i13 = 0; i13 < this.f15011e.size(); i13++) {
                ((j) this.f15011e.valueAt(i13)).c(zztVar);
            }
            this.f15011e.clear();
        } catch (Throwable th3) {
            throw th3;
        }
    }

    final void c() {
        this.f15012f.f15021b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.b
            @Override // java.lang.Runnable
            public final void run() {
                final j jVar;
                while (true) {
                    final g gVar = this.f15001a;
                    synchronized (gVar) {
                        try {
                            if (gVar.f15007a != 2) {
                                return;
                            }
                            if (gVar.f15010d.isEmpty()) {
                                gVar.f();
                                return;
                            } else {
                                jVar = (j) gVar.f15010d.poll();
                                gVar.f15011e.put(jVar.f15015a, jVar);
                                gVar.f15012f.f15021b.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.f
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        gVar.e(jVar.f15015a);
                                    }
                                }, 30L, TimeUnit.SECONDS);
                            }
                        } finally {
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(jVar)));
                    }
                    l lVar = gVar.f15012f;
                    Messenger messenger = gVar.f15008b;
                    int i11 = jVar.f15017c;
                    Context context = lVar.f15020a;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i11;
                    messageObtain.arg1 = jVar.f15015a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", jVar.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", jVar.f15018d);
                    messageObtain.setData(bundle);
                    try {
                        gVar.f15009c.a(messageObtain);
                    } catch (RemoteException e11) {
                        gVar.a(2, e11.getMessage());
                    }
                }
            }
        });
    }

    final synchronized void d() {
        if (this.f15007a == 1) {
            a(1, "Timed out while binding");
        }
    }

    final synchronized void e(int i11) {
        j jVar = (j) this.f15011e.get(i11);
        if (jVar != null) {
            Log.w("MessengerIpcClient", "Timing out request: " + i11);
            this.f15011e.remove(i11);
            jVar.c(new zzt(3, "Timed out waiting for response", null));
            f();
        }
    }

    final synchronized void f() {
        try {
            if (this.f15007a == 2 && this.f15010d.isEmpty() && this.f15011e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f15007a = 3;
                pq.a.b().c(this.f15012f.f15020a, this);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    final synchronized boolean g(j jVar) {
        int i11 = this.f15007a;
        if (i11 != 0) {
            if (i11 == 1) {
                this.f15010d.add(jVar);
                return true;
            }
            if (i11 != 2) {
                return false;
            }
            this.f15010d.add(jVar);
            c();
            return true;
        }
        this.f15010d.add(jVar);
        kq.q.p(this.f15007a == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.f15007a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (pq.a.b().a(this.f15012f.f15020a, intent, this, 1)) {
                this.f15012f.f15021b.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f15002a.d();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
        } catch (SecurityException e11) {
            b(0, "Unable to bind to service", e11);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f15012f.f15021b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.a
            @Override // java.lang.Runnable
            public final void run() {
                g gVar = this.f14999a;
                IBinder iBinder2 = iBinder;
                synchronized (gVar) {
                    if (iBinder2 == null) {
                        gVar.a(0, "Null service connection");
                        return;
                    }
                    try {
                        gVar.f15009c = new h(iBinder2);
                        gVar.f15007a = 2;
                        gVar.c();
                    } catch (RemoteException e11) {
                        gVar.a(0, e11.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.f15012f.f15021b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f15003a.a(2, "Service disconnected");
            }
        });
    }
}
