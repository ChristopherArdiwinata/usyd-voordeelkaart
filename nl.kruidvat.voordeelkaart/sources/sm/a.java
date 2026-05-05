package sm;

import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: DefaultLottieFetchResult.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final HttpURLConnection f69259a;

    public a(@NonNull HttpURLConnection httpURLConnection) {
        this.f69259a = httpURLConnection;
    }

    private String e(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                    sb2.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb2.toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f69259a.disconnect();
    }

    @Override // sm.d
    public String e0() {
        return this.f69259a.getContentType();
    }

    @Override // sm.d
    @NonNull
    public InputStream k0() throws IOException {
        return this.f69259a.getInputStream();
    }

    @Override // sm.d
    public String m1() {
        try {
            if (x0()) {
                return null;
            }
            return "Unable to fetch " + this.f69259a.getURL() + ". Failed with " + this.f69259a.getResponseCode() + "\n" + e(this.f69259a);
        } catch (IOException | NullPointerException e11) {
            vm.e.d("get error failed ", e11);
            return e11.getMessage();
        }
    }

    @Override // sm.d
    public boolean x0() {
        try {
            return this.f69259a.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }
}
