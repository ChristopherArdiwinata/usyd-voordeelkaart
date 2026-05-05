package jq;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class r<A extends a.b, ResultT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hq.c[] f42635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f42636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f42637c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class a<A extends a.b, ResultT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p f42638a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private hq.c[] f42640c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f42639b = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f42641d = 0;

        /* synthetic */ a(byte[] bArr) {
        }

        @NonNull
        public r<A, ResultT> a() {
            kq.q.b(this.f42638a != null, "execute parameter required");
            return new z0(this, this.f42640c, this.f42639b, this.f42641d);
        }

        @NonNull
        public a<A, ResultT> b(@NonNull p<A, sr.k<ResultT>> pVar) {
            this.f42638a = pVar;
            return this;
        }

        @NonNull
        public a<A, ResultT> c(boolean z11) {
            this.f42639b = z11;
            return this;
        }

        @NonNull
        public a<A, ResultT> d(@NonNull hq.c... cVarArr) {
            this.f42640c = cVarArr;
            return this;
        }

        @NonNull
        public a<A, ResultT> e(int i11) {
            this.f42641d = i11;
            return this;
        }

        final /* synthetic */ p f() {
            return this.f42638a;
        }
    }

    protected r(hq.c[] cVarArr, boolean z11, int i11) {
        this.f42635a = cVarArr;
        boolean z12 = false;
        if (cVarArr != null && z11) {
            z12 = true;
        }
        this.f42636b = z12;
        this.f42637c = i11;
    }

    @NonNull
    public static <A extends a.b, ResultT> a<A, ResultT> a() {
        return new a<>(null);
    }

    protected abstract void b(@NonNull A a11, @NonNull sr.k<ResultT> kVar) throws RemoteException;

    public boolean c() {
        return this.f42636b;
    }

    public final hq.c[] d() {
        return this.f42635a;
    }

    public final int e() {
        return this.f42637c;
    }
}
