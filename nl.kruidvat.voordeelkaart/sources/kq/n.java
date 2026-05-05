package kq;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j f45410b = new j("LibraryVersion", "");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n f45411c = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f45412a = new ConcurrentHashMap();

    protected n() {
    }

    @NonNull
    public static n a() {
        return f45411c;
    }

    @NonNull
    @Deprecated
    public String b(@NonNull String str) throws Throwable {
        String str2;
        InputStream resourceAsStream;
        q.g(str, "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = this.f45412a;
        if (concurrentHashMap.containsKey(str)) {
            return (String) concurrentHashMap.get(str);
        }
        Properties properties = new Properties();
        InputStream inputStream = null;
        property = null;
        String property = null;
        inputStream = null;
        try {
            try {
                resourceAsStream = n.class.getResourceAsStream(String.format("/%s.properties", str));
            } catch (IOException e11) {
                e = e11;
                str2 = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (resourceAsStream != null) {
                properties.load(resourceAsStream);
                property = properties.getProperty("version", null);
                j jVar = f45410b;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(property).length());
                sb2.append(str);
                sb2.append(" version is ");
                sb2.append(property);
                jVar.e("LibraryVersion", sb2.toString());
            } else {
                j jVar2 = f45410b;
                StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 43);
                sb3.append("Failed to get app version for libraryName: ");
                sb3.append(str);
                jVar2.f("LibraryVersion", sb3.toString());
            }
        } catch (IOException e12) {
            e = e12;
            str2 = property;
            inputStream = resourceAsStream;
            j jVar3 = f45410b;
            StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 43);
            sb4.append("Failed to get app version for libraryName: ");
            sb4.append(str);
            jVar3.d("LibraryVersion", sb4.toString(), e);
            resourceAsStream = inputStream;
            property = str2;
        } catch (Throwable th3) {
            th = th3;
            inputStream = resourceAsStream;
            if (inputStream != null) {
                com.google.android.gms.common.util.k.a(inputStream);
            }
            throw th;
        }
        if (resourceAsStream != null) {
            com.google.android.gms.common.util.k.a(resourceAsStream);
        }
        if (property == null) {
            f45410b.b("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            property = "UNKNOWN";
        }
        this.f45412a.put(str, property);
        return property;
    }
}
