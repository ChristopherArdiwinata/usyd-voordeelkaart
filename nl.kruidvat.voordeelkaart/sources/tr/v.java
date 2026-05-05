package tr;

import android.accounts.Account;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public static final com.google.android.gms.common.api.a<a> f74160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a.g f74161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a.AbstractC0243a f74162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public static final wr.i f74163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final gr.r f74164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final gr.w f74165f;

    static {
        a.g gVar = new a.g();
        f74161b = gVar;
        i0 i0Var = new i0();
        f74162c = i0Var;
        f74160a = new com.google.android.gms.common.api.a<>("Wallet.API", i0Var, gVar);
        f74164e = new gr.r();
        f74163d = new gr.b();
        f74165f = new gr.w();
    }

    @NonNull
    public static m a(@NonNull Context context, @NonNull a aVar) {
        return new m(context, aVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
    public static final class a implements a.d.InterfaceC0244a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f74167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NonNull
        public final Account f74168d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f74169e;

        /* JADX INFO: renamed from: tr.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
        public static final class C1115a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f74170a = 3;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f74171b = 1;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f74172c = true;

            @NonNull
            public a a() {
                return new a(this);
            }

            @NonNull
            public C1115a b(int i11) {
                if (i11 != 0) {
                    if (i11 == 0) {
                        i11 = 0;
                    } else if (i11 != 2 && i11 != 1 && i11 != 23 && i11 != 3) {
                        throw new IllegalArgumentException(String.format(Locale.US, "Invalid environment value %d", Integer.valueOf(i11)));
                    }
                }
                this.f74170a = i11;
                return this;
            }
        }

        private a(C1115a c1115a) {
            this.f74166b = c1115a.f74170a;
            this.f74167c = c1115a.f74171b;
            this.f74169e = c1115a.f74172c;
            this.f74168d = null;
        }

        @Override // com.google.android.gms.common.api.a.d.InterfaceC0244a
        @NonNull
        public Account b() {
            return null;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (kq.p.a(Integer.valueOf(this.f74166b), Integer.valueOf(aVar.f74166b)) && kq.p.a(Integer.valueOf(this.f74167c), Integer.valueOf(aVar.f74167c)) && kq.p.a(null, null) && kq.p.a(Boolean.valueOf(this.f74169e), Boolean.valueOf(aVar.f74169e))) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return kq.p.b(Integer.valueOf(this.f74166b), Integer.valueOf(this.f74167c), null, Boolean.valueOf(this.f74169e));
        }

        private a() {
            this(new C1115a());
        }
    }
}
