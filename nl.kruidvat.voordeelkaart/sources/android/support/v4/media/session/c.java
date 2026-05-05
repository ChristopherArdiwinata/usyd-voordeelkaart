package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.a;
import android.support.v4.media.session.e;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: compiled from: MediaControllerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f2531a = e.a(new a(this));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    android.support.v4.media.session.a f2532b;

    /* JADX INFO: compiled from: MediaControllerCompat.java */
    private static class a implements e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<c> f2533a;

        a(c cVar) {
            this.f2533a = new WeakReference<>(cVar);
        }

        @Override // android.support.v4.media.session.e.a
        public void a(Object obj) {
            c cVar = this.f2533a.get();
            if (cVar != null) {
                cVar.c(MediaMetadataCompat.a(obj));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void b(Object obj) {
            c cVar = this.f2533a.get();
            if (cVar == null || cVar.f2532b != null) {
                return;
            }
            cVar.d(PlaybackStateCompat.a(obj));
        }

        @Override // android.support.v4.media.session.e.a
        public void c(String str, Bundle bundle) {
            c cVar = this.f2533a.get();
            if (cVar != null) {
                cVar.h(str, bundle);
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void d(int i11, int i12, int i13, int i14, int i15) {
            c cVar = this.f2533a.get();
            if (cVar != null) {
                cVar.a(new d(i11, i12, i13, i14, i15));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void n(List<?> list) {
            c cVar = this.f2533a.get();
            if (cVar != null) {
                cVar.e(MediaSessionCompat.QueueItem.e(list));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void p() {
            c cVar = this.f2533a.get();
            if (cVar != null) {
                cVar.g();
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void x(Bundle bundle) {
            c cVar = this.f2533a.get();
            if (cVar != null) {
                cVar.b(bundle);
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void z(CharSequence charSequence) {
            c cVar = this.f2533a.get();
            if (cVar != null) {
                cVar.f(charSequence);
            }
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        i(8, null, null);
    }

    public void g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaControllerCompat.java */
    static class b extends a.AbstractBinderC0024a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<c> f2534a;

        b(c cVar) {
            this.f2534a = new WeakReference<>(cVar);
        }

        @Override // android.support.v4.media.session.a
        public void G2(int i11) throws RemoteException {
            c cVar = this.f2534a.get();
            if (cVar != null) {
                cVar.i(9, Integer.valueOf(i11), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void Z() throws RemoteException {
            c cVar = this.f2534a.get();
            if (cVar != null) {
                cVar.i(13, null, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void b1(int i11) throws RemoteException {
            c cVar = this.f2534a.get();
            if (cVar != null) {
                cVar.i(12, Integer.valueOf(i11), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void m2(boolean z11) throws RemoteException {
            c cVar = this.f2534a.get();
            if (cVar != null) {
                cVar.i(11, Boolean.valueOf(z11), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void onEvent(String str, Bundle bundle) throws RemoteException {
            c cVar = this.f2534a.get();
            if (cVar != null) {
                cVar.i(1, str, bundle);
            }
        }

        @Override // android.support.v4.media.session.a
        public void p3(PlaybackStateCompat playbackStateCompat) throws RemoteException {
            c cVar = this.f2534a.get();
            if (cVar != null) {
                cVar.i(2, playbackStateCompat, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void v2(boolean z11) throws RemoteException {
        }
    }

    public void a(d dVar) {
    }

    public void b(Bundle bundle) {
    }

    public void c(MediaMetadataCompat mediaMetadataCompat) {
    }

    public void d(PlaybackStateCompat playbackStateCompat) {
    }

    public void e(List<MediaSessionCompat.QueueItem> list) {
    }

    public void f(CharSequence charSequence) {
    }

    public void h(String str, Bundle bundle) {
    }

    void i(int i11, Object obj, Bundle bundle) {
    }
}
