package m50;

import java.util.List;

/* JADX INFO: compiled from: PackagePartProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface d0 {

    /* JADX INFO: compiled from: PackagePartProvider.kt */
    public static final class a implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f49346a = new a();

        private a() {
        }

        @Override // m50.d0
        public List<String> a(String packageFqName) {
            kotlin.jvm.internal.s.i(packageFqName, "packageFqName");
            return kotlin.collections.u.n();
        }
    }

    List<String> a(String str);
}
