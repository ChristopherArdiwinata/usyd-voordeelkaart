package kq;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class x implements a.d, a.d.InterfaceC0245d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public static final x f45452c = c().a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45453b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f45454a;

        /* synthetic */ a(byte[] bArr) {
        }

        @NonNull
        public x a() {
            return new x(this.f45454a, null);
        }

        @NonNull
        public a b(String str) {
            this.f45454a = str;
            return this;
        }
    }

    /* synthetic */ x(String str, byte[] bArr) {
        this.f45453b = str;
    }

    @NonNull
    public static a c() {
        return new a(null);
    }

    @NonNull
    public final Bundle d() {
        Bundle bundle = new Bundle();
        String str = this.f45453b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x) {
            return p.a(this.f45453b, ((x) obj).f45453b);
        }
        return false;
    }

    public final int hashCode() {
        return p.b(this.f45453b);
    }
}
