package jq;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import jq.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class o<A extends a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final n<A, L> f42616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final t f42617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Runnable f42618c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class a<A extends a.b, L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p f42619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p f42620b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private j f42622d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private hq.c[] f42623e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f42625g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Runnable f42621c = u0.f42650a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f42624f = true;

        /* synthetic */ a(byte[] bArr) {
        }

        @NonNull
        public o<A, L> a() {
            kq.q.b(this.f42619a != null, "Must set register function");
            kq.q.b(this.f42620b != null, "Must set unregister function");
            kq.q.b(this.f42622d != null, "Must set holder");
            return new o<>(new s0(this, this.f42622d, this.f42623e, this.f42624f, this.f42625g), new t0(this, (j.a) kq.q.m(this.f42622d.b(), "Key must not be null")), this.f42621c, null);
        }

        @NonNull
        public a<A, L> b(@NonNull p<A, sr.k<Void>> pVar) {
            this.f42619a = pVar;
            return this;
        }

        @NonNull
        public a<A, L> c(boolean z11) {
            this.f42624f = z11;
            return this;
        }

        @NonNull
        public a<A, L> d(@NonNull hq.c... cVarArr) {
            this.f42623e = cVarArr;
            return this;
        }

        @NonNull
        public a<A, L> e(int i11) {
            this.f42625g = i11;
            return this;
        }

        @NonNull
        public a<A, L> f(@NonNull p<A, sr.k<Boolean>> pVar) {
            this.f42620b = pVar;
            return this;
        }

        @NonNull
        public a<A, L> g(@NonNull j<L> jVar) {
            this.f42622d = jVar;
            return this;
        }

        final /* synthetic */ p h() {
            return this.f42619a;
        }

        final /* synthetic */ p i() {
            return this.f42620b;
        }
    }

    /* synthetic */ o(n nVar, t tVar, Runnable runnable, byte[] bArr) {
        this.f42616a = nVar;
        this.f42617b = tVar;
        this.f42618c = runnable;
    }

    @NonNull
    public static <A extends a.b, L> a<A, L> a() {
        return new a<>(null);
    }
}
