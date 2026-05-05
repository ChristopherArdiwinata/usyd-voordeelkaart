package jq;

import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j<L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f42584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile a f42585b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static final class a<L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f42586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f42587b;

        a(L l11, String str) {
            this.f42586a = l11;
            this.f42587b = str;
        }

        @NonNull
        public String a() {
            int iIdentityHashCode = System.identityHashCode(this.f42586a);
            String str = this.f42587b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(iIdentityHashCode).length());
            sb2.append(str);
            sb2.append("@");
            sb2.append(iIdentityHashCode);
            return sb2.toString();
        }

        final /* synthetic */ Object b() {
            return this.f42586a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f42586a == aVar.f42586a && this.f42587b.equals(aVar.f42587b);
        }

        public int hashCode() {
            return (System.identityHashCode(this.f42586a) * 31) + this.f42587b.hashCode();
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public interface b<L> {
        void a(@NonNull L l11);

        void b();
    }

    j(@NonNull Looper looper, @NonNull L l11, @NonNull String str) {
        this.f42584a = new qq.a(looper);
        this.f42585b = new a(kq.q.m(l11, "Listener must not be null"), kq.q.f(str));
    }

    public void a() {
        this.f42585b = null;
    }

    public a<L> b() {
        return this.f42585b;
    }

    public void c(@NonNull final b<? super L> bVar) {
        kq.q.m(bVar, "Notifier must not be null");
        this.f42584a.execute(new Runnable() { // from class: jq.m0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f42599a.d(bVar);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ void d(b bVar) {
        a aVar = this.f42585b;
        if (aVar == null) {
            bVar.b();
            return;
        }
        try {
            bVar.a(aVar.b());
        } catch (RuntimeException e11) {
            bVar.b();
            throw e11;
        }
    }

    j(@NonNull Executor executor, @NonNull L l11, @NonNull String str) {
        this.f42584a = (Executor) kq.q.m(executor, "Executor must not be null");
        this.f42585b = new a(kq.q.m(l11, "Listener must not be null"), kq.q.f(str));
    }
}
