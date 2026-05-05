package k7;

import android.util.Base64;
import java.util.List;

/* JADX INFO: compiled from: FontRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f43325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f43326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f43327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<List<byte[]>> f43328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f43329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f43330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f43331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f43332h;

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this(str, str2, str3, list, null, null);
    }

    private String a(String str, String str2, String str3, String str4, String str5) {
        return str + "-" + str2 + "-" + str3 + "-" + str4 + "-" + str5;
    }

    public List<List<byte[]>> b() {
        return this.f43328d;
    }

    public int c() {
        return this.f43329e;
    }

    String d() {
        return this.f43332h;
    }

    public String e() {
        return this.f43325a;
    }

    public String f() {
        return this.f43326b;
    }

    public String g() {
        return this.f43327c;
    }

    public String h() {
        return this.f43330f;
    }

    public String i() {
        return this.f43331g;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f43325a + ", mProviderPackage: " + this.f43326b + ", mQuery: " + this.f43327c + ", mSystemFont: " + this.f43330f + ", mVariationSettings: " + this.f43331g + ", mCertificates:");
        for (int i11 = 0; i11 < this.f43328d.size(); i11++) {
            sb2.append(" [");
            List<byte[]> list = this.f43328d.get(i11);
            for (int i12 = 0; i12 < list.size(); i12++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString(list.get(i12), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f43329e);
        return sb2.toString();
    }

    public e(String str, String str2, String str3, List<List<byte[]>> list, String str4, String str5) {
        this.f43325a = (String) n7.g.g(str);
        this.f43326b = (String) n7.g.g(str2);
        this.f43327c = (String) n7.g.g(str3);
        this.f43328d = (List) n7.g.g(list);
        this.f43329e = 0;
        this.f43330f = str4;
        this.f43331g = str5;
        this.f43332h = a(str, str2, str3, str4, str5);
    }
}
