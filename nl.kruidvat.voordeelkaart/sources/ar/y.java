package ar;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f9069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private w f9070c;

    /* synthetic */ y(String str, x xVar) {
        w wVar = new w();
        this.f9069b = wVar;
        this.f9070c = wVar;
        str.getClass();
        this.f9068a = str;
    }

    public final y a(String str, Object obj) {
        w wVar = new w();
        this.f9070c.f9066c = wVar;
        this.f9070c = wVar;
        wVar.f9065b = obj;
        wVar.f9064a = str;
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f9068a);
        sb2.append('{');
        w wVar = this.f9069b.f9066c;
        String str = "";
        while (wVar != null) {
            Object obj = wVar.f9065b;
            sb2.append(str);
            String str2 = wVar.f9064a;
            if (str2 != null) {
                sb2.append(str2);
                sb2.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r2.length() - 1);
            }
            wVar = wVar.f9066c;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }
}
