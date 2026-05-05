package fu;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import mu.t;

/* JADX INFO: compiled from: StorageHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gu.b f30706b = new gu.b(q.class.getSimpleName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t<SharedPreferences> f30707a;

    /* JADX INFO: compiled from: StorageHelper.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30708a;

        static {
            int[] iArr = new int[b.values().length];
            f30708a = iArr;
            try {
                iArr[b.DEFAULT_APP_CHECK_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30708a[b.UNKNOWN_APP_CHECK_TOKEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: StorageHelper.java */
    enum b {
        DEFAULT_APP_CHECK_TOKEN,
        UNKNOWN_APP_CHECK_TOKEN
    }

    public q(@NonNull final Context context, @NonNull String str) {
        kq.q.l(context);
        kq.q.f(str);
        final String str2 = String.format("com.google.firebase.appcheck.store.%s", str);
        this.f30707a = new t<>(new yv.b() { // from class: fu.p
            @Override // yv.b
            public final Object get() {
                return context.getSharedPreferences(str2, 0);
            }
        });
    }

    void b() {
        this.f30707a.get().edit().remove("com.google.firebase.appcheck.APP_CHECK_TOKEN").remove("com.google.firebase.appcheck.TOKEN_TYPE").apply();
    }

    public eu.c c() {
        String string = this.f30707a.get().getString("com.google.firebase.appcheck.TOKEN_TYPE", null);
        String string2 = this.f30707a.get().getString("com.google.firebase.appcheck.APP_CHECK_TOKEN", null);
        if (string != null && string2 != null) {
            try {
                int i11 = a.f30708a[b.valueOf(string).ordinal()];
                if (i11 == 1) {
                    return fu.b.e(string2);
                }
                if (i11 == 2) {
                    return fu.b.d(string2);
                }
                f30706b.d("Reached unreachable section in #retrieveAppCheckToken()");
                return null;
            } catch (IllegalArgumentException e11) {
                f30706b.d("Failed to parse TokenType of stored token  with type [" + string + "] with exception: " + e11.getMessage());
                b();
            }
        }
        return null;
    }

    public void d(@NonNull eu.c cVar) {
        if (cVar instanceof fu.b) {
            this.f30707a.get().edit().putString("com.google.firebase.appcheck.APP_CHECK_TOKEN", ((fu.b) cVar).i()).putString("com.google.firebase.appcheck.TOKEN_TYPE", b.DEFAULT_APP_CHECK_TOKEN.name()).apply();
        } else {
            this.f30707a.get().edit().putString("com.google.firebase.appcheck.APP_CHECK_TOKEN", cVar.b()).putString("com.google.firebase.appcheck.TOKEN_TYPE", b.UNKNOWN_APP_CHECK_TOKEN.name()).apply();
        }
    }
}
