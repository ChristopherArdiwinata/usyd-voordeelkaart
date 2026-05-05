package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.c;
import java.util.Set;
import jq.m;
import kq.c;
import kq.k;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a<O extends d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0243a f15062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f15063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f15064c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static abstract class AbstractC0243a<T extends f, O> extends e<T, O> {
        @NonNull
        @Deprecated
        public T a(@NonNull Context context, @NonNull Looper looper, @NonNull kq.e eVar, @NonNull O o11, @NonNull c.a aVar, @NonNull c.b bVar) {
            return (T) b(context, looper, eVar, o11, aVar, bVar);
        }

        @NonNull
        public T b(@NonNull Context context, @NonNull Looper looper, @NonNull kq.e eVar, @NonNull O o11, @NonNull jq.d dVar, @NonNull m mVar) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public interface b {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class c<C extends b> {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public interface d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public static final c f15065a = new c(null);

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
        public interface InterfaceC0244a extends d, InterfaceC0245d {
            @NonNull
            Account b();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
        public interface b extends d {
            GoogleSignInAccount a();
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
        public static final class c implements InterfaceC0245d {
            private c() {
                throw null;
            }

            /* synthetic */ c(byte[] bArr) {
            }
        }

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
        public interface InterfaceC0245d extends d {
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static abstract class e<T extends b, O> {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public interface f extends b {
        void a(@NonNull String str);

        boolean b();

        @NonNull
        String c();

        void d(k kVar, Set<Scope> set);

        boolean e();

        boolean g();

        void h(@NonNull c.e eVar);

        void i(@NonNull c.InterfaceC0651c interfaceC0651c);

        @NonNull
        Set<Scope> j();

        void k();

        boolean l();

        int m();

        @NonNull
        hq.c[] n();

        String o();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static final class g<C extends f> extends c<C> {
    }

    public <C extends f> a(@NonNull String str, @NonNull AbstractC0243a<C, O> abstractC0243a, @NonNull g<C> gVar) {
        q.m(abstractC0243a, "Cannot construct an Api with a null ClientBuilder");
        q.m(gVar, "Cannot construct an Api with a null ClientKey");
        this.f15064c = str;
        this.f15062a = abstractC0243a;
        this.f15063b = gVar;
    }

    @NonNull
    public final AbstractC0243a a() {
        return this.f15062a;
    }

    @NonNull
    public final String b() {
        return this.f15064c;
    }
}
