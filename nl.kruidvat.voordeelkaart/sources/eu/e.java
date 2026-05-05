package eu;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: FirebaseAppCheck.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e implements hu.b {

    /* JADX INFO: compiled from: FirebaseAppCheck.java */
    public interface a {
        void a(@NonNull c cVar);
    }

    @NonNull
    public static e c() {
        return d(com.google.firebase.f.l());
    }

    @NonNull
    public static e d(@NonNull com.google.firebase.f fVar) {
        return (e) fVar.j(e.class);
    }

    public abstract void e(@NonNull b bVar);
}
