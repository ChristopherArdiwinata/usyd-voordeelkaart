package fu;

import androidx.annotation.NonNull;
import com.google.firebase.FirebaseException;

/* JADX INFO: compiled from: DefaultAppCheckTokenResult.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends eu.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f30661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FirebaseException f30662b;

    private c(@NonNull String str, FirebaseException firebaseException) {
        kq.q.f(str);
        this.f30661a = str;
        this.f30662b = firebaseException;
    }

    @NonNull
    public static c c(@NonNull eu.c cVar) {
        kq.q.l(cVar);
        return new c(cVar.b(), null);
    }

    @NonNull
    public static c d(@NonNull FirebaseException firebaseException) {
        return new c("eyJlcnJvciI6IlVOS05PV05fRVJST1IifQ==", (FirebaseException) kq.q.l(firebaseException));
    }

    @Override // eu.d
    public Exception a() {
        return this.f30662b;
    }

    @Override // eu.d
    @NonNull
    public String b() {
        return this.f30661a;
    }
}
