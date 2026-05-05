package su;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: CrashlyticsAppQualitySessionsStore.java */
/* JADX INFO: loaded from: classes4.dex */
class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final FilenameFilter f69512d = new FilenameFilter() { // from class: su.j
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("aqs.");
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Comparator<File> f69513e = new Comparator() { // from class: su.k
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yu.g f69514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f69515b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f69516c = null;

    l(yu.g gVar) {
        this.f69514a = gVar;
    }

    private static void d(yu.g gVar, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            gVar.q(str, "aqs." + str2).createNewFile();
        } catch (IOException e11) {
            pu.g.f().l("Failed to persist App Quality Sessions session id.", e11);
        }
    }

    static String e(yu.g gVar, @NonNull String str) {
        List<File> listR = gVar.r(str, f69512d);
        if (!listR.isEmpty()) {
            return ((File) Collections.min(listR, f69513e)).getName().substring(4);
        }
        pu.g.f().k("Unable to read App Quality Sessions session id.");
        return null;
    }

    public synchronized String c(@NonNull String str) {
        if (Objects.equals(this.f69515b, str)) {
            return this.f69516c;
        }
        return e(this.f69514a, str);
    }

    public synchronized void f(@NonNull String str) {
        if (!Objects.equals(this.f69516c, str)) {
            d(this.f69514a, this.f69515b, str);
            this.f69516c = str;
        }
    }

    public synchronized void g(String str) {
        if (!Objects.equals(this.f69515b, str)) {
            d(this.f69514a, str, this.f69516c);
            this.f69515b = str;
        }
    }
}
