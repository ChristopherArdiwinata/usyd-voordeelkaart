package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes6.dex */
public class o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f58608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58609b = 0;

    public o2(String str) {
        this.f58608a = str;
    }

    public boolean a() {
        return this.f58609b != -1;
    }

    public String b() {
        int i11 = this.f58609b;
        if (i11 == -1) {
            return null;
        }
        int iIndexOf = this.f58608a.indexOf(46, i11);
        if (iIndexOf == -1) {
            String strSubstring = this.f58608a.substring(this.f58609b);
            this.f58609b = -1;
            return strSubstring;
        }
        String strSubstring2 = this.f58608a.substring(this.f58609b, iIndexOf);
        this.f58609b = iIndexOf + 1;
        return strSubstring2;
    }
}
