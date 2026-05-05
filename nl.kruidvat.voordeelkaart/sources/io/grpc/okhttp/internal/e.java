package io.grpc.okhttp.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Headers.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f39707a;

    /* JADX INFO: compiled from: Headers.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f39708a = new ArrayList(20);

        private void d(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("name == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                if (cCharAt <= 31 || cCharAt >= 127) {
                    throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i11), str));
                }
            }
            if (str2 == null) {
                throw new IllegalArgumentException("value == null");
            }
            int length2 = str2.length();
            for (int i12 = 0; i12 < length2; i12++) {
                char cCharAt2 = str2.charAt(i12);
                if (cCharAt2 <= 31 || cCharAt2 >= 127) {
                    throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i12), str2));
                }
            }
        }

        b b(String str, String str2) {
            this.f39708a.add(str);
            this.f39708a.add(str2.trim());
            return this;
        }

        public e c() {
            return new e(this);
        }

        public b e(String str) {
            int i11 = 0;
            while (i11 < this.f39708a.size()) {
                if (str.equalsIgnoreCase(this.f39708a.get(i11))) {
                    this.f39708a.remove(i11);
                    this.f39708a.remove(i11);
                    i11 -= 2;
                }
                i11 += 2;
            }
            return this;
        }

        public b f(String str, String str2) {
            d(str, str2);
            e(str);
            b(str, str2);
            return this;
        }
    }

    public String a(int i11) {
        int i12 = i11 * 2;
        if (i12 < 0) {
            return null;
        }
        String[] strArr = this.f39707a;
        if (i12 >= strArr.length) {
            return null;
        }
        return strArr[i12];
    }

    public int b() {
        return this.f39707a.length / 2;
    }

    public String c(int i11) {
        int i12 = (i11 * 2) + 1;
        if (i12 < 0) {
            return null;
        }
        String[] strArr = this.f39707a;
        if (i12 >= strArr.length) {
            return null;
        }
        return strArr[i12];
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int iB = b();
        for (int i11 = 0; i11 < iB; i11++) {
            sb2.append(a(i11));
            sb2.append(": ");
            sb2.append(c(i11));
            sb2.append("\n");
        }
        return sb2.toString();
    }

    private e(b bVar) {
        this.f39707a = (String[]) bVar.f39708a.toArray(new String[bVar.f39708a.size()]);
    }
}
