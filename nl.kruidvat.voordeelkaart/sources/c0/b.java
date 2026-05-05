package c0;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import c0.a;

/* JADX INFO: compiled from: ResultReceiver.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f11459a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Handler f11460b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    c0.a f11461c;

    /* JADX INFO: compiled from: ResultReceiver.java */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i11) {
            return new b[i11];
        }
    }

    /* JADX INFO: renamed from: c0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ResultReceiver.java */
    class BinderC0180b extends a.AbstractBinderC0178a {
        BinderC0180b() {
        }

        @Override // c0.a
        public void v1(int i11, Bundle bundle) {
            b bVar = b.this;
            Handler handler = bVar.f11460b;
            if (handler != null) {
                handler.post(bVar.new c(i11, bundle));
            } else {
                bVar.a(i11, bundle);
            }
        }
    }

    /* JADX INFO: compiled from: ResultReceiver.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f11463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bundle f11464b;

        c(int i11, Bundle bundle) {
            this.f11463a = i11;
            this.f11464b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.f11463a, this.f11464b);
        }
    }

    b(Parcel parcel) {
        this.f11461c = a.AbstractBinderC0178a.w(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        synchronized (this) {
            try {
                if (this.f11461c == null) {
                    this.f11461c = new BinderC0180b();
                }
                parcel.writeStrongBinder(this.f11461c.asBinder());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected void a(int i11, Bundle bundle) {
    }
}
